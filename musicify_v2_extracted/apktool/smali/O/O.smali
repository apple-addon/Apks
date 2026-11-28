.class public final LO/O;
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
    c = "androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGesturesAfterLongPress$5"
    f = "DragGestureDetector.kt"
    l = {
        0x167,
        0x168,
        0x16d
    }
    m = "invokeSuspend"
    v = 0x1
.end annotation


# instance fields
.field public a:I

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "LU0/c;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic d:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic e:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic f:Loi/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/p<",
            "Li1/x;",
            "LU0/c;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Loi/l;Loi/a;Loi/a;Loi/p;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/l<",
            "-",
            "LU0/c;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/p<",
            "-",
            "Li1/x;",
            "-",
            "LU0/c;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LO/O;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LO/O;->c:Loi/l;

    .line 2
    .line 3
    iput-object p2, p0, LO/O;->d:Loi/a;

    .line 4
    .line 5
    iput-object p3, p0, LO/O;->e:Loi/a;

    .line 6
    .line 7
    iput-object p4, p0, LO/O;->f:Loi/p;

    .line 8
    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p5}, Lgi/h;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 6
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
    new-instance v0, LO/O;

    .line 2
    .line 3
    iget-object v3, p0, LO/O;->e:Loi/a;

    .line 4
    .line 5
    iget-object v4, p0, LO/O;->f:Loi/p;

    .line 6
    .line 7
    iget-object v1, p0, LO/O;->c:Loi/l;

    .line 8
    .line 9
    iget-object v2, p0, LO/O;->d:Loi/a;

    .line 10
    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, LO/O;-><init>(Loi/l;Loi/a;Loi/a;Loi/p;Lkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    iput-object p1, v0, LO/O;->b:Ljava/lang/Object;

    .line 16
    .line 17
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
    invoke-virtual {p0, p1, p2}, LO/O;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LO/O;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LO/O;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, LO/O;->a:I

    .line 4
    .line 5
    iget-object v2, p0, LO/O;->e:Loi/a;

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    const/4 v4, 0x2

    .line 9
    const/4 v5, 0x3

    .line 10
    if-eqz v1, :cond_3

    .line 11
    .line 12
    if-eq v1, v3, :cond_2

    .line 13
    .line 14
    if-eq v1, v4, :cond_1

    .line 15
    .line 16
    if-ne v1, v5, :cond_0

    .line 17
    .line 18
    iget-object v0, p0, LO/O;->b:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v0, Li1/c;

    .line 21
    .line 22
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0

    .line 23
    .line 24
    .line 25
    goto :goto_3

    .line 26
    :catch_0
    move-exception p0

    .line 27
    goto/16 :goto_6

    .line 28
    .line 29
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 30
    .line 31
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 32
    .line 33
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    throw p0

    .line 37
    :cond_1
    iget-object v1, p0, LO/O;->b:Ljava/lang/Object;

    .line 38
    .line 39
    check-cast v1, Li1/c;

    .line 40
    .line 41
    :try_start_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_0

    .line 42
    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_2
    iget-object v1, p0, LO/O;->b:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast v1, Li1/c;

    .line 48
    .line 49
    :try_start_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_0

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    iget-object p1, p0, LO/O;->b:Ljava/lang/Object;

    .line 57
    .line 58
    move-object v1, p1

    .line 59
    check-cast v1, Li1/c;

    .line 60
    .line 61
    :try_start_3
    iput-object v1, p0, LO/O;->b:Ljava/lang/Object;

    .line 62
    .line 63
    iput v3, p0, LO/O;->a:I

    .line 64
    .line 65
    const/4 p1, 0x0

    .line 66
    invoke-static {v1, p1, p0, v4}, LO/n1;->c(Li1/c;Li1/p;Lkotlin/coroutines/Continuation;I)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    if-ne p1, v0, :cond_4

    .line 71
    .line 72
    goto :goto_2

    .line 73
    :cond_4
    :goto_0
    check-cast p1, Li1/x;

    .line 74
    .line 75
    iget-wide v6, p1, Li1/x;->a:J

    .line 76
    .line 77
    iput-object v1, p0, LO/O;->b:Ljava/lang/Object;

    .line 78
    .line 79
    iput v4, p0, LO/O;->a:I

    .line 80
    .line 81
    invoke-static {v1, v6, v7, p0}, LO/S;->c(Li1/c;JLgi/a;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    if-ne p1, v0, :cond_5

    .line 86
    .line 87
    goto :goto_2

    .line 88
    :cond_5
    :goto_1
    check-cast p1, Li1/x;

    .line 89
    .line 90
    if-eqz p1, :cond_a

    .line 91
    .line 92
    iget-object v3, p0, LO/O;->c:Loi/l;

    .line 93
    .line 94
    iget-wide v6, p1, Li1/x;->c:J

    .line 95
    .line 96
    new-instance v4, LU0/c;

    .line 97
    .line 98
    invoke-direct {v4, v6, v7}, LU0/c;-><init>(J)V

    .line 99
    .line 100
    .line 101
    invoke-interface {v3, v4}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    iget-wide v3, p1, Li1/x;->a:J

    .line 105
    .line 106
    iget-object p1, p0, LO/O;->f:Loi/p;

    .line 107
    .line 108
    new-instance v6, LI/o0;

    .line 109
    .line 110
    const/4 v7, 0x1

    .line 111
    invoke-direct {v6, v7, p1}, LI/o0;-><init>(ILoi/p;)V

    .line 112
    .line 113
    .line 114
    iput-object v1, p0, LO/O;->b:Ljava/lang/Object;

    .line 115
    .line 116
    iput v5, p0, LO/O;->a:I

    .line 117
    .line 118
    invoke-static {v1, v3, v4, v6, p0}, LO/S;->f(Li1/c;JLoi/l;Lgi/a;)Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    if-ne p1, v0, :cond_6

    .line 123
    .line 124
    :goto_2
    return-object v0

    .line 125
    :cond_6
    move-object v0, v1

    .line 126
    :goto_3
    check-cast p1, Ljava/lang/Boolean;

    .line 127
    .line 128
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 129
    .line 130
    .line 131
    move-result p1

    .line 132
    if-eqz p1, :cond_9

    .line 133
    .line 134
    invoke-interface {v0}, Li1/c;->R0()Li1/o;

    .line 135
    .line 136
    .line 137
    move-result-object p1

    .line 138
    iget-object p1, p1, Li1/o;->a:Ljava/lang/Object;

    .line 139
    .line 140
    move-object v0, p1

    .line 141
    check-cast v0, Ljava/util/Collection;

    .line 142
    .line 143
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 144
    .line 145
    .line 146
    move-result v0

    .line 147
    const/4 v1, 0x0

    .line 148
    :goto_4
    if-ge v1, v0, :cond_8

    .line 149
    .line 150
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    move-result-object v3

    .line 154
    check-cast v3, Li1/x;

    .line 155
    .line 156
    invoke-static {v3}, LOc/c;->f(Li1/x;)Z

    .line 157
    .line 158
    .line 159
    move-result v4

    .line 160
    if-eqz v4, :cond_7

    .line 161
    .line 162
    invoke-virtual {v3}, Li1/x;->a()V

    .line 163
    .line 164
    .line 165
    :cond_7
    add-int/lit8 v1, v1, 0x1

    .line 166
    .line 167
    goto :goto_4

    .line 168
    :cond_8
    iget-object p0, p0, LO/O;->d:Loi/a;

    .line 169
    .line 170
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 171
    .line 172
    .line 173
    goto :goto_5

    .line 174
    :cond_9
    invoke-interface {v2}, Loi/a;->invoke()Ljava/lang/Object;
    :try_end_3
    .catch Ljava/util/concurrent/CancellationException; {:try_start_3 .. :try_end_3} :catch_0

    .line 175
    .line 176
    .line 177
    :cond_a
    :goto_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 178
    .line 179
    return-object p0

    .line 180
    :goto_6
    invoke-interface {v2}, Loi/a;->invoke()Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    throw p0
.end method
