.class public final Lcom/apple/android/music/common/views/VocalAttenuationControl$k;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/views/VocalAttenuationControl;->r(Z)V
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
    c = "com.apple.android.music.common.views.VocalAttenuationControl$turnOn$1"
    f = "VocalAttenuationControl.kt"
    l = {
        0x159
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
            "Lcom/apple/android/music/common/views/VocalAttenuationControl$k;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/views/VocalAttenuationControl$k;->c:Lcom/apple/android/music/common/views/VocalAttenuationControl;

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
    new-instance v0, Lcom/apple/android/music/common/views/VocalAttenuationControl$k;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/common/views/VocalAttenuationControl$k;->c:Lcom/apple/android/music/common/views/VocalAttenuationControl;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/common/views/VocalAttenuationControl$k;-><init>(Lcom/apple/android/music/common/views/VocalAttenuationControl;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, Lcom/apple/android/music/common/views/VocalAttenuationControl$k;->b:Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/common/views/VocalAttenuationControl$k;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/common/views/VocalAttenuationControl$k;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/views/VocalAttenuationControl$k;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/common/views/VocalAttenuationControl$k;->a:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    iget-object v3, p0, Lcom/apple/android/music/common/views/VocalAttenuationControl$k;->c:Lcom/apple/android/music/common/views/VocalAttenuationControl;

    .line 7
    .line 8
    const-string v9, "vocalOff"

    .line 9
    .line 10
    if-eqz v1, :cond_1

    .line 11
    .line 12
    if-ne v1, v2, :cond_0

    .line 13
    .line 14
    iget-object p0, p0, Lcom/apple/android/music/common/views/VocalAttenuationControl$k;->b:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast p0, LNj/G;

    .line 17
    .line 18
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 23
    .line 24
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 25
    .line 26
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    throw p0

    .line 30
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    iget-object p1, p0, Lcom/apple/android/music/common/views/VocalAttenuationControl$k;->b:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast p1, LNj/G;

    .line 36
    .line 37
    iget-object v1, v3, Lcom/apple/android/music/common/views/VocalAttenuationControl;->e:Lq8/eg;

    .line 38
    .line 39
    iget-object v6, v1, Lq8/eg;->Z:Landroid/widget/ImageView;

    .line 40
    .line 41
    invoke-static {v6, v9}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    const/high16 v4, 0x3f800000    # 1.0f

    .line 45
    .line 46
    const v5, 0x3f733333    # 0.95f

    .line 47
    .line 48
    .line 49
    const/high16 v7, 0x3f800000    # 1.0f

    .line 50
    .line 51
    const v8, 0x3f666666    # 0.9f

    .line 52
    .line 53
    .line 54
    invoke-static/range {v3 .. v8}, Lcom/apple/android/music/common/views/VocalAttenuationControl;->j(Lcom/apple/android/music/common/views/VocalAttenuationControl;FFLandroid/view/View;FF)Ljava/util/ArrayList;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    new-instance v4, Landroid/animation/AnimatorSet;

    .line 59
    .line 60
    invoke-direct {v4}, Landroid/animation/AnimatorSet;-><init>()V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v4, v1}, Landroid/animation/AnimatorSet;->playTogether(Ljava/util/Collection;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v4}, Landroid/animation/AnimatorSet;->start()V

    .line 67
    .line 68
    .line 69
    iput-object p1, p0, Lcom/apple/android/music/common/views/VocalAttenuationControl$k;->b:Ljava/lang/Object;

    .line 70
    .line 71
    iput v2, p0, Lcom/apple/android/music/common/views/VocalAttenuationControl$k;->a:I

    .line 72
    .line 73
    invoke-static {v4, v2, p0}, Lcom/apple/android/music/common/views/G;->b(Landroid/animation/Animator;ZLgi/i;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    if-ne p0, v0, :cond_2

    .line 78
    .line 79
    return-object v0

    .line 80
    :cond_2
    move-object p0, p1

    .line 81
    :goto_0
    iget-object p1, v3, Lcom/apple/android/music/common/views/VocalAttenuationControl;->e:Lq8/eg;

    .line 82
    .line 83
    iget-object v6, p1, Lq8/eg;->Z:Landroid/widget/ImageView;

    .line 84
    .line 85
    invoke-static {v6, v9}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    const v4, 0x3f733333    # 0.95f

    .line 89
    .line 90
    .line 91
    const/high16 v5, 0x3f800000    # 1.0f

    .line 92
    .line 93
    const v7, 0x3f666666    # 0.9f

    .line 94
    .line 95
    .line 96
    const/high16 v8, 0x3f800000    # 1.0f

    .line 97
    .line 98
    invoke-static/range {v3 .. v8}, Lcom/apple/android/music/common/views/VocalAttenuationControl;->j(Lcom/apple/android/music/common/views/VocalAttenuationControl;FFLandroid/view/View;FF)Ljava/util/ArrayList;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    iget-object v0, v3, Lcom/apple/android/music/common/views/VocalAttenuationControl;->e:Lq8/eg;

    .line 103
    .line 104
    iget-object v6, v0, Lq8/eg;->a0:Lcom/apple/android/music/common/views/MaskingView;

    .line 105
    .line 106
    const-string v0, "vocalOn"

    .line 107
    .line 108
    invoke-static {v6, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    const/high16 v4, 0x3f800000    # 1.0f

    .line 112
    .line 113
    const/high16 v5, 0x3f800000    # 1.0f

    .line 114
    .line 115
    const v7, 0x3f666666    # 0.9f

    .line 116
    .line 117
    .line 118
    const/high16 v8, 0x3f800000    # 1.0f

    .line 119
    .line 120
    invoke-static/range {v3 .. v8}, Lcom/apple/android/music/common/views/VocalAttenuationControl;->j(Lcom/apple/android/music/common/views/VocalAttenuationControl;FFLandroid/view/View;FF)Ljava/util/ArrayList;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 125
    .line 126
    .line 127
    invoke-static {v3, v2}, Lcom/apple/android/music/common/views/VocalAttenuationControl;->g(Lcom/apple/android/music/common/views/VocalAttenuationControl;Z)Ljava/util/List;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    check-cast v0, Ljava/util/Collection;

    .line 132
    .line 133
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 134
    .line 135
    .line 136
    new-instance v0, Landroid/animation/AnimatorSet;

    .line 137
    .line 138
    invoke-direct {v0}, Landroid/animation/AnimatorSet;-><init>()V

    .line 139
    .line 140
    .line 141
    invoke-virtual {v0, p1}, Landroid/animation/AnimatorSet;->playTogether(Ljava/util/Collection;)V

    .line 142
    .line 143
    .line 144
    new-instance p1, Lcom/apple/android/music/common/views/VocalAttenuationControl$k$a;

    .line 145
    .line 146
    invoke-direct {p1, v3}, Lcom/apple/android/music/common/views/VocalAttenuationControl$k$a;-><init>(Lcom/apple/android/music/common/views/VocalAttenuationControl;)V

    .line 147
    .line 148
    .line 149
    invoke-virtual {v0, p1}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 150
    .line 151
    .line 152
    invoke-virtual {v0}, Landroid/animation/AnimatorSet;->start()V

    .line 153
    .line 154
    .line 155
    new-instance p1, Lcom/apple/android/music/common/views/VocalAttenuationControl$k$b;

    .line 156
    .line 157
    const/4 v0, 0x0

    .line 158
    invoke-direct {p1, v3, v0}, Lcom/apple/android/music/common/views/VocalAttenuationControl$k$b;-><init>(Lcom/apple/android/music/common/views/VocalAttenuationControl;Lkotlin/coroutines/Continuation;)V

    .line 159
    .line 160
    .line 161
    const/4 v1, 0x3

    .line 162
    invoke-static {p0, v0, v0, p1, v1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 163
    .line 164
    .line 165
    move-result-object p1

    .line 166
    new-instance v2, Lcom/apple/android/music/common/views/N0;

    .line 167
    .line 168
    const/4 v4, 0x0

    .line 169
    invoke-direct {v2, v4}, Lcom/apple/android/music/common/views/N0;-><init>(I)V

    .line 170
    .line 171
    .line 172
    invoke-virtual {p1, v2}, LNj/x0;->G(Loi/l;)LNj/a0;

    .line 173
    .line 174
    .line 175
    new-instance p1, Lcom/apple/android/music/common/views/VocalAttenuationControl$k$c;

    .line 176
    .line 177
    invoke-direct {p1, v3, v0}, Lcom/apple/android/music/common/views/VocalAttenuationControl$k$c;-><init>(Lcom/apple/android/music/common/views/VocalAttenuationControl;Lkotlin/coroutines/Continuation;)V

    .line 178
    .line 179
    .line 180
    invoke-static {p0, v0, v0, p1, v1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 181
    .line 182
    .line 183
    move-result-object p0

    .line 184
    new-instance p1, LS/k;

    .line 185
    .line 186
    const/4 v0, 0x2

    .line 187
    invoke-direct {p1, v0}, LS/k;-><init>(I)V

    .line 188
    .line 189
    .line 190
    invoke-virtual {p0, p1}, LNj/x0;->G(Loi/l;)LNj/a0;

    .line 191
    .line 192
    .line 193
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 194
    .line 195
    return-object p0
.end method
