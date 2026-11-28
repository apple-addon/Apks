.class public Landroidx/paging/a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lai/d;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/paging/a$a;,
        Landroidx/paging/a$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field public final a:Ld5/b;

.field public final b:Landroidx/recyclerview/widget/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/recyclerview/widget/c<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final c:Ljava/util/concurrent/CopyOnWriteArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/CopyOnWriteArrayList<",
            "Landroidx/paging/a$b<",
            "TT;>;>;"
        }
    .end annotation
.end field

.field public d:Landroidx/paging/T;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/T<",
            "TT;>;"
        }
    .end annotation
.end field

.field public e:Landroidx/paging/T;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/T<",
            "TT;>;"
        }
    .end annotation
.end field

.field public f:I

.field public final g:Landroidx/paging/c;

.field public final h:Landroidx/paging/b;

.field public final i:Ljava/util/concurrent/CopyOnWriteArrayList;

.field public final j:Landroidx/paging/d;


# direct methods
.method public constructor <init>(LT4/Y;Landroidx/recyclerview/widget/m$e;)V
    .locals 2
    .annotation runtime Lai/d;
    .end annotation

    const-string v0, "diffCallback"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-direct {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    iput-object v0, p0, Landroidx/paging/a;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 3
    new-instance v0, Landroidx/paging/c;

    invoke-direct {v0, p0}, Landroidx/paging/c;-><init>(Landroidx/paging/a;)V

    iput-object v0, p0, Landroidx/paging/a;->g:Landroidx/paging/c;

    .line 4
    new-instance v1, Landroidx/paging/b;

    invoke-direct {v1, v0}, Landroidx/paging/b;-><init>(Landroidx/paging/c;)V

    iput-object v1, p0, Landroidx/paging/a;->h:Landroidx/paging/b;

    .line 5
    new-instance v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-direct {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    iput-object v0, p0, Landroidx/paging/a;->i:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 6
    new-instance v0, Landroidx/paging/d;

    invoke-direct {v0, p0}, Landroidx/paging/d;-><init>(Landroidx/paging/a;)V

    iput-object v0, p0, Landroidx/paging/a;->j:Landroidx/paging/d;

    .line 7
    new-instance v0, Landroidx/recyclerview/widget/b;

    invoke-direct {v0, p1}, Landroidx/recyclerview/widget/b;-><init>(Landroidx/recyclerview/widget/RecyclerView$f;)V

    .line 8
    iput-object v0, p0, Landroidx/paging/a;->a:Ld5/b;

    .line 9
    sget-object p1, Landroidx/recyclerview/widget/c$a;->a:Ljava/lang/Object;

    monitor-enter p1

    .line 10
    :try_start_0
    sget-object v0, Landroidx/recyclerview/widget/c$a;->b:Ljava/util/concurrent/ExecutorService;

    if-nez v0, :cond_0

    const/4 v0, 0x2

    .line 11
    invoke-static {v0}, Ljava/util/concurrent/Executors;->newFixedThreadPool(I)Ljava/util/concurrent/ExecutorService;

    move-result-object v0

    sput-object v0, Landroidx/recyclerview/widget/c$a;->b:Ljava/util/concurrent/ExecutorService;

    goto :goto_0

    :catchall_0
    move-exception p0

    goto :goto_1

    .line 12
    :cond_0
    :goto_0
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    sget-object p1, Landroidx/recyclerview/widget/c$a;->b:Ljava/util/concurrent/ExecutorService;

    .line 14
    new-instance v0, Landroidx/recyclerview/widget/c;

    const/4 v1, 0x0

    invoke-direct {v0, v1, p1, p2}, Landroidx/recyclerview/widget/c;-><init>(Lo6/a;Ljava/util/concurrent/Executor;Landroidx/recyclerview/widget/m$e;)V

    .line 15
    iput-object v0, p0, Landroidx/paging/a;->b:Landroidx/recyclerview/widget/c;

    return-void

    .line 16
    :goto_1
    :try_start_1
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p0
.end method

.method public constructor <init>(Lo6/d;Landroidx/recyclerview/widget/c;)V
    .locals 2
    .annotation runtime Lai/d;
    .end annotation

    .line 17
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 18
    new-instance v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-direct {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    iput-object v0, p0, Landroidx/paging/a;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 19
    new-instance v0, Landroidx/paging/c;

    invoke-direct {v0, p0}, Landroidx/paging/c;-><init>(Landroidx/paging/a;)V

    iput-object v0, p0, Landroidx/paging/a;->g:Landroidx/paging/c;

    .line 20
    new-instance v1, Landroidx/paging/b;

    invoke-direct {v1, v0}, Landroidx/paging/b;-><init>(Landroidx/paging/c;)V

    iput-object v1, p0, Landroidx/paging/a;->h:Landroidx/paging/b;

    .line 21
    new-instance v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-direct {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    iput-object v0, p0, Landroidx/paging/a;->i:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 22
    new-instance v0, Landroidx/paging/d;

    invoke-direct {v0, p0}, Landroidx/paging/d;-><init>(Landroidx/paging/a;)V

    iput-object v0, p0, Landroidx/paging/a;->j:Landroidx/paging/d;

    .line 23
    iput-object p1, p0, Landroidx/paging/a;->a:Ld5/b;

    .line 24
    iput-object p2, p0, Landroidx/paging/a;->b:Landroidx/recyclerview/widget/c;

    return-void
.end method


# virtual methods
.method public final a()Landroidx/paging/T;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/paging/T<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/paging/a;->e:Landroidx/paging/T;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Landroidx/paging/a;->d:Landroidx/paging/T;

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    return-object v0
.end method

.method public final b()Ld5/b;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/paging/a;->a:Ld5/b;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    const-string p0, "updateCallback"

    .line 7
    .line 8
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    throw p0
.end method

.method public final c(Landroidx/paging/T;Landroidx/paging/T;)V
    .locals 1

    .line 1
    iget-object p0, p0, Landroidx/paging/a;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Landroidx/paging/a$b;

    .line 18
    .line 19
    invoke-interface {v0, p1, p2}, Landroidx/paging/a$b;->a(Landroidx/paging/T;Landroidx/paging/T;)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    return-void
.end method

.method public final d(Landroidx/paging/T;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/T<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    iget v0, p0, Landroidx/paging/a;->f:I

    .line 2
    .line 3
    add-int/lit8 v5, v0, 0x1

    .line 4
    .line 5
    iput v5, p0, Landroidx/paging/a;->f:I

    .line 6
    .line 7
    iget-object v0, p0, Landroidx/paging/a;->d:Landroidx/paging/T;

    .line 8
    .line 9
    if-ne p1, v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    const/4 v1, 0x0

    .line 13
    const-string v2, "listener"

    .line 14
    .line 15
    iget-object v3, p0, Landroidx/paging/a;->h:Landroidx/paging/b;

    .line 16
    .line 17
    iget-object v4, p0, Landroidx/paging/a;->j:Landroidx/paging/d;

    .line 18
    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    instance-of v6, p1, Landroidx/paging/q;

    .line 22
    .line 23
    if-eqz v6, :cond_1

    .line 24
    .line 25
    invoke-virtual {v0, v4}, Landroidx/paging/T;->B(Landroidx/paging/T$b;)V

    .line 26
    .line 27
    .line 28
    invoke-static {v3, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    iget-object p1, v0, Landroidx/paging/T;->j:Ljava/util/ArrayList;

    .line 32
    .line 33
    new-instance v0, LT4/X;

    .line 34
    .line 35
    invoke-direct {v0, v3}, LT4/X;-><init>(Landroidx/paging/b;)V

    .line 36
    .line 37
    .line 38
    invoke-static {p1, v0}, Lbi/s;->K(Ljava/util/List;Loi/l;)Z

    .line 39
    .line 40
    .line 41
    sget-object p1, LT4/D;->REFRESH:LT4/D;

    .line 42
    .line 43
    sget-object v0, Landroidx/paging/x$b;->b:Landroidx/paging/x$b;

    .line 44
    .line 45
    iget-object p0, p0, Landroidx/paging/a;->g:Landroidx/paging/c;

    .line 46
    .line 47
    invoke-virtual {p0, p1, v0}, Landroidx/paging/T$e;->b(LT4/D;Landroidx/paging/x;)V

    .line 48
    .line 49
    .line 50
    sget-object p1, LT4/D;->PREPEND:LT4/D;

    .line 51
    .line 52
    new-instance v0, Landroidx/paging/x$c;

    .line 53
    .line 54
    invoke-direct {v0, v1}, Landroidx/paging/x;-><init>(Z)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p0, p1, v0}, Landroidx/paging/T$e;->b(LT4/D;Landroidx/paging/x;)V

    .line 58
    .line 59
    .line 60
    sget-object p1, LT4/D;->APPEND:LT4/D;

    .line 61
    .line 62
    new-instance v0, Landroidx/paging/x$c;

    .line 63
    .line 64
    invoke-direct {v0, v1}, Landroidx/paging/x;-><init>(Z)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {p0, p1, v0}, Landroidx/paging/T$e;->b(LT4/D;Landroidx/paging/x;)V

    .line 68
    .line 69
    .line 70
    return-void

    .line 71
    :cond_1
    invoke-virtual {p0}, Landroidx/paging/a;->a()Landroidx/paging/T;

    .line 72
    .line 73
    .line 74
    move-result-object v6

    .line 75
    const/4 v7, 0x0

    .line 76
    if-nez p1, :cond_5

    .line 77
    .line 78
    invoke-virtual {p0}, Landroidx/paging/a;->a()Landroidx/paging/T;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    if-eqz p1, :cond_2

    .line 83
    .line 84
    iget-object p1, p1, Landroidx/paging/T;->d:Landroidx/paging/V;

    .line 85
    .line 86
    invoke-virtual {p1}, Landroidx/paging/V;->getSize()I

    .line 87
    .line 88
    .line 89
    move-result p1

    .line 90
    goto :goto_0

    .line 91
    :cond_2
    move p1, v1

    .line 92
    :goto_0
    if-eqz v0, :cond_3

    .line 93
    .line 94
    invoke-virtual {v0, v4}, Landroidx/paging/T;->B(Landroidx/paging/T$b;)V

    .line 95
    .line 96
    .line 97
    invoke-static {v3, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    iget-object v0, v0, Landroidx/paging/T;->j:Ljava/util/ArrayList;

    .line 101
    .line 102
    new-instance v2, LT4/X;

    .line 103
    .line 104
    invoke-direct {v2, v3}, LT4/X;-><init>(Landroidx/paging/b;)V

    .line 105
    .line 106
    .line 107
    invoke-static {v0, v2}, Lbi/s;->K(Ljava/util/List;Loi/l;)Z

    .line 108
    .line 109
    .line 110
    iput-object v7, p0, Landroidx/paging/a;->d:Landroidx/paging/T;

    .line 111
    .line 112
    goto :goto_1

    .line 113
    :cond_3
    iget-object v0, p0, Landroidx/paging/a;->e:Landroidx/paging/T;

    .line 114
    .line 115
    if-eqz v0, :cond_4

    .line 116
    .line 117
    iput-object v7, p0, Landroidx/paging/a;->e:Landroidx/paging/T;

    .line 118
    .line 119
    :cond_4
    :goto_1
    invoke-virtual {p0}, Landroidx/paging/a;->b()Ld5/b;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    invoke-interface {v0, v1, p1}, Ld5/b;->b(II)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {p0, v6, v7}, Landroidx/paging/a;->c(Landroidx/paging/T;Landroidx/paging/T;)V

    .line 127
    .line 128
    .line 129
    return-void

    .line 130
    :cond_5
    invoke-virtual {p0}, Landroidx/paging/a;->a()Landroidx/paging/T;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    if-nez v0, :cond_6

    .line 135
    .line 136
    iput-object p1, p0, Landroidx/paging/a;->d:Landroidx/paging/T;

    .line 137
    .line 138
    invoke-static {v3, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    iget-object v0, p1, Landroidx/paging/T;->j:Ljava/util/ArrayList;

    .line 142
    .line 143
    sget-object v2, LT4/V;->a:LT4/V;

    .line 144
    .line 145
    invoke-static {v0, v2}, Lbi/s;->K(Ljava/util/List;Loi/l;)Z

    .line 146
    .line 147
    .line 148
    new-instance v2, Ljava/lang/ref/WeakReference;

    .line 149
    .line 150
    invoke-direct {v2, v3}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 151
    .line 152
    .line 153
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 154
    .line 155
    .line 156
    invoke-virtual {p1, v3}, Landroidx/paging/T;->e(Landroidx/paging/b;)V

    .line 157
    .line 158
    .line 159
    invoke-virtual {p1, v4}, Landroidx/paging/T;->d(Landroidx/paging/T$b;)V

    .line 160
    .line 161
    .line 162
    invoke-virtual {p0}, Landroidx/paging/a;->b()Ld5/b;

    .line 163
    .line 164
    .line 165
    move-result-object v0

    .line 166
    iget-object v2, p1, Landroidx/paging/T;->d:Landroidx/paging/V;

    .line 167
    .line 168
    invoke-virtual {v2}, Landroidx/paging/V;->getSize()I

    .line 169
    .line 170
    .line 171
    move-result v2

    .line 172
    invoke-interface {v0, v1, v2}, Ld5/b;->a(II)V

    .line 173
    .line 174
    .line 175
    invoke-virtual {p0, v7, p1}, Landroidx/paging/a;->c(Landroidx/paging/T;Landroidx/paging/T;)V

    .line 176
    .line 177
    .line 178
    return-void

    .line 179
    :cond_6
    iget-object v0, p0, Landroidx/paging/a;->d:Landroidx/paging/T;

    .line 180
    .line 181
    if-eqz v0, :cond_8

    .line 182
    .line 183
    invoke-virtual {v0, v4}, Landroidx/paging/T;->B(Landroidx/paging/T$b;)V

    .line 184
    .line 185
    .line 186
    invoke-static {v3, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 187
    .line 188
    .line 189
    iget-object v1, v0, Landroidx/paging/T;->j:Ljava/util/ArrayList;

    .line 190
    .line 191
    new-instance v2, LT4/X;

    .line 192
    .line 193
    invoke-direct {v2, v3}, LT4/X;-><init>(Landroidx/paging/b;)V

    .line 194
    .line 195
    .line 196
    invoke-static {v1, v2}, Lbi/s;->K(Ljava/util/List;Loi/l;)Z

    .line 197
    .line 198
    .line 199
    invoke-virtual {v0}, Landroidx/paging/T;->r()Z

    .line 200
    .line 201
    .line 202
    move-result v1

    .line 203
    if-eqz v1, :cond_7

    .line 204
    .line 205
    goto :goto_2

    .line 206
    :cond_7
    new-instance v1, Landroidx/paging/m0;

    .line 207
    .line 208
    invoke-direct {v1, v0}, Landroidx/paging/m0;-><init>(Landroidx/paging/T;)V

    .line 209
    .line 210
    .line 211
    move-object v0, v1

    .line 212
    :goto_2
    iput-object v0, p0, Landroidx/paging/a;->e:Landroidx/paging/T;

    .line 213
    .line 214
    iput-object v7, p0, Landroidx/paging/a;->d:Landroidx/paging/T;

    .line 215
    .line 216
    :cond_8
    iget-object v2, p0, Landroidx/paging/a;->e:Landroidx/paging/T;

    .line 217
    .line 218
    if-eqz v2, :cond_a

    .line 219
    .line 220
    iget-object v0, p0, Landroidx/paging/a;->d:Landroidx/paging/T;

    .line 221
    .line 222
    if-nez v0, :cond_a

    .line 223
    .line 224
    invoke-virtual {p1}, Landroidx/paging/T;->r()Z

    .line 225
    .line 226
    .line 227
    move-result v0

    .line 228
    if-eqz v0, :cond_9

    .line 229
    .line 230
    move-object v3, p1

    .line 231
    goto :goto_3

    .line 232
    :cond_9
    new-instance v0, Landroidx/paging/m0;

    .line 233
    .line 234
    invoke-direct {v0, p1}, Landroidx/paging/m0;-><init>(Landroidx/paging/T;)V

    .line 235
    .line 236
    .line 237
    move-object v3, v0

    .line 238
    :goto_3
    new-instance v7, Landroidx/paging/h0;

    .line 239
    .line 240
    invoke-direct {v7}, Landroidx/paging/h0;-><init>()V

    .line 241
    .line 242
    .line 243
    invoke-virtual {p1, v7}, Landroidx/paging/T;->d(Landroidx/paging/T$b;)V

    .line 244
    .line 245
    .line 246
    iget-object v0, p0, Landroidx/paging/a;->b:Landroidx/recyclerview/widget/c;

    .line 247
    .line 248
    iget-object v0, v0, Landroidx/recyclerview/widget/c;->b:Ljava/util/concurrent/Executor;

    .line 249
    .line 250
    new-instance v1, LT4/a;

    .line 251
    .line 252
    move-object v4, p0

    .line 253
    move-object v6, p1

    .line 254
    invoke-direct/range {v1 .. v7}, LT4/a;-><init>(Landroidx/paging/T;Landroidx/paging/T;Landroidx/paging/a;ILandroidx/paging/T;Landroidx/paging/h0;)V

    .line 255
    .line 256
    .line 257
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 258
    .line 259
    .line 260
    return-void

    .line 261
    :cond_a
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 262
    .line 263
    const-string p1, "must be in snapshot state to diff"

    .line 264
    .line 265
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 266
    .line 267
    .line 268
    throw p0
.end method
