.class public final Lp0/m0;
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
    c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager$cut$1"
    f = "TextFieldSelectionManager.kt"
    l = {
        0x3c6
    }
    m = "invokeSuspend"
    v = 0x1
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lp0/p0;


# direct methods
.method public constructor <init>(Lp0/p0;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lp0/p0;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lp0/m0;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lp0/m0;->b:Lp0/p0;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 0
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
    new-instance p1, Lp0/m0;

    .line 2
    .line 3
    iget-object p0, p0, Lp0/m0;->b:Lp0/p0;

    .line 4
    .line 5
    invoke-direct {p1, p0, p2}, Lp0/m0;-><init>(Lp0/p0;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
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
    invoke-virtual {p0, p1, p2}, Lp0/m0;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lp0/m0;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lp0/m0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lp0/m0;->a:I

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
    goto/16 :goto_1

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
    iget-object p1, p0, Lp0/m0;->b:Lp0/p0;

    .line 27
    .line 28
    invoke-virtual {p1}, Lp0/p0;->n()LE1/L;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    iget-wide v3, v1, LE1/L;->b:J

    .line 33
    .line 34
    invoke-static {v3, v4}, Lz1/W;->d(J)Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-nez v1, :cond_2

    .line 39
    .line 40
    invoke-virtual {p1}, Lp0/p0;->j()Z

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    if-eqz v1, :cond_2

    .line 45
    .line 46
    iget-object v1, p1, Lp0/p0;->f:LE1/Z;

    .line 47
    .line 48
    instance-of v1, v1, LE1/D;

    .line 49
    .line 50
    if-nez v1, :cond_2

    .line 51
    .line 52
    invoke-virtual {p1}, Lp0/p0;->n()LE1/L;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    invoke-static {v1}, LE1/M;->h(LE1/L;)Lz1/c;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    invoke-virtual {p1}, Lp0/p0;->n()LE1/L;

    .line 61
    .line 62
    .line 63
    move-result-object v3

    .line 64
    invoke-virtual {p1}, Lp0/p0;->n()LE1/L;

    .line 65
    .line 66
    .line 67
    move-result-object v4

    .line 68
    iget-object v4, v4, LE1/L;->a:Lz1/c;

    .line 69
    .line 70
    iget-object v4, v4, Lz1/c;->b:Ljava/lang/String;

    .line 71
    .line 72
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 73
    .line 74
    .line 75
    move-result v4

    .line 76
    invoke-static {v3, v4}, LE1/M;->j(LE1/L;I)Lz1/c;

    .line 77
    .line 78
    .line 79
    move-result-object v3

    .line 80
    invoke-virtual {p1}, Lp0/p0;->n()LE1/L;

    .line 81
    .line 82
    .line 83
    move-result-object v4

    .line 84
    invoke-virtual {p1}, Lp0/p0;->n()LE1/L;

    .line 85
    .line 86
    .line 87
    move-result-object v5

    .line 88
    iget-object v5, v5, LE1/L;->a:Lz1/c;

    .line 89
    .line 90
    iget-object v5, v5, Lz1/c;->b:Ljava/lang/String;

    .line 91
    .line 92
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 93
    .line 94
    .line 95
    move-result v5

    .line 96
    invoke-static {v4, v5}, LE1/M;->i(LE1/L;I)Lz1/c;

    .line 97
    .line 98
    .line 99
    move-result-object v4

    .line 100
    new-instance v5, Lz1/c$b;

    .line 101
    .line 102
    invoke-direct {v5, v3}, Lz1/c$b;-><init>(Lz1/c;)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {v5, v4}, Lz1/c$b;->d(Lz1/c;)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {v5}, Lz1/c$b;->i()Lz1/c;

    .line 109
    .line 110
    .line 111
    move-result-object v3

    .line 112
    invoke-virtual {p1}, Lp0/p0;->n()LE1/L;

    .line 113
    .line 114
    .line 115
    move-result-object v4

    .line 116
    iget-wide v4, v4, LE1/L;->b:J

    .line 117
    .line 118
    invoke-static {v4, v5}, Lz1/W;->g(J)I

    .line 119
    .line 120
    .line 121
    move-result v4

    .line 122
    invoke-static {v4, v4}, LNj/u0;->d(II)J

    .line 123
    .line 124
    .line 125
    move-result-wide v4

    .line 126
    invoke-static {v3, v4, v5}, Lp0/p0;->e(Lz1/c;J)LE1/L;

    .line 127
    .line 128
    .line 129
    move-result-object v3

    .line 130
    iget-object v4, p1, Lp0/p0;->c:Loi/l;

    .line 131
    .line 132
    invoke-interface {v4, v3}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    sget-object v3, Lb0/G0;->None:Lb0/G0;

    .line 136
    .line 137
    invoke-virtual {p1, v3}, Lp0/p0;->q(Lb0/G0;)V

    .line 138
    .line 139
    .line 140
    iget-object v3, p1, Lp0/p0;->a:Lb0/Z1;

    .line 141
    .line 142
    if-eqz v3, :cond_3

    .line 143
    .line 144
    iput-boolean v2, v3, Lb0/Z1;->f:Z

    .line 145
    .line 146
    goto :goto_0

    .line 147
    :cond_2
    const/4 v1, 0x0

    .line 148
    :cond_3
    :goto_0
    if-nez v1, :cond_4

    .line 149
    .line 150
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 151
    .line 152
    return-object p0

    .line 153
    :cond_4
    iget-object p1, p1, Lp0/p0;->h:Lp1/l0;

    .line 154
    .line 155
    if-eqz p1, :cond_5

    .line 156
    .line 157
    invoke-static {v1}, LR/a;->a(Lz1/c;)Lp1/j0;

    .line 158
    .line 159
    .line 160
    move-result-object v1

    .line 161
    iput v2, p0, Lp0/m0;->a:I

    .line 162
    .line 163
    invoke-interface {p1, v1}, Lp1/l0;->a(Lp1/j0;)Lkotlin/Unit;

    .line 164
    .line 165
    .line 166
    move-result-object p0

    .line 167
    if-ne p0, v0, :cond_5

    .line 168
    .line 169
    return-object v0

    .line 170
    :cond_5
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 171
    .line 172
    return-object p0
.end method
