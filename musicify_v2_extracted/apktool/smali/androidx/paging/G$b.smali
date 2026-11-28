.class public final Landroidx/paging/G$b;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/paging/G;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/q<",
        "Landroidx/paging/F$a<",
        "Ljava/lang/Object;",
        "Ljava/lang/Object;",
        ">;",
        "Ljava/lang/Boolean;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Landroidx/paging/F$a<",
        "Ljava/lang/Object;",
        "Ljava/lang/Object;",
        ">;>;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "androidx.paging.PageFetcher$flow$1$2"
    f = "PageFetcher.kt"
    l = {
        0x49,
        0x4d
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Landroidx/paging/b0;

.field public b:I

.field public synthetic c:Landroidx/paging/F$a;

.field public final synthetic d:Landroidx/paging/F;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/F<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/paging/F;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/paging/G$b;->d:Landroidx/paging/F;

    .line 2
    .line 3
    const/4 p1, 0x3

    .line 4
    invoke-direct {p0, p1, p2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Landroidx/paging/F$a;

    .line 2
    .line 3
    check-cast p2, Ljava/lang/Boolean;

    .line 4
    .line 5
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 6
    .line 7
    .line 8
    check-cast p3, Lkotlin/coroutines/Continuation;

    .line 9
    .line 10
    new-instance p2, Landroidx/paging/G$b;

    .line 11
    .line 12
    iget-object p0, p0, Landroidx/paging/G$b;->d:Landroidx/paging/F;

    .line 13
    .line 14
    invoke-direct {p2, p0, p3}, Landroidx/paging/G$b;-><init>(Landroidx/paging/F;Lkotlin/coroutines/Continuation;)V

    .line 15
    .line 16
    .line 17
    iput-object p1, p2, Landroidx/paging/G$b;->c:Landroidx/paging/F$a;

    .line 18
    .line 19
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 20
    .line 21
    invoke-virtual {p2, p0}, Landroidx/paging/G$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Landroidx/paging/G$b;->b:I

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x2

    .line 7
    iget-object v6, p0, Landroidx/paging/G$b;->d:Landroidx/paging/F;

    .line 8
    .line 9
    const/4 v4, 0x1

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
    iget-object v0, p0, Landroidx/paging/G$b;->a:Landroidx/paging/b0;

    .line 17
    .line 18
    iget-object p0, p0, Landroidx/paging/G$b;->c:Landroidx/paging/F$a;

    .line 19
    .line 20
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    move-object v5, v0

    .line 24
    move-object v0, p1

    .line 25
    goto :goto_3

    .line 26
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 27
    .line 28
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 29
    .line 30
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    throw p0

    .line 34
    :cond_1
    iget-object v1, p0, Landroidx/paging/G$b;->c:Landroidx/paging/F$a;

    .line 35
    .line 36
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    move-object v5, p1

    .line 40
    goto :goto_1

    .line 41
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    iget-object v1, p0, Landroidx/paging/G$b;->c:Landroidx/paging/F$a;

    .line 45
    .line 46
    if-eqz v1, :cond_3

    .line 47
    .line 48
    iget-object v5, v1, Landroidx/paging/F$a;->a:Landroidx/paging/H;

    .line 49
    .line 50
    iget-object v5, v5, Landroidx/paging/H;->b:Landroidx/paging/b0;

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_3
    move-object v5, v2

    .line 54
    :goto_0
    iput-object v1, p0, Landroidx/paging/G$b;->c:Landroidx/paging/F$a;

    .line 55
    .line 56
    iput v4, p0, Landroidx/paging/G$b;->b:I

    .line 57
    .line 58
    invoke-static {v6, v5, p0}, Landroidx/paging/F;->a(Landroidx/paging/F;Landroidx/paging/b0;Lgi/c;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v5

    .line 62
    if-ne v5, v0, :cond_4

    .line 63
    .line 64
    goto :goto_2

    .line 65
    :cond_4
    :goto_1
    check-cast v5, Landroidx/paging/b0;

    .line 66
    .line 67
    if-eqz v1, :cond_6

    .line 68
    .line 69
    iget-object v7, v1, Landroidx/paging/F$a;->a:Landroidx/paging/H;

    .line 70
    .line 71
    iput-object v1, p0, Landroidx/paging/G$b;->c:Landroidx/paging/F$a;

    .line 72
    .line 73
    iput-object v5, p0, Landroidx/paging/G$b;->a:Landroidx/paging/b0;

    .line 74
    .line 75
    iput v3, p0, Landroidx/paging/G$b;->b:I

    .line 76
    .line 77
    invoke-virtual {v7, p0}, Landroidx/paging/H;->e(Lgi/c;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    if-ne p0, v0, :cond_5

    .line 82
    .line 83
    :goto_2
    return-object v0

    .line 84
    :cond_5
    move-object v0, p0

    .line 85
    move-object p0, v1

    .line 86
    :goto_3
    check-cast v0, Landroidx/paging/d0;

    .line 87
    .line 88
    move-object v1, p0

    .line 89
    :goto_4
    move-object p0, v5

    .line 90
    goto :goto_5

    .line 91
    :cond_6
    move-object v0, v2

    .line 92
    goto :goto_4

    .line 93
    :goto_5
    if-eqz v0, :cond_7

    .line 94
    .line 95
    iget-object v3, v0, Landroidx/paging/d0;->a:Ljava/util/List;

    .line 96
    .line 97
    goto :goto_6

    .line 98
    :cond_7
    move-object v3, v2

    .line 99
    :goto_6
    check-cast v3, Ljava/util/Collection;

    .line 100
    .line 101
    if-eqz v3, :cond_8

    .line 102
    .line 103
    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    .line 104
    .line 105
    .line 106
    move-result v3

    .line 107
    if-eqz v3, :cond_9

    .line 108
    .line 109
    :cond_8
    if-eqz v1, :cond_9

    .line 110
    .line 111
    iget-object v3, v1, Landroidx/paging/F$a;->b:Landroidx/paging/d0;

    .line 112
    .line 113
    if-eqz v3, :cond_9

    .line 114
    .line 115
    iget-object v5, v3, Landroidx/paging/d0;->a:Ljava/util/List;

    .line 116
    .line 117
    check-cast v5, Ljava/util/Collection;

    .line 118
    .line 119
    invoke-interface {v5}, Ljava/util/Collection;->isEmpty()Z

    .line 120
    .line 121
    .line 122
    move-result v5

    .line 123
    xor-int/2addr v5, v4

    .line 124
    if-ne v5, v4, :cond_9

    .line 125
    .line 126
    move-object v0, v3

    .line 127
    :cond_9
    if-eqz v0, :cond_a

    .line 128
    .line 129
    iget-object v3, v0, Landroidx/paging/d0;->b:Ljava/lang/Integer;

    .line 130
    .line 131
    goto :goto_7

    .line 132
    :cond_a
    move-object v3, v2

    .line 133
    :goto_7
    if-nez v3, :cond_c

    .line 134
    .line 135
    if-eqz v1, :cond_b

    .line 136
    .line 137
    iget-object v3, v1, Landroidx/paging/F$a;->b:Landroidx/paging/d0;

    .line 138
    .line 139
    if-eqz v3, :cond_b

    .line 140
    .line 141
    iget-object v3, v3, Landroidx/paging/d0;->b:Ljava/lang/Integer;

    .line 142
    .line 143
    goto :goto_8

    .line 144
    :cond_b
    move-object v3, v2

    .line 145
    :goto_8
    if-eqz v3, :cond_c

    .line 146
    .line 147
    iget-object v0, v1, Landroidx/paging/F$a;->b:Landroidx/paging/d0;

    .line 148
    .line 149
    :cond_c
    move-object v12, v0

    .line 150
    if-nez v12, :cond_d

    .line 151
    .line 152
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 153
    .line 154
    .line 155
    move-object v0, v2

    .line 156
    goto :goto_9

    .line 157
    :cond_d
    invoke-virtual {p0, v12}, Landroidx/paging/b0;->b(Landroidx/paging/d0;)Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object v0

    .line 161
    sget-object v3, Landroid/os/Build;->ID:Ljava/lang/String;

    .line 162
    .line 163
    if-eqz v3, :cond_e

    .line 164
    .line 165
    const-string v3, "Paging"

    .line 166
    .line 167
    const/4 v4, 0x3

    .line 168
    invoke-static {v3, v4}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 169
    .line 170
    .line 171
    move-result v3

    .line 172
    if-eqz v3, :cond_e

    .line 173
    .line 174
    new-instance v3, Ljava/lang/StringBuilder;

    .line 175
    .line 176
    const-string v4, "Refresh key "

    .line 177
    .line 178
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 179
    .line 180
    .line 181
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 182
    .line 183
    .line 184
    const-string v4, " returned from PagingSource "

    .line 185
    .line 186
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 187
    .line 188
    .line 189
    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 190
    .line 191
    .line 192
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object v3

    .line 196
    const-string v4, "message"

    .line 197
    .line 198
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 199
    .line 200
    .line 201
    :cond_e
    :goto_9
    if-eqz v1, :cond_f

    .line 202
    .line 203
    iget-object v3, v1, Landroidx/paging/F$a;->a:Landroidx/paging/H;

    .line 204
    .line 205
    iget-object v3, v3, Landroidx/paging/H;->i:LNj/t0;

    .line 206
    .line 207
    invoke-virtual {v3, v2}, LNj/x0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 208
    .line 209
    .line 210
    :cond_f
    if-eqz v1, :cond_10

    .line 211
    .line 212
    iget-object v1, v1, Landroidx/paging/F$a;->c:LNj/t0;

    .line 213
    .line 214
    invoke-virtual {v1, v2}, LNj/x0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 215
    .line 216
    .line 217
    :cond_10
    new-instance v1, Landroidx/paging/F$a;

    .line 218
    .line 219
    iget-object v2, v6, Landroidx/paging/F;->b:LT4/b0;

    .line 220
    .line 221
    iget-object v3, v6, Landroidx/paging/F;->d:LE8/h;

    .line 222
    .line 223
    iget-object v3, v3, LE8/h;->b:Ljava/lang/Object;

    .line 224
    .line 225
    move-object v11, v3

    .line 226
    check-cast v11, LT4/q;

    .line 227
    .line 228
    new-instance v4, Landroidx/paging/G$b$a;

    .line 229
    .line 230
    const-string v9, "refresh()V"

    .line 231
    .line 232
    const/4 v10, 0x0

    .line 233
    const/4 v5, 0x0

    .line 234
    const-class v7, Landroidx/paging/F;

    .line 235
    .line 236
    const-string v8, "refresh"

    .line 237
    .line 238
    invoke-direct/range {v4 .. v10}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 239
    .line 240
    .line 241
    new-instance v7, Landroidx/paging/H;

    .line 242
    .line 243
    move-object v9, p0

    .line 244
    move-object v8, v0

    .line 245
    move-object v10, v2

    .line 246
    move-object v13, v4

    .line 247
    invoke-direct/range {v7 .. v13}, Landroidx/paging/H;-><init>(Ljava/lang/Object;Landroidx/paging/b0;LT4/b0;LT4/q;Landroidx/paging/d0;Landroidx/paging/G$b$a;)V

    .line 248
    .line 249
    .line 250
    invoke-static {}, LNj/u0;->c()LNj/t0;

    .line 251
    .line 252
    .line 253
    move-result-object p0

    .line 254
    invoke-direct {v1, v7, v12, p0}, Landroidx/paging/F$a;-><init>(Landroidx/paging/H;Landroidx/paging/d0;LNj/t0;)V

    .line 255
    .line 256
    .line 257
    return-object v1
.end method
