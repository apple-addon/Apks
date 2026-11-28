.class public final Lcom/apple/android/music/utils/p0$a;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/utils/p0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
    c = "com.apple.android.music.utils.LyricsCoroutinesKt$scrollLyricsTo$1$1$1"
    f = "LyricsCoroutines.kt"
    l = {
        0x164,
        0x16f,
        0x17c
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Ljava/lang/Object;

.field public b:Lcom/apple/android/music/player/fragment/S;

.field public c:I

.field public d:I

.field public e:I

.field public final synthetic f:Landroidx/fragment/app/t;

.field public final synthetic g:Landroidx/lifecycle/C;

.field public final synthetic h:Ljava/lang/String;

.field public final synthetic j:I

.field public final synthetic k:Landroidx/recyclerview/widget/RecyclerView;

.field public final synthetic l:Lcom/apple/android/music/player/fragment/S;


# direct methods
.method public constructor <init>(Landroidx/fragment/app/t;Landroidx/lifecycle/C;Ljava/lang/String;ILandroidx/recyclerview/widget/RecyclerView;Lcom/apple/android/music/player/fragment/S;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/utils/p0$a;->f:Landroidx/fragment/app/t;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/utils/p0$a;->g:Landroidx/lifecycle/C;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/utils/p0$a;->h:Ljava/lang/String;

    .line 6
    .line 7
    iput p4, p0, Lcom/apple/android/music/utils/p0$a;->j:I

    .line 8
    .line 9
    iput-object p5, p0, Lcom/apple/android/music/utils/p0$a;->k:Landroidx/recyclerview/widget/RecyclerView;

    .line 10
    .line 11
    iput-object p6, p0, Lcom/apple/android/music/utils/p0$a;->l:Lcom/apple/android/music/player/fragment/S;

    .line 12
    .line 13
    const/4 p1, 0x2

    .line 14
    invoke-direct {p0, p1, p7}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 8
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
    new-instance v0, Lcom/apple/android/music/utils/p0$a;

    .line 2
    .line 3
    iget-object v6, p0, Lcom/apple/android/music/utils/p0$a;->l:Lcom/apple/android/music/player/fragment/S;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/android/music/utils/p0$a;->f:Landroidx/fragment/app/t;

    .line 6
    .line 7
    iget-object v2, p0, Lcom/apple/android/music/utils/p0$a;->g:Landroidx/lifecycle/C;

    .line 8
    .line 9
    iget-object v3, p0, Lcom/apple/android/music/utils/p0$a;->h:Ljava/lang/String;

    .line 10
    .line 11
    iget v4, p0, Lcom/apple/android/music/utils/p0$a;->j:I

    .line 12
    .line 13
    iget-object v5, p0, Lcom/apple/android/music/utils/p0$a;->k:Landroidx/recyclerview/widget/RecyclerView;

    .line 14
    .line 15
    move-object v7, p2

    .line 16
    invoke-direct/range {v0 .. v7}, Lcom/apple/android/music/utils/p0$a;-><init>(Landroidx/fragment/app/t;Landroidx/lifecycle/C;Ljava/lang/String;ILandroidx/recyclerview/widget/RecyclerView;Lcom/apple/android/music/player/fragment/S;Lkotlin/coroutines/Continuation;)V

    .line 17
    .line 18
    .line 19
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/utils/p0$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/utils/p0$a;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/utils/p0$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Lcom/apple/android/music/utils/p0$a;->e:I

    .line 4
    .line 5
    const/4 v2, 0x3

    .line 6
    const/4 v3, 0x2

    .line 7
    const/4 v4, 0x1

    .line 8
    if-eqz v1, :cond_3

    .line 9
    .line 10
    if-eq v1, v4, :cond_2

    .line 11
    .line 12
    if-eq v1, v3, :cond_1

    .line 13
    .line 14
    if-ne v1, v2, :cond_0

    .line 15
    .line 16
    iget v1, p0, Lcom/apple/android/music/utils/p0$a;->c:I

    .line 17
    .line 18
    iget-object v5, p0, Lcom/apple/android/music/utils/p0$a;->a:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v5, Lai/k;

    .line 21
    .line 22
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    goto/16 :goto_5

    .line 26
    .line 27
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 28
    .line 29
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 30
    .line 31
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    throw p0

    .line 35
    :cond_1
    iget v0, p0, Lcom/apple/android/music/utils/p0$a;->d:I

    .line 36
    .line 37
    iget-object v1, p0, Lcom/apple/android/music/utils/p0$a;->b:Lcom/apple/android/music/player/fragment/S;

    .line 38
    .line 39
    iget-object p0, p0, Lcom/apple/android/music/utils/p0$a;->a:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast p0, Landroidx/recyclerview/widget/RecyclerView;

    .line 42
    .line 43
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    goto/16 :goto_3

    .line 47
    .line 48
    :cond_2
    iget v1, p0, Lcom/apple/android/music/utils/p0$a;->c:I

    .line 49
    .line 50
    iget-object v5, p0, Lcom/apple/android/music/utils/p0$a;->a:Ljava/lang/Object;

    .line 51
    .line 52
    check-cast v5, Lai/k;

    .line 53
    .line 54
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    new-instance p1, Lcom/apple/android/music/utils/p0$a$a;

    .line 62
    .line 63
    iget-object v1, p0, Lcom/apple/android/music/utils/p0$a;->f:Landroidx/fragment/app/t;

    .line 64
    .line 65
    invoke-direct {p1, v1}, Lcom/apple/android/music/utils/p0$a$a;-><init>(Landroidx/fragment/app/t;)V

    .line 66
    .line 67
    .line 68
    new-instance v5, Landroidx/lifecycle/d0;

    .line 69
    .line 70
    sget-object v6, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 71
    .line 72
    const-class v7, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    .line 73
    .line 74
    invoke-virtual {v6, v7}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 75
    .line 76
    .line 77
    move-result-object v6

    .line 78
    new-instance v7, Lcom/apple/android/music/utils/p0$a$b;

    .line 79
    .line 80
    invoke-direct {v7, v1}, Lcom/apple/android/music/utils/p0$a$b;-><init>(Landroidx/fragment/app/t;)V

    .line 81
    .line 82
    .line 83
    new-instance v8, Lcom/apple/android/music/utils/p0$a$c;

    .line 84
    .line 85
    invoke-direct {v8, v1}, Lcom/apple/android/music/utils/p0$a$c;-><init>(Landroidx/fragment/app/t;)V

    .line 86
    .line 87
    .line 88
    invoke-direct {v5, v6, v7, p1, v8}, Landroidx/lifecycle/d0;-><init>(Lvi/d;Loi/a;Loi/a;Loi/a;)V

    .line 89
    .line 90
    .line 91
    move p1, v2

    .line 92
    :goto_0
    if-ltz p1, :cond_9

    .line 93
    .line 94
    invoke-interface {v5}, Lai/k;->getValue()Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    check-cast v1, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    .line 99
    .line 100
    invoke-virtual {v1}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->getLyricsResult()Landroidx/lifecycle/H;

    .line 101
    .line 102
    .line 103
    move-result-object v1

    .line 104
    iput-object v5, p0, Lcom/apple/android/music/utils/p0$a;->a:Ljava/lang/Object;

    .line 105
    .line 106
    iput p1, p0, Lcom/apple/android/music/utils/p0$a;->c:I

    .line 107
    .line 108
    iput v4, p0, Lcom/apple/android/music/utils/p0$a;->e:I

    .line 109
    .line 110
    iget-object v6, p0, Lcom/apple/android/music/utils/p0$a;->g:Landroidx/lifecycle/C;

    .line 111
    .line 112
    invoke-static {v1, v6, p0}, Lcom/apple/android/music/common/views/G;->g(Landroidx/lifecycle/H;Landroidx/lifecycle/C;Lgi/c;)Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    if-ne v1, v0, :cond_4

    .line 117
    .line 118
    goto/16 :goto_4

    .line 119
    .line 120
    :cond_4
    move-object v9, v1

    .line 121
    move v1, p1

    .line 122
    move-object p1, v9

    .line 123
    :goto_1
    check-cast p1, Lkotlin/Pair;

    .line 124
    .line 125
    invoke-virtual {p1}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object p1

    .line 129
    check-cast p1, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 130
    .line 131
    if-eqz p1, :cond_5

    .line 132
    .line 133
    invoke-virtual {p1}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 134
    .line 135
    .line 136
    move-result-object p1

    .line 137
    if-eqz p1, :cond_5

    .line 138
    .line 139
    invoke-virtual {p1}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;->getAdamId()J

    .line 140
    .line 141
    .line 142
    move-result-wide v6

    .line 143
    new-instance p1, Ljava/lang/Long;

    .line 144
    .line 145
    invoke-direct {p1, v6, v7}, Ljava/lang/Long;-><init>(J)V

    .line 146
    .line 147
    .line 148
    goto :goto_2

    .line 149
    :cond_5
    const/4 p1, 0x0

    .line 150
    :goto_2
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object p1

    .line 154
    iget-object v6, p0, Lcom/apple/android/music/utils/p0$a;->h:Ljava/lang/String;

    .line 155
    .line 156
    invoke-virtual {v6, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 157
    .line 158
    .line 159
    move-result p1

    .line 160
    if-eqz p1, :cond_7

    .line 161
    .line 162
    invoke-interface {v5}, Lai/k;->getValue()Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    move-result-object p1

    .line 166
    check-cast p1, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    .line 167
    .line 168
    iget v2, p0, Lcom/apple/android/music/utils/p0$a;->j:I

    .line 169
    .line 170
    invoke-virtual {p1, v2}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->getLyricLineIndex(I)Ljava/lang/Integer;

    .line 171
    .line 172
    .line 173
    move-result-object p1

    .line 174
    if-eqz p1, :cond_9

    .line 175
    .line 176
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 177
    .line 178
    .line 179
    move-result p1

    .line 180
    iget-object v2, p0, Lcom/apple/android/music/utils/p0$a;->k:Landroidx/recyclerview/widget/RecyclerView;

    .line 181
    .line 182
    invoke-virtual {v2}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$f;

    .line 183
    .line 184
    .line 185
    move-result-object v4

    .line 186
    if-eqz v4, :cond_9

    .line 187
    .line 188
    int-to-long v5, p1

    .line 189
    iput-object v2, p0, Lcom/apple/android/music/utils/p0$a;->a:Ljava/lang/Object;

    .line 190
    .line 191
    iget-object v7, p0, Lcom/apple/android/music/utils/p0$a;->l:Lcom/apple/android/music/player/fragment/S;

    .line 192
    .line 193
    iput-object v7, p0, Lcom/apple/android/music/utils/p0$a;->b:Lcom/apple/android/music/player/fragment/S;

    .line 194
    .line 195
    iput v1, p0, Lcom/apple/android/music/utils/p0$a;->c:I

    .line 196
    .line 197
    iput p1, p0, Lcom/apple/android/music/utils/p0$a;->d:I

    .line 198
    .line 199
    iput v3, p0, Lcom/apple/android/music/utils/p0$a;->e:I

    .line 200
    .line 201
    invoke-static {v4, v5, v6, p0}, Lcom/apple/android/music/common/views/G;->c(Landroidx/recyclerview/widget/RecyclerView$f;JLgi/i;)Ljava/lang/Object;

    .line 202
    .line 203
    .line 204
    move-result-object p0

    .line 205
    if-ne p0, v0, :cond_6

    .line 206
    .line 207
    goto :goto_4

    .line 208
    :cond_6
    move v0, p1

    .line 209
    move-object v1, v7

    .line 210
    move-object p1, p0

    .line 211
    move-object p0, v2

    .line 212
    :goto_3
    check-cast p1, Ljava/lang/Number;

    .line 213
    .line 214
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 215
    .line 216
    .line 217
    new-instance p1, Lcom/apple/android/music/utils/p0$a$d;

    .line 218
    .line 219
    invoke-direct {p1, p0, v0, v1}, Lcom/apple/android/music/utils/p0$a$d;-><init>(Landroidx/recyclerview/widget/RecyclerView;ILoi/l;)V

    .line 220
    .line 221
    .line 222
    invoke-static {p0, p1}, Lx2/t;->a(Landroid/view/View;Ljava/lang/Runnable;)Lx2/t;

    .line 223
    .line 224
    .line 225
    goto :goto_6

    .line 226
    :cond_7
    iput-object v5, p0, Lcom/apple/android/music/utils/p0$a;->a:Ljava/lang/Object;

    .line 227
    .line 228
    iput v1, p0, Lcom/apple/android/music/utils/p0$a;->c:I

    .line 229
    .line 230
    iput v2, p0, Lcom/apple/android/music/utils/p0$a;->e:I

    .line 231
    .line 232
    const-wide/16 v6, 0x1f4

    .line 233
    .line 234
    invoke-static {v6, v7, p0}, LNj/S;->b(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 235
    .line 236
    .line 237
    move-result-object p1

    .line 238
    if-ne p1, v0, :cond_8

    .line 239
    .line 240
    :goto_4
    return-object v0

    .line 241
    :cond_8
    :goto_5
    add-int/lit8 p1, v1, -0x1

    .line 242
    .line 243
    goto/16 :goto_0

    .line 244
    .line 245
    :cond_9
    :goto_6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 246
    .line 247
    return-object p0
.end method
