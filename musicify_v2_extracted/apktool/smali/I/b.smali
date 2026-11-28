.class public final LI/b;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/l<",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "LI/j<",
        "Ljava/lang/Object;",
        "LI/s;",
        ">;>;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "androidx.compose.animation.core.Animatable$runAnimation$2"
    f = "Animatable.kt"
    l = {
        0x134
    }
    m = "invokeSuspend"
    v = 0x1
.end annotation


# instance fields
.field public a:LI/n;

.field public b:Lkotlin/jvm/internal/B;

.field public c:I

.field public final synthetic d:LI/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/c<",
            "Ljava/lang/Object;",
            "LI/s;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic e:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Object;"
        }
    .end annotation
.end field

.field public final synthetic f:LI/w0;

.field public final synthetic g:J

.field public final synthetic h:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "LI/c<",
            "Ljava/lang/Object;",
            "LI/s;",
            ">;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LI/c;Ljava/lang/Object;LI/w0;JLoi/l;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI/b;->d:LI/c;

    .line 2
    .line 3
    iput-object p2, p0, LI/b;->e:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LI/b;->f:LI/w0;

    .line 6
    .line 7
    iput-wide p4, p0, LI/b;->g:J

    .line 8
    .line 9
    iput-object p6, p0, LI/b;->h:Loi/l;

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    invoke-direct {p0, p1, p7}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final create(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, LI/b;

    .line 2
    .line 3
    iget-object v3, p0, LI/b;->f:LI/w0;

    .line 4
    .line 5
    iget-object v1, p0, LI/b;->d:LI/c;

    .line 6
    .line 7
    iget-object v2, p0, LI/b;->e:Ljava/lang/Object;

    .line 8
    .line 9
    iget-wide v4, p0, LI/b;->g:J

    .line 10
    .line 11
    iget-object v6, p0, LI/b;->h:Loi/l;

    .line 12
    .line 13
    move-object v7, p1

    .line 14
    invoke-direct/range {v0 .. v7}, LI/b;-><init>(LI/c;Ljava/lang/Object;LI/w0;JLoi/l;Lkotlin/coroutines/Continuation;)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lkotlin/coroutines/Continuation;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LI/b;->create(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LI/b;

    .line 8
    .line 9
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 10
    .line 11
    invoke-virtual {p0, p1}, LI/b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 17

    .line 1
    move-object/from16 v5, p0

    .line 2
    .line 3
    sget-object v6, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 4
    .line 5
    iget v0, v5, LI/b;->c:I

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    iget-object v7, v5, LI/b;->d:LI/c;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    if-ne v0, v1, :cond_0

    .line 13
    .line 14
    iget-object v0, v5, LI/b;->b:Lkotlin/jvm/internal/B;

    .line 15
    .line 16
    iget-object v1, v5, LI/b;->a:LI/n;

    .line 17
    .line 18
    :try_start_0
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0

    .line 19
    .line 20
    .line 21
    goto/16 :goto_0

    .line 22
    .line 23
    :catch_0
    move-exception v0

    .line 24
    goto/16 :goto_2

    .line 25
    .line 26
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 27
    .line 28
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 29
    .line 30
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    throw v0

    .line 34
    :cond_1
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    :try_start_1
    iget-object v0, v7, LI/c;->c:LI/n;

    .line 38
    .line 39
    iget-object v2, v7, LI/c;->a:LI/S0;

    .line 40
    .line 41
    invoke-interface {v2}, LI/S0;->a()Loi/l;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    iget-object v3, v5, LI/b;->e:Ljava/lang/Object;

    .line 46
    .line 47
    invoke-interface {v2, v3}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    check-cast v2, LI/s;

    .line 52
    .line 53
    iput-object v2, v0, LI/n;->c:LI/s;
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_0

    .line 54
    .line 55
    iget-object v0, v5, LI/b;->f:LI/w0;

    .line 56
    .line 57
    :try_start_2
    iget-object v2, v0, LI/w0;->c:Ljava/lang/Object;

    .line 58
    .line 59
    iget-object v3, v7, LI/c;->e:Lz0/C0;

    .line 60
    .line 61
    invoke-virtual {v3, v2}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 65
    .line 66
    iget-object v3, v7, LI/c;->d:Lz0/C0;

    .line 67
    .line 68
    invoke-virtual {v3, v2}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    iget-object v2, v7, LI/c;->c:LI/n;

    .line 72
    .line 73
    iget-object v3, v2, LI/n;->b:Lz0/C0;

    .line 74
    .line 75
    invoke-virtual {v3}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v10

    .line 79
    iget-object v3, v2, LI/n;->c:LI/s;

    .line 80
    .line 81
    invoke-static {v3}, LGj/r;->e(LI/s;)LI/s;

    .line 82
    .line 83
    .line 84
    move-result-object v11

    .line 85
    iget-wide v12, v2, LI/n;->d:J

    .line 86
    .line 87
    iget-boolean v3, v2, LI/n;->f:Z

    .line 88
    .line 89
    new-instance v8, LI/n;

    .line 90
    .line 91
    iget-object v9, v2, LI/n;->a:LI/S0;

    .line 92
    .line 93
    const-wide/high16 v14, -0x8000000000000000L

    .line 94
    .line 95
    move/from16 v16, v3

    .line 96
    .line 97
    invoke-direct/range {v8 .. v16}, LI/n;-><init>(LI/S0;Ljava/lang/Object;LI/s;JJZ)V

    .line 98
    .line 99
    .line 100
    new-instance v9, Lkotlin/jvm/internal/B;

    .line 101
    .line 102
    invoke-direct {v9}, Lkotlin/jvm/internal/B;-><init>()V

    .line 103
    .line 104
    .line 105
    iget-wide v2, v5, LI/b;->g:J

    .line 106
    .line 107
    iget-object v4, v5, LI/b;->h:Loi/l;

    .line 108
    .line 109
    new-instance v10, LI/a;

    .line 110
    .line 111
    invoke-direct {v10, v7, v8, v4, v9}, LI/a;-><init>(LI/c;LI/n;Loi/l;Lkotlin/jvm/internal/B;)V

    .line 112
    .line 113
    .line 114
    iput-object v8, v5, LI/b;->a:LI/n;

    .line 115
    .line 116
    iput-object v9, v5, LI/b;->b:Lkotlin/jvm/internal/B;

    .line 117
    .line 118
    iput v1, v5, LI/b;->c:I

    .line 119
    .line 120
    move-object v1, v0

    .line 121
    move-object v0, v8

    .line 122
    move-object v4, v10

    .line 123
    invoke-static/range {v0 .. v5}, LI/v0;->b(LI/n;LI/h;JLoi/l;Lgi/c;)Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object v1

    .line 127
    move-object v8, v0

    .line 128
    if-ne v1, v6, :cond_2

    .line 129
    .line 130
    return-object v6

    .line 131
    :cond_2
    move-object v1, v8

    .line 132
    move-object v0, v9

    .line 133
    :goto_0
    iget-boolean v0, v0, Lkotlin/jvm/internal/B;->a:Z

    .line 134
    .line 135
    if-eqz v0, :cond_3

    .line 136
    .line 137
    sget-object v0, LI/i;->BoundReached:LI/i;

    .line 138
    .line 139
    goto :goto_1

    .line 140
    :cond_3
    sget-object v0, LI/i;->Finished:LI/i;

    .line 141
    .line 142
    :goto_1
    invoke-static {v7}, LI/c;->b(LI/c;)V

    .line 143
    .line 144
    .line 145
    new-instance v2, LI/j;

    .line 146
    .line 147
    invoke-direct {v2, v1, v0}, LI/j;-><init>(LI/n;LI/i;)V
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_0

    .line 148
    .line 149
    .line 150
    return-object v2

    .line 151
    :goto_2
    invoke-static {v7}, LI/c;->b(LI/c;)V

    .line 152
    .line 153
    .line 154
    throw v0
.end method
