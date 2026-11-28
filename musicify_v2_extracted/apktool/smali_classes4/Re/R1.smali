.class public final synthetic LRe/R1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public synthetic a:LRe/I1;


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget-object p0, p0, LRe/R1;->a:LRe/I1;

    .line 2
    .line 3
    invoke-virtual {p0}, LRe/O;->g()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LRe/u1;->d()LRe/x0;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iget-object v0, v0, LRe/x0;->W:LRe/w0;

    .line 11
    .line 12
    invoke-virtual {v0}, LRe/w0;->b()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    const-string v0, "Deferred Deep Link already retrieved. Not fetching again."

    .line 23
    .line 24
    iget-object p0, p0, LRe/m0;->y:LRe/o0;

    .line 25
    .line 26
    invoke-virtual {p0, v0}, LRe/o0;->b(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :cond_0
    invoke-virtual {p0}, LRe/u1;->d()LRe/x0;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    iget-object v0, v0, LRe/x0;->X:LRe/y0;

    .line 35
    .line 36
    invoke-virtual {v0}, LRe/y0;->a()J

    .line 37
    .line 38
    .line 39
    move-result-wide v0

    .line 40
    invoke-virtual {p0}, LRe/u1;->d()LRe/x0;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    const-wide/16 v3, 0x1

    .line 45
    .line 46
    add-long/2addr v3, v0

    .line 47
    iget-object v2, v2, LRe/x0;->X:LRe/y0;

    .line 48
    .line 49
    invoke-virtual {v2, v3, v4}, LRe/y0;->b(J)V

    .line 50
    .line 51
    .line 52
    const-wide/16 v2, 0x5

    .line 53
    .line 54
    cmp-long v0, v0, v2

    .line 55
    .line 56
    if-ltz v0, :cond_1

    .line 57
    .line 58
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    const-string v1, "Permanently failed to retrieve Deferred Deep Link. Reached maximum retries."

    .line 63
    .line 64
    iget-object v0, v0, LRe/m0;->j:LRe/o0;

    .line 65
    .line 66
    invoke-virtual {v0, v1}, LRe/o0;->b(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {p0}, LRe/u1;->d()LRe/x0;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    iget-object p0, p0, LRe/x0;->W:LRe/w0;

    .line 74
    .line 75
    const/4 v0, 0x1

    .line 76
    invoke-virtual {p0, v0}, LRe/w0;->a(Z)V

    .line 77
    .line 78
    .line 79
    return-void

    .line 80
    :cond_1
    iget-object v0, p0, LRe/I1;->V:LRe/g2;

    .line 81
    .line 82
    if-nez v0, :cond_2

    .line 83
    .line 84
    new-instance v0, LRe/g2;

    .line 85
    .line 86
    iget-object v1, p0, LRe/u1;->a:LRe/R0;

    .line 87
    .line 88
    invoke-direct {v0, p0, v1}, LRe/g2;-><init>(LRe/I1;LRe/w1;)V

    .line 89
    .line 90
    .line 91
    iput-object v0, p0, LRe/I1;->V:LRe/g2;

    .line 92
    .line 93
    :cond_2
    iget-object p0, p0, LRe/I1;->V:LRe/g2;

    .line 94
    .line 95
    const-wide/16 v0, 0x0

    .line 96
    .line 97
    invoke-virtual {p0, v0, v1}, LRe/v;->b(J)V

    .line 98
    .line 99
    .line 100
    return-void
.end method
