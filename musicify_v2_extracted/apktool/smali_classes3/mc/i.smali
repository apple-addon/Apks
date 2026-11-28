.class public final Lmc/i;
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
    c = "com.apple.android.music.widget.BaseListWidgetRepository$refreshDataSource$1"
    f = "BaseListWidgetRepository.kt"
    l = {
        0x5d,
        0x60
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Ljava/util/List;

.field public b:[I

.field public c:Lmc/m;

.field public d:I

.field public e:I

.field public f:I

.field public final synthetic g:Lmc/m;

.field public final synthetic h:Z

.field public final synthetic j:[I


# direct methods
.method public constructor <init>(Lmc/m;Z[ILkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lmc/m;",
            "Z[I",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lmc/i;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lmc/i;->g:Lmc/m;

    .line 2
    .line 3
    iput-boolean p2, p0, Lmc/i;->h:Z

    .line 4
    .line 5
    iput-object p3, p0, Lmc/i;->j:[I

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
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
    new-instance p1, Lmc/i;

    .line 2
    .line 3
    iget-boolean v0, p0, Lmc/i;->h:Z

    .line 4
    .line 5
    iget-object v1, p0, Lmc/i;->j:[I

    .line 6
    .line 7
    iget-object p0, p0, Lmc/i;->g:Lmc/m;

    .line 8
    .line 9
    invoke-direct {p1, p0, v0, v1, p2}, Lmc/i;-><init>(Lmc/m;Z[ILkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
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
    invoke-virtual {p0, p1, p2}, Lmc/i;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lmc/i;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lmc/i;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lmc/i;->f:I

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    const/4 v3, 0x1

    .line 7
    iget-object v4, p0, Lmc/i;->g:Lmc/m;

    .line 8
    .line 9
    if-eqz v1, :cond_2

    .line 10
    .line 11
    if-eq v1, v3, :cond_1

    .line 12
    .line 13
    if-ne v1, v2, :cond_0

    .line 14
    .line 15
    iget v1, p0, Lmc/i;->e:I

    .line 16
    .line 17
    iget v5, p0, Lmc/i;->d:I

    .line 18
    .line 19
    iget-object v6, p0, Lmc/i;->c:Lmc/m;

    .line 20
    .line 21
    iget-object v7, p0, Lmc/i;->b:[I

    .line 22
    .line 23
    iget-object v8, p0, Lmc/i;->a:Ljava/util/List;

    .line 24
    .line 25
    check-cast v8, Ljava/util/List;

    .line 26
    .line 27
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 28
    .line 29
    .line 30
    goto :goto_3

    .line 31
    :catch_0
    move-exception p0

    .line 32
    goto :goto_5

    .line 33
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 34
    .line 35
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 36
    .line 37
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    throw p0

    .line 41
    :cond_1
    :try_start_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    :try_start_2
    iget-boolean p1, p0, Lmc/i;->h:Z

    .line 49
    .line 50
    iput v3, p0, Lmc/i;->f:I

    .line 51
    .line 52
    invoke-virtual {v4, p1, p0}, Lmc/m;->f(ZLmc/i;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    if-ne p1, v0, :cond_3

    .line 57
    .line 58
    goto :goto_2

    .line 59
    :cond_3
    :goto_0
    check-cast p1, Ljava/util/List;

    .line 60
    .line 61
    move-object v1, p1

    .line 62
    check-cast v1, Ljava/util/Collection;

    .line 63
    .line 64
    if-eqz v1, :cond_6

    .line 65
    .line 66
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 67
    .line 68
    .line 69
    move-result v1

    .line 70
    if-eqz v1, :cond_4

    .line 71
    .line 72
    goto :goto_4

    .line 73
    :cond_4
    iget-object v1, p0, Lmc/i;->j:[I

    .line 74
    .line 75
    array-length v5, v1

    .line 76
    const/4 v6, 0x0

    .line 77
    move-object v8, p1

    .line 78
    move-object v7, v1

    .line 79
    move v1, v5

    .line 80
    move v5, v6

    .line 81
    move-object v6, v4

    .line 82
    :goto_1
    if-ge v5, v1, :cond_7

    .line 83
    .line 84
    aget p1, v7, v5

    .line 85
    .line 86
    move-object v9, v8

    .line 87
    check-cast v9, Ljava/util/List;

    .line 88
    .line 89
    iput-object v9, p0, Lmc/i;->a:Ljava/util/List;

    .line 90
    .line 91
    iput-object v7, p0, Lmc/i;->b:[I

    .line 92
    .line 93
    iput-object v6, p0, Lmc/i;->c:Lmc/m;

    .line 94
    .line 95
    iput v5, p0, Lmc/i;->d:I

    .line 96
    .line 97
    iput v1, p0, Lmc/i;->e:I

    .line 98
    .line 99
    iput v2, p0, Lmc/i;->f:I

    .line 100
    .line 101
    invoke-virtual {v6, p1, p0, v8}, Lmc/m;->h(ILgi/c;Ljava/util/List;)Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    if-ne p1, v0, :cond_5

    .line 106
    .line 107
    :goto_2
    return-object v0

    .line 108
    :cond_5
    :goto_3
    add-int/2addr v5, v3

    .line 109
    goto :goto_1

    .line 110
    :cond_6
    :goto_4
    invoke-virtual {v4}, Lmc/m;->d()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object p0

    .line 114
    const-string p1, "refresh() queryDataSource returned empty/null"

    .line 115
    .line 116
    invoke-static {p0, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 117
    .line 118
    .line 119
    move-result p0

    .line 120
    invoke-static {p0}, LNj/K;->c(I)V
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 121
    .line 122
    .line 123
    goto :goto_6

    .line 124
    :goto_5
    invoke-virtual {v4}, Lmc/m;->d()Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    const-string v0, "refreshDataSource failed for widget"

    .line 129
    .line 130
    invoke-static {p1, v0, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 131
    .line 132
    .line 133
    move-result p0

    .line 134
    invoke-static {p0}, LNj/K;->c(I)V

    .line 135
    .line 136
    .line 137
    :cond_7
    :goto_6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 138
    .line 139
    return-object p0

    .line 140
    :catch_1
    move-exception p0

    .line 141
    throw p0
.end method
