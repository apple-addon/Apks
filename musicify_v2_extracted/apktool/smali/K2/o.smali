.class public final LK2/o;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LQj/h<",
        "Ljava/lang/Object;",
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
    c = "androidx.datastore.core.DataStoreImpl$data$1"
    f = "DataStoreImpl.kt"
    l = {
        0x48,
        0x4a,
        0x64
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:LK2/d;

.field public b:I

.field public synthetic c:Ljava/lang/Object;

.field public final synthetic d:LK2/m;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LK2/m<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LK2/m;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LK2/m<",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LK2/o;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LK2/o;->d:LK2/m;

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
    new-instance v0, LK2/o;

    .line 2
    .line 3
    iget-object p0, p0, LK2/o;->d:LK2/m;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2}, LK2/o;-><init>(LK2/m;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, LK2/o;->c:Ljava/lang/Object;

    .line 9
    .line 10
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LQj/h;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, LK2/o;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LK2/o;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LK2/o;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, LK2/o;->b:I

    .line 4
    .line 5
    const/4 v2, 0x3

    .line 6
    const/4 v3, 0x1

    .line 7
    iget-object v4, p0, LK2/o;->d:LK2/m;

    .line 8
    .line 9
    const/4 v5, 0x2

    .line 10
    const/4 v6, 0x0

    .line 11
    if-eqz v1, :cond_3

    .line 12
    .line 13
    if-eq v1, v3, :cond_2

    .line 14
    .line 15
    if-eq v1, v5, :cond_1

    .line 16
    .line 17
    if-ne v1, v2, :cond_0

    .line 18
    .line 19
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    goto/16 :goto_3

    .line 23
    .line 24
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 25
    .line 26
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 27
    .line 28
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    throw p0

    .line 32
    :cond_1
    iget-object v1, p0, LK2/o;->a:LK2/d;

    .line 33
    .line 34
    iget-object v3, p0, LK2/o;->c:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast v3, LQj/h;

    .line 37
    .line 38
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_2
    iget-object v1, p0, LK2/o;->c:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast v1, LQj/h;

    .line 45
    .line 46
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    move-object v3, v1

    .line 50
    goto :goto_0

    .line 51
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    iget-object p1, p0, LK2/o;->c:Ljava/lang/Object;

    .line 55
    .line 56
    check-cast p1, LQj/h;

    .line 57
    .line 58
    iput-object p1, p0, LK2/o;->c:Ljava/lang/Object;

    .line 59
    .line 60
    iput v3, p0, LK2/o;->b:I

    .line 61
    .line 62
    iget-object v1, v4, LK2/m;->c:LNj/G;

    .line 63
    .line 64
    invoke-interface {v1}, LNj/G;->getCoroutineContext()Lei/e;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    new-instance v3, LK2/B;

    .line 69
    .line 70
    invoke-direct {v3, v4, v6}, LK2/B;-><init>(LK2/m;Lkotlin/coroutines/Continuation;)V

    .line 71
    .line 72
    .line 73
    invoke-static {v1, v3, p0}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    if-ne v1, v0, :cond_4

    .line 78
    .line 79
    goto :goto_2

    .line 80
    :cond_4
    move-object v3, p1

    .line 81
    move-object p1, v1

    .line 82
    :goto_0
    move-object v1, p1

    .line 83
    check-cast v1, LK2/k0;

    .line 84
    .line 85
    instance-of p1, v1, LK2/d;

    .line 86
    .line 87
    if-eqz p1, :cond_5

    .line 88
    .line 89
    move-object p1, v1

    .line 90
    check-cast p1, LK2/d;

    .line 91
    .line 92
    iget-object p1, p1, LK2/d;->b:Ljava/lang/Object;

    .line 93
    .line 94
    iput-object v3, p0, LK2/o;->c:Ljava/lang/Object;

    .line 95
    .line 96
    move-object v7, v1

    .line 97
    check-cast v7, LK2/d;

    .line 98
    .line 99
    iput-object v7, p0, LK2/o;->a:LK2/d;

    .line 100
    .line 101
    iput v5, p0, LK2/o;->b:I

    .line 102
    .line 103
    invoke-interface {v3, p1, p0}, LQj/h;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    if-ne p1, v0, :cond_6

    .line 108
    .line 109
    goto :goto_2

    .line 110
    :cond_5
    instance-of p1, v1, LK2/n0;

    .line 111
    .line 112
    if-nez p1, :cond_9

    .line 113
    .line 114
    instance-of p1, v1, LK2/a0;

    .line 115
    .line 116
    if-nez p1, :cond_8

    .line 117
    .line 118
    instance-of p1, v1, LK2/W;

    .line 119
    .line 120
    if-eqz p1, :cond_6

    .line 121
    .line 122
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 123
    .line 124
    return-object p0

    .line 125
    :cond_6
    :goto_1
    iget-object p1, v4, LK2/m;->h:LK2/K;

    .line 126
    .line 127
    iget-object p1, p1, LK2/K;->a:Ljava/lang/Object;

    .line 128
    .line 129
    check-cast p1, LQj/y0;

    .line 130
    .line 131
    new-instance v7, LK2/o$a;

    .line 132
    .line 133
    invoke-direct {v7, v4, v6}, LK2/o$a;-><init>(LK2/m;Lkotlin/coroutines/Continuation;)V

    .line 134
    .line 135
    .line 136
    new-instance v8, LQj/y;

    .line 137
    .line 138
    invoke-direct {v8, p1, v7}, LQj/y;-><init>(LQj/g;Loi/p;)V

    .line 139
    .line 140
    .line 141
    new-instance p1, LK2/o$b;

    .line 142
    .line 143
    invoke-direct {p1, v5, v6}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 144
    .line 145
    .line 146
    new-instance v5, LQj/K;

    .line 147
    .line 148
    invoke-direct {v5, v8, p1}, LQj/K;-><init>(LQj/g;Loi/p;)V

    .line 149
    .line 150
    .line 151
    new-instance p1, LK2/o$c;

    .line 152
    .line 153
    invoke-direct {p1, v1, v6}, LK2/o$c;-><init>(LK2/k0;Lkotlin/coroutines/Continuation;)V

    .line 154
    .line 155
    .line 156
    new-instance v1, LQj/F;

    .line 157
    .line 158
    invoke-direct {v1, v5, p1}, LQj/F;-><init>(LQj/g;Loi/p;)V

    .line 159
    .line 160
    .line 161
    new-instance p1, LK2/o$e;

    .line 162
    .line 163
    invoke-direct {p1, v1}, LK2/o$e;-><init>(LQj/F;)V

    .line 164
    .line 165
    .line 166
    new-instance v1, LK2/o$d;

    .line 167
    .line 168
    invoke-direct {v1, v4, v6}, LK2/o$d;-><init>(LK2/m;Lkotlin/coroutines/Continuation;)V

    .line 169
    .line 170
    .line 171
    new-instance v4, LQj/v;

    .line 172
    .line 173
    invoke-direct {v4, p1, v1}, LQj/v;-><init>(LQj/g;Loi/q;)V

    .line 174
    .line 175
    .line 176
    iput-object v6, p0, LK2/o;->c:Ljava/lang/Object;

    .line 177
    .line 178
    iput-object v6, p0, LK2/o;->a:LK2/d;

    .line 179
    .line 180
    iput v2, p0, LK2/o;->b:I

    .line 181
    .line 182
    invoke-static {v3, v4, p0}, Lcom/apple/android/music/library3/Q0;->q(LQj/h;LQj/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 183
    .line 184
    .line 185
    move-result-object p0

    .line 186
    if-ne p0, v0, :cond_7

    .line 187
    .line 188
    :goto_2
    return-object v0

    .line 189
    :cond_7
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 190
    .line 191
    return-object p0

    .line 192
    :cond_8
    check-cast v1, LK2/a0;

    .line 193
    .line 194
    iget-object p0, v1, LK2/a0;->b:Ljava/lang/Throwable;

    .line 195
    .line 196
    throw p0

    .line 197
    :cond_9
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 198
    .line 199
    const-string p1, "This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542"

    .line 200
    .line 201
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 202
    .line 203
    .line 204
    throw p0
.end method
