.class public final Lb0/a1;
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
    c = "androidx.compose.foundation.text.LongPressTextDragObserverKt$detectPreDragGesturesWithObserver$2"
    f = "LongPressTextDragObserver.kt"
    l = {
        0x4d,
        0x51
    }
    m = "invokeSuspend"
    v = 0x1
.end annotation


# instance fields
.field public a:Li1/x;

.field public b:I

.field public synthetic c:Ljava/lang/Object;

.field public final synthetic d:Lb0/m1;


# direct methods
.method public constructor <init>(Lb0/m1;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lb0/m1;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lb0/a1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lb0/a1;->d:Lb0/m1;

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
    new-instance v0, Lb0/a1;

    .line 2
    .line 3
    iget-object p0, p0, Lb0/a1;->d:Lb0/m1;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2}, Lb0/a1;-><init>(Lb0/m1;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, Lb0/a1;->c:Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Lb0/a1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lb0/a1;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lb0/a1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Lb0/a1;->b:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    const/4 v3, 0x2

    .line 7
    iget-object v4, p0, Lb0/a1;->d:Lb0/m1;

    .line 8
    .line 9
    if-eqz v1, :cond_2

    .line 10
    .line 11
    if-eq v1, v2, :cond_1

    .line 12
    .line 13
    if-ne v1, v3, :cond_0

    .line 14
    .line 15
    iget-object v1, p0, Lb0/a1;->a:Li1/x;

    .line 16
    .line 17
    iget-object v2, p0, Lb0/a1;->c:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast v2, Li1/c;

    .line 20
    .line 21
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    goto :goto_3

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
    iget-object v1, p0, Lb0/a1;->c:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast v1, Li1/c;

    .line 36
    .line 37
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    iget-object p1, p0, Lb0/a1;->c:Ljava/lang/Object;

    .line 45
    .line 46
    move-object v1, p1

    .line 47
    check-cast v1, Li1/c;

    .line 48
    .line 49
    iput-object v1, p0, Lb0/a1;->c:Ljava/lang/Object;

    .line 50
    .line 51
    iput v2, p0, Lb0/a1;->b:I

    .line 52
    .line 53
    const/4 p1, 0x0

    .line 54
    invoke-static {v1, p1, p0, v3}, LO/n1;->c(Li1/c;Li1/p;Lkotlin/coroutines/Continuation;I)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    if-ne p1, v0, :cond_3

    .line 59
    .line 60
    goto :goto_2

    .line 61
    :cond_3
    :goto_0
    check-cast p1, Li1/x;

    .line 62
    .line 63
    iget-wide v5, p1, Li1/x;->c:J

    .line 64
    .line 65
    invoke-interface {v4}, Lb0/m1;->b()V

    .line 66
    .line 67
    .line 68
    move-object v2, v1

    .line 69
    move-object v1, p1

    .line 70
    :goto_1
    iput-object v2, p0, Lb0/a1;->c:Ljava/lang/Object;

    .line 71
    .line 72
    iput-object v1, p0, Lb0/a1;->a:Li1/x;

    .line 73
    .line 74
    iput v3, p0, Lb0/a1;->b:I

    .line 75
    .line 76
    sget-object p1, Li1/p;->Main:Li1/p;

    .line 77
    .line 78
    invoke-interface {v2, p1, p0}, Li1/c;->H1(Li1/p;Lgi/a;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    if-ne p1, v0, :cond_4

    .line 83
    .line 84
    :goto_2
    return-object v0

    .line 85
    :cond_4
    :goto_3
    check-cast p1, Li1/o;

    .line 86
    .line 87
    iget-object p1, p1, Li1/o;->a:Ljava/lang/Object;

    .line 88
    .line 89
    move-object v5, p1

    .line 90
    check-cast v5, Ljava/util/Collection;

    .line 91
    .line 92
    invoke-interface {v5}, Ljava/util/Collection;->size()I

    .line 93
    .line 94
    .line 95
    move-result v5

    .line 96
    const/4 v6, 0x0

    .line 97
    :goto_4
    if-ge v6, v5, :cond_6

    .line 98
    .line 99
    invoke-interface {p1, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v7

    .line 103
    check-cast v7, Li1/x;

    .line 104
    .line 105
    iget-wide v8, v7, Li1/x;->a:J

    .line 106
    .line 107
    iget-wide v10, v1, Li1/x;->a:J

    .line 108
    .line 109
    invoke-static {v8, v9, v10, v11}, Li1/w;->a(JJ)Z

    .line 110
    .line 111
    .line 112
    move-result v8

    .line 113
    if-eqz v8, :cond_5

    .line 114
    .line 115
    iget-boolean v7, v7, Li1/x;->d:Z

    .line 116
    .line 117
    if-eqz v7, :cond_5

    .line 118
    .line 119
    goto :goto_1

    .line 120
    :cond_5
    add-int/lit8 v6, v6, 0x1

    .line 121
    .line 122
    goto :goto_4

    .line 123
    :cond_6
    invoke-interface {v4}, Lb0/m1;->d()V

    .line 124
    .line 125
    .line 126
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 127
    .line 128
    return-object p0
.end method
