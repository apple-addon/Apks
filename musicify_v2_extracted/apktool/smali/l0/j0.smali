.class public final Ll0/j0;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static a(Ll0/m1;Landroid/view/inputmethod/HandwritingGesture;)I
    .locals 5

    .line 1
    iget-object v0, p0, Ll0/m1;->a:Lk0/e;

    .line 2
    .line 3
    iget-object v1, p0, Ll0/m1;->b:Lb0/b1;

    .line 4
    .line 5
    sget-object v2, Ln0/c;->MergeIfPossible:Ln0/c;

    .line 6
    .line 7
    iget-object v3, v0, Lk0/e;->b:Lk0/a;

    .line 8
    .line 9
    invoke-virtual {v3}, Lk0/a;->a()Ll0/n;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    invoke-virtual {v3}, Ll0/n;->b()V

    .line 14
    .line 15
    .line 16
    iget-object v3, v0, Lk0/e;->b:Lk0/a;

    .line 17
    .line 18
    const/4 v4, 0x0

    .line 19
    iput-object v4, v3, Lk0/a;->g:Lkotlin/Pair;

    .line 20
    .line 21
    invoke-virtual {p0, v3}, Ll0/m1;->l(Lk0/a;)V

    .line 22
    .line 23
    .line 24
    const/4 v3, 0x1

    .line 25
    invoke-static {v0, v1, v3, v2}, Lk0/e;->a(Lk0/e;Lb0/b1;ZLn0/c;)V

    .line 26
    .line 27
    .line 28
    invoke-static {p1}, Ll0/O;->a(Landroid/view/inputmethod/HandwritingGesture;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    if-nez p1, :cond_0

    .line 33
    .line 34
    const/4 p0, 0x3

    .line 35
    return p0

    .line 36
    :cond_0
    const/16 v0, 0xc

    .line 37
    .line 38
    const/4 v1, 0x0

    .line 39
    invoke-static {p0, p1, v4, v1, v0}, Ll0/m1;->h(Ll0/m1;Ljava/lang/CharSequence;Ln0/c;ZI)V

    .line 40
    .line 41
    .line 42
    const/4 p0, 0x5

    .line 43
    return p0
.end method

.method public static b(Landroid/view/inputmethod/HandwritingGesture;LBa/c0;)I
    .locals 2

    .line 1
    invoke-static {p0}, Ll0/O;->a(Landroid/view/inputmethod/HandwritingGesture;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-nez p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x3

    .line 8
    return p0

    .line 9
    :cond_0
    new-instance v0, LE1/b;

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    invoke-direct {v0, p0, v1}, LE1/b;-><init>(Ljava/lang/String;I)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1, v0}, LBa/c0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    const/4 p0, 0x5

    .line 19
    return p0
.end method

.method public static c(Ll0/m1;JI)V
    .locals 8

    .line 1
    invoke-static {p1, p2}, Lz1/W;->d(J)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iget-object p1, p0, Ll0/m1;->a:Lk0/e;

    .line 9
    .line 10
    iget-object p2, p0, Ll0/m1;->b:Lb0/b1;

    .line 11
    .line 12
    sget-object p3, Ln0/c;->MergeIfPossible:Ln0/c;

    .line 13
    .line 14
    iget-object v0, p1, Lk0/e;->b:Lk0/a;

    .line 15
    .line 16
    invoke-virtual {v0}, Lk0/a;->a()Ll0/n;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0}, Ll0/n;->b()V

    .line 21
    .line 22
    .line 23
    iget-object v0, p1, Lk0/e;->b:Lk0/a;

    .line 24
    .line 25
    const/4 v2, 0x0

    .line 26
    iput-object v2, v0, Lk0/a;->g:Lkotlin/Pair;

    .line 27
    .line 28
    invoke-virtual {p0, v0}, Ll0/m1;->l(Lk0/a;)V

    .line 29
    .line 30
    .line 31
    invoke-static {p1, p2, v1, p3}, Lk0/e;->a(Lk0/e;Lb0/b1;ZLn0/c;)V

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :cond_0
    invoke-virtual {p0, p1, p2}, Ll0/m1;->e(J)J

    .line 36
    .line 37
    .line 38
    move-result-wide p1

    .line 39
    iget-object v0, p0, Ll0/m1;->b:Lb0/b1;

    .line 40
    .line 41
    sget-object v2, Ln0/c;->MergeIfPossible:Ln0/c;

    .line 42
    .line 43
    iget-object p0, p0, Ll0/m1;->a:Lk0/e;

    .line 44
    .line 45
    iget-object v3, p0, Lk0/e;->b:Lk0/a;

    .line 46
    .line 47
    invoke-virtual {v3}, Lk0/a;->a()Ll0/n;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    invoke-virtual {v3}, Ll0/n;->b()V

    .line 52
    .line 53
    .line 54
    iget-object v3, p0, Lk0/e;->b:Lk0/a;

    .line 55
    .line 56
    const/16 v4, 0x20

    .line 57
    .line 58
    shr-long v4, p1, v4

    .line 59
    .line 60
    long-to-int v4, v4

    .line 61
    const-wide v5, 0xffffffffL

    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    and-long/2addr p1, v5

    .line 67
    long-to-int p1, p1

    .line 68
    if-ge v4, p1, :cond_1

    .line 69
    .line 70
    iget-object p2, v3, Lk0/a;->b:Ll0/E0;

    .line 71
    .line 72
    invoke-virtual {p2}, Ll0/E0;->length()I

    .line 73
    .line 74
    .line 75
    move-result v5

    .line 76
    const/4 v6, 0x0

    .line 77
    invoke-static {v4, v6, v5}, Lui/j;->h(III)I

    .line 78
    .line 79
    .line 80
    move-result v4

    .line 81
    invoke-virtual {p2}, Ll0/E0;->length()I

    .line 82
    .line 83
    .line 84
    move-result p2

    .line 85
    invoke-static {p1, v6, p2}, Lui/j;->h(III)I

    .line 86
    .line 87
    .line 88
    move-result p1

    .line 89
    new-instance p2, Lkotlin/Pair;

    .line 90
    .line 91
    new-instance v5, Lk0/g;

    .line 92
    .line 93
    invoke-direct {v5, p3}, Lk0/g;-><init>(I)V

    .line 94
    .line 95
    .line 96
    invoke-static {v4, p1}, LNj/u0;->d(II)J

    .line 97
    .line 98
    .line 99
    move-result-wide v6

    .line 100
    new-instance p1, Lz1/W;

    .line 101
    .line 102
    invoke-direct {p1, v6, v7}, Lz1/W;-><init>(J)V

    .line 103
    .line 104
    .line 105
    invoke-direct {p2, v5, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    iput-object p2, v3, Lk0/a;->g:Lkotlin/Pair;

    .line 109
    .line 110
    invoke-static {p0, v0, v1, v2}, Lk0/e;->a(Lk0/e;Lb0/b1;ZLn0/c;)V

    .line 111
    .line 112
    .line 113
    return-void

    .line 114
    :cond_1
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 115
    .line 116
    .line 117
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 118
    .line 119
    const-string p2, "Do not set reversed or empty range: "

    .line 120
    .line 121
    const-string p3, " > "

    .line 122
    .line 123
    invoke-static {v4, p1, p2, p3}, LJ3/r;->d(IILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    throw p0
.end method

.method public static d(JLz1/c;ZLBa/c0;)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p3, :cond_0

    .line 3
    .line 4
    invoke-static {p0, p1, p2}, Ll0/l0;->a(JLjava/lang/CharSequence;)J

    .line 5
    .line 6
    .line 7
    move-result-wide p0

    .line 8
    :cond_0
    new-instance p2, LE1/I;

    .line 9
    .line 10
    const-wide v1, 0xffffffffL

    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    and-long/2addr v1, p0

    .line 16
    long-to-int p3, v1

    .line 17
    invoke-direct {p2, p3, p3}, LE1/I;-><init>(II)V

    .line 18
    .line 19
    .line 20
    invoke-static {p0, p1}, Lz1/W;->e(J)I

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    new-instance p1, LE1/h;

    .line 25
    .line 26
    invoke-direct {p1, p0, v0}, LE1/h;-><init>(II)V

    .line 27
    .line 28
    .line 29
    const/4 p0, 0x2

    .line 30
    new-array p0, p0, [LE1/j;

    .line 31
    .line 32
    aput-object p2, p0, v0

    .line 33
    .line 34
    const/4 p2, 0x1

    .line 35
    aput-object p1, p0, p2

    .line 36
    .line 37
    new-instance p1, Ll0/k0;

    .line 38
    .line 39
    invoke-direct {p1, p0}, Ll0/k0;-><init>([LE1/j;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p4, p1}, LBa/c0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    return-void
.end method
