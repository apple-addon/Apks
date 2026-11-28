.class public final LK2/m;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LK2/i;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LK2/m$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LK2/i<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final a:LK2/P;

.field public final b:LK2/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LK2/c<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final c:LNj/G;

.field public final d:LQj/m0;

.field public final e:LZj/c;

.field public f:I

.field public g:LNj/J0;

.field public final h:LK2/K;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LK2/K;"
        }
    .end annotation
.end field

.field public final i:LK2/m$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LK2/m<",
            "TT;>.a;"
        }
    .end annotation
.end field

.field public final j:Lai/t;

.field public final k:Lai/t;

.field public final l:LK2/g0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LK2/g0<",
            "LK2/Z$a<",
            "TT;>;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LK2/P;Ljava/util/List;LK2/c;LNj/G;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LK2/m;->a:LK2/P;

    .line 5
    .line 6
    iput-object p3, p0, LK2/m;->b:LK2/c;

    .line 7
    .line 8
    iput-object p4, p0, LK2/m;->c:LNj/G;

    .line 9
    .line 10
    new-instance p1, LK2/o;

    .line 11
    .line 12
    const/4 p3, 0x0

    .line 13
    invoke-direct {p1, p0, p3}, LK2/o;-><init>(LK2/m;Lkotlin/coroutines/Continuation;)V

    .line 14
    .line 15
    .line 16
    new-instance v0, LQj/m0;

    .line 17
    .line 18
    invoke-direct {v0, p1}, LQj/m0;-><init>(Loi/p;)V

    .line 19
    .line 20
    .line 21
    iput-object v0, p0, LK2/m;->d:LQj/m0;

    .line 22
    .line 23
    invoke-static {}, LZj/d;->a()LZj/c;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    iput-object p1, p0, LK2/m;->e:LZj/c;

    .line 28
    .line 29
    new-instance p1, LK2/K;

    .line 30
    .line 31
    invoke-direct {p1}, LK2/K;-><init>()V

    .line 32
    .line 33
    .line 34
    iput-object p1, p0, LK2/m;->h:LK2/K;

    .line 35
    .line 36
    new-instance p1, LK2/m$a;

    .line 37
    .line 38
    invoke-direct {p1, p0, p2}, LK2/m$a;-><init>(LK2/m;Ljava/util/List;)V

    .line 39
    .line 40
    .line 41
    iput-object p1, p0, LK2/m;->i:LK2/m$a;

    .line 42
    .line 43
    new-instance p1, LK2/C;

    .line 44
    .line 45
    invoke-direct {p1, p0}, LK2/C;-><init>(LK2/m;)V

    .line 46
    .line 47
    .line 48
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    iput-object p1, p0, LK2/m;->j:Lai/t;

    .line 53
    .line 54
    new-instance p1, LK2/n;

    .line 55
    .line 56
    invoke-direct {p1, p0}, LK2/n;-><init>(LK2/m;)V

    .line 57
    .line 58
    .line 59
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    iput-object p1, p0, LK2/m;->k:Lai/t;

    .line 64
    .line 65
    new-instance p1, LK2/g0;

    .line 66
    .line 67
    new-instance p2, LK2/F;

    .line 68
    .line 69
    invoke-direct {p2, p0}, LK2/F;-><init>(LK2/m;)V

    .line 70
    .line 71
    .line 72
    new-instance v0, LK2/H;

    .line 73
    .line 74
    invoke-direct {v0, p0, p3}, LK2/H;-><init>(LK2/m;Lkotlin/coroutines/Continuation;)V

    .line 75
    .line 76
    .line 77
    sget-object p3, LK2/G;->a:LK2/G;

    .line 78
    .line 79
    invoke-direct {p1, p4, p2, p3, v0}, LK2/g0;-><init>(LNj/G;LK2/F;LK2/G;LK2/H;)V

    .line 80
    .line 81
    .line 82
    iput-object p1, p0, LK2/m;->l:LK2/g0;

    .line 83
    .line 84
    return-void
.end method

