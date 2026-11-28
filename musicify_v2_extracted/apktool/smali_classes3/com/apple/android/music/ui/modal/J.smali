.class public final Lcom/apple/android/music/ui/modal/J;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i$a;Lz0/n;I)V
    .locals 8

    .line 1
    const v0, 0xcd82ce5

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object v5

    .line 8
    or-int/lit8 p1, p2, 0x6

    .line 9
    .line 10
    and-int/lit8 p1, p1, 0x3

    .line 11
    .line 12
    const/4 v0, 0x2

    .line 13
    if-ne p1, v0, :cond_1

    .line 14
    .line 15
    invoke-virtual {v5}, Lz0/q;->j()Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-nez p1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-virtual {v5}, Lz0/q;->I()V

    .line 23
    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_1
    :goto_0
    sget-object p0, LO0/i$a;->a:LO0/i$a;

    .line 27
    .line 28
    const/high16 p1, 0x3f800000    # 1.0f

    .line 29
    .line 30
    invoke-static {p0, p1}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    sget v0, Lcom/apple/android/music/ui/modal/H;->h:F

    .line 35
    .line 36
    const/4 v1, 0x0

    .line 37
    const/4 v2, 0x1

    .line 38
    invoke-static {p1, v1, v0, v2}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    sget v2, Lcom/apple/android/music/ui/modal/H;->j:F

    .line 43
    .line 44
    sget-object p1, LRb/n;->d:Lz0/E1;

    .line 45
    .line 46
    invoke-virtual {v5, p1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    check-cast p1, Lbc/a;

    .line 51
    .line 52
    iget-wide v3, p1, Lbc/a;->f:J

    .line 53
    .line 54
    const/16 v6, 0x30

    .line 55
    .line 56
    const/4 v7, 0x0

    .line 57
    invoke-static/range {v1 .. v7}, Lw0/C1;->a(LO0/i;FJLz0/n;II)V

    .line 58
    .line 59
    .line 60
    :goto_1
    invoke-virtual {v5}, Lz0/q;->a0()Lz0/S0;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    if-eqz p1, :cond_2

    .line 65
    .line 66
    new-instance v0, Lcom/apple/android/music/ui/modal/I;

    .line 67
    .line 68
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/ui/modal/I;-><init>(LO0/i$a;I)V

    .line 69
    .line 70
    .line 71
    iput-object v0, p1, Lz0/S0;->d:Loi/p;

    .line 72
    .line 73
    :cond_2
    return-void
.end method
