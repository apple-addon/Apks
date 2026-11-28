.class public Le/q;
.super Le/p;
.source "MusicApp"


# virtual methods
.method public b(Le/G;Le/G;Landroid/view/Window;Landroid/view/View;ZZ)V
    .locals 1

    .line 1
    const-string p0, "statusBarStyle"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "navigationBarStyle"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p0, "window"

    .line 12
    .line 13
    invoke-static {p3, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string p0, "view"

    .line 17
    .line 18
    invoke-static {p4, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const/4 p0, 0x0

    .line 22
    invoke-static {p3, p0}, Lx2/T;->a(Landroid/view/Window;Z)V

    .line 23
    .line 24
    .line 25
    iget v0, p1, Le/G;->c:I

    .line 26
    .line 27
    if-nez v0, :cond_0

    .line 28
    .line 29
    move p1, p0

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    if-eqz p5, :cond_1

    .line 32
    .line 33
    iget p1, p1, Le/G;->b:I

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    iget p1, p1, Le/G;->a:I

    .line 37
    .line 38
    :goto_0
    invoke-virtual {p3, p1}, Landroid/view/Window;->setStatusBarColor(I)V

    .line 39
    .line 40
    .line 41
    iget p1, p2, Le/G;->c:I

    .line 42
    .line 43
    if-nez p1, :cond_2

    .line 44
    .line 45
    move p2, p0

    .line 46
    goto :goto_1

    .line 47
    :cond_2
    if-eqz p6, :cond_3

    .line 48
    .line 49
    iget p2, p2, Le/G;->b:I

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_3
    iget p2, p2, Le/G;->a:I

    .line 53
    .line 54
    :goto_1
    invoke-virtual {p3, p2}, Landroid/view/Window;->setNavigationBarColor(I)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p3, p0}, Landroid/view/Window;->setStatusBarContrastEnforced(Z)V

    .line 58
    .line 59
    .line 60
    if-nez p1, :cond_4

    .line 61
    .line 62
    const/4 p1, 0x1

    .line 63
    goto :goto_2

    .line 64
    :cond_4
    move p1, p0

    .line 65
    :goto_2
    invoke-virtual {p3, p1}, Landroid/view/Window;->setNavigationBarContrastEnforced(Z)V

    .line 66
    .line 67
    .line 68
    new-instance p1, Lx2/v;

    .line 69
    .line 70
    invoke-direct {p1, p4}, Lx2/v;-><init>(Landroid/view/View;)V

    .line 71
    .line 72
    .line 73
    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 74
    .line 75
    const/16 p4, 0x23

    .line 76
    .line 77
    if-lt p2, p4, :cond_5

    .line 78
    .line 79
    new-instance p2, Lx2/W$c;

    .line 80
    .line 81
    invoke-direct {p2, p3, p1}, Lx2/W$a;-><init>(Landroid/view/Window;Lx2/v;)V

    .line 82
    .line 83
    .line 84
    goto :goto_3

    .line 85
    :cond_5
    new-instance p2, Lx2/W$a;

    .line 86
    .line 87
    invoke-direct {p2, p3, p1}, Lx2/W$a;-><init>(Landroid/view/Window;Lx2/v;)V

    .line 88
    .line 89
    .line 90
    :goto_3
    iget-object p1, p2, Lx2/W$a;->c:Landroid/view/Window;

    .line 91
    .line 92
    iget-object p3, p2, Lx2/W$a;->a:Landroid/view/WindowInsetsController;

    .line 93
    .line 94
    const/16 p4, 0x2000

    .line 95
    .line 96
    const/16 v0, 0x8

    .line 97
    .line 98
    if-nez p5, :cond_7

    .line 99
    .line 100
    if-eqz p1, :cond_6

    .line 101
    .line 102
    invoke-virtual {p2, p4}, Lx2/W$a;->d(I)V

    .line 103
    .line 104
    .line 105
    :cond_6
    invoke-interface {p3, v0, v0}, Landroid/view/WindowInsetsController;->setSystemBarsAppearance(II)V

    .line 106
    .line 107
    .line 108
    goto :goto_4

    .line 109
    :cond_7
    if-eqz p1, :cond_8

    .line 110
    .line 111
    invoke-virtual {p2, p4}, Lx2/W$a;->e(I)V

    .line 112
    .line 113
    .line 114
    :cond_8
    invoke-interface {p3, p0, v0}, Landroid/view/WindowInsetsController;->setSystemBarsAppearance(II)V

    .line 115
    .line 116
    .line 117
    :goto_4
    iget-object p1, p2, Lx2/W$a;->c:Landroid/view/Window;

    .line 118
    .line 119
    const/16 p4, 0x10

    .line 120
    .line 121
    if-nez p6, :cond_a

    .line 122
    .line 123
    if-eqz p1, :cond_9

    .line 124
    .line 125
    invoke-virtual {p2, p4}, Lx2/W$a;->d(I)V

    .line 126
    .line 127
    .line 128
    :cond_9
    invoke-interface {p3, p4, p4}, Landroid/view/WindowInsetsController;->setSystemBarsAppearance(II)V

    .line 129
    .line 130
    .line 131
    goto :goto_5

    .line 132
    :cond_a
    if-eqz p1, :cond_b

    .line 133
    .line 134
    invoke-virtual {p2, p4}, Lx2/W$a;->e(I)V

    .line 135
    .line 136
    .line 137
    :cond_b
    invoke-interface {p3, p0, p4}, Landroid/view/WindowInsetsController;->setSystemBarsAppearance(II)V

    .line 138
    .line 139
    .line 140
    :goto_5
    return-void
.end method
