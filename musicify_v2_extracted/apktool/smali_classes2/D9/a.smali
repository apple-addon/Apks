.class public final LD9/a;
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
    c = "com.apple.android.music.medialibrary.actions.AddToLibraryMLAction$addToLibrary$1"
    f = "AddToLibraryMLAction.kt"
    l = {
        0x7b
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Lcom/apple/android/music/medialibrary/actions/AddToLibraryMLAction;

.field public b:LD9/d;

.field public c:Lcom/apple/android/music/model/BaseContentItem;

.field public d:I

.field public final synthetic e:Lcom/apple/android/music/medialibrary/actions/AddToLibraryMLAction;

.field public final synthetic f:LD9/d;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/medialibrary/actions/AddToLibraryMLAction;LD9/d;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p1, p0, LD9/a;->e:Lcom/apple/android/music/medialibrary/actions/AddToLibraryMLAction;

    .line 2
    .line 3
    iput-object p2, p0, LD9/a;->f:LD9/d;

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
    new-instance p1, LD9/a;

    .line 2
    .line 3
    iget-object v0, p0, LD9/a;->f:LD9/d;

    .line 4
    .line 5
    iget-object p0, p0, LD9/a;->e:Lcom/apple/android/music/medialibrary/actions/AddToLibraryMLAction;

    .line 6
    .line 7
    invoke-direct {p1, p0, v0, p2}, LD9/a;-><init>(Lcom/apple/android/music/medialibrary/actions/AddToLibraryMLAction;LD9/d;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, LD9/a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LD9/a;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LD9/a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, LD9/a;->d:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    const/4 v3, 0x0

    .line 7
    if-eqz v1, :cond_1

    .line 8
    .line 9
    if-ne v1, v2, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, LD9/a;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 12
    .line 13
    iget-object v1, p0, LD9/a;->b:LD9/d;

    .line 14
    .line 15
    iget-object p0, p0, LD9/a;->a:Lcom/apple/android/music/medialibrary/actions/AddToLibraryMLAction;

    .line 16
    .line 17
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 22
    .line 23
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 24
    .line 25
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    throw p0

    .line 29
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    iget-object p1, p0, LD9/a;->e:Lcom/apple/android/music/medialibrary/actions/AddToLibraryMLAction;

    .line 33
    .line 34
    iget-object v1, p1, Lcom/apple/android/music/medialibrary/actions/AddToLibraryMLAction;->g:Lcom/apple/android/music/model/BaseContentItem;

    .line 35
    .line 36
    if-eqz v1, :cond_7

    .line 37
    .line 38
    invoke-virtual {v1}, Lcom/apple/android/music/model/BaseContentItem;->getContentType()I

    .line 39
    .line 40
    .line 41
    move-result v4

    .line 42
    iget-object v5, p0, LD9/a;->f:LD9/d;

    .line 43
    .line 44
    const/16 v6, 0x1e

    .line 45
    .line 46
    if-eq v4, v6, :cond_2

    .line 47
    .line 48
    invoke-virtual {v1}, Lcom/apple/android/music/model/BaseContentItem;->getContentType()I

    .line 49
    .line 50
    .line 51
    move-result v4

    .line 52
    const/16 v6, 0x1b

    .line 53
    .line 54
    if-ne v4, v6, :cond_5

    .line 55
    .line 56
    :cond_2
    sget-object v4, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 57
    .line 58
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 59
    .line 60
    .line 61
    move-result-object v4

    .line 62
    iput-object p1, p0, LD9/a;->a:Lcom/apple/android/music/medialibrary/actions/AddToLibraryMLAction;

    .line 63
    .line 64
    iput-object v5, p0, LD9/a;->b:LD9/d;

    .line 65
    .line 66
    iput-object v1, p0, LD9/a;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 67
    .line 68
    iput v2, p0, LD9/a;->d:I

    .line 69
    .line 70
    invoke-static {v1, v4, v3, v3, p0}, Lcom/apple/android/music/utils/i;->b(Lcom/apple/android/music/model/CollectionItemView;Landroid/content/Context;ZZLgi/c;)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    if-ne p0, v0, :cond_3

    .line 75
    .line 76
    return-object v0

    .line 77
    :cond_3
    move-object v0, p1

    .line 78
    move-object p1, p0

    .line 79
    move-object p0, v0

    .line 80
    move-object v0, v1

    .line 81
    move-object v1, v5

    .line 82
    :goto_0
    check-cast p1, Ljava/lang/Boolean;

    .line 83
    .line 84
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 85
    .line 86
    .line 87
    move-result p1

    .line 88
    if-nez p1, :cond_4

    .line 89
    .line 90
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    new-instance v0, Lcom/apple/android/music/shows/ShowDownloadShowsMoviesRatingDialog;

    .line 95
    .line 96
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 97
    .line 98
    .line 99
    invoke-virtual {p1, v0}, Llh/b;->f(Ljava/lang/Object;)V

    .line 100
    .line 101
    .line 102
    iput-boolean v3, p0, LD9/q;->e:Z

    .line 103
    .line 104
    :try_start_0
    new-instance p0, Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 105
    .line 106
    invoke-direct {p0}, Lcom/apple/android/medialibrary/results/SVMediaError;-><init>()V

    .line 107
    .line 108
    .line 109
    invoke-interface {v1, p0}, LDh/e;->accept(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 110
    .line 111
    .line 112
    :catchall_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 113
    .line 114
    return-object p0

    .line 115
    :cond_4
    move-object v5, v1

    .line 116
    move-object v1, v0

    .line 117
    :cond_5
    new-instance p0, Ljava/util/ArrayList;

    .line 118
    .line 119
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 120
    .line 121
    .line 122
    invoke-virtual {p0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 123
    .line 124
    .line 125
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 126
    .line 127
    .line 128
    move-result-object p1

    .line 129
    if-eqz p1, :cond_7

    .line 130
    .line 131
    check-cast p1, Lcom/apple/android/medialibrary/library/a;

    .line 132
    .line 133
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 134
    .line 135
    .line 136
    move-result v0

    .line 137
    if-eqz v0, :cond_6

    .line 138
    .line 139
    iget-object v0, p1, Lcom/apple/android/medialibrary/library/a;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 140
    .line 141
    new-instance v1, LI6/e;

    .line 142
    .line 143
    iget-object v3, p1, Lcom/apple/android/medialibrary/library/a;->e:LE5/b;

    .line 144
    .line 145
    iget-object v3, v3, LE5/b;->a:Ljava/lang/Object;

    .line 146
    .line 147
    check-cast v3, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 148
    .line 149
    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 150
    .line 151
    .line 152
    move-result v3

    .line 153
    const-string v4, "e"

    .line 154
    .line 155
    invoke-direct {v1, v3, v4, p1}, LI6/V;-><init>(ILjava/lang/String;LG6/g;)V

    .line 156
    .line 157
    .line 158
    iput-object v0, v1, LI6/e;->f:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 159
    .line 160
    iput-object p0, v1, LI6/e;->g:Ljava/util/ArrayList;

    .line 161
    .line 162
    iput-boolean v2, v1, LI6/e;->h:Z

    .line 163
    .line 164
    sget-object p0, LI6/V;->e:Ljava/util/concurrent/ExecutorService;

    .line 165
    .line 166
    sget-object v0, LWh/a;->a:LOh/o;

    .line 167
    .line 168
    new-instance v0, LOh/d;

    .line 169
    .line 170
    invoke-direct {v0, p0}, LOh/d;-><init>(Ljava/util/concurrent/Executor;)V

    .line 171
    .line 172
    .line 173
    invoke-virtual {v1, v0}, Lzh/m;->l(Lzh/l;)LMh/o;

    .line 174
    .line 175
    .line 176
    move-result-object p0

    .line 177
    new-instance v0, LG6/i;

    .line 178
    .line 179
    iget-object p1, p1, Lcom/apple/android/medialibrary/library/a;->d:LE6/a;

    .line 180
    .line 181
    invoke-direct {v0, v1, p1}, LG6/i;-><init>(LD6/a;LE6/a;)V

    .line 182
    .line 183
    .line 184
    new-instance v2, LMh/f;

    .line 185
    .line 186
    invoke-direct {v2, p0, v0}, LMh/f;-><init>(Lzh/m;LG6/i;)V

    .line 187
    .line 188
    .line 189
    new-instance p0, LG6/h;

    .line 190
    .line 191
    invoke-direct {p0, v1, p1}, LG6/h;-><init>(LD6/a;LE6/a;)V

    .line 192
    .line 193
    .line 194
    new-instance v0, LMh/d;

    .line 195
    .line 196
    invoke-direct {v0, v2, p0}, LMh/d;-><init>(Lzh/m;LDh/a;)V

    .line 197
    .line 198
    .line 199
    new-instance p0, LG6/j;

    .line 200
    .line 201
    invoke-direct {p0, v1, p1}, LG6/j;-><init>(LD6/a;LE6/a;)V

    .line 202
    .line 203
    .line 204
    new-instance p1, LMh/g;

    .line 205
    .line 206
    invoke-direct {p1, v0, p0}, LMh/g;-><init>(Lzh/m;LG6/j;)V

    .line 207
    .line 208
    .line 209
    goto :goto_1

    .line 210
    :cond_6
    new-instance p0, LA6/b;

    .line 211
    .line 212
    new-instance v0, Ljava/lang/StringBuilder;

    .line 213
    .line 214
    const-string v1, "addToLibrary error, state = "

    .line 215
    .line 216
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 217
    .line 218
    .line 219
    iget-object p1, p1, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 220
    .line 221
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 222
    .line 223
    .line 224
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 225
    .line 226
    .line 227
    move-result-object p1

    .line 228
    invoke-direct {p0, p1}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 229
    .line 230
    .line 231
    invoke-static {p0}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 232
    .line 233
    .line 234
    move-result-object p1

    .line 235
    :goto_1
    sget-object p0, LD9/a$a;->a:LD9/a$a;

    .line 236
    .line 237
    invoke-virtual {p1, p0}, Lzh/m;->h(LDh/g;)LMh/l;

    .line 238
    .line 239
    .line 240
    move-result-object p0

    .line 241
    new-instance p1, Lcom/apple/android/music/common/D0;

    .line 242
    .line 243
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 244
    .line 245
    .line 246
    invoke-virtual {p1}, Lcom/apple/android/music/common/D0;->a()Lcom/apple/android/music/common/D0$a;

    .line 247
    .line 248
    .line 249
    move-result-object p1

    .line 250
    invoke-virtual {p0, v5, p1}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 251
    .line 252
    .line 253
    :cond_7
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 254
    .line 255
    return-object p0
.end method
