.class public final LR3/c;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:LZ3/r;

.field public b:LZ3/n;

.field public c:LZ3/j;


# direct methods
.method public constructor <init>(LZ3/r;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LR3/c;->a:LZ3/r;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a()J
    .locals 2

    .line 1
    iget-object p0, p0, LR3/c;->c:LZ3/j;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    iget-wide v0, p0, LZ3/j;->d:J

    .line 6
    .line 7
    return-wide v0

    .line 8
    :cond_0
    const-wide/16 v0, -0x1

    .line 9
    .line 10
    return-wide v0
.end method

.method public final b(LF3/f;Landroid/net/Uri;Ljava/util/Map;JJLR3/F;)V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v1, LZ3/j;

    .line 2
    .line 3
    move-object v2, p1

    .line 4
    move-wide v3, p4

    .line 5
    move-wide v5, p6

    .line 6
    invoke-direct/range {v1 .. v6}, LZ3/j;-><init>(LF3/f;JJ)V

    .line 7
    .line 8
    .line 9
    iput-object v1, p0, LR3/c;->c:LZ3/j;

    .line 10
    .line 11
    iget-object p1, p0, LR3/c;->b:LZ3/n;

    .line 12
    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    iget-object p1, p0, LR3/c;->a:LZ3/r;

    .line 17
    .line 18
    invoke-interface {p1, p2, p3}, LZ3/r;->a(Landroid/net/Uri;Ljava/util/Map;)[LZ3/n;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    array-length p3, p1

    .line 23
    invoke-static {p3}, LUf/E;->u(I)LUf/E$a;

    .line 24
    .line 25
    .line 26
    move-result-object p3

    .line 27
    array-length p4, p1

    .line 28
    const/4 p5, 0x1

    .line 29
    const/4 p6, 0x0

    .line 30
    if-ne p4, p5, :cond_1

    .line 31
    .line 32
    aget-object p1, p1, p6

    .line 33
    .line 34
    iput-object p1, p0, LR3/c;->b:LZ3/n;

    .line 35
    .line 36
    goto/16 :goto_8

    .line 37
    .line 38
    :cond_1
    array-length p4, p1

    .line 39
    move p7, p6

    .line 40
    :goto_0
    if-ge p7, p4, :cond_9

    .line 41
    .line 42
    aget-object v0, p1, p7

    .line 43
    .line 44
    :try_start_0
    invoke-interface {v0, v1}, LZ3/n;->b(LZ3/o;)Z

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    if-eqz v2, :cond_2

    .line 49
    .line 50
    iput-object v0, p0, LR3/c;->b:LZ3/n;
    :try_end_0
    .catch Ljava/io/EOFException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 51
    .line 52
    iput p6, v1, LZ3/j;->f:I

    .line 53
    .line 54
    goto :goto_7

    .line 55
    :catchall_0
    move-exception v0

    .line 56
    move-object p1, v0

    .line 57
    goto :goto_3

    .line 58
    :cond_2
    :try_start_1
    invoke-interface {v0}, LZ3/n;->e()Ljava/util/List;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    invoke-virtual {p3, v0}, LUf/C$a;->e(Ljava/lang/Iterable;)V
    :try_end_1
    .catch Ljava/io/EOFException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 63
    .line 64
    .line 65
    iget-object v0, p0, LR3/c;->b:LZ3/n;

    .line 66
    .line 67
    if-nez v0, :cond_4

    .line 68
    .line 69
    iget-wide v5, v1, LZ3/j;->d:J

    .line 70
    .line 71
    cmp-long v0, v5, v3

    .line 72
    .line 73
    if-nez v0, :cond_3

    .line 74
    .line 75
    goto :goto_1

    .line 76
    :cond_3
    move v0, p6

    .line 77
    goto :goto_2

    .line 78
    :cond_4
    :goto_1
    move v0, p5

    .line 79
    :goto_2
    invoke-static {v0}, LF3/m;->y(Z)V

    .line 80
    .line 81
    .line 82
    iput p6, v1, LZ3/j;->f:I

    .line 83
    .line 84
    goto :goto_6

    .line 85
    :goto_3
    iget-object p0, p0, LR3/c;->b:LZ3/n;

    .line 86
    .line 87
    if-nez p0, :cond_6

    .line 88
    .line 89
    iget-wide p2, v1, LZ3/j;->d:J

    .line 90
    .line 91
    cmp-long p0, p2, v3

    .line 92
    .line 93
    if-nez p0, :cond_5

    .line 94
    .line 95
    goto :goto_4

    .line 96
    :cond_5
    move p5, p6

    .line 97
    :cond_6
    :goto_4
    invoke-static {p5}, LF3/m;->y(Z)V

    .line 98
    .line 99
    .line 100
    iput p6, v1, LZ3/j;->f:I

    .line 101
    .line 102
    throw p1

    .line 103
    :catch_0
    iget-object v0, p0, LR3/c;->b:LZ3/n;

    .line 104
    .line 105
    if-nez v0, :cond_8

    .line 106
    .line 107
    iget-wide v5, v1, LZ3/j;->d:J

    .line 108
    .line 109
    cmp-long v0, v5, v3

    .line 110
    .line 111
    if-nez v0, :cond_7

    .line 112
    .line 113
    goto :goto_5

    .line 114
    :cond_7
    move v0, p6

    .line 115
    goto :goto_2

    .line 116
    :cond_8
    :goto_5
    move v0, p5

    .line 117
    goto :goto_2

    .line 118
    :goto_6
    add-int/lit8 p7, p7, 0x1

    .line 119
    .line 120
    goto :goto_0

    .line 121
    :cond_9
    :goto_7
    iget-object p4, p0, LR3/c;->b:LZ3/n;

    .line 122
    .line 123
    if-eqz p4, :cond_a

    .line 124
    .line 125
    :goto_8
    iget-object p0, p0, LR3/c;->b:LZ3/n;

    .line 126
    .line 127
    invoke-interface {p0, p8}, LZ3/n;->a(LZ3/p;)V

    .line 128
    .line 129
    .line 130
    return-void

    .line 131
    :cond_a
    new-instance p0, LR3/U;

    .line 132
    .line 133
    new-instance p4, Ljava/lang/StringBuilder;

    .line 134
    .line 135
    const-string p5, "None of the available extractors ("

    .line 136
    .line 137
    invoke-direct {p4, p5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    new-instance p5, LTf/f;

    .line 141
    .line 142
    const-string p6, ", "

    .line 143
    .line 144
    invoke-direct {p5, p6}, LTf/f;-><init>(Ljava/lang/String;)V

    .line 145
    .line 146
    .line 147
    invoke-static {p1}, LUf/E;->A([Ljava/lang/Object;)LUf/l0;

    .line 148
    .line 149
    .line 150
    move-result-object p1

    .line 151
    new-instance p6, LH4/b;

    .line 152
    .line 153
    invoke-direct {p6}, Ljava/lang/Object;-><init>()V

    .line 154
    .line 155
    .line 156
    invoke-static {p6, p1}, LUf/S;->a(LTf/e;Ljava/util/List;)Ljava/util/AbstractList;

    .line 157
    .line 158
    .line 159
    move-result-object p1

    .line 160
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 161
    .line 162
    .line 163
    move-result-object p1

    .line 164
    new-instance p6, Ljava/lang/StringBuilder;

    .line 165
    .line 166
    invoke-direct {p6}, Ljava/lang/StringBuilder;-><init>()V

    .line 167
    .line 168
    .line 169
    invoke-virtual {p5, p6, p1}, LTf/f;->a(Ljava/lang/StringBuilder;Ljava/util/Iterator;)V

    .line 170
    .line 171
    .line 172
    invoke-virtual {p6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object p1

    .line 176
    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 177
    .line 178
    .line 179
    const-string p1, ") could read the stream."

    .line 180
    .line 181
    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 182
    .line 183
    .line 184
    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object p1

    .line 188
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 189
    .line 190
    .line 191
    invoke-virtual {p3}, LUf/E$a;->g()LUf/l0;

    .line 192
    .line 193
    .line 194
    move-result-object p2

    .line 195
    invoke-direct {p0, p1, p2}, LR3/U;-><init>(Ljava/lang/String;LUf/l0;)V

    .line 196
    .line 197
    .line 198
    throw p0
.end method
