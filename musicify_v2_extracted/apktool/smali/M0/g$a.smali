.class public final LM0/g$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LM0/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# direct methods
.method public static a()LM0/g;
    .locals 1

    .line 1
    sget-object v0, LM0/n;->b:LH0/p;

    .line 2
    .line 3
    invoke-virtual {v0}, LH0/p;->a()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LM0/g;

    .line 8
    .line 9
    return-object v0
.end method

.method public static b(LM0/g;)LM0/g;
    .locals 6

    .line 1
    instance-of v0, p0, LM0/A;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    move-object v0, p0

    .line 7
    check-cast v0, LM0/A;

    .line 8
    .line 9
    iget-wide v2, v0, LM0/A;->t:J

    .line 10
    .line 11
    invoke-static {}, LF2/a;->e()J

    .line 12
    .line 13
    .line 14
    move-result-wide v4

    .line 15
    cmp-long v2, v2, v4

    .line 16
    .line 17
    if-nez v2, :cond_0

    .line 18
    .line 19
    iput-object v1, v0, LM0/A;->r:Loi/l;

    .line 20
    .line 21
    return-object p0

    .line 22
    :cond_0
    instance-of v0, p0, LM0/B;

    .line 23
    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    move-object v0, p0

    .line 27
    check-cast v0, LM0/B;

    .line 28
    .line 29
    iget-wide v2, v0, LM0/B;->i:J

    .line 30
    .line 31
    invoke-static {}, LF2/a;->e()J

    .line 32
    .line 33
    .line 34
    move-result-wide v4

    .line 35
    cmp-long v2, v2, v4

    .line 36
    .line 37
    if-nez v2, :cond_1

    .line 38
    .line 39
    iput-object v1, v0, LM0/B;->h:Loi/l;

    .line 40
    .line 41
    return-object p0

    .line 42
    :cond_1
    const/4 v0, 0x0

    .line 43
    invoke-static {p0, v1, v0}, LM0/n;->g(LM0/g;Loi/l;Z)LM0/g;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    invoke-virtual {p0}, LM0/g;->j()LM0/g;

    .line 48
    .line 49
    .line 50
    return-object p0
.end method

