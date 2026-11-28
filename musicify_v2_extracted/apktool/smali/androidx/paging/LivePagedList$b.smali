.class public final Landroidx/paging/LivePagedList$b;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/paging/LivePagedList;->invalidate(Z)V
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
    c = "androidx.paging.LivePagedList$invalidate$1"
    f = "LivePagedList.kt"
    l = {
        0x52,
        0x5a
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Landroidx/paging/b0;

.field public b:Ljava/lang/Object;

.field public c:I

.field public final synthetic d:Landroidx/paging/LivePagedList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/LivePagedList<",
            "TKey;TValue;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/paging/LivePagedList;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/LivePagedList<",
            "TKey;TValue;>;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/paging/LivePagedList$b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Landroidx/paging/LivePagedList$b;->d:Landroidx/paging/LivePagedList;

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
    .locals 0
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
    new-instance p1, Landroidx/paging/LivePagedList$b;

    .line 2
    .line 3
    iget-object p0, p0, Landroidx/paging/LivePagedList$b;->d:Landroidx/paging/LivePagedList;

    .line 4
    .line 5
    invoke-direct {p1, p0, p2}, Landroidx/paging/LivePagedList$b;-><init>(Landroidx/paging/LivePagedList;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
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
    invoke-virtual {p0, p1, p2}, Landroidx/paging/LivePagedList$b;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Landroidx/paging/LivePagedList$b;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Landroidx/paging/LivePagedList$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Landroidx/paging/LivePagedList$b;->c:I

    .line 4
    .line 5
    iget-object v2, p0, Landroidx/paging/LivePagedList$b;->d:Landroidx/paging/LivePagedList;

    .line 6
    .line 7
    const/4 v3, 0x2

    .line 8
    const/4 v4, 0x1

    .line 9
    const/4 v5, 0x0

    .line 10
    if-eqz v1, :cond_2

    .line 11
    .line 12
    if-eq v1, v4, :cond_1

    .line 13
    .line 14
    if-ne v1, v3, :cond_0

    .line 15
    .line 16
    iget-object v0, p0, Landroidx/paging/LivePagedList$b;->b:Ljava/lang/Object;

    .line 17
    .line 18
    iget-object p0, p0, Landroidx/paging/LivePagedList$b;->a:Landroidx/paging/b0;

    .line 19
    .line 20
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    move-object v12, p0

    .line 24
    move-object v13, v0

    .line 25
    goto/16 :goto_2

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
    iget-object v1, p0, Landroidx/paging/LivePagedList$b;->a:Landroidx/paging/b0;

    .line 36
    .line 37
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    move-object p1, v1

    .line 41
    goto :goto_0

    .line 42
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    invoke-static {v2}, Landroidx/paging/LivePagedList;->access$getCurrentData$p(Landroidx/paging/LivePagedList;)Landroidx/paging/T;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    invoke-virtual {p1}, Landroidx/paging/T;->n()Landroidx/paging/b0;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    invoke-static {v2}, Landroidx/paging/LivePagedList;->access$getCallback$p(Landroidx/paging/LivePagedList;)Loi/a;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 58
    .line 59
    .line 60
    const-string v6, "onInvalidatedCallback"

    .line 61
    .line 62
    invoke-static {v1, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    iget-object p1, p1, Landroidx/paging/b0;->a:LT4/A;

    .line 66
    .line 67
    invoke-virtual {p1, v1}, LT4/A;->c(Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    invoke-static {v2}, Landroidx/paging/LivePagedList;->access$getPagingSourceFactory$p(Landroidx/paging/LivePagedList;)Loi/a;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    invoke-interface {p1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    check-cast p1, Landroidx/paging/b0;

    .line 79
    .line 80
    invoke-static {v2}, Landroidx/paging/LivePagedList;->access$getCallback$p(Landroidx/paging/LivePagedList;)Loi/a;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 85
    .line 86
    .line 87
    invoke-static {v1, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    iget-object v6, p1, Landroidx/paging/b0;->a:LT4/A;

    .line 91
    .line 92
    invoke-virtual {v6, v1}, LT4/A;->b(Ljava/lang/Object;)V

    .line 93
    .line 94
    .line 95
    instance-of v1, p1, Landroidx/paging/u;

    .line 96
    .line 97
    if-eqz v1, :cond_3

    .line 98
    .line 99
    move-object v1, p1

    .line 100
    check-cast v1, Landroidx/paging/u;

    .line 101
    .line 102
    invoke-static {v2}, Landroidx/paging/LivePagedList;->access$getConfig$p(Landroidx/paging/LivePagedList;)Landroidx/paging/T$d;

    .line 103
    .line 104
    .line 105
    move-result-object v6

    .line 106
    iget v6, v6, Landroidx/paging/T$d;->a:I

    .line 107
    .line 108
    invoke-virtual {v1, v6}, Landroidx/paging/u;->a(I)V

    .line 109
    .line 110
    .line 111
    :cond_3
    invoke-static {v2}, Landroidx/paging/LivePagedList;->access$getNotifyDispatcher$p(Landroidx/paging/LivePagedList;)LNj/C;

    .line 112
    .line 113
    .line 114
    move-result-object v1

    .line 115
    new-instance v6, Landroidx/paging/LivePagedList$b$a;

    .line 116
    .line 117
    invoke-direct {v6, v2, v5}, Landroidx/paging/LivePagedList$b$a;-><init>(Landroidx/paging/LivePagedList;Lkotlin/coroutines/Continuation;)V

    .line 118
    .line 119
    .line 120
    iput-object p1, p0, Landroidx/paging/LivePagedList$b;->a:Landroidx/paging/b0;

    .line 121
    .line 122
    iput v4, p0, Landroidx/paging/LivePagedList$b;->c:I

    .line 123
    .line 124
    invoke-static {v1, v6, p0}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    if-ne v1, v0, :cond_4

    .line 129
    .line 130
    goto :goto_1

    .line 131
    :cond_4
    :goto_0
    invoke-static {v2}, Landroidx/paging/LivePagedList;->access$getCurrentData$p(Landroidx/paging/LivePagedList;)Landroidx/paging/T;

    .line 132
    .line 133
    .line 134
    move-result-object v1

    .line 135
    invoke-virtual {v1}, Landroidx/paging/T;->g()Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object v1

    .line 139
    invoke-static {v2}, Landroidx/paging/LivePagedList;->access$getConfig$p(Landroidx/paging/LivePagedList;)Landroidx/paging/T$d;

    .line 140
    .line 141
    .line 142
    move-result-object v4

    .line 143
    const-string v6, "<this>"

    .line 144
    .line 145
    invoke-static {v4, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 146
    .line 147
    .line 148
    new-instance v6, Landroidx/paging/b0$a$c;

    .line 149
    .line 150
    iget v7, v4, Landroidx/paging/T$d;->d:I

    .line 151
    .line 152
    iget-boolean v4, v4, Landroidx/paging/T$d;->c:Z

    .line 153
    .line 154
    invoke-direct {v6, v7, v1, v4}, Landroidx/paging/b0$a$c;-><init>(ILjava/lang/Object;Z)V

    .line 155
    .line 156
    .line 157
    iput-object p1, p0, Landroidx/paging/LivePagedList$b;->a:Landroidx/paging/b0;

    .line 158
    .line 159
    iput-object v1, p0, Landroidx/paging/LivePagedList$b;->b:Ljava/lang/Object;

    .line 160
    .line 161
    iput v3, p0, Landroidx/paging/LivePagedList$b;->c:I

    .line 162
    .line 163
    invoke-virtual {p1, v6, p0}, Landroidx/paging/b0;->d(Landroidx/paging/b0$a;Lgi/c;)Ljava/lang/Object;

    .line 164
    .line 165
    .line 166
    move-result-object p0

    .line 167
    if-ne p0, v0, :cond_5

    .line 168
    .line 169
    :goto_1
    return-object v0

    .line 170
    :cond_5
    move-object v12, p1

    .line 171
    move-object v13, v1

    .line 172
    move-object p1, p0

    .line 173
    :goto_2
    check-cast p1, Landroidx/paging/b0$b;

    .line 174
    .line 175
    instance-of p0, p1, Landroidx/paging/b0$b$a;

    .line 176
    .line 177
    if-nez p0, :cond_7

    .line 178
    .line 179
    instance-of p0, p1, Landroidx/paging/b0$b$b;

    .line 180
    .line 181
    if-eqz p0, :cond_6

    .line 182
    .line 183
    sget p0, Landroidx/paging/T;->k:I

    .line 184
    .line 185
    move-object v11, p1

    .line 186
    check-cast v11, Landroidx/paging/b0$b$b;

    .line 187
    .line 188
    invoke-static {v2}, Landroidx/paging/LivePagedList;->access$getCoroutineScope$p(Landroidx/paging/LivePagedList;)LNj/G;

    .line 189
    .line 190
    .line 191
    move-result-object v8

    .line 192
    invoke-static {v2}, Landroidx/paging/LivePagedList;->access$getNotifyDispatcher$p(Landroidx/paging/LivePagedList;)LNj/C;

    .line 193
    .line 194
    .line 195
    move-result-object v6

    .line 196
    invoke-static {v2}, Landroidx/paging/LivePagedList;->access$getFetchDispatcher$p(Landroidx/paging/LivePagedList;)LNj/C;

    .line 197
    .line 198
    .line 199
    move-result-object v7

    .line 200
    invoke-static {v2}, Landroidx/paging/LivePagedList;->access$getBoundaryCallback$p(Landroidx/paging/LivePagedList;)Landroidx/paging/T$a;

    .line 201
    .line 202
    .line 203
    move-result-object v9

    .line 204
    invoke-static {v2}, Landroidx/paging/LivePagedList;->access$getConfig$p(Landroidx/paging/LivePagedList;)Landroidx/paging/T$d;

    .line 205
    .line 206
    .line 207
    move-result-object v10

    .line 208
    invoke-static/range {v6 .. v13}, Landroidx/paging/T$c;->a(LNj/C;LNj/C;LNj/G;Landroidx/paging/T$a;Landroidx/paging/T$d;Landroidx/paging/b0$b$b;Landroidx/paging/b0;Ljava/lang/Object;)Landroidx/paging/g;

    .line 209
    .line 210
    .line 211
    move-result-object p0

    .line 212
    invoke-static {v2}, Landroidx/paging/LivePagedList;->access$getCurrentData$p(Landroidx/paging/LivePagedList;)Landroidx/paging/T;

    .line 213
    .line 214
    .line 215
    move-result-object p1

    .line 216
    invoke-static {v2, p1, p0}, Landroidx/paging/LivePagedList;->access$onItemUpdate(Landroidx/paging/LivePagedList;Landroidx/paging/T;Landroidx/paging/T;)V

    .line 217
    .line 218
    .line 219
    invoke-static {v2, p0}, Landroidx/paging/LivePagedList;->access$setCurrentData$p(Landroidx/paging/LivePagedList;Landroidx/paging/T;)V

    .line 220
    .line 221
    .line 222
    invoke-static {v2, p0}, Landroidx/paging/LivePagedList;->access$postValue(Landroidx/paging/LivePagedList;Landroidx/paging/T;)V

    .line 223
    .line 224
    .line 225
    :cond_6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 226
    .line 227
    return-object p0

    .line 228
    :cond_7
    invoke-static {v2}, Landroidx/paging/LivePagedList;->access$getCurrentData$p(Landroidx/paging/LivePagedList;)Landroidx/paging/T;

    .line 229
    .line 230
    .line 231
    check-cast p1, Landroidx/paging/b0$b$a;

    .line 232
    .line 233
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 234
    .line 235
    .line 236
    const-string p0, "error"

    .line 237
    .line 238
    invoke-static {v5, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 239
    .line 240
    .line 241
    throw v5
.end method
