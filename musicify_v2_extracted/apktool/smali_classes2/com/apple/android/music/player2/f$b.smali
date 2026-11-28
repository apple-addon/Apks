.class public final Lcom/apple/android/music/player2/f$b;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player2/f;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "Lkotlin/Pair<",
        "+",
        "Lcom/apple/android/music/player2/a;",
        "+",
        "Ljava/util/Locale;",
        ">;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.player2.FullScreenVideoActivity$setupListeners$5$2"
    f = "FullScreenVideoActivity.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field public synthetic a:Ljava/lang/Object;

.field public final synthetic b:Lcom/apple/android/music/player2/FullScreenVideoActivity;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player2/FullScreenVideoActivity;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/player2/FullScreenVideoActivity;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/player2/f$b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player2/f$b;->b:Lcom/apple/android/music/player2/FullScreenVideoActivity;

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
    new-instance v0, Lcom/apple/android/music/player2/f$b;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/player2/f$b;->b:Lcom/apple/android/music/player2/FullScreenVideoActivity;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/player2/f$b;-><init>(Lcom/apple/android/music/player2/FullScreenVideoActivity;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, Lcom/apple/android/music/player2/f$b;->a:Ljava/lang/Object;

    .line 9
    .line 10
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lkotlin/Pair;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/player2/f$b;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/player2/f$b;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player2/f$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/apple/android/music/player2/f$b;->a:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p1, Lkotlin/Pair;

    .line 9
    .line 10
    invoke-virtual {p1}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Lcom/apple/android/music/player2/a;

    .line 15
    .line 16
    invoke-virtual {p1}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    check-cast p1, Ljava/util/Locale;

    .line 21
    .line 22
    iget-object p0, p0, Lcom/apple/android/music/player2/f$b;->b:Lcom/apple/android/music/player2/FullScreenVideoActivity;

    .line 23
    .line 24
    iget-object v1, p0, Lcom/apple/android/music/player2/FullScreenVideoActivity;->j0:Lq8/G;

    .line 25
    .line 26
    const/4 v2, 0x0

    .line 27
    const-string v3, "binding"

    .line 28
    .line 29
    if-eqz v1, :cond_f

    .line 30
    .line 31
    sget-object v4, Lcom/apple/android/music/utils/ExtensionsKt;->a:Lm1/o;

    .line 32
    .line 33
    const/4 v4, 0x1

    .line 34
    if-eqz v0, :cond_0

    .line 35
    .line 36
    iget-boolean v5, v0, Lcom/apple/android/music/player2/a;->b:Z

    .line 37
    .line 38
    if-ne v5, v4, :cond_0

    .line 39
    .line 40
    iget v5, v0, Lcom/apple/android/music/player2/a;->a:I

    .line 41
    .line 42
    :goto_0
    move v7, v5

    .line 43
    goto :goto_1

    .line 44
    :cond_0
    sget-object v5, Lbc/i;->a:Lbc/a;

    .line 45
    .line 46
    iget-wide v5, v5, Lbc/a;->z:J

    .line 47
    .line 48
    invoke-static {v5, v6}, LF3/m;->L(J)I

    .line 49
    .line 50
    .line 51
    move-result v5

    .line 52
    goto :goto_0

    .line 53
    :goto_1
    const/4 v5, 0x0

    .line 54
    if-eqz v0, :cond_1

    .line 55
    .line 56
    iget-boolean v6, v0, Lcom/apple/android/music/player2/a;->d:Z

    .line 57
    .line 58
    if-ne v6, v4, :cond_1

    .line 59
    .line 60
    iget v6, v0, Lcom/apple/android/music/player2/a;->c:I

    .line 61
    .line 62
    :goto_2
    move v8, v6

    .line 63
    goto :goto_4

    .line 64
    :cond_1
    if-eqz p1, :cond_2

    .line 65
    .line 66
    invoke-virtual {p1}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v6

    .line 70
    goto :goto_3

    .line 71
    :cond_2
    move-object v6, v2

    .line 72
    :goto_3
    sget-object v8, Ljava/util/Locale;->JAPANESE:Ljava/util/Locale;

    .line 73
    .line 74
    invoke-virtual {v8}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v8

    .line 78
    invoke-static {v6, v8}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    move-result v6

    .line 82
    if-eqz v6, :cond_3

    .line 83
    .line 84
    move v8, v5

    .line 85
    goto :goto_4

    .line 86
    :cond_3
    sget-object v6, Lbc/i;->a:Lbc/a;

    .line 87
    .line 88
    iget-wide v8, v6, Lbc/a;->Q:J

    .line 89
    .line 90
    invoke-static {v8, v9}, LF3/m;->L(J)I

    .line 91
    .line 92
    .line 93
    move-result v6

    .line 94
    goto :goto_2

    .line 95
    :goto_4
    if-eqz v0, :cond_4

    .line 96
    .line 97
    iget-boolean v6, v0, Lcom/apple/android/music/player2/a;->j:Z

    .line 98
    .line 99
    if-ne v6, v4, :cond_4

    .line 100
    .line 101
    iget v6, v0, Lcom/apple/android/music/player2/a;->i:I

    .line 102
    .line 103
    move v9, v6

    .line 104
    goto :goto_5

    .line 105
    :cond_4
    move v9, v5

    .line 106
    :goto_5
    if-eqz v0, :cond_5

    .line 107
    .line 108
    iget-boolean v6, v0, Lcom/apple/android/music/player2/a;->f:Z

    .line 109
    .line 110
    if-ne v6, v4, :cond_5

    .line 111
    .line 112
    iget v6, v0, Lcom/apple/android/music/player2/a;->e:I

    .line 113
    .line 114
    move v10, v6

    .line 115
    goto :goto_7

    .line 116
    :cond_5
    if-eqz p1, :cond_6

    .line 117
    .line 118
    invoke-virtual {p1}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v6

    .line 122
    goto :goto_6

    .line 123
    :cond_6
    move-object v6, v2

    .line 124
    :goto_6
    sget-object v10, Ljava/util/Locale;->JAPANESE:Ljava/util/Locale;

    .line 125
    .line 126
    invoke-virtual {v10}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v10

    .line 130
    invoke-static {v6, v10}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 131
    .line 132
    .line 133
    move-result v6

    .line 134
    if-eqz v6, :cond_7

    .line 135
    .line 136
    move v10, v4

    .line 137
    goto :goto_7

    .line 138
    :cond_7
    move v10, v5

    .line 139
    :goto_7
    if-eqz v0, :cond_9

    .line 140
    .line 141
    iget-boolean v6, v0, Lcom/apple/android/music/player2/a;->h:Z

    .line 142
    .line 143
    if-ne v6, v4, :cond_9

    .line 144
    .line 145
    iget v5, v0, Lcom/apple/android/music/player2/a;->g:I

    .line 146
    .line 147
    :cond_8
    :goto_8
    move v11, v5

    .line 148
    goto :goto_a

    .line 149
    :cond_9
    if-eqz p1, :cond_a

    .line 150
    .line 151
    invoke-virtual {p1}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object p1

    .line 155
    goto :goto_9

    .line 156
    :cond_a
    move-object p1, v2

    .line 157
    :goto_9
    sget-object v4, Ljava/util/Locale;->JAPANESE:Ljava/util/Locale;

    .line 158
    .line 159
    invoke-virtual {v4}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object v4

    .line 163
    invoke-static {p1, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 164
    .line 165
    .line 166
    move-result p1

    .line 167
    if-eqz p1, :cond_8

    .line 168
    .line 169
    const/high16 v5, -0x1000000

    .line 170
    .line 171
    goto :goto_8

    .line 172
    :goto_a
    if-eqz v0, :cond_c

    .line 173
    .line 174
    iget-object p1, v0, Lcom/apple/android/music/player2/a;->k:Landroid/graphics/Typeface;

    .line 175
    .line 176
    if-nez p1, :cond_b

    .line 177
    .line 178
    goto :goto_c

    .line 179
    :cond_b
    :goto_b
    move-object v12, p1

    .line 180
    goto :goto_d

    .line 181
    :cond_c
    :goto_c
    sget-object p1, Lbc/x;->a:LBa/q;

    .line 182
    .line 183
    sget-object v4, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 184
    .line 185
    invoke-virtual {p1, v4}, LBa/q;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 186
    .line 187
    .line 188
    move-result-object p1

    .line 189
    check-cast p1, Lbc/g;

    .line 190
    .line 191
    sget-object v4, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 192
    .line 193
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 194
    .line 195
    .line 196
    move-result-object v4

    .line 197
    iget-object p1, p1, Lbc/g;->l:Lg8/a;

    .line 198
    .line 199
    invoke-virtual {p1, v4}, Lg8/a;->b(Landroid/content/Context;)Landroid/graphics/Typeface;

    .line 200
    .line 201
    .line 202
    move-result-object p1

    .line 203
    goto :goto_b

    .line 204
    :goto_d
    new-instance v6, LL4/b;

    .line 205
    .line 206
    invoke-direct/range {v6 .. v12}, LL4/b;-><init>(IIIIILandroid/graphics/Typeface;)V

    .line 207
    .line 208
    .line 209
    iget-object p1, v1, Lq8/G;->Z:Landroidx/media3/ui/SubtitleView;

    .line 210
    .line 211
    invoke-virtual {p1, v6}, Landroidx/media3/ui/SubtitleView;->setStyle(LL4/b;)V

    .line 212
    .line 213
    .line 214
    if-eqz v0, :cond_d

    .line 215
    .line 216
    iget p1, v0, Lcom/apple/android/music/player2/a;->l:F

    .line 217
    .line 218
    goto :goto_e

    .line 219
    :cond_d
    const/high16 p1, 0x3f800000    # 1.0f

    .line 220
    .line 221
    :goto_e
    iget-object p0, p0, Lcom/apple/android/music/player2/FullScreenVideoActivity;->j0:Lq8/G;

    .line 222
    .line 223
    if-eqz p0, :cond_e

    .line 224
    .line 225
    const v0, 0x3d5a511a    # 0.0533f

    .line 226
    .line 227
    .line 228
    mul-float/2addr p1, v0

    .line 229
    iget-object p0, p0, Lq8/G;->Z:Landroidx/media3/ui/SubtitleView;

    .line 230
    .line 231
    invoke-virtual {p0, p1}, Landroidx/media3/ui/SubtitleView;->setFractionalTextSize(F)V

    .line 232
    .line 233
    .line 234
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 235
    .line 236
    return-object p0

    .line 237
    :cond_e
    invoke-static {v3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 238
    .line 239
    .line 240
    throw v2

    .line 241
    :cond_f
    invoke-static {v3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 242
    .line 243
    .line 244
    throw v2
.end method
