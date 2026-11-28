.class public final Landroidx/lifecycle/P$a$a;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/lifecycle/P$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
    c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1"
    f = "RepeatOnLifecycle.kt"
    l = {
        0xa1
    }
    m = "invokeSuspend"
    v = 0x1
.end annotation


# instance fields
.field public a:Lkotlin/jvm/internal/F;

.field public b:Lkotlin/jvm/internal/F;

.field public c:LNj/G;

.field public d:I

.field public final synthetic e:Landroidx/lifecycle/u;

.field public final synthetic f:Landroidx/lifecycle/u$b;

.field public final synthetic g:LNj/G;

.field public final synthetic h:Lgi/i;


# direct methods
.method public constructor <init>(Landroidx/lifecycle/u;Landroidx/lifecycle/u$b;LNj/G;Loi/p;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/u;",
            "Landroidx/lifecycle/u$b;",
            "LNj/G;",
            "Loi/p<",
            "-",
            "LNj/G;",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/lifecycle/P$a$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Landroidx/lifecycle/P$a$a;->e:Landroidx/lifecycle/u;

    .line 2
    .line 3
    iput-object p2, p0, Landroidx/lifecycle/P$a$a;->f:Landroidx/lifecycle/u$b;

    .line 4
    .line 5
    iput-object p3, p0, Landroidx/lifecycle/P$a$a;->g:LNj/G;

    .line 6
    .line 7
    check-cast p4, Lgi/i;

    .line 8
    .line 9
    iput-object p4, p0, Landroidx/lifecycle/P$a$a;->h:Lgi/i;

    .line 10
    .line 11
    const/4 p1, 0x2

    .line 12
    invoke-direct {p0, p1, p5}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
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
    new-instance v0, Landroidx/lifecycle/P$a$a;

    .line 2
    .line 3
    iget-object v4, p0, Landroidx/lifecycle/P$a$a;->h:Lgi/i;

    .line 4
    .line 5
    iget-object v1, p0, Landroidx/lifecycle/P$a$a;->e:Landroidx/lifecycle/u;

    .line 6
    .line 7
    iget-object v2, p0, Landroidx/lifecycle/P$a$a;->f:Landroidx/lifecycle/u$b;

    .line 8
    .line 9
    iget-object v3, p0, Landroidx/lifecycle/P$a$a;->g:LNj/G;

    .line 10
    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, Landroidx/lifecycle/P$a$a;-><init>(Landroidx/lifecycle/u;Landroidx/lifecycle/u$b;LNj/G;Loi/p;Lkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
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
    invoke-virtual {p0, p1, p2}, Landroidx/lifecycle/P$a$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Landroidx/lifecycle/P$a$a;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Landroidx/lifecycle/P$a$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Landroidx/lifecycle/P$a$a;->d:I

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    iget-object v3, p0, Landroidx/lifecycle/P$a$a;->e:Landroidx/lifecycle/u;

    .line 7
    .line 8
    const/4 v4, 0x1

    .line 9
    if-eqz v1, :cond_1

    .line 10
    .line 11
    if-ne v1, v4, :cond_0

    .line 12
    .line 13
    iget-object v1, p0, Landroidx/lifecycle/P$a$a;->b:Lkotlin/jvm/internal/F;

    .line 14
    .line 15
    iget-object p0, p0, Landroidx/lifecycle/P$a$a;->a:Lkotlin/jvm/internal/F;

    .line 16
    .line 17
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :catchall_0
    move-exception v0

    .line 22
    move-object p1, v0

    .line 23
    goto/16 :goto_2

    .line 24
    .line 25
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 26
    .line 27
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 28
    .line 29
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    throw p0

    .line 33
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v3}, Landroidx/lifecycle/u;->b()Landroidx/lifecycle/u$b;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    sget-object v1, Landroidx/lifecycle/u$b;->DESTROYED:Landroidx/lifecycle/u$b;

    .line 41
    .line 42
    if-ne p1, v1, :cond_2

    .line 43
    .line 44
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 45
    .line 46
    return-object p0

    .line 47
    :cond_2
    new-instance v6, Lkotlin/jvm/internal/F;

    .line 48
    .line 49
    invoke-direct {v6}, Lkotlin/jvm/internal/F;-><init>()V

    .line 50
    .line 51
    .line 52
    new-instance v1, Lkotlin/jvm/internal/F;

    .line 53
    .line 54
    invoke-direct {v1}, Lkotlin/jvm/internal/F;-><init>()V

    .line 55
    .line 56
    .line 57
    :try_start_1
    iget-object p1, p0, Landroidx/lifecycle/P$a$a;->f:Landroidx/lifecycle/u$b;

    .line 58
    .line 59
    iget-object v7, p0, Landroidx/lifecycle/P$a$a;->g:LNj/G;

    .line 60
    .line 61
    iget-object v11, p0, Landroidx/lifecycle/P$a$a;->h:Lgi/i;

    .line 62
    .line 63
    iput-object v6, p0, Landroidx/lifecycle/P$a$a;->a:Lkotlin/jvm/internal/F;

    .line 64
    .line 65
    iput-object v1, p0, Landroidx/lifecycle/P$a$a;->b:Lkotlin/jvm/internal/F;

    .line 66
    .line 67
    iput-object v7, p0, Landroidx/lifecycle/P$a$a;->c:LNj/G;

    .line 68
    .line 69
    iput v4, p0, Landroidx/lifecycle/P$a$a;->d:I

    .line 70
    .line 71
    new-instance v9, LNj/l;

    .line 72
    .line 73
    invoke-static {p0}, Lcom/apple/android/music/library3/W;->c(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    invoke-direct {v9, v4, p0}, LNj/l;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v9}, LNj/l;->s()V

    .line 81
    .line 82
    .line 83
    sget-object p0, Landroidx/lifecycle/u$a;->Companion:Landroidx/lifecycle/u$a$a;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 84
    .line 85
    :try_start_2
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 86
    .line 87
    .line 88
    invoke-static {p1}, Landroidx/lifecycle/u$a$a;->c(Landroidx/lifecycle/u$b;)Landroidx/lifecycle/u$a;

    .line 89
    .line 90
    .line 91
    move-result-object v5
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 92
    :try_start_3
    invoke-static {p1}, Landroidx/lifecycle/u$a$a;->a(Landroidx/lifecycle/u$b;)Landroidx/lifecycle/u$a;

    .line 93
    .line 94
    .line 95
    move-result-object v8

    .line 96
    invoke-static {}, LZj/d;->a()LZj/c;

    .line 97
    .line 98
    .line 99
    move-result-object v10

    .line 100
    new-instance v4, Landroidx/lifecycle/P$a$a$a;

    .line 101
    .line 102
    invoke-direct/range {v4 .. v11}, Landroidx/lifecycle/P$a$a$a;-><init>(Landroidx/lifecycle/u$a;Lkotlin/jvm/internal/F;LNj/G;Landroidx/lifecycle/u$a;LNj/l;LZj/c;Loi/p;)V

    .line 103
    .line 104
    .line 105
    iput-object v4, v1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 106
    .line 107
    invoke-virtual {v3, v4}, Landroidx/lifecycle/u;->a(Landroidx/lifecycle/B;)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {v9}, LNj/l;->r()Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 114
    if-ne p0, v0, :cond_3

    .line 115
    .line 116
    return-object v0

    .line 117
    :cond_3
    move-object p0, v6

    .line 118
    :goto_0
    iget-object p0, p0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 119
    .line 120
    check-cast p0, LNj/r0;

    .line 121
    .line 122
    if-eqz p0, :cond_4

    .line 123
    .line 124
    invoke-interface {p0, v2}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 125
    .line 126
    .line 127
    :cond_4
    iget-object p0, v1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 128
    .line 129
    check-cast p0, Landroidx/lifecycle/A;

    .line 130
    .line 131
    if-eqz p0, :cond_5

    .line 132
    .line 133
    invoke-virtual {v3, p0}, Landroidx/lifecycle/u;->d(Landroidx/lifecycle/B;)V

    .line 134
    .line 135
    .line 136
    :cond_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 137
    .line 138
    return-object p0

    .line 139
    :catchall_1
    move-exception v0

    .line 140
    move-object p1, v0

    .line 141
    :goto_1
    move-object p0, v6

    .line 142
    goto :goto_2

    .line 143
    :catchall_2
    move-exception v0

    .line 144
    move-object p0, v0

    .line 145
    move-object p1, p0

    .line 146
    goto :goto_1

    .line 147
    :goto_2
    iget-object p0, p0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 148
    .line 149
    check-cast p0, LNj/r0;

    .line 150
    .line 151
    if-eqz p0, :cond_6

    .line 152
    .line 153
    invoke-interface {p0, v2}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 154
    .line 155
    .line 156
    :cond_6
    iget-object p0, v1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 157
    .line 158
    check-cast p0, Landroidx/lifecycle/A;

    .line 159
    .line 160
    if-eqz p0, :cond_7

    .line 161
    .line 162
    invoke-virtual {v3, p0}, Landroidx/lifecycle/u;->d(Landroidx/lifecycle/B;)V

    .line 163
    .line 164
    .line 165
    :cond_7
    throw p1
.end method
