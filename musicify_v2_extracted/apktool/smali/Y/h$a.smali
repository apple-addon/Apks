.class public final LY/h$a;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LY/h;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
    c = "androidx.compose.foundation.relocation.BringIntoViewResponderNode$bringIntoView$2$1"
    f = "BringIntoViewResponder.kt"
    l = {
        0xb7
    }
    m = "invokeSuspend"
    v = 0x1
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:LY/i;

.field public final synthetic c:Lo1/d0;

.field public final synthetic d:Lt1/b;


# direct methods
.method public constructor <init>(LY/i;Lo1/d0;Lt1/b;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p1, p0, LY/h$a;->b:LY/i;

    .line 2
    .line 3
    iput-object p2, p0, LY/h$a;->c:Lo1/d0;

    .line 4
    .line 5
    iput-object p3, p0, LY/h$a;->d:Lt1/b;

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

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
    new-instance p1, LY/h$a;

    .line 2
    .line 3
    iget-object v0, p0, LY/h$a;->c:Lo1/d0;

    .line 4
    .line 5
    iget-object v1, p0, LY/h$a;->d:Lt1/b;

    .line 6
    .line 7
    iget-object p0, p0, LY/h$a;->b:LY/i;

    .line 8
    .line 9
    invoke-direct {p1, p0, v0, v1, p2}, LY/h$a;-><init>(LY/i;Lo1/d0;Lt1/b;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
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
    invoke-virtual {p0, p1, p2}, LY/h$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LY/h$a;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LY/h$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, LY/h$a;->a:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 7
    .line 8
    if-ne v1, v2, :cond_0

    .line 9
    .line 10
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    goto/16 :goto_6

    .line 14
    .line 15
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 16
    .line 17
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 18
    .line 19
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    throw p0

    .line 23
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    iget-object p1, p0, LY/h$a;->b:LY/i;

    .line 27
    .line 28
    iget-object v3, p1, LY/i;->L:LO/w;

    .line 29
    .line 30
    new-instance v1, LY/h$a$a;

    .line 31
    .line 32
    iget-object v4, p0, LY/h$a;->c:Lo1/d0;

    .line 33
    .line 34
    iget-object v5, p0, LY/h$a;->d:Lt1/b;

    .line 35
    .line 36
    invoke-direct {v1, p1, v4, v5}, LY/h$a$a;-><init>(LY/i;Lo1/d0;Lt1/b;)V

    .line 37
    .line 38
    .line 39
    iput v2, p0, LY/h$a;->a:I

    .line 40
    .line 41
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v1}, LY/h$a$a;->invoke()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    move-object v4, p1

    .line 49
    check-cast v4, LU0/d;

    .line 50
    .line 51
    if-eqz v4, :cond_9

    .line 52
    .line 53
    const-wide/16 v7, 0x0

    .line 54
    .line 55
    const/4 v9, 0x3

    .line 56
    const-wide/16 v5, 0x0

    .line 57
    .line 58
    invoke-static/range {v3 .. v9}, LO/w;->s2(LO/w;LU0/d;JJI)Z

    .line 59
    .line 60
    .line 61
    move-result p1

    .line 62
    if-nez p1, :cond_9

    .line 63
    .line 64
    new-instance p1, LNj/l;

    .line 65
    .line 66
    invoke-static {p0}, Lcom/apple/android/music/library3/W;->c(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    invoke-direct {p1, v2, p0}, LNj/l;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {p1}, LNj/l;->s()V

    .line 74
    .line 75
    .line 76
    new-instance p0, LO/w$a;

    .line 77
    .line 78
    invoke-direct {p0, v1, p1}, LO/w$a;-><init>(LY/h$a$a;LNj/l;)V

    .line 79
    .line 80
    .line 81
    iget-object v4, v3, LO/w;->V:LO/s;

    .line 82
    .line 83
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 84
    .line 85
    .line 86
    invoke-virtual {v1}, LY/h$a$a;->invoke()Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    check-cast v1, LU0/d;

    .line 91
    .line 92
    if-nez v1, :cond_2

    .line 93
    .line 94
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 95
    .line 96
    invoke-virtual {p1, p0}, LNj/l;->resumeWith(Ljava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    goto :goto_4

    .line 100
    :cond_2
    new-instance v5, LO/r;

    .line 101
    .line 102
    const/4 v6, 0x0

    .line 103
    invoke-direct {v5, v4, v6, p0}, LO/r;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {p1, v5}, LNj/l;->u(Loi/l;)V

    .line 107
    .line 108
    .line 109
    iget-object v4, v4, LO/s;->a:LB0/c;

    .line 110
    .line 111
    iget v5, v4, LB0/c;->c:I

    .line 112
    .line 113
    const/4 v6, 0x0

    .line 114
    invoke-static {v6, v5}, Lui/j;->n(II)Lui/f;

    .line 115
    .line 116
    .line 117
    move-result-object v5

    .line 118
    iget v7, v5, Lui/d;->a:I

    .line 119
    .line 120
    iget v5, v5, Lui/d;->b:I

    .line 121
    .line 122
    if-gt v7, v5, :cond_6

    .line 123
    .line 124
    :goto_0
    iget-object v8, v4, LB0/c;->a:[Ljava/lang/Object;

    .line 125
    .line 126
    aget-object v8, v8, v5

    .line 127
    .line 128
    check-cast v8, LO/w$a;

    .line 129
    .line 130
    iget-object v8, v8, LO/w$a;->a:LY/h$a$a;

    .line 131
    .line 132
    invoke-virtual {v8}, LY/h$a$a;->invoke()Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    move-result-object v8

    .line 136
    check-cast v8, LU0/d;

    .line 137
    .line 138
    if-nez v8, :cond_3

    .line 139
    .line 140
    goto :goto_2

    .line 141
    :cond_3
    invoke-virtual {v1, v8}, LU0/d;->g(LU0/d;)LU0/d;

    .line 142
    .line 143
    .line 144
    move-result-object v9

    .line 145
    invoke-virtual {v9, v1}, LU0/d;->equals(Ljava/lang/Object;)Z

    .line 146
    .line 147
    .line 148
    move-result v10

    .line 149
    if-eqz v10, :cond_4

    .line 150
    .line 151
    add-int/2addr v5, v2

    .line 152
    invoke-virtual {v4, v5, p0}, LB0/c;->d(ILjava/lang/Object;)V

    .line 153
    .line 154
    .line 155
    goto :goto_3

    .line 156
    :cond_4
    invoke-virtual {v9, v8}, LU0/d;->equals(Ljava/lang/Object;)Z

    .line 157
    .line 158
    .line 159
    move-result v8

    .line 160
    if-nez v8, :cond_5

    .line 161
    .line 162
    new-instance v8, Ljava/util/concurrent/CancellationException;

    .line 163
    .line 164
    const-string v9, "bringIntoView call interrupted by a newer, non-overlapping call"

    .line 165
    .line 166
    invoke-direct {v8, v9}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    .line 167
    .line 168
    .line 169
    iget v9, v4, LB0/c;->c:I

    .line 170
    .line 171
    sub-int/2addr v9, v2

    .line 172
    if-gt v9, v5, :cond_5

    .line 173
    .line 174
    :goto_1
    iget-object v10, v4, LB0/c;->a:[Ljava/lang/Object;

    .line 175
    .line 176
    aget-object v10, v10, v5

    .line 177
    .line 178
    check-cast v10, LO/w$a;

    .line 179
    .line 180
    iget-object v10, v10, LO/w$a;->b:LNj/l;

    .line 181
    .line 182
    invoke-virtual {v10, v8}, LNj/l;->q(Ljava/lang/Throwable;)Z

    .line 183
    .line 184
    .line 185
    if-eq v9, v5, :cond_5

    .line 186
    .line 187
    add-int/lit8 v9, v9, 0x1

    .line 188
    .line 189
    goto :goto_1

    .line 190
    :cond_5
    :goto_2
    if-eq v5, v7, :cond_6

    .line 191
    .line 192
    add-int/lit8 v5, v5, -0x1

    .line 193
    .line 194
    goto :goto_0

    .line 195
    :cond_6
    invoke-virtual {v4, v6, p0}, LB0/c;->d(ILjava/lang/Object;)V

    .line 196
    .line 197
    .line 198
    :goto_3
    iget-boolean p0, v3, LO/w;->Y:Z

    .line 199
    .line 200
    if-nez p0, :cond_7

    .line 201
    .line 202
    const-wide/16 v1, 0x0

    .line 203
    .line 204
    invoke-virtual {v3, v1, v2}, LO/w;->t2(J)V

    .line 205
    .line 206
    .line 207
    :cond_7
    :goto_4
    invoke-virtual {p1}, LNj/l;->r()Ljava/lang/Object;

    .line 208
    .line 209
    .line 210
    move-result-object p0

    .line 211
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 212
    .line 213
    if-ne p0, p1, :cond_8

    .line 214
    .line 215
    goto :goto_5

    .line 216
    :cond_8
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 217
    .line 218
    goto :goto_5

    .line 219
    :cond_9
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 220
    .line 221
    :goto_5
    if-ne p0, v0, :cond_a

    .line 222
    .line 223
    return-object v0

    .line 224
    :cond_a
    :goto_6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 225
    .line 226
    return-object p0
.end method
