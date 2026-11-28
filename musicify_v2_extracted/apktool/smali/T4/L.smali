.class public final LT4/L;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/q<",
        "LQj/h<",
        "-",
        "LT4/y;",
        ">;",
        "Ljava/lang/Integer;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "androidx.paging.PageFetcherSnapshot$collectAsGenerationalViewportHints$$inlined$simpleFlatMapLatest$1"
    f = "PageFetcherSnapshot.kt"
    l = {
        0xe8,
        0x62
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public synthetic b:LQj/h;

.field public synthetic c:Ljava/lang/Object;

.field public final synthetic d:Landroidx/paging/H;

.field public final synthetic e:LT4/D;

.field public f:LZj/c;

.field public g:I


# direct methods
.method public constructor <init>(Lkotlin/coroutines/Continuation;Landroidx/paging/H;LT4/D;)V
    .locals 0

    .line 1
    iput-object p2, p0, LT4/L;->d:Landroidx/paging/H;

    .line 2
    .line 3
    iput-object p3, p0, LT4/L;->e:LT4/D;

    .line 4
    .line 5
    const/4 p2, 0x3

    .line 6
    invoke-direct {p0, p2, p1}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, LQj/h;

    .line 2
    .line 3
    check-cast p3, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    new-instance v0, LT4/L;

    .line 6
    .line 7
    iget-object v1, p0, LT4/L;->d:Landroidx/paging/H;

    .line 8
    .line 9
    iget-object p0, p0, LT4/L;->e:LT4/D;

    .line 10
    .line 11
    invoke-direct {v0, p3, v1, p0}, LT4/L;-><init>(Lkotlin/coroutines/Continuation;Landroidx/paging/H;LT4/D;)V

    .line 12
    .line 13
    .line 14
    iput-object p1, v0, LT4/L;->b:LQj/h;

    .line 15
    .line 16
    iput-object p2, v0, LT4/L;->c:Ljava/lang/Object;

    .line 17
    .line 18
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 19
    .line 20
    invoke-virtual {v0, p0}, LT4/L;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x2

    .line 3
    iget-object v2, p0, LT4/L;->e:LT4/D;

    .line 4
    .line 5
    sget-object v3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 6
    .line 7
    iget v4, p0, LT4/L;->a:I

    .line 8
    .line 9
    iget-object v5, p0, LT4/L;->d:Landroidx/paging/H;

    .line 10
    .line 11
    if-eqz v4, :cond_2

    .line 12
    .line 13
    if-eq v4, v0, :cond_1

    .line 14
    .line 15
    if-ne v4, v1, :cond_0

    .line 16
    .line 17
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    goto/16 :goto_4

    .line 21
    .line 22
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 23
    .line 24
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 25
    .line 26
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    throw p0

    .line 30
    :cond_1
    iget v4, p0, LT4/L;->g:I

    .line 31
    .line 32
    iget-object v6, p0, LT4/L;->f:LZj/c;

    .line 33
    .line 34
    iget-object v7, p0, LT4/L;->c:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast v7, Landroidx/paging/N$a;

    .line 37
    .line 38
    iget-object v8, p0, LT4/L;->b:LQj/h;

    .line 39
    .line 40
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    iget-object v8, p0, LT4/L;->b:LQj/h;

    .line 48
    .line 49
    iget-object p1, p0, LT4/L;->c:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast p1, Ljava/lang/Number;

    .line 52
    .line 53
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 54
    .line 55
    .line 56
    move-result v4

    .line 57
    iget-object v7, v5, Landroidx/paging/H;->h:Landroidx/paging/N$a;

    .line 58
    .line 59
    iget-object v6, v7, Landroidx/paging/N$a;->a:LZj/c;

    .line 60
    .line 61
    iput-object v8, p0, LT4/L;->b:LQj/h;

    .line 62
    .line 63
    iput-object v7, p0, LT4/L;->c:Ljava/lang/Object;

    .line 64
    .line 65
    iput-object v6, p0, LT4/L;->f:LZj/c;

    .line 66
    .line 67
    iput v4, p0, LT4/L;->g:I

    .line 68
    .line 69
    iput v0, p0, LT4/L;->a:I

    .line 70
    .line 71
    invoke-virtual {v6, p0}, LZj/c;->a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    if-ne p1, v3, :cond_3

    .line 76
    .line 77
    goto/16 :goto_3

    .line 78
    .line 79
    :cond_3
    :goto_0
    const/4 p1, 0x0

    .line 80
    :try_start_0
    iget-object v7, v7, Landroidx/paging/N$a;->b:Landroidx/paging/N;

    .line 81
    .line 82
    iget-object v7, v7, Landroidx/paging/N;->l:Landroidx/paging/B;

    .line 83
    .line 84
    invoke-virtual {v7, v2}, Landroidx/paging/B;->a(LT4/D;)Landroidx/paging/x;

    .line 85
    .line 86
    .line 87
    move-result-object v9

    .line 88
    sget-object v10, Landroidx/paging/x$c;->b:Landroidx/paging/x$c;

    .line 89
    .line 90
    invoke-static {v9, v10}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result v9

    .line 94
    const/4 v10, 0x0

    .line 95
    if-eqz v9, :cond_4

    .line 96
    .line 97
    new-array v0, v10, [LT4/y;

    .line 98
    .line 99
    new-instance v2, LQj/i;

    .line 100
    .line 101
    invoke-direct {v2, v0}, LQj/i;-><init>([Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 102
    .line 103
    .line 104
    invoke-interface {v6, p1}, LZj/a;->b(Ljava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    goto :goto_2

    .line 108
    :catchall_0
    move-exception p0

    .line 109
    goto :goto_5

    .line 110
    :cond_4
    :try_start_1
    invoke-virtual {v7, v2}, Landroidx/paging/B;->a(LT4/D;)Landroidx/paging/x;

    .line 111
    .line 112
    .line 113
    move-result-object v9

    .line 114
    instance-of v9, v9, Landroidx/paging/x$a;

    .line 115
    .line 116
    if-nez v9, :cond_5

    .line 117
    .line 118
    sget-object v9, Landroidx/paging/x$c;->c:Landroidx/paging/x$c;

    .line 119
    .line 120
    invoke-virtual {v7, v2, v9}, Landroidx/paging/B;->b(LT4/D;Landroidx/paging/x;)V

    .line 121
    .line 122
    .line 123
    :cond_5
    sget-object v7, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 124
    .line 125
    invoke-interface {v6, p1}, LZj/a;->b(Ljava/lang/Object;)V

    .line 126
    .line 127
    .line 128
    iget-object v5, v5, Landroidx/paging/H;->e:Landroidx/paging/m;

    .line 129
    .line 130
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 131
    .line 132
    .line 133
    const-string v6, "loadType"

    .line 134
    .line 135
    invoke-static {v2, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 136
    .line 137
    .line 138
    sget-object v6, Landroidx/paging/m$c;->a:[I

    .line 139
    .line 140
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 141
    .line 142
    .line 143
    move-result v2

    .line 144
    aget v2, v6, v2

    .line 145
    .line 146
    iget-object v5, v5, Landroidx/paging/m;->a:Landroidx/paging/m$b;

    .line 147
    .line 148
    if-eq v2, v0, :cond_7

    .line 149
    .line 150
    if-ne v2, v1, :cond_6

    .line 151
    .line 152
    iget-object v2, v5, Landroidx/paging/m$b;->b:Landroidx/paging/m$a;

    .line 153
    .line 154
    iget-object v2, v2, Landroidx/paging/m$a;->b:LQj/o0;

    .line 155
    .line 156
    goto :goto_1

    .line 157
    :cond_6
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 158
    .line 159
    const-string p1, "invalid load type for hints"

    .line 160
    .line 161
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 162
    .line 163
    .line 164
    throw p0

    .line 165
    :cond_7
    iget-object v2, v5, Landroidx/paging/m$b;->a:Landroidx/paging/m$a;

    .line 166
    .line 167
    iget-object v2, v2, Landroidx/paging/m$a;->b:LQj/o0;

    .line 168
    .line 169
    :goto_1
    if-nez v4, :cond_8

    .line 170
    .line 171
    move v0, v10

    .line 172
    :cond_8
    invoke-static {v2, v0}, Lcom/apple/android/music/library3/Q0;->p(LQj/g;I)LQj/D;

    .line 173
    .line 174
    .line 175
    move-result-object v0

    .line 176
    new-instance v2, LT4/O;

    .line 177
    .line 178
    invoke-direct {v2, v0, v4}, LT4/O;-><init>(LQj/D;I)V

    .line 179
    .line 180
    .line 181
    :goto_2
    iput-object p1, p0, LT4/L;->b:LQj/h;

    .line 182
    .line 183
    iput-object p1, p0, LT4/L;->c:Ljava/lang/Object;

    .line 184
    .line 185
    iput-object p1, p0, LT4/L;->f:LZj/c;

    .line 186
    .line 187
    iput v1, p0, LT4/L;->a:I

    .line 188
    .line 189
    invoke-static {v8, v2, p0}, Lcom/apple/android/music/library3/Q0;->q(LQj/h;LQj/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 190
    .line 191
    .line 192
    move-result-object p0

    .line 193
    if-ne p0, v3, :cond_9

    .line 194
    .line 195
    :goto_3
    return-object v3

    .line 196
    :cond_9
    :goto_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 197
    .line 198
    return-object p0

    .line 199
    :goto_5
    invoke-interface {v6, p1}, LZj/a;->b(Ljava/lang/Object;)V

    .line 200
    .line 201
    .line 202
    throw p0
.end method
