.class public final synthetic LU3/p;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/util/Comparator;


# virtual methods
.method public final compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 6

    .line 1
    check-cast p1, LU3/n$h;

    .line 2
    .line 3
    check-cast p2, LU3/n$h;

    .line 4
    .line 5
    iget-boolean p0, p1, LU3/n$h;->e:Z

    .line 6
    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    iget-boolean p0, p1, LU3/n$h;->h:Z

    .line 10
    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    sget-object p0, LU3/n;->k:LUf/j0;

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    sget-object p0, LU3/n;->k:LUf/j0;

    .line 17
    .line 18
    invoke-virtual {p0}, LUf/j0;->a()LUf/j0;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    :goto_0
    iget-object v0, p1, LU3/n$g;->d:Lz3/r;

    .line 23
    .line 24
    iget-object v0, v0, Lz3/r;->Q:Ljava/lang/String;

    .line 25
    .line 26
    iget-object v1, p2, LU3/n$g;->d:Lz3/r;

    .line 27
    .line 28
    iget-object v1, v1, Lz3/r;->Q:Ljava/lang/String;

    .line 29
    .line 30
    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    if-eqz v2, :cond_1

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_1
    const-string v2, "PQ"

    .line 38
    .line 39
    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    if-nez v3, :cond_5

    .line 44
    .line 45
    const-string v3, "HLG"

    .line 46
    .line 47
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    if-eqz v0, :cond_2

    .line 52
    .line 53
    goto :goto_3

    .line 54
    :cond_2
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    if-nez v0, :cond_4

    .line 59
    .line 60
    invoke-virtual {v3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    if-eqz v0, :cond_3

    .line 65
    .line 66
    goto :goto_2

    .line 67
    :cond_3
    :goto_1
    const/4 v0, 0x0

    .line 68
    goto :goto_4

    .line 69
    :cond_4
    :goto_2
    const/4 v0, -0x1

    .line 70
    goto :goto_4

    .line 71
    :cond_5
    :goto_3
    const/4 v0, 0x1

    .line 72
    :goto_4
    invoke-static {v0}, LUf/v$a;->f(I)LUf/v;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    iget-object v1, p1, LU3/n$h;->f:LU3/n$d;

    .line 77
    .line 78
    iget-boolean v1, v1, Lz3/P;->F:Z

    .line 79
    .line 80
    iget v2, p1, LU3/n$h;->k:I

    .line 81
    .line 82
    iget v3, p2, LU3/n$h;->k:I

    .line 83
    .line 84
    if-eqz v1, :cond_6

    .line 85
    .line 86
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 91
    .line 92
    .line 93
    move-result-object v4

    .line 94
    sget-object v5, LU3/n;->k:LUf/j0;

    .line 95
    .line 96
    invoke-virtual {v5}, LUf/j0;->a()LUf/j0;

    .line 97
    .line 98
    .line 99
    move-result-object v5

    .line 100
    invoke-virtual {v0, v1, v4, v5}, LUf/v;->b(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/Comparator;)LUf/v;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    :cond_6
    iget-boolean v1, p1, LU3/n$h;->a0:Z

    .line 105
    .line 106
    iget-boolean v4, p2, LU3/n$h;->a0:Z

    .line 107
    .line 108
    invoke-virtual {v0, v1, v4}, LUf/v;->c(ZZ)LUf/v;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    iget v1, p1, LU3/n$h;->l:I

    .line 113
    .line 114
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 115
    .line 116
    .line 117
    move-result-object v1

    .line 118
    iget v4, p2, LU3/n$h;->l:I

    .line 119
    .line 120
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 121
    .line 122
    .line 123
    move-result-object v4

    .line 124
    invoke-virtual {v0, v1, v4, p0}, LUf/v;->b(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/Comparator;)LUf/v;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    iget-boolean v1, p1, LU3/n$h;->W:Z

    .line 129
    .line 130
    if-eqz v1, :cond_7

    .line 131
    .line 132
    iget-boolean v1, p1, LU3/n$h;->Y:Z

    .line 133
    .line 134
    if-eqz v1, :cond_7

    .line 135
    .line 136
    iget v1, p1, LU3/n$h;->Z:I

    .line 137
    .line 138
    iget v4, p2, LU3/n$h;->Z:I

    .line 139
    .line 140
    invoke-virtual {v0, v1, v4}, LUf/v;->a(II)LUf/v;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    :cond_7
    iget-boolean p1, p1, LU3/n$h;->X:Z

    .line 145
    .line 146
    iget-boolean p2, p2, LU3/n$h;->X:Z

    .line 147
    .line 148
    invoke-virtual {v0, p1, p2}, LUf/v;->c(ZZ)LUf/v;

    .line 149
    .line 150
    .line 151
    move-result-object p1

    .line 152
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 153
    .line 154
    .line 155
    move-result-object p2

    .line 156
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 157
    .line 158
    .line 159
    move-result-object v0

    .line 160
    invoke-virtual {p1, p2, v0, p0}, LUf/v;->b(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/Comparator;)LUf/v;

    .line 161
    .line 162
    .line 163
    move-result-object p0

    .line 164
    invoke-virtual {p0}, LUf/v;->e()I

    .line 165
    .line 166
    .line 167
    move-result p0

    .line 168
    return p0
.end method
