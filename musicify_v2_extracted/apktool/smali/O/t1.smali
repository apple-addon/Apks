.class public final LO/t1;
.super Lgi/h;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/h;",
        "Loi/p<",
        "Li1/c;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$waitForLongPress$2"
    f = "TapGestureDetector.kt"
    l = {
        0x182,
        0x199
    }
    m = "invokeSuspend"
    v = 0x1
.end annotation


# instance fields
.field public a:I

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:Li1/p;

.field public final synthetic d:Lkotlin/jvm/internal/F;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/F<",
            "LO/l0;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Li1/p;Lkotlin/jvm/internal/F;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Li1/p;",
            "Lkotlin/jvm/internal/F<",
            "LO/l0;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LO/t1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LO/t1;->c:Li1/p;

    .line 2
    .line 3
    iput-object p2, p0, LO/t1;->d:Lkotlin/jvm/internal/F;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, Lgi/h;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 7
    .line 8
    .line 9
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
    new-instance v0, LO/t1;

    .line 2
    .line 3
    iget-object v1, p0, LO/t1;->c:Li1/p;

    .line 4
    .line 5
    iget-object p0, p0, LO/t1;->d:Lkotlin/jvm/internal/F;

    .line 6
    .line 7
    invoke-direct {v0, v1, p0, p2}, LO/t1;-><init>(Li1/p;Lkotlin/jvm/internal/F;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, LO/t1;->b:Ljava/lang/Object;

    .line 11
    .line 12
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Li1/c;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, LO/t1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LO/t1;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LO/t1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 4
    .line 5
    iget v2, v0, LO/t1;->a:I

    .line 6
    .line 7
    iget-object v3, v0, LO/t1;->d:Lkotlin/jvm/internal/F;

    .line 8
    .line 9
    const/4 v4, 0x1

    .line 10
    const/4 v5, 0x2

    .line 11
    const/4 v6, 0x0

    .line 12
    if-eqz v2, :cond_2

    .line 13
    .line 14
    if-eq v2, v4, :cond_1

    .line 15
    .line 16
    if-ne v2, v5, :cond_0

    .line 17
    .line 18
    iget-object v2, v0, LO/t1;->b:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v2, Li1/c;

    .line 21
    .line 22
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    move-object/from16 v7, p1

    .line 26
    .line 27
    goto/16 :goto_5

    .line 28
    .line 29
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 30
    .line 31
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 32
    .line 33
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    throw v0

    .line 37
    :cond_1
    iget-object v2, v0, LO/t1;->b:Ljava/lang/Object;

    .line 38
    .line 39
    check-cast v2, Li1/c;

    .line 40
    .line 41
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    move-object/from16 v7, p1

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_2
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    iget-object v2, v0, LO/t1;->b:Ljava/lang/Object;

    .line 51
    .line 52
    check-cast v2, Li1/c;

    .line 53
    .line 54
    :cond_3
    iput-object v2, v0, LO/t1;->b:Ljava/lang/Object;

    .line 55
    .line 56
    iput v4, v0, LO/t1;->a:I

    .line 57
    .line 58
    iget-object v7, v0, LO/t1;->c:Li1/p;

    .line 59
    .line 60
    invoke-interface {v2, v7, v0}, Li1/c;->H1(Li1/p;Lgi/a;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v7

    .line 64
    if-ne v7, v1, :cond_4

    .line 65
    .line 66
    goto :goto_4

    .line 67
    :cond_4
    :goto_0
    check-cast v7, Li1/o;

    .line 68
    .line 69
    iget-object v8, v7, Li1/o;->a:Ljava/lang/Object;

    .line 70
    .line 71
    move-object v9, v8

    .line 72
    check-cast v9, Ljava/util/Collection;

    .line 73
    .line 74
    invoke-interface {v9}, Ljava/util/Collection;->size()I

    .line 75
    .line 76
    .line 77
    move-result v9

    .line 78
    move v10, v6

    .line 79
    :goto_1
    iget-object v11, v7, Li1/o;->a:Ljava/lang/Object;

    .line 80
    .line 81
    if-ge v10, v9, :cond_c

    .line 82
    .line 83
    invoke-interface {v8, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v12

    .line 87
    check-cast v12, Li1/x;

    .line 88
    .line 89
    invoke-static {v12}, LOc/c;->f(Li1/x;)Z

    .line 90
    .line 91
    .line 92
    move-result v12

    .line 93
    if-nez v12, :cond_b

    .line 94
    .line 95
    iget v7, v7, Li1/o;->c:I

    .line 96
    .line 97
    if-ne v7, v5, :cond_5

    .line 98
    .line 99
    sget-object v0, LO/l0$c;->a:LO/l0$c;

    .line 100
    .line 101
    iput-object v0, v3, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 102
    .line 103
    goto/16 :goto_7

    .line 104
    .line 105
    :cond_5
    move-object v7, v11

    .line 106
    check-cast v7, Ljava/util/Collection;

    .line 107
    .line 108
    invoke-interface {v7}, Ljava/util/Collection;->size()I

    .line 109
    .line 110
    .line 111
    move-result v7

    .line 112
    move v8, v6

    .line 113
    :goto_2
    if-ge v8, v7, :cond_8

    .line 114
    .line 115
    invoke-interface {v11, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object v9

    .line 119
    check-cast v9, Li1/x;

    .line 120
    .line 121
    invoke-virtual {v9}, Li1/x;->b()Z

    .line 122
    .line 123
    .line 124
    move-result v10

    .line 125
    if-nez v10, :cond_7

    .line 126
    .line 127
    invoke-interface {v2}, Li1/c;->a()J

    .line 128
    .line 129
    .line 130
    move-result-wide v12

    .line 131
    invoke-interface {v2}, Li1/c;->s0()J

    .line 132
    .line 133
    .line 134
    move-result-wide v14

    .line 135
    invoke-static {v9, v12, v13, v14, v15}, LOc/c;->k(Li1/x;JJ)Z

    .line 136
    .line 137
    .line 138
    move-result v9

    .line 139
    if-eqz v9, :cond_6

    .line 140
    .line 141
    goto :goto_3

    .line 142
    :cond_6
    add-int/lit8 v8, v8, 0x1

    .line 143
    .line 144
    goto :goto_2

    .line 145
    :cond_7
    :goto_3
    sget-object v0, LO/l0$a;->a:LO/l0$a;

    .line 146
    .line 147
    iput-object v0, v3, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 148
    .line 149
    goto :goto_7

    .line 150
    :cond_8
    sget-object v7, Li1/p;->Final:Li1/p;

    .line 151
    .line 152
    iput-object v2, v0, LO/t1;->b:Ljava/lang/Object;

    .line 153
    .line 154
    iput v5, v0, LO/t1;->a:I

    .line 155
    .line 156
    invoke-interface {v2, v7, v0}, Li1/c;->H1(Li1/p;Lgi/a;)Ljava/lang/Object;

    .line 157
    .line 158
    .line 159
    move-result-object v7

    .line 160
    if-ne v7, v1, :cond_9

    .line 161
    .line 162
    :goto_4
    return-object v1

    .line 163
    :cond_9
    :goto_5
    check-cast v7, Li1/o;

    .line 164
    .line 165
    iget-object v7, v7, Li1/o;->a:Ljava/lang/Object;

    .line 166
    .line 167
    move-object v8, v7

    .line 168
    check-cast v8, Ljava/util/Collection;

    .line 169
    .line 170
    invoke-interface {v8}, Ljava/util/Collection;->size()I

    .line 171
    .line 172
    .line 173
    move-result v8

    .line 174
    move v9, v6

    .line 175
    :goto_6
    if-ge v9, v8, :cond_3

    .line 176
    .line 177
    invoke-interface {v7, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 178
    .line 179
    .line 180
    move-result-object v10

    .line 181
    check-cast v10, Li1/x;

    .line 182
    .line 183
    invoke-virtual {v10}, Li1/x;->b()Z

    .line 184
    .line 185
    .line 186
    move-result v10

    .line 187
    if-eqz v10, :cond_a

    .line 188
    .line 189
    sget-object v0, LO/l0$a;->a:LO/l0$a;

    .line 190
    .line 191
    iput-object v0, v3, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 192
    .line 193
    goto :goto_7

    .line 194
    :cond_a
    add-int/lit8 v9, v9, 0x1

    .line 195
    .line 196
    goto :goto_6

    .line 197
    :cond_b
    add-int/lit8 v10, v10, 0x1

    .line 198
    .line 199
    goto :goto_1

    .line 200
    :cond_c
    new-instance v0, LO/l0$b;

    .line 201
    .line 202
    invoke-interface {v11, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 203
    .line 204
    .line 205
    move-result-object v1

    .line 206
    check-cast v1, Li1/x;

    .line 207
    .line 208
    invoke-direct {v0, v1}, LO/l0$b;-><init>(Li1/x;)V

    .line 209
    .line 210
    .line 211
    iput-object v0, v3, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 212
    .line 213
    :goto_7
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 214
    .line 215
    return-object v0
.end method
