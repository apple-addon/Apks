.class public abstract Landroidx/paging/e0;
.super Landroidx/paging/h;
.source "MusicApp"


# annotations
.annotation runtime Lai/d;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/paging/e0$a;,
        Landroidx/paging/e0$b;,
        Landroidx/paging/e0$c;,
        Landroidx/paging/e0$d;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Landroidx/paging/h<",
        "Ljava/lang/Integer;",
        "TT;>;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    sget-object v0, Landroidx/paging/h$d;->POSITIONAL:Landroidx/paging/h$d;

    .line 2
    .line 3
    invoke-direct {p0, v0}, Landroidx/paging/h;-><init>(Landroidx/paging/h$d;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 2
    .line 3
    const-string p1, "Cannot get key by item in positionalDataSource"

    .line 4
    .line 5
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p0
.end method

.method public final e(Landroidx/paging/h$e;Lgi/c;)Ljava/lang/Object;
    .locals 6

    .line 1
    const/4 v0, 0x2

    .line 2
    iget-object v1, p1, Landroidx/paging/h$e;->a:LT4/D;

    .line 3
    .line 4
    sget-object v2, LT4/D;->REFRESH:LT4/D;

    .line 5
    .line 6
    const/4 v3, 0x1

    .line 7
    iget-object v4, p1, Landroidx/paging/h$e;->b:Ljava/lang/Object;

    .line 8
    .line 9
    iget v5, p1, Landroidx/paging/h$e;->e:I

    .line 10
    .line 11
    if-ne v1, v2, :cond_2

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    iget-boolean v2, p1, Landroidx/paging/h$e;->d:Z

    .line 15
    .line 16
    iget p1, p1, Landroidx/paging/h$e;->c:I

    .line 17
    .line 18
    if-eqz v4, :cond_1

    .line 19
    .line 20
    check-cast v4, Ljava/lang/Number;

    .line 21
    .line 22
    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    .line 23
    .line 24
    .line 25
    move-result v4

    .line 26
    if-eqz v2, :cond_0

    .line 27
    .line 28
    div-int/2addr p1, v5

    .line 29
    invoke-static {p1, v0}, Ljava/lang/Math;->max(II)I

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    mul-int/2addr p1, v5

    .line 34
    div-int/lit8 v0, p1, 0x2

    .line 35
    .line 36
    sub-int/2addr v4, v0

    .line 37
    div-int/2addr v4, v5

    .line 38
    mul-int/2addr v4, v5

    .line 39
    invoke-static {v1, v4}, Ljava/lang/Math;->max(II)I

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    goto :goto_0

    .line 44
    :cond_0
    div-int/lit8 v0, p1, 0x2

    .line 45
    .line 46
    sub-int/2addr v4, v0

    .line 47
    invoke-static {v1, v4}, Ljava/lang/Math;->max(II)I

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    :cond_1
    :goto_0
    new-instance v0, Landroidx/paging/e0$b;

    .line 52
    .line 53
    invoke-direct {v0, v1, p1, v5, v2}, Landroidx/paging/e0$b;-><init>(IIIZ)V

    .line 54
    .line 55
    .line 56
    new-instance p1, LNj/l;

    .line 57
    .line 58
    invoke-static {p2}, Lcom/apple/android/music/library3/W;->c(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 59
    .line 60
    .line 61
    move-result-object p2

    .line 62
    invoke-direct {p1, v3, p2}, LNj/l;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p1}, LNj/l;->s()V

    .line 66
    .line 67
    .line 68
    new-instance p2, Landroidx/paging/f0;

    .line 69
    .line 70
    invoke-direct {p2, p0, p1, v0}, Landroidx/paging/f0;-><init>(Landroidx/paging/e0;LNj/l;Landroidx/paging/e0$b;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {p0, v0, p2}, Landroidx/paging/e0;->g(Landroidx/paging/e0$b;Landroidx/paging/e0$a;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {p1}, LNj/l;->r()Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 81
    .line 82
    return-object p0

    .line 83
    :cond_2
    invoke-static {v4}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    check-cast v4, Ljava/lang/Number;

    .line 87
    .line 88
    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    .line 89
    .line 90
    .line 91
    move-result v0

    .line 92
    sget-object v1, LT4/D;->PREPEND:LT4/D;

    .line 93
    .line 94
    iget-object p1, p1, Landroidx/paging/h$e;->a:LT4/D;

    .line 95
    .line 96
    if-ne p1, v1, :cond_3

    .line 97
    .line 98
    invoke-static {v5, v0}, Ljava/lang/Math;->min(II)I

    .line 99
    .line 100
    .line 101
    move-result v5

    .line 102
    sub-int/2addr v0, v5

    .line 103
    :cond_3
    new-instance p1, Landroidx/paging/e0$d;

    .line 104
    .line 105
    invoke-direct {p1, v0, v5}, Landroidx/paging/e0$d;-><init>(II)V

    .line 106
    .line 107
    .line 108
    new-instance v0, LNj/l;

    .line 109
    .line 110
    invoke-static {p2}, Lcom/apple/android/music/library3/W;->c(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 111
    .line 112
    .line 113
    move-result-object p2

    .line 114
    invoke-direct {v0, v3, p2}, LNj/l;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {v0}, LNj/l;->s()V

    .line 118
    .line 119
    .line 120
    new-instance p2, Landroidx/paging/g0;

    .line 121
    .line 122
    invoke-direct {p2, p1, p0, v0}, Landroidx/paging/g0;-><init>(Landroidx/paging/e0$d;Landroidx/paging/e0;LNj/l;)V

    .line 123
    .line 124
    .line 125
    invoke-virtual {p0, p1, p2}, Landroidx/paging/e0;->h(Landroidx/paging/e0$d;Landroidx/paging/e0$c;)V

    .line 126
    .line 127
    .line 128
    invoke-virtual {v0}, LNj/l;->r()Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object p0

    .line 132
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 133
    .line 134
    return-object p0
.end method

.method public abstract g(Landroidx/paging/e0$b;Landroidx/paging/e0$a;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/e0$b;",
            "Landroidx/paging/e0$a<",
            "TT;>;)V"
        }
    .end annotation
.end method

.method public abstract h(Landroidx/paging/e0$d;Landroidx/paging/e0$c;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/e0$d;",
            "Landroidx/paging/e0$c<",
            "TT;>;)V"
        }
    .end annotation
.end method