.method public static c(Lb0/J0;Loi/a;)Ljava/lang/Object;
    .locals 6

    .line 1
    sget-object v0, LM0/n;->b:LH0/p;

    .line 2
    .line 3
    invoke-virtual {v0}, LH0/p;->a()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LM0/g;

    .line 8
    .line 9
    instance-of v1, v0, LM0/A;

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    move-object v1, v0

    .line 14
    check-cast v1, LM0/A;

    .line 15
    .line 16
    iget-wide v2, v1, LM0/A;->t:J

    .line 17
    .line 18
    invoke-static {}, LF2/a;->e()J

    .line 19
    .line 20
    .line 21
    move-result-wide v4

    .line 22
    cmp-long v2, v2, v4

    .line 23
    .line 24
    if-nez v2, :cond_0

    .line 25
    .line 26
    iget-object v2, v1, LM0/A;->r:Loi/l;

    .line 27
    .line 28
    iget-object v3, v1, LM0/A;->s:Loi/l;

    .line 29
    .line 30
    :try_start_0
    move-object v4, v0

    .line 31
    check-cast v4, LM0/A;

    .line 32
    .line 33
    const/4 v5, 0x1

    .line 34
    invoke-static {p0, v2, v5}, LM0/n;->k(Loi/l;Loi/l;Z)Loi/l;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    iput-object p0, v4, LM0/A;->r:Loi/l;

    .line 39
    .line 40
    check-cast v0, LM0/A;

    .line 41
    .line 42
    iput-object v3, v0, LM0/A;->s:Loi/l;

    .line 43
    .line 44
    invoke-interface {p1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 48
    iput-object v2, v1, LM0/A;->r:Loi/l;

    .line 49
    .line 50
    iput-object v3, v1, LM0/A;->s:Loi/l;

    .line 51
    .line 52
    return-object p0

    .line 53
    :catchall_0
    move-exception v0

    .line 54
    move-object p0, v0

    .line 55
    iput-object v2, v1, LM0/A;->r:Loi/l;

    .line 56
    .line 57
    iput-object v3, v1, LM0/A;->s:Loi/l;

    .line 58
    .line 59
    throw p0

    .line 60
    :cond_0
    if-eqz v0, :cond_1

    .line 61
    .line 62
    instance-of v1, v0, LM0/b;

    .line 63
    .line 64
    if-eqz v1, :cond_2

    .line 65
    .line 66
    :cond_1
    move-object v1, v0

    .line 67
    goto :goto_0

    .line 68
    :cond_2
    invoke-virtual {v0, p0}, LM0/g;->u(Loi/l;)LM0/g;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    goto :goto_2

    .line 73
    :goto_0
    new-instance v0, LM0/A;

    .line 74
    .line 75
    instance-of v2, v1, LM0/b;

    .line 76
    .line 77
    if-eqz v2, :cond_3

    .line 78
    .line 79
    check-cast v1, LM0/b;

    .line 80
    .line 81
    goto :goto_1

    .line 82
    :cond_3
    const/4 v1, 0x0

    .line 83
    :goto_1
    const/4 v4, 0x1

    .line 84
    const/4 v5, 0x0

    .line 85
    const/4 v3, 0x0

    .line 86
    move-object v2, p0

    .line 87
    invoke-direct/range {v0 .. v5}, LM0/A;-><init>(LM0/b;Loi/l;Loi/l;ZZ)V

    .line 88
    .line 89
    .line 90
    move-object p0, v0

    .line 91
    :goto_2
    :try_start_1
    invoke-virtual {p0}, LM0/g;->j()LM0/g;

    .line 92
    .line 93
    .line 94
    move-result-object v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 95
    :try_start_2
    invoke-interface {p1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 99
    :try_start_3
    invoke-static {v1}, LM0/g;->q(LM0/g;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 100
    .line 101
    .line 102
    invoke-virtual {p0}, LM0/g;->c()V

    .line 103
    .line 104
    .line 105
    return-object p1

    .line 106
    :catchall_1
    move-exception v0

    .line 107
    move-object p1, v0

    .line 108
    :try_start_4
    invoke-static {v1}, LM0/g;->q(LM0/g;)V

    .line 109
    .line 110
    .line 111
    throw p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 112
    :catchall_2
    move-exception v0

    .line 113
    move-object p1, v0

    .line 114
    invoke-virtual {p0}, LM0/g;->c()V

    .line 115
    .line 116
    .line 117
    throw p1
.end method

.method public static d(LM0/g;LM0/g;Loi/l;)V
    .locals 1

    .line 1
    if-ne p0, p1, :cond_2

    .line 2
    .line 3
    instance-of p1, p0, LM0/A;

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    check-cast p0, LM0/A;

    .line 8
    .line 9
    iput-object p2, p0, LM0/A;->r:Loi/l;

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    instance-of p1, p0, LM0/B;

    .line 13
    .line 14
    if-eqz p1, :cond_1

    .line 15
    .line 16
    check-cast p0, LM0/B;

    .line 17
    .line 18
    iput-object p2, p0, LM0/B;->h:Loi/l;

    .line 19
    .line 20
    return-void

    .line 21
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 22
    .line 23
    new-instance p2, Ljava/lang/StringBuilder;

    .line 24
    .line 25
    const-string v0, "Non-transparent snapshot was reused: "

    .line 26
    .line 27
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    throw p1

    .line 45
    :cond_2
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    .line 47
    .line 48
    invoke-static {p0}, LM0/g;->q(LM0/g;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p1}, LM0/g;->c()V

    .line 52
    .line 53
    .line 54
    return-void
.end method
