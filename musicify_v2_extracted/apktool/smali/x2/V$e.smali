.class public Lx2/V$e;
.super Lx2/V$k;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lx2/V;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "e"
.end annotation


# instance fields
.field public final c:Landroid/view/WindowInsets;

.field public d:[Ln2/b;

.field public e:Ln2/b;

.field public f:Lx2/V;

.field public g:Ln2/b;

.field public h:I


# direct methods
.method public constructor <init>(Lx2/V;Landroid/view/WindowInsets;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lx2/V$k;-><init>(Lx2/V;)V

    const/4 p1, 0x0

    .line 2
    iput-object p1, p0, Lx2/V$e;->e:Ln2/b;

    .line 3
    iput-object p2, p0, Lx2/V$e;->c:Landroid/view/WindowInsets;

    return-void
.end method

.method public constructor <init>(Lx2/V;Lx2/V$e;)V
    .locals 1

    .line 4
    new-instance v0, Landroid/view/WindowInsets;

    iget-object p2, p2, Lx2/V$e;->c:Landroid/view/WindowInsets;

    invoke-direct {v0, p2}, Landroid/view/WindowInsets;-><init>(Landroid/view/WindowInsets;)V

    invoke-direct {p0, p1, v0}, Lx2/V$e;-><init>(Lx2/V;Landroid/view/WindowInsets;)V

    return-void
.end method

.method public static A(II)Z
    .locals 0

    .line 1
    and-int/lit8 p0, p0, 0x6

    .line 2
    .line 3
    and-int/lit8 p1, p1, 0x6

    .line 4
    .line 5
    if-ne p0, p1, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method private v(IZ)Ln2/b;
    .locals 7
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "WrongConstant"
        }
    .end annotation

    .line 1
    sget-object v0, Ln2/b;->e:Ln2/b;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    :goto_0
    const/16 v2, 0x200

    .line 5
    .line 6
    if-gt v1, v2, :cond_1

    .line 7
    .line 8
    and-int v2, p1, v1

    .line 9
    .line 10
    if-nez v2, :cond_0

    .line 11
    .line 12
    goto :goto_1

    .line 13
    :cond_0
    invoke-virtual {p0, v1, p2}, Lx2/V$e;->w(IZ)Ln2/b;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    iget v3, v0, Ln2/b;->a:I

    .line 18
    .line 19
    iget v4, v2, Ln2/b;->a:I

    .line 20
    .line 21
    invoke-static {v3, v4}, Ljava/lang/Math;->max(II)I

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    iget v4, v0, Ln2/b;->b:I

    .line 26
    .line 27
    iget v5, v2, Ln2/b;->b:I

    .line 28
    .line 29
    invoke-static {v4, v5}, Ljava/lang/Math;->max(II)I

    .line 30
    .line 31
    .line 32
    move-result v4

    .line 33
    iget v5, v0, Ln2/b;->c:I

    .line 34
    .line 35
    iget v6, v2, Ln2/b;->c:I

    .line 36
    .line 37
    invoke-static {v5, v6}, Ljava/lang/Math;->max(II)I

    .line 38
    .line 39
    .line 40
    move-result v5

    .line 41
    iget v0, v0, Ln2/b;->d:I

    .line 42
    .line 43
    iget v2, v2, Ln2/b;->d:I

    .line 44
    .line 45
    invoke-static {v0, v2}, Ljava/lang/Math;->max(II)I

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    invoke-static {v3, v4, v5, v0}, Ln2/b;->a(IIII)Ln2/b;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    :goto_1
    shl-int/lit8 v1, v1, 0x1

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_1
    return-object v0
.end method

.method private x()Ln2/b;
    .locals 0

    .line 1
    iget-object p0, p0, Lx2/V$e;->f:Lx2/V;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lx2/V;->a:Lx2/V$k;

    .line 6
    .line 7
    invoke-virtual {p0}, Lx2/V$k;->j()Ln2/b;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    sget-object p0, Ln2/b;->e:Ln2/b;

    .line 13
    .line 14
    return-object p0
.end method

.method private y(Landroid/view/View;)Ln2/b;
    .locals 0

    .line 1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string p1, "getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead."

    .line 4
    .line 5
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p0
.end method


# virtual methods
.method public d(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lx2/V$e;->y(Landroid/view/View;)Ln2/b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    sget-object p1, Ln2/b;->e:Ln2/b;

    .line 8
    .line 9
    :cond_0
    invoke-virtual {p0, p1}, Lx2/V$e;->s(Ln2/b;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public e(Lx2/V;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lx2/V$e;->f:Lx2/V;

    .line 2
    .line 3
    iget-object v1, p1, Lx2/V;->a:Lx2/V$k;

    .line 4
    .line 5
    invoke-virtual {v1, v0}, Lx2/V$k;->t(Lx2/V;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lx2/V$e;->g:Ln2/b;

    .line 9
    .line 10
    iget-object p1, p1, Lx2/V;->a:Lx2/V$k;

    .line 11
    .line 12
    invoke-virtual {p1, v0}, Lx2/V$k;->s(Ln2/b;)V

    .line 13
    .line 14
    .line 15
    iget p0, p0, Lx2/V$e;->h:I

    .line 16
    .line 17
    invoke-virtual {p1, p0}, Lx2/V$k;->u(I)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 3

    .line 1
    invoke-super {p0, p1}, Lx2/V$k;->equals(Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return v1

    .line 9
    :cond_0
    check-cast p1, Lx2/V$e;

    .line 10
    .line 11
    iget-object v0, p0, Lx2/V$e;->g:Ln2/b;

    .line 12
    .line 13
    iget-object v2, p1, Lx2/V$e;->g:Ln2/b;

    .line 14
    .line 15
    invoke-static {v0, v2}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    iget p0, p0, Lx2/V$e;->h:I

    .line 22
    .line 23
    iget p1, p1, Lx2/V$e;->h:I

    .line 24
    .line 25
    invoke-static {p0, p1}, Lx2/V$e;->A(II)Z

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    if-eqz p0, :cond_1

    .line 30
    .line 31
    const/4 p0, 0x1

    .line 32
    return p0

    .line 33
    :cond_1
    return v1
.end method

.method public g(I)Ln2/b;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0}, Lx2/V$e;->v(IZ)Ln2/b;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    return-object p0
.end method

.method public h(I)Ln2/b;
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, p1, v0}, Lx2/V$e;->v(IZ)Ln2/b;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    return-object p0
.end method

.method public final l()Ln2/b;
    .locals 4

    .line 1
    iget-object v0, p0, Lx2/V$e;->e:Ln2/b;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lx2/V$e;->c:Landroid/view/WindowInsets;

    .line 6
    .line 7
    invoke-virtual {v0}, Landroid/view/WindowInsets;->getSystemWindowInsetLeft()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    invoke-virtual {v0}, Landroid/view/WindowInsets;->getSystemWindowInsetTop()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    invoke-virtual {v0}, Landroid/view/WindowInsets;->getSystemWindowInsetRight()I

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    invoke-virtual {v0}, Landroid/view/WindowInsets;->getSystemWindowInsetBottom()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    invoke-static {v1, v2, v3, v0}, Ln2/b;->a(IIII)Ln2/b;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iput-object v0, p0, Lx2/V$e;->e:Ln2/b;

    .line 28
    .line 29
    :cond_0
    iget-object p0, p0, Lx2/V$e;->e:Ln2/b;

    .line 30
    .line 31
    return-object p0
.end method

.method public n(IIII)Lx2/V;
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, Lx2/V$e;->c:Landroid/view/WindowInsets;

    .line 3
    .line 4
    invoke-static {v0, v1}, Lx2/V;->h(Landroid/view/View;Landroid/view/WindowInsets;)Lx2/V;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 9
    .line 10
    const/16 v2, 0x22

    .line 11
    .line 12
    if-lt v1, v2, :cond_0

    .line 13
    .line 14
    new-instance v1, Lx2/V$c;

    .line 15
    .line 16
    invoke-direct {v1, v0}, Lx2/V$c;-><init>(Lx2/V;)V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v1, Lx2/V$b;

    .line 21
    .line 22
    invoke-direct {v1, v0}, Lx2/V$b;-><init>(Lx2/V;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    invoke-virtual {p0}, Lx2/V$e;->l()Ln2/b;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-static {v0, p1, p2, p3, p4}, Lx2/V;->e(Ln2/b;IIII)Ln2/b;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v1, v0}, Lx2/V$d;->f(Ln2/b;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0}, Lx2/V$k;->j()Ln2/b;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    invoke-static {p0, p1, p2, p3, p4}, Lx2/V;->e(Ln2/b;IIII)Ln2/b;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    invoke-virtual {v1, p0}, Lx2/V$d;->d(Ln2/b;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v1}, Lx2/V$d;->b()Lx2/V;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    return-object p0
.end method

.method public p()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lx2/V$e;->c:Landroid/view/WindowInsets;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/view/WindowInsets;->isRound()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public q(I)Z
    .locals 3
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "WrongConstant"
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    move v1, v0

    .line 3
    :goto_0
    const/16 v2, 0x200

    .line 4
    .line 5
    if-gt v1, v2, :cond_2

    .line 6
    .line 7
    and-int v2, p1, v1

    .line 8
    .line 9
    if-nez v2, :cond_0

    .line 10
    .line 11
    goto :goto_1

    .line 12
    :cond_0
    invoke-virtual {p0, v1}, Lx2/V$e;->z(I)Z

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    if-nez v2, :cond_1

    .line 17
    .line 18
    const/4 p0, 0x0

    .line 19
    return p0

    .line 20
    :cond_1
    :goto_1
    shl-int/lit8 v1, v1, 0x1

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_2
    return v0
.end method

.method public r([Ln2/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lx2/V$e;->d:[Ln2/b;

    .line 2
    .line 3
    return-void
.end method

.method public s(Ln2/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lx2/V$e;->g:Ln2/b;

    .line 2
    .line 3
    return-void
.end method

.method public t(Lx2/V;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lx2/V$e;->f:Lx2/V;

    .line 2
    .line 3
    return-void
.end method

.method public u(I)V
    .locals 0

    .line 1
    iput p1, p0, Lx2/V$e;->h:I

    .line 2
    .line 3
    return-void
.end method

.method public w(IZ)Ln2/b;
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    sget-object v1, Ln2/b;->e:Ln2/b;

    .line 3
    .line 4
    const/4 v2, 0x0

    .line 5
    if-eq p1, v0, :cond_10

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    const/4 v3, 0x2

    .line 9
    if-eq p1, v3, :cond_b

    .line 10
    .line 11
    const/16 p2, 0x8

    .line 12
    .line 13
    if-eq p1, p2, :cond_6

    .line 14
    .line 15
    const/16 p2, 0x10

    .line 16
    .line 17
    if-eq p1, p2, :cond_5

    .line 18
    .line 19
    const/16 p2, 0x20

    .line 20
    .line 21
    if-eq p1, p2, :cond_4

    .line 22
    .line 23
    const/16 p2, 0x40

    .line 24
    .line 25
    if-eq p1, p2, :cond_3

    .line 26
    .line 27
    const/16 p2, 0x80

    .line 28
    .line 29
    if-eq p1, p2, :cond_0

    .line 30
    .line 31
    return-object v1

    .line 32
    :cond_0
    iget-object p1, p0, Lx2/V$e;->f:Lx2/V;

    .line 33
    .line 34
    if-eqz p1, :cond_1

    .line 35
    .line 36
    iget-object p0, p1, Lx2/V;->a:Lx2/V$k;

    .line 37
    .line 38
    invoke-virtual {p0}, Lx2/V$k;->f()Lx2/e;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    goto :goto_0

    .line 43
    :cond_1
    invoke-virtual {p0}, Lx2/V$k;->f()Lx2/e;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    :goto_0
    if-eqz p0, :cond_2

    .line 48
    .line 49
    iget-object p0, p0, Lx2/e;->a:Landroid/view/DisplayCutout;

    .line 50
    .line 51
    invoke-virtual {p0}, Landroid/view/DisplayCutout;->getSafeInsetLeft()I

    .line 52
    .line 53
    .line 54
    move-result p1

    .line 55
    invoke-virtual {p0}, Landroid/view/DisplayCutout;->getSafeInsetTop()I

    .line 56
    .line 57
    .line 58
    move-result p2

    .line 59
    invoke-virtual {p0}, Landroid/view/DisplayCutout;->getSafeInsetRight()I

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    invoke-virtual {p0}, Landroid/view/DisplayCutout;->getSafeInsetBottom()I

    .line 64
    .line 65
    .line 66
    move-result p0

    .line 67
    invoke-static {p1, p2, v0, p0}, Ln2/b;->a(IIII)Ln2/b;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    return-object p0

    .line 72
    :cond_2
    return-object v1

    .line 73
    :cond_3
    invoke-virtual {p0}, Lx2/V$k;->m()Ln2/b;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    return-object p0

    .line 78
    :cond_4
    invoke-virtual {p0}, Lx2/V$k;->i()Ln2/b;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    return-object p0

    .line 83
    :cond_5
    invoke-virtual {p0}, Lx2/V$k;->k()Ln2/b;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    return-object p0

    .line 88
    :cond_6
    iget-object p1, p0, Lx2/V$e;->d:[Ln2/b;

    .line 89
    .line 90
    if-eqz p1, :cond_7

    .line 91
    .line 92
    const/4 p2, 0x3

    .line 93
    aget-object v0, p1, p2

    .line 94
    .line 95
    :cond_7
    if-eqz v0, :cond_8

    .line 96
    .line 97
    return-object v0

    .line 98
    :cond_8
    invoke-virtual {p0}, Lx2/V$e;->l()Ln2/b;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    invoke-direct {p0}, Lx2/V$e;->x()Ln2/b;

    .line 103
    .line 104
    .line 105
    move-result-object p2

    .line 106
    iget p1, p1, Ln2/b;->d:I

    .line 107
    .line 108
    iget v0, p2, Ln2/b;->d:I

    .line 109
    .line 110
    if-le p1, v0, :cond_9

    .line 111
    .line 112
    invoke-static {v2, v2, v2, p1}, Ln2/b;->a(IIII)Ln2/b;

    .line 113
    .line 114
    .line 115
    move-result-object p0

    .line 116
    return-object p0

    .line 117
    :cond_9
    iget-object p1, p0, Lx2/V$e;->g:Ln2/b;

    .line 118
    .line 119
    if-eqz p1, :cond_a

    .line 120
    .line 121
    invoke-virtual {p1, v1}, Ln2/b;->equals(Ljava/lang/Object;)Z

    .line 122
    .line 123
    .line 124
    move-result p1

    .line 125
    if-nez p1, :cond_a

    .line 126
    .line 127
    iget-object p0, p0, Lx2/V$e;->g:Ln2/b;

    .line 128
    .line 129
    iget p0, p0, Ln2/b;->d:I

    .line 130
    .line 131
    iget p1, p2, Ln2/b;->d:I

    .line 132
    .line 133
    if-le p0, p1, :cond_a

    .line 134
    .line 135
    invoke-static {v2, v2, v2, p0}, Ln2/b;->a(IIII)Ln2/b;

    .line 136
    .line 137
    .line 138
    move-result-object p0

    .line 139
    return-object p0

    .line 140
    :cond_a
    return-object v1

    .line 141
    :cond_b
    if-eqz p2, :cond_c

    .line 142
    .line 143
    invoke-direct {p0}, Lx2/V$e;->x()Ln2/b;

    .line 144
    .line 145
    .line 146
    move-result-object p1

    .line 147
    invoke-virtual {p0}, Lx2/V$k;->j()Ln2/b;

    .line 148
    .line 149
    .line 150
    move-result-object p0

    .line 151
    iget p2, p1, Ln2/b;->a:I

    .line 152
    .line 153
    iget v0, p0, Ln2/b;->a:I

    .line 154
    .line 155
    invoke-static {p2, v0}, Ljava/lang/Math;->max(II)I

    .line 156
    .line 157
    .line 158
    move-result p2

    .line 159
    iget v0, p1, Ln2/b;->c:I

    .line 160
    .line 161
    iget v1, p0, Ln2/b;->c:I

    .line 162
    .line 163
    invoke-static {v0, v1}, Ljava/lang/Math;->max(II)I

    .line 164
    .line 165
    .line 166
    move-result v0

    .line 167
    iget p1, p1, Ln2/b;->d:I

    .line 168
    .line 169
    iget p0, p0, Ln2/b;->d:I

    .line 170
    .line 171
    invoke-static {p1, p0}, Ljava/lang/Math;->max(II)I

    .line 172
    .line 173
    .line 174
    move-result p0

    .line 175
    invoke-static {p2, v2, v0, p0}, Ln2/b;->a(IIII)Ln2/b;

    .line 176
    .line 177
    .line 178
    move-result-object p0

    .line 179
    return-object p0

    .line 180
    :cond_c
    iget p1, p0, Lx2/V$e;->h:I

    .line 181
    .line 182
    and-int/2addr p1, v3

    .line 183
    if-eqz p1, :cond_d

    .line 184
    .line 185
    return-object v1

    .line 186
    :cond_d
    invoke-virtual {p0}, Lx2/V$e;->l()Ln2/b;

    .line 187
    .line 188
    .line 189
    move-result-object p1

    .line 190
    iget-object p0, p0, Lx2/V$e;->f:Lx2/V;

    .line 191
    .line 192
    if-eqz p0, :cond_e

    .line 193
    .line 194
    iget-object p0, p0, Lx2/V;->a:Lx2/V$k;

    .line 195
    .line 196
    invoke-virtual {p0}, Lx2/V$k;->j()Ln2/b;

    .line 197
    .line 198
    .line 199
    move-result-object v0

    .line 200
    :cond_e
    iget p0, p1, Ln2/b;->d:I

    .line 201
    .line 202
    if-eqz v0, :cond_f

    .line 203
    .line 204
    iget p2, v0, Ln2/b;->d:I

    .line 205
    .line 206
    invoke-static {p0, p2}, Ljava/lang/Math;->min(II)I

    .line 207
    .line 208
    .line 209
    move-result p0

    .line 210
    :cond_f
    iget p2, p1, Ln2/b;->a:I

    .line 211
    .line 212
    iget p1, p1, Ln2/b;->c:I

    .line 213
    .line 214
    invoke-static {p2, v2, p1, p0}, Ln2/b;->a(IIII)Ln2/b;

    .line 215
    .line 216
    .line 217
    move-result-object p0

    .line 218
    return-object p0

    .line 219
    :cond_10
    if-eqz p2, :cond_11

    .line 220
    .line 221
    invoke-direct {p0}, Lx2/V$e;->x()Ln2/b;

    .line 222
    .line 223
    .line 224
    move-result-object p1

    .line 225
    iget p1, p1, Ln2/b;->b:I

    .line 226
    .line 227
    invoke-virtual {p0}, Lx2/V$e;->l()Ln2/b;

    .line 228
    .line 229
    .line 230
    move-result-object p0

    .line 231
    iget p0, p0, Ln2/b;->b:I

    .line 232
    .line 233
    invoke-static {p1, p0}, Ljava/lang/Math;->max(II)I

    .line 234
    .line 235
    .line 236
    move-result p0

    .line 237
    invoke-static {v2, p0, v2, v2}, Ln2/b;->a(IIII)Ln2/b;

    .line 238
    .line 239
    .line 240
    move-result-object p0

    .line 241
    return-object p0

    .line 242
    :cond_11
    iget p1, p0, Lx2/V$e;->h:I

    .line 243
    .line 244
    and-int/lit8 p1, p1, 0x4

    .line 245
    .line 246
    if-eqz p1, :cond_12

    .line 247
    .line 248
    return-object v1

    .line 249
    :cond_12
    invoke-virtual {p0}, Lx2/V$e;->l()Ln2/b;

    .line 250
    .line 251
    .line 252
    move-result-object p0

    .line 253
    iget p0, p0, Ln2/b;->b:I

    .line 254
    .line 255
    invoke-static {v2, p0, v2, v2}, Ln2/b;->a(IIII)Ln2/b;

    .line 256
    .line 257
    .line 258
    move-result-object p0

    .line 259
    return-object p0
.end method

.method public z(I)Z
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    if-eq p1, v1, :cond_1

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    if-eq p1, v2, :cond_1

    .line 7
    .line 8
    const/4 v2, 0x4

    .line 9
    if-eq p1, v2, :cond_0

    .line 10
    .line 11
    const/16 v2, 0x8

    .line 12
    .line 13
    if-eq p1, v2, :cond_1

    .line 14
    .line 15
    const/16 v2, 0x80

    .line 16
    .line 17
    if-eq p1, v2, :cond_1

    .line 18
    .line 19
    return v1

    .line 20
    :cond_0
    return v0

    .line 21
    :cond_1
    invoke-virtual {p0, p1, v0}, Lx2/V$e;->w(IZ)Ln2/b;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    sget-object p1, Ln2/b;->e:Ln2/b;

    .line 26
    .line 27
    invoke-virtual {p0, p1}, Ln2/b;->equals(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result p0

    .line 31
    xor-int/2addr p0, v1

    .line 32
    return p0
.end method
