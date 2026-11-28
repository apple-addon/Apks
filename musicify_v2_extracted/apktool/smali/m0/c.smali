.class public final Lm0/c;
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
    c = "androidx.compose.foundation.text.input.internal.selection.PressDownGestureKt$detectPressDownGesture$2"
    f = "PressDownGesture.kt"
    l = {
        0x1f,
        0x25
    }
    m = "invokeSuspend"
    v = 0x1
.end annotation


# instance fields
.field public a:Li1/x;

.field public b:I

.field public synthetic c:Ljava/lang/Object;

.field public final synthetic d:Lm0/A$b$a;

.field public final synthetic e:LF7/v;


# direct methods
.method public constructor <init>(Lm0/A$b$a;LF7/v;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lm0/c;->d:Lm0/A$b$a;

    .line 2
    .line 3
    iput-object p2, p0, Lm0/c;->e:LF7/v;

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
    new-instance v0, Lm0/c;

    .line 2
    .line 3
    iget-object v1, p0, Lm0/c;->d:Lm0/A$b$a;

    .line 4
    .line 5
    iget-object p0, p0, Lm0/c;->e:LF7/v;

    .line 6
    .line 7
    invoke-direct {v0, v1, p0, p2}, Lm0/c;-><init>(Lm0/A$b$a;LF7/v;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, Lm0/c;->c:Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Lm0/c;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lm0/c;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lm0/c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Lm0/c;->b:I

    .line 4
    .line 5
    iget-object v2, p0, Lm0/c;->e:LF7/v;

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    const/4 v4, 0x2

    .line 9
    if-eqz v1, :cond_2

    .line 10
    .line 11
    if-eq v1, v3, :cond_1

    .line 12
    .line 13
    if-ne v1, v4, :cond_0

    .line 14
    .line 15
    iget-object v1, p0, Lm0/c;->a:Li1/x;

    .line 16
    .line 17
    iget-object v3, p0, Lm0/c;->c:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast v3, Li1/c;

    .line 20
    .line 21
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    goto/16 :goto_5

    .line 25
    .line 26
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 27
    .line 28
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 29
    .line 30
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    throw p0

    .line 34
    :cond_1
    iget-object v1, p0, Lm0/c;->c:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast v1, Li1/c;

    .line 37
    .line 38
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    iget-object p1, p0, Lm0/c;->c:Ljava/lang/Object;

    .line 46
    .line 47
    move-object v1, p1

    .line 48
    check-cast v1, Li1/c;

    .line 49
    .line 50
    iput-object v1, p0, Lm0/c;->c:Ljava/lang/Object;

    .line 51
    .line 52
    iput v3, p0, Lm0/c;->b:I

    .line 53
    .line 54
    const/4 p1, 0x0

    .line 55
    invoke-static {v1, p1, p0, v4}, LO/n1;->c(Li1/c;Li1/p;Lkotlin/coroutines/Continuation;I)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    if-ne p1, v0, :cond_3

    .line 60
    .line 61
    goto :goto_4

    .line 62
    :cond_3
    :goto_0
    check-cast p1, Li1/x;

    .line 63
    .line 64
    iget-wide v5, p1, Li1/x;->c:J

    .line 65
    .line 66
    iget-object v3, p0, Lm0/c;->d:Lm0/A$b$a;

    .line 67
    .line 68
    iget-object v5, v3, Lm0/A$b$a;->a:Lm0/q;

    .line 69
    .line 70
    invoke-virtual {v5}, Lm0/q;->q()Lm1/A;

    .line 71
    .line 72
    .line 73
    move-result-object v6

    .line 74
    if-eqz v6, :cond_4

    .line 75
    .line 76
    const-wide/16 v7, 0x0

    .line 77
    .line 78
    invoke-interface {v6, v7, v8}, Lm1/A;->p(J)J

    .line 79
    .line 80
    .line 81
    move-result-wide v6

    .line 82
    goto :goto_1

    .line 83
    :cond_4
    const-wide v6, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    :goto_1
    new-instance v8, LU0/c;

    .line 89
    .line 90
    invoke-direct {v8, v6, v7}, LU0/c;-><init>(J)V

    .line 91
    .line 92
    .line 93
    iget-object v6, v5, Lm0/q;->o:Lz0/C0;

    .line 94
    .line 95
    invoke-virtual {v6, v8}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 96
    .line 97
    .line 98
    iget-boolean v3, v3, Lm0/A$b$a;->b:Z

    .line 99
    .line 100
    if-eqz v3, :cond_5

    .line 101
    .line 102
    sget-object v6, Lb0/F0;->SelectionStart:Lb0/F0;

    .line 103
    .line 104
    goto :goto_2

    .line 105
    :cond_5
    sget-object v6, Lb0/F0;->SelectionEnd:Lb0/F0;

    .line 106
    .line 107
    :goto_2
    invoke-virtual {v5, v3}, Lm0/q;->o(Z)J

    .line 108
    .line 109
    .line 110
    move-result-wide v7

    .line 111
    invoke-static {v7, v8}, Lp0/S;->a(J)J

    .line 112
    .line 113
    .line 114
    move-result-wide v7

    .line 115
    invoke-virtual {v5, v6, v7, v8}, Lm0/q;->z(Lb0/F0;J)V

    .line 116
    .line 117
    .line 118
    move-object v3, v1

    .line 119
    move-object v1, p1

    .line 120
    :goto_3
    iput-object v3, p0, Lm0/c;->c:Ljava/lang/Object;

    .line 121
    .line 122
    iput-object v1, p0, Lm0/c;->a:Li1/x;

    .line 123
    .line 124
    iput v4, p0, Lm0/c;->b:I

    .line 125
    .line 126
    sget-object p1, Li1/p;->Main:Li1/p;

    .line 127
    .line 128
    invoke-interface {v3, p1, p0}, Li1/c;->H1(Li1/p;Lgi/a;)Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object p1

    .line 132
    if-ne p1, v0, :cond_6

    .line 133
    .line 134
    :goto_4
    return-object v0

    .line 135
    :cond_6
    :goto_5
    check-cast p1, Li1/o;

    .line 136
    .line 137
    iget-object p1, p1, Li1/o;->a:Ljava/lang/Object;

    .line 138
    .line 139
    move-object v5, p1

    .line 140
    check-cast v5, Ljava/util/Collection;

    .line 141
    .line 142
    invoke-interface {v5}, Ljava/util/Collection;->size()I

    .line 143
    .line 144
    .line 145
    move-result v5

    .line 146
    const/4 v6, 0x0

    .line 147
    :goto_6
    if-ge v6, v5, :cond_8

    .line 148
    .line 149
    invoke-interface {p1, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 150
    .line 151
    .line 152
    move-result-object v7

    .line 153
    check-cast v7, Li1/x;

    .line 154
    .line 155
    iget-wide v8, v7, Li1/x;->a:J

    .line 156
    .line 157
    iget-wide v10, v1, Li1/x;->a:J

    .line 158
    .line 159
    invoke-static {v8, v9, v10, v11}, Li1/w;->a(JJ)Z

    .line 160
    .line 161
    .line 162
    move-result v8

    .line 163
    if-eqz v8, :cond_7

    .line 164
    .line 165
    iget-boolean v7, v7, Li1/x;->d:Z

    .line 166
    .line 167
    if-eqz v7, :cond_7

    .line 168
    .line 169
    goto :goto_3

    .line 170
    :cond_7
    add-int/lit8 v6, v6, 0x1

    .line 171
    .line 172
    goto :goto_6

    .line 173
    :cond_8
    invoke-virtual {v2}, LF7/v;->invoke()Ljava/lang/Object;

    .line 174
    .line 175
    .line 176
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 177
    .line 178
    return-object p0
.end method
