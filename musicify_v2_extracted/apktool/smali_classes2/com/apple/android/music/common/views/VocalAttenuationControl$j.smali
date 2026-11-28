.class public final Lcom/apple/android/music/common/views/VocalAttenuationControl$j;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/views/VocalAttenuationControl;->q(Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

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
    c = "com.apple.android.music.common.views.VocalAttenuationControl$turnOff$1"
    f = "VocalAttenuationControl.kt"
    l = {
        0x1c1,
        0x1cd
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:Lcom/apple/android/music/common/views/VocalAttenuationControl;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/views/VocalAttenuationControl;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/common/views/VocalAttenuationControl;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/common/views/VocalAttenuationControl$j;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/views/VocalAttenuationControl$j;->c:Lcom/apple/android/music/common/views/VocalAttenuationControl;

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
    .locals 1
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
    new-instance v0, Lcom/apple/android/music/common/views/VocalAttenuationControl$j;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/common/views/VocalAttenuationControl$j;->c:Lcom/apple/android/music/common/views/VocalAttenuationControl;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/common/views/VocalAttenuationControl$j;-><init>(Lcom/apple/android/music/common/views/VocalAttenuationControl;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, Lcom/apple/android/music/common/views/VocalAttenuationControl$j;->b:Ljava/lang/Object;

    .line 9
    .line 10
    return-object v0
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/common/views/VocalAttenuationControl$j;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/common/views/VocalAttenuationControl$j;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/views/VocalAttenuationControl$j;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    const/4 v0, 0x1

    .line 2
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 3
    .line 4
    iget v2, p0, Lcom/apple/android/music/common/views/VocalAttenuationControl$j;->a:I

    .line 5
    .line 6
    iget-object v3, p0, Lcom/apple/android/music/common/views/VocalAttenuationControl$j;->c:Lcom/apple/android/music/common/views/VocalAttenuationControl;

    .line 7
    .line 8
    const-string v9, "vocalOn"

    .line 9
    .line 10
    const/4 v10, 0x2

    .line 11
    if-eqz v2, :cond_2

    .line 12
    .line 13
    if-eq v2, v0, :cond_1

    .line 14
    .line 15
    if-ne v2, v10, :cond_0

    .line 16
    .line 17
    iget-object p0, p0, Lcom/apple/android/music/common/views/VocalAttenuationControl$j;->b:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast p0, LNj/G;

    .line 20
    .line 21
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    goto :goto_2

    .line 25
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 26
    .line 27
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 28
    .line 29
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    throw p0

    .line 33
    :cond_1
    iget-object v2, p0, Lcom/apple/android/music/common/views/VocalAttenuationControl$j;->b:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast v2, LNj/G;

    .line 36
    .line 37
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    move-object p1, v2

    .line 41
    goto :goto_0

    .line 42
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    iget-object p1, p0, Lcom/apple/android/music/common/views/VocalAttenuationControl$j;->b:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast p1, LNj/G;

    .line 48
    .line 49
    iget-object v2, v3, Lcom/apple/android/music/common/views/VocalAttenuationControl;->e:Lq8/eg;

    .line 50
    .line 51
    iget-object v6, v2, Lq8/eg;->a0:Lcom/apple/android/music/common/views/MaskingView;

    .line 52
    .line 53
    invoke-static {v6, v9}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    const/high16 v4, 0x3f800000    # 1.0f

    .line 57
    .line 58
    const v5, 0x3f733333    # 0.95f

    .line 59
    .line 60
    .line 61
    const/high16 v7, 0x3f800000    # 1.0f

    .line 62
    .line 63
    const/high16 v8, 0x3f800000    # 1.0f

    .line 64
    .line 65
    invoke-static/range {v3 .. v8}, Lcom/apple/android/music/common/views/VocalAttenuationControl;->j(Lcom/apple/android/music/common/views/VocalAttenuationControl;FFLandroid/view/View;FF)Ljava/util/ArrayList;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    new-instance v4, Landroid/animation/AnimatorSet;

    .line 70
    .line 71
    invoke-direct {v4}, Landroid/animation/AnimatorSet;-><init>()V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v4, v2}, Landroid/animation/AnimatorSet;->playTogether(Ljava/util/Collection;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v4}, Landroid/animation/AnimatorSet;->start()V

    .line 78
    .line 79
    .line 80
    iput-object p1, p0, Lcom/apple/android/music/common/views/VocalAttenuationControl$j;->b:Ljava/lang/Object;

    .line 81
    .line 82
    iput v0, p0, Lcom/apple/android/music/common/views/VocalAttenuationControl$j;->a:I

    .line 83
    .line 84
    invoke-static {v4, v0, p0}, Lcom/apple/android/music/common/views/G;->b(Landroid/animation/Animator;ZLgi/i;)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v2

    .line 88
    if-ne v2, v1, :cond_3

    .line 89
    .line 90
    goto :goto_1

    .line 91
    :cond_3
    :goto_0
    iget-object v2, v3, Lcom/apple/android/music/common/views/VocalAttenuationControl;->e:Lq8/eg;

    .line 92
    .line 93
    iget-object v6, v2, Lq8/eg;->a0:Lcom/apple/android/music/common/views/MaskingView;

    .line 94
    .line 95
    invoke-static {v6, v9}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    const v4, 0x3f733333    # 0.95f

    .line 99
    .line 100
    .line 101
    const/high16 v5, 0x3f800000    # 1.0f

    .line 102
    .line 103
    const/high16 v7, 0x3f800000    # 1.0f

    .line 104
    .line 105
    const/high16 v8, 0x3f800000    # 1.0f

    .line 106
    .line 107
    invoke-static/range {v3 .. v8}, Lcom/apple/android/music/common/views/VocalAttenuationControl;->j(Lcom/apple/android/music/common/views/VocalAttenuationControl;FFLandroid/view/View;FF)Ljava/util/ArrayList;

    .line 108
    .line 109
    .line 110
    move-result-object v2

    .line 111
    new-instance v4, Landroid/animation/AnimatorSet;

    .line 112
    .line 113
    invoke-direct {v4}, Landroid/animation/AnimatorSet;-><init>()V

    .line 114
    .line 115
    .line 116
    invoke-virtual {v4, v2}, Landroid/animation/AnimatorSet;->playTogether(Ljava/util/Collection;)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {v4}, Landroid/animation/AnimatorSet;->start()V

    .line 120
    .line 121
    .line 122
    iput-object p1, p0, Lcom/apple/android/music/common/views/VocalAttenuationControl$j;->b:Ljava/lang/Object;

    .line 123
    .line 124
    iput v10, p0, Lcom/apple/android/music/common/views/VocalAttenuationControl$j;->a:I

    .line 125
    .line 126
    invoke-static {v4, v0, p0}, Lcom/apple/android/music/common/views/G;->b(Landroid/animation/Animator;ZLgi/i;)Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    move-result-object p0

    .line 130
    if-ne p0, v1, :cond_4

    .line 131
    .line 132
    :goto_1
    return-object v1

    .line 133
    :cond_4
    move-object p0, p1

    .line 134
    :goto_2
    sget p1, Lcom/apple/android/music/common/views/VocalAttenuationControl;->T:I

    .line 135
    .line 136
    invoke-virtual {v3}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 137
    .line 138
    .line 139
    move-result-object p1

    .line 140
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 141
    .line 142
    .line 143
    move-result-object p1

    .line 144
    const v1, 0x7f070231

    .line 145
    .line 146
    .line 147
    invoke-virtual {p1, v1}, Landroid/content/res/Resources;->getDimension(I)F

    .line 148
    .line 149
    .line 150
    move-result p1

    .line 151
    new-instance v1, LQ2/c;

    .line 152
    .line 153
    iget v2, v3, Lcom/apple/android/music/common/views/VocalAttenuationControl;->H:F

    .line 154
    .line 155
    mul-float/2addr v2, p1

    .line 156
    invoke-direct {v1, v2}, LQ2/c;-><init>(F)V

    .line 157
    .line 158
    .line 159
    new-instance v2, LQ2/e;

    .line 160
    .line 161
    invoke-direct {v2, p1}, LQ2/e;-><init>(F)V

    .line 162
    .line 163
    .line 164
    const/high16 v4, 0x3f800000    # 1.0f

    .line 165
    .line 166
    invoke-virtual {v2, v4}, LQ2/e;->a(F)V

    .line 167
    .line 168
    .line 169
    const/high16 v4, 0x437a0000    # 250.0f

    .line 170
    .line 171
    invoke-virtual {v2, v4}, LQ2/e;->b(F)V

    .line 172
    .line 173
    .line 174
    new-instance v4, LN7/b;

    .line 175
    .line 176
    new-instance v5, LQ2/d;

    .line 177
    .line 178
    invoke-direct {v5, v1}, LQ2/d;-><init>(LQ2/c;)V

    .line 179
    .line 180
    .line 181
    const/4 v1, 0x0

    .line 182
    iput v1, v5, LQ2/b;->a:F

    .line 183
    .line 184
    iput v1, v5, LQ2/b;->h:F

    .line 185
    .line 186
    iput p1, v5, LQ2/b;->g:F

    .line 187
    .line 188
    iput-object v2, v5, LQ2/d;->s:LQ2/e;

    .line 189
    .line 190
    new-instance v1, Lcom/apple/android/music/common/views/A0;

    .line 191
    .line 192
    invoke-direct {v1, v3, p1}, Lcom/apple/android/music/common/views/A0;-><init>(Lcom/apple/android/music/common/views/VocalAttenuationControl;F)V

    .line 193
    .line 194
    .line 195
    invoke-virtual {v5, v1}, LQ2/b;->b(LQ2/b$j;)V

    .line 196
    .line 197
    .line 198
    const/4 p1, 0x0

    .line 199
    invoke-direct {v4, v5, p1}, LN7/b;-><init>(LQ2/d;Ljava/lang/String;)V

    .line 200
    .line 201
    .line 202
    invoke-virtual {v4}, LN7/b;->start()V

    .line 203
    .line 204
    .line 205
    new-instance v1, Lcom/apple/android/music/common/views/VocalAttenuationControl$j$a;

    .line 206
    .line 207
    invoke-direct {v1, v3, p1}, Lcom/apple/android/music/common/views/VocalAttenuationControl$j$a;-><init>(Lcom/apple/android/music/common/views/VocalAttenuationControl;Lkotlin/coroutines/Continuation;)V

    .line 208
    .line 209
    .line 210
    const/4 v2, 0x3

    .line 211
    invoke-static {p0, p1, p1, v1, v2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 212
    .line 213
    .line 214
    move-result-object v1

    .line 215
    new-instance v4, LPb/c;

    .line 216
    .line 217
    invoke-direct {v4, v0}, LPb/c;-><init>(I)V

    .line 218
    .line 219
    .line 220
    invoke-virtual {v1, v4}, LNj/x0;->G(Loi/l;)LNj/a0;

    .line 221
    .line 222
    .line 223
    new-instance v1, Lcom/apple/android/music/common/views/VocalAttenuationControl$j$b;

    .line 224
    .line 225
    invoke-direct {v1, v3, p1}, Lcom/apple/android/music/common/views/VocalAttenuationControl$j$b;-><init>(Lcom/apple/android/music/common/views/VocalAttenuationControl;Lkotlin/coroutines/Continuation;)V

    .line 226
    .line 227
    .line 228
    invoke-static {p0, p1, p1, v1, v2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 229
    .line 230
    .line 231
    move-result-object p0

    .line 232
    new-instance p1, LSa/z;

    .line 233
    .line 234
    invoke-direct {p1, v0}, LSa/z;-><init>(I)V

    .line 235
    .line 236
    .line 237
    invoke-virtual {p0, p1}, LNj/x0;->G(Loi/l;)LNj/a0;

    .line 238
    .line 239
    .line 240
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 241
    .line 242
    return-object p0
.end method
