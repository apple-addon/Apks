.class public final LM5/B$a;
.super LM5/E$a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LM5/B;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LM5/E$a<",
        "LM5/B$a;",
        "LM5/B;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>(Ljava/lang/Class;JLjava/util/concurrent/TimeUnit;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "+",
            "Landroidx/work/c;",
            ">;J",
            "Ljava/util/concurrent/TimeUnit;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "repeatIntervalTimeUnit"

    .line 2
    .line 3
    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1}, LM5/E$a;-><init>(Ljava/lang/Class;)V

    .line 7
    .line 8
    .line 9
    iget-object p0, p0, LM5/E$a;->b:LU5/z;

    .line 10
    .line 11
    invoke-virtual {p4, p2, p3}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    .line 12
    .line 13
    .line 14
    move-result-wide p1

    .line 15
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    const-wide/32 p3, 0xdbba0

    .line 19
    .line 20
    .line 21
    cmp-long v0, p1, p3

    .line 22
    .line 23
    if-gez v0, :cond_0

    .line 24
    .line 25
    invoke-static {}, LM5/r;->a()LM5/r;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    .line 31
    .line 32
    :cond_0
    if-gez v0, :cond_1

    .line 33
    .line 34
    move-wide v1, p3

    .line 35
    goto :goto_0

    .line 36
    :cond_1
    move-wide v1, p1

    .line 37
    :goto_0
    if-gez v0, :cond_2

    .line 38
    .line 39
    move-wide v3, p3

    .line 40
    goto :goto_1

    .line 41
    :cond_2
    move-wide v3, p1

    .line 42
    :goto_1
    cmp-long p1, v1, p3

    .line 43
    .line 44
    if-gez p1, :cond_3

    .line 45
    .line 46
    invoke-static {}, LM5/r;->a()LM5/r;

    .line 47
    .line 48
    .line 49
    move-result-object p2

    .line 50
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 51
    .line 52
    .line 53
    :cond_3
    if-gez p1, :cond_4

    .line 54
    .line 55
    goto :goto_2

    .line 56
    :cond_4
    move-wide p3, v1

    .line 57
    :goto_2
    iput-wide p3, p0, LU5/z;->h:J

    .line 58
    .line 59
    const-wide/32 p1, 0x493e0

    .line 60
    .line 61
    .line 62
    cmp-long p1, v3, p1

    .line 63
    .line 64
    if-gez p1, :cond_5

    .line 65
    .line 66
    invoke-static {}, LM5/r;->a()LM5/r;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 71
    .line 72
    .line 73
    :cond_5
    iget-wide p1, p0, LU5/z;->h:J

    .line 74
    .line 75
    cmp-long p1, v3, p1

    .line 76
    .line 77
    if-lez p1, :cond_6

    .line 78
    .line 79
    invoke-static {}, LM5/r;->a()LM5/r;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 84
    .line 85
    .line 86
    :cond_6
    const-wide/32 v5, 0x493e0

    .line 87
    .line 88
    .line 89
    iget-wide v7, p0, LU5/z;->h:J

    .line 90
    .line 91
    invoke-static/range {v3 .. v8}, Lui/j;->j(JJJ)J

    .line 92
    .line 93
    .line 94
    move-result-wide p1

    .line 95
    iput-wide p1, p0, LU5/z;->i:J

    .line 96
    .line 97
    return-void
.end method


# virtual methods
.method public final b()LM5/E;
    .locals 3

    .line 1
    iget-object v0, p0, LM5/E$a;->b:LU5/z;

    .line 2
    .line 3
    iget-boolean v1, v0, LU5/z;->q:Z

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    new-instance v1, LM5/B;

    .line 8
    .line 9
    iget-object v2, p0, LM5/E$a;->a:Ljava/util/UUID;

    .line 10
    .line 11
    iget-object p0, p0, LM5/E$a;->c:Ljava/util/Set;

    .line 12
    .line 13
    invoke-direct {v1, v2, v0, p0}, LM5/E;-><init>(Ljava/util/UUID;LU5/z;Ljava/util/Set;)V

    .line 14
    .line 15
    .line 16
    return-object v1

    .line 17
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 18
    .line 19
    const-string v0, "PeriodicWorkRequests cannot be expedited"

    .line 20
    .line 21
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    throw p0
.end method

.method public final c()LM5/E$a;
    .locals 0

    .line 1
    return-object p0
.end method
