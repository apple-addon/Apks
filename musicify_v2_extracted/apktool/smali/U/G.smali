.class public final LU/G;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LW/j0;
.implements LO/O0;


# instance fields
.field public final synthetic a:LO/O0;

.field public final synthetic b:LU/L;


# direct methods
.method public constructor <init>(LO/O0;LU/L;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LU/G;->b:LU/L;

    .line 5
    .line 6
    iput-object p1, p0, LU/G;->a:LO/O0;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a()I
    .locals 0

    .line 1
    iget-object p0, p0, LU/G;->b:LU/L;

    .line 2
    .line 3
    invoke-virtual {p0}, LU/L;->j()LU/w;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-interface {p0}, LU/w;->h()Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-static {p0}, Lbi/v;->m0(Ljava/util/List;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    check-cast p0, LU/l;

    .line 16
    .line 17
    if-eqz p0, :cond_0

    .line 18
    .line 19
    invoke-interface {p0}, LU/l;->getIndex()I

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    return p0

    .line 24
    :cond_0
    const/4 p0, 0x0

    .line 25
    return p0
.end method

.method public final b(I)I
    .locals 5

    .line 1
    iget-object v0, p0, LU/G;->b:LU/L;

    .line 2
    .line 3
    invoke-virtual {v0}, LU/L;->j()LU/w;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-interface {v1}, LU/w;->h()Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    const/4 v3, 0x0

    .line 16
    if-eqz v2, :cond_0

    .line 17
    .line 18
    goto :goto_2

    .line 19
    :cond_0
    invoke-virtual {v0}, LU/L;->h()I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    invoke-virtual {p0}, LU/G;->a()I

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    if-gt p1, p0, :cond_4

    .line 28
    .line 29
    if-gt v2, p1, :cond_4

    .line 30
    .line 31
    invoke-interface {v1}, LU/w;->h()Ljava/util/List;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    move-object v0, p0

    .line 36
    check-cast v0, Ljava/util/Collection;

    .line 37
    .line 38
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    move v1, v3

    .line 43
    :goto_0
    if-ge v1, v0, :cond_2

    .line 44
    .line 45
    invoke-interface {p0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    move-object v4, v2

    .line 50
    check-cast v4, LU/l;

    .line 51
    .line 52
    invoke-interface {v4}, LU/l;->getIndex()I

    .line 53
    .line 54
    .line 55
    move-result v4

    .line 56
    if-ne v4, p1, :cond_1

    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_2
    const/4 v2, 0x0

    .line 63
    :goto_1
    check-cast v2, LU/l;

    .line 64
    .line 65
    if-eqz v2, :cond_3

    .line 66
    .line 67
    invoke-interface {v2}, LU/l;->a()I

    .line 68
    .line 69
    .line 70
    move-result p0

    .line 71
    return p0

    .line 72
    :cond_3
    :goto_2
    return v3

    .line 73
    :cond_4
    invoke-static {v1}, LBh/b;->l(LU/w;)I

    .line 74
    .line 75
    .line 76
    move-result p0

    .line 77
    invoke-virtual {v0}, LU/L;->h()I

    .line 78
    .line 79
    .line 80
    move-result v1

    .line 81
    sub-int/2addr p1, v1

    .line 82
    mul-int/2addr p1, p0

    .line 83
    invoke-virtual {v0}, LU/L;->i()I

    .line 84
    .line 85
    .line 86
    move-result p0

    .line 87
    sub-int/2addr p1, p0

    .line 88
    return p1
.end method

.method public final c(F)F
    .locals 0

    .line 1
    iget-object p0, p0, LU/G;->a:LO/O0;

    .line 2
    .line 3
    invoke-interface {p0, p1}, LO/O0;->c(F)F

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final d(I)V
    .locals 2

    .line 1
    iget-object p0, p0, LU/G;->b:LU/L;

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    const/4 v1, 0x0

    .line 5
    invoke-virtual {p0, p1, v1, v0}, LU/L;->l(IIZ)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final getItemCount()I
    .locals 0

    .line 1
    iget-object p0, p0, LU/G;->b:LU/L;

    .line 2
    .line 3
    invoke-virtual {p0}, LU/L;->j()LU/w;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-interface {p0}, LU/w;->k()I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public final t()I
    .locals 0

    .line 1
    iget-object p0, p0, LU/G;->b:LU/L;

    .line 2
    .line 3
    invoke-virtual {p0}, LU/L;->i()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final u()I
    .locals 0

    .line 1
    iget-object p0, p0, LU/G;->b:LU/L;

    .line 2
    .line 3
    invoke-virtual {p0}, LU/L;->h()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method
