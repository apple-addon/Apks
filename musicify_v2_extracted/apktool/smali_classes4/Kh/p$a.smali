.class public final LKh/p$a;
.super LHh/b;
.source "MusicApp"

# interfaces
.implements Lzh/k;
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LKh/p;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "LHh/b<",
        "TT;>;",
        "Lzh/k<",
        "TT;>;",
        "Ljava/lang/Runnable;"
    }
.end annotation


# static fields
.field private static final serialVersionUID:J = 0x5b45d4a143741ca0L


# instance fields
.field public final a:Lzh/k;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lzh/k<",
            "-TT;>;"
        }
    .end annotation
.end field

.field public final b:Lzh/l$b;

.field public final c:I

.field public d:LTh/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LTh/g<",
            "TT;>;"
        }
    .end annotation
.end field

.field public e:LAh/b;

.field public f:Ljava/lang/Throwable;

.field public volatile g:Z

.field public volatile h:Z

.field public j:I

.field public k:Z


# direct methods
.method public constructor <init>(Lzh/k;Lzh/l$b;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LKh/p$a;->a:Lzh/k;

    .line 5
    .line 6
    iput-object p2, p0, LKh/p$a;->b:Lzh/l$b;

    .line 7
    .line 8
    iput p3, p0, LKh/p$a;->c:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a(LAh/b;)V
    .locals 2

    .line 1
    iget-object v0, p0, LKh/p$a;->e:LAh/b;

    .line 2
    .line 3
    invoke-static {v0, p1}, LEh/b;->p(LAh/b;LAh/b;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_2

    .line 8
    .line 9
    iput-object p1, p0, LKh/p$a;->e:LAh/b;

    .line 10
    .line 11
    instance-of v0, p1, LTh/b;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    check-cast p1, LTh/b;

    .line 16
    .line 17
    const/4 v0, 0x7

    .line 18
    invoke-interface {p1, v0}, LTh/c;->g(I)I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    const/4 v1, 0x1

    .line 23
    if-ne v0, v1, :cond_0

    .line 24
    .line 25
    iput v0, p0, LKh/p$a;->j:I

    .line 26
    .line 27
    iput-object p1, p0, LKh/p$a;->d:LTh/g;

    .line 28
    .line 29
    iput-boolean v1, p0, LKh/p$a;->g:Z

    .line 30
    .line 31
    iget-object p1, p0, LKh/p$a;->a:Lzh/k;

    .line 32
    .line 33
    invoke-interface {p1, p0}, Lzh/k;->a(LAh/b;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    if-nez p1, :cond_2

    .line 41
    .line 42
    iget-object p1, p0, LKh/p$a;->b:Lzh/l$b;

    .line 43
    .line 44
    invoke-virtual {p1, p0}, Lzh/l$b;->b(Ljava/lang/Runnable;)LAh/b;

    .line 45
    .line 46
    .line 47
    return-void

    .line 48
    :cond_0
    const/4 v1, 0x2

    .line 49
    if-ne v0, v1, :cond_1

    .line 50
    .line 51
    iput v0, p0, LKh/p$a;->j:I

    .line 52
    .line 53
    iput-object p1, p0, LKh/p$a;->d:LTh/g;

    .line 54
    .line 55
    iget-object p1, p0, LKh/p$a;->a:Lzh/k;

    .line 56
    .line 57
    invoke-interface {p1, p0}, Lzh/k;->a(LAh/b;)V

    .line 58
    .line 59
    .line 60
    return-void

    .line 61
    :cond_1
    new-instance p1, LTh/i;

    .line 62
    .line 63
    iget v0, p0, LKh/p$a;->c:I

    .line 64
    .line 65
    invoke-direct {p1, v0}, LTh/i;-><init>(I)V

    .line 66
    .line 67
    .line 68
    iput-object p1, p0, LKh/p$a;->d:LTh/g;

    .line 69
    .line 70
    iget-object p1, p0, LKh/p$a;->a:Lzh/k;

    .line 71
    .line 72
    invoke-interface {p1, p0}, Lzh/k;->a(LAh/b;)V

    .line 73
    .line 74
    .line 75
    :cond_2
    return-void
.end method

.method public final b()V
    .locals 1

    .line 1
    iget-boolean v0, p0, LKh/p$a;->g:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, LKh/p$a;->g:Z

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_1

    .line 14
    .line 15
    iget-object v0, p0, LKh/p$a;->b:Lzh/l$b;

    .line 16
    .line 17
    invoke-virtual {v0, p0}, Lzh/l$b;->b(Ljava/lang/Runnable;)LAh/b;

    .line 18
    .line 19
    .line 20
    :cond_1
    :goto_0
    return-void
.end method

.method public final c(Ljava/lang/Object;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, LKh/p$a;->g:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget v0, p0, LKh/p$a;->j:I

    .line 7
    .line 8
    const/4 v1, 0x2

    .line 9
    if-eq v0, v1, :cond_1

    .line 10
    .line 11
    iget-object v0, p0, LKh/p$a;->d:LTh/g;

    .line 12
    .line 13
    invoke-interface {v0, p1}, LTh/g;->offer(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    :cond_1
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    if-nez p1, :cond_2

    .line 21
    .line 22
    iget-object p1, p0, LKh/p$a;->b:Lzh/l$b;

    .line 23
    .line 24
    invoke-virtual {p1, p0}, Lzh/l$b;->b(Ljava/lang/Runnable;)LAh/b;

    .line 25
    .line 26
    .line 27
    :cond_2
    :goto_0
    return-void
.end method

.method public final clear()V
    .locals 0

    .line 1
    iget-object p0, p0, LKh/p$a;->d:LTh/g;

    .line 2
    .line 3
    invoke-interface {p0}, LTh/g;->clear()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final d(ZZLzh/k;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ZZ",
            "Lzh/k<",
            "-TT;>;)Z"
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, LKh/p$a;->h:Z

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    iget-object p0, p0, LKh/p$a;->d:LTh/g;

    .line 7
    .line 8
    invoke-interface {p0}, LTh/g;->clear()V

    .line 9
    .line 10
    .line 11
    return v1

    .line 12
    :cond_0
    if-eqz p1, :cond_2

    .line 13
    .line 14
    iget-object p1, p0, LKh/p$a;->f:Ljava/lang/Throwable;

    .line 15
    .line 16
    if-eqz p1, :cond_1

    .line 17
    .line 18
    iput-boolean v1, p0, LKh/p$a;->h:Z

    .line 19
    .line 20
    iget-object p2, p0, LKh/p$a;->d:LTh/g;

    .line 21
    .line 22
    invoke-interface {p2}, LTh/g;->clear()V

    .line 23
    .line 24
    .line 25
    invoke-interface {p3, p1}, Lzh/k;->onError(Ljava/lang/Throwable;)V

    .line 26
    .line 27
    .line 28
    iget-object p0, p0, LKh/p$a;->b:Lzh/l$b;

    .line 29
    .line 30
    invoke-interface {p0}, LAh/b;->dispose()V

    .line 31
    .line 32
    .line 33
    return v1

    .line 34
    :cond_1
    if-eqz p2, :cond_2

    .line 35
    .line 36
    iput-boolean v1, p0, LKh/p$a;->h:Z

    .line 37
    .line 38
    invoke-interface {p3}, Lzh/k;->b()V

    .line 39
    .line 40
    .line 41
    iget-object p0, p0, LKh/p$a;->b:Lzh/l$b;

    .line 42
    .line 43
    invoke-interface {p0}, LAh/b;->dispose()V

    .line 44
    .line 45
    .line 46
    return v1

    .line 47
    :cond_2
    const/4 p0, 0x0

    .line 48
    return p0
.end method

.method public final dispose()V
    .locals 1

    .line 1
    iget-boolean v0, p0, LKh/p$a;->h:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, LKh/p$a;->h:Z

    .line 7
    .line 8
    iget-object v0, p0, LKh/p$a;->e:LAh/b;

    .line 9
    .line 10
    invoke-interface {v0}, LAh/b;->dispose()V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, LKh/p$a;->b:Lzh/l$b;

    .line 14
    .line 15
    invoke-interface {v0}, LAh/b;->dispose()V

    .line 16
    .line 17
    .line 18
    iget-boolean v0, p0, LKh/p$a;->k:Z

    .line 19
    .line 20
    if-nez v0, :cond_0

    .line 21
    .line 22
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-nez v0, :cond_0

    .line 27
    .line 28
    iget-object p0, p0, LKh/p$a;->d:LTh/g;

    .line 29
    .line 30
    invoke-interface {p0}, LTh/g;->clear()V

    .line 31
    .line 32
    .line 33
    :cond_0
    return-void
.end method

.method public final e()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LKh/p$a;->h:Z

    .line 2
    .line 3
    return p0
.end method

.method public final g(I)I
    .locals 0

    .line 1
    const/4 p1, 0x1

    .line 2
    iput-boolean p1, p0, LKh/p$a;->k:Z

    .line 3
    .line 4
    const/4 p0, 0x2

    .line 5
    return p0
.end method

.method public final isEmpty()Z
    .locals 0

    .line 1
    iget-object p0, p0, LKh/p$a;->d:LTh/g;

    .line 2
    .line 3
    invoke-interface {p0}, LTh/g;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-boolean v0, p0, LKh/p$a;->g:Z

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
    iput-object p1, p0, LKh/p$a;->f:Ljava/lang/Throwable;

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    iput-boolean p1, p0, LKh/p$a;->g:Z

    .line 13
    .line 14
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    if-nez p1, :cond_1

    .line 19
    .line 20
    iget-object p1, p0, LKh/p$a;->b:Lzh/l$b;

    .line 21
    .line 22
    invoke-virtual {p1, p0}, Lzh/l$b;->b(Ljava/lang/Runnable;)LAh/b;

    .line 23
    .line 24
    .line 25
    :cond_1
    return-void
.end method

.method public final poll()Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    iget-object p0, p0, LKh/p$a;->d:LTh/g;

    .line 2
    .line 3
    invoke-interface {p0}, LTh/g;->poll()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final run()V
    .locals 7

    .line 1
    iget-boolean v0, p0, LKh/p$a;->k:Z

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_5

    .line 5
    .line 6
    move v0, v1

    .line 7
    :cond_0
    iget-boolean v2, p0, LKh/p$a;->h:Z

    .line 8
    .line 9
    if-eqz v2, :cond_1

    .line 10
    .line 11
    goto/16 :goto_3

    .line 12
    .line 13
    :cond_1
    iget-boolean v2, p0, LKh/p$a;->g:Z

    .line 14
    .line 15
    iget-object v3, p0, LKh/p$a;->f:Ljava/lang/Throwable;

    .line 16
    .line 17
    if-eqz v2, :cond_2

    .line 18
    .line 19
    if-eqz v3, :cond_2

    .line 20
    .line 21
    iput-boolean v1, p0, LKh/p$a;->h:Z

    .line 22
    .line 23
    iget-object v0, p0, LKh/p$a;->a:Lzh/k;

    .line 24
    .line 25
    iget-object v1, p0, LKh/p$a;->f:Ljava/lang/Throwable;

    .line 26
    .line 27
    invoke-interface {v0, v1}, Lzh/k;->onError(Ljava/lang/Throwable;)V

    .line 28
    .line 29
    .line 30
    iget-object p0, p0, LKh/p$a;->b:Lzh/l$b;

    .line 31
    .line 32
    invoke-interface {p0}, LAh/b;->dispose()V

    .line 33
    .line 34
    .line 35
    return-void

    .line 36
    :cond_2
    iget-object v3, p0, LKh/p$a;->a:Lzh/k;

    .line 37
    .line 38
    const/4 v4, 0x0

    .line 39
    invoke-interface {v3, v4}, Lzh/k;->c(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    if-eqz v2, :cond_4

    .line 43
    .line 44
    iput-boolean v1, p0, LKh/p$a;->h:Z

    .line 45
    .line 46
    iget-object v0, p0, LKh/p$a;->f:Ljava/lang/Throwable;

    .line 47
    .line 48
    if-eqz v0, :cond_3

    .line 49
    .line 50
    iget-object v1, p0, LKh/p$a;->a:Lzh/k;

    .line 51
    .line 52
    invoke-interface {v1, v0}, Lzh/k;->onError(Ljava/lang/Throwable;)V

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_3
    iget-object v0, p0, LKh/p$a;->a:Lzh/k;

    .line 57
    .line 58
    invoke-interface {v0}, Lzh/k;->b()V

    .line 59
    .line 60
    .line 61
    :goto_0
    iget-object p0, p0, LKh/p$a;->b:Lzh/l$b;

    .line 62
    .line 63
    invoke-interface {p0}, LAh/b;->dispose()V

    .line 64
    .line 65
    .line 66
    return-void

    .line 67
    :cond_4
    neg-int v0, v0

    .line 68
    invoke-virtual {p0, v0}, Ljava/util/concurrent/atomic/AtomicInteger;->addAndGet(I)I

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    if-nez v0, :cond_0

    .line 73
    .line 74
    goto :goto_3

    .line 75
    :cond_5
    iget-object v0, p0, LKh/p$a;->d:LTh/g;

    .line 76
    .line 77
    iget-object v2, p0, LKh/p$a;->a:Lzh/k;

    .line 78
    .line 79
    move v3, v1

    .line 80
    :cond_6
    iget-boolean v4, p0, LKh/p$a;->g:Z

    .line 81
    .line 82
    invoke-interface {v0}, LTh/g;->isEmpty()Z

    .line 83
    .line 84
    .line 85
    move-result v5

    .line 86
    invoke-virtual {p0, v4, v5, v2}, LKh/p$a;->d(ZZLzh/k;)Z

    .line 87
    .line 88
    .line 89
    move-result v4

    .line 90
    if-eqz v4, :cond_7

    .line 91
    .line 92
    goto :goto_3

    .line 93
    :cond_7
    :goto_1
    iget-boolean v4, p0, LKh/p$a;->g:Z

    .line 94
    .line 95
    :try_start_0
    invoke-interface {v0}, LTh/g;->poll()Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 99
    if-nez v5, :cond_8

    .line 100
    .line 101
    move v6, v1

    .line 102
    goto :goto_2

    .line 103
    :cond_8
    const/4 v6, 0x0

    .line 104
    :goto_2
    invoke-virtual {p0, v4, v6, v2}, LKh/p$a;->d(ZZLzh/k;)Z

    .line 105
    .line 106
    .line 107
    move-result v4

    .line 108
    if-eqz v4, :cond_9

    .line 109
    .line 110
    goto :goto_3

    .line 111
    :cond_9
    if-eqz v6, :cond_a

    .line 112
    .line 113
    neg-int v3, v3

    .line 114
    invoke-virtual {p0, v3}, Ljava/util/concurrent/atomic/AtomicInteger;->addAndGet(I)I

    .line 115
    .line 116
    .line 117
    move-result v3

    .line 118
    if-nez v3, :cond_6

    .line 119
    .line 120
    goto :goto_3

    .line 121
    :cond_a
    invoke-interface {v2, v5}, Lzh/k;->c(Ljava/lang/Object;)V

    .line 122
    .line 123
    .line 124
    goto :goto_1

    .line 125
    :catchall_0
    move-exception v3

    .line 126
    invoke-static {v3}, LBh/b;->j(Ljava/lang/Throwable;)V

    .line 127
    .line 128
    .line 129
    iput-boolean v1, p0, LKh/p$a;->h:Z

    .line 130
    .line 131
    iget-object v1, p0, LKh/p$a;->e:LAh/b;

    .line 132
    .line 133
    invoke-interface {v1}, LAh/b;->dispose()V

    .line 134
    .line 135
    .line 136
    invoke-interface {v0}, LTh/g;->clear()V

    .line 137
    .line 138
    .line 139
    invoke-interface {v2, v3}, Lzh/k;->onError(Ljava/lang/Throwable;)V

    .line 140
    .line 141
    .line 142
    iget-object p0, p0, LKh/p$a;->b:Lzh/l$b;

    .line 143
    .line 144
    invoke-interface {p0}, LAh/b;->dispose()V

    .line 145
    .line 146
    .line 147
    :goto_3
    return-void
.end method
