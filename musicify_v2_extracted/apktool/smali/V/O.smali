.class public final LV/O;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LW/j0;
.implements LO/O0;


# instance fields
.field public final synthetic a:LO/O0;

.field public final synthetic b:LV/Z;


# direct methods
.method public constructor <init>(LO/O0;LV/Z;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LV/O;->b:LV/Z;

    .line 5
    .line 6
    iput-object p1, p0, LV/O;->a:LO/O0;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a()I
    .locals 0

    .line 1
    iget-object p0, p0, LV/O;->b:LV/Z;

    .line 2
    .line 3
    invoke-virtual {p0}, LV/Z;->i()LV/E;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-interface {p0}, LV/E;->h()Ljava/util/List;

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
    check-cast p0, LV/n;

    .line 16
    .line 17
    if-eqz p0, :cond_0

    .line 18
    .line 19
    invoke-interface {p0}, LV/n;->getIndex()I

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
    .locals 7

    .line 1
    iget-object v0, p0, LV/O;->b:LV/Z;

    .line 2
    .line 3
    invoke-virtual {v0}, LV/Z;->i()LV/E;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-interface {v1}, LV/E;->h()Ljava/util/List;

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
    goto :goto_3

    .line 19
    :cond_0
    invoke-virtual {v0}, LV/Z;->g()I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    invoke-virtual {p0}, LV/O;->a()I

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    if-gt p1, p0, :cond_6

    .line 28
    .line 29
    if-gt v2, p1, :cond_6

    .line 30
    .line 31
    invoke-interface {v1}, LV/E;->h()Ljava/util/List;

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
    move v2, v3

    .line 43
    :goto_0
    const/4 v4, 0x0

    .line 44
    if-ge v2, v0, :cond_2

    .line 45
    .line 46
    invoke-interface {p0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v5

    .line 50
    move-object v6, v5

    .line 51
    check-cast v6, LV/n;

    .line 52
    .line 53
    invoke-interface {v6}, LV/n;->getIndex()I

    .line 54
    .line 55
    .line 56
    move-result v6

    .line 57
    if-ne v6, p1, :cond_1

    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_2
    move-object v5, v4

    .line 64
    :goto_1
    check-cast v5, LV/n;

    .line 65
    .line 66
    invoke-interface {v1}, LV/E;->a()LO/D0;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    sget-object p1, LO/D0;->Vertical:LO/D0;

    .line 71
    .line 72
    if-ne p0, p1, :cond_3

    .line 73
    .line 74
    if-eqz v5, :cond_4

    .line 75
    .line 76
    invoke-interface {v5}, LV/n;->d()J

    .line 77
    .line 78
    .line 79
    move-result-wide p0

    .line 80
    const-wide v0, 0xffffffffL

    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    and-long/2addr p0, v0

    .line 86
    long-to-int p0, p0

    .line 87
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 88
    .line 89
    .line 90
    move-result-object v4

    .line 91
    goto :goto_2

    .line 92
    :cond_3
    if-eqz v5, :cond_4

    .line 93
    .line 94
    invoke-interface {v5}, LV/n;->d()J

    .line 95
    .line 96
    .line 97
    move-result-wide p0

    .line 98
    const/16 v0, 0x20

    .line 99
    .line 100
    shr-long/2addr p0, v0

    .line 101
    long-to-int p0, p0

    .line 102
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 103
    .line 104
    .line 105
    move-result-object v4

    .line 106
    :cond_4
    :goto_2
    if-eqz v4, :cond_5

    .line 107
    .line 108
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 109
    .line 110
    .line 111
    move-result p0

    .line 112
    return p0

    .line 113
    :cond_5
    :goto_3
    return v3

    .line 114
    :cond_6
    iget-object p0, v0, LV/Z;->e:Lz0/C0;

    .line 115
    .line 116
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object p0

    .line 120
    check-cast p0, LV/H;

    .line 121
    .line 122
    iget p0, p0, LV/H;->j:I

    .line 123
    .line 124
    invoke-static {v1}, Lcom/apple/android/music/library3/X0;->i(LV/E;)I

    .line 125
    .line 126
    .line 127
    move-result v1

    .line 128
    invoke-virtual {v0}, LV/Z;->g()I

    .line 129
    .line 130
    .line 131
    move-result v2

    .line 132
    const/4 v4, 0x1

    .line 133
    if-ge p1, v2, :cond_7

    .line 134
    .line 135
    move v3, v4

    .line 136
    :cond_7
    invoke-virtual {v0}, LV/Z;->g()I

    .line 137
    .line 138
    .line 139
    move-result v2

    .line 140
    sub-int/2addr p1, v2

    .line 141
    add-int/lit8 v2, p0, -0x1

    .line 142
    .line 143
    if-eqz v3, :cond_8

    .line 144
    .line 145
    const/4 v4, -0x1

    .line 146
    :cond_8
    mul-int/2addr v2, v4

    .line 147
    add-int/2addr v2, p1

    .line 148
    div-int/2addr v2, p0

    .line 149
    mul-int/2addr v2, v1

    .line 150
    invoke-virtual {v0}, LV/Z;->h()I

    .line 151
    .line 152
    .line 153
    move-result p0

    .line 154
    sub-int/2addr v2, p0

    .line 155
    return v2
.end method

.method public final c(F)F
    .locals 0

    .line 1
    iget-object p0, p0, LV/O;->a:LO/O0;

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
    iget-object p0, p0, LV/O;->b:LV/Z;

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    const/4 v1, 0x0

    .line 5
    invoke-virtual {p0, p1, v1, v0}, LV/Z;->j(IIZ)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final getItemCount()I
    .locals 0

    .line 1
    iget-object p0, p0, LV/O;->b:LV/Z;

    .line 2
    .line 3
    invoke-virtual {p0}, LV/Z;->i()LV/E;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-interface {p0}, LV/E;->k()I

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
    iget-object p0, p0, LV/O;->b:LV/Z;

    .line 2
    .line 3
    invoke-virtual {p0}, LV/Z;->h()I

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
    iget-object p0, p0, LV/O;->b:LV/Z;

    .line 2
    .line 3
    invoke-virtual {p0}, LV/Z;->g()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method
