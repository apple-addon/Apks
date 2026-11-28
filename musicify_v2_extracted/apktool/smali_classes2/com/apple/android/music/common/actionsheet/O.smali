.class public final Lcom/apple/android/music/common/actionsheet/O;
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
    c = "com.apple.android.music.common.actionsheet.PlaylistSortFragment$changeSortDescriptor$2"
    f = "PlaylistSortFragment.kt"
    l = {
        0x7c,
        0x80
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:LM6/d;

.field public final synthetic c:I

.field public final synthetic d:LN6/l$b;

.field public final synthetic e:Lcom/apple/android/music/common/actionsheet/M;


# direct methods
.method public constructor <init>(LM6/d;ILN6/l$b;Lcom/apple/android/music/common/actionsheet/M;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM6/d;",
            "I",
            "LN6/l$b;",
            "Lcom/apple/android/music/common/actionsheet/M;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/common/actionsheet/O;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/O;->b:LM6/d;

    .line 2
    .line 3
    iput p2, p0, Lcom/apple/android/music/common/actionsheet/O;->c:I

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/common/actionsheet/O;->d:LN6/l$b;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/android/music/common/actionsheet/O;->e:Lcom/apple/android/music/common/actionsheet/M;

    .line 8
    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p5}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 6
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
    new-instance v0, Lcom/apple/android/music/common/actionsheet/O;

    .line 2
    .line 3
    iget-object v3, p0, Lcom/apple/android/music/common/actionsheet/O;->d:LN6/l$b;

    .line 4
    .line 5
    iget-object v4, p0, Lcom/apple/android/music/common/actionsheet/O;->e:Lcom/apple/android/music/common/actionsheet/M;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/common/actionsheet/O;->b:LM6/d;

    .line 8
    .line 9
    iget v2, p0, Lcom/apple/android/music/common/actionsheet/O;->c:I

    .line 10
    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/common/actionsheet/O;-><init>(LM6/d;ILN6/l$b;Lcom/apple/android/music/common/actionsheet/M;Lkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/common/actionsheet/O;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/common/actionsheet/O;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/actionsheet/O;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Lcom/apple/android/music/common/actionsheet/O;->a:I

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    const/4 v3, 0x1

    .line 7
    if-eqz v1, :cond_2

    .line 8
    .line 9
    if-eq v1, v3, :cond_1

    .line 10
    .line 11
    if-ne v1, v2, :cond_0

    .line 12
    .line 13
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    goto/16 :goto_3

    .line 17
    .line 18
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 19
    .line 20
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 21
    .line 22
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p0

    .line 26
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    goto/16 :goto_1

    .line 30
    .line 31
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    if-nez p1, :cond_3

    .line 39
    .line 40
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 41
    .line 42
    return-object p0

    .line 43
    :cond_3
    iget-object v6, p0, Lcom/apple/android/music/common/actionsheet/O;->b:LM6/d;

    .line 44
    .line 45
    move-object v9, p1

    .line 46
    check-cast v9, Lcom/apple/android/medialibrary/library/a;

    .line 47
    .line 48
    invoke-virtual {v9}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    if-eqz p1, :cond_4

    .line 53
    .line 54
    sget p1, LI6/k;->j:I

    .line 55
    .line 56
    iget-object v5, v9, Lcom/apple/android/medialibrary/library/a;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 57
    .line 58
    const-string p1, "library"

    .line 59
    .line 60
    invoke-static {v5, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    const-string p1, "sortOrdering"

    .line 64
    .line 65
    iget-object v8, p0, Lcom/apple/android/music/common/actionsheet/O;->d:LN6/l$b;

    .line 66
    .line 67
    invoke-static {v8, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    const-string p1, "idGenerator"

    .line 71
    .line 72
    iget-object v1, v9, Lcom/apple/android/medialibrary/library/a;->e:LE5/b;

    .line 73
    .line 74
    invoke-static {v1, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    new-instance v4, LI6/k;

    .line 78
    .line 79
    iget-object p1, v1, LE5/b;->a:Ljava/lang/Object;

    .line 80
    .line 81
    check-cast p1, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 82
    .line 83
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 84
    .line 85
    .line 86
    move-result v10

    .line 87
    iget v7, p0, Lcom/apple/android/music/common/actionsheet/O;->c:I

    .line 88
    .line 89
    invoke-direct/range {v4 .. v10}, LI6/k;-><init>(Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;LM6/d;ILN6/l$b;Lcom/apple/android/medialibrary/library/a;I)V

    .line 90
    .line 91
    .line 92
    sget-object p1, LI6/V;->e:Ljava/util/concurrent/ExecutorService;

    .line 93
    .line 94
    sget-object v1, LWh/a;->a:LOh/o;

    .line 95
    .line 96
    new-instance v1, LOh/d;

    .line 97
    .line 98
    invoke-direct {v1, p1}, LOh/d;-><init>(Ljava/util/concurrent/Executor;)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {v4, v1}, Lzh/m;->l(Lzh/l;)LMh/o;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    new-instance v1, LG6/i;

    .line 106
    .line 107
    iget-object v5, v9, Lcom/apple/android/medialibrary/library/a;->d:LE6/a;

    .line 108
    .line 109
    invoke-direct {v1, v4, v5}, LG6/i;-><init>(LD6/a;LE6/a;)V

    .line 110
    .line 111
    .line 112
    new-instance v6, LMh/f;

    .line 113
    .line 114
    invoke-direct {v6, p1, v1}, LMh/f;-><init>(Lzh/m;LG6/i;)V

    .line 115
    .line 116
    .line 117
    new-instance p1, LG6/h;

    .line 118
    .line 119
    invoke-direct {p1, v4, v5}, LG6/h;-><init>(LD6/a;LE6/a;)V

    .line 120
    .line 121
    .line 122
    new-instance v1, LMh/d;

    .line 123
    .line 124
    invoke-direct {v1, v6, p1}, LMh/d;-><init>(Lzh/m;LDh/a;)V

    .line 125
    .line 126
    .line 127
    new-instance p1, LG6/j;

    .line 128
    .line 129
    invoke-direct {p1, v4, v5}, LG6/j;-><init>(LD6/a;LE6/a;)V

    .line 130
    .line 131
    .line 132
    new-instance v4, LMh/g;

    .line 133
    .line 134
    invoke-direct {v4, v1, p1}, LMh/g;-><init>(Lzh/m;LG6/j;)V

    .line 135
    .line 136
    .line 137
    goto :goto_0

    .line 138
    :cond_4
    new-instance p1, LA6/b;

    .line 139
    .line 140
    new-instance v1, Ljava/lang/StringBuilder;

    .line 141
    .line 142
    const-string v4, "changePlaylistSortDescriptor error, state = "

    .line 143
    .line 144
    invoke-direct {v1, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 145
    .line 146
    .line 147
    iget-object v4, v9, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 148
    .line 149
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 150
    .line 151
    .line 152
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object v1

    .line 156
    invoke-direct {p1, v1}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 157
    .line 158
    .line 159
    invoke-static {p1}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 160
    .line 161
    .line 162
    move-result-object v4

    .line 163
    :goto_0
    iput v3, p0, Lcom/apple/android/music/common/actionsheet/O;->a:I

    .line 164
    .line 165
    invoke-static {v4, p0}, Lcom/apple/android/music/utils/P0;->a(Lzh/m;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object p1

    .line 169
    if-ne p1, v0, :cond_5

    .line 170
    .line 171
    goto :goto_2

    .line 172
    :cond_5
    :goto_1
    const-string v1, "toSuspendable(...)"

    .line 173
    .line 174
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 175
    .line 176
    .line 177
    check-cast p1, Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 178
    .line 179
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 180
    .line 181
    .line 182
    move-result-object p1

    .line 183
    sget-object v1, Lcom/apple/android/medialibrary/results/SVMediaError$a;->NoError:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 184
    .line 185
    if-ne p1, v1, :cond_6

    .line 186
    .line 187
    sget-object p1, LNj/Y;->a:LXj/c;

    .line 188
    .line 189
    sget-object p1, LUj/q;->a:LOj/e;

    .line 190
    .line 191
    new-instance v1, Lcom/apple/android/music/common/actionsheet/O$a;

    .line 192
    .line 193
    iget-object v3, p0, Lcom/apple/android/music/common/actionsheet/O;->e:Lcom/apple/android/music/common/actionsheet/M;

    .line 194
    .line 195
    const/4 v4, 0x0

    .line 196
    invoke-direct {v1, v3, v4}, Lcom/apple/android/music/common/actionsheet/O$a;-><init>(Lcom/apple/android/music/common/actionsheet/M;Lkotlin/coroutines/Continuation;)V

    .line 197
    .line 198
    .line 199
    iput v2, p0, Lcom/apple/android/music/common/actionsheet/O;->a:I

    .line 200
    .line 201
    invoke-static {p1, v1, p0}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 202
    .line 203
    .line 204
    move-result-object p0

    .line 205
    if-ne p0, v0, :cond_6

    .line 206
    .line 207
    :goto_2
    return-object v0

    .line 208
    :cond_6
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 209
    .line 210
    return-object p0
.end method
