.class public final LSh/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lzh/k;
.implements LAh/b;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lzh/k<",
        "TT;>;",
        "LAh/b;"
    }
.end annotation


# instance fields
.field public final a:Lzh/k;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lzh/k<",
            "-TT;>;"
        }
    .end annotation
.end field

.field public b:LAh/b;

.field public c:Z

.field public d:LRh/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LRh/a<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public volatile e:Z


# direct methods
.method public constructor <init>(Lzh/k;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzh/k<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LSh/c;->a:Lzh/k;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(LAh/b;)V
    .locals 1

    .line 1
    iget-object v0, p0, LSh/c;->b:LAh/b;

    .line 2
    .line 3
    invoke-static {v0, p1}, LEh/b;->p(LAh/b;LAh/b;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iput-object p1, p0, LSh/c;->b:LAh/b;

    .line 10
    .line 11
    iget-object p1, p0, LSh/c;->a:Lzh/k;

    .line 12
    .line 13
    invoke-interface {p1, p0}, Lzh/k;->a(LAh/b;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public final b()V
    .locals 2

    .line 1
    iget-boolean v0, p0, LSh/c;->e:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    monitor-enter p0

    .line 7
    :try_start_0
    iget-boolean v0, p0, LSh/c;->e:Z

    .line 8
    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    monitor-exit p0

    .line 12
    return-void

    .line 13
    :catchall_0
    move-exception v0

    .line 14
    goto :goto_0

    .line 15
    :cond_1
    iget-boolean v0, p0, LSh/c;->c:Z

    .line 16
    .line 17
    if-eqz v0, :cond_3

    .line 18
    .line 19
    iget-object v0, p0, LSh/c;->d:LRh/a;

    .line 20
    .line 21
    if-nez v0, :cond_2

    .line 22
    .line 23
    new-instance v0, LRh/a;

    .line 24
    .line 25
    invoke-direct {v0}, LRh/a;-><init>()V

    .line 26
    .line 27
    .line 28
    iput-object v0, p0, LSh/c;->d:LRh/a;

    .line 29
    .line 30
    :cond_2
    sget-object v1, LRh/g;->COMPLETE:LRh/g;

    .line 31
    .line 32
    invoke-virtual {v0, v1}, LRh/a;->a(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    monitor-exit p0

    .line 36
    return-void

    .line 37
    :cond_3
    const/4 v0, 0x1

    .line 38
    iput-boolean v0, p0, LSh/c;->e:Z

    .line 39
    .line 40
    iput-boolean v0, p0, LSh/c;->c:Z

    .line 41
    .line 42
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 43
    iget-object p0, p0, LSh/c;->a:Lzh/k;

    .line 44
    .line 45
    invoke-interface {p0}, Lzh/k;->b()V

    .line 46
    .line 47
    .line 48
    return-void

    .line 49
    :goto_0
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 50
    throw v0
.end method

.method public final c(Ljava/lang/Object;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, LSh/c;->e:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    if-nez p1, :cond_1

    .line 7
    .line 8
    iget-object p1, p0, LSh/c;->b:LAh/b;

    .line 9
    .line 10
    invoke-interface {p1}, LAh/b;->dispose()V

    .line 11
    .line 12
    .line 13
    const-string p1, "onNext called with a null value."

    .line 14
    .line 15
    invoke-static {p1}, LRh/f;->a(Ljava/lang/String;)Ljava/lang/NullPointerException;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {p0, p1}, LSh/c;->onError(Ljava/lang/Throwable;)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_1
    monitor-enter p0

    .line 24
    :try_start_0
    iget-boolean v0, p0, LSh/c;->e:Z

    .line 25
    .line 26
    if-eqz v0, :cond_2

    .line 27
    .line 28
    monitor-exit p0

    .line 29
    return-void

    .line 30
    :catchall_0
    move-exception p1

    .line 31
    goto :goto_5

    .line 32
    :cond_2
    iget-boolean v0, p0, LSh/c;->c:Z

    .line 33
    .line 34
    if-eqz v0, :cond_4

    .line 35
    .line 36
    iget-object v0, p0, LSh/c;->d:LRh/a;

    .line 37
    .line 38
    if-nez v0, :cond_3

    .line 39
    .line 40
    new-instance v0, LRh/a;

    .line 41
    .line 42
    invoke-direct {v0}, LRh/a;-><init>()V

    .line 43
    .line 44
    .line 45
    iput-object v0, p0, LSh/c;->d:LRh/a;

    .line 46
    .line 47
    :cond_3
    invoke-virtual {v0, p1}, LRh/a;->a(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    monitor-exit p0

    .line 51
    return-void

    .line 52
    :cond_4
    const/4 v0, 0x1

    .line 53
    iput-boolean v0, p0, LSh/c;->c:Z

    .line 54
    .line 55
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 56
    iget-object v0, p0, LSh/c;->a:Lzh/k;

    .line 57
    .line 58
    invoke-interface {v0, p1}, Lzh/k;->c(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    :cond_5
    monitor-enter p0

    .line 62
    :try_start_1
    iget-object p1, p0, LSh/c;->d:LRh/a;

    .line 63
    .line 64
    const/4 v0, 0x0

    .line 65
    if-nez p1, :cond_6

    .line 66
    .line 67
    iput-boolean v0, p0, LSh/c;->c:Z

    .line 68
    .line 69
    monitor-exit p0

    .line 70
    return-void

    .line 71
    :catchall_1
    move-exception p1

    .line 72
    goto :goto_4

    .line 73
    :cond_6
    const/4 v1, 0x0

    .line 74
    iput-object v1, p0, LSh/c;->d:LRh/a;

    .line 75
    .line 76
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 77
    iget-object v2, p0, LSh/c;->a:Lzh/k;

    .line 78
    .line 79
    iget-object p1, p1, LRh/a;->a:[Ljava/lang/Object;

    .line 80
    .line 81
    :goto_0
    if-eqz p1, :cond_5

    .line 82
    .line 83
    move v3, v0

    .line 84
    :goto_1
    const/4 v4, 0x4

    .line 85
    if-ge v3, v4, :cond_b

    .line 86
    .line 87
    aget-object v5, p1, v3

    .line 88
    .line 89
    if-nez v5, :cond_7

    .line 90
    .line 91
    goto :goto_3

    .line 92
    :cond_7
    sget-object v4, LRh/g;->COMPLETE:LRh/g;

    .line 93
    .line 94
    if-ne v5, v4, :cond_8

    .line 95
    .line 96
    invoke-interface {v2}, Lzh/k;->b()V

    .line 97
    .line 98
    .line 99
    return-void

    .line 100
    :cond_8
    instance-of v4, v5, LRh/g$b;

    .line 101
    .line 102
    if-eqz v4, :cond_9

    .line 103
    .line 104
    check-cast v5, LRh/g$b;

    .line 105
    .line 106
    iget-object p0, v5, LRh/g$b;->a:Ljava/lang/Throwable;

    .line 107
    .line 108
    invoke-interface {v2, p0}, Lzh/k;->onError(Ljava/lang/Throwable;)V

    .line 109
    .line 110
    .line 111
    return-void

    .line 112
    :cond_9
    instance-of v4, v5, LRh/g$a;

    .line 113
    .line 114
    if-eqz v4, :cond_a

    .line 115
    .line 116
    invoke-interface {v2, v1}, Lzh/k;->a(LAh/b;)V

    .line 117
    .line 118
    .line 119
    goto :goto_2

    .line 120
    :cond_a
    invoke-interface {v2, v5}, Lzh/k;->c(Ljava/lang/Object;)V

    .line 121
    .line 122
    .line 123
    :goto_2
    add-int/lit8 v3, v3, 0x1

    .line 124
    .line 125
    goto :goto_1

    .line 126
    :cond_b
    :goto_3
    aget-object p1, p1, v4

    .line 127
    .line 128
    check-cast p1, [Ljava/lang/Object;

    .line 129
    .line 130
    goto :goto_0

    .line 131
    :goto_4
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 132
    throw p1

    .line 133
    :goto_5
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 134
    throw p1
.end method

.method public final dispose()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, LSh/c;->e:Z

    .line 3
    .line 4
    iget-object p0, p0, LSh/c;->b:LAh/b;

    .line 5
    .line 6
    invoke-interface {p0}, LAh/b;->dispose()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final e()Z
    .locals 0

    .line 1
    iget-object p0, p0, LSh/c;->b:LAh/b;

    .line 2
    .line 3
    invoke-interface {p0}, LAh/b;->e()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 3

    .line 1
    iget-boolean v0, p0, LSh/c;->e:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {p1}, LVh/a;->a(Ljava/lang/Throwable;)V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    monitor-enter p0

    .line 10
    :try_start_0
    iget-boolean v0, p0, LSh/c;->e:Z

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    goto :goto_1

    .line 16
    :cond_1
    iget-boolean v0, p0, LSh/c;->c:Z

    .line 17
    .line 18
    const/4 v2, 0x0

    .line 19
    if-eqz v0, :cond_3

    .line 20
    .line 21
    iput-boolean v1, p0, LSh/c;->e:Z

    .line 22
    .line 23
    iget-object v0, p0, LSh/c;->d:LRh/a;

    .line 24
    .line 25
    if-nez v0, :cond_2

    .line 26
    .line 27
    new-instance v0, LRh/a;

    .line 28
    .line 29
    invoke-direct {v0}, LRh/a;-><init>()V

    .line 30
    .line 31
    .line 32
    iput-object v0, p0, LSh/c;->d:LRh/a;

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :catchall_0
    move-exception p1

    .line 36
    goto :goto_2

    .line 37
    :cond_2
    :goto_0
    new-instance v1, LRh/g$b;

    .line 38
    .line 39
    invoke-direct {v1, p1}, LRh/g$b;-><init>(Ljava/lang/Throwable;)V

    .line 40
    .line 41
    .line 42
    iget-object p1, v0, LRh/a;->a:[Ljava/lang/Object;

    .line 43
    .line 44
    aput-object v1, p1, v2

    .line 45
    .line 46
    monitor-exit p0

    .line 47
    return-void

    .line 48
    :cond_3
    iput-boolean v1, p0, LSh/c;->e:Z

    .line 49
    .line 50
    iput-boolean v1, p0, LSh/c;->c:Z

    .line 51
    .line 52
    move v1, v2

    .line 53
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 54
    if-eqz v1, :cond_4

    .line 55
    .line 56
    invoke-static {p1}, LVh/a;->a(Ljava/lang/Throwable;)V

    .line 57
    .line 58
    .line 59
    return-void

    .line 60
    :cond_4
    iget-object p0, p0, LSh/c;->a:Lzh/k;

    .line 61
    .line 62
    invoke-interface {p0, p1}, Lzh/k;->onError(Ljava/lang/Throwable;)V

    .line 63
    .line 64
    .line 65
    return-void

    .line 66
    :goto_2
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 67
    throw p1
.end method
