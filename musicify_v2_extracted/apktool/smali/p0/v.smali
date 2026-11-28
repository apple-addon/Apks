.class public final Lp0/v;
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
        "Ljava/lang/Object;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "androidx.compose.foundation.text.selection.PlatformSelectionBehaviorsImpl$requireTextClassificationSession$2"
    f = "PlatformSelectionBehaviors.android.kt"
    l = {
        0x171,
        0x111,
        0x11a
    }
    m = "invokeSuspend"
    v = 0x1
.end annotation


# instance fields
.field public a:LZj/a;

.field public b:Lp0/x;

.field public c:I

.field public final synthetic d:Lp0/x;

.field public final synthetic e:Lgi/i;


# direct methods
.method public constructor <init>(Lp0/x;Loi/p;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lp0/x;",
            "Loi/p<",
            "-",
            "Landroid/view/textclassifier/TextClassifier;",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "Ljava/lang/Object;",
            ">;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lp0/v;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lp0/v;->d:Lp0/x;

    .line 2
    .line 3
    check-cast p2, Lgi/i;

    .line 4
    .line 5
    iput-object p2, p0, Lp0/v;->e:Lgi/i;

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p3}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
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
    new-instance p1, Lp0/v;

    .line 2
    .line 3
    iget-object v0, p0, Lp0/v;->e:Lgi/i;

    .line 4
    .line 5
    iget-object p0, p0, Lp0/v;->d:Lp0/x;

    .line 6
    .line 7
    invoke-direct {p1, p0, v0, p2}, Lp0/v;-><init>(Lp0/x;Loi/p;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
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
    invoke-virtual {p0, p1, p2}, Lp0/v;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lp0/v;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lp0/v;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Lp0/v;->c:I

    .line 4
    .line 5
    const/4 v2, 0x3

    .line 6
    const/4 v3, 0x2

    .line 7
    const/4 v4, 0x1

    .line 8
    const/4 v5, 0x0

    .line 9
    if-eqz v1, :cond_3

    .line 10
    .line 11
    if-eq v1, v4, :cond_2

    .line 12
    .line 13
    if-eq v1, v3, :cond_1

    .line 14
    .line 15
    if-ne v1, v2, :cond_0

    .line 16
    .line 17
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    return-object p1

    .line 21
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 22
    .line 23
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 24
    .line 25
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    throw p0

    .line 29
    :cond_1
    iget-object v1, p0, Lp0/v;->a:LZj/a;

    .line 30
    .line 31
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 32
    .line 33
    .line 34
    goto :goto_2

    .line 35
    :catchall_0
    move-exception p0

    .line 36
    goto :goto_4

    .line 37
    :cond_2
    iget-object v1, p0, Lp0/v;->b:Lp0/x;

    .line 38
    .line 39
    iget-object v4, p0, Lp0/v;->a:LZj/a;

    .line 40
    .line 41
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    move-object p1, v4

    .line 45
    goto :goto_0

    .line 46
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    iget-object v1, p0, Lp0/v;->d:Lp0/x;

    .line 50
    .line 51
    iget-object p1, v1, Lp0/x;->e:LZj/c;

    .line 52
    .line 53
    iput-object p1, p0, Lp0/v;->a:LZj/a;

    .line 54
    .line 55
    iput-object v1, p0, Lp0/v;->b:Lp0/x;

    .line 56
    .line 57
    iput v4, p0, Lp0/v;->c:I

    .line 58
    .line 59
    invoke-virtual {p1, p0}, LZj/c;->a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v4

    .line 63
    if-ne v4, v0, :cond_4

    .line 64
    .line 65
    goto :goto_3

    .line 66
    :cond_4
    :goto_0
    :try_start_1
    iget-object v4, v1, Lp0/x;->f:Landroid/view/textclassifier/TextClassifier;

    .line 67
    .line 68
    if-eqz v4, :cond_5

    .line 69
    .line 70
    invoke-interface {v4}, Landroid/view/textclassifier/TextClassifier;->isDestroyed()Z

    .line 71
    .line 72
    .line 73
    move-result v6

    .line 74
    if-eqz v6, :cond_7

    .line 75
    .line 76
    goto :goto_1

    .line 77
    :catchall_1
    move-exception p0

    .line 78
    move-object v1, p1

    .line 79
    goto :goto_4

    .line 80
    :cond_5
    :goto_1
    new-instance v4, Lp0/v$b;

    .line 81
    .line 82
    invoke-direct {v4, v1, v5}, Lp0/v$b;-><init>(Lp0/x;Lkotlin/coroutines/Continuation;)V

    .line 83
    .line 84
    .line 85
    iput-object p1, p0, Lp0/v;->a:LZj/a;

    .line 86
    .line 87
    iput-object v5, p0, Lp0/v;->b:Lp0/x;

    .line 88
    .line 89
    iput v3, p0, Lp0/v;->c:I

    .line 90
    .line 91
    const-wide/16 v6, 0x12c

    .line 92
    .line 93
    invoke-static {v6, v7, v4, p0}, LNj/S0;->d(JLoi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 97
    if-ne v1, v0, :cond_6

    .line 98
    .line 99
    goto :goto_3

    .line 100
    :cond_6
    move-object v8, v1

    .line 101
    move-object v1, p1

    .line 102
    move-object p1, v8

    .line 103
    :goto_2
    :try_start_2
    move-object v4, p1

    .line 104
    check-cast v4, Landroid/view/textclassifier/TextClassifier;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 105
    .line 106
    move-object p1, v1

    .line 107
    :cond_7
    invoke-interface {p1, v5}, LZj/a;->b(Ljava/lang/Object;)V

    .line 108
    .line 109
    .line 110
    new-instance p1, Lp0/v$a;

    .line 111
    .line 112
    iget-object v1, p0, Lp0/v;->e:Lgi/i;

    .line 113
    .line 114
    invoke-direct {p1, v4, v1, v5}, Lp0/v$a;-><init>(Landroid/view/textclassifier/TextClassifier;Loi/p;Lkotlin/coroutines/Continuation;)V

    .line 115
    .line 116
    .line 117
    iput-object v5, p0, Lp0/v;->a:LZj/a;

    .line 118
    .line 119
    iput-object v5, p0, Lp0/v;->b:Lp0/x;

    .line 120
    .line 121
    iput v2, p0, Lp0/v;->c:I

    .line 122
    .line 123
    const-wide/16 v1, 0xc8

    .line 124
    .line 125
    invoke-static {v1, v2, p1, p0}, LNj/S0;->d(JLoi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object p0

    .line 129
    if-ne p0, v0, :cond_8

    .line 130
    .line 131
    :goto_3
    return-object v0

    .line 132
    :cond_8
    return-object p0

    .line 133
    :goto_4
    invoke-interface {v1, v5}, LZj/a;->b(Ljava/lang/Object;)V

    .line 134
    .line 135
    .line 136
    throw p0
.end method
