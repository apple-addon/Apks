.class public final Lmc/S;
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
    c = "com.apple.android.music.widget.WidgetHelper$refreshPlaybackInfo$1"
    f = "WidgetHelper.kt"
    l = {
        0x236
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lmc/O$d;

.field public final synthetic c:Landroid/content/Context;


# direct methods
.method public constructor <init>(Lmc/O$d;Landroid/content/Context;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lmc/O$d;",
            "Landroid/content/Context;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lmc/S;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lmc/S;->b:Lmc/O$d;

    .line 2
    .line 3
    iput-object p2, p0, Lmc/S;->c:Landroid/content/Context;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 7
    .line 8
    .line 9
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
    new-instance p1, Lmc/S;

    .line 2
    .line 3
    iget-object v0, p0, Lmc/S;->b:Lmc/O$d;

    .line 4
    .line 5
    iget-object p0, p0, Lmc/S;->c:Landroid/content/Context;

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, Lmc/S;-><init>(Lmc/O$d;Landroid/content/Context;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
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
    invoke-virtual {p0, p1, p2}, Lmc/S;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lmc/S;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lmc/S;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lmc/S;->a:I

    .line 4
    .line 5
    iget-object v2, p0, Lmc/S;->b:Lmc/O$d;

    .line 6
    .line 7
    iget-object v4, p0, Lmc/S;->c:Landroid/content/Context;

    .line 8
    .line 9
    const/4 v10, 0x0

    .line 10
    const/4 v11, 0x1

    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    if-ne v1, v11, :cond_0

    .line 14
    .line 15
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 20
    .line 21
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 22
    .line 23
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    throw p0

    .line 27
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    iget-object p1, v2, Lmc/O$d;->e:Ljava/lang/String;

    .line 31
    .line 32
    if-eqz p1, :cond_8

    .line 33
    .line 34
    invoke-static {p1}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    if-eqz p1, :cond_2

    .line 39
    .line 40
    goto/16 :goto_4

    .line 41
    .line 42
    :cond_2
    sget-object v3, Lmc/O;->a:Lmc/O;

    .line 43
    .line 44
    sget p1, Lmc/O;->e:I

    .line 45
    .line 46
    int-to-float v5, p1

    .line 47
    iget-object v6, v2, Lmc/O$d;->e:Ljava/lang/String;

    .line 48
    .line 49
    iput v11, p0, Lmc/S;->a:I

    .line 50
    .line 51
    const/4 v7, 0x0

    .line 52
    const/16 v9, 0x18

    .line 53
    .line 54
    move-object v8, p0

    .line 55
    invoke-static/range {v3 .. v9}, Lmc/O;->n(Lmc/O;Landroid/content/Context;FLjava/lang/String;FLgi/i;I)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    if-ne p1, v0, :cond_3

    .line 60
    .line 61
    return-object v0

    .line 62
    :cond_3
    :goto_0
    move-object v3, p1

    .line 63
    check-cast v3, Landroid/graphics/Bitmap;

    .line 64
    .line 65
    iput-object v3, v2, Lmc/O$d;->g:Landroid/graphics/Bitmap;

    .line 66
    .line 67
    if-eqz v3, :cond_4

    .line 68
    .line 69
    const p0, 0x44228000    # 650.0f

    .line 70
    .line 71
    .line 72
    invoke-static {p0, v4}, Lcom/apple/android/music/utils/f1;->b(FLandroid/content/Context;)F

    .line 73
    .line 74
    .line 75
    move-result p0

    .line 76
    float-to-int p0, p0

    .line 77
    const-wide/16 v6, 0x0

    .line 78
    .line 79
    move v5, p0

    .line 80
    move-object v8, v4

    .line 81
    move v4, p0

    .line 82
    invoke-static/range {v3 .. v8}, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->b(Landroid/graphics/Bitmap;IIJLandroid/content/Context;)Landroid/graphics/Bitmap;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    move-object v4, v8

    .line 87
    const/high16 p1, 0x42b40000    # 90.0f

    .line 88
    .line 89
    invoke-static {p1, v4}, Lcom/apple/android/music/utils/f1;->b(FLandroid/content/Context;)F

    .line 90
    .line 91
    .line 92
    move-result p1

    .line 93
    float-to-int p1, p1

    .line 94
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 95
    .line 96
    .line 97
    invoke-static {p0, p1, p1, v11}, Landroid/graphics/Bitmap;->createScaledBitmap(Landroid/graphics/Bitmap;IIZ)Landroid/graphics/Bitmap;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->recycle()V

    .line 102
    .line 103
    .line 104
    goto :goto_1

    .line 105
    :cond_4
    move-object p1, v10

    .line 106
    :goto_1
    if-eqz p1, :cond_6

    .line 107
    .line 108
    new-instance p0, LV4/b$b;

    .line 109
    .line 110
    invoke-direct {p0, p1}, LV4/b$b;-><init>(Landroid/graphics/Bitmap;)V

    .line 111
    .line 112
    .line 113
    invoke-virtual {p0}, LV4/b$b;->a()LV4/b;

    .line 114
    .line 115
    .line 116
    move-result-object p0

    .line 117
    const/4 v0, -0x1

    .line 118
    iget-object p0, p0, LV4/b;->d:LV4/b$d;

    .line 119
    .line 120
    if-eqz p0, :cond_5

    .line 121
    .line 122
    iget p0, p0, LV4/b$d;->d:I

    .line 123
    .line 124
    goto :goto_2

    .line 125
    :cond_5
    move p0, v0

    .line 126
    :goto_2
    if-ne p0, v0, :cond_7

    .line 127
    .line 128
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 129
    .line 130
    .line 131
    move-result p0

    .line 132
    div-int/lit8 p0, p0, 0x2

    .line 133
    .line 134
    invoke-virtual {p1, p0, p0}, Landroid/graphics/Bitmap;->getPixel(II)I

    .line 135
    .line 136
    .line 137
    move-result p0

    .line 138
    goto :goto_3

    .line 139
    :cond_6
    const p0, -0xbbbbbc

    .line 140
    .line 141
    .line 142
    :cond_7
    :goto_3
    iput p0, v2, Lmc/O$d;->f:I

    .line 143
    .line 144
    iput-object p1, v2, Lmc/O$d;->h:Landroid/graphics/Bitmap;

    .line 145
    .line 146
    :cond_8
    :goto_4
    sget-object p0, Lmc/O;->j:LQj/y0;

    .line 147
    .line 148
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 149
    .line 150
    .line 151
    invoke-virtual {p0, v10, v2}, LQj/y0;->j(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 152
    .line 153
    .line 154
    sget-object p0, Lmc/O;->a:Lmc/O;

    .line 155
    .line 156
    iget-boolean p1, v2, Lmc/O$d;->i:Z

    .line 157
    .line 158
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 159
    .line 160
    .line 161
    sget-object p0, Lmc/O;->p:Landroid/os/Handler;

    .line 162
    .line 163
    if-eqz p1, :cond_9

    .line 164
    .line 165
    sget-object p1, Lmc/O;->l:LQj/y0;

    .line 166
    .line 167
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 168
    .line 169
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 170
    .line 171
    .line 172
    invoke-virtual {p1, v10, v0}, LQj/y0;->j(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 173
    .line 174
    .line 175
    if-eqz p0, :cond_a

    .line 176
    .line 177
    invoke-virtual {p0, v10}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 178
    .line 179
    .line 180
    goto :goto_5

    .line 181
    :cond_9
    if-eqz p0, :cond_a

    .line 182
    .line 183
    new-instance p1, Lmc/N;

    .line 184
    .line 185
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 186
    .line 187
    .line 188
    const-wide/32 v0, 0x75300

    .line 189
    .line 190
    .line 191
    invoke-virtual {p0, p1, v0, v1}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 192
    .line 193
    .line 194
    :cond_a
    :goto_5
    invoke-static {}, Lmc/O;->l()V

    .line 195
    .line 196
    .line 197
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 198
    .line 199
    return-object p0
.end method
