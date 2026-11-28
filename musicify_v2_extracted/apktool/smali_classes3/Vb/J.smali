.class public final LVb/J;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static a(Lz0/n;)LVb/I;
    .locals 11

    .line 1
    const v0, -0x2320d3e4

    .line 2
    .line 3
    .line 4
    invoke-interface {p0, v0}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    invoke-static {p0}, LRb/c;->a(Lz0/n;)LRb/b;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const v1, -0x17b27bc4

    .line 12
    .line 13
    .line 14
    invoke-interface {p0, v1}, Lz0/n;->P(I)V

    .line 15
    .line 16
    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    sget-object v0, LRb/n;->d:Lz0/E1;

    .line 20
    .line 21
    invoke-interface {p0, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    check-cast v1, Lbc/a;

    .line 26
    .line 27
    iget-wide v3, v1, Lbc/a;->z:J

    .line 28
    .line 29
    invoke-interface {p0, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    check-cast v1, Lbc/a;

    .line 34
    .line 35
    iget-wide v5, v1, Lbc/a;->A:J

    .line 36
    .line 37
    invoke-interface {p0, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    check-cast v0, Lbc/a;

    .line 42
    .line 43
    iget-wide v7, v0, Lbc/a;->b:J

    .line 44
    .line 45
    invoke-static {p0}, LRb/a;->e(Lz0/n;)J

    .line 46
    .line 47
    .line 48
    move-result-wide v9

    .line 49
    new-instance v2, LVb/I;

    .line 50
    .line 51
    invoke-direct/range {v2 .. v10}, LVb/I;-><init>(JJJJ)V

    .line 52
    .line 53
    .line 54
    invoke-interface {p0}, Lz0/n;->J()V

    .line 55
    .line 56
    .line 57
    invoke-interface {p0}, Lz0/n;->J()V

    .line 58
    .line 59
    .line 60
    return-object v2

    .line 61
    :cond_0
    invoke-interface {p0}, Lz0/n;->J()V

    .line 62
    .line 63
    .line 64
    const v1, -0x17b27423

    .line 65
    .line 66
    .line 67
    invoke-interface {p0, v1}, Lz0/n;->P(I)V

    .line 68
    .line 69
    .line 70
    invoke-interface {p0, v0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    move-result v1

    .line 74
    invoke-interface {p0}, Lz0/n;->A()Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    if-nez v1, :cond_1

    .line 79
    .line 80
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 81
    .line 82
    if-ne v2, v1, :cond_2

    .line 83
    .line 84
    :cond_1
    iget-object v0, v0, LRb/b;->d:Lm7/d$a;

    .line 85
    .line 86
    iget v1, v0, Lm7/d$a;->b:I

    .line 87
    .line 88
    invoke-static {v1}, LF3/m;->c(I)J

    .line 89
    .line 90
    .line 91
    move-result-wide v5

    .line 92
    new-instance v2, LVb/I;

    .line 93
    .line 94
    iget v0, v0, Lm7/d$a;->a:I

    .line 95
    .line 96
    invoke-static {v0}, LF3/m;->c(I)J

    .line 97
    .line 98
    .line 99
    move-result-wide v3

    .line 100
    move-wide v7, v5

    .line 101
    move-wide v9, v5

    .line 102
    invoke-direct/range {v2 .. v10}, LVb/I;-><init>(JJJJ)V

    .line 103
    .line 104
    .line 105
    invoke-interface {p0, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    :cond_2
    check-cast v2, LVb/I;

    .line 109
    .line 110
    invoke-interface {p0}, Lz0/n;->J()V

    .line 111
    .line 112
    .line 113
    invoke-interface {p0}, Lz0/n;->J()V

    .line 114
    .line 115
    .line 116
    return-object v2
.end method
