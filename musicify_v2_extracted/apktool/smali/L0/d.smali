.class public final LL0/d;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Ljava/lang/Object;)Ljava/lang/String;
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 7
    .line 8
    .line 9
    const-string p0, " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it to rememberSaveable()."

    .line 10
    .line 11
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method public static final b([Ljava/lang/Object;LL0/u;Loi/a;Lz0/n;I)Ljava/lang/Object;
    .locals 7

    .line 1
    array-length v0, p0

    .line 2
    invoke-static {p0, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    shl-int/lit8 p0, p4, 0x3

    .line 7
    .line 8
    and-int/lit16 p0, p0, 0x1c00

    .line 9
    .line 10
    const/16 p4, 0x180

    .line 11
    .line 12
    or-int v5, p4, p0

    .line 13
    .line 14
    const/4 v6, 0x0

    .line 15
    move-object v2, p1

    .line 16
    move-object v3, p2

    .line 17
    move-object v4, p3

    .line 18
    invoke-static/range {v1 .. v6}, LL0/d;->c([Ljava/lang/Object;LL0/u;Loi/a;Lz0/n;II)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method

.method public static final c([Ljava/lang/Object;LL0/u;Loi/a;Lz0/n;II)Ljava/lang/Object;
    .locals 7
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    and-int/lit8 p5, p5, 0x2

    .line 2
    .line 3
    if-eqz p5, :cond_0

    .line 4
    .line 5
    sget-object p1, LL0/v;->a:LL0/u;

    .line 6
    .line 7
    :cond_0
    move-object v1, p1

    .line 8
    invoke-interface {p3}, Lz0/n;->m()J

    .line 9
    .line 10
    .line 11
    move-result-wide v2

    .line 12
    const/16 p1, 0x24

    .line 13
    .line 14
    invoke-static {p1}, LGj/a;->h(I)V

    .line 15
    .line 16
    .line 17
    invoke-static {v2, v3, p1}, Ljava/lang/Long;->toString(JI)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    const-string p1, "toString(...)"

    .line 22
    .line 23
    invoke-static {v3, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string p1, "null cannot be cast to non-null type androidx.compose.runtime.saveable.Saver<T of androidx.compose.runtime.saveable.RememberSaveableKt.rememberSaveable, kotlin.Any>"

    .line 27
    .line 28
    invoke-static {v1, p1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    sget-object p1, LL0/q;->a:Lz0/E1;

    .line 32
    .line 33
    invoke-interface {p3, p1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    move-object v2, p1

    .line 38
    check-cast v2, LL0/n;

    .line 39
    .line 40
    invoke-interface {p3}, Lz0/n;->A()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    sget-object p5, Lz0/n$a;->a:Lz0/n$a$a;

    .line 45
    .line 46
    const/4 v6, 0x0

    .line 47
    if-ne p1, p5, :cond_3

    .line 48
    .line 49
    if-eqz v2, :cond_1

    .line 50
    .line 51
    invoke-interface {v2, v3}, LL0/n;->d(Ljava/lang/String;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    if-eqz p1, :cond_1

    .line 56
    .line 57
    iget-object v0, v1, LL0/u;->b:Ljava/lang/Object;

    .line 58
    .line 59
    check-cast v0, Loi/l;

    .line 60
    .line 61
    invoke-interface {v0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    goto :goto_0

    .line 66
    :cond_1
    move-object p1, v6

    .line 67
    :goto_0
    if-nez p1, :cond_2

    .line 68
    .line 69
    invoke-interface {p2}, Loi/a;->invoke()Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    :cond_2
    move-object v4, p1

    .line 74
    new-instance v0, LL0/e;

    .line 75
    .line 76
    move-object v5, p0

    .line 77
    invoke-direct/range {v0 .. v5}, LL0/e;-><init>(LL0/s;LL0/n;Ljava/lang/String;Ljava/lang/Object;[Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    invoke-interface {p3, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    move-object p1, v0

    .line 84
    goto :goto_1

    .line 85
    :cond_3
    move-object v5, p0

    .line 86
    :goto_1
    check-cast p1, LL0/e;

    .line 87
    .line 88
    iget-object p0, p1, LL0/e;->e:[Ljava/lang/Object;

    .line 89
    .line 90
    invoke-static {v5, p0}, Ljava/util/Arrays;->equals([Ljava/lang/Object;[Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result p0

    .line 94
    if-eqz p0, :cond_4

    .line 95
    .line 96
    iget-object v6, p1, LL0/e;->d:Ljava/lang/Object;

    .line 97
    .line 98
    :cond_4
    if-nez v6, :cond_5

    .line 99
    .line 100
    invoke-interface {p2}, Loi/a;->invoke()Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v6

    .line 104
    :cond_5
    invoke-interface {p3, p1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    move-result p0

    .line 108
    and-int/lit8 p2, p4, 0x70

    .line 109
    .line 110
    xor-int/lit8 p2, p2, 0x30

    .line 111
    .line 112
    const/16 v0, 0x20

    .line 113
    .line 114
    if-le p2, v0, :cond_6

    .line 115
    .line 116
    invoke-interface {p3, v1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    move-result p2

    .line 120
    if-nez p2, :cond_7

    .line 121
    .line 122
    :cond_6
    and-int/lit8 p2, p4, 0x30

    .line 123
    .line 124
    if-ne p2, v0, :cond_8

    .line 125
    .line 126
    :cond_7
    const/4 p2, 0x1

    .line 127
    goto :goto_2

    .line 128
    :cond_8
    const/4 p2, 0x0

    .line 129
    :goto_2
    or-int/2addr p0, p2

    .line 130
    invoke-interface {p3, v2}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 131
    .line 132
    .line 133
    move-result p2

    .line 134
    or-int/2addr p0, p2

    .line 135
    invoke-interface {p3, v3}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 136
    .line 137
    .line 138
    move-result p2

    .line 139
    or-int/2addr p0, p2

    .line 140
    invoke-interface {p3, v6}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 141
    .line 142
    .line 143
    move-result p2

    .line 144
    or-int/2addr p0, p2

    .line 145
    invoke-interface {p3, v5}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 146
    .line 147
    .line 148
    move-result p2

    .line 149
    or-int/2addr p0, p2

    .line 150
    invoke-interface {p3}, Lz0/n;->A()Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    move-result-object p2

    .line 154
    if-nez p0, :cond_a

    .line 155
    .line 156
    if-ne p2, p5, :cond_9

    .line 157
    .line 158
    goto :goto_3

    .line 159
    :cond_9
    move-object v5, v6

    .line 160
    goto :goto_4

    .line 161
    :cond_a
    :goto_3
    new-instance v0, LL0/b;

    .line 162
    .line 163
    move-object v4, v6

    .line 164
    move-object v6, v5

    .line 165
    move-object v5, v4

    .line 166
    move-object v4, v3

    .line 167
    move-object v3, v2

    .line 168
    move-object v2, v1

    .line 169
    move-object v1, p1

    .line 170
    invoke-direct/range {v0 .. v6}, LL0/b;-><init>(LL0/e;LL0/s;LL0/n;Ljava/lang/String;Ljava/lang/Object;[Ljava/lang/Object;)V

    .line 171
    .line 172
    .line 173
    invoke-interface {p3, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 174
    .line 175
    .line 176
    move-object p2, v0

    .line 177
    :goto_4
    check-cast p2, Loi/a;

    .line 178
    .line 179
    sget-object p0, Lz0/V;->a:Lz0/S;

    .line 180
    .line 181
    invoke-interface {p3, p2}, Lz0/n;->D(Loi/a;)V

    .line 182
    .line 183
    .line 184
    return-object v5
.end method

.method public static final d([Ljava/lang/Object;Loi/a;Lz0/n;I)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">([",
            "Ljava/lang/Object;",
            "Loi/a<",
            "+TT;>;",
            "Lz0/n;",
            "I)TT;"
        }
    .end annotation

    .line 1
    array-length v0, p0

    .line 2
    invoke-static {p0, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    sget-object v2, LL0/v;->a:LL0/u;

    .line 7
    .line 8
    shl-int/lit8 p0, p3, 0x6

    .line 9
    .line 10
    and-int/lit16 p0, p0, 0x1c00

    .line 11
    .line 12
    or-int/lit16 v5, p0, 0x180

    .line 13
    .line 14
    const/4 v6, 0x0

    .line 15
    move-object v3, p1

    .line 16
    move-object v4, p2

    .line 17
    invoke-static/range {v1 .. v6}, LL0/d;->c([Ljava/lang/Object;LL0/u;Loi/a;Lz0/n;II)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method
