.class public final LSb/V3;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static a(Lz0/n;)LSb/U3;
    .locals 5

    .line 1
    const v0, 0x625dac18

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
    const v1, 0x1a9a5ef9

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
    const v0, -0x32c02564    # -2.0117344E8f

    .line 20
    .line 21
    .line 22
    invoke-interface {p0, v0}, Lz0/n;->P(I)V

    .line 23
    .line 24
    .line 25
    sget-object v0, LRb/n;->d:Lz0/E1;

    .line 26
    .line 27
    invoke-interface {p0, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    check-cast v1, Lbc/a;

    .line 32
    .line 33
    iget-wide v1, v1, Lbc/a;->z:J

    .line 34
    .line 35
    invoke-interface {p0, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    check-cast v0, Lbc/a;

    .line 40
    .line 41
    iget-wide v3, v0, Lbc/a;->A:J

    .line 42
    .line 43
    new-instance v0, LSb/U3;

    .line 44
    .line 45
    invoke-direct {v0, v1, v2, v3, v4}, LSb/U3;-><init>(JJ)V

    .line 46
    .line 47
    .line 48
    invoke-interface {p0}, Lz0/n;->J()V

    .line 49
    .line 50
    .line 51
    invoke-interface {p0}, Lz0/n;->J()V

    .line 52
    .line 53
    .line 54
    invoke-interface {p0}, Lz0/n;->J()V

    .line 55
    .line 56
    .line 57
    return-object v0

    .line 58
    :cond_0
    invoke-interface {p0}, Lz0/n;->J()V

    .line 59
    .line 60
    .line 61
    const v1, 0x1a9a65fd

    .line 62
    .line 63
    .line 64
    invoke-interface {p0, v1}, Lz0/n;->P(I)V

    .line 65
    .line 66
    .line 67
    invoke-interface {p0, v0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    invoke-interface {p0}, Lz0/n;->A()Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    if-nez v1, :cond_1

    .line 76
    .line 77
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 78
    .line 79
    if-ne v2, v1, :cond_2

    .line 80
    .line 81
    :cond_1
    new-instance v2, LSb/U3;

    .line 82
    .line 83
    iget-object v0, v0, LRb/b;->d:Lm7/d$a;

    .line 84
    .line 85
    iget v1, v0, Lm7/d$a;->a:I

    .line 86
    .line 87
    invoke-static {v1}, LF3/m;->c(I)J

    .line 88
    .line 89
    .line 90
    move-result-wide v3

    .line 91
    iget v0, v0, Lm7/d$a;->b:I

    .line 92
    .line 93
    invoke-static {v0}, LF3/m;->c(I)J

    .line 94
    .line 95
    .line 96
    move-result-wide v0

    .line 97
    invoke-direct {v2, v3, v4, v0, v1}, LSb/U3;-><init>(JJ)V

    .line 98
    .line 99
    .line 100
    invoke-interface {p0, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 101
    .line 102
    .line 103
    :cond_2
    check-cast v2, LSb/U3;

    .line 104
    .line 105
    invoke-interface {p0}, Lz0/n;->J()V

    .line 106
    .line 107
    .line 108
    invoke-interface {p0}, Lz0/n;->J()V

    .line 109
    .line 110
    .line 111
    return-object v2
.end method