.method public static final b(LK2/m;Lgi/c;)Ljava/lang/Object;
    .locals 4

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    instance-of v0, p1, LK2/p;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    move-object v0, p1

    .line 9
    check-cast v0, LK2/p;

    .line 10
    .line 11
    iget v1, v0, LK2/p;->e:I

    .line 12
    .line 13
    const/high16 v2, -0x80000000

    .line 14
    .line 15
    and-int v3, v1, v2

    .line 16
    .line 17
    if-eqz v3, :cond_0

    .line 18
    .line 19
    sub-int/2addr v1, v2

    .line 20
    iput v1, v0, LK2/p;->e:I

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    new-instance v0, LK2/p;

    .line 24
    .line 25
    invoke-direct {v0, p0, p1}, LK2/p;-><init>(LK2/m;Lgi/c;)V

    .line 26
    .line 27
    .line 28
    :goto_0
    iget-object p1, v0, LK2/p;->c:Ljava/lang/Object;

    .line 29
    .line 30
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 31
    .line 32
    iget v2, v0, LK2/p;->e:I

    .line 33
    .line 34
    const/4 v3, 0x1

    .line 35
    if-eqz v2, :cond_2

    .line 36
    .line 37
    if-ne v2, v3, :cond_1

    .line 38
    .line 39
    iget-object p0, v0, LK2/p;->b:LZj/c;

    .line 40
    .line 41
    iget-object v0, v0, LK2/p;->a:LK2/m;

    .line 42
    .line 43
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    move-object p1, p0

    .line 47
    move-object p0, v0

    .line 48
    goto :goto_1

    .line 49
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 50
    .line 51
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 52
    .line 53
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw p0

    .line 57
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    iput-object p0, v0, LK2/p;->a:LK2/m;

    .line 61
    .line 62
    iget-object p1, p0, LK2/m;->e:LZj/c;

    .line 63
    .line 64
    iput-object p1, v0, LK2/p;->b:LZj/c;

    .line 65
    .line 66
    iput v3, v0, LK2/p;->e:I

    .line 67
    .line 68
    invoke-virtual {p1, v0}, LZj/c;->a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    if-ne v0, v1, :cond_3

    .line 73
    .line 74
    return-object v1

    .line 75
    :cond_3
    :goto_1
    const/4 v0, 0x0

    .line 76
    :try_start_0
    iget v1, p0, LK2/m;->f:I

    .line 77
    .line 78
    add-int/lit8 v1, v1, -0x1

    .line 79
    .line 80
    iput v1, p0, LK2/m;->f:I

    .line 81
    .line 82
    if-nez v1, :cond_5

    .line 83
    .line 84
    iget-object v1, p0, LK2/m;->g:LNj/J0;

    .line 85
    .line 86
    if-eqz v1, :cond_4

    .line 87
    .line 88
    invoke-virtual {v1, v0}, LNj/x0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 89
    .line 90
    .line 91
    :cond_4
    iput-object v0, p0, LK2/m;->g:LNj/J0;

    .line 92
    .line 93
    goto :goto_2

    .line 94
    :catchall_0
    move-exception p0

    .line 95
    goto :goto_3

    .line 96
    :cond_5
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 97
    .line 98
    invoke-interface {p1, v0}, LZj/a;->b(Ljava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 102
    .line 103
    return-object p0

    .line 104
    :goto_3
    invoke-interface {p1, v0}, LZj/a;->b(Ljava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    throw p0
.end method

.method public static final c(LK2/m;LK2/Z$a;Lgi/c;)Ljava/lang/Object;
    .locals 9

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    instance-of v0, p2, LK2/r;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    move-object v0, p2

    .line 9
    check-cast v0, LK2/r;

    .line 10
    .line 11
    iget v1, v0, LK2/r;->f:I

    .line 12
    .line 13
    const/high16 v2, -0x80000000

    .line 14
    .line 15
    and-int v3, v1, v2

    .line 16
    .line 17
    if-eqz v3, :cond_0

    .line 18
    .line 19
    sub-int/2addr v1, v2

    .line 20
    iput v1, v0, LK2/r;->f:I

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    new-instance v0, LK2/r;

    .line 24
    .line 25
    invoke-direct {v0, p0, p2}, LK2/r;-><init>(LK2/m;Lgi/c;)V

    .line 26
    .line 27
    .line 28
    :goto_0
    iget-object p2, v0, LK2/r;->d:Ljava/lang/Object;

    .line 29
    .line 30
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 31
    .line 32
    iget v2, v0, LK2/r;->f:I

    .line 33
    .line 34
    const/4 v3, 0x0

    .line 35
    const/4 v4, 0x3

    .line 36
    const/4 v5, 0x2

    .line 37
    const/4 v6, 0x1

    .line 38
    if-eqz v2, :cond_4

    .line 39
    .line 40
    if-eq v2, v6, :cond_3

    .line 41
    .line 42
    if-eq v2, v5, :cond_2

    .line 43
    .line 44
    if-ne v2, v4, :cond_1

    .line 45
    .line 46
    iget-object p0, v0, LK2/r;->a:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast p0, LNj/r;

    .line 49
    .line 50
    :goto_1
    :try_start_0
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 51
    .line 52
    .line 53
    goto/16 :goto_8

    .line 54
    .line 55
    :catchall_0
    move-exception p1

    .line 56
    goto/16 :goto_7

    .line 57
    .line 58
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 59
    .line 60
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 61
    .line 62
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    throw p0

    .line 66
    :cond_2
    iget-object p0, v0, LK2/r;->c:LNj/s;

    .line 67
    .line 68
    iget-object p1, v0, LK2/r;->b:LK2/m;

    .line 69
    .line 70
    iget-object v2, v0, LK2/r;->a:Ljava/lang/Object;

    .line 71
    .line 72
    check-cast v2, LK2/Z$a;

    .line 73
    .line 74
    :try_start_1
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 75
    .line 76
    .line 77
    move-object p2, p0

    .line 78
    move-object p0, p1

    .line 79
    move-object p1, v2

    .line 80
    goto :goto_5

    .line 81
    :cond_3
    iget-object p0, v0, LK2/r;->a:Ljava/lang/Object;

    .line 82
    .line 83
    check-cast p0, LNj/r;

    .line 84
    .line 85
    goto :goto_1

    .line 86
    :cond_4
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    iget-object p2, p1, LK2/Z$a;->b:LNj/s;

    .line 90
    .line 91
    :try_start_2
    iget-object v2, p0, LK2/m;->h:LK2/K;

    .line 92
    .line 93
    invoke-virtual {v2}, LK2/K;->a()LK2/k0;

    .line 94
    .line 95
    .line 96
    move-result-object v2

    .line 97
    instance-of v7, v2, LK2/d;

    .line 98
    .line 99
    if-eqz v7, :cond_6

    .line 100
    .line 101
    iget-object v2, p1, LK2/Z$a;->a:Loi/p;

    .line 102
    .line 103
    iget-object p1, p1, LK2/Z$a;->d:Lei/e;

    .line 104
    .line 105
    iput-object p2, v0, LK2/r;->a:Ljava/lang/Object;

    .line 106
    .line 107
    iput v6, v0, LK2/r;->f:I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 108
    .line 109
    :try_start_3
    invoke-virtual {p0}, LK2/m;->g()LK2/Y;

    .line 110
    .line 111
    .line 112
    move-result-object v4

    .line 113
    new-instance v5, LK2/D;

    .line 114
    .line 115
    invoke-direct {v5, p0, p1, v2, v3}, LK2/D;-><init>(LK2/m;Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)V

    .line 116
    .line 117
    .line 118
    invoke-interface {v4, v5, v0}, LK2/Y;->c(Loi/l;Lgi/c;)Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 122
    if-ne p0, v1, :cond_5

    .line 123
    .line 124
    goto :goto_6

    .line 125
    :cond_5
    move-object v8, p2

    .line 126
    move-object p2, p0

    .line 127
    move-object p0, v8

    .line 128
    goto :goto_8

    .line 129
    :goto_2
    move-object p1, p0

    .line 130
    goto :goto_3

    .line 131
    :catchall_1
    move-exception p0

    .line 132
    goto :goto_2

    .line 133
    :goto_3
    move-object p0, p2

    .line 134
    goto :goto_7

    .line 135
    :catchall_2
    move-exception p1

    .line 136
    goto :goto_3

    .line 137
    :cond_6
    :try_start_4
    instance-of v7, v2, LK2/a0;

    .line 138
    .line 139
    if-eqz v7, :cond_7

    .line 140
    .line 141
    goto :goto_4

    .line 142
    :cond_7
    instance-of v6, v2, LK2/n0;

    .line 143
    .line 144
    :goto_4
    if-eqz v6, :cond_a

    .line 145
    .line 146
    iget-object v6, p1, LK2/Z$a;->c:LK2/k0;

    .line 147
    .line 148
    if-ne v2, v6, :cond_9

    .line 149
    .line 150
    iput-object p1, v0, LK2/r;->a:Ljava/lang/Object;

    .line 151
    .line 152
    iput-object p0, v0, LK2/r;->b:LK2/m;

    .line 153
    .line 154
    iput-object p2, v0, LK2/r;->c:LNj/s;

    .line 155
    .line 156
    iput v5, v0, LK2/r;->f:I

    .line 157
    .line 158
    invoke-virtual {p0, v0}, LK2/m;->h(Lgi/c;)Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    move-result-object v2

    .line 162
    if-ne v2, v1, :cond_8

    .line 163
    .line 164
    goto :goto_6

    .line 165
    :cond_8
    :goto_5
    iget-object v2, p1, LK2/Z$a;->a:Loi/p;

    .line 166
    .line 167
    iget-object p1, p1, LK2/Z$a;->d:Lei/e;

    .line 168
    .line 169
    iput-object p2, v0, LK2/r;->a:Ljava/lang/Object;

    .line 170
    .line 171
    iput-object v3, v0, LK2/r;->b:LK2/m;

    .line 172
    .line 173
    iput-object v3, v0, LK2/r;->c:LNj/s;

    .line 174
    .line 175
    iput v4, v0, LK2/r;->f:I
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 176
    .line 177
    :try_start_5
    invoke-virtual {p0}, LK2/m;->g()LK2/Y;

    .line 178
    .line 179
    .line 180
    move-result-object v4

    .line 181
    new-instance v5, LK2/D;

    .line 182
    .line 183
    invoke-direct {v5, p0, p1, v2, v3}, LK2/D;-><init>(LK2/m;Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)V

    .line 184
    .line 185
    .line 186
    invoke-interface {v4, v5, v0}, LK2/Y;->c(Loi/l;Lgi/c;)Ljava/lang/Object;

    .line 187
    .line 188
    .line 189
    move-result-object p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 190
    if-ne p0, v1, :cond_5

    .line 191
    .line 192
    :goto_6
    return-object v1

    .line 193
    :catchall_3
    move-exception p0

    .line 194
    goto :goto_2

    .line 195
    :cond_9
    :try_start_6
    const-string p0, "null cannot be cast to non-null type androidx.datastore.core.ReadException<T of androidx.datastore.core.DataStoreImpl.handleUpdate$lambda$2>"

    .line 196
    .line 197
    invoke-static {v2, p0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 198
    .line 199
    .line 200
    check-cast v2, LK2/a0;

    .line 201
    .line 202
    iget-object p0, v2, LK2/a0;->b:Ljava/lang/Throwable;

    .line 203
    .line 204
    throw p0

    .line 205
    :cond_a
    instance-of p0, v2, LK2/W;

    .line 206
    .line 207
    if-eqz p0, :cond_b

    .line 208
    .line 209
    check-cast v2, LK2/W;

    .line 210
    .line 211
    iget-object p0, v2, LK2/W;->b:Ljava/lang/Throwable;

    .line 212
    .line 213
    throw p0

    .line 214
    :cond_b
    new-instance p0, Lai/n;

    .line 215
    .line 216
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 217
    .line 218
    .line 219
    throw p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 220
    :goto_7
    invoke-static {p1}, Lai/r;->a(Ljava/lang/Throwable;)Lai/q$a;

    .line 221
    .line 222
    .line 223
    move-result-object p2

    .line 224
    :goto_8
    invoke-static {p2}, Lai/q;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 225
    .line 226
    .line 227
    move-result-object p1

    .line 228
    if-nez p1, :cond_c

    .line 229
    .line 230
    invoke-interface {p0, p2}, LNj/r;->u(Ljava/lang/Object;)Z

    .line 231
    .line 232
    .line 233
    goto :goto_9

    .line 234
    :cond_c
    invoke-interface {p0, p1}, LNj/r;->t(Ljava/lang/Throwable;)Z

    .line 235
    .line 236
    .line 237
    :goto_9
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 238
    .line 239
    return-object p0
.end method

.method public static final d(LK2/m;Lgi/c;)Ljava/lang/Object;
    .locals 4

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    instance-of v0, p1, LK2/s;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    move-object v0, p1

    .line 9
    check-cast v0, LK2/s;

    .line 10
    .line 11
    iget v1, v0, LK2/s;->e:I

    .line 12
    .line 13
    const/high16 v2, -0x80000000

    .line 14
    .line 15
    and-int v3, v1, v2

    .line 16
    .line 17
    if-eqz v3, :cond_0

    .line 18
    .line 19
    sub-int/2addr v1, v2

    .line 20
    iput v1, v0, LK2/s;->e:I

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    new-instance v0, LK2/s;

    .line 24
    .line 25
    invoke-direct {v0, p0, p1}, LK2/s;-><init>(LK2/m;Lgi/c;)V

    .line 26
    .line 27
    .line 28
    :goto_0
    iget-object p1, v0, LK2/s;->c:Ljava/lang/Object;

    .line 29
    .line 30
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 31
    .line 32
    iget v2, v0, LK2/s;->e:I

    .line 33
    .line 34
    const/4 v3, 0x1

    .line 35
    if-eqz v2, :cond_2

    .line 36
    .line 37
    if-ne v2, v3, :cond_1

    .line 38
    .line 39
    iget-object p0, v0, LK2/s;->b:LZj/c;

    .line 40
    .line 41
    iget-object v0, v0, LK2/s;->a:LK2/m;

    .line 42
    .line 43
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    move-object p1, p0

    .line 47
    move-object p0, v0

    .line 48
    goto :goto_1

    .line 49
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 50
    .line 51
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 52
    .line 53
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw p0

    .line 57
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    iput-object p0, v0, LK2/s;->a:LK2/m;

    .line 61
    .line 62
    iget-object p1, p0, LK2/m;->e:LZj/c;

    .line 63
    .line 64
    iput-object p1, v0, LK2/s;->b:LZj/c;

    .line 65
    .line 66
    iput v3, v0, LK2/s;->e:I

    .line 67
    .line 68
    invoke-virtual {p1, v0}, LZj/c;->a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    if-ne v0, v1, :cond_3

    .line 73
    .line 74
    return-object v1

    .line 75
    :cond_3
    :goto_1
    const/4 v0, 0x0

    .line 76
    :try_start_0
    iget v1, p0, LK2/m;->f:I

    .line 77
    .line 78
    add-int/2addr v1, v3

    .line 79
    iput v1, p0, LK2/m;->f:I

    .line 80
    .line 81
    if-ne v1, v3, :cond_4

    .line 82
    .line 83
    iget-object v1, p0, LK2/m;->c:LNj/G;

    .line 84
    .line 85
    new-instance v2, LK2/t;

    .line 86
    .line 87
    invoke-direct {v2, p0, v0}, LK2/t;-><init>(LK2/m;Lkotlin/coroutines/Continuation;)V

    .line 88
    .line 89
    .line 90
    const/4 v3, 0x3

    .line 91
    invoke-static {v1, v0, v0, v2, v3}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    iput-object v1, p0, LK2/m;->g:LNj/J0;

    .line 96
    .line 97
    goto :goto_2

    .line 98
    :catchall_0
    move-exception p0

    .line 99
    goto :goto_3

    .line 100
    :cond_4
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 101
    .line 102
    invoke-interface {p1, v0}, LZj/a;->b(Ljava/lang/Object;)V

    .line 103
    .line 104
    .line 105
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 106
    .line 107
    return-object p0

    .line 108
    :goto_3
    invoke-interface {p1, v0}, LZj/a;->b(Ljava/lang/Object;)V

    .line 109
    .line 110
    .line 111
    throw p0
.end method

.method public static final e(LK2/m;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 8

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    instance-of v0, p2, LK2/v;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    move-object v0, p2

    .line 9
    check-cast v0, LK2/v;

    .line 10
    .line 11
    iget v1, v0, LK2/v;->f:I

    .line 12
    .line 13
    const/high16 v2, -0x80000000

    .line 14
    .line 15
    and-int v3, v1, v2

    .line 16
    .line 17
    if-eqz v3, :cond_0

    .line 18
    .line 19
    sub-int/2addr v1, v2

    .line 20
    iput v1, v0, LK2/v;->f:I

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    new-instance v0, LK2/v;

    .line 24
    .line 25
    invoke-direct {v0, p0, p2}, LK2/v;-><init>(LK2/m;Lkotlin/coroutines/Continuation;)V

    .line 26
    .line 27
    .line 28
    :goto_0
    iget-object p2, v0, LK2/v;->d:Ljava/lang/Object;

    .line 29
    .line 30
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 31
    .line 32
    iget v2, v0, LK2/v;->f:I

    .line 33
    .line 34
    const/4 v3, 0x3

    .line 35
    const/4 v4, 0x2

    .line 36
    const/4 v5, 0x1

    .line 37
    if-eqz v2, :cond_4

    .line 38
    .line 39
    if-eq v2, v5, :cond_3

    .line 40
    .line 41
    if-eq v2, v4, :cond_2

    .line 42
    .line 43
    if-ne v2, v3, :cond_1

    .line 44
    .line 45
    iget-object p0, v0, LK2/v;->a:LK2/m;

    .line 46
    .line 47
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    goto/16 :goto_5

    .line 51
    .line 52
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 53
    .line 54
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 55
    .line 56
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    throw p0

    .line 60
    :cond_2
    iget-object p0, v0, LK2/v;->a:LK2/m;

    .line 61
    .line 62
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    goto :goto_3

    .line 66
    :cond_3
    iget-boolean p1, v0, LK2/v;->c:Z

    .line 67
    .line 68
    iget-object p0, v0, LK2/v;->b:LK2/k0;

    .line 69
    .line 70
    iget-object v2, v0, LK2/v;->a:LK2/m;

    .line 71
    .line 72
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    goto :goto_1

    .line 76
    :cond_4
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    iget-object p2, p0, LK2/m;->h:LK2/K;

    .line 80
    .line 81
    invoke-virtual {p2}, LK2/K;->a()LK2/k0;

    .line 82
    .line 83
    .line 84
    move-result-object p2

    .line 85
    instance-of v2, p2, LK2/n0;

    .line 86
    .line 87
    if-nez v2, :cond_c

    .line 88
    .line 89
    invoke-virtual {p0}, LK2/m;->g()LK2/Y;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    iput-object p0, v0, LK2/v;->a:LK2/m;

    .line 94
    .line 95
    iput-object p2, v0, LK2/v;->b:LK2/k0;

    .line 96
    .line 97
    iput-boolean p1, v0, LK2/v;->c:Z

    .line 98
    .line 99
    iput v5, v0, LK2/v;->f:I

    .line 100
    .line 101
    invoke-interface {v2}, LK2/Y;->getVersion()Ljava/lang/Integer;

    .line 102
    .line 103
    .line 104
    move-result-object v2

    .line 105
    if-ne v2, v1, :cond_5

    .line 106
    .line 107
    goto :goto_4

    .line 108
    :cond_5
    move-object v7, v2

    .line 109
    move-object v2, p0

    .line 110
    move-object p0, p2

    .line 111
    move-object p2, v7

    .line 112
    :goto_1
    check-cast p2, Ljava/lang/Number;

    .line 113
    .line 114
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 115
    .line 116
    .line 117
    move-result p2

    .line 118
    instance-of v5, p0, LK2/d;

    .line 119
    .line 120
    if-eqz v5, :cond_6

    .line 121
    .line 122
    iget v6, p0, LK2/k0;->a:I

    .line 123
    .line 124
    goto :goto_2

    .line 125
    :cond_6
    const/4 v6, -0x1

    .line 126
    :goto_2
    if-eqz v5, :cond_7

    .line 127
    .line 128
    if-ne p2, v6, :cond_7

    .line 129
    .line 130
    return-object p0

    .line 131
    :cond_7
    const/4 p0, 0x0

    .line 132
    if-eqz p1, :cond_9

    .line 133
    .line 134
    invoke-virtual {v2}, LK2/m;->g()LK2/Y;

    .line 135
    .line 136
    .line 137
    move-result-object p1

    .line 138
    new-instance p2, LK2/w;

    .line 139
    .line 140
    invoke-direct {p2, v2, p0}, LK2/w;-><init>(LK2/m;Lkotlin/coroutines/Continuation;)V

    .line 141
    .line 142
    .line 143
    iput-object v2, v0, LK2/v;->a:LK2/m;

    .line 144
    .line 145
    iput-object p0, v0, LK2/v;->b:LK2/k0;

    .line 146
    .line 147
    iput v4, v0, LK2/v;->f:I

    .line 148
    .line 149
    invoke-interface {p1, p2, v0}, LK2/Y;->c(Loi/l;Lgi/c;)Ljava/lang/Object;

    .line 150
    .line 151
    .line 152
    move-result-object p2

    .line 153
    if-ne p2, v1, :cond_8

    .line 154
    .line 155
    goto :goto_4

    .line 156
    :cond_8
    move-object p0, v2

    .line 157
    :goto_3
    check-cast p2, Lkotlin/Pair;

    .line 158
    .line 159
    goto :goto_6

    .line 160
    :cond_9
    invoke-virtual {v2}, LK2/m;->g()LK2/Y;

    .line 161
    .line 162
    .line 163
    move-result-object p1

    .line 164
    new-instance p2, LK2/x;

    .line 165
    .line 166
    invoke-direct {p2, v2, v6, p0}, LK2/x;-><init>(LK2/m;ILkotlin/coroutines/Continuation;)V

    .line 167
    .line 168
    .line 169
    iput-object v2, v0, LK2/v;->a:LK2/m;

    .line 170
    .line 171
    iput-object p0, v0, LK2/v;->b:LK2/k0;

    .line 172
    .line 173
    iput v3, v0, LK2/v;->f:I

    .line 174
    .line 175
    invoke-interface {p1, p2, v0}, LK2/Y;->d(Loi/p;Lgi/c;)Ljava/lang/Object;

    .line 176
    .line 177
    .line 178
    move-result-object p2

    .line 179
    if-ne p2, v1, :cond_a

    .line 180
    .line 181
    :goto_4
    return-object v1

    .line 182
    :cond_a
    move-object p0, v2

    .line 183
    :goto_5
    check-cast p2, Lkotlin/Pair;

    .line 184
    .line 185
    :goto_6
    invoke-virtual {p2}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 186
    .line 187
    .line 188
    move-result-object p1

    .line 189
    check-cast p1, LK2/k0;

    .line 190
    .line 191
    invoke-virtual {p2}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 192
    .line 193
    .line 194
    move-result-object p2

    .line 195
    check-cast p2, Ljava/lang/Boolean;

    .line 196
    .line 197
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 198
    .line 199
    .line 200
    move-result p2

    .line 201
    if-eqz p2, :cond_b

    .line 202
    .line 203
    iget-object p0, p0, LK2/m;->h:LK2/K;

    .line 204
    .line 205
    invoke-virtual {p0, p1}, LK2/K;->b(LK2/k0;)V

    .line 206
    .line 207
    .line 208
    :cond_b
    return-object p1

    .line 209
    :cond_c
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 210
    .line 211
    const-string p1, "This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542"

    .line 212
    .line 213
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 214
    .line 215
    .line 216
    throw p0
.end method

.method public static final f(LK2/m;ZLgi/c;)Ljava/lang/Object;
    .locals 9

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    instance-of v0, p2, LK2/y;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    move-object v0, p2

    .line 9
    check-cast v0, LK2/y;

    .line 10
    .line 11
    iget v1, v0, LK2/y;->j:I

    .line 12
    .line 13
    const/high16 v2, -0x80000000

    .line 14
    .line 15
    and-int v3, v1, v2

    .line 16
    .line 17
    if-eqz v3, :cond_0

    .line 18
    .line 19
    sub-int/2addr v1, v2

    .line 20
    iput v1, v0, LK2/y;->j:I

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    new-instance v0, LK2/y;

    .line 24
    .line 25
    invoke-direct {v0, p0, p2}, LK2/y;-><init>(LK2/m;Lgi/c;)V

    .line 26
    .line 27
    .line 28
    :goto_0
    iget-object p2, v0, LK2/y;->g:Ljava/lang/Object;

    .line 29
    .line 30
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 31
    .line 32
    iget v2, v0, LK2/y;->j:I

    .line 33
    .line 34
    const/4 v3, 0x0

    .line 35
    const/4 v4, 0x0

    .line 36
    packed-switch v2, :pswitch_data_0

    .line 37
    .line 38
    .line 39
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 40
    .line 41
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 42
    .line 43
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    throw p0

    .line 47
    :pswitch_0
    iget-object p0, v0, LK2/y;->c:Ljava/io/Serializable;

    .line 48
    .line 49
    check-cast p0, Lkotlin/jvm/internal/D;

    .line 50
    .line 51
    iget-object p1, v0, LK2/y;->b:Ljava/lang/Object;

    .line 52
    .line 53
    check-cast p1, Lkotlin/jvm/internal/F;

    .line 54
    .line 55
    iget-object v0, v0, LK2/y;->a:Ljava/lang/Object;

    .line 56
    .line 57
    check-cast v0, LK2/b;

    .line 58
    .line 59
    :try_start_0
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 60
    .line 61
    .line 62
    goto/16 :goto_9

    .line 63
    .line 64
    :catchall_0
    move-exception p0

    .line 65
    goto/16 :goto_c

    .line 66
    .line 67
    :pswitch_1
    iget-boolean p0, v0, LK2/y;->e:Z

    .line 68
    .line 69
    iget-object p1, v0, LK2/y;->d:Lkotlin/jvm/internal/F;

    .line 70
    .line 71
    iget-object v2, v0, LK2/y;->c:Ljava/io/Serializable;

    .line 72
    .line 73
    check-cast v2, Lkotlin/jvm/internal/F;

    .line 74
    .line 75
    iget-object v5, v0, LK2/y;->b:Ljava/lang/Object;

    .line 76
    .line 77
    check-cast v5, LK2/b;

    .line 78
    .line 79
    iget-object v6, v0, LK2/y;->a:Ljava/lang/Object;

    .line 80
    .line 81
    check-cast v6, LK2/m;

    .line 82
    .line 83
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    goto/16 :goto_7

    .line 87
    .line 88
    :pswitch_2
    iget-boolean p1, v0, LK2/y;->e:Z

    .line 89
    .line 90
    iget-object p0, v0, LK2/y;->a:Ljava/lang/Object;

    .line 91
    .line 92
    check-cast p0, LK2/m;

    .line 93
    .line 94
    :try_start_1
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch LK2/b; {:try_start_1 .. :try_end_1} :catch_0

    .line 95
    .line 96
    .line 97
    goto/16 :goto_5

    .line 98
    .line 99
    :catch_0
    move-exception p2

    .line 100
    goto/16 :goto_6

    .line 101
    .line 102
    :pswitch_3
    iget-boolean p1, v0, LK2/y;->e:Z

    .line 103
    .line 104
    iget-object p0, v0, LK2/y;->a:Ljava/lang/Object;

    .line 105
    .line 106
    check-cast p0, LK2/m;

    .line 107
    .line 108
    :try_start_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_2
    .catch LK2/b; {:try_start_2 .. :try_end_2} :catch_0

    .line 109
    .line 110
    .line 111
    goto/16 :goto_4

    .line 112
    .line 113
    :pswitch_4
    iget p0, v0, LK2/y;->f:I

    .line 114
    .line 115
    iget-boolean p1, v0, LK2/y;->e:Z

    .line 116
    .line 117
    iget-object v2, v0, LK2/y;->b:Ljava/lang/Object;

    .line 118
    .line 119
    iget-object v5, v0, LK2/y;->a:Ljava/lang/Object;

    .line 120
    .line 121
    check-cast v5, LK2/m;

    .line 122
    .line 123
    :try_start_3
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_3
    .catch LK2/b; {:try_start_3 .. :try_end_3} :catch_1

    .line 124
    .line 125
    .line 126
    goto :goto_3

    .line 127
    :catch_1
    move-exception p2

    .line 128
    move-object p0, v5

    .line 129
    goto/16 :goto_6

    .line 130
    .line 131
    :pswitch_5
    iget-boolean p1, v0, LK2/y;->e:Z

    .line 132
    .line 133
    iget-object p0, v0, LK2/y;->a:Ljava/lang/Object;

    .line 134
    .line 135
    check-cast p0, LK2/m;

    .line 136
    .line 137
    :try_start_4
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_4
    .catch LK2/b; {:try_start_4 .. :try_end_4} :catch_0

    .line 138
    .line 139
    .line 140
    goto :goto_1

    .line 141
    :pswitch_6
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 142
    .line 143
    .line 144
    if-eqz p1, :cond_4

    .line 145
    .line 146
    :try_start_5
    iput-object p0, v0, LK2/y;->a:Ljava/lang/Object;

    .line 147
    .line 148
    iput-boolean p1, v0, LK2/y;->e:Z

    .line 149
    .line 150
    const/4 p2, 0x1

    .line 151
    iput p2, v0, LK2/y;->j:I

    .line 152
    .line 153
    invoke-virtual {p0, v0}, LK2/m;->i(Lgi/c;)Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object p2

    .line 157
    if-ne p2, v1, :cond_1

    .line 158
    .line 159
    goto/16 :goto_a

    .line 160
    .line 161
    :cond_1
    :goto_1
    if-eqz p2, :cond_2

    .line 162
    .line 163
    invoke-virtual {p2}, Ljava/lang/Object;->hashCode()I

    .line 164
    .line 165
    .line 166
    move-result v2

    .line 167
    goto :goto_2

    .line 168
    :cond_2
    move v2, v3

    .line 169
    :goto_2
    invoke-virtual {p0}, LK2/m;->g()LK2/Y;

    .line 170
    .line 171
    .line 172
    move-result-object v5

    .line 173
    iput-object p0, v0, LK2/y;->a:Ljava/lang/Object;

    .line 174
    .line 175
    iput-object p2, v0, LK2/y;->b:Ljava/lang/Object;

    .line 176
    .line 177
    iput-boolean p1, v0, LK2/y;->e:Z

    .line 178
    .line 179
    iput v2, v0, LK2/y;->f:I

    .line 180
    .line 181
    const/4 v6, 0x2

    .line 182
    iput v6, v0, LK2/y;->j:I

    .line 183
    .line 184
    invoke-interface {v5}, LK2/Y;->getVersion()Ljava/lang/Integer;

    .line 185
    .line 186
    .line 187
    move-result-object v5
    :try_end_5
    .catch LK2/b; {:try_start_5 .. :try_end_5} :catch_0

    .line 188
    if-ne v5, v1, :cond_3

    .line 189
    .line 190
    goto/16 :goto_a

    .line 191
    .line 192
    :cond_3
    move-object v8, v5

    .line 193
    move-object v5, p0

    .line 194
    move p0, v2

    .line 195
    move-object v2, p2

    .line 196
    move-object p2, v8

    .line 197
    :goto_3
    :try_start_6
    check-cast p2, Ljava/lang/Number;

    .line 198
    .line 199
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 200
    .line 201
    .line 202
    move-result p2

    .line 203
    new-instance v6, LK2/d;

    .line 204
    .line 205
    invoke-direct {v6, p0, p2, v2}, LK2/d;-><init>(IILjava/lang/Object;)V
    :try_end_6
    .catch LK2/b; {:try_start_6 .. :try_end_6} :catch_1

    .line 206
    .line 207
    .line 208
    return-object v6

    .line 209
    :cond_4
    :try_start_7
    invoke-virtual {p0}, LK2/m;->g()LK2/Y;

    .line 210
    .line 211
    .line 212
    move-result-object p2

    .line 213
    iput-object p0, v0, LK2/y;->a:Ljava/lang/Object;

    .line 214
    .line 215
    iput-boolean p1, v0, LK2/y;->e:Z

    .line 216
    .line 217
    const/4 v2, 0x3

    .line 218
    iput v2, v0, LK2/y;->j:I

    .line 219
    .line 220
    invoke-interface {p2}, LK2/Y;->getVersion()Ljava/lang/Integer;

    .line 221
    .line 222
    .line 223
    move-result-object p2

    .line 224
    if-ne p2, v1, :cond_5

    .line 225
    .line 226
    goto/16 :goto_a

    .line 227
    .line 228
    :cond_5
    :goto_4
    check-cast p2, Ljava/lang/Number;

    .line 229
    .line 230
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 231
    .line 232
    .line 233
    move-result p2

    .line 234
    invoke-virtual {p0}, LK2/m;->g()LK2/Y;

    .line 235
    .line 236
    .line 237
    move-result-object v2

    .line 238
    new-instance v5, LK2/z;

    .line 239
    .line 240
    invoke-direct {v5, p0, p2, v4}, LK2/z;-><init>(LK2/m;ILkotlin/coroutines/Continuation;)V

    .line 241
    .line 242
    .line 243
    iput-object p0, v0, LK2/y;->a:Ljava/lang/Object;

    .line 244
    .line 245
    iput-boolean p1, v0, LK2/y;->e:Z

    .line 246
    .line 247
    const/4 p2, 0x4

    .line 248
    iput p2, v0, LK2/y;->j:I

    .line 249
    .line 250
    invoke-interface {v2, v5, v0}, LK2/Y;->d(Loi/p;Lgi/c;)Ljava/lang/Object;

    .line 251
    .line 252
    .line 253
    move-result-object p2

    .line 254
    if-ne p2, v1, :cond_6

    .line 255
    .line 256
    goto/16 :goto_a

    .line 257
    .line 258
    :cond_6
    :goto_5
    check-cast p2, LK2/d;
    :try_end_7
    .catch LK2/b; {:try_start_7 .. :try_end_7} :catch_0

    .line 259
    .line 260
    return-object p2

    .line 261
    :goto_6
    new-instance v2, Lkotlin/jvm/internal/F;

    .line 262
    .line 263
    invoke-direct {v2}, Lkotlin/jvm/internal/F;-><init>()V

    .line 264
    .line 265
    .line 266
    iget-object v5, p0, LK2/m;->b:LK2/c;

    .line 267
    .line 268
    iput-object p0, v0, LK2/y;->a:Ljava/lang/Object;

    .line 269
    .line 270
    iput-object p2, v0, LK2/y;->b:Ljava/lang/Object;

    .line 271
    .line 272
    iput-object v2, v0, LK2/y;->c:Ljava/io/Serializable;

    .line 273
    .line 274
    iput-object v2, v0, LK2/y;->d:Lkotlin/jvm/internal/F;

    .line 275
    .line 276
    iput-boolean p1, v0, LK2/y;->e:Z

    .line 277
    .line 278
    const/4 v6, 0x5

    .line 279
    iput v6, v0, LK2/y;->j:I

    .line 280
    .line 281
    invoke-interface {v5, p2}, LK2/c;->a(LK2/b;)Ljava/lang/Object;

    .line 282
    .line 283
    .line 284
    move-result-object v5

    .line 285
    if-ne v5, v1, :cond_7

    .line 286
    .line 287
    goto :goto_a

    .line 288
    :cond_7
    move-object v6, v5

    .line 289
    move-object v5, p2

    .line 290
    move-object p2, v6

    .line 291
    move-object v6, p0

    .line 292
    move p0, p1

    .line 293
    move-object p1, v2

    .line 294
    :goto_7
    iput-object p2, p1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 295
    .line 296
    new-instance p1, Lkotlin/jvm/internal/D;

    .line 297
    .line 298
    invoke-direct {p1}, Lkotlin/jvm/internal/D;-><init>()V

    .line 299
    .line 300
    .line 301
    :try_start_8
    new-instance p2, LK2/A;

    .line 302
    .line 303
    invoke-direct {p2, v2, v6, p1, v4}, LK2/A;-><init>(Lkotlin/jvm/internal/F;LK2/m;Lkotlin/jvm/internal/D;Lkotlin/coroutines/Continuation;)V

    .line 304
    .line 305
    .line 306
    iput-object v5, v0, LK2/y;->a:Ljava/lang/Object;

    .line 307
    .line 308
    iput-object v2, v0, LK2/y;->b:Ljava/lang/Object;

    .line 309
    .line 310
    iput-object p1, v0, LK2/y;->c:Ljava/io/Serializable;

    .line 311
    .line 312
    iput-object v4, v0, LK2/y;->d:Lkotlin/jvm/internal/F;

    .line 313
    .line 314
    const/4 v7, 0x6

    .line 315
    iput v7, v0, LK2/y;->j:I

    .line 316
    .line 317
    if-eqz p0, :cond_8

    .line 318
    .line 319
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 320
    .line 321
    .line 322
    invoke-virtual {p2, v0}, LK2/A;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 323
    .line 324
    .line 325
    move-result-object p0

    .line 326
    goto :goto_8

    .line 327
    :cond_8
    invoke-virtual {v6}, LK2/m;->g()LK2/Y;

    .line 328
    .line 329
    .line 330
    move-result-object p0

    .line 331
    new-instance v6, LK2/q;

    .line 332
    .line 333
    invoke-direct {v6, p2, v4}, LK2/q;-><init>(LK2/A;Lkotlin/coroutines/Continuation;)V

    .line 334
    .line 335
    .line 336
    invoke-interface {p0, v6, v0}, LK2/Y;->c(Loi/l;Lgi/c;)Ljava/lang/Object;

    .line 337
    .line 338
    .line 339
    move-result-object p0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_1

    .line 340
    :goto_8
    if-ne p0, v1, :cond_9

    .line 341
    .line 342
    goto :goto_a

    .line 343
    :cond_9
    move-object p0, p1

    .line 344
    move-object p1, v2

    .line 345
    :goto_9
    new-instance v1, LK2/d;

    .line 346
    .line 347
    iget-object p1, p1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 348
    .line 349
    if-eqz p1, :cond_a

    .line 350
    .line 351
    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    .line 352
    .line 353
    .line 354
    move-result v3

    .line 355
    :cond_a
    iget p0, p0, Lkotlin/jvm/internal/D;->a:I

    .line 356
    .line 357
    invoke-direct {v1, v3, p0, p1}, LK2/d;-><init>(IILjava/lang/Object;)V

    .line 358
    .line 359
    .line 360
    :goto_a
    return-object v1

    .line 361
    :goto_b
    move-object v0, v5

    .line 362
    goto :goto_c

    .line 363
    :catchall_1
    move-exception p0

    .line 364
    goto :goto_b

    .line 365
    :goto_c
    invoke-static {v0, p0}, LL0/a;->g(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    .line 366
    .line 367
    .line 368
    throw v0

    .line 369
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public final a(Loi/p;Lgi/c;)Ljava/lang/Object;
    .locals 3

    .line 1
    invoke-interface {p2}, Lkotlin/coroutines/Continuation;->getContext()Lei/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, LK2/p0;->a:LK2/p0;

    .line 6
    .line 7
    invoke-interface {v0, v1}, Lei/e;->get(Lei/e$b;)Lei/e$a;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, LK2/q0;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {v0, p0}, LK2/q0;->d(LK2/m;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    new-instance v1, LK2/q0;

    .line 19
    .line 20
    invoke-direct {v1, v0, p0}, LK2/q0;-><init>(LK2/q0;LK2/m;)V

    .line 21
    .line 22
    .line 23
    new-instance v0, LK2/E;

    .line 24
    .line 25
    const/4 v2, 0x0

    .line 26
    invoke-direct {v0, p0, p1, v2}, LK2/E;-><init>(LK2/m;Loi/p;Lkotlin/coroutines/Continuation;)V

    .line 27
    .line 28
    .line 29
    invoke-static {v1, v0, p2}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    return-object p0
.end method

.method public final g()LK2/Y;
    .locals 0

    .line 1
    iget-object p0, p0, LK2/m;->k:Lai/t;

    .line 2
    .line 3
    invoke-virtual {p0}, Lai/t;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LK2/Y;

    .line 8
    .line 9
    return-object p0
.end method

.method public final getData()LQj/g;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/g<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LK2/m;->d:LQj/m0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final h(Lgi/c;)Ljava/lang/Object;
    .locals 6

    .line 1
    instance-of v0, p1, LK2/u;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, LK2/u;

    .line 7
    .line 8
    iget v1, v0, LK2/u;->e:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LK2/u;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LK2/u;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, LK2/u;-><init>(LK2/m;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, LK2/u;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LK2/u;->e:I

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_3

    .line 34
    .line 35
    if-eq v2, v4, :cond_2

    .line 36
    .line 37
    if-ne v2, v3, :cond_1

    .line 38
    .line 39
    iget p0, v0, LK2/u;->b:I

    .line 40
    .line 41
    iget-object v0, v0, LK2/u;->a:LK2/m;

    .line 42
    .line 43
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 44
    .line 45
    .line 46
    goto :goto_3

    .line 47
    :catchall_0
    move-exception p1

    .line 48
    goto :goto_5

    .line 49
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 50
    .line 51
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 52
    .line 53
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw p0

    .line 57
    :cond_2
    iget-object p0, v0, LK2/u;->a:LK2/m;

    .line 58
    .line 59
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {p0}, LK2/m;->g()LK2/Y;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    iput-object p0, v0, LK2/u;->a:LK2/m;

    .line 71
    .line 72
    iput v4, v0, LK2/u;->e:I

    .line 73
    .line 74
    invoke-interface {p1}, LK2/Y;->getVersion()Ljava/lang/Integer;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    if-ne p1, v1, :cond_4

    .line 79
    .line 80
    goto :goto_2

    .line 81
    :cond_4
    :goto_1
    check-cast p1, Ljava/lang/Number;

    .line 82
    .line 83
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 84
    .line 85
    .line 86
    move-result p1

    .line 87
    :try_start_1
    iget-object v2, p0, LK2/m;->i:LK2/m$a;

    .line 88
    .line 89
    iput-object p0, v0, LK2/u;->a:LK2/m;

    .line 90
    .line 91
    iput p1, v0, LK2/u;->b:I

    .line 92
    .line 93
    iput v3, v0, LK2/u;->e:I

    .line 94
    .line 95
    invoke-virtual {v2, v0}, LAj/C;->i(Lgi/c;)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 99
    if-ne p0, v1, :cond_5

    .line 100
    .line 101
    :goto_2
    return-object v1

    .line 102
    :cond_5
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 103
    .line 104
    return-object p0

    .line 105
    :goto_4
    move-object v5, v0

    .line 106
    move-object v0, p0

    .line 107
    move p0, p1

    .line 108
    move-object p1, v5

    .line 109
    goto :goto_5

    .line 110
    :catchall_1
    move-exception v0

    .line 111
    goto :goto_4

    .line 112
    :goto_5
    iget-object v0, v0, LK2/m;->h:LK2/K;

    .line 113
    .line 114
    new-instance v1, LK2/a0;

    .line 115
    .line 116
    invoke-direct {v1, p0, p1}, LK2/a0;-><init>(ILjava/lang/Throwable;)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {v0, v1}, LK2/K;->b(LK2/k0;)V

    .line 120
    .line 121
    .line 122
    throw p1
.end method

.method public final i(Lgi/c;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object p0, p0, LK2/m;->j:Lai/t;

    .line 2
    .line 3
    invoke-virtual {p0}, Lai/t;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LK2/l0;

    .line 8
    .line 9
    new-instance v0, LK2/m0;

    .line 10
    .line 11
    const/4 v1, 0x3

    .line 12
    const/4 v2, 0x0

    .line 13
    invoke-direct {v0, v1, v2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 14
    .line 15
    .line 16
    invoke-interface {p0, v0, p1}, LK2/l0;->b(LK2/m0;Lgi/c;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method

.method public final j(Ljava/lang/Object;ZLgi/c;)Ljava/lang/Object;
    .locals 10

    .line 1
    instance-of v0, p3, LK2/I;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, LK2/I;

    .line 7
    .line 8
    iget v1, v0, LK2/I;->d:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LK2/I;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LK2/I;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, LK2/I;-><init>(LK2/m;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, LK2/I;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LK2/I;->d:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-object p0, v0, LK2/I;->a:Lkotlin/jvm/internal/D;

    .line 37
    .line 38
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 45
    .line 46
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p0

    .line 50
    :cond_2
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    new-instance v5, Lkotlin/jvm/internal/D;

    .line 54
    .line 55
    invoke-direct {v5}, Lkotlin/jvm/internal/D;-><init>()V

    .line 56
    .line 57
    .line 58
    iget-object p3, p0, LK2/m;->j:Lai/t;

    .line 59
    .line 60
    invoke-virtual {p3}, Lai/t;->getValue()Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object p3

    .line 64
    check-cast p3, LK2/l0;

    .line 65
    .line 66
    new-instance v4, LK2/J;

    .line 67
    .line 68
    const/4 v9, 0x0

    .line 69
    move-object v6, p0

    .line 70
    move-object v7, p1

    .line 71
    move v8, p2

    .line 72
    invoke-direct/range {v4 .. v9}, LK2/J;-><init>(Lkotlin/jvm/internal/D;LK2/m;Ljava/lang/Object;ZLkotlin/coroutines/Continuation;)V

    .line 73
    .line 74
    .line 75
    iput-object v5, v0, LK2/I;->a:Lkotlin/jvm/internal/D;

    .line 76
    .line 77
    iput v3, v0, LK2/I;->d:I

    .line 78
    .line 79
    invoke-interface {p3, v4, v0}, LK2/l0;->a(LK2/J;Lgi/c;)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    if-ne p0, v1, :cond_3

    .line 84
    .line 85
    return-object v1

    .line 86
    :cond_3
    move-object p0, v5

    .line 87
    :goto_1
    iget p0, p0, Lkotlin/jvm/internal/D;->a:I

    .line 88
    .line 89
    new-instance p1, Ljava/lang/Integer;

    .line 90
    .line 91
    invoke-direct {p1, p0}, Ljava/lang/Integer;-><init>(I)V

    .line 92
    .line 93
    .line 94
    return-object p1
.end method
