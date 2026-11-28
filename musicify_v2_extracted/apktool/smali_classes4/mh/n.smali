.class public final Lmh/n;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Lmh/k;LX0/c;)V
    .locals 3

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 7
    .line 8
    const/16 v1, 0x1f

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    if-lt v0, v1, :cond_0

    .line 12
    .line 13
    invoke-interface {p1}, LX0/e;->E1()LX0/a$b;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p1}, LX0/a$b;->a()LV0/x;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-static {p1}, LV0/c;->b(LV0/x;)Landroid/graphics/Canvas;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {p1}, Landroid/graphics/Canvas;->isHardwareAccelerated()Z

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    if-eqz p1, :cond_0

    .line 30
    .line 31
    const/4 p1, 0x1

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    move p1, v2

    .line 34
    :goto_0
    invoke-static {p0}, Lmh/m;->e(Lmh/k;)Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-eqz v0, :cond_2

    .line 39
    .line 40
    if-eqz p1, :cond_2

    .line 41
    .line 42
    iget-object p1, p0, Lmh/k;->m0:Lmh/a;

    .line 43
    .line 44
    instance-of v0, p1, Lmh/F;

    .line 45
    .line 46
    if-eqz v0, :cond_1

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_1
    new-instance p1, Lmh/F;

    .line 50
    .line 51
    invoke-direct {p1, p0}, Lmh/F;-><init>(Lmh/k;)V

    .line 52
    .line 53
    .line 54
    :goto_1
    invoke-virtual {p0, p1}, Lmh/k;->v2(Lmh/a;)V

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    :cond_2
    if-eqz v0, :cond_7

    .line 59
    .line 60
    iget-object p1, p0, Lmh/k;->m0:Lmh/a;

    .line 61
    .line 62
    instance-of v0, p1, Lmh/M;

    .line 63
    .line 64
    if-eqz v0, :cond_3

    .line 65
    .line 66
    goto :goto_4

    .line 67
    :cond_3
    sget-object p1, Lmh/M;->h:Lmh/M$a;

    .line 68
    .line 69
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 70
    .line 71
    .line 72
    sget-boolean p1, Lmh/M;->i:Z

    .line 73
    .line 74
    const/4 v0, 0x0

    .line 75
    if-eqz p1, :cond_6

    .line 76
    .line 77
    :try_start_0
    new-instance p1, Lmh/M;

    .line 78
    .line 79
    invoke-direct {p1, p0}, Lmh/M;-><init>(Lmh/k;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 80
    .line 81
    .line 82
    goto :goto_2

    .line 83
    :catchall_0
    move-exception p1

    .line 84
    invoke-static {p1}, Lai/r;->a(Ljava/lang/Throwable;)Lai/q$a;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    :goto_2
    invoke-static {p1}, Lai/q;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    if-eqz v1, :cond_4

    .line 93
    .line 94
    sput-boolean v2, Lmh/M;->i:Z

    .line 95
    .line 96
    :cond_4
    instance-of v1, p1, Lai/q$a;

    .line 97
    .line 98
    if-eqz v1, :cond_5

    .line 99
    .line 100
    goto :goto_3

    .line 101
    :cond_5
    move-object v0, p1

    .line 102
    :goto_3
    check-cast v0, Lmh/M;

    .line 103
    .line 104
    :cond_6
    move-object p1, v0

    .line 105
    :goto_4
    if-eqz p1, :cond_7

    .line 106
    .line 107
    invoke-virtual {p0, p1}, Lmh/k;->v2(Lmh/a;)V

    .line 108
    .line 109
    .line 110
    return-void

    .line 111
    :cond_7
    iget-object p1, p0, Lmh/k;->m0:Lmh/a;

    .line 112
    .line 113
    instance-of p1, p1, Lmh/V;

    .line 114
    .line 115
    if-nez p1, :cond_8

    .line 116
    .line 117
    new-instance p1, Lmh/V;

    .line 118
    .line 119
    invoke-direct {p1, p0}, Lmh/V;-><init>(Lmh/k;)V

    .line 120
    .line 121
    .line 122
    invoke-virtual {p0, p1}, Lmh/k;->v2(Lmh/a;)V

    .line 123
    .line 124
    .line 125
    :cond_8
    return-void
.end method
