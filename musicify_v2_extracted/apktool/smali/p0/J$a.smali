.class public final Lp0/J$a;
.super Lgi/h;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lp0/J;->c(Li1/E;Lp0/q;Lb0/m1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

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
    c = "androidx.compose.foundation.text.selection.SelectionGesturesKt$awaitSelectionGestures$2"
    f = "SelectionGestures.kt"
    l = {
        0x6f,
        0x77,
        0x7a,
        0x7c
    }
    m = "invokeSuspend"
    v = 0x1
.end annotation


# instance fields
.field public a:I

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:Lp0/m;

.field public final synthetic d:Lp0/q;

.field public final synthetic e:Lb0/m1;


# direct methods
.method public constructor <init>(Lp0/m;Lp0/q;Lb0/m1;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lp0/m;",
            "Lp0/q;",
            "Lb0/m1;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lp0/J$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lp0/J$a;->c:Lp0/m;

    .line 2
    .line 3
    iput-object p2, p0, Lp0/J$a;->d:Lp0/q;

    .line 4
    .line 5
    iput-object p3, p0, Lp0/J$a;->e:Lb0/m1;

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, Lgi/h;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 3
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
    new-instance v0, Lp0/J$a;

    .line 2
    .line 3
    iget-object v1, p0, Lp0/J$a;->d:Lp0/q;

    .line 4
    .line 5
    iget-object v2, p0, Lp0/J$a;->e:Lb0/m1;

    .line 6
    .line 7
    iget-object p0, p0, Lp0/J$a;->c:Lp0/m;

    .line 8
    .line 9
    invoke-direct {v0, p0, v1, v2, p2}, Lp0/J$a;-><init>(Lp0/m;Lp0/q;Lb0/m1;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    iput-object p1, v0, Lp0/J$a;->b:Ljava/lang/Object;

    .line 13
    .line 14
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
    invoke-virtual {p0, p1, p2}, Lp0/J$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lp0/J$a;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lp0/J$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 4
    .line 5
    iget v2, v0, Lp0/J$a;->a:I

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    const/4 v4, 0x4

    .line 9
    const/4 v5, 0x3

    .line 10
    const/4 v6, 0x2

    .line 11
    if-eqz v2, :cond_3

    .line 12
    .line 13
    if-eq v2, v3, :cond_2

    .line 14
    .line 15
    if-eq v2, v6, :cond_1

    .line 16
    .line 17
    if-eq v2, v5, :cond_1

    .line 18
    .line 19
    if-ne v2, v4, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 23
    .line 24
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 25
    .line 26
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    throw v0

    .line 30
    :cond_1
    :goto_0
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    goto/16 :goto_6

    .line 34
    .line 35
    :cond_2
    iget-object v2, v0, Lp0/J$a;->b:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast v2, Li1/c;

    .line 38
    .line 39
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    move-object/from16 v7, p1

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_3
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    iget-object v2, v0, Lp0/J$a;->b:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast v2, Li1/c;

    .line 51
    .line 52
    iput-object v2, v0, Lp0/J$a;->b:Ljava/lang/Object;

    .line 53
    .line 54
    iput v3, v0, Lp0/J$a;->a:I

    .line 55
    .line 56
    invoke-static {v2, v0}, Lp0/J;->a(Li1/c;Lgi/a;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v7

    .line 60
    if-ne v7, v1, :cond_4

    .line 61
    .line 62
    goto/16 :goto_5

    .line 63
    .line 64
    :cond_4
    :goto_1
    check-cast v7, Li1/o;

    .line 65
    .line 66
    iget-object v8, v0, Lp0/J$a;->c:Lp0/m;

    .line 67
    .line 68
    iget-object v9, v8, Lp0/m;->c:Li1/x;

    .line 69
    .line 70
    iget-object v10, v7, Li1/o;->a:Ljava/lang/Object;

    .line 71
    .line 72
    const/4 v11, 0x0

    .line 73
    invoke-interface {v10, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v10

    .line 77
    check-cast v10, Li1/x;

    .line 78
    .line 79
    if-eqz v9, :cond_5

    .line 80
    .line 81
    iget-wide v12, v10, Li1/x;->b:J

    .line 82
    .line 83
    iget-wide v14, v9, Li1/x;->b:J

    .line 84
    .line 85
    sub-long/2addr v12, v14

    .line 86
    iget-object v14, v8, Lp0/m;->a:Lp1/p1;

    .line 87
    .line 88
    invoke-interface {v14}, Lp1/p1;->a()J

    .line 89
    .line 90
    .line 91
    move-result-wide v15

    .line 92
    cmp-long v12, v12, v15

    .line 93
    .line 94
    if-gez v12, :cond_5

    .line 95
    .line 96
    iget v12, v9, Li1/x;->i:I

    .line 97
    .line 98
    invoke-static {v14, v12}, LO/S;->i(Lp1/p1;I)F

    .line 99
    .line 100
    .line 101
    move-result v12

    .line 102
    iget-wide v13, v9, Li1/x;->c:J

    .line 103
    .line 104
    move v9, v12

    .line 105
    iget-wide v11, v10, Li1/x;->c:J

    .line 106
    .line 107
    invoke-static {v13, v14, v11, v12}, LU0/c;->e(JJ)J

    .line 108
    .line 109
    .line 110
    move-result-wide v11

    .line 111
    invoke-static {v11, v12}, LU0/c;->c(J)F

    .line 112
    .line 113
    .line 114
    move-result v11

    .line 115
    cmpg-float v9, v11, v9

    .line 116
    .line 117
    if-gez v9, :cond_5

    .line 118
    .line 119
    iget v9, v8, Lp0/m;->b:I

    .line 120
    .line 121
    add-int/2addr v9, v3

    .line 122
    iput v9, v8, Lp0/m;->b:I

    .line 123
    .line 124
    goto :goto_2

    .line 125
    :cond_5
    iput v3, v8, Lp0/m;->b:I

    .line 126
    .line 127
    :goto_2
    iput-object v10, v8, Lp0/m;->c:Li1/x;

    .line 128
    .line 129
    invoke-static {v7}, Lcom/apple/android/music/library3/librarypin/o;->j(Li1/o;)Z

    .line 130
    .line 131
    .line 132
    move-result v9

    .line 133
    const/4 v10, 0x0

    .line 134
    if-eqz v9, :cond_8

    .line 135
    .line 136
    iget v11, v7, Li1/o;->d:I

    .line 137
    .line 138
    and-int/lit8 v11, v11, 0x21

    .line 139
    .line 140
    if-eqz v11, :cond_8

    .line 141
    .line 142
    iget-object v11, v7, Li1/o;->a:Ljava/lang/Object;

    .line 143
    .line 144
    move-object v12, v11

    .line 145
    check-cast v12, Ljava/util/Collection;

    .line 146
    .line 147
    invoke-interface {v12}, Ljava/util/Collection;->size()I

    .line 148
    .line 149
    .line 150
    move-result v12

    .line 151
    const/4 v13, 0x0

    .line 152
    :goto_3
    if-ge v13, v12, :cond_7

    .line 153
    .line 154
    invoke-interface {v11, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    move-result-object v14

    .line 158
    check-cast v14, Li1/x;

    .line 159
    .line 160
    invoke-virtual {v14}, Li1/x;->b()Z

    .line 161
    .line 162
    .line 163
    move-result v14

    .line 164
    if-eqz v14, :cond_6

    .line 165
    .line 166
    goto :goto_4

    .line 167
    :cond_6
    add-int/lit8 v13, v13, 0x1

    .line 168
    .line 169
    goto :goto_3

    .line 170
    :cond_7
    iput-object v10, v0, Lp0/J$a;->b:Ljava/lang/Object;

    .line 171
    .line 172
    iput v6, v0, Lp0/J$a;->a:I

    .line 173
    .line 174
    iget-object v3, v0, Lp0/J$a;->d:Lp0/q;

    .line 175
    .line 176
    invoke-static {v2, v3, v8, v7, v0}, Lp0/J;->d(Li1/c;Lp0/q;Lp0/m;Li1/o;Lgi/a;)Ljava/lang/Object;

    .line 177
    .line 178
    .line 179
    move-result-object v0

    .line 180
    if-ne v0, v1, :cond_a

    .line 181
    .line 182
    goto :goto_5

    .line 183
    :cond_8
    :goto_4
    if-nez v9, :cond_a

    .line 184
    .line 185
    iget v6, v8, Lp0/m;->b:I

    .line 186
    .line 187
    iget-object v8, v0, Lp0/J$a;->e:Lb0/m1;

    .line 188
    .line 189
    if-ne v6, v3, :cond_9

    .line 190
    .line 191
    iput-object v10, v0, Lp0/J$a;->b:Ljava/lang/Object;

    .line 192
    .line 193
    iput v5, v0, Lp0/J$a;->a:I

    .line 194
    .line 195
    invoke-static {v2, v8, v7, v0}, Lp0/J;->e(Li1/c;Lb0/m1;Li1/o;Lgi/a;)Ljava/lang/Object;

    .line 196
    .line 197
    .line 198
    move-result-object v0

    .line 199
    if-ne v0, v1, :cond_a

    .line 200
    .line 201
    goto :goto_5

    .line 202
    :cond_9
    iput-object v10, v0, Lp0/J$a;->b:Ljava/lang/Object;

    .line 203
    .line 204
    iput v4, v0, Lp0/J$a;->a:I

    .line 205
    .line 206
    invoke-static {v2, v8, v7, v6, v0}, Lp0/J;->b(Li1/c;Lb0/m1;Li1/o;ILgi/a;)Ljava/lang/Object;

    .line 207
    .line 208
    .line 209
    move-result-object v0

    .line 210
    if-ne v0, v1, :cond_a

    .line 211
    .line 212
    :goto_5
    return-object v1

    .line 213
    :cond_a
    :goto_6
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 214
    .line 215
    return-object v0
.end method
