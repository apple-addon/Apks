.class public final LH0/c;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LH0/c$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<A:",
        "LH0/c$a;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field public final a:Ljava/lang/Object;

.field public b:Ljava/lang/Throwable;

.field public final c:LH0/a;

.field public d:LF/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF/H<",
            "TA;>;"
        }
    .end annotation
.end field

.field public e:LF/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF/H<",
            "TA;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/lang/Object;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LH0/c;->a:Ljava/lang/Object;

    .line 10
    .line 11
    new-instance v0, LH0/a;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, LH0/c;->c:LH0/a;

    .line 18
    .line 19
    new-instance v0, LF/H;

    .line 20
    .line 21
    const/4 v1, 0x0

    .line 22
    invoke-direct {v0, v1}, LF/H;-><init>(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    iput-object v0, p0, LH0/c;->d:LF/H;

    .line 26
    .line 27
    new-instance v0, LF/H;

    .line 28
    .line 29
    invoke-direct {v0, v1}, LF/H;-><init>(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    iput-object v0, p0, LH0/c;->e:LF/H;

    .line 33
    .line 34
    return-void
.end method


# virtual methods
.method public final a(LH0/c$a;Loi/a;)Lz0/f;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TA;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;)",
            "Lz0/f;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    new-instance v1, Lkotlin/jvm/internal/D;

    .line 3
    .line 4
    invoke-direct {v1}, Lkotlin/jvm/internal/D;-><init>()V

    .line 5
    .line 6
    .line 7
    const/4 v2, -0x1

    .line 8
    iput v2, v1, Lkotlin/jvm/internal/D;->a:I

    .line 9
    .line 10
    iget-object v2, p0, LH0/c;->a:Ljava/lang/Object;

    .line 11
    .line 12
    monitor-enter v2

    .line 13
    :try_start_0
    iget-object v3, p0, LH0/c;->b:Ljava/lang/Throwable;

    .line 14
    .line 15
    if-eqz v3, :cond_0

    .line 16
    .line 17
    invoke-virtual {p1, v3}, LH0/c$a;->b(Ljava/lang/Throwable;)V

    .line 18
    .line 19
    .line 20
    sget-object p0, Lz0/f$a;->a:LA6/f;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    .line 22
    monitor-exit v2

    .line 23
    return-object p0

    .line 24
    :catchall_0
    move-exception p0

    .line 25
    goto/16 :goto_5

    .line 26
    .line 27
    :cond_0
    :try_start_1
    iget-object v3, p0, LH0/c;->c:LH0/a;

    .line 28
    .line 29
    :cond_1
    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 30
    .line 31
    .line 32
    move-result v4

    .line 33
    add-int/lit8 v5, v4, 0x1

    .line 34
    .line 35
    invoke-virtual {v3, v4, v5}, Ljava/util/concurrent/atomic/AtomicInteger;->compareAndSet(II)Z

    .line 36
    .line 37
    .line 38
    move-result v4

    .line 39
    if-eqz v4, :cond_1

    .line 40
    .line 41
    const v3, 0x7ffffff

    .line 42
    .line 43
    .line 44
    and-int/2addr v3, v5

    .line 45
    const/4 v4, 0x0

    .line 46
    if-ne v3, v0, :cond_2

    .line 47
    .line 48
    move v3, v0

    .line 49
    goto :goto_0

    .line 50
    :cond_2
    move v3, v4

    .line 51
    :goto_0
    ushr-int/lit8 v5, v5, 0x1b

    .line 52
    .line 53
    and-int/lit8 v5, v5, 0xf

    .line 54
    .line 55
    iput v5, v1, Lkotlin/jvm/internal/D;->a:I

    .line 56
    .line 57
    iget-object v5, p0, LH0/c;->d:LF/H;

    .line 58
    .line 59
    invoke-virtual {v5, p1}, LF/H;->g(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 60
    .line 61
    .line 62
    monitor-exit v2

    .line 63
    if-eqz v3, :cond_6

    .line 64
    .line 65
    if-eqz p2, :cond_6

    .line 66
    .line 67
    :try_start_2
    invoke-interface {p2}, Loi/a;->invoke()Ljava/lang/Object;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 68
    .line 69
    .line 70
    goto :goto_4

    .line 71
    :catchall_1
    move-exception p2

    .line 72
    iget-object v2, p0, LH0/c;->a:Ljava/lang/Object;

    .line 73
    .line 74
    monitor-enter v2

    .line 75
    :try_start_3
    iget-object v3, p0, LH0/c;->b:Ljava/lang/Throwable;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 76
    .line 77
    if-eqz v3, :cond_3

    .line 78
    .line 79
    :goto_1
    monitor-exit v2

    .line 80
    goto :goto_4

    .line 81
    :cond_3
    :try_start_4
    iput-object p2, p0, LH0/c;->b:Ljava/lang/Throwable;

    .line 82
    .line 83
    iget-object v3, p0, LH0/c;->d:LF/H;

    .line 84
    .line 85
    iget-object v5, v3, LF/P;->a:[Ljava/lang/Object;

    .line 86
    .line 87
    iget v3, v3, LF/P;->b:I

    .line 88
    .line 89
    :goto_2
    if-ge v4, v3, :cond_4

    .line 90
    .line 91
    aget-object v6, v5, v4

    .line 92
    .line 93
    check-cast v6, LH0/c$a;

    .line 94
    .line 95
    invoke-virtual {v6, p2}, LH0/c$a;->b(Ljava/lang/Throwable;)V

    .line 96
    .line 97
    .line 98
    add-int/2addr v4, v0

    .line 99
    goto :goto_2

    .line 100
    :catchall_2
    move-exception p0

    .line 101
    goto :goto_3

    .line 102
    :cond_4
    iget-object p2, p0, LH0/c;->d:LF/H;

    .line 103
    .line 104
    invoke-virtual {p2}, LF/H;->j()V

    .line 105
    .line 106
    .line 107
    iget-object p2, p0, LH0/c;->c:LH0/a;

    .line 108
    .line 109
    :cond_5
    invoke-virtual {p2}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 110
    .line 111
    .line 112
    move-result v3

    .line 113
    ushr-int/lit8 v4, v3, 0x1b

    .line 114
    .line 115
    and-int/lit8 v4, v4, 0xf

    .line 116
    .line 117
    add-int/2addr v4, v0

    .line 118
    and-int/lit8 v4, v4, 0xf

    .line 119
    .line 120
    shl-int/lit8 v4, v4, 0x1b

    .line 121
    .line 122
    invoke-virtual {p2, v3, v4}, Ljava/util/concurrent/atomic/AtomicInteger;->compareAndSet(II)Z

    .line 123
    .line 124
    .line 125
    move-result v3

    .line 126
    if-eqz v3, :cond_5

    .line 127
    .line 128
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 129
    .line 130
    goto :goto_1

    .line 131
    :goto_3
    monitor-exit v2

    .line 132
    throw p0

    .line 133
    :cond_6
    :goto_4
    new-instance p2, Lm2/f;

    .line 134
    .line 135
    new-instance v0, LH0/b;

    .line 136
    .line 137
    invoke-direct {v0, p1, p0, v1}, LH0/b;-><init>(LH0/c$a;LH0/c;Lkotlin/jvm/internal/D;)V

    .line 138
    .line 139
    .line 140
    invoke-direct {p2, v0}, Lm2/f;-><init>(LH0/b;)V

    .line 141
    .line 142
    .line 143
    return-object p2

    .line 144
    :goto_5
    monitor-exit v2

    .line 145
    throw p0
.end method

.method public final b(Loi/l;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/l<",
            "-TA;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LH0/c;->a:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, LH0/c;->d:LF/H;

    .line 5
    .line 6
    iget-object v2, p0, LH0/c;->e:LF/H;

    .line 7
    .line 8
    iput-object v2, p0, LH0/c;->d:LF/H;

    .line 9
    .line 10
    iput-object v1, p0, LH0/c;->e:LF/H;

    .line 11
    .line 12
    iget-object p0, p0, LH0/c;->c:LH0/a;

    .line 13
    .line 14
    :cond_0
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    ushr-int/lit8 v3, v2, 0x1b

    .line 19
    .line 20
    and-int/lit8 v3, v3, 0xf

    .line 21
    .line 22
    add-int/lit8 v3, v3, 0x1

    .line 23
    .line 24
    and-int/lit8 v3, v3, 0xf

    .line 25
    .line 26
    shl-int/lit8 v3, v3, 0x1b

    .line 27
    .line 28
    invoke-virtual {p0, v2, v3}, Ljava/util/concurrent/atomic/AtomicInteger;->compareAndSet(II)Z

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    if-eqz v2, :cond_0

    .line 33
    .line 34
    iget p0, v1, LF/P;->b:I

    .line 35
    .line 36
    const/4 v2, 0x0

    .line 37
    :goto_0
    if-ge v2, p0, :cond_1

    .line 38
    .line 39
    invoke-virtual {v1, v2}, LF/P;->b(I)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    invoke-interface {p1, v3}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    add-int/lit8 v2, v2, 0x1

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :catchall_0
    move-exception p0

    .line 50
    goto :goto_1

    .line 51
    :cond_1
    invoke-virtual {v1}, LF/H;->j()V

    .line 52
    .line 53
    .line 54
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 55
    .line 56
    monitor-exit v0

    .line 57
    return-void

    .line 58
    :goto_1
    monitor-exit v0

    .line 59
    throw p0
.end method
