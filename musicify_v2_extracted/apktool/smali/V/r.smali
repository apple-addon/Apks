.class public final LV/r;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LV/o;


# instance fields
.field public final a:LV/Z;

.field public final b:LV/m;

.field public final c:LW/z0;


# direct methods
.method public constructor <init>(LV/Z;LV/m;LW/z0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LV/r;->a:LV/Z;

    .line 5
    .line 6
    iput-object p2, p0, LV/r;->b:LV/m;

    .line 7
    .line 8
    iput-object p3, p0, LV/r;->c:LW/z0;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a()LW/N;
    .locals 0

    .line 1
    iget-object p0, p0, LV/r;->c:LW/z0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final b(Ljava/lang/Object;)I
    .locals 0

    .line 1
    iget-object p0, p0, LV/r;->c:LW/z0;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LW/z0;->b(Ljava/lang/Object;)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final c()LF/A;
    .locals 0

    .line 1
    iget-object p0, p0, LV/r;->b:LV/m;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    sget-object p0, LF/j;->a:LF/A;

    .line 7
    .line 8
    return-object p0
.end method

.method public final d(I)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object p0, p0, LV/r;->b:LV/m;

    .line 2
    .line 3
    invoke-virtual {p0}, LV/m;->i()LW/y0;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0, p1}, LW/y0;->b(I)LW/g;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    iget v0, p0, LW/g;->a:I

    .line 12
    .line 13
    sub-int/2addr p1, v0

    .line 14
    iget-object p0, p0, LW/g;->c:LW/r$a;

    .line 15
    .line 16
    invoke-interface {p0}, LW/r$a;->getType()Loi/l;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-interface {p0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    if-ne p0, p1, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x1

    .line 4
    return p0

    .line 5
    :cond_0
    instance-of v0, p1, LV/r;

    .line 6
    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    const/4 p0, 0x0

    .line 10
    return p0

    .line 11
    :cond_1
    check-cast p1, LV/r;

    .line 12
    .line 13
    iget-object p1, p1, LV/r;->b:LV/m;

    .line 14
    .line 15
    iget-object p0, p0, LV/r;->b:LV/m;

    .line 16
    .line 17
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    return p0
.end method

.method public final f(I)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LV/r;->c:LW/z0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LW/z0;->a(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object p0, p0, LV/r;->b:LV/m;

    .line 10
    .line 11
    invoke-virtual {p0, p1}, LW/r;->j(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0

    .line 16
    :cond_0
    return-object v0
.end method

.method public final g()LV/S;
    .locals 0

    .line 1
    iget-object p0, p0, LV/r;->b:LV/m;

    .line 2
    .line 3
    iget-object p0, p0, LV/m;->a:LV/S;

    .line 4
    .line 5
    return-object p0
.end method

.method public final getItemCount()I
    .locals 0

    .line 1
    iget-object p0, p0, LV/r;->b:LV/m;

    .line 2
    .line 3
    invoke-virtual {p0}, LV/m;->i()LW/y0;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    iget p0, p0, LW/y0;->b:I

    .line 8
    .line 9
    return p0
.end method

.method public final h(ILjava/lang/Object;Lz0/n;I)V
    .locals 9

    .line 1
    const v0, 0x5905c824

    .line 2
    .line 3
    .line 4
    invoke-interface {p3, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object v6

    .line 8
    invoke-virtual {v6, p1}, Lz0/q;->e(I)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    const/4 v0, 0x4

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x2

    .line 17
    :goto_0
    or-int/2addr v0, p4

    .line 18
    invoke-virtual {v6, p2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v4

    .line 22
    if-eqz v4, :cond_1

    .line 23
    .line 24
    const/16 v4, 0x20

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_1
    const/16 v4, 0x10

    .line 28
    .line 29
    :goto_1
    or-int/2addr v0, v4

    .line 30
    invoke-virtual {v6, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v4

    .line 34
    if-eqz v4, :cond_2

    .line 35
    .line 36
    const/16 v4, 0x100

    .line 37
    .line 38
    goto :goto_2

    .line 39
    :cond_2
    const/16 v4, 0x80

    .line 40
    .line 41
    :goto_2
    or-int/2addr v0, v4

    .line 42
    and-int/lit16 v4, v0, 0x93

    .line 43
    .line 44
    const/16 v5, 0x92

    .line 45
    .line 46
    const/4 v7, 0x1

    .line 47
    if-eq v4, v5, :cond_3

    .line 48
    .line 49
    move v4, v7

    .line 50
    goto :goto_3

    .line 51
    :cond_3
    const/4 v4, 0x0

    .line 52
    :goto_3
    and-int/lit8 v5, v0, 0x1

    .line 53
    .line 54
    invoke-virtual {v6, v5, v4}, Lz0/q;->s(IZ)Z

    .line 55
    .line 56
    .line 57
    move-result v4

    .line 58
    if-eqz v4, :cond_4

    .line 59
    .line 60
    iget-object v4, p0, LV/r;->a:LV/Z;

    .line 61
    .line 62
    iget-object v4, v4, LV/Z;->q:LW/e0;

    .line 63
    .line 64
    new-instance v5, LV/p;

    .line 65
    .line 66
    const/4 v8, 0x0

    .line 67
    invoke-direct {v5, p1, v8, p0}, LV/p;-><init>(IILjava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    const v8, 0x2b48c518

    .line 71
    .line 72
    .line 73
    invoke-static {v8, v7, v5, v6}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 74
    .line 75
    .line 76
    move-result-object v5

    .line 77
    shr-int/lit8 v7, v0, 0x3

    .line 78
    .line 79
    and-int/lit8 v7, v7, 0xe

    .line 80
    .line 81
    or-int/lit16 v7, v7, 0xc00

    .line 82
    .line 83
    shl-int/lit8 v0, v0, 0x3

    .line 84
    .line 85
    and-int/lit8 v0, v0, 0x70

    .line 86
    .line 87
    or-int/2addr v7, v0

    .line 88
    move v3, p1

    .line 89
    move-object v2, p2

    .line 90
    invoke-static/range {v2 .. v7}, LE0/x;->g(Ljava/lang/Object;ILW/e0;LH0/h;Lz0/n;I)V

    .line 91
    .line 92
    .line 93
    goto :goto_4

    .line 94
    :cond_4
    invoke-virtual {v6}, Lz0/q;->I()V

    .line 95
    .line 96
    .line 97
    :goto_4
    invoke-virtual {v6}, Lz0/q;->a0()Lz0/S0;

    .line 98
    .line 99
    .line 100
    move-result-object v6

    .line 101
    if-eqz v6, :cond_5

    .line 102
    .line 103
    new-instance v0, LV/q;

    .line 104
    .line 105
    const/4 v5, 0x0

    .line 106
    move-object v1, p0

    .line 107
    move v2, p1

    .line 108
    move-object v3, p2

    .line 109
    move v4, p4

    .line 110
    invoke-direct/range {v0 .. v5}, LV/q;-><init>(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 111
    .line 112
    .line 113
    iput-object v0, v6, Lz0/S0;->d:Loi/p;

    .line 114
    .line 115
    :cond_5
    return-void
.end method

.method public final hashCode()I
    .locals 0

    .line 1
    iget-object p0, p0, LV/r;->b:LV/m;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method
