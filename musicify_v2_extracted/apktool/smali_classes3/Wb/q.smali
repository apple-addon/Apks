.class public final LWb/q;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lm1/a0;


# instance fields
.field public final synthetic a:LWb/A;

.field public final synthetic b:LWb/C;


# direct methods
.method public constructor <init>(LWb/A;LWb/C;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LWb/q;->a:LWb/A;

    .line 5
    .line 6
    iput-object p2, p0, LWb/q;->b:LWb/C;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final h(Lm1/d0;Ljava/util/List;J)Lm1/b0;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lm1/d0;",
            "Ljava/util/List<",
            "+",
            "Lm1/Z;",
            ">;J)",
            "Lm1/b0;"
        }
    .end annotation

    .line 1
    const-string v0, "$this$Layout"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "measurables"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-static {p3, p4}, LO1/a;->h(J)I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    invoke-static {p3, p4}, LO1/a;->c(J)Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    invoke-static {p3, p4}, LO1/a;->g(J)I

    .line 22
    .line 23
    .line 24
    move-result p3

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    invoke-static {p3, p4}, LO1/a;->i(J)I

    .line 27
    .line 28
    .line 29
    move-result p3

    .line 30
    :goto_0
    iget-object p4, p0, LWb/q;->a:LWb/A;

    .line 31
    .line 32
    iget-object p0, p0, LWb/q;->b:LWb/C;

    .line 33
    .line 34
    invoke-virtual {p4, p0}, LWb/A;->a(LWb/C;)I

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    new-array v2, v1, [I

    .line 39
    .line 40
    const/4 v3, 0x0

    .line 41
    if-nez v1, :cond_1

    .line 42
    .line 43
    goto :goto_3

    .line 44
    :cond_1
    invoke-virtual {p4}, LWb/A;->e()F

    .line 45
    .line 46
    .line 47
    move-result v4

    .line 48
    sget-object v5, LWb/C;->Start:LWb/C;

    .line 49
    .line 50
    if-ne p0, v5, :cond_2

    .line 51
    .line 52
    move v5, v3

    .line 53
    goto :goto_1

    .line 54
    :cond_2
    add-int/lit8 v5, v1, -0x1

    .line 55
    .line 56
    :goto_1
    const/high16 v6, 0x3f800000    # 1.0f

    .line 57
    .line 58
    invoke-virtual {p4, p0}, LWb/A;->c(LWb/C;)F

    .line 59
    .line 60
    .line 61
    move-result v7

    .line 62
    sub-float/2addr v6, v7

    .line 63
    move v7, v3

    .line 64
    move v8, v7

    .line 65
    :goto_2
    if-ge v7, v1, :cond_4

    .line 66
    .line 67
    if-eq v7, v5, :cond_3

    .line 68
    .line 69
    int-to-float v9, v0

    .line 70
    invoke-virtual {p4, p0, v7}, LWb/A;->f(LWb/C;I)I

    .line 71
    .line 72
    .line 73
    move-result v10

    .line 74
    int-to-float v10, v10

    .line 75
    mul-float/2addr v10, v4

    .line 76
    sub-float/2addr v9, v10

    .line 77
    const/4 v10, 0x0

    .line 78
    invoke-static {v9, v10, v4}, Lui/j;->g(FFF)F

    .line 79
    .line 80
    .line 81
    move-result v9

    .line 82
    mul-float/2addr v9, v6

    .line 83
    invoke-static {v9}, Lqi/a;->b(F)I

    .line 84
    .line 85
    .line 86
    move-result v9

    .line 87
    aput v9, v2, v7

    .line 88
    .line 89
    add-int/2addr v8, v9

    .line 90
    :cond_3
    add-int/lit8 v7, v7, 0x1

    .line 91
    .line 92
    goto :goto_2

    .line 93
    :cond_4
    sub-int p0, v0, v8

    .line 94
    .line 95
    if-gez p0, :cond_5

    .line 96
    .line 97
    move p0, v3

    .line 98
    :cond_5
    aput p0, v2, v5

    .line 99
    .line 100
    :goto_3
    check-cast p2, Ljava/lang/Iterable;

    .line 101
    .line 102
    new-instance p0, Ljava/util/ArrayList;

    .line 103
    .line 104
    const/16 p4, 0xa

    .line 105
    .line 106
    invoke-static {p2, p4}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 107
    .line 108
    .line 109
    move-result p4

    .line 110
    invoke-direct {p0, p4}, Ljava/util/ArrayList;-><init>(I)V

    .line 111
    .line 112
    .line 113
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 114
    .line 115
    .line 116
    move-result-object p2

    .line 117
    move p4, v3

    .line 118
    :goto_4
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 119
    .line 120
    .line 121
    move-result v1

    .line 122
    if-eqz v1, :cond_a

    .line 123
    .line 124
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    add-int/lit8 v4, p4, 0x1

    .line 129
    .line 130
    if-ltz p4, :cond_9

    .line 131
    .line 132
    check-cast v1, Lm1/Z;

    .line 133
    .line 134
    aget p4, v2, p4

    .line 135
    .line 136
    const/4 v5, 0x1

    .line 137
    if-ltz p4, :cond_6

    .line 138
    .line 139
    move v6, v5

    .line 140
    goto :goto_5

    .line 141
    :cond_6
    move v6, v3

    .line 142
    :goto_5
    if-ltz p3, :cond_7

    .line 143
    .line 144
    goto :goto_6

    .line 145
    :cond_7
    move v5, v3

    .line 146
    :goto_6
    and-int/2addr v5, v6

    .line 147
    if-nez v5, :cond_8

    .line 148
    .line 149
    const-string v5, "width and height must be >= 0"

    .line 150
    .line 151
    invoke-static {v5}, LO1/i;->a(Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    :cond_8
    invoke-static {p4, p4, p3, p3}, LO1/b;->h(IIII)J

    .line 155
    .line 156
    .line 157
    move-result-wide v5

    .line 158
    invoke-interface {v1, v5, v6}, Lm1/Z;->z(J)Lm1/y0;

    .line 159
    .line 160
    .line 161
    move-result-object p4

    .line 162
    invoke-virtual {p0, p4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 163
    .line 164
    .line 165
    move p4, v4

    .line 166
    goto :goto_4

    .line 167
    :cond_9
    invoke-static {}, Lbi/o;->z()V

    .line 168
    .line 169
    .line 170
    const/4 p0, 0x0

    .line 171
    throw p0

    .line 172
    :cond_a
    new-instance p2, LAc/a;

    .line 173
    .line 174
    const/4 p4, 0x2

    .line 175
    invoke-direct {p2, p0, p4}, LAc/a;-><init>(Ljava/lang/Object;I)V

    .line 176
    .line 177
    .line 178
    sget-object p0, Lbi/y;->a:Lbi/y;

    .line 179
    .line 180
    invoke-interface {p1, v0, p3, p0, p2}, Lm1/d0;->G0(IILjava/util/Map;Loi/l;)Lm1/b0;

    .line 181
    .line 182
    .line 183
    move-result-object p0

    .line 184
    return-object p0
.end method
