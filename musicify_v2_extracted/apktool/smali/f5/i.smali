.class public final Lf5/i;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/room/G;
.implements Lf5/n;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lf5/i$a;,
        Lf5/i$b;,
        Lf5/i$c;,
        Lf5/i$d;
    }
.end annotation


# instance fields
.field public final a:Lf5/e;

.field public final b:Z

.field public final c:Lbi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lbi/l<",
            "Lf5/i$c;",
            ">;"
        }
    .end annotation
.end field

.field public final d:Ljava/util/concurrent/atomic/AtomicBoolean;


# direct methods
.method public constructor <init>(Lf5/e;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lf5/i;->a:Lf5/e;

    .line 5
    .line 6
    iput-boolean p2, p0, Lf5/i;->b:Z

    .line 7
    .line 8
    new-instance p1, Lbi/l;

    .line 9
    .line 10
    invoke-direct {p1}, Lbi/l;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object p1, p0, Lf5/i;->c:Lbi/l;

    .line 14
    .line 15
    new-instance p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 16
    .line 17
    const/4 p2, 0x0

    .line 18
    invoke-direct {p1, p2}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 19
    .line 20
    .line 21
    iput-object p1, p0, Lf5/i;->d:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 22
    .line 23
    return-void
.end method


# virtual methods
.method public final a(Landroidx/room/G$a;Loi/p;Lgi/i;)Ljava/lang/Object;
    .locals 4

    .line 1
    iget-object v0, p0, Lf5/i;->d:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    const/16 v2, 0x15

    .line 9
    .line 10
    if-nez v0, :cond_1

    .line 11
    .line 12
    invoke-interface {p3}, Lkotlin/coroutines/Continuation;->getContext()Lei/e;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    sget-object v3, Lf5/a;->b:Lf5/a$a;

    .line 17
    .line 18
    invoke-interface {v0, v3}, Lei/e;->get(Lei/e$b;)Lei/e$a;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Lf5/a;

    .line 23
    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    iget-object v0, v0, Lf5/a;->a:Lf5/i;

    .line 27
    .line 28
    if-ne v0, p0, :cond_0

    .line 29
    .line 30
    invoke-virtual {p0, p1, p2, p3}, Lf5/i;->g(Landroidx/room/G$a;Loi/p;Lgi/c;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    return-object p0

    .line 35
    :cond_0
    const-string p0, "Attempted to use connection on a different coroutine"

    .line 36
    .line 37
    invoke-static {v2, p0}, LH1/a;->o(ILjava/lang/String;)V

    .line 38
    .line 39
    .line 40
    throw v1

    .line 41
    :cond_1
    const-string p0, "Connection is recycled"

    .line 42
    .line 43
    invoke-static {v2, p0}, LH1/a;->o(ILjava/lang/String;)V

    .line 44
    .line 45
    .line 46
    throw v1
.end method

.method public final b(Lgi/i;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, Lf5/i;->d:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    const/16 v2, 0x15

    .line 9
    .line 10
    if-nez v0, :cond_1

    .line 11
    .line 12
    invoke-interface {p1}, Lkotlin/coroutines/Continuation;->getContext()Lei/e;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    sget-object v0, Lf5/a;->b:Lf5/a$a;

    .line 17
    .line 18
    invoke-interface {p1, v0}, Lei/e;->get(Lei/e$b;)Lei/e$a;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    check-cast p1, Lf5/a;

    .line 23
    .line 24
    if-eqz p1, :cond_0

    .line 25
    .line 26
    iget-object p1, p1, Lf5/a;->a:Lf5/i;

    .line 27
    .line 28
    if-ne p1, p0, :cond_0

    .line 29
    .line 30
    iget-object p0, p0, Lf5/i;->c:Lbi/l;

    .line 31
    .line 32
    invoke-virtual {p0}, Lbi/l;->isEmpty()Z

    .line 33
    .line 34
    .line 35
    move-result p0

    .line 36
    xor-int/lit8 p0, p0, 0x1

    .line 37
    .line 38
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    return-object p0

    .line 43
    :cond_0
    const-string p0, "Attempted to use connection on a different coroutine"

    .line 44
    .line 45
    invoke-static {v2, p0}, LH1/a;->o(ILjava/lang/String;)V

    .line 46
    .line 47
    .line 48
    throw v1

    .line 49
    :cond_1
    const-string p0, "Connection is recycled"

    .line 50
    .line 51
    invoke-static {v2, p0}, LH1/a;->o(ILjava/lang/String;)V

    .line 52
    .line 53
    .line 54
    throw v1
.end method

.method public final c(Ljava/lang/String;Loi/l;Lgi/c;)Ljava/lang/Object;
    .locals 6

    .line 1
    instance-of v0, p3, Lf5/m;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Lf5/m;

    .line 7
    .line 8
    iget v1, v0, Lf5/m;->g:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lf5/m;->g:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lf5/m;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, Lf5/m;-><init>(Lf5/i;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, Lf5/m;->e:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lf5/m;->g:I

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_2

    .line 34
    .line 35
    if-ne v2, v4, :cond_1

    .line 36
    .line 37
    iget-object p0, v0, Lf5/m;->d:Lf5/e;

    .line 38
    .line 39
    iget-object p2, v0, Lf5/m;->c:Loi/l;

    .line 40
    .line 41
    iget-object p1, v0, Lf5/m;->b:Ljava/lang/String;

    .line 42
    .line 43
    iget-object v0, v0, Lf5/m;->a:Lf5/i;

    .line 44
    .line 45
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    move-object p3, p0

    .line 49
    move-object p0, v0

    .line 50
    goto :goto_1

    .line 51
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 52
    .line 53
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 54
    .line 55
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    throw p0

    .line 59
    :cond_2
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    iget-object p3, p0, Lf5/i;->d:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 63
    .line 64
    invoke-virtual {p3}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 65
    .line 66
    .line 67
    move-result p3

    .line 68
    const/16 v2, 0x15

    .line 69
    .line 70
    if-nez p3, :cond_5

    .line 71
    .line 72
    invoke-interface {v0}, Lkotlin/coroutines/Continuation;->getContext()Lei/e;

    .line 73
    .line 74
    .line 75
    move-result-object p3

    .line 76
    sget-object v5, Lf5/a;->b:Lf5/a$a;

    .line 77
    .line 78
    invoke-interface {p3, v5}, Lei/e;->get(Lei/e$b;)Lei/e$a;

    .line 79
    .line 80
    .line 81
    move-result-object p3

    .line 82
    check-cast p3, Lf5/a;

    .line 83
    .line 84
    if-eqz p3, :cond_4

    .line 85
    .line 86
    iget-object p3, p3, Lf5/a;->a:Lf5/i;

    .line 87
    .line 88
    if-ne p3, p0, :cond_4

    .line 89
    .line 90
    iput-object p0, v0, Lf5/m;->a:Lf5/i;

    .line 91
    .line 92
    iput-object p1, v0, Lf5/m;->b:Ljava/lang/String;

    .line 93
    .line 94
    iput-object p2, v0, Lf5/m;->c:Loi/l;

    .line 95
    .line 96
    iget-object p3, p0, Lf5/i;->a:Lf5/e;

    .line 97
    .line 98
    iput-object p3, v0, Lf5/m;->d:Lf5/e;

    .line 99
    .line 100
    iput v4, v0, Lf5/m;->g:I

    .line 101
    .line 102
    iget-object v2, p3, Lf5/e;->b:LZj/a;

    .line 103
    .line 104
    invoke-interface {v2, v0}, LZj/a;->a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    if-ne v0, v1, :cond_3

    .line 109
    .line 110
    return-object v1

    .line 111
    :cond_3
    :goto_1
    :try_start_0
    new-instance v0, Lf5/i$a;

    .line 112
    .line 113
    iget-object v1, p0, Lf5/i;->a:Lf5/e;

    .line 114
    .line 115
    invoke-virtual {v1, p1}, Lf5/e;->J0(Ljava/lang/String;)Lo5/c;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    invoke-direct {v0, p0, p1}, Lf5/i$a;-><init>(Lf5/i;Lo5/c;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 120
    .line 121
    .line 122
    :try_start_1
    invoke-interface {p2, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 126
    :try_start_2
    invoke-virtual {v0}, Lf5/i$a;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 127
    .line 128
    .line 129
    invoke-interface {p3, v3}, LZj/a;->b(Ljava/lang/Object;)V

    .line 130
    .line 131
    .line 132
    return-object p0

    .line 133
    :catchall_0
    move-exception p0

    .line 134
    :try_start_3
    throw p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 135
    :catchall_1
    move-exception p1

    .line 136
    :try_start_4
    invoke-static {v0, p0}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 137
    .line 138
    .line 139
    throw p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 140
    :catchall_2
    move-exception p0

    .line 141
    invoke-interface {p3, v3}, LZj/a;->b(Ljava/lang/Object;)V

    .line 142
    .line 143
    .line 144
    throw p0

    .line 145
    :cond_4
    const-string p0, "Attempted to use connection on a different coroutine"

    .line 146
    .line 147
    invoke-static {v2, p0}, LH1/a;->o(ILjava/lang/String;)V

    .line 148
    .line 149
    .line 150
    throw v3

    .line 151
    :cond_5
    const-string p0, "Connection is recycled"

    .line 152
    .line 153
    invoke-static {v2, p0}, LH1/a;->o(ILjava/lang/String;)V

    .line 154
    .line 155
    .line 156
    throw v3
.end method

.method public final d()Lo5/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lf5/i;->a:Lf5/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public final e(Landroidx/room/G$a;Lgi/c;)Ljava/lang/Object;
    .locals 6

    .line 1
    const-string v0, "SAVEPOINT \'"

    .line 2
    .line 3
    instance-of v1, p2, Lf5/j;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    move-object v1, p2

    .line 8
    check-cast v1, Lf5/j;

    .line 9
    .line 10
    iget v2, v1, Lf5/j;->f:I

    .line 11
    .line 12
    const/high16 v3, -0x80000000

    .line 13
    .line 14
    and-int v4, v2, v3

    .line 15
    .line 16
    if-eqz v4, :cond_0

    .line 17
    .line 18
    sub-int/2addr v2, v3

    .line 19
    iput v2, v1, Lf5/j;->f:I

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    new-instance v1, Lf5/j;

    .line 23
    .line 24
    invoke-direct {v1, p0, p2}, Lf5/j;-><init>(Lf5/i;Lgi/c;)V

    .line 25
    .line 26
    .line 27
    :goto_0
    iget-object p2, v1, Lf5/j;->d:Ljava/lang/Object;

    .line 28
    .line 29
    sget-object v2, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 30
    .line 31
    iget v3, v1, Lf5/j;->f:I

    .line 32
    .line 33
    const/4 v4, 0x1

    .line 34
    if-eqz v3, :cond_2

    .line 35
    .line 36
    if-ne v3, v4, :cond_1

    .line 37
    .line 38
    iget-object p0, v1, Lf5/j;->c:Lf5/e;

    .line 39
    .line 40
    iget-object p1, v1, Lf5/j;->b:Landroidx/room/G$a;

    .line 41
    .line 42
    iget-object v1, v1, Lf5/j;->a:Lf5/i;

    .line 43
    .line 44
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    move-object p2, p0

    .line 48
    move-object p0, v1

    .line 49
    goto :goto_1

    .line 50
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 51
    .line 52
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 53
    .line 54
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    throw p0

    .line 58
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    iput-object p0, v1, Lf5/j;->a:Lf5/i;

    .line 62
    .line 63
    iput-object p1, v1, Lf5/j;->b:Landroidx/room/G$a;

    .line 64
    .line 65
    iget-object p2, p0, Lf5/i;->a:Lf5/e;

    .line 66
    .line 67
    iput-object p2, v1, Lf5/j;->c:Lf5/e;

    .line 68
    .line 69
    iput v4, v1, Lf5/j;->f:I

    .line 70
    .line 71
    iget-object v3, p2, Lf5/e;->b:LZj/a;

    .line 72
    .line 73
    invoke-interface {v3, v1}, LZj/a;->a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    if-ne v1, v2, :cond_3

    .line 78
    .line 79
    return-object v2

    .line 80
    :cond_3
    :goto_1
    const/4 v1, 0x0

    .line 81
    :try_start_0
    iget-object v2, p0, Lf5/i;->c:Lbi/l;

    .line 82
    .line 83
    iget v3, v2, Lbi/l;->c:I

    .line 84
    .line 85
    invoke-virtual {v2}, Lbi/l;->isEmpty()Z

    .line 86
    .line 87
    .line 88
    move-result v5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 89
    iget-object p0, p0, Lf5/i;->a:Lf5/e;

    .line 90
    .line 91
    if-eqz v5, :cond_7

    .line 92
    .line 93
    :try_start_1
    sget-object v0, Lf5/i$d;->a:[I

    .line 94
    .line 95
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 96
    .line 97
    .line 98
    move-result p1

    .line 99
    aget p1, v0, p1

    .line 100
    .line 101
    if-eq p1, v4, :cond_6

    .line 102
    .line 103
    const/4 v0, 0x2

    .line 104
    if-eq p1, v0, :cond_5

    .line 105
    .line 106
    const/4 v0, 0x3

    .line 107
    if-ne p1, v0, :cond_4

    .line 108
    .line 109
    const-string p1, "BEGIN EXCLUSIVE TRANSACTION"

    .line 110
    .line 111
    invoke-static {p1, p0}, LH1/a;->j(Ljava/lang/String;Lo5/a;)V

    .line 112
    .line 113
    .line 114
    goto :goto_2

    .line 115
    :catchall_0
    move-exception p0

    .line 116
    goto :goto_3

    .line 117
    :cond_4
    new-instance p0, Lai/n;

    .line 118
    .line 119
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 120
    .line 121
    .line 122
    throw p0

    .line 123
    :cond_5
    const-string p1, "BEGIN IMMEDIATE TRANSACTION"

    .line 124
    .line 125
    invoke-static {p1, p0}, LH1/a;->j(Ljava/lang/String;Lo5/a;)V

    .line 126
    .line 127
    .line 128
    goto :goto_2

    .line 129
    :cond_6
    const-string p1, "BEGIN DEFERRED TRANSACTION"

    .line 130
    .line 131
    invoke-static {p1, p0}, LH1/a;->j(Ljava/lang/String;Lo5/a;)V

    .line 132
    .line 133
    .line 134
    goto :goto_2

    .line 135
    :cond_7
    new-instance p1, Ljava/lang/StringBuilder;

    .line 136
    .line 137
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 141
    .line 142
    .line 143
    const/16 v0, 0x27

    .line 144
    .line 145
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 146
    .line 147
    .line 148
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object p1

    .line 152
    invoke-static {p1, p0}, LH1/a;->j(Ljava/lang/String;Lo5/a;)V

    .line 153
    .line 154
    .line 155
    :goto_2
    new-instance p0, Lf5/i$c;

    .line 156
    .line 157
    invoke-direct {p0, v3}, Lf5/i$c;-><init>(I)V

    .line 158
    .line 159
    .line 160
    invoke-virtual {v2, p0}, Lbi/l;->addLast(Ljava/lang/Object;)V

    .line 161
    .line 162
    .line 163
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 164
    .line 165
    invoke-interface {p2, v1}, LZj/a;->b(Ljava/lang/Object;)V

    .line 166
    .line 167
    .line 168
    return-object p0

    .line 169
    :goto_3
    invoke-interface {p2, v1}, LZj/a;->b(Ljava/lang/Object;)V

    .line 170
    .line 171
    .line 172
    throw p0
.end method

.method public final f(ZLgi/c;)Ljava/lang/Object;
    .locals 6

    .line 1
    const-string v0, "ROLLBACK TRANSACTION TO SAVEPOINT \'"

    .line 2
    .line 3
    const-string v1, "RELEASE SAVEPOINT \'"

    .line 4
    .line 5
    instance-of v2, p2, Lf5/k;

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    move-object v2, p2

    .line 10
    check-cast v2, Lf5/k;

    .line 11
    .line 12
    iget v3, v2, Lf5/k;->f:I

    .line 13
    .line 14
    const/high16 v4, -0x80000000

    .line 15
    .line 16
    and-int v5, v3, v4

    .line 17
    .line 18
    if-eqz v5, :cond_0

    .line 19
    .line 20
    sub-int/2addr v3, v4

    .line 21
    iput v3, v2, Lf5/k;->f:I

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance v2, Lf5/k;

    .line 25
    .line 26
    invoke-direct {v2, p0, p2}, Lf5/k;-><init>(Lf5/i;Lgi/c;)V

    .line 27
    .line 28
    .line 29
    :goto_0
    iget-object p2, v2, Lf5/k;->d:Ljava/lang/Object;

    .line 30
    .line 31
    sget-object v3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 32
    .line 33
    iget v4, v2, Lf5/k;->f:I

    .line 34
    .line 35
    const/4 v5, 0x1

    .line 36
    if-eqz v4, :cond_2

    .line 37
    .line 38
    if-ne v4, v5, :cond_1

    .line 39
    .line 40
    iget-boolean p1, v2, Lf5/k;->c:Z

    .line 41
    .line 42
    iget-object p0, v2, Lf5/k;->b:Lf5/e;

    .line 43
    .line 44
    iget-object v2, v2, Lf5/k;->a:Lf5/i;

    .line 45
    .line 46
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    move-object p2, p0

    .line 50
    move-object p0, v2

    .line 51
    goto :goto_1

    .line 52
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 53
    .line 54
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 55
    .line 56
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    throw p0

    .line 60
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    iput-object p0, v2, Lf5/k;->a:Lf5/i;

    .line 64
    .line 65
    iget-object p2, p0, Lf5/i;->a:Lf5/e;

    .line 66
    .line 67
    iput-object p2, v2, Lf5/k;->b:Lf5/e;

    .line 68
    .line 69
    iput-boolean p1, v2, Lf5/k;->c:Z

    .line 70
    .line 71
    iput v5, v2, Lf5/k;->f:I

    .line 72
    .line 73
    iget-object v4, p2, Lf5/e;->b:LZj/a;

    .line 74
    .line 75
    invoke-interface {v4, v2}, LZj/a;->a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    if-ne v2, v3, :cond_3

    .line 80
    .line 81
    return-object v3

    .line 82
    :cond_3
    :goto_1
    const/4 v2, 0x0

    .line 83
    :try_start_0
    iget-object v3, p0, Lf5/i;->c:Lbi/l;

    .line 84
    .line 85
    invoke-virtual {v3}, Lbi/l;->isEmpty()Z

    .line 86
    .line 87
    .line 88
    move-result v4

    .line 89
    if-nez v4, :cond_7

    .line 90
    .line 91
    invoke-static {v3}, Lbi/s;->M(Ljava/util/List;)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v4

    .line 95
    check-cast v4, Lf5/i$c;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 96
    .line 97
    iget-object p0, p0, Lf5/i;->a:Lf5/e;

    .line 98
    .line 99
    const/16 v5, 0x27

    .line 100
    .line 101
    if-eqz p1, :cond_5

    .line 102
    .line 103
    :try_start_1
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 104
    .line 105
    .line 106
    invoke-virtual {v3}, Lbi/l;->isEmpty()Z

    .line 107
    .line 108
    .line 109
    move-result p1

    .line 110
    if-eqz p1, :cond_4

    .line 111
    .line 112
    const-string p1, "END TRANSACTION"

    .line 113
    .line 114
    invoke-static {p1, p0}, LH1/a;->j(Ljava/lang/String;Lo5/a;)V

    .line 115
    .line 116
    .line 117
    goto :goto_2

    .line 118
    :catchall_0
    move-exception p0

    .line 119
    goto :goto_3

    .line 120
    :cond_4
    new-instance p1, Ljava/lang/StringBuilder;

    .line 121
    .line 122
    invoke-direct {p1, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    iget v0, v4, Lf5/i$c;->a:I

    .line 126
    .line 127
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 128
    .line 129
    .line 130
    invoke-virtual {p1, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 131
    .line 132
    .line 133
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object p1

    .line 137
    invoke-static {p1, p0}, LH1/a;->j(Ljava/lang/String;Lo5/a;)V

    .line 138
    .line 139
    .line 140
    goto :goto_2

    .line 141
    :cond_5
    invoke-virtual {v3}, Lbi/l;->isEmpty()Z

    .line 142
    .line 143
    .line 144
    move-result p1

    .line 145
    if-eqz p1, :cond_6

    .line 146
    .line 147
    const-string p1, "ROLLBACK TRANSACTION"

    .line 148
    .line 149
    invoke-static {p1, p0}, LH1/a;->j(Ljava/lang/String;Lo5/a;)V

    .line 150
    .line 151
    .line 152
    goto :goto_2

    .line 153
    :cond_6
    new-instance p1, Ljava/lang/StringBuilder;

    .line 154
    .line 155
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 156
    .line 157
    .line 158
    iget v0, v4, Lf5/i$c;->a:I

    .line 159
    .line 160
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 161
    .line 162
    .line 163
    invoke-virtual {p1, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 164
    .line 165
    .line 166
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object p1

    .line 170
    invoke-static {p1, p0}, LH1/a;->j(Ljava/lang/String;Lo5/a;)V

    .line 171
    .line 172
    .line 173
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 174
    .line 175
    invoke-interface {p2, v2}, LZj/a;->b(Ljava/lang/Object;)V

    .line 176
    .line 177
    .line 178
    return-object p0

    .line 179
    :cond_7
    :try_start_2
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 180
    .line 181
    const-string p1, "Not in a transaction"

    .line 182
    .line 183
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 184
    .line 185
    .line 186
    throw p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 187
    :goto_3
    invoke-interface {p2, v2}, LZj/a;->b(Ljava/lang/Object;)V

    .line 188
    .line 189
    .line 190
    throw p0
.end method

.method public final g(Landroidx/room/G$a;Loi/p;Lgi/c;)Ljava/lang/Object;
    .locals 11

    .line 1
    instance-of v0, p3, Lf5/l;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Lf5/l;

    .line 7
    .line 8
    iget v1, v0, Lf5/l;->f:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lf5/l;->f:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lf5/l;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, Lf5/l;-><init>(Lf5/i;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, Lf5/l;->d:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lf5/l;->f:I

    .line 30
    .line 31
    const/4 v3, 0x5

    .line 32
    const/4 v4, 0x4

    .line 33
    const/4 v5, 0x3

    .line 34
    const/4 v6, 0x2

    .line 35
    const/4 v7, 0x0

    .line 36
    const/4 v8, 0x1

    .line 37
    const/4 v9, 0x0

    .line 38
    if-eqz v2, :cond_6

    .line 39
    .line 40
    if-eq v2, v8, :cond_5

    .line 41
    .line 42
    if-eq v2, v6, :cond_4

    .line 43
    .line 44
    if-eq v2, v5, :cond_3

    .line 45
    .line 46
    if-eq v2, v4, :cond_2

    .line 47
    .line 48
    if-eq v2, v3, :cond_1

    .line 49
    .line 50
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 51
    .line 52
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 53
    .line 54
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    throw p0

    .line 58
    :cond_1
    iget-object p0, v0, Lf5/l;->b:Ljava/lang/Object;

    .line 59
    .line 60
    check-cast p0, Ljava/lang/Throwable;

    .line 61
    .line 62
    iget-object p1, v0, Lf5/l;->a:Ljava/lang/Object;

    .line 63
    .line 64
    check-cast p1, Ljava/lang/Throwable;

    .line 65
    .line 66
    :try_start_0
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Landroid/database/SQLException; {:try_start_0 .. :try_end_0} :catch_0

    .line 67
    .line 68
    .line 69
    goto/16 :goto_8

    .line 70
    .line 71
    :catch_0
    move-exception p2

    .line 72
    goto/16 :goto_7

    .line 73
    .line 74
    :cond_2
    iget-object p0, v0, Lf5/l;->a:Ljava/lang/Object;

    .line 75
    .line 76
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    return-object p0

    .line 80
    :cond_3
    iget-object p0, v0, Lf5/l;->a:Ljava/lang/Object;

    .line 81
    .line 82
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    return-object p0

    .line 86
    :cond_4
    iget p0, v0, Lf5/l;->c:I

    .line 87
    .line 88
    iget-object p1, v0, Lf5/l;->a:Ljava/lang/Object;

    .line 89
    .line 90
    check-cast p1, Lf5/i;

    .line 91
    .line 92
    :try_start_1
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 93
    .line 94
    .line 95
    goto :goto_2

    .line 96
    :catchall_0
    move-exception p0

    .line 97
    goto :goto_3

    .line 98
    :cond_5
    iget-object p0, v0, Lf5/l;->b:Ljava/lang/Object;

    .line 99
    .line 100
    move-object p2, p0

    .line 101
    check-cast p2, Loi/p;

    .line 102
    .line 103
    iget-object p0, v0, Lf5/l;->a:Ljava/lang/Object;

    .line 104
    .line 105
    check-cast p0, Lf5/i;

    .line 106
    .line 107
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 108
    .line 109
    .line 110
    goto :goto_1

    .line 111
    :cond_6
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    if-nez p1, :cond_7

    .line 115
    .line 116
    sget-object p1, Landroidx/room/G$a;->DEFERRED:Landroidx/room/G$a;

    .line 117
    .line 118
    :cond_7
    iput-object p0, v0, Lf5/l;->a:Ljava/lang/Object;

    .line 119
    .line 120
    iput-object p2, v0, Lf5/l;->b:Ljava/lang/Object;

    .line 121
    .line 122
    iput v8, v0, Lf5/l;->f:I

    .line 123
    .line 124
    invoke-virtual {p0, p1, v0}, Lf5/i;->e(Landroidx/room/G$a;Lgi/c;)Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    if-ne p1, v1, :cond_8

    .line 129
    .line 130
    goto :goto_5

    .line 131
    :cond_8
    :goto_1
    :try_start_2
    new-instance p1, Lf5/i$b;

    .line 132
    .line 133
    invoke-direct {p1, p0}, Lf5/i$b;-><init>(Lf5/i;)V

    .line 134
    .line 135
    .line 136
    iput-object p0, v0, Lf5/l;->a:Ljava/lang/Object;

    .line 137
    .line 138
    iput-object v9, v0, Lf5/l;->b:Ljava/lang/Object;

    .line 139
    .line 140
    iput v8, v0, Lf5/l;->c:I

    .line 141
    .line 142
    iput v6, v0, Lf5/l;->f:I

    .line 143
    .line 144
    invoke-interface {p2, p1, v0}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object p3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 148
    if-ne p3, v1, :cond_9

    .line 149
    .line 150
    goto :goto_5

    .line 151
    :cond_9
    move-object p1, p0

    .line 152
    move p0, v8

    .line 153
    :goto_2
    if-eqz p0, :cond_a

    .line 154
    .line 155
    move v7, v8

    .line 156
    :cond_a
    iput-object p3, v0, Lf5/l;->a:Ljava/lang/Object;

    .line 157
    .line 158
    iput v5, v0, Lf5/l;->f:I

    .line 159
    .line 160
    invoke-virtual {p1, v7, v0}, Lf5/i;->f(ZLgi/c;)Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    move-result-object p0

    .line 164
    if-ne p0, v1, :cond_b

    .line 165
    .line 166
    goto :goto_5

    .line 167
    :cond_b
    return-object p3

    .line 168
    :catchall_1
    move-exception p1

    .line 169
    move-object v10, p1

    .line 170
    move-object p1, p0

    .line 171
    move-object p0, v10

    .line 172
    :goto_3
    :try_start_3
    instance-of p2, p0, Lf5/b$a;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 173
    .line 174
    if-eqz p2, :cond_d

    .line 175
    .line 176
    iput-object v9, v0, Lf5/l;->a:Ljava/lang/Object;

    .line 177
    .line 178
    iput-object v9, v0, Lf5/l;->b:Ljava/lang/Object;

    .line 179
    .line 180
    iput v4, v0, Lf5/l;->f:I

    .line 181
    .line 182
    invoke-virtual {p1, v7, v0}, Lf5/i;->f(ZLgi/c;)Ljava/lang/Object;

    .line 183
    .line 184
    .line 185
    move-result-object p0

    .line 186
    if-ne p0, v1, :cond_c

    .line 187
    .line 188
    goto :goto_5

    .line 189
    :cond_c
    return-object v9

    .line 190
    :cond_d
    :try_start_4
    throw p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 191
    :catchall_2
    move-exception p2

    .line 192
    move-object v9, p0

    .line 193
    move-object p0, p2

    .line 194
    goto :goto_4

    .line 195
    :catchall_3
    move-exception p0

    .line 196
    :goto_4
    :try_start_5
    iput-object v9, v0, Lf5/l;->a:Ljava/lang/Object;

    .line 197
    .line 198
    iput-object p0, v0, Lf5/l;->b:Ljava/lang/Object;

    .line 199
    .line 200
    iput v3, v0, Lf5/l;->f:I

    .line 201
    .line 202
    invoke-virtual {p1, v7, v0}, Lf5/i;->f(ZLgi/c;)Ljava/lang/Object;

    .line 203
    .line 204
    .line 205
    move-result-object p1
    :try_end_5
    .catch Landroid/database/SQLException; {:try_start_5 .. :try_end_5} :catch_1

    .line 206
    if-ne p1, v1, :cond_e

    .line 207
    .line 208
    :goto_5
    return-object v1

    .line 209
    :goto_6
    move-object p1, v9

    .line 210
    goto :goto_7

    .line 211
    :catch_1
    move-exception p2

    .line 212
    goto :goto_6

    .line 213
    :goto_7
    if-eqz p1, :cond_f

    .line 214
    .line 215
    invoke-static {p1, p2}, LL0/a;->g(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    .line 216
    .line 217
    .line 218
    :cond_e
    :goto_8
    throw p0

    .line 219
    :cond_f
    throw p2
.end method
