.class public final LX/F;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LW/L;


# instance fields
.field public final a:LX/d;

.field public final b:LX/C;

.field public final c:LW/z0;


# direct methods
.method public constructor <init>(LX/d;LX/C;LW/z0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LX/F;->a:LX/d;

    .line 5
    .line 6
    iput-object p2, p0, LX/F;->b:LX/C;

    .line 7
    .line 8
    iput-object p3, p0, LX/F;->c:LW/z0;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;)I
    .locals 0

    .line 1
    iget-object p0, p0, LX/F;->c:LW/z0;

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
    instance-of v0, p1, LX/F;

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
    check-cast p1, LX/F;

    .line 12
    .line 13
    iget-object p1, p1, LX/F;->b:LX/C;

    .line 14
    .line 15
    iget-object p0, p0, LX/F;->b:LX/C;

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
    iget-object v0, p0, LX/F;->c:LW/z0;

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
    iget-object p0, p0, LX/F;->b:LX/C;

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

.method public final getItemCount()I
    .locals 0

    .line 1
    iget-object p0, p0, LX/F;->b:LX/C;

    .line 2
    .line 3
    invoke-virtual {p0}, LX/C;->i()LW/y0;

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
    .locals 7

    .line 1
    const v0, -0x479b9c4d

    .line 2
    .line 3
    .line 4
    invoke-interface {p3, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object v5

    .line 8
    invoke-virtual {v5, p1}, Lz0/q;->e(I)Z

    .line 9
    .line 10
    .line 11
    move-result p3

    .line 12
    if-eqz p3, :cond_0

    .line 13
    .line 14
    const/4 p3, 0x4

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p3, 0x2

    .line 17
    :goto_0
    or-int/2addr p3, p4

    .line 18
    invoke-virtual {v5, p2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    const/16 v0, 0x20

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_1
    const/16 v0, 0x10

    .line 28
    .line 29
    :goto_1
    or-int/2addr p3, v0

    .line 30
    invoke-virtual {v5, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-eqz v0, :cond_2

    .line 35
    .line 36
    const/16 v0, 0x100

    .line 37
    .line 38
    goto :goto_2

    .line 39
    :cond_2
    const/16 v0, 0x80

    .line 40
    .line 41
    :goto_2
    or-int/2addr p3, v0

    .line 42
    and-int/lit16 v0, p3, 0x93

    .line 43
    .line 44
    const/16 v1, 0x92

    .line 45
    .line 46
    const/4 v2, 0x1

    .line 47
    if-eq v0, v1, :cond_3

    .line 48
    .line 49
    move v0, v2

    .line 50
    goto :goto_3

    .line 51
    :cond_3
    const/4 v0, 0x0

    .line 52
    :goto_3
    and-int/lit8 v1, p3, 0x1

    .line 53
    .line 54
    invoke-virtual {v5, v1, v0}, Lz0/q;->s(IZ)Z

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    if-eqz v0, :cond_4

    .line 59
    .line 60
    iget-object v0, p0, LX/F;->a:LX/d;

    .line 61
    .line 62
    iget-object v3, v0, LX/U;->C:LW/e0;

    .line 63
    .line 64
    new-instance v0, LX/D;

    .line 65
    .line 66
    invoke-direct {v0, p0, p1}, LX/D;-><init>(LX/F;I)V

    .line 67
    .line 68
    .line 69
    const v1, 0x441527a7

    .line 70
    .line 71
    .line 72
    invoke-static {v1, v2, v0, v5}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 73
    .line 74
    .line 75
    move-result-object v4

    .line 76
    shr-int/lit8 v0, p3, 0x3

    .line 77
    .line 78
    and-int/lit8 v0, v0, 0xe

    .line 79
    .line 80
    or-int/lit16 v0, v0, 0xc00

    .line 81
    .line 82
    shl-int/lit8 p3, p3, 0x3

    .line 83
    .line 84
    and-int/lit8 p3, p3, 0x70

    .line 85
    .line 86
    or-int v6, v0, p3

    .line 87
    .line 88
    move v2, p1

    .line 89
    move-object v1, p2

    .line 90
    invoke-static/range {v1 .. v6}, LE0/x;->g(Ljava/lang/Object;ILW/e0;LH0/h;Lz0/n;I)V

    .line 91
    .line 92
    .line 93
    goto :goto_4

    .line 94
    :cond_4
    move v2, p1

    .line 95
    move-object v1, p2

    .line 96
    invoke-virtual {v5}, Lz0/q;->I()V

    .line 97
    .line 98
    .line 99
    :goto_4
    invoke-virtual {v5}, Lz0/q;->a0()Lz0/S0;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    if-eqz p1, :cond_5

    .line 104
    .line 105
    new-instance p2, LX/E;

    .line 106
    .line 107
    invoke-direct {p2, p0, v2, v1, p4}, LX/E;-><init>(LX/F;ILjava/lang/Object;I)V

    .line 108
    .line 109
    .line 110
    iput-object p2, p1, Lz0/S0;->d:Loi/p;

    .line 111
    .line 112
    :cond_5
    return-void
.end method

.method public final hashCode()I
    .locals 0

    .line 1
    iget-object p0, p0, LX/F;->b:LX/C;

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
