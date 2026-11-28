.class public final LWb/o;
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
    c = "com.apple.android.music.ui.component.swipeactions.SwipeActionsContainerKt$SwipeActionsContainer$3$1"
    f = "SwipeActionsContainer.kt"
    l = {
        0x58,
        0x58
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Ljava/lang/Throwable;

.field public b:I

.field public final synthetic c:LWb/A;

.field public final synthetic d:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LWb/a;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic e:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LWb/a;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic f:I

.field public final synthetic g:LWb/s;


# direct methods
.method public constructor <init>(LWb/A;Ljava/util/List;Ljava/util/List;ILWb/s;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LWb/A;",
            "Ljava/util/List<",
            "LWb/a;",
            ">;",
            "Ljava/util/List<",
            "LWb/a;",
            ">;I",
            "LWb/s;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LWb/o;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LWb/o;->c:LWb/A;

    .line 2
    .line 3
    iput-object p2, p0, LWb/o;->d:Ljava/util/List;

    .line 4
    .line 5
    iput-object p3, p0, LWb/o;->e:Ljava/util/List;

    .line 6
    .line 7
    iput p4, p0, LWb/o;->f:I

    .line 8
    .line 9
    iput-object p5, p0, LWb/o;->g:LWb/s;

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
    new-instance v0, LWb/o;

    .line 2
    .line 3
    iget v4, p0, LWb/o;->f:I

    .line 4
    .line 5
    iget-object v5, p0, LWb/o;->g:LWb/s;

    .line 6
    .line 7
    iget-object v1, p0, LWb/o;->c:LWb/A;

    .line 8
    .line 9
    iget-object v2, p0, LWb/o;->d:Ljava/util/List;

    .line 10
    .line 11
    iget-object v3, p0, LWb/o;->e:Ljava/util/List;

    .line 12
    .line 13
    move-object v6, p2

    .line 14
    invoke-direct/range {v0 .. v6}, LWb/o;-><init>(LWb/A;Ljava/util/List;Ljava/util/List;ILWb/s;Lkotlin/coroutines/Continuation;)V

    .line 15
    .line 16
    .line 17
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
    invoke-virtual {p0, p1, p2}, LWb/o;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LWb/o;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LWb/o;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, LWb/o;->b:I

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    const/4 v3, 0x1

    .line 7
    if-eqz v1, :cond_2

    .line 8
    .line 9
    if-eq v1, v3, :cond_1

    .line 10
    .line 11
    if-eq v1, v2, :cond_0

    .line 12
    .line 13
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 14
    .line 15
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 16
    .line 17
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    throw p0

    .line 21
    :cond_0
    iget-object p0, p0, LWb/o;->a:Ljava/lang/Throwable;

    .line 22
    .line 23
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    goto/16 :goto_6

    .line 27
    .line 28
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    goto/16 :goto_7

    .line 32
    .line 33
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    iget-object p1, p0, LWb/o;->c:LWb/A;

    .line 37
    .line 38
    iget-object v1, p1, LWb/A;->k:Lz0/C0;

    .line 39
    .line 40
    invoke-virtual {v1}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    check-cast v1, LWb/C;

    .line 45
    .line 46
    if-eqz v1, :cond_7

    .line 47
    .line 48
    const-string v4, "startActions"

    .line 49
    .line 50
    iget-object v5, p0, LWb/o;->d:Ljava/util/List;

    .line 51
    .line 52
    invoke-static {v5, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    const-string v4, "endActions"

    .line 56
    .line 57
    iget-object v6, p0, LWb/o;->e:Ljava/util/List;

    .line 58
    .line 59
    invoke-static {v6, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    sget-object v4, LWb/C;->Start:LWb/C;

    .line 63
    .line 64
    if-ne v1, v4, :cond_3

    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_3
    move-object v5, v6

    .line 68
    :goto_0
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    iget v6, p0, LWb/o;->f:I

    .line 72
    .line 73
    iget-object v7, p0, LWb/o;->g:LWb/s;

    .line 74
    .line 75
    const/4 v8, 0x0

    .line 76
    if-ne v1, v4, :cond_4

    .line 77
    .line 78
    :try_start_0
    invoke-static {v5}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    :goto_1
    check-cast v1, LWb/a;

    .line 83
    .line 84
    goto :goto_2

    .line 85
    :cond_4
    invoke-static {v5}, Lbi/v;->m0(Ljava/util/List;)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    goto :goto_1

    .line 90
    :goto_2
    if-eqz v1, :cond_5

    .line 91
    .line 92
    iget-object v1, v1, LWb/a;->c:Lcom/apple/android/music/player/j;

    .line 93
    .line 94
    if-eqz v1, :cond_5

    .line 95
    .line 96
    invoke-virtual {v1}, Lcom/apple/android/music/player/j;->invoke()Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 97
    .line 98
    .line 99
    goto :goto_3

    .line 100
    :catchall_0
    move-exception v1

    .line 101
    goto :goto_4

    .line 102
    :cond_5
    :goto_3
    sget-object v1, LNj/C0;->a:LNj/C0;

    .line 103
    .line 104
    new-instance v2, LWb/o$a;

    .line 105
    .line 106
    invoke-direct {v2, v6, v7, p1, v8}, LWb/o$a;-><init>(ILWb/s;LWb/A;Lkotlin/coroutines/Continuation;)V

    .line 107
    .line 108
    .line 109
    iput v3, p0, LWb/o;->b:I

    .line 110
    .line 111
    invoke-static {v1, v2, p0}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object p0

    .line 115
    if-ne p0, v0, :cond_7

    .line 116
    .line 117
    goto :goto_5

    .line 118
    :goto_4
    sget-object v3, LNj/C0;->a:LNj/C0;

    .line 119
    .line 120
    new-instance v4, LWb/o$a;

    .line 121
    .line 122
    invoke-direct {v4, v6, v7, p1, v8}, LWb/o$a;-><init>(ILWb/s;LWb/A;Lkotlin/coroutines/Continuation;)V

    .line 123
    .line 124
    .line 125
    iput-object v1, p0, LWb/o;->a:Ljava/lang/Throwable;

    .line 126
    .line 127
    iput v2, p0, LWb/o;->b:I

    .line 128
    .line 129
    invoke-static {v3, v4, p0}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object p0

    .line 133
    if-ne p0, v0, :cond_6

    .line 134
    .line 135
    :goto_5
    return-object v0

    .line 136
    :cond_6
    move-object p0, v1

    .line 137
    :goto_6
    throw p0

    .line 138
    :cond_7
    :goto_7
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 139
    .line 140
    return-object p0
.end method
