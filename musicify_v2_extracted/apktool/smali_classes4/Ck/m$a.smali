.class public final LCk/m$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LCk/m;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# direct methods
.method public static a(LCk/m;LCk/b;)Ljava/util/ArrayList;
    .locals 10

    .line 1
    const-string v0, "padding"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0, p1}, LCk/m;->j(LCk/b;)LCk/s0;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-interface {p0}, LCk/m;->a()LO/D0;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    sget-object v1, LCk/m$b;->a:[I

    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    aget v0, v1, v0

    .line 21
    .line 22
    iget v1, p1, LCk/s0;->a:F

    .line 23
    .line 24
    const/4 v2, 0x1

    .line 25
    iget p1, p1, LCk/s0;->b:F

    .line 26
    .line 27
    if-eq v0, v2, :cond_3

    .line 28
    .line 29
    const/4 v2, 0x2

    .line 30
    if-ne v0, v2, :cond_2

    .line 31
    .line 32
    invoke-interface {p0}, LCk/m;->h()Ljava/util/ArrayList;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    new-instance v0, Ljava/util/ArrayList;

    .line 37
    .line 38
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 39
    .line 40
    .line 41
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    if-eqz v2, :cond_1

    .line 50
    .line 51
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    move-object v3, v2

    .line 56
    check-cast v3, LCk/l;

    .line 57
    .line 58
    invoke-interface {v3}, LCk/l;->d()J

    .line 59
    .line 60
    .line 61
    move-result-wide v4

    .line 62
    const/16 v6, 0x20

    .line 63
    .line 64
    shr-long/2addr v4, v6

    .line 65
    long-to-int v4, v4

    .line 66
    int-to-float v4, v4

    .line 67
    cmpl-float v4, v4, v1

    .line 68
    .line 69
    if-ltz v4, :cond_0

    .line 70
    .line 71
    invoke-interface {v3}, LCk/l;->d()J

    .line 72
    .line 73
    .line 74
    move-result-wide v4

    .line 75
    shr-long/2addr v4, v6

    .line 76
    long-to-int v4, v4

    .line 77
    invoke-interface {v3}, LCk/l;->a()J

    .line 78
    .line 79
    .line 80
    move-result-wide v7

    .line 81
    shr-long v5, v7, v6

    .line 82
    .line 83
    long-to-int v3, v5

    .line 84
    add-int/2addr v4, v3

    .line 85
    int-to-float v3, v4

    .line 86
    cmpg-float v3, v3, p1

    .line 87
    .line 88
    if-gtz v3, :cond_0

    .line 89
    .line 90
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    goto :goto_0

    .line 94
    :cond_1
    return-object v0

    .line 95
    :cond_2
    new-instance p0, Lai/n;

    .line 96
    .line 97
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 98
    .line 99
    .line 100
    throw p0

    .line 101
    :cond_3
    invoke-interface {p0}, LCk/m;->h()Ljava/util/ArrayList;

    .line 102
    .line 103
    .line 104
    move-result-object p0

    .line 105
    new-instance v0, Ljava/util/ArrayList;

    .line 106
    .line 107
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 108
    .line 109
    .line 110
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 111
    .line 112
    .line 113
    move-result-object p0

    .line 114
    :cond_4
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 115
    .line 116
    .line 117
    move-result v2

    .line 118
    if-eqz v2, :cond_5

    .line 119
    .line 120
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object v2

    .line 124
    move-object v3, v2

    .line 125
    check-cast v3, LCk/l;

    .line 126
    .line 127
    invoke-interface {v3}, LCk/l;->d()J

    .line 128
    .line 129
    .line 130
    move-result-wide v4

    .line 131
    const-wide v6, 0xffffffffL

    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    and-long/2addr v4, v6

    .line 137
    long-to-int v4, v4

    .line 138
    int-to-float v4, v4

    .line 139
    cmpl-float v4, v4, v1

    .line 140
    .line 141
    if-ltz v4, :cond_4

    .line 142
    .line 143
    invoke-interface {v3}, LCk/l;->d()J

    .line 144
    .line 145
    .line 146
    move-result-wide v4

    .line 147
    and-long/2addr v4, v6

    .line 148
    long-to-int v4, v4

    .line 149
    invoke-interface {v3}, LCk/l;->a()J

    .line 150
    .line 151
    .line 152
    move-result-wide v8

    .line 153
    and-long v5, v8, v6

    .line 154
    .line 155
    long-to-int v3, v5

    .line 156
    add-int/2addr v4, v3

    .line 157
    int-to-float v3, v4

    .line 158
    cmpg-float v3, v3, p1

    .line 159
    .line 160
    if-gtz v3, :cond_4

    .line 161
    .line 162
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 163
    .line 164
    .line 165
    goto :goto_1

    .line 166
    :cond_5
    return-object v0
.end method

.method public static b(LCk/m;)I
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "LCk/m<",
            "+TT;>;)I"
        }
    .end annotation

    .line 1
    invoke-interface {p0}, LCk/m;->a()LO/D0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, LCk/m$b;->a:[I

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    aget v0, v1, v0

    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    if-eq v0, v1, :cond_1

    .line 15
    .line 16
    const/4 v1, 0x2

    .line 17
    if-ne v0, v1, :cond_0

    .line 18
    .line 19
    invoke-interface {p0}, LCk/m;->c()J

    .line 20
    .line 21
    .line 22
    move-result-wide v0

    .line 23
    const/16 p0, 0x20

    .line 24
    .line 25
    shr-long/2addr v0, p0

    .line 26
    :goto_0
    long-to-int p0, v0

    .line 27
    return p0

    .line 28
    :cond_0
    new-instance p0, Lai/n;

    .line 29
    .line 30
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 31
    .line 32
    .line 33
    throw p0

    .line 34
    :cond_1
    invoke-interface {p0}, LCk/m;->c()J

    .line 35
    .line 36
    .line 37
    move-result-wide v0

    .line 38
    const-wide v2, 0xffffffffL

    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    and-long/2addr v0, v2

    .line 44
    goto :goto_0
.end method

.method public static c(LCk/m;LCk/b;)LCk/s0;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "LCk/m<",
            "+TT;>;",
            "LCk/b;",
            ")",
            "LCk/s0;"
        }
    .end annotation

    .line 1
    const-string v0, "padding"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0}, LCk/m;->a()LO/D0;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sget-object v1, LCk/m$b;->a:[I

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    aget v0, v1, v0

    .line 17
    .line 18
    const/4 v1, 0x1

    .line 19
    if-eq v0, v1, :cond_1

    .line 20
    .line 21
    const/4 v1, 0x2

    .line 22
    if-ne v0, v1, :cond_0

    .line 23
    .line 24
    invoke-interface {p0}, LCk/m;->c()J

    .line 25
    .line 26
    .line 27
    move-result-wide v0

    .line 28
    const/16 p0, 0x20

    .line 29
    .line 30
    shr-long/2addr v0, p0

    .line 31
    :goto_0
    long-to-int p0, v0

    .line 32
    goto :goto_1

    .line 33
    :cond_0
    new-instance p0, Lai/n;

    .line 34
    .line 35
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 36
    .line 37
    .line 38
    throw p0

    .line 39
    :cond_1
    invoke-interface {p0}, LCk/m;->c()J

    .line 40
    .line 41
    .line 42
    move-result-wide v0

    .line 43
    const-wide v2, 0xffffffffL

    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    and-long/2addr v0, v2

    .line 49
    goto :goto_0

    .line 50
    :goto_1
    int-to-float p0, p0

    .line 51
    iget v0, p1, LCk/b;->b:F

    .line 52
    .line 53
    sub-float/2addr p0, v0

    .line 54
    new-instance v0, LCk/s0;

    .line 55
    .line 56
    iget p1, p1, LCk/b;->a:F

    .line 57
    .line 58
    invoke-direct {v0, p1, p0}, LCk/s0;-><init>(FF)V

    .line 59
    .line 60
    .line 61
    return-object v0
.end method
