.class public final LVa/l;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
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
    c = "com.apple.android.music.shaders.ui.bubble.MetalShaderGenerationBubbleKt$startGenerationBubbleAnimation$1"
    f = "MetalShaderGenerationBubble.kt"
    l = {
        0x1c3
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LI/c<",
            "LO1/f;",
            "LI/o;",
            ">;>;"
        }
    .end annotation
.end field

.field public final synthetic c:I

.field public final synthetic d:LTa/g;


# direct methods
.method public constructor <init>(Ljava/util/List;ILTa/g;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LI/c<",
            "LO1/f;",
            "LI/o;",
            ">;>;I",
            "LTa/g;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LVa/l;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LVa/l;->b:Ljava/util/List;

    .line 2
    .line 3
    iput p2, p0, LVa/l;->c:I

    .line 4
    .line 5
    iput-object p3, p0, LVa/l;->d:LTa/g;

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
    new-instance p1, LVa/l;

    .line 2
    .line 3
    iget v0, p0, LVa/l;->c:I

    .line 4
    .line 5
    iget-object v1, p0, LVa/l;->d:LTa/g;

    .line 6
    .line 7
    iget-object p0, p0, LVa/l;->b:Ljava/util/List;

    .line 8
    .line 9
    invoke-direct {p1, p0, v0, v1, p2}, LVa/l;-><init>(Ljava/util/List;ILTa/g;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, LVa/l;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LVa/l;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LVa/l;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 18

    .line 1
    move-object/from16 v4, p0

    .line 2
    .line 3
    const/16 v0, 0x1f4

    .line 4
    .line 5
    sget-object v6, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 6
    .line 7
    iget v1, v4, LVa/l;->a:I

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    if-eqz v1, :cond_1

    .line 11
    .line 12
    if-ne v1, v2, :cond_0

    .line 13
    .line 14
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    goto/16 :goto_4

    .line 18
    .line 19
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 20
    .line 21
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 22
    .line 23
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    throw v0

    .line 27
    :cond_1
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    iget-object v1, v4, LVa/l;->b:Ljava/util/List;

    .line 31
    .line 32
    iget v3, v4, LVa/l;->c:I

    .line 33
    .line 34
    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    check-cast v1, LI/c;

    .line 39
    .line 40
    iget-object v3, v4, LVa/l;->d:LTa/g;

    .line 41
    .line 42
    invoke-static {v3}, LVa/k;->h(LTa/g;)F

    .line 43
    .line 44
    .line 45
    move-result v5

    .line 46
    move-object v7, v1

    .line 47
    new-instance v1, LO1/f;

    .line 48
    .line 49
    invoke-direct {v1, v5}, LO1/f;-><init>(F)V

    .line 50
    .line 51
    .line 52
    sget-object v5, LTa/g;->WAIT:LTa/g;

    .line 53
    .line 54
    const/16 v8, 0x8ca

    .line 55
    .line 56
    if-eq v3, v5, :cond_3

    .line 57
    .line 58
    sget-object v9, LTa/g;->EXIT:LTa/g;

    .line 59
    .line 60
    if-ne v3, v9, :cond_2

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_2
    move v11, v0

    .line 64
    goto :goto_1

    .line 65
    :cond_3
    :goto_0
    move v11, v8

    .line 66
    :goto_1
    add-int/lit16 v12, v11, 0x1f4

    .line 67
    .line 68
    if-eq v3, v5, :cond_5

    .line 69
    .line 70
    sget-object v5, LTa/g;->EXIT:LTa/g;

    .line 71
    .line 72
    if-ne v3, v5, :cond_4

    .line 73
    .line 74
    goto :goto_2

    .line 75
    :cond_4
    move v8, v0

    .line 76
    :cond_5
    :goto_2
    add-int v13, v12, v8

    .line 77
    .line 78
    sget-object v5, LVa/k$b;->a:[I

    .line 79
    .line 80
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 81
    .line 82
    .line 83
    move-result v8

    .line 84
    aget v5, v5, v8

    .line 85
    .line 86
    const/4 v8, 0x0

    .line 87
    const/4 v9, 0x2

    .line 88
    const/4 v10, 0x0

    .line 89
    if-eq v5, v2, :cond_8

    .line 90
    .line 91
    if-eq v5, v9, :cond_8

    .line 92
    .line 93
    const/4 v14, 0x3

    .line 94
    if-eq v5, v14, :cond_8

    .line 95
    .line 96
    const/4 v14, 0x4

    .line 97
    if-eq v5, v14, :cond_7

    .line 98
    .line 99
    const/4 v10, 0x5

    .line 100
    if-eq v5, v10, :cond_6

    .line 101
    .line 102
    const/4 v0, 0x6

    .line 103
    const/4 v3, 0x0

    .line 104
    invoke-static {v8, v8, v3, v0}, LI/m;->f(IILI/B;I)LI/R0;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    goto :goto_3

    .line 109
    :cond_6
    new-instance v5, LI/X;

    .line 110
    .line 111
    new-instance v10, LI/X$b;

    .line 112
    .line 113
    invoke-direct {v10}, LI/X$b;-><init>()V

    .line 114
    .line 115
    .line 116
    iput v0, v10, LI/Y;->a:I

    .line 117
    .line 118
    sget-object v0, LTa/n;->h:Ljava/util/List;

    .line 119
    .line 120
    invoke-interface {v0, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    invoke-virtual {v10, v8, v0}, LI/X$b;->b(ILjava/lang/Object;)LI/X$a;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    sget-object v8, LTa/n;->j:LI/w;

    .line 129
    .line 130
    iput-object v8, v0, LAj/C;->b:Ljava/lang/Object;

    .line 131
    .line 132
    invoke-static {v3}, LVa/k;->h(LTa/g;)F

    .line 133
    .line 134
    .line 135
    move-result v0

    .line 136
    new-instance v3, LO1/f;

    .line 137
    .line 138
    invoke-direct {v3, v0}, LO1/f;-><init>(F)V

    .line 139
    .line 140
    .line 141
    iget v0, v10, LI/Y;->a:I

    .line 142
    .line 143
    invoke-virtual {v10, v0, v3}, LI/X$b;->b(ILjava/lang/Object;)LI/X$a;

    .line 144
    .line 145
    .line 146
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 147
    .line 148
    invoke-direct {v5, v10}, LI/X;-><init>(LI/X$b;)V

    .line 149
    .line 150
    .line 151
    move-object v0, v5

    .line 152
    goto :goto_3

    .line 153
    :cond_7
    sget-object v0, LTa/n;->h:Ljava/util/List;

    .line 154
    .line 155
    invoke-interface {v0, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    move-result-object v5

    .line 159
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    move-result-object v15

    .line 163
    invoke-interface {v0, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 164
    .line 165
    .line 166
    move-result-object v16

    .line 167
    invoke-static {v3}, LVa/k;->h(LTa/g;)F

    .line 168
    .line 169
    .line 170
    move-result v0

    .line 171
    new-instance v3, LO1/f;

    .line 172
    .line 173
    invoke-direct {v3, v0}, LO1/f;-><init>(F)V

    .line 174
    .line 175
    .line 176
    invoke-static {v13, v12, v14, v12}, LG3/f;->a(IIII)I

    .line 177
    .line 178
    .line 179
    move-result v13

    .line 180
    move-object/from16 v17, v3

    .line 181
    .line 182
    move-object v14, v5

    .line 183
    invoke-static/range {v10 .. v17}, LTa/G;->a(IIIILjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)LI/Z;

    .line 184
    .line 185
    .line 186
    move-result-object v0

    .line 187
    goto :goto_3

    .line 188
    :cond_8
    sget-object v0, LTa/n;->h:Ljava/util/List;

    .line 189
    .line 190
    invoke-interface {v0, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 191
    .line 192
    .line 193
    move-result-object v14

    .line 194
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 195
    .line 196
    .line 197
    move-result-object v15

    .line 198
    invoke-interface {v0, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 199
    .line 200
    .line 201
    move-result-object v16

    .line 202
    invoke-static {v3}, LVa/k;->h(LTa/g;)F

    .line 203
    .line 204
    .line 205
    move-result v0

    .line 206
    new-instance v3, LO1/f;

    .line 207
    .line 208
    invoke-direct {v3, v0}, LO1/f;-><init>(F)V

    .line 209
    .line 210
    .line 211
    move-object/from16 v17, v3

    .line 212
    .line 213
    invoke-static/range {v10 .. v17}, LTa/G;->a(IIIILjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)LI/Z;

    .line 214
    .line 215
    .line 216
    move-result-object v0

    .line 217
    :goto_3
    iput v2, v4, LVa/l;->a:I

    .line 218
    .line 219
    const/4 v3, 0x0

    .line 220
    const/16 v5, 0xc

    .line 221
    .line 222
    move-object v2, v0

    .line 223
    move-object v0, v7

    .line 224
    invoke-static/range {v0 .. v5}, LI/c;->c(LI/c;Ljava/lang/Object;LI/l;Loi/l;Lkotlin/coroutines/Continuation;I)Ljava/lang/Object;

    .line 225
    .line 226
    .line 227
    move-result-object v0

    .line 228
    if-ne v0, v6, :cond_9

    .line 229
    .line 230
    return-object v6

    .line 231
    :cond_9
    :goto_4
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 232
    .line 233
    return-object v0
.end method
