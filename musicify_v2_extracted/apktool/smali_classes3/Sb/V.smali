.class public final LSb/V;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LSb/V$a;
    }
.end annotation


# direct methods
.method public static a(Lz0/n;)LSb/V$a;
    .locals 11

    .line 1
    const v0, 0x6d64ecbc

    .line 2
    .line 3
    .line 4
    invoke-interface {p0, v0}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    new-instance v1, LSb/V$a;

    .line 8
    .line 9
    const/16 v0, 0x40

    .line 10
    .line 11
    int-to-float v2, v0

    .line 12
    new-instance v3, Lg8/a;

    .line 13
    .line 14
    sget-object v0, LRb/n;->e:Lz0/E1;

    .line 15
    .line 16
    invoke-interface {p0, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v4

    .line 20
    check-cast v4, Lbc/g;

    .line 21
    .line 22
    iget-object v4, v4, Lbc/g;->x:Lg8/a;

    .line 23
    .line 24
    invoke-interface {p0, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v5

    .line 28
    check-cast v5, Lbc/g;

    .line 29
    .line 30
    iget-object v5, v5, Lbc/g;->x:Lg8/a;

    .line 31
    .line 32
    invoke-virtual {v5, p0}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 33
    .line 34
    .line 35
    move-result-object v5

    .line 36
    iget-object v5, v5, Lz1/X;->a:Lz1/L;

    .line 37
    .line 38
    iget-wide v5, v5, Lz1/L;->b:J

    .line 39
    .line 40
    invoke-interface {p0, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    check-cast v0, Lbc/g;

    .line 45
    .line 46
    iget-object v0, v0, Lbc/g;->x:Lg8/a;

    .line 47
    .line 48
    invoke-virtual {v0, p0}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    iget-object v0, v0, Lz1/X;->b:Lz1/y;

    .line 53
    .line 54
    iget-wide v8, v0, Lz1/y;->c:J

    .line 55
    .line 56
    const/16 v7, 0x14

    .line 57
    .line 58
    iget v0, v4, Lg8/a;->a:I

    .line 59
    .line 60
    move-wide v4, v5

    .line 61
    move v6, v0

    .line 62
    invoke-direct/range {v3 .. v9}, Lg8/a;-><init>(JIIJ)V

    .line 63
    .line 64
    .line 65
    new-instance v4, Lg8/a;

    .line 66
    .line 67
    const/16 v0, 0x28

    .line 68
    .line 69
    invoke-static {v0}, LO1/q;->k(I)J

    .line 70
    .line 71
    .line 72
    move-result-wide v5

    .line 73
    invoke-static {v0}, LO1/q;->k(I)J

    .line 74
    .line 75
    .line 76
    move-result-wide v9

    .line 77
    const/16 v8, 0x14

    .line 78
    .line 79
    const v7, 0x7f09001f

    .line 80
    .line 81
    .line 82
    invoke-direct/range {v4 .. v10}, Lg8/a;-><init>(JIIJ)V

    .line 83
    .line 84
    .line 85
    const/16 v0, 0xc

    .line 86
    .line 87
    int-to-float v5, v0

    .line 88
    const/4 v0, 0x4

    .line 89
    int-to-float v6, v0

    .line 90
    const/4 v0, 0x2

    .line 91
    int-to-float v7, v0

    .line 92
    invoke-direct/range {v1 .. v7}, LSb/V$a;-><init>(FLg8/a;Lg8/a;FFF)V

    .line 93
    .line 94
    .line 95
    invoke-interface {p0}, Lz0/n;->J()V

    .line 96
    .line 97
    .line 98
    return-object v1
.end method
