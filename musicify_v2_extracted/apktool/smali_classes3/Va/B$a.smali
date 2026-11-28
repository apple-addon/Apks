.class public final LVa/B$a;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LVa/B;->a(Loi/a;Loi/a;FLoi/a;Lz0/n;I)V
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
    c = "com.apple.android.music.shaders.ui.bubble.MetalShaderRefinementBubbleKt$MetalShaderRefinementBubble$1$1"
    f = "MetalShaderRefinementBubble.kt"
    l = {
        0x7a,
        0x7c
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:Z

.field public final synthetic d:LI/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/c<",
            "Ljava/lang/Float;",
            "LI/o;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic e:LI/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/c<",
            "Ljava/lang/Float;",
            "LI/o;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic f:LI/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/c<",
            "LO1/f;",
            "LI/o;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic g:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LO1/f;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(ZLI/c;LI/c;LI/c;Ljava/util/List;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "LI/c<",
            "Ljava/lang/Float;",
            "LI/o;",
            ">;",
            "LI/c<",
            "Ljava/lang/Float;",
            "LI/o;",
            ">;",
            "LI/c<",
            "LO1/f;",
            "LI/o;",
            ">;",
            "Ljava/util/List<",
            "LO1/f;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LVa/B$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-boolean p1, p0, LVa/B$a;->c:Z

    .line 2
    .line 3
    iput-object p2, p0, LVa/B$a;->d:LI/c;

    .line 4
    .line 5
    iput-object p3, p0, LVa/B$a;->e:LI/c;

    .line 6
    .line 7
    iput-object p4, p0, LVa/B$a;->f:LI/c;

    .line 8
    .line 9
    iput-object p5, p0, LVa/B$a;->g:Ljava/util/List;

    .line 10
    .line 11
    const/4 p1, 0x2

    .line 12
    invoke-direct {p0, p1, p6}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 7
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
    new-instance v0, LVa/B$a;

    .line 2
    .line 3
    iget-object v4, p0, LVa/B$a;->f:LI/c;

    .line 4
    .line 5
    iget-object v5, p0, LVa/B$a;->g:Ljava/util/List;

    .line 6
    .line 7
    iget-boolean v1, p0, LVa/B$a;->c:Z

    .line 8
    .line 9
    iget-object v2, p0, LVa/B$a;->d:LI/c;

    .line 10
    .line 11
    iget-object v3, p0, LVa/B$a;->e:LI/c;

    .line 12
    .line 13
    move-object v6, p2

    .line 14
    invoke-direct/range {v0 .. v6}, LVa/B$a;-><init>(ZLI/c;LI/c;LI/c;Ljava/util/List;Lkotlin/coroutines/Continuation;)V

    .line 15
    .line 16
    .line 17
    iput-object p1, v0, LVa/B$a;->b:Ljava/lang/Object;

    .line 18
    .line 19
    return-object v0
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
    invoke-virtual {p0, p1, p2}, LVa/B$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LVa/B$a;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LVa/B$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x3

    .line 5
    const/4 v3, 0x1

    .line 6
    const/4 v4, 0x2

    .line 7
    sget-object v5, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 8
    .line 9
    iget v6, v0, LVa/B$a;->a:I

    .line 10
    .line 11
    if-eqz v6, :cond_2

    .line 12
    .line 13
    if-eq v6, v3, :cond_1

    .line 14
    .line 15
    if-ne v6, v4, :cond_0

    .line 16
    .line 17
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    goto/16 :goto_2

    .line 21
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
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    move/from16 v16, v4

    .line 34
    .line 35
    goto/16 :goto_0

    .line 36
    .line 37
    :cond_2
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    iget-object v6, v0, LVa/B$a;->b:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast v6, LNj/G;

    .line 43
    .line 44
    iget-object v7, v0, LVa/B$a;->g:Ljava/util/List;

    .line 45
    .line 46
    const/4 v8, 0x0

    .line 47
    iget-boolean v9, v0, LVa/B$a;->c:Z

    .line 48
    .line 49
    const/4 v10, 0x0

    .line 50
    iget-object v11, v0, LVa/B$a;->f:LI/c;

    .line 51
    .line 52
    iget-object v12, v0, LVa/B$a;->e:LI/c;

    .line 53
    .line 54
    iget-object v13, v0, LVa/B$a;->d:LI/c;

    .line 55
    .line 56
    if-eqz v9, :cond_4

    .line 57
    .line 58
    invoke-static {v13, v10, v6}, LL0/a;->p(LI/c;FLNj/G;)V

    .line 59
    .line 60
    .line 61
    sget-object v9, LTa/l0;->a:Ljava/util/List;

    .line 62
    .line 63
    invoke-static {v9}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v10

    .line 67
    check-cast v10, Ljava/lang/Number;

    .line 68
    .line 69
    invoke-virtual {v10}, Ljava/lang/Number;->floatValue()F

    .line 70
    .line 71
    .line 72
    move-result v10

    .line 73
    invoke-static {v12, v10, v6}, LL0/a;->p(LI/c;FLNj/G;)V

    .line 74
    .line 75
    .line 76
    new-instance v10, LVa/B$a$a;

    .line 77
    .line 78
    invoke-direct {v10, v11, v7, v8}, LVa/B$a$a;-><init>(LI/c;Ljava/util/List;Lkotlin/coroutines/Continuation;)V

    .line 79
    .line 80
    .line 81
    invoke-static {v6, v8, v8, v10, v2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 82
    .line 83
    .line 84
    sget-object v10, LI/D;->a:LI/w;

    .line 85
    .line 86
    const/16 v14, 0x960

    .line 87
    .line 88
    invoke-static {v14, v1, v10, v4}, LI/m;->f(IILI/B;I)LI/R0;

    .line 89
    .line 90
    .line 91
    move-result-object v10

    .line 92
    const/high16 v15, 0x3f800000    # 1.0f

    .line 93
    .line 94
    invoke-static {v13, v15, v10, v6}, LL0/a;->o(LI/c;FLI/l;LNj/G;)LNj/J0;

    .line 95
    .line 96
    .line 97
    move-result-object v10

    .line 98
    invoke-static {v9}, Lbi/v;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v13

    .line 102
    check-cast v13, Ljava/lang/Number;

    .line 103
    .line 104
    invoke-virtual {v13}, Ljava/lang/Number;->floatValue()F

    .line 105
    .line 106
    .line 107
    move-result v13

    .line 108
    invoke-static {v9}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object v15

    .line 112
    move/from16 v16, v4

    .line 113
    .line 114
    invoke-interface {v9, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object v4

    .line 118
    invoke-static {v9}, Lbi/v;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object v9

    .line 122
    move/from16 v17, v3

    .line 123
    .line 124
    new-instance v3, LI/X;

    .line 125
    .line 126
    new-instance v2, LI/X$b;

    .line 127
    .line 128
    invoke-direct {v2}, LI/X$b;-><init>()V

    .line 129
    .line 130
    .line 131
    iput v14, v2, LI/Y;->a:I

    .line 132
    .line 133
    invoke-virtual {v2, v1, v15}, LI/X$b;->b(ILjava/lang/Object;)LI/X$a;

    .line 134
    .line 135
    .line 136
    const/16 v15, 0x320

    .line 137
    .line 138
    invoke-virtual {v2, v15, v4}, LI/X$b;->b(ILjava/lang/Object;)LI/X$a;

    .line 139
    .line 140
    .line 141
    invoke-virtual {v2, v14, v9}, LI/X$b;->b(ILjava/lang/Object;)LI/X$a;

    .line 142
    .line 143
    .line 144
    sget-object v4, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 145
    .line 146
    invoke-direct {v3, v2}, LI/X;-><init>(LI/X$b;)V

    .line 147
    .line 148
    .line 149
    invoke-static {v12, v13, v3, v6}, LL0/a;->o(LI/c;FLI/l;LNj/G;)LNj/J0;

    .line 150
    .line 151
    .line 152
    move-result-object v2

    .line 153
    new-instance v3, LVa/B$a$c;

    .line 154
    .line 155
    invoke-direct {v3, v11, v7, v8}, LVa/B$a$c;-><init>(LI/c;Ljava/util/List;Lkotlin/coroutines/Continuation;)V

    .line 156
    .line 157
    .line 158
    const/4 v4, 0x3

    .line 159
    invoke-static {v6, v8, v8, v3, v4}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 160
    .line 161
    .line 162
    move-result-object v3

    .line 163
    new-array v4, v4, [LNj/r0;

    .line 164
    .line 165
    aput-object v10, v4, v1

    .line 166
    .line 167
    aput-object v2, v4, v17

    .line 168
    .line 169
    aput-object v3, v4, v16

    .line 170
    .line 171
    invoke-static {v4}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 172
    .line 173
    .line 174
    move-result-object v1

    .line 175
    sget-object v2, LTa/s;->a:LTa/s;

    .line 176
    .line 177
    sget-object v3, LTa/g;->REFINEMENT:LTa/g;

    .line 178
    .line 179
    move/from16 v4, v17

    .line 180
    .line 181
    iput v4, v0, LVa/B$a;->a:I

    .line 182
    .line 183
    invoke-virtual {v2, v3, v1, v0}, LTa/s;->b(LTa/g;Ljava/util/List;Lgi/c;)Ljava/lang/Object;

    .line 184
    .line 185
    .line 186
    move-result-object v1

    .line 187
    if-ne v1, v5, :cond_3

    .line 188
    .line 189
    goto :goto_1

    .line 190
    :cond_3
    :goto_0
    sget-object v1, LTa/s;->a:LTa/s;

    .line 191
    .line 192
    move/from16 v2, v16

    .line 193
    .line 194
    iput v2, v0, LVa/B$a;->a:I

    .line 195
    .line 196
    invoke-virtual {v1, v0}, LTa/s;->c(Lgi/c;)Ljava/lang/Object;

    .line 197
    .line 198
    .line 199
    move-result-object v0

    .line 200
    if-ne v0, v5, :cond_5

    .line 201
    .line 202
    :goto_1
    return-object v5

    .line 203
    :cond_4
    invoke-static {v13, v10, v6}, LL0/a;->p(LI/c;FLNj/G;)V

    .line 204
    .line 205
    .line 206
    sget-object v0, LTa/l0;->a:Ljava/util/List;

    .line 207
    .line 208
    invoke-static {v0}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 209
    .line 210
    .line 211
    move-result-object v0

    .line 212
    check-cast v0, Ljava/lang/Number;

    .line 213
    .line 214
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 215
    .line 216
    .line 217
    move-result v0

    .line 218
    invoke-static {v12, v0, v6}, LL0/a;->p(LI/c;FLNj/G;)V

    .line 219
    .line 220
    .line 221
    new-instance v0, LVa/B$a$b;

    .line 222
    .line 223
    invoke-direct {v0, v11, v7, v8}, LVa/B$a$b;-><init>(LI/c;Ljava/util/List;Lkotlin/coroutines/Continuation;)V

    .line 224
    .line 225
    .line 226
    const/4 v4, 0x3

    .line 227
    invoke-static {v6, v8, v8, v0, v4}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 228
    .line 229
    .line 230
    :cond_5
    :goto_2
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 231
    .line 232
    return-object v0
.end method
