.class public abstract Landroidx/paging/O;
.super Landroidx/paging/h;
.source "MusicApp"


# annotations
.annotation runtime Lai/d;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/paging/O$a;,
        Landroidx/paging/O$b;,
        Landroidx/paging/O$c;,
        Landroidx/paging/O$d;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<Key:",
        "Ljava/lang/Object;",
        "Value:",
        "Ljava/lang/Object;",
        ">",
        "Landroidx/paging/h<",
        "TKey;TValue;>;"
    }
.end annotation


# virtual methods
.method public final b(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TValue;)TKey;"
        }
    .end annotation

    .line 1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 2
    .line 3
    const-string p1, "Cannot get key by item in pageKeyedDataSource"

    .line 4
    .line 5
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p0
.end method

.method public final e(Landroidx/paging/h$e;Lgi/c;)Ljava/lang/Object;
    .locals 9

    .line 1
    iget-object v0, p1, Landroidx/paging/h$e;->a:LT4/D;

    .line 2
    .line 3
    sget-object v1, LT4/D;->REFRESH:LT4/D;

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-ne v0, v1, :cond_0

    .line 7
    .line 8
    new-instance p1, Landroidx/paging/O$c;

    .line 9
    .line 10
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 11
    .line 12
    .line 13
    new-instance v0, LNj/l;

    .line 14
    .line 15
    invoke-static {p2}, Lcom/apple/android/music/library3/W;->c(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    invoke-direct {v0, v2, p2}, LNj/l;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0}, LNj/l;->s()V

    .line 23
    .line 24
    .line 25
    new-instance p2, Landroidx/paging/Q;

    .line 26
    .line 27
    invoke-direct {p2, v0}, Landroidx/paging/Q;-><init>(LNj/l;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0, p1, p2}, Landroidx/paging/O;->i(Landroidx/paging/O$c;Landroidx/paging/O$b;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0}, LNj/l;->r()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 38
    .line 39
    return-object p0

    .line 40
    :cond_0
    iget-object v1, p1, Landroidx/paging/h$e;->b:Ljava/lang/Object;

    .line 41
    .line 42
    if-nez v1, :cond_1

    .line 43
    .line 44
    new-instance v3, Landroidx/paging/h$a;

    .line 45
    .line 46
    sget-object v4, Lbi/x;->a:Lbi/x;

    .line 47
    .line 48
    const/4 v7, 0x0

    .line 49
    const/4 v8, 0x0

    .line 50
    const/4 v5, 0x0

    .line 51
    const/4 v6, 0x0

    .line 52
    invoke-direct/range {v3 .. v8}, Landroidx/paging/h$a;-><init>(Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;II)V

    .line 53
    .line 54
    .line 55
    return-object v3

    .line 56
    :cond_1
    sget-object v3, LT4/D;->PREPEND:LT4/D;

    .line 57
    .line 58
    if-ne v0, v3, :cond_2

    .line 59
    .line 60
    new-instance p1, Landroidx/paging/O$d;

    .line 61
    .line 62
    invoke-direct {p1, v1}, Landroidx/paging/O$d;-><init>(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    new-instance v0, LNj/l;

    .line 66
    .line 67
    invoke-static {p2}, Lcom/apple/android/music/library3/W;->c(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 68
    .line 69
    .line 70
    move-result-object p2

    .line 71
    invoke-direct {v0, v2, p2}, LNj/l;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v0}, LNj/l;->s()V

    .line 75
    .line 76
    .line 77
    new-instance p2, Landroidx/paging/P;

    .line 78
    .line 79
    const/4 v1, 0x0

    .line 80
    invoke-direct {p2, v0, v1}, Landroidx/paging/P;-><init>(LNj/l;Z)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {p0, p1, p2}, Landroidx/paging/O;->h(Landroidx/paging/O$d;Landroidx/paging/O$a;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {v0}, LNj/l;->r()Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 91
    .line 92
    return-object p0

    .line 93
    :cond_2
    sget-object v3, LT4/D;->APPEND:LT4/D;

    .line 94
    .line 95
    if-ne v0, v3, :cond_3

    .line 96
    .line 97
    new-instance p1, Landroidx/paging/O$d;

    .line 98
    .line 99
    invoke-direct {p1, v1}, Landroidx/paging/O$d;-><init>(Ljava/lang/Object;)V

    .line 100
    .line 101
    .line 102
    new-instance v0, LNj/l;

    .line 103
    .line 104
    invoke-static {p2}, Lcom/apple/android/music/library3/W;->c(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 105
    .line 106
    .line 107
    move-result-object p2

    .line 108
    invoke-direct {v0, v2, p2}, LNj/l;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v0}, LNj/l;->s()V

    .line 112
    .line 113
    .line 114
    new-instance p2, Landroidx/paging/P;

    .line 115
    .line 116
    invoke-direct {p2, v0, v2}, Landroidx/paging/P;-><init>(LNj/l;Z)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {p0, p1, p2}, Landroidx/paging/O;->g(Landroidx/paging/O$d;Landroidx/paging/O$a;)V

    .line 120
    .line 121
    .line 122
    invoke-virtual {v0}, LNj/l;->r()Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object p0

    .line 126
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 127
    .line 128
    return-object p0

    .line 129
    :cond_3
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 130
    .line 131
    new-instance p2, Ljava/lang/StringBuilder;

    .line 132
    .line 133
    const-string v0, "Unsupported type "

    .line 134
    .line 135
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 136
    .line 137
    .line 138
    iget-object p1, p1, Landroidx/paging/h$e;->a:LT4/D;

    .line 139
    .line 140
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 141
    .line 142
    .line 143
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object p1

    .line 147
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 148
    .line 149
    .line 150
    throw p0
.end method

.method public abstract g(Landroidx/paging/O$d;Landroidx/paging/O$a;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/O$d<",
            "TKey;>;",
            "Landroidx/paging/O$a<",
            "TKey;TValue;>;)V"
        }
    .end annotation
.end method

.method public abstract h(Landroidx/paging/O$d;Landroidx/paging/O$a;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/O$d<",
            "TKey;>;",
            "Landroidx/paging/O$a<",
            "TKey;TValue;>;)V"
        }
    .end annotation
.end method

.method public abstract i(Landroidx/paging/O$c;Landroidx/paging/O$b;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/O$c<",
            "TKey;>;",
            "Landroidx/paging/O$b<",
            "TKey;TValue;>;)V"
        }
    .end annotation
.end method
