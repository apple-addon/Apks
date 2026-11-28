.class public final LJ6/q$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/g;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LJ6/q;->save()Lzh/m;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "R:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LDh/g;"
    }
.end annotation


# instance fields
.field public final synthetic a:LJ6/q;


# direct methods
.method public constructor <init>(LJ6/q;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ6/q$a;->a:LJ6/q;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    check-cast p1, Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionSRef;

    .line 2
    .line 3
    const-string v0, "s"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, LJ6/q$a;->a:LJ6/q;

    .line 9
    .line 10
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p1}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    iget-object p1, p0, LJ6/q;->j:Ljava/util/concurrent/ExecutorService;

    .line 21
    .line 22
    invoke-interface {p1}, Ljava/util/concurrent/ExecutorService;->shutdown()V

    .line 23
    .line 24
    .line 25
    :try_start_0
    sget-object v0, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 26
    .line 27
    const-wide/16 v1, 0x1e

    .line 28
    .line 29
    invoke-interface {p1, v1, v2, v0}, Ljava/util/concurrent/ExecutorService;->awaitTermination(JLjava/util/concurrent/TimeUnit;)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-nez v0, :cond_0

    .line 34
    .line 35
    invoke-interface {p1}, Ljava/util/concurrent/ExecutorService;->shutdownNow()Ljava/util/List;
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :catch_0
    invoke-interface {p1}, Ljava/util/concurrent/ExecutorService;->shutdownNow()Ljava/util/List;

    .line 40
    .line 41
    .line 42
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-virtual {p1}, Ljava/lang/Thread;->interrupt()V

    .line 47
    .line 48
    .line 49
    :cond_0
    :goto_0
    iget-object p1, p0, LJ6/q;->m:LJ6/d;

    .line 50
    .line 51
    iget-object v0, p1, LJ6/d;->a:LJ6/b;

    .line 52
    .line 53
    iget-object v1, v0, LJ6/b;->a:Ljava/util/List;

    .line 54
    .line 55
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 56
    .line 57
    .line 58
    move-result v2

    .line 59
    iget-object v3, v0, LJ6/b;->b:Ljava/util/List;

    .line 60
    .line 61
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 62
    .line 63
    .line 64
    move-result v4

    .line 65
    iget-object v0, v0, LJ6/b;->d:Ljava/util/List;

    .line 66
    .line 67
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 68
    .line 69
    .line 70
    move-result v0

    .line 71
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 72
    .line 73
    .line 74
    move-result v5

    .line 75
    if-ne v5, v2, :cond_4

    .line 76
    .line 77
    if-ne v4, v0, :cond_4

    .line 78
    .line 79
    invoke-interface {v3}, Ljava/util/List;->listIterator()Ljava/util/ListIterator;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    const/4 v2, 0x0

    .line 84
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 85
    .line 86
    .line 87
    move-result v3

    .line 88
    if-eqz v3, :cond_3

    .line 89
    .line 90
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object v3

    .line 94
    check-cast v3, Ljava/lang/Number;

    .line 95
    .line 96
    invoke-virtual {v3}, Ljava/lang/Number;->longValue()J

    .line 97
    .line 98
    .line 99
    move-result-wide v3

    .line 100
    const-wide/16 v5, 0x0

    .line 101
    .line 102
    cmp-long v3, v3, v5

    .line 103
    .line 104
    if-nez v3, :cond_2

    .line 105
    .line 106
    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v3

    .line 110
    check-cast v3, Ljava/lang/String;

    .line 111
    .line 112
    const-string v4, "storeId"

    .line 113
    .line 114
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    iget-object v4, p1, LJ6/d;->a:LJ6/b;

    .line 118
    .line 119
    iget-object v4, v4, LJ6/b;->e:LJ6/r;

    .line 120
    .line 121
    invoke-virtual {v4, v3}, LJ6/r;->a(Ljava/lang/String;)J

    .line 122
    .line 123
    .line 124
    move-result-wide v3

    .line 125
    cmp-long v5, v3, v5

    .line 126
    .line 127
    if-lez v5, :cond_1

    .line 128
    .line 129
    invoke-interface {v0}, Ljava/util/ListIterator;->remove()V

    .line 130
    .line 131
    .line 132
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 133
    .line 134
    .line 135
    move-result-object v3

    .line 136
    invoke-interface {v0, v3}, Ljava/util/ListIterator;->add(Ljava/lang/Object;)V

    .line 137
    .line 138
    .line 139
    goto :goto_2

    .line 140
    :cond_1
    new-instance p0, Ljava/lang/RuntimeException;

    .line 141
    .line 142
    const-string p1, "We must have a pid by now  "

    .line 143
    .line 144
    invoke-static {v3, v4, p1}, LC3/J;->b(JLjava/lang/String;)Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object p1

    .line 148
    invoke-direct {p0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 149
    .line 150
    .line 151
    throw p0

    .line 152
    :cond_2
    :goto_2
    add-int/lit8 v2, v2, 0x1

    .line 153
    .line 154
    goto :goto_1

    .line 155
    :cond_3
    sget-object v0, LI6/E;->g:Ljava/util/List;

    .line 156
    .line 157
    iget-object v0, p0, LJ6/q;->e:LE5/b;

    .line 158
    .line 159
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 160
    .line 161
    .line 162
    iget-object p1, p1, LJ6/d;->a:LJ6/b;

    .line 163
    .line 164
    iget-object v5, p1, LJ6/b;->b:Ljava/util/List;

    .line 165
    .line 166
    iget-object v2, p0, LJ6/q;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionSRef;

    .line 167
    .line 168
    const-string v1, "playlistSessionSRef"

    .line 169
    .line 170
    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 171
    .line 172
    .line 173
    iget-object v3, p0, LJ6/q;->c:Lcom/apple/android/medialibrary/library/a;

    .line 174
    .line 175
    const-string v1, "stateProvider"

    .line 176
    .line 177
    invoke-static {v3, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 178
    .line 179
    .line 180
    const-string v1, "persistentIDsToSave"

    .line 181
    .line 182
    invoke-static {v5, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 183
    .line 184
    .line 185
    iget-object v6, p1, LJ6/b;->d:Ljava/util/List;

    .line 186
    .line 187
    const-string p1, "playlistItemsToSave"

    .line 188
    .line 189
    invoke-static {v6, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 190
    .line 191
    .line 192
    new-instance v1, LI6/E;

    .line 193
    .line 194
    iget-object p1, v0, LE5/b;->a:Ljava/lang/Object;

    .line 195
    .line 196
    check-cast p1, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 197
    .line 198
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 199
    .line 200
    .line 201
    move-result v4

    .line 202
    invoke-direct/range {v1 .. v6}, LI6/E;-><init>(Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionSRef;Lcom/apple/android/medialibrary/library/a;ILjava/util/List;Ljava/util/List;)V

    .line 203
    .line 204
    .line 205
    sget-object p1, LI6/V;->e:Ljava/util/concurrent/ExecutorService;

    .line 206
    .line 207
    sget-object v0, LWh/a;->a:LOh/o;

    .line 208
    .line 209
    new-instance v0, LOh/d;

    .line 210
    .line 211
    invoke-direct {v0, p1}, LOh/d;-><init>(Ljava/util/concurrent/Executor;)V

    .line 212
    .line 213
    .line 214
    invoke-virtual {v1, v0}, Lzh/m;->l(Lzh/l;)LMh/o;

    .line 215
    .line 216
    .line 217
    move-result-object p1

    .line 218
    new-instance v0, LG6/i;

    .line 219
    .line 220
    iget-object p0, p0, LJ6/q;->d:LE6/a;

    .line 221
    .line 222
    invoke-direct {v0, v1, p0}, LG6/i;-><init>(LD6/a;LE6/a;)V

    .line 223
    .line 224
    .line 225
    new-instance v2, LMh/f;

    .line 226
    .line 227
    invoke-direct {v2, p1, v0}, LMh/f;-><init>(Lzh/m;LG6/i;)V

    .line 228
    .line 229
    .line 230
    new-instance p1, LG6/h;

    .line 231
    .line 232
    invoke-direct {p1, v1, p0}, LG6/h;-><init>(LD6/a;LE6/a;)V

    .line 233
    .line 234
    .line 235
    new-instance v0, LMh/d;

    .line 236
    .line 237
    invoke-direct {v0, v2, p1}, LMh/d;-><init>(Lzh/m;LDh/a;)V

    .line 238
    .line 239
    .line 240
    new-instance p1, LG6/j;

    .line 241
    .line 242
    invoke-direct {p1, v1, p0}, LG6/j;-><init>(LD6/a;LE6/a;)V

    .line 243
    .line 244
    .line 245
    new-instance p0, LMh/g;

    .line 246
    .line 247
    invoke-direct {p0, v0, p1}, LMh/g;-><init>(Lzh/m;LG6/j;)V

    .line 248
    .line 249
    .line 250
    return-object p0

    .line 251
    :cond_4
    new-instance p0, Ljava/lang/RuntimeException;

    .line 252
    .line 253
    const-string p1, "Trying to save but sizes of ids do not match "

    .line 254
    .line 255
    invoke-direct {p0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 256
    .line 257
    .line 258
    throw p0
.end method
