.class public final LIh/i$a;
.super LIh/i$c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LIh/i;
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
        "LIh/i$c<",
        "TT;>;"
    }
.end annotation


# static fields
.field private static final serialVersionUID:J = 0x23e7f25903d0c345L


# instance fields
.field public final d:LTh/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LTh/a<",
            "-TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LTh/a;[Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LTh/a<",
            "-TT;>;[TT;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p2}, LIh/i$c;-><init>([Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LIh/i$a;->d:LTh/a;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 5

    .line 1
    iget-object v0, p0, LIh/i$c;->a:[Ljava/lang/Object;

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    iget-object v2, p0, LIh/i$a;->d:LTh/a;

    .line 5
    .line 6
    iget v3, p0, LIh/i$c;->b:I

    .line 7
    .line 8
    :goto_0
    if-eq v3, v1, :cond_2

    .line 9
    .line 10
    iget-boolean v4, p0, LIh/i$c;->c:Z

    .line 11
    .line 12
    if-eqz v4, :cond_0

    .line 13
    .line 14
    goto :goto_1

    .line 15
    :cond_0
    aget-object v4, v0, v3

    .line 16
    .line 17
    if-nez v4, :cond_1

    .line 18
    .line 19
    new-instance p0, Ljava/lang/NullPointerException;

    .line 20
    .line 21
    const-string v0, "The element at index "

    .line 22
    .line 23
    const-string v1, " is null"

    .line 24
    .line 25
    invoke-static {v3, v0, v1}, LJ3/q;->d(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-direct {p0, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    invoke-interface {v2, p0}, Lzk/b;->onError(Ljava/lang/Throwable;)V

    .line 33
    .line 34
    .line 35
    return-void

    .line 36
    :cond_1
    invoke-interface {v2, v4}, LTh/a;->f(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    add-int/lit8 v3, v3, 0x1

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_2
    iget-boolean p0, p0, LIh/i$c;->c:Z

    .line 43
    .line 44
    if-eqz p0, :cond_3

    .line 45
    .line 46
    :goto_1
    return-void

    .line 47
    :cond_3
    invoke-interface {v2}, Lzk/b;->b()V

    .line 48
    .line 49
    .line 50
    return-void
.end method

.method public final b(J)V
    .locals 10

    .line 1
    iget-object v0, p0, LIh/i$c;->a:[Ljava/lang/Object;

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    iget v2, p0, LIh/i$c;->b:I

    .line 5
    .line 6
    iget-object v3, p0, LIh/i$a;->d:LTh/a;

    .line 7
    .line 8
    const-wide/16 v4, 0x0

    .line 9
    .line 10
    :cond_0
    move-wide v6, v4

    .line 11
    :cond_1
    :goto_0
    cmp-long v8, v6, p1

    .line 12
    .line 13
    if-eqz v8, :cond_5

    .line 14
    .line 15
    if-eq v2, v1, :cond_5

    .line 16
    .line 17
    iget-boolean v8, p0, LIh/i$c;->c:Z

    .line 18
    .line 19
    if-eqz v8, :cond_2

    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_2
    aget-object v8, v0, v2

    .line 23
    .line 24
    if-nez v8, :cond_3

    .line 25
    .line 26
    new-instance p0, Ljava/lang/NullPointerException;

    .line 27
    .line 28
    const-string p1, "The element at index "

    .line 29
    .line 30
    const-string p2, " is null"

    .line 31
    .line 32
    invoke-static {v2, p1, p2}, LJ3/q;->d(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    invoke-interface {v3, p0}, Lzk/b;->onError(Ljava/lang/Throwable;)V

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :cond_3
    invoke-interface {v3, v8}, LTh/a;->f(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v8

    .line 47
    if-eqz v8, :cond_4

    .line 48
    .line 49
    const-wide/16 v8, 0x1

    .line 50
    .line 51
    add-long/2addr v6, v8

    .line 52
    :cond_4
    add-int/lit8 v2, v2, 0x1

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_5
    if-ne v2, v1, :cond_6

    .line 56
    .line 57
    iget-boolean p0, p0, LIh/i$c;->c:Z

    .line 58
    .line 59
    if-nez p0, :cond_7

    .line 60
    .line 61
    invoke-interface {v3}, Lzk/b;->b()V

    .line 62
    .line 63
    .line 64
    return-void

    .line 65
    :cond_6
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 66
    .line 67
    .line 68
    move-result-wide p1

    .line 69
    cmp-long v8, v6, p1

    .line 70
    .line 71
    if-nez v8, :cond_1

    .line 72
    .line 73
    iput v2, p0, LIh/i$c;->b:I

    .line 74
    .line 75
    neg-long p1, v6

    .line 76
    invoke-virtual {p0, p1, p2}, Ljava/util/concurrent/atomic/AtomicLong;->addAndGet(J)J

    .line 77
    .line 78
    .line 79
    move-result-wide p1

    .line 80
    cmp-long v6, p1, v4

    .line 81
    .line 82
    if-nez v6, :cond_0

    .line 83
    .line 84
    :cond_7
    :goto_1
    return-void
.end method
