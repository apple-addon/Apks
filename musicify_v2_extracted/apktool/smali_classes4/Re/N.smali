.class public final LRe/N;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:J

.field public final synthetic c:LRe/w;


# direct methods
.method public constructor <init>(LRe/w;Ljava/lang/String;J)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LRe/N;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-wide p3, p0, LRe/N;->b:J

    .line 7
    .line 8
    iput-object p1, p0, LRe/N;->c:LRe/w;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 10

    .line 1
    iget-object v0, p0, LRe/N;->c:LRe/w;

    .line 2
    .line 3
    invoke-virtual {v0}, LRe/O;->g()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, LRe/N;->a:Ljava/lang/String;

    .line 7
    .line 8
    invoke-static {v1}, Lne/m;->e(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v2, v0, LRe/w;->c:LF/a;

    .line 12
    .line 13
    invoke-virtual {v2, v1}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    check-cast v3, Ljava/lang/Integer;

    .line 18
    .line 19
    if-eqz v3, :cond_4

    .line 20
    .line 21
    invoke-virtual {v0}, LRe/O;->i()LRe/F2;

    .line 22
    .line 23
    .line 24
    move-result-object v4

    .line 25
    const/4 v5, 0x0

    .line 26
    invoke-virtual {v4, v5}, LRe/F2;->p(Z)LRe/D2;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 31
    .line 32
    .line 33
    move-result v3

    .line 34
    add-int/lit8 v3, v3, -0x1

    .line 35
    .line 36
    if-nez v3, :cond_3

    .line 37
    .line 38
    invoke-virtual {v2, v1}, LF/b0;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    iget-object v3, v0, LRe/w;->b:LF/a;

    .line 42
    .line 43
    invoke-virtual {v3, v1}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v5

    .line 47
    check-cast v5, Ljava/lang/Long;

    .line 48
    .line 49
    iget-wide v6, p0, LRe/N;->b:J

    .line 50
    .line 51
    if-nez v5, :cond_0

    .line 52
    .line 53
    invoke-virtual {v0}, LRe/u1;->j()LRe/m0;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    const-string v1, "First ad unit exposure time was never set"

    .line 58
    .line 59
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 60
    .line 61
    invoke-virtual {p0, v1}, LRe/o0;->b(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_0
    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    .line 66
    .line 67
    .line 68
    move-result-wide v8

    .line 69
    sub-long v8, v6, v8

    .line 70
    .line 71
    invoke-virtual {v3, v1}, LF/b0;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    invoke-virtual {v0, v1, v8, v9, v4}, LRe/w;->p(Ljava/lang/String;JLRe/D2;)V

    .line 75
    .line 76
    .line 77
    :goto_0
    invoke-virtual {v2}, LF/b0;->isEmpty()Z

    .line 78
    .line 79
    .line 80
    move-result p0

    .line 81
    if-eqz p0, :cond_2

    .line 82
    .line 83
    iget-wide v1, v0, LRe/w;->d:J

    .line 84
    .line 85
    const-wide/16 v8, 0x0

    .line 86
    .line 87
    cmp-long p0, v1, v8

    .line 88
    .line 89
    if-nez p0, :cond_1

    .line 90
    .line 91
    invoke-virtual {v0}, LRe/u1;->j()LRe/m0;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    const-string v0, "First ad exposure time was never set"

    .line 96
    .line 97
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 98
    .line 99
    invoke-virtual {p0, v0}, LRe/o0;->b(Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    return-void

    .line 103
    :cond_1
    sub-long/2addr v6, v1

    .line 104
    invoke-virtual {v0, v6, v7, v4}, LRe/w;->n(JLRe/D2;)V

    .line 105
    .line 106
    .line 107
    iput-wide v8, v0, LRe/w;->d:J

    .line 108
    .line 109
    :cond_2
    return-void

    .line 110
    :cond_3
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 111
    .line 112
    .line 113
    move-result-object p0

    .line 114
    invoke-virtual {v2, v1, p0}, LF/b0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    return-void

    .line 118
    :cond_4
    invoke-virtual {v0}, LRe/u1;->j()LRe/m0;

    .line 119
    .line 120
    .line 121
    move-result-object p0

    .line 122
    const-string v0, "Call to endAdUnitExposure for unknown ad unit id"

    .line 123
    .line 124
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 125
    .line 126
    invoke-virtual {p0, v1, v0}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    return-void
.end method
