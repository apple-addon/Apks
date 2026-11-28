.class public final LF/d$a;
.super Lgi/h;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LF/d;->iterator()Ljava/util/Iterator;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/h;",
        "Loi/p<",
        "LFj/k<",
        "-",
        "Ljava/util/Map$Entry<",
        "+TK;+TV;>;>;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "androidx.collection.Entries$iterator$1"
    f = "ScatterMap.kt"
    l = {
        0x586
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:LF/d;

.field public b:[J

.field public c:I

.field public d:I

.field public e:I

.field public f:I

.field public g:J

.field public h:I

.field public synthetic j:Ljava/lang/Object;

.field public final synthetic k:LF/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF/d<",
            "TK;TV;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LF/d;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LF/d<",
            "TK;TV;>;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LF/d$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LF/d$a;->k:LF/d;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, Lgi/h;-><init>(ILkotlin/coroutines/Continuation;)V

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
    new-instance v0, LF/d$a;

    .line 2
    .line 3
    iget-object p0, p0, LF/d$a;->k:LF/d;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2}, LF/d$a;-><init>(LF/d;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, LF/d$a;->j:Ljava/lang/Object;

    .line 9
    .line 10
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LFj/k;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, LF/d$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LF/d$a;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LF/d$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 4
    .line 5
    iget v2, v0, LF/d$a;->h:I

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    const/16 v5, 0x8

    .line 9
    .line 10
    if-eqz v2, :cond_1

    .line 11
    .line 12
    if-ne v2, v3, :cond_0

    .line 13
    .line 14
    iget v2, v0, LF/d$a;->f:I

    .line 15
    .line 16
    iget v6, v0, LF/d$a;->e:I

    .line 17
    .line 18
    iget-wide v7, v0, LF/d$a;->g:J

    .line 19
    .line 20
    iget v9, v0, LF/d$a;->d:I

    .line 21
    .line 22
    iget v10, v0, LF/d$a;->c:I

    .line 23
    .line 24
    iget-object v11, v0, LF/d$a;->b:[J

    .line 25
    .line 26
    iget-object v12, v0, LF/d$a;->a:LF/d;

    .line 27
    .line 28
    iget-object v13, v0, LF/d$a;->j:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast v13, LFj/k;

    .line 31
    .line 32
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    goto/16 :goto_2

    .line 36
    .line 37
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 38
    .line 39
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 40
    .line 41
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    throw v0

    .line 45
    :cond_1
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    iget-object v2, v0, LF/d$a;->j:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast v2, LFj/k;

    .line 51
    .line 52
    iget-object v6, v0, LF/d$a;->k:LF/d;

    .line 53
    .line 54
    iget-object v7, v6, LF/d;->a:LF/V;

    .line 55
    .line 56
    iget-object v7, v7, LF/V;->a:[J

    .line 57
    .line 58
    array-length v8, v7

    .line 59
    add-int/lit8 v8, v8, -0x2

    .line 60
    .line 61
    if-ltz v8, :cond_6

    .line 62
    .line 63
    const/4 v9, 0x0

    .line 64
    :goto_0
    aget-wide v10, v7, v9

    .line 65
    .line 66
    not-long v12, v10

    .line 67
    const/4 v14, 0x7

    .line 68
    shl-long/2addr v12, v14

    .line 69
    and-long/2addr v12, v10

    .line 70
    const-wide v14, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 71
    .line 72
    .line 73
    .line 74
    .line 75
    and-long/2addr v12, v14

    .line 76
    cmp-long v12, v12, v14

    .line 77
    .line 78
    if-eqz v12, :cond_5

    .line 79
    .line 80
    sub-int v12, v9, v8

    .line 81
    .line 82
    not-int v12, v12

    .line 83
    ushr-int/lit8 v12, v12, 0x1f

    .line 84
    .line 85
    rsub-int/lit8 v12, v12, 0x8

    .line 86
    .line 87
    move v13, v12

    .line 88
    move-object v12, v6

    .line 89
    move v6, v13

    .line 90
    move-object v13, v2

    .line 91
    const/4 v2, 0x0

    .line 92
    move-wide/from16 v18, v10

    .line 93
    .line 94
    move-object v11, v7

    .line 95
    move v10, v8

    .line 96
    move-wide/from16 v7, v18

    .line 97
    .line 98
    :goto_1
    if-ge v2, v6, :cond_4

    .line 99
    .line 100
    const-wide/16 v14, 0xff

    .line 101
    .line 102
    and-long/2addr v14, v7

    .line 103
    const-wide/16 v16, 0x80

    .line 104
    .line 105
    cmp-long v14, v14, v16

    .line 106
    .line 107
    if-gez v14, :cond_2

    .line 108
    .line 109
    shl-int/lit8 v14, v9, 0x3

    .line 110
    .line 111
    add-int/2addr v14, v2

    .line 112
    new-instance v15, LF/x;

    .line 113
    .line 114
    iget-object v4, v12, LF/d;->a:LF/V;

    .line 115
    .line 116
    move/from16 v17, v5

    .line 117
    .line 118
    iget-object v5, v4, LF/V;->b:[Ljava/lang/Object;

    .line 119
    .line 120
    aget-object v5, v5, v14

    .line 121
    .line 122
    iget-object v4, v4, LF/V;->c:[Ljava/lang/Object;

    .line 123
    .line 124
    aget-object v4, v4, v14

    .line 125
    .line 126
    invoke-direct {v15, v5, v4}, LF/x;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 127
    .line 128
    .line 129
    iput-object v13, v0, LF/d$a;->j:Ljava/lang/Object;

    .line 130
    .line 131
    iput-object v12, v0, LF/d$a;->a:LF/d;

    .line 132
    .line 133
    iput-object v11, v0, LF/d$a;->b:[J

    .line 134
    .line 135
    iput v10, v0, LF/d$a;->c:I

    .line 136
    .line 137
    iput v9, v0, LF/d$a;->d:I

    .line 138
    .line 139
    iput-wide v7, v0, LF/d$a;->g:J

    .line 140
    .line 141
    iput v6, v0, LF/d$a;->e:I

    .line 142
    .line 143
    iput v2, v0, LF/d$a;->f:I

    .line 144
    .line 145
    iput v3, v0, LF/d$a;->h:I

    .line 146
    .line 147
    invoke-virtual {v13, v15, v0}, LFj/k;->a(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lfi/a;

    .line 148
    .line 149
    .line 150
    move-result-object v4

    .line 151
    if-ne v4, v1, :cond_3

    .line 152
    .line 153
    return-object v1

    .line 154
    :cond_2
    :goto_2
    move/from16 v17, v5

    .line 155
    .line 156
    :cond_3
    shr-long v7, v7, v17

    .line 157
    .line 158
    add-int/2addr v2, v3

    .line 159
    move/from16 v5, v17

    .line 160
    .line 161
    goto :goto_1

    .line 162
    :cond_4
    move v4, v5

    .line 163
    if-ne v6, v4, :cond_6

    .line 164
    .line 165
    move v8, v10

    .line 166
    move-object v7, v11

    .line 167
    move-object v6, v12

    .line 168
    move-object v2, v13

    .line 169
    goto :goto_3

    .line 170
    :cond_5
    move v4, v5

    .line 171
    :goto_3
    if-eq v9, v8, :cond_6

    .line 172
    .line 173
    add-int/lit8 v9, v9, 0x1

    .line 174
    .line 175
    move v5, v4

    .line 176
    goto :goto_0

    .line 177
    :cond_6
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 178
    .line 179
    return-object v0
.end method
