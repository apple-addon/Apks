.class public final Lcom/apple/android/music/library2/J$c;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/library2/J;->l(Z)V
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
    c = "com.apple.android.music.library2.LibraryTopNavigationFragment$initializePageContent$1"
    f = "LibraryTopNavigationFragment.kt"
    l = {
        0x2e1,
        0x2f4,
        0x2f4,
        0x2f4
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Ljava/lang/Object;

.field public b:Ljava/lang/Object;

.field public c:I

.field public synthetic d:Ljava/lang/Object;

.field public final synthetic e:Lcom/apple/android/music/common/BaseActivityFragment;

.field public final synthetic f:Z


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library2/J;ZLkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/library2/J;",
            "Z",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/library2/J$c;",
            ">;)V"
        }
    .end annotation

    .line 1
    check-cast p1, Lcom/apple/android/music/common/BaseActivityFragment;

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/library2/J$c;->e:Lcom/apple/android/music/common/BaseActivityFragment;

    .line 4
    .line 5
    iput-boolean p2, p0, Lcom/apple/android/music/library2/J$c;->f:Z

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p3}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 2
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
    new-instance v0, Lcom/apple/android/music/library2/J$c;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/library2/J$c;->e:Lcom/apple/android/music/common/BaseActivityFragment;

    .line 4
    .line 5
    iget-boolean p0, p0, Lcom/apple/android/music/library2/J$c;->f:Z

    .line 6
    .line 7
    invoke-direct {v0, v1, p0, p2}, Lcom/apple/android/music/library2/J$c;-><init>(Lcom/apple/android/music/library2/J;ZLkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, Lcom/apple/android/music/library2/J$c;->d:Ljava/lang/Object;

    .line 11
    .line 12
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/library2/J$c;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/library2/J$c;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/library2/J$c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/library2/J$c;->c:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/library2/J$c;->e:Lcom/apple/android/music/common/BaseActivityFragment;

    .line 6
    .line 7
    const/4 v3, 0x3

    .line 8
    const/4 v4, 0x4

    .line 9
    const/4 v5, 0x2

    .line 10
    const/4 v6, 0x1

    .line 11
    iget-boolean v7, p0, Lcom/apple/android/music/library2/J$c;->f:Z

    .line 12
    .line 13
    if-eqz v1, :cond_4

    .line 14
    .line 15
    if-eq v1, v6, :cond_3

    .line 16
    .line 17
    if-eq v1, v5, :cond_2

    .line 18
    .line 19
    if-eq v1, v3, :cond_1

    .line 20
    .line 21
    if-ne v1, v4, :cond_0

    .line 22
    .line 23
    iget-object v0, p0, Lcom/apple/android/music/library2/J$c;->b:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast v0, Ljava/util/List;

    .line 26
    .line 27
    iget-object v1, p0, Lcom/apple/android/music/library2/J$c;->a:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast v1, Lcom/apple/android/medialibrary/results/l;

    .line 30
    .line 31
    iget-object p0, p0, Lcom/apple/android/music/library2/J$c;->d:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast p0, Lcom/apple/android/music/library2/LibraryViewModel;

    .line 34
    .line 35
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    goto/16 :goto_4

    .line 39
    .line 40
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 41
    .line 42
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 43
    .line 44
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw p0

    .line 48
    :cond_1
    iget-object v1, p0, Lcom/apple/android/music/library2/J$c;->b:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast v1, Lcom/apple/android/medialibrary/results/l;

    .line 51
    .line 52
    iget-object v3, p0, Lcom/apple/android/music/library2/J$c;->a:Ljava/lang/Object;

    .line 53
    .line 54
    check-cast v3, Lcom/apple/android/music/library2/LibraryViewModel;

    .line 55
    .line 56
    iget-object v5, p0, Lcom/apple/android/music/library2/J$c;->d:Ljava/lang/Object;

    .line 57
    .line 58
    check-cast v5, LNj/N;

    .line 59
    .line 60
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    move-object v10, v3

    .line 64
    move-object v3, v1

    .line 65
    move-object v1, v10

    .line 66
    goto/16 :goto_2

    .line 67
    .line 68
    :cond_2
    iget-object v1, p0, Lcom/apple/android/music/library2/J$c;->b:Ljava/lang/Object;

    .line 69
    .line 70
    check-cast v1, Lcom/apple/android/music/library2/LibraryViewModel;

    .line 71
    .line 72
    iget-object v5, p0, Lcom/apple/android/music/library2/J$c;->a:Ljava/lang/Object;

    .line 73
    .line 74
    check-cast v5, LNj/N;

    .line 75
    .line 76
    iget-object v6, p0, Lcom/apple/android/music/library2/J$c;->d:Ljava/lang/Object;

    .line 77
    .line 78
    check-cast v6, LNj/N;

    .line 79
    .line 80
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    goto/16 :goto_1

    .line 84
    .line 85
    :cond_3
    iget-object v1, p0, Lcom/apple/android/music/library2/J$c;->d:Ljava/lang/Object;

    .line 86
    .line 87
    check-cast v1, LNj/G;

    .line 88
    .line 89
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 90
    .line 91
    .line 92
    goto :goto_0

    .line 93
    :cond_4
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    iget-object p1, p0, Lcom/apple/android/music/library2/J$c;->d:Ljava/lang/Object;

    .line 97
    .line 98
    move-object v1, p1

    .line 99
    check-cast v1, LNj/G;

    .line 100
    .line 101
    invoke-interface {v2}, Lcom/apple/android/music/library2/J;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    iput-object v1, p0, Lcom/apple/android/music/library2/J$c;->d:Ljava/lang/Object;

    .line 106
    .line 107
    iput v6, p0, Lcom/apple/android/music/library2/J$c;->c:I

    .line 108
    .line 109
    invoke-virtual {p1, p0}, Lcom/apple/android/music/library2/LibraryViewModel;->isLibraryEmpty(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    if-ne p1, v0, :cond_5

    .line 114
    .line 115
    goto/16 :goto_3

    .line 116
    .line 117
    :cond_5
    :goto_0
    check-cast p1, Ljava/lang/Boolean;

    .line 118
    .line 119
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 120
    .line 121
    .line 122
    move-result p1

    .line 123
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 124
    .line 125
    .line 126
    invoke-interface {v2}, Lcom/apple/android/music/library2/J;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 127
    .line 128
    .line 129
    move-result-object v6

    .line 130
    invoke-virtual {v6}, Lcom/apple/android/music/library2/LibraryViewModel;->isDownloadedMusicMode()Z

    .line 131
    .line 132
    .line 133
    invoke-interface {v2}, Lcom/apple/android/music/library2/J;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 134
    .line 135
    .line 136
    move-result-object v6

    .line 137
    invoke-virtual {v6}, Lcom/apple/android/music/library2/LibraryViewModel;->hasDownloadedContent()Z

    .line 138
    .line 139
    .line 140
    if-nez v7, :cond_6

    .line 141
    .line 142
    invoke-interface {v2}, Lcom/apple/android/music/library2/J;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 143
    .line 144
    .line 145
    move-result-object v6

    .line 146
    invoke-virtual {v6}, Lcom/apple/android/music/library2/LibraryViewModel;->isDownloadedMusicMode()Z

    .line 147
    .line 148
    .line 149
    move-result v6

    .line 150
    if-eqz v6, :cond_6

    .line 151
    .line 152
    invoke-interface {v2}, Lcom/apple/android/music/library2/J;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 153
    .line 154
    .line 155
    move-result-object v6

    .line 156
    invoke-virtual {v6}, Lcom/apple/android/music/library2/LibraryViewModel;->hasDownloadedContent()Z

    .line 157
    .line 158
    .line 159
    move-result v6

    .line 160
    if-nez v6, :cond_6

    .line 161
    .line 162
    invoke-interface {v2}, Lcom/apple/android/music/library2/J;->finish()V

    .line 163
    .line 164
    .line 165
    goto/16 :goto_5

    .line 166
    .line 167
    :cond_6
    invoke-interface {v2}, Lcom/apple/android/music/library2/J;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 168
    .line 169
    .line 170
    move-result-object v6

    .line 171
    invoke-virtual {v6, p1, v7}, Lcom/apple/android/music/library2/LibraryViewModel;->getUserSelectedSectionHeaders(ZZ)Ljava/util/List;

    .line 172
    .line 173
    .line 174
    move-result-object v6

    .line 175
    invoke-static {v6}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    if-eqz p1, :cond_7

    .line 179
    .line 180
    invoke-interface {v2}, Lcom/apple/android/music/library2/J;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 181
    .line 182
    .line 183
    move-result-object p0

    .line 184
    invoke-virtual {p0, v6, v7}, Lcom/apple/android/music/library2/LibraryViewModel;->initializeEmptyLibraryPage(Ljava/util/List;Z)V

    .line 185
    .line 186
    .line 187
    goto :goto_5

    .line 188
    :cond_7
    new-instance p1, Lcom/apple/android/music/library2/J$c$a;

    .line 189
    .line 190
    const/4 v8, 0x0

    .line 191
    invoke-direct {p1, v2, v6, v7, v8}, Lcom/apple/android/music/library2/J$c$a;-><init>(Lcom/apple/android/music/library2/J;Ljava/util/List;ZLkotlin/coroutines/Continuation;)V

    .line 192
    .line 193
    .line 194
    invoke-static {v1, v8, v8, p1, v3}, LNj/g;->a(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/O;

    .line 195
    .line 196
    .line 197
    move-result-object v6

    .line 198
    new-instance p1, Lcom/apple/android/music/library2/J$c$c;

    .line 199
    .line 200
    invoke-direct {p1, v2, v8}, Lcom/apple/android/music/library2/J$c$c;-><init>(Lcom/apple/android/music/library2/J;Lkotlin/coroutines/Continuation;)V

    .line 201
    .line 202
    .line 203
    invoke-static {v1, v8, v8, p1, v3}, LNj/g;->a(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/O;

    .line 204
    .line 205
    .line 206
    move-result-object p1

    .line 207
    new-instance v9, Lcom/apple/android/music/library2/J$c$b;

    .line 208
    .line 209
    invoke-direct {v9, v2, v8}, Lcom/apple/android/music/library2/J$c$b;-><init>(Lcom/apple/android/music/library2/J;Lkotlin/coroutines/Continuation;)V

    .line 210
    .line 211
    .line 212
    invoke-static {v1, v8, v8, v9, v3}, LNj/g;->a(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/O;

    .line 213
    .line 214
    .line 215
    move-result-object v1

    .line 216
    invoke-interface {v2}, Lcom/apple/android/music/library2/J;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 217
    .line 218
    .line 219
    move-result-object v8

    .line 220
    iput-object v6, p0, Lcom/apple/android/music/library2/J$c;->d:Ljava/lang/Object;

    .line 221
    .line 222
    iput-object p1, p0, Lcom/apple/android/music/library2/J$c;->a:Ljava/lang/Object;

    .line 223
    .line 224
    iput-object v8, p0, Lcom/apple/android/music/library2/J$c;->b:Ljava/lang/Object;

    .line 225
    .line 226
    iput v5, p0, Lcom/apple/android/music/library2/J$c;->c:I

    .line 227
    .line 228
    invoke-virtual {v1, p0}, LNj/x0;->O(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 229
    .line 230
    .line 231
    move-result-object v1

    .line 232
    if-ne v1, v0, :cond_8

    .line 233
    .line 234
    goto :goto_3

    .line 235
    :cond_8
    move-object v5, p1

    .line 236
    move-object p1, v1

    .line 237
    move-object v1, v8

    .line 238
    :goto_1
    check-cast p1, Lcom/apple/android/medialibrary/results/l;

    .line 239
    .line 240
    iput-object v5, p0, Lcom/apple/android/music/library2/J$c;->d:Ljava/lang/Object;

    .line 241
    .line 242
    iput-object v1, p0, Lcom/apple/android/music/library2/J$c;->a:Ljava/lang/Object;

    .line 243
    .line 244
    iput-object p1, p0, Lcom/apple/android/music/library2/J$c;->b:Ljava/lang/Object;

    .line 245
    .line 246
    iput v3, p0, Lcom/apple/android/music/library2/J$c;->c:I

    .line 247
    .line 248
    invoke-interface {v6, p0}, LNj/N;->l(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 249
    .line 250
    .line 251
    move-result-object v3

    .line 252
    if-ne v3, v0, :cond_9

    .line 253
    .line 254
    goto :goto_3

    .line 255
    :cond_9
    move-object v10, v3

    .line 256
    move-object v3, p1

    .line 257
    move-object p1, v10

    .line 258
    :goto_2
    check-cast p1, Ljava/util/List;

    .line 259
    .line 260
    iput-object v1, p0, Lcom/apple/android/music/library2/J$c;->d:Ljava/lang/Object;

    .line 261
    .line 262
    iput-object v3, p0, Lcom/apple/android/music/library2/J$c;->a:Ljava/lang/Object;

    .line 263
    .line 264
    iput-object p1, p0, Lcom/apple/android/music/library2/J$c;->b:Ljava/lang/Object;

    .line 265
    .line 266
    iput v4, p0, Lcom/apple/android/music/library2/J$c;->c:I

    .line 267
    .line 268
    invoke-interface {v5, p0}, LNj/N;->l(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 269
    .line 270
    .line 271
    move-result-object p0

    .line 272
    if-ne p0, v0, :cond_a

    .line 273
    .line 274
    :goto_3
    return-object v0

    .line 275
    :cond_a
    move-object v0, p1

    .line 276
    move-object p1, p0

    .line 277
    move-object p0, v1

    .line 278
    move-object v1, v3

    .line 279
    :goto_4
    check-cast p1, Lcom/apple/android/medialibrary/results/l;

    .line 280
    .line 281
    invoke-virtual {p0, v1, v0, p1, v7}, Lcom/apple/android/music/library2/LibraryViewModel;->loadEntirePageContents(Lcom/apple/android/medialibrary/results/l;Ljava/util/List;Lcom/apple/android/medialibrary/results/l;Z)V

    .line 282
    .line 283
    .line 284
    :goto_5
    invoke-interface {v2}, Lcom/apple/android/music/library2/J;->g0()V

    .line 285
    .line 286
    .line 287
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 288
    .line 289
    return-object p0
.end method
