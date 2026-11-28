.class public final LK/j$a;
.super Lgi/h;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LK/j;->invoke(Li1/E;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
    c = "androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect$pointerInputNode$1$1"
    f = "AndroidOverscroll.android.kt"
    l = {
        0x30f,
        0x313
    }
    m = "invokeSuspend"
    v = 0x1
.end annotation


# instance fields
.field public a:I

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:LK/k;


# direct methods
.method public constructor <init>(LK/k;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LK/k;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LK/j$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LK/j$a;->c:LK/k;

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
    new-instance v0, LK/j$a;

    .line 2
    .line 3
    iget-object p0, p0, LK/j$a;->c:LK/k;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2}, LK/j$a;-><init>(LK/k;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, LK/j$a;->b:Ljava/lang/Object;

    .line 9
    .line 10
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
    invoke-virtual {p0, p1, p2}, LK/j$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LK/j$a;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LK/j$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, LK/j$a;->a:I

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x2

    .line 7
    const/4 v4, 0x1

    .line 8
    iget-object v5, p0, LK/j$a;->c:LK/k;

    .line 9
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
    iget-object v1, p0, LK/j$a;->b:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast v1, Li1/c;

    .line 19
    .line 20
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    goto :goto_2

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
    iget-object v1, p0, LK/j$a;->b:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast v1, Li1/c;

    .line 35
    .line 36
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    iget-object p1, p0, LK/j$a;->b:Ljava/lang/Object;

    .line 44
    .line 45
    move-object v1, p1

    .line 46
    check-cast v1, Li1/c;

    .line 47
    .line 48
    iput-object v1, p0, LK/j$a;->b:Ljava/lang/Object;

    .line 49
    .line 50
    iput v4, p0, LK/j$a;->a:I

    .line 51
    .line 52
    invoke-static {v1, v2, p0, v3}, LO/n1;->c(Li1/c;Li1/p;Lkotlin/coroutines/Continuation;I)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    if-ne p1, v0, :cond_3

    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_3
    :goto_0
    check-cast p1, Li1/x;

    .line 60
    .line 61
    iget-wide v6, p1, Li1/x;->a:J

    .line 62
    .line 63
    iput-wide v6, v5, LK/k;->h:J

    .line 64
    .line 65
    iget-wide v6, p1, Li1/x;->c:J

    .line 66
    .line 67
    iput-wide v6, v5, LK/k;->b:J

    .line 68
    .line 69
    :cond_4
    iput-object v1, p0, LK/j$a;->b:Ljava/lang/Object;

    .line 70
    .line 71
    iput v3, p0, LK/j$a;->a:I

    .line 72
    .line 73
    sget-object p1, Li1/p;->Main:Li1/p;

    .line 74
    .line 75
    invoke-interface {v1, p1, p0}, Li1/c;->H1(Li1/p;Lgi/a;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    if-ne p1, v0, :cond_5

    .line 80
    .line 81
    :goto_1
    return-object v0

    .line 82
    :cond_5
    :goto_2
    check-cast p1, Li1/o;

    .line 83
    .line 84
    iget-object p1, p1, Li1/o;->a:Ljava/lang/Object;

    .line 85
    .line 86
    new-instance v4, Ljava/util/ArrayList;

    .line 87
    .line 88
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 89
    .line 90
    .line 91
    move-result v6

    .line 92
    invoke-direct {v4, v6}, Ljava/util/ArrayList;-><init>(I)V

    .line 93
    .line 94
    .line 95
    move-object v6, p1

    .line 96
    check-cast v6, Ljava/util/Collection;

    .line 97
    .line 98
    invoke-interface {v6}, Ljava/util/Collection;->size()I

    .line 99
    .line 100
    .line 101
    move-result v6

    .line 102
    const/4 v7, 0x0

    .line 103
    move v8, v7

    .line 104
    :goto_3
    if-ge v8, v6, :cond_7

    .line 105
    .line 106
    invoke-interface {p1, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v9

    .line 110
    move-object v10, v9

    .line 111
    check-cast v10, Li1/x;

    .line 112
    .line 113
    iget-boolean v10, v10, Li1/x;->d:Z

    .line 114
    .line 115
    if-eqz v10, :cond_6

    .line 116
    .line 117
    invoke-virtual {v4, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    :cond_6
    add-int/lit8 v8, v8, 0x1

    .line 121
    .line 122
    goto :goto_3

    .line 123
    :cond_7
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 124
    .line 125
    .line 126
    move-result p1

    .line 127
    :goto_4
    if-ge v7, p1, :cond_9

    .line 128
    .line 129
    invoke-virtual {v4, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object v6

    .line 133
    move-object v8, v6

    .line 134
    check-cast v8, Li1/x;

    .line 135
    .line 136
    iget-wide v8, v8, Li1/x;->a:J

    .line 137
    .line 138
    iget-wide v10, v5, LK/k;->h:J

    .line 139
    .line 140
    invoke-static {v8, v9, v10, v11}, Li1/w;->a(JJ)Z

    .line 141
    .line 142
    .line 143
    move-result v8

    .line 144
    if-eqz v8, :cond_8

    .line 145
    .line 146
    goto :goto_5

    .line 147
    :cond_8
    add-int/lit8 v7, v7, 0x1

    .line 148
    .line 149
    goto :goto_4

    .line 150
    :cond_9
    move-object v6, v2

    .line 151
    :goto_5
    check-cast v6, Li1/x;

    .line 152
    .line 153
    if-nez v6, :cond_a

    .line 154
    .line 155
    invoke-static {v4}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    move-result-object p1

    .line 159
    move-object v6, p1

    .line 160
    check-cast v6, Li1/x;

    .line 161
    .line 162
    :cond_a
    if-eqz v6, :cond_b

    .line 163
    .line 164
    iget-wide v7, v6, Li1/x;->a:J

    .line 165
    .line 166
    iput-wide v7, v5, LK/k;->h:J

    .line 167
    .line 168
    iget-wide v6, v6, Li1/x;->c:J

    .line 169
    .line 170
    iput-wide v6, v5, LK/k;->b:J

    .line 171
    .line 172
    :cond_b
    invoke-virtual {v4}, Ljava/util/ArrayList;->isEmpty()Z

    .line 173
    .line 174
    .line 175
    move-result p1

    .line 176
    if-eqz p1, :cond_4

    .line 177
    .line 178
    const-wide/16 p0, -0x1

    .line 179
    .line 180
    iput-wide p0, v5, LK/k;->h:J

    .line 181
    .line 182
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 183
    .line 184
    return-object p0
.end method
