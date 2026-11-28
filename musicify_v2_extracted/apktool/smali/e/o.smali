.class public Le/o;
.super Ljava/lang/Object;
.source "MusicApp"


# virtual methods
.method public a(Landroid/view/Window;)V
    .locals 0

    .line 1
    return-void
.end method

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
    if-eqz p5, :cond_0

    .line 26
    .line 27
    iget p1, p1, Le/G;->b:I

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    iget p1, p1, Le/G;->a:I

    .line 31
    .line 32
    :goto_0
    invoke-virtual {p3, p1}, Landroid/view/Window;->setStatusBarColor(I)V

    .line 33
    .line 34
    .line 35
    if-eqz p6, :cond_1

    .line 36
    .line 37
    iget p1, p2, Le/G;->b:I

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    iget p1, p2, Le/G;->a:I

    .line 41
    .line 42
    :goto_1
    invoke-virtual {p3, p1}, Landroid/view/Window;->setNavigationBarColor(I)V

    .line 43
    .line 44
    .line 45
    new-instance p1, Lx2/v;

    .line 46
    .line 47
    invoke-direct {p1, p4}, Lx2/v;-><init>(Landroid/view/View;)V

    .line 48
    .line 49
    .line 50
    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 51
    .line 52
    const/16 p4, 0x23

    .line 53
    .line 54
    if-lt p2, p4, :cond_2

    .line 55
    .line 56
    new-instance p2, Lx2/W$c;

    .line 57
    .line 58
    invoke-direct {p2, p3, p1}, Lx2/W$a;-><init>(Landroid/view/Window;Lx2/v;)V

    .line 59
    .line 60
    .line 61
    goto :goto_2

    .line 62
    :cond_2
    new-instance p2, Lx2/W$a;

    .line 63
    .line 64
    invoke-direct {p2, p3, p1}, Lx2/W$a;-><init>(Landroid/view/Window;Lx2/v;)V

    .line 65
    .line 66
    .line 67
    :goto_2
    iget-object p1, p2, Lx2/W$a;->c:Landroid/view/Window;

    .line 68
    .line 69
    iget-object p3, p2, Lx2/W$a;->a:Landroid/view/WindowInsetsController;

    .line 70
    .line 71
    const/16 p4, 0x2000

    .line 72
    .line 73
    const/16 v0, 0x8

    .line 74
    .line 75
    if-nez p5, :cond_4

    .line 76
    .line 77
    if-eqz p1, :cond_3

    .line 78
    .line 79
    invoke-virtual {p2, p4}, Lx2/W$a;->d(I)V

    .line 80
    .line 81
    .line 82
    :cond_3
    invoke-interface {p3, v0, v0}, Landroid/view/WindowInsetsController;->setSystemBarsAppearance(II)V

    .line 83
    .line 84
    .line 85
    goto :goto_3

    .line 86
    :cond_4
    if-eqz p1, :cond_5

    .line 87
    .line 88
    invoke-virtual {p2, p4}, Lx2/W$a;->e(I)V

    .line 89
    .line 90
    .line 91
    :cond_5
    invoke-interface {p3, p0, v0}, Landroid/view/WindowInsetsController;->setSystemBarsAppearance(II)V

    .line 92
    .line 93
    .line 94
    :goto_3
    iget-object p1, p2, Lx2/W$a;->c:Landroid/view/Window;

    .line 95
    .line 96
    const/16 p4, 0x10

    .line 97
    .line 98
    if-nez p6, :cond_7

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
    invoke-interface {p3, p4, p4}, Landroid/view/WindowInsetsController;->setSystemBarsAppearance(II)V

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
    invoke-interface {p3, p0, p4}, Landroid/view/WindowInsetsController;->setSystemBarsAppearance(II)V

    .line 115
    .line 116
    .line 117
    :goto_4
    return-void
.end method
