.class public final LF/M$a$a;
.super Lgi/h;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LF/M$a;-><init>(LF/M;)V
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
        "-TE;>;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "androidx.collection.MutableSetWrapper$iterator$1$iterator$1"
    f = "ScatterSet.kt"
    l = {
        0x4a4
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:LF/M$a;

.field public b:LF/M;

.field public c:[J

.field public d:I

.field public e:I

.field public f:I

.field public g:I

.field public h:J

.field public j:I

.field public synthetic k:Ljava/lang/Object;

.field public final synthetic l:LF/M;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF/M<",
            "TE;>;"
        }
    .end annotation
.end field

.field public final synthetic x:LF/M$a;


# direct methods
.method public constructor <init>(LF/M;LF/M$a;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LF/M<",
            "TE;>;",
            "LF/M$a;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LF/M$a$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LF/M$a$a;->l:LF/M;

    .line 2
    .line 3
    iput-object p2, p0, LF/M$a$a;->x:LF/M$a;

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
    new-instance v0, LF/M$a$a;

    .line 2
    .line 3
    iget-object v1, p0, LF/M$a$a;->l:LF/M;

    .line 4
    .line 5
    iget-object p0, p0, LF/M$a$a;->x:LF/M$a;

    .line 6
    .line 7
    invoke-direct {v0, v1, p0, p2}, LF/M$a$a;-><init>(LF/M;LF/M$a;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, LF/M$a$a;->k:Ljava/lang/Object;

    .line 11
    .line 12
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
    invoke-virtual {p0, p1, p2}, LF/M$a$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LF/M$a$a;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LF/M$a$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 4
    .line 5
    iget v2, v0, LF/M$a$a;->j:I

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
    iget v2, v0, LF/M$a$a;->g:I

    .line 15
    .line 16
    iget v6, v0, LF/M$a$a;->f:I

    .line 17
    .line 18
    iget-wide v7, v0, LF/M$a$a;->h:J

    .line 19
    .line 20
    iget v9, v0, LF/M$a$a;->e:I

    .line 21
    .line 22
    iget v10, v0, LF/M$a$a;->d:I

    .line 23
    .line 24
    iget-object v11, v0, LF/M$a$a;->c:[J

    .line 25
    .line 26
    iget-object v12, v0, LF/M$a$a;->b:LF/M;

    .line 27
    .line 28
    iget-object v13, v0, LF/M$a$a;->a:LF/M$a;

    .line 29
    .line 30
    iget-object v14, v0, LF/M$a$a;->k:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast v14, LFj/k;

    .line 33
    .line 34
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    goto/16 :goto_2

    .line 38
    .line 39
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 40
    .line 41
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 42
    .line 43
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    throw v0

    .line 47
    :cond_1
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    iget-object v2, v0, LF/M$a$a;->k:Ljava/lang/Object;

    .line 51
    .line 52
    check-cast v2, LFj/k;

    .line 53
    .line 54
    iget-object v6, v0, LF/M$a$a;->l:LF/M;

    .line 55
    .line 56
    iget-object v7, v6, LF/M;->b:LF/L;

    .line 57
    .line 58
    iget-object v7, v7, LF/X;->a:[J

    .line 59
    .line 60
    array-length v8, v7

    .line 61
    add-int/lit8 v8, v8, -0x2

    .line 62
    .line 63
    if-ltz v8, :cond_5

    .line 64
    .line 65
    iget-object v9, v0, LF/M$a$a;->x:LF/M$a;

    .line 66
    .line 67
    const/4 v10, 0x0

    .line 68
    :goto_0
    aget-wide v11, v7, v10

    .line 69
    .line 70
    not-long v13, v11

    .line 71
    const/4 v15, 0x7

    .line 72
    shl-long/2addr v13, v15

    .line 73
    and-long/2addr v13, v11

    .line 74
    const-wide v15, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    and-long/2addr v13, v15

    .line 80
    cmp-long v13, v13, v15

    .line 81
    .line 82
    if-eqz v13, :cond_4

    .line 83
    .line 84
    sub-int v13, v10, v8

    .line 85
    .line 86
    not-int v13, v13

    .line 87
    ushr-int/lit8 v13, v13, 0x1f

    .line 88
    .line 89
    rsub-int/lit8 v13, v13, 0x8

    .line 90
    .line 91
    move-object v14, v2

    .line 92
    const/4 v2, 0x0

    .line 93
    move-wide/from16 v19, v11

    .line 94
    .line 95
    move-object v12, v6

    .line 96
    move-object v11, v7

    .line 97
    move v6, v13

    .line 98
    move-object v13, v9

    .line 99
    move v9, v10

    .line 100
    move v10, v8

    .line 101
    move-wide/from16 v7, v19

    .line 102
    .line 103
    :goto_1
    if-ge v2, v6, :cond_3

    .line 104
    .line 105
    const-wide/16 v15, 0xff

    .line 106
    .line 107
    and-long/2addr v15, v7

    .line 108
    const-wide/16 v17, 0x80

    .line 109
    .line 110
    cmp-long v15, v15, v17

    .line 111
    .line 112
    if-gez v15, :cond_2

    .line 113
    .line 114
    shl-int/lit8 v15, v9, 0x3

    .line 115
    .line 116
    add-int/2addr v15, v2

    .line 117
    iput v15, v13, LF/M$a;->a:I

    .line 118
    .line 119
    iget-object v4, v12, LF/M;->b:LF/L;

    .line 120
    .line 121
    iget-object v4, v4, LF/X;->b:[Ljava/lang/Object;

    .line 122
    .line 123
    aget-object v4, v4, v15

    .line 124
    .line 125
    iput-object v14, v0, LF/M$a$a;->k:Ljava/lang/Object;

    .line 126
    .line 127
    iput-object v13, v0, LF/M$a$a;->a:LF/M$a;

    .line 128
    .line 129
    iput-object v12, v0, LF/M$a$a;->b:LF/M;

    .line 130
    .line 131
    iput-object v11, v0, LF/M$a$a;->c:[J

    .line 132
    .line 133
    iput v10, v0, LF/M$a$a;->d:I

    .line 134
    .line 135
    iput v9, v0, LF/M$a$a;->e:I

    .line 136
    .line 137
    iput-wide v7, v0, LF/M$a$a;->h:J

    .line 138
    .line 139
    iput v6, v0, LF/M$a$a;->f:I

    .line 140
    .line 141
    iput v2, v0, LF/M$a$a;->g:I

    .line 142
    .line 143
    iput v3, v0, LF/M$a$a;->j:I

    .line 144
    .line 145
    invoke-virtual {v14, v4, v0}, LFj/k;->a(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lfi/a;

    .line 146
    .line 147
    .line 148
    move-result-object v4

    .line 149
    if-ne v4, v1, :cond_2

    .line 150
    .line 151
    return-object v1

    .line 152
    :cond_2
    :goto_2
    shr-long/2addr v7, v5

    .line 153
    add-int/2addr v2, v3

    .line 154
    goto :goto_1

    .line 155
    :cond_3
    if-ne v6, v5, :cond_5

    .line 156
    .line 157
    move v8, v10

    .line 158
    move-object v7, v11

    .line 159
    move-object v6, v12

    .line 160
    move-object v2, v14

    .line 161
    move v10, v9

    .line 162
    move-object v9, v13

    .line 163
    :cond_4
    if-eq v10, v8, :cond_5

    .line 164
    .line 165
    add-int/lit8 v10, v10, 0x1

    .line 166
    .line 167
    goto :goto_0

    .line 168
    :cond_5
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 169
    .line 170
    return-object v0
.end method
