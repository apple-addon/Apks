.class public final Lb0/h;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Lkotlin/Pair;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/Pair<",
            "Ljava/util/List<",
            "Lz1/c$d<",
            "Lz1/A;",
            ">;>;",
            "Ljava/util/List<",
            "Lz1/c$d<",
            "Loi/q<",
            "Ljava/lang/String;",
            "Lz0/n;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;>;>;>;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lkotlin/Pair;

    .line 2
    .line 3
    sget-object v1, Lbi/x;->a:Lbi/x;

    .line 4
    .line 5
    invoke-direct {v0, v1, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lb0/h;->a:Lkotlin/Pair;

    .line 9
    .line 10
    return-void
.end method

.method public static final a(Lz1/c;Ljava/util/List;Lz0/n;I)V
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz1/c;",
            "Ljava/util/List<",
            "Lz1/c$d<",
            "Loi/q<",
            "Ljava/lang/String;",
            "Lz0/n;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;>;>;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    const v0, -0x6af76057

    .line 2
    .line 3
    .line 4
    invoke-interface {p2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object p2

    .line 8
    and-int/lit8 v0, p3, 0x6

    .line 9
    .line 10
    if-nez v0, :cond_1

    .line 11
    .line 12
    invoke-virtual {p2, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    const/4 v0, 0x4

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v0, 0x2

    .line 21
    :goto_0
    or-int/2addr v0, p3

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    move v0, p3

    .line 24
    :goto_1
    and-int/lit8 v1, p3, 0x30

    .line 25
    .line 26
    if-nez v1, :cond_3

    .line 27
    .line 28
    invoke-virtual {p2, p1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_2

    .line 33
    .line 34
    const/16 v1, 0x20

    .line 35
    .line 36
    goto :goto_2

    .line 37
    :cond_2
    const/16 v1, 0x10

    .line 38
    .line 39
    :goto_2
    or-int/2addr v0, v1

    .line 40
    :cond_3
    and-int/lit8 v1, v0, 0x13

    .line 41
    .line 42
    const/4 v2, 0x1

    .line 43
    const/16 v3, 0x12

    .line 44
    .line 45
    const/4 v4, 0x0

    .line 46
    if-eq v1, v3, :cond_4

    .line 47
    .line 48
    move v1, v2

    .line 49
    goto :goto_3

    .line 50
    :cond_4
    move v1, v4

    .line 51
    :goto_3
    and-int/2addr v0, v2

    .line 52
    invoke-virtual {p2, v0, v1}, Lz0/q;->s(IZ)Z

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    if-eqz v0, :cond_7

    .line 57
    .line 58
    move-object v0, p1

    .line 59
    check-cast v0, Ljava/util/Collection;

    .line 60
    .line 61
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    move v1, v4

    .line 66
    :goto_4
    if-ge v1, v0, :cond_8

    .line 67
    .line 68
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v3

    .line 72
    check-cast v3, Lz1/c$d;

    .line 73
    .line 74
    iget-object v5, v3, Lz1/c$d;->a:Ljava/lang/Object;

    .line 75
    .line 76
    check-cast v5, Loi/q;

    .line 77
    .line 78
    invoke-virtual {p2}, Lz0/q;->A()Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v6

    .line 82
    sget-object v7, Lz0/n$a;->a:Lz0/n$a$a;

    .line 83
    .line 84
    if-ne v6, v7, :cond_5

    .line 85
    .line 86
    sget-object v6, Lb0/h$a;->a:Lb0/h$a;

    .line 87
    .line 88
    invoke-virtual {p2, v6}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    :cond_5
    check-cast v6, Lm1/a0;

    .line 92
    .line 93
    sget-object v7, LO0/i$a;->a:LO0/i$a;

    .line 94
    .line 95
    iget-wide v8, p2, Lz0/q;->T:J

    .line 96
    .line 97
    invoke-static {v8, v9}, Ljava/lang/Long;->hashCode(J)I

    .line 98
    .line 99
    .line 100
    move-result v8

    .line 101
    invoke-virtual {p2}, Lz0/q;->T()Lz0/J0;

    .line 102
    .line 103
    .line 104
    move-result-object v9

    .line 105
    invoke-static {v7, p2}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 106
    .line 107
    .line 108
    move-result-object v7

    .line 109
    sget-object v10, Lo1/g;->I:Lo1/g$a;

    .line 110
    .line 111
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 112
    .line 113
    .line 114
    sget-object v10, Lo1/g$a;->b:Lo1/E$a;

    .line 115
    .line 116
    invoke-virtual {p2}, Lz0/q;->G()V

    .line 117
    .line 118
    .line 119
    iget-boolean v11, p2, Lz0/q;->S:Z

    .line 120
    .line 121
    if-eqz v11, :cond_6

    .line 122
    .line 123
    invoke-virtual {p2, v10}, Lz0/q;->H(Loi/a;)V

    .line 124
    .line 125
    .line 126
    goto :goto_5

    .line 127
    :cond_6
    invoke-virtual {p2}, Lz0/q;->r()V

    .line 128
    .line 129
    .line 130
    :goto_5
    sget-object v10, Lo1/g$a;->f:Lo1/g$a$c;

    .line 131
    .line 132
    invoke-static {v6, v10, p2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 133
    .line 134
    .line 135
    sget-object v6, Lo1/g$a;->e:Lo1/g$a$e;

    .line 136
    .line 137
    invoke-static {v9, v6, p2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 138
    .line 139
    .line 140
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 141
    .line 142
    .line 143
    move-result-object v6

    .line 144
    sget-object v8, Lo1/g$a;->g:Lo1/g$a$b;

    .line 145
    .line 146
    invoke-static {p2, v6, v8}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 147
    .line 148
    .line 149
    sget-object v6, Lo1/g$a;->h:Lo1/g$a$a;

    .line 150
    .line 151
    invoke-static {p2, v6}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 152
    .line 153
    .line 154
    sget-object v6, Lo1/g$a;->d:Lo1/g$a$d;

    .line 155
    .line 156
    invoke-static {v7, v6, p2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 157
    .line 158
    .line 159
    iget v6, v3, Lz1/c$d;->b:I

    .line 160
    .line 161
    iget v3, v3, Lz1/c$d;->c:I

    .line 162
    .line 163
    invoke-virtual {p0, v6, v3}, Lz1/c;->d(II)Lz1/c;

    .line 164
    .line 165
    .line 166
    move-result-object v3

    .line 167
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 168
    .line 169
    .line 170
    move-result-object v6

    .line 171
    iget-object v3, v3, Lz1/c;->b:Ljava/lang/String;

    .line 172
    .line 173
    invoke-interface {v5, v3, p2, v6}, Loi/q;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 174
    .line 175
    .line 176
    invoke-virtual {p2, v2}, Lz0/q;->Y(Z)V

    .line 177
    .line 178
    .line 179
    add-int/lit8 v1, v1, 0x1

    .line 180
    .line 181
    goto :goto_4

    .line 182
    :cond_7
    invoke-virtual {p2}, Lz0/q;->I()V

    .line 183
    .line 184
    .line 185
    :cond_8
    invoke-virtual {p2}, Lz0/q;->a0()Lz0/S0;

    .line 186
    .line 187
    .line 188
    move-result-object p2

    .line 189
    if-eqz p2, :cond_9

    .line 190
    .line 191
    new-instance v0, LZ2/c;

    .line 192
    .line 193
    const/4 v1, 0x1

    .line 194
    invoke-direct {v0, p3, v1, p0, p1}, LZ2/c;-><init>(IILjava/lang/Object;Ljava/lang/Object;)V

    .line 195
    .line 196
    .line 197
    iput-object v0, p2, Lz0/S0;->d:Loi/p;

    .line 198
    .line 199
    :cond_9
    return-void
.end method
