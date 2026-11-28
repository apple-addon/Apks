.class public abstract LW3/b;
.super LW3/r;
.source "SourceFile"

# interfaces
.implements Ljava/io/Serializable;


# static fields
.field public static final b:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "LG3/o<",
            "*>;>;"
        }
    .end annotation
.end field

.field public static final c:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Class<",
            "+",
            "LG3/o<",
            "*>;>;>;"
        }
    .end annotation
.end field


# instance fields
.field public final a:LI3/m;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Ljava/util/HashMap;

    .line 7
    .line 8
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 9
    .line 10
    .line 11
    const-class v2, Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    new-instance v3, LY3/N;

    .line 18
    .line 19
    invoke-direct {v3}, LY3/N;-><init>()V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v1, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    sget-object v2, LY3/P;->c:LY3/P;

    .line 26
    .line 27
    const-class v3, Ljava/lang/StringBuffer;

    .line 28
    .line 29
    invoke-virtual {v3}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    invoke-virtual {v1, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    const-class v3, Ljava/lang/StringBuilder;

    .line 37
    .line 38
    invoke-virtual {v3}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    invoke-virtual {v1, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    const-class v3, Ljava/lang/Character;

    .line 46
    .line 47
    invoke-virtual {v3}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    invoke-virtual {v1, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    sget-object v3, Ljava/lang/Character;->TYPE:Ljava/lang/Class;

    .line 55
    .line 56
    invoke-virtual {v3}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v3

    .line 60
    invoke-virtual {v1, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    invoke-static {v1}, LY3/y;->a(Ljava/util/Map;)V

    .line 64
    .line 65
    .line 66
    sget-object v2, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    .line 67
    .line 68
    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    new-instance v3, LY3/e;

    .line 73
    .line 74
    const/4 v4, 0x1

    .line 75
    invoke-direct {v3, v4}, LY3/e;-><init>(Z)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {v1, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    const-class v2, Ljava/lang/Boolean;

    .line 82
    .line 83
    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    new-instance v3, LY3/e;

    .line 88
    .line 89
    const/4 v4, 0x0

    .line 90
    invoke-direct {v3, v4}, LY3/e;-><init>(Z)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {v1, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    const-class v2, Ljava/math/BigInteger;

    .line 97
    .line 98
    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v3

    .line 102
    new-instance v4, LY3/x;

    .line 103
    .line 104
    invoke-direct {v4, v2}, LY3/x;-><init>(Ljava/lang/Class;)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {v1, v3, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    const-class v2, Ljava/math/BigDecimal;

    .line 111
    .line 112
    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v3

    .line 116
    new-instance v4, LY3/x;

    .line 117
    .line 118
    invoke-direct {v4, v2}, LY3/x;-><init>(Ljava/lang/Class;)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {v1, v3, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    const-class v2, Ljava/util/Calendar;

    .line 125
    .line 126
    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v2

    .line 130
    sget-object v3, LY3/h;->f:LY3/h;

    .line 131
    .line 132
    invoke-virtual {v1, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    const-class v2, Ljava/util/Date;

    .line 136
    .line 137
    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v2

    .line 141
    sget-object v3, LY3/k;->f:LY3/k;

    .line 142
    .line 143
    invoke-virtual {v1, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    invoke-static {}, LY3/I;->a()Ljava/util/Collection;

    .line 147
    .line 148
    .line 149
    move-result-object v2

    .line 150
    invoke-interface {v2}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 151
    .line 152
    .line 153
    move-result-object v2

    .line 154
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 155
    .line 156
    .line 157
    move-result v3

    .line 158
    if-eqz v3, :cond_1

    .line 159
    .line 160
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    move-result-object v3

    .line 164
    check-cast v3, Ljava/util/Map$Entry;

    .line 165
    .line 166
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 167
    .line 168
    .line 169
    move-result-object v4

    .line 170
    instance-of v5, v4, LG3/o;

    .line 171
    .line 172
    if-eqz v5, :cond_0

    .line 173
    .line 174
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 175
    .line 176
    .line 177
    move-result-object v3

    .line 178
    check-cast v3, Ljava/lang/Class;

    .line 179
    .line 180
    invoke-virtual {v3}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    move-result-object v3

    .line 184
    check-cast v4, LG3/o;

    .line 185
    .line 186
    invoke-virtual {v1, v3, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 187
    .line 188
    .line 189
    goto :goto_0

    .line 190
    :cond_0
    check-cast v4, Ljava/lang/Class;

    .line 191
    .line 192
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 193
    .line 194
    .line 195
    move-result-object v3

    .line 196
    check-cast v3, Ljava/lang/Class;

    .line 197
    .line 198
    invoke-virtual {v3}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object v3

    .line 202
    invoke-virtual {v0, v3, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 203
    .line 204
    .line 205
    goto :goto_0

    .line 206
    :cond_1
    const-class v2, La4/B;

    .line 207
    .line 208
    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object v2

    .line 212
    const-class v3, LY3/S;

    .line 213
    .line 214
    invoke-virtual {v0, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 215
    .line 216
    .line 217
    sput-object v1, LW3/b;->b:Ljava/util/HashMap;

    .line 218
    .line 219
    sput-object v0, LW3/b;->c:Ljava/util/HashMap;

    .line 220
    .line 221
    return-void
.end method

.method public constructor <init>(LI3/m;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LW3/r;-><init>()V

    .line 2
    .line 3
    .line 4
    if-nez p1, :cond_0

    .line 5
    .line 6
    new-instance p1, LI3/m;

    .line 7
    .line 8
    invoke-direct {p1}, LI3/m;-><init>()V

    .line 9
    .line 10
    .line 11
    :cond_0
    iput-object p1, p0, LW3/b;->a:LI3/m;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public A(LG3/E;LG3/j;LG3/c;Z)LG3/o;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/E;",
            "LG3/j;",
            "LG3/c;",
            "Z)",
            "LG3/o<",
            "*>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    sget-object p4, LN3/t;->j:LN3/t;

    .line 2
    .line 3
    invoke-virtual {p1}, LG3/E;->j0()LG3/C;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p4, p1, p2, p3}, LN3/t;->b(LG3/C;LG3/j;LG3/c;)LG3/o;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public B(LG3/E;LZ3/i;LG3/c;Z)LG3/o;
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/E;",
            "LZ3/i;",
            "LG3/c;",
            "Z)",
            "LG3/o<",
            "*>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    invoke-virtual/range {p2 .. p2}, LZ3/i;->G()LG3/j;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LG3/j;->S()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    check-cast v1, LS3/h;

    .line 10
    .line 11
    invoke-virtual/range {p1 .. p1}, LG3/E;->j0()LG3/C;

    .line 12
    .line 13
    .line 14
    move-result-object v8

    .line 15
    move-object/from16 v15, p0

    .line 16
    .line 17
    if-nez v1, :cond_0

    .line 18
    .line 19
    invoke-virtual {v15, v8, v0}, LW3/b;->c(LG3/C;LG3/j;)LS3/h;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    :cond_0
    move-object v14, v1

    .line 24
    invoke-virtual {v0}, LG3/j;->T()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, LG3/o;

    .line 29
    .line 30
    invoke-virtual/range {p0 .. p0}, LW3/b;->w()Ljava/lang/Iterable;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    :cond_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    if-eqz v2, :cond_2

    .line 43
    .line 44
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    check-cast v2, LW3/s;

    .line 49
    .line 50
    move-object v3, v8

    .line 51
    move-object/from16 v4, p2

    .line 52
    .line 53
    move-object/from16 v5, p3

    .line 54
    .line 55
    move-object v6, v14

    .line 56
    move-object v7, v0

    .line 57
    invoke-interface/range {v2 .. v7}, LW3/s;->e(LG3/C;LZ3/i;LG3/c;LS3/h;LG3/o;)LG3/o;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    if-eqz v2, :cond_1

    .line 62
    .line 63
    return-object v2

    .line 64
    :cond_2
    const-class v1, Ljava/util/concurrent/atomic/AtomicReference;

    .line 65
    .line 66
    move-object/from16 v2, p2

    .line 67
    .line 68
    invoke-virtual {v2, v1}, LG3/j;->Y(Ljava/lang/Class;)Z

    .line 69
    .line 70
    .line 71
    move-result v1

    .line 72
    if-eqz v1, :cond_3

    .line 73
    .line 74
    move-object/from16 v9, p0

    .line 75
    .line 76
    move-object/from16 v10, p1

    .line 77
    .line 78
    move-object/from16 v11, p2

    .line 79
    .line 80
    move-object/from16 v12, p3

    .line 81
    .line 82
    move/from16 v13, p4

    .line 83
    .line 84
    move-object v15, v0

    .line 85
    invoke-virtual/range {v9 .. v15}, LW3/b;->l(LG3/E;LZ3/i;LG3/c;ZLS3/h;LG3/o;)LG3/o;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    return-object v0

    .line 90
    :cond_3
    const/4 v0, 0x0

    .line 91
    return-object v0
.end method

.method public final C(LG3/C;LG3/j;LG3/c;Z)LG3/o;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/C;",
            "LG3/j;",
            "LG3/c;",
            "Z)",
            "LG3/o<",
            "*>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, LG3/j;->g()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-class v1, Ljava/util/Iterator;

    .line 6
    .line 7
    invoke-virtual {v1, v0}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    const/4 v3, 0x0

    .line 12
    const/4 v4, 0x1

    .line 13
    if-eqz v2, :cond_2

    .line 14
    .line 15
    invoke-virtual {p1}, LI3/i;->M()LZ3/n;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0, p2, v1}, LZ3/n;->f0(LG3/j;Ljava/lang/Class;)[LG3/j;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    array-length v1, v0

    .line 26
    if-eq v1, v4, :cond_0

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_0
    aget-object v0, v0, v3

    .line 30
    .line 31
    :goto_0
    move-object v6, v0

    .line 32
    goto :goto_2

    .line 33
    :cond_1
    :goto_1
    invoke-static {}, LZ3/n;->m0()LG3/j;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    goto :goto_0

    .line 38
    :goto_2
    move-object v1, p0

    .line 39
    move-object v2, p1

    .line 40
    move-object v3, p2

    .line 41
    move-object v4, p3

    .line 42
    move v5, p4

    .line 43
    invoke-virtual/range {v1 .. v6}, LW3/b;->t(LG3/C;LG3/j;LG3/c;ZLG3/j;)LG3/o;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    return-object p1

    .line 48
    :cond_2
    const-class v1, Ljava/lang/Iterable;

    .line 49
    .line 50
    invoke-virtual {v1, v0}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 51
    .line 52
    .line 53
    move-result v2

    .line 54
    if-eqz v2, :cond_5

    .line 55
    .line 56
    invoke-virtual {p1}, LI3/i;->M()LZ3/n;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    invoke-virtual {v0, p2, v1}, LZ3/n;->f0(LG3/j;Ljava/lang/Class;)[LG3/j;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    if-eqz v0, :cond_4

    .line 65
    .line 66
    array-length v1, v0

    .line 67
    if-eq v1, v4, :cond_3

    .line 68
    .line 69
    goto :goto_4

    .line 70
    :cond_3
    aget-object v0, v0, v3

    .line 71
    .line 72
    :goto_3
    move-object v6, v0

    .line 73
    goto :goto_5

    .line 74
    :cond_4
    :goto_4
    invoke-static {}, LZ3/n;->m0()LG3/j;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    goto :goto_3

    .line 79
    :goto_5
    move-object v1, p0

    .line 80
    move-object v2, p1

    .line 81
    move-object v3, p2

    .line 82
    move-object v4, p3

    .line 83
    move v5, p4

    .line 84
    invoke-virtual/range {v1 .. v6}, LW3/b;->s(LG3/C;LG3/j;LG3/c;ZLG3/j;)LG3/o;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    return-object p1

    .line 89
    :cond_5
    const-class p1, Ljava/lang/CharSequence;

    .line 90
    .line 91
    invoke-virtual {p1, v0}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 92
    .line 93
    .line 94
    move-result p1

    .line 95
    if-eqz p1, :cond_6

    .line 96
    .line 97
    sget-object p1, LY3/P;->c:LY3/P;

    .line 98
    .line 99
    return-object p1

    .line 100
    :cond_6
    const/4 p1, 0x0

    .line 101
    return-object p1
.end method

.method public final D(LG3/E;LG3/j;LG3/c;)LG3/o;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/E;",
            "LG3/j;",
            "LG3/c;",
            ")",
            "LG3/o<",
            "*>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, LG3/j;->g()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    const-class v0, LG3/n;

    .line 6
    .line 7
    invoke-virtual {v0, p2}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 8
    .line 9
    .line 10
    move-result p2

    .line 11
    if-eqz p2, :cond_0

    .line 12
    .line 13
    sget-object p1, LY3/C;->c:LY3/C;

    .line 14
    .line 15
    return-object p1

    .line 16
    :cond_0
    invoke-virtual {p3}, LG3/c;->o()LO3/h;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    if-eqz p2, :cond_2

    .line 21
    .line 22
    invoke-virtual {p1}, LG3/E;->j()Z

    .line 23
    .line 24
    .line 25
    move-result p3

    .line 26
    if-eqz p3, :cond_1

    .line 27
    .line 28
    invoke-virtual {p2}, LO3/h;->q()Ljava/lang/reflect/Member;

    .line 29
    .line 30
    .line 31
    move-result-object p3

    .line 32
    sget-object v0, LG3/q;->p:LG3/q;

    .line 33
    .line 34
    invoke-virtual {p1, v0}, LG3/E;->w(LG3/q;)Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    invoke-static {p3, v0}, La4/h;->g(Ljava/lang/reflect/Member;Z)V

    .line 39
    .line 40
    .line 41
    :cond_1
    invoke-virtual {p0, p1, p2}, LW3/b;->G(LG3/E;LO3/a;)LG3/o;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    new-instance p3, LY3/s;

    .line 46
    .line 47
    invoke-direct {p3, p2, p1}, LY3/s;-><init>(LO3/h;LG3/o;)V

    .line 48
    .line 49
    .line 50
    return-object p3

    .line 51
    :cond_2
    const/4 p1, 0x0

    .line 52
    return-object p1
.end method

.method public final E(LG3/j;LG3/C;LG3/c;Z)LG3/o;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/j;",
            "LG3/C;",
            "LG3/c;",
            "Z)",
            "LG3/o<",
            "*>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, LG3/j;->g()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    sget-object p2, LW3/b;->b:Ljava/util/HashMap;

    .line 10
    .line 11
    invoke-virtual {p2, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    check-cast p2, LG3/o;

    .line 16
    .line 17
    if-nez p2, :cond_0

    .line 18
    .line 19
    sget-object p3, LW3/b;->c:Ljava/util/HashMap;

    .line 20
    .line 21
    invoke-virtual {p3, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    check-cast p1, Ljava/lang/Class;

    .line 26
    .line 27
    if-eqz p1, :cond_0

    .line 28
    .line 29
    const/4 p2, 0x0

    .line 30
    invoke-static {p1, p2}, La4/h;->l(Ljava/lang/Class;Z)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    check-cast p1, LG3/o;

    .line 35
    .line 36
    return-object p1

    .line 37
    :cond_0
    return-object p2
.end method

.method public final F(LG3/E;LG3/j;LG3/c;Z)LG3/o;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/E;",
            "LG3/j;",
            "LG3/c;",
            "Z)",
            "LG3/o<",
            "*>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, LG3/j;->g()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, p1, p2, p3, p4}, LW3/b;->A(LG3/E;LG3/j;LG3/c;Z)LG3/o;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    return-object v1

    .line 12
    :cond_0
    const-class v1, Ljava/util/Calendar;

    .line 13
    .line 14
    invoke-virtual {v1, v0}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_1

    .line 19
    .line 20
    sget-object p1, LY3/h;->f:LY3/h;

    .line 21
    .line 22
    return-object p1

    .line 23
    :cond_1
    const-class v1, Ljava/util/Date;

    .line 24
    .line 25
    invoke-virtual {v1, v0}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_2

    .line 30
    .line 31
    sget-object p1, LY3/k;->f:LY3/k;

    .line 32
    .line 33
    return-object p1

    .line 34
    :cond_2
    const-class v1, Ljava/util/Map$Entry;

    .line 35
    .line 36
    invoke-virtual {v1, v0}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    const/4 v3, 0x1

    .line 41
    if-eqz v2, :cond_3

    .line 42
    .line 43
    invoke-virtual {p2, v1}, LG3/j;->C(Ljava/lang/Class;)LG3/j;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    const/4 v1, 0x0

    .line 48
    invoke-virtual {v0, v1}, LG3/j;->B(I)LG3/j;

    .line 49
    .line 50
    .line 51
    move-result-object v9

    .line 52
    invoke-virtual {v0, v3}, LG3/j;->B(I)LG3/j;

    .line 53
    .line 54
    .line 55
    move-result-object v10

    .line 56
    move-object v4, p0

    .line 57
    move-object v5, p1

    .line 58
    move-object v6, p2

    .line 59
    move-object v7, p3

    .line 60
    move v8, p4

    .line 61
    invoke-virtual/range {v4 .. v10}, LW3/b;->u(LG3/E;LG3/j;LG3/c;ZLG3/j;LG3/j;)LG3/o;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    return-object p1

    .line 66
    :cond_3
    const-class p4, Ljava/nio/ByteBuffer;

    .line 67
    .line 68
    invoke-virtual {p4, v0}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 69
    .line 70
    .line 71
    move-result p4

    .line 72
    if-eqz p4, :cond_4

    .line 73
    .line 74
    new-instance p1, LY3/g;

    .line 75
    .line 76
    invoke-direct {p1}, LY3/g;-><init>()V

    .line 77
    .line 78
    .line 79
    return-object p1

    .line 80
    :cond_4
    const-class p4, Ljava/net/InetAddress;

    .line 81
    .line 82
    invoke-virtual {p4, v0}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 83
    .line 84
    .line 85
    move-result p4

    .line 86
    if-eqz p4, :cond_5

    .line 87
    .line 88
    new-instance p1, LY3/p;

    .line 89
    .line 90
    invoke-direct {p1}, LY3/p;-><init>()V

    .line 91
    .line 92
    .line 93
    return-object p1

    .line 94
    :cond_5
    const-class p4, Ljava/net/InetSocketAddress;

    .line 95
    .line 96
    invoke-virtual {p4, v0}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 97
    .line 98
    .line 99
    move-result p4

    .line 100
    if-eqz p4, :cond_6

    .line 101
    .line 102
    new-instance p1, LY3/q;

    .line 103
    .line 104
    invoke-direct {p1}, LY3/q;-><init>()V

    .line 105
    .line 106
    .line 107
    return-object p1

    .line 108
    :cond_6
    const-class p4, Ljava/util/TimeZone;

    .line 109
    .line 110
    invoke-virtual {p4, v0}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 111
    .line 112
    .line 113
    move-result p4

    .line 114
    if-eqz p4, :cond_7

    .line 115
    .line 116
    new-instance p1, LY3/O;

    .line 117
    .line 118
    invoke-direct {p1}, LY3/O;-><init>()V

    .line 119
    .line 120
    .line 121
    return-object p1

    .line 122
    :cond_7
    const-class p4, Ljava/nio/charset/Charset;

    .line 123
    .line 124
    invoke-virtual {p4, v0}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 125
    .line 126
    .line 127
    move-result p4

    .line 128
    if-eqz p4, :cond_8

    .line 129
    .line 130
    sget-object p1, LY3/P;->c:LY3/P;

    .line 131
    .line 132
    return-object p1

    .line 133
    :cond_8
    const-class p4, Ljava/lang/Number;

    .line 134
    .line 135
    invoke-virtual {p4, v0}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 136
    .line 137
    .line 138
    move-result p4

    .line 139
    const/4 v1, 0x0

    .line 140
    if-eqz p4, :cond_c

    .line 141
    .line 142
    invoke-virtual {p3, v1}, LG3/c;->l(Lv3/n$d;)Lv3/n$d;

    .line 143
    .line 144
    .line 145
    move-result-object p1

    .line 146
    if-eqz p1, :cond_b

    .line 147
    .line 148
    sget-object p2, LW3/b$a;->a:[I

    .line 149
    .line 150
    invoke-virtual {p1}, Lv3/n$d;->m()Lv3/n$c;

    .line 151
    .line 152
    .line 153
    move-result-object p1

    .line 154
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 155
    .line 156
    .line 157
    move-result p1

    .line 158
    aget p1, p2, p1

    .line 159
    .line 160
    if-eq p1, v3, :cond_a

    .line 161
    .line 162
    const/4 p2, 0x2

    .line 163
    if-eq p1, p2, :cond_9

    .line 164
    .line 165
    const/4 p2, 0x3

    .line 166
    if-eq p1, p2, :cond_9

    .line 167
    .line 168
    goto :goto_0

    .line 169
    :cond_9
    return-object v1

    .line 170
    :cond_a
    sget-object p1, LY3/P;->c:LY3/P;

    .line 171
    .line 172
    return-object p1

    .line 173
    :cond_b
    :goto_0
    sget-object p1, LY3/x;->d:LY3/x;

    .line 174
    .line 175
    return-object p1

    .line 176
    :cond_c
    invoke-static {v0}, La4/h;->V(Ljava/lang/Class;)Z

    .line 177
    .line 178
    .line 179
    move-result p4

    .line 180
    if-eqz p4, :cond_d

    .line 181
    .line 182
    const-class p4, Ljava/lang/Enum;

    .line 183
    .line 184
    if-eq v0, p4, :cond_d

    .line 185
    .line 186
    invoke-virtual {p1}, LG3/E;->j0()LG3/C;

    .line 187
    .line 188
    .line 189
    move-result-object p1

    .line 190
    invoke-virtual {p0, p1, p2, p3}, LW3/b;->p(LG3/C;LG3/j;LG3/c;)LG3/o;

    .line 191
    .line 192
    .line 193
    move-result-object p1

    .line 194
    return-object p1

    .line 195
    :cond_d
    return-object v1
.end method

.method public G(LG3/E;LO3/a;)LG3/o;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/E;",
            "LO3/a;",
            ")",
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, LG3/E;->o()LG3/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p2}, LG3/b;->l0(LO3/a;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    return-object p1

    .line 13
    :cond_0
    invoke-virtual {p1, p2, v0}, LG3/E;->J0(LO3/a;Ljava/lang/Object;)LG3/o;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {p0, p1, p2, v0}, LW3/b;->y(LG3/E;LO3/a;LG3/o;)LG3/o;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    return-object p1
.end method

.method public H()LI3/m;
    .locals 1

    .line 1
    iget-object v0, p0, LW3/b;->a:LI3/m;

    .line 2
    .line 3
    return-object v0
.end method

.method public I(Ljava/lang/Class;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)Z"
        }
    .end annotation

    .line 1
    const-class v0, Ljava/util/RandomAccess;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public K(LG3/C;LG3/c;LS3/h;)Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p3, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    invoke-virtual {p1}, LI3/i;->l()LG3/b;

    .line 6
    .line 7
    .line 8
    move-result-object p3

    .line 9
    invoke-virtual {p2}, LG3/c;->z()LO3/b;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    invoke-virtual {p3, p2}, LG3/b;->k0(LO3/a;)LH3/f$b;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    if-eqz p2, :cond_2

    .line 18
    .line 19
    sget-object p3, LH3/f$b;->c:LH3/f$b;

    .line 20
    .line 21
    if-eq p2, p3, :cond_2

    .line 22
    .line 23
    sget-object p1, LH3/f$b;->b:LH3/f$b;

    .line 24
    .line 25
    if-ne p2, p1, :cond_1

    .line 26
    .line 27
    const/4 v0, 0x1

    .line 28
    :cond_1
    return v0

    .line 29
    :cond_2
    sget-object p2, LG3/q;->q:LG3/q;

    .line 30
    .line 31
    invoke-virtual {p1, p2}, LI3/i;->T(LG3/q;)Z

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    return p1
.end method

.method public abstract L(LI3/m;)LW3/r;
.end method

.method public a(LG3/C;LG3/j;LG3/o;)LG3/o;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/C;",
            "LG3/j;",
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;)",
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, LG3/j;->g()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p1, v0}, LI3/i;->P(Ljava/lang/Class;)LG3/c;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, LW3/b;->a:LI3/m;

    .line 10
    .line 11
    invoke-virtual {v1}, LI3/m;->a()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    const/4 v2, 0x0

    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    iget-object v1, p0, LW3/b;->a:LI3/m;

    .line 19
    .line 20
    invoke-virtual {v1}, LI3/m;->d()Ljava/lang/Iterable;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    :cond_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    if-eqz v3, :cond_1

    .line 33
    .line 34
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    check-cast v2, LW3/s;

    .line 39
    .line 40
    invoke-interface {v2, p1, p2, v0}, LW3/s;->g(LG3/C;LG3/j;LG3/c;)LG3/o;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    if-eqz v2, :cond_0

    .line 45
    .line 46
    :cond_1
    if-nez v2, :cond_3

    .line 47
    .line 48
    if-nez p3, :cond_5

    .line 49
    .line 50
    invoke-virtual {p2}, LG3/j;->g()Ljava/lang/Class;

    .line 51
    .line 52
    .line 53
    move-result-object p3

    .line 54
    const/4 v1, 0x0

    .line 55
    invoke-static {p1, p3, v1}, LY3/K;->c(LG3/C;Ljava/lang/Class;Z)LG3/o;

    .line 56
    .line 57
    .line 58
    move-result-object p3

    .line 59
    if-nez p3, :cond_5

    .line 60
    .line 61
    invoke-virtual {p1, p2}, LG3/C;->S0(LG3/j;)LG3/c;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    invoke-virtual {v0}, LG3/c;->o()LO3/h;

    .line 66
    .line 67
    .line 68
    move-result-object p3

    .line 69
    if-eqz p3, :cond_4

    .line 70
    .line 71
    invoke-virtual {p3}, LO3/a;->g()Ljava/lang/Class;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    const/4 v2, 0x1

    .line 76
    invoke-static {p1, v1, v2}, LY3/K;->c(LG3/C;Ljava/lang/Class;Z)LG3/o;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    invoke-virtual {p1}, LI3/i;->b()Z

    .line 81
    .line 82
    .line 83
    move-result v2

    .line 84
    if-eqz v2, :cond_2

    .line 85
    .line 86
    invoke-virtual {p3}, LO3/h;->q()Ljava/lang/reflect/Member;

    .line 87
    .line 88
    .line 89
    move-result-object v2

    .line 90
    sget-object v3, LG3/q;->p:LG3/q;

    .line 91
    .line 92
    invoke-virtual {p1, v3}, LI3/i;->T(LG3/q;)Z

    .line 93
    .line 94
    .line 95
    move-result v3

    .line 96
    invoke-static {v2, v3}, La4/h;->g(Ljava/lang/reflect/Member;Z)V

    .line 97
    .line 98
    .line 99
    :cond_2
    new-instance v2, LY3/s;

    .line 100
    .line 101
    invoke-direct {v2, p3, v1}, LY3/s;-><init>(LO3/h;LG3/o;)V

    .line 102
    .line 103
    .line 104
    :cond_3
    move-object p3, v2

    .line 105
    goto :goto_0

    .line 106
    :cond_4
    invoke-virtual {p2}, LG3/j;->g()Ljava/lang/Class;

    .line 107
    .line 108
    .line 109
    move-result-object p3

    .line 110
    invoke-static {p1, p3}, LY3/K;->b(LG3/C;Ljava/lang/Class;)LG3/o;

    .line 111
    .line 112
    .line 113
    move-result-object p3

    .line 114
    :cond_5
    :goto_0
    iget-object v1, p0, LW3/b;->a:LI3/m;

    .line 115
    .line 116
    invoke-virtual {v1}, LI3/m;->b()Z

    .line 117
    .line 118
    .line 119
    move-result v1

    .line 120
    if-eqz v1, :cond_6

    .line 121
    .line 122
    iget-object v1, p0, LW3/b;->a:LI3/m;

    .line 123
    .line 124
    invoke-virtual {v1}, LI3/m;->e()Ljava/lang/Iterable;

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 129
    .line 130
    .line 131
    move-result-object v1

    .line 132
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 133
    .line 134
    .line 135
    move-result v2

    .line 136
    if-eqz v2, :cond_6

    .line 137
    .line 138
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    move-result-object v2

    .line 142
    check-cast v2, LW3/h;

    .line 143
    .line 144
    invoke-virtual {v2, p1, p2, v0, p3}, LW3/h;->f(LG3/C;LG3/j;LG3/c;LG3/o;)LG3/o;

    .line 145
    .line 146
    .line 147
    move-result-object p3

    .line 148
    goto :goto_1

    .line 149
    :cond_6
    return-object p3
.end method

.method public abstract b(LG3/E;LG3/j;)LG3/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/E;",
            "LG3/j;",
            ")",
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation
.end method

.method public c(LG3/C;LG3/j;)LS3/h;
    .locals 4

    .line 1
    invoke-virtual {p2}, LG3/j;->g()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p1, v0}, LI3/i;->P(Ljava/lang/Class;)LG3/c;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, LG3/c;->z()LO3/b;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {p1}, LI3/i;->l()LG3/b;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v1, p1, v0, p2}, LG3/b;->q0(LI3/i;LO3/b;LG3/j;)LS3/g;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    const/4 v2, 0x0

    .line 22
    if-nez v1, :cond_0

    .line 23
    .line 24
    invoke-virtual {p1, p2}, LI3/i;->C(LG3/j;)LS3/g;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    move-object v0, v2

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    invoke-virtual {p1}, LI3/j;->K()LS3/d;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    invoke-virtual {v3, p1, v0}, LS3/d;->c(LI3/i;LO3/b;)Ljava/util/Collection;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    :goto_0
    if-nez v1, :cond_1

    .line 39
    .line 40
    return-object v2

    .line 41
    :cond_1
    invoke-interface {v1, p1, p2, v0}, LS3/g;->f(LG3/C;LG3/j;Ljava/util/Collection;)LS3/h;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    return-object p1
.end method

.method public final d(LW3/s;)LW3/r;
    .locals 1

    .line 1
    iget-object v0, p0, LW3/b;->a:LI3/m;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LI3/m;->g(LW3/s;)LI3/m;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, LW3/b;->L(LI3/m;)LW3/r;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public final e(LW3/s;)LW3/r;
    .locals 1

    .line 1
    iget-object v0, p0, LW3/b;->a:LI3/m;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LI3/m;->h(LW3/s;)LI3/m;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, LW3/b;->L(LI3/m;)LW3/r;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public final f(LW3/h;)LW3/r;
    .locals 1

    .line 1
    iget-object v0, p0, LW3/b;->a:LI3/m;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LI3/m;->i(LW3/h;)LI3/m;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, LW3/b;->L(LI3/m;)LW3/r;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public g(LG3/E;LG3/c;LY3/u;)LY3/u;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    invoke-virtual {p3}, LY3/u;->B()LG3/j;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-class v1, Ljava/util/Map;

    .line 6
    .line 7
    invoke-virtual {p0, p1, p2, v0, v1}, LW3/b;->i(LG3/E;LG3/c;LG3/j;Ljava/lang/Class;)Lv3/u$b;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    if-nez p2, :cond_0

    .line 12
    .line 13
    sget-object v1, Lv3/u$a;->g:Lv3/u$a;

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-virtual {p2}, Lv3/u$b;->g()Lv3/u$a;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    :goto_0
    sget-object v2, Lv3/u$a;->g:Lv3/u$a;

    .line 21
    .line 22
    const/4 v3, 0x0

    .line 23
    const/4 v4, 0x1

    .line 24
    if-eq v1, v2, :cond_8

    .line 25
    .line 26
    sget-object v2, Lv3/u$a;->a:Lv3/u$a;

    .line 27
    .line 28
    if-ne v1, v2, :cond_1

    .line 29
    .line 30
    goto :goto_2

    .line 31
    :cond_1
    sget-object v2, LW3/b$a;->b:[I

    .line 32
    .line 33
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    aget v1, v2, v1

    .line 38
    .line 39
    if-eq v1, v4, :cond_6

    .line 40
    .line 41
    const/4 v2, 0x2

    .line 42
    if-eq v1, v2, :cond_5

    .line 43
    .line 44
    const/4 v0, 0x3

    .line 45
    if-eq v1, v0, :cond_4

    .line 46
    .line 47
    const/4 v0, 0x4

    .line 48
    if-eq v1, v0, :cond_2

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_2
    invoke-virtual {p2}, Lv3/u$b;->f()Ljava/lang/Class;

    .line 52
    .line 53
    .line 54
    move-result-object p2

    .line 55
    invoke-virtual {p1, v3, p2}, LG3/E;->w0(LO3/s;Ljava/lang/Class;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    if-nez v3, :cond_3

    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_3
    invoke-virtual {p1, v3}, LG3/E;->x0(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result v4

    .line 66
    goto :goto_1

    .line 67
    :cond_4
    sget-object v3, LY3/u;->q:Ljava/lang/Object;

    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_5
    invoke-virtual {v0}, LE3/a;->w()Z

    .line 71
    .line 72
    .line 73
    move-result p1

    .line 74
    if-eqz p1, :cond_7

    .line 75
    .line 76
    sget-object v3, LY3/u;->q:Ljava/lang/Object;

    .line 77
    .line 78
    goto :goto_1

    .line 79
    :cond_6
    invoke-static {v0}, La4/e;->a(LG3/j;)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v3

    .line 83
    if-eqz v3, :cond_7

    .line 84
    .line 85
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    invoke-virtual {p1}, Ljava/lang/Class;->isArray()Z

    .line 90
    .line 91
    .line 92
    move-result p1

    .line 93
    if-eqz p1, :cond_7

    .line 94
    .line 95
    invoke-static {v3}, La4/c;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v3

    .line 99
    :cond_7
    :goto_1
    invoke-virtual {p3, v3, v4}, LY3/u;->e0(Ljava/lang/Object;Z)LY3/u;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    return-object p1

    .line 104
    :cond_8
    :goto_2
    sget-object p2, LG3/D;->s:LG3/D;

    .line 105
    .line 106
    invoke-virtual {p1, p2}, LG3/E;->y0(LG3/D;)Z

    .line 107
    .line 108
    .line 109
    move-result p1

    .line 110
    if-nez p1, :cond_9

    .line 111
    .line 112
    invoke-virtual {p3, v3, v4}, LY3/u;->e0(Ljava/lang/Object;Z)LY3/u;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    return-object p1

    .line 117
    :cond_9
    return-object p3
.end method

.method public h(LG3/E;LO3/a;)LG3/o;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/E;",
            "LO3/a;",
            ")",
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, LG3/E;->o()LG3/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p2}, LG3/b;->j(LO3/a;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p1, p2, v0}, LG3/E;->J0(LO3/a;Ljava/lang/Object;)LG3/o;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1

    .line 16
    :cond_0
    const/4 p1, 0x0

    .line 17
    return-object p1
.end method

.method public i(LG3/E;LG3/c;LG3/j;Ljava/lang/Class;)Lv3/u$b;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/E;",
            "LG3/c;",
            "LG3/j;",
            "Ljava/lang/Class<",
            "*>;)",
            "Lv3/u$b;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, LG3/E;->j0()LG3/C;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, LI3/j;->y()Lv3/u$b;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p2, v0}, LG3/c;->u(Lv3/u$b;)Lv3/u$b;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    invoke-virtual {p1, p4, p2}, LI3/i;->A(Ljava/lang/Class;Lv3/u$b;)Lv3/u$b;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    invoke-virtual {p3}, LG3/j;->g()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    move-result-object p3

    .line 21
    const/4 p4, 0x0

    .line 22
    invoke-virtual {p1, p3, p4}, LI3/i;->A(Ljava/lang/Class;Lv3/u$b;)Lv3/u$b;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    if-eqz p1, :cond_1

    .line 27
    .line 28
    sget-object p3, LW3/b$a;->b:[I

    .line 29
    .line 30
    invoke-virtual {p1}, Lv3/u$b;->i()Lv3/u$a;

    .line 31
    .line 32
    .line 33
    move-result-object p4

    .line 34
    invoke-virtual {p4}, Ljava/lang/Enum;->ordinal()I

    .line 35
    .line 36
    .line 37
    move-result p4

    .line 38
    aget p3, p3, p4

    .line 39
    .line 40
    const/4 p4, 0x4

    .line 41
    if-eq p3, p4, :cond_0

    .line 42
    .line 43
    const/4 p4, 0x6

    .line 44
    if-eq p3, p4, :cond_1

    .line 45
    .line 46
    invoke-virtual {p1}, Lv3/u$b;->i()Lv3/u$a;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-virtual {p2, p1}, Lv3/u$b;->m(Lv3/u$a;)Lv3/u$b;

    .line 51
    .line 52
    .line 53
    move-result-object p2

    .line 54
    goto :goto_0

    .line 55
    :cond_0
    invoke-virtual {p1}, Lv3/u$b;->f()Ljava/lang/Class;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    invoke-virtual {p2, p1}, Lv3/u$b;->l(Ljava/lang/Class;)Lv3/u$b;

    .line 60
    .line 61
    .line 62
    move-result-object p2

    .line 63
    :cond_1
    :goto_0
    return-object p2
.end method

.method public j(LG3/E;LO3/a;)LG3/o;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/E;",
            "LO3/a;",
            ")",
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, LG3/E;->o()LG3/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p2}, LG3/b;->C(LO3/a;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p1, p2, v0}, LG3/E;->J0(LO3/a;Ljava/lang/Object;)LG3/o;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1

    .line 16
    :cond_0
    const/4 p1, 0x0

    .line 17
    return-object p1
.end method

.method public k(LG3/E;LZ3/a;LG3/c;ZLS3/h;LG3/o;)LG3/o;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/E;",
            "LZ3/a;",
            "LG3/c;",
            "Z",
            "LS3/h;",
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;)",
            "LG3/o<",
            "*>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, LG3/E;->j0()LG3/C;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0}, LW3/b;->w()Ljava/lang/Iterable;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 10
    .line 11
    .line 12
    move-result-object v6

    .line 13
    const/4 v0, 0x0

    .line 14
    :cond_0
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_1

    .line 19
    .line 20
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    check-cast v0, LW3/s;

    .line 25
    .line 26
    move-object v1, p1

    .line 27
    move-object v2, p2

    .line 28
    move-object v3, p3

    .line 29
    move-object v4, p5

    .line 30
    move-object v5, p6

    .line 31
    invoke-interface/range {v0 .. v5}, LW3/s;->f(LG3/C;LZ3/a;LG3/c;LS3/h;LG3/o;)LG3/o;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    if-eqz v0, :cond_0

    .line 36
    .line 37
    :cond_1
    if-nez v0, :cond_5

    .line 38
    .line 39
    invoke-virtual {p2}, LG3/j;->g()Ljava/lang/Class;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    if-eqz p6, :cond_2

    .line 44
    .line 45
    invoke-static {p6}, La4/h;->X(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    if-eqz v2, :cond_4

    .line 50
    .line 51
    :cond_2
    const-class v0, [Ljava/lang/String;

    .line 52
    .line 53
    if-ne v0, v1, :cond_3

    .line 54
    .line 55
    sget-object v0, LX3/o;->g:LX3/o;

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_3
    invoke-static {v1}, LY3/G;->a(Ljava/lang/Class;)LG3/o;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    :cond_4
    :goto_0
    if-nez v0, :cond_5

    .line 63
    .line 64
    new-instance v0, LY3/z;

    .line 65
    .line 66
    invoke-virtual {p2}, LZ3/a;->G()LG3/j;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    invoke-direct {v0, v1, p4, p5, p6}, LY3/z;-><init>(LG3/j;ZLS3/h;LG3/o;)V

    .line 71
    .line 72
    .line 73
    :cond_5
    iget-object p4, p0, LW3/b;->a:LI3/m;

    .line 74
    .line 75
    invoke-virtual {p4}, LI3/m;->b()Z

    .line 76
    .line 77
    .line 78
    move-result p4

    .line 79
    if-eqz p4, :cond_6

    .line 80
    .line 81
    iget-object p4, p0, LW3/b;->a:LI3/m;

    .line 82
    .line 83
    invoke-virtual {p4}, LI3/m;->e()Ljava/lang/Iterable;

    .line 84
    .line 85
    .line 86
    move-result-object p4

    .line 87
    invoke-interface {p4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 88
    .line 89
    .line 90
    move-result-object p4

    .line 91
    :goto_1
    invoke-interface {p4}, Ljava/util/Iterator;->hasNext()Z

    .line 92
    .line 93
    .line 94
    move-result p5

    .line 95
    if-eqz p5, :cond_6

    .line 96
    .line 97
    invoke-interface {p4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object p5

    .line 101
    check-cast p5, LW3/h;

    .line 102
    .line 103
    invoke-virtual {p5, p1, p2, p3, v0}, LW3/h;->b(LG3/C;LZ3/a;LG3/c;LG3/o;)LG3/o;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    goto :goto_1

    .line 108
    :cond_6
    return-object v0
.end method

.method public l(LG3/E;LZ3/i;LG3/c;ZLS3/h;LG3/o;)LG3/o;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/E;",
            "LZ3/i;",
            "LG3/c;",
            "Z",
            "LS3/h;",
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;)",
            "LG3/o<",
            "*>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, LZ3/i;->Q()LG3/j;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-class v1, Ljava/util/concurrent/atomic/AtomicReference;

    .line 6
    .line 7
    invoke-virtual {p0, p1, p3, v0, v1}, LW3/b;->i(LG3/E;LG3/c;LG3/j;Ljava/lang/Class;)Lv3/u$b;

    .line 8
    .line 9
    .line 10
    move-result-object p3

    .line 11
    if-nez p3, :cond_0

    .line 12
    .line 13
    sget-object v1, Lv3/u$a;->g:Lv3/u$a;

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-virtual {p3}, Lv3/u$b;->g()Lv3/u$a;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    :goto_0
    sget-object v2, Lv3/u$a;->g:Lv3/u$a;

    .line 21
    .line 22
    const/4 v3, 0x0

    .line 23
    if-eq v1, v2, :cond_7

    .line 24
    .line 25
    sget-object v2, Lv3/u$a;->a:Lv3/u$a;

    .line 26
    .line 27
    if-ne v1, v2, :cond_1

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_1
    sget-object v2, LW3/b$a;->b:[I

    .line 31
    .line 32
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    aget v1, v2, v1

    .line 37
    .line 38
    const/4 v2, 0x1

    .line 39
    if-eq v1, v2, :cond_6

    .line 40
    .line 41
    const/4 v4, 0x2

    .line 42
    if-eq v1, v4, :cond_5

    .line 43
    .line 44
    const/4 v0, 0x3

    .line 45
    if-eq v1, v0, :cond_4

    .line 46
    .line 47
    const/4 v0, 0x4

    .line 48
    if-eq v1, v0, :cond_2

    .line 49
    .line 50
    goto :goto_2

    .line 51
    :cond_2
    invoke-virtual {p3}, Lv3/u$b;->f()Ljava/lang/Class;

    .line 52
    .line 53
    .line 54
    move-result-object p3

    .line 55
    invoke-virtual {p1, v3, p3}, LG3/E;->w0(LO3/s;Ljava/lang/Class;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    if-nez v3, :cond_3

    .line 60
    .line 61
    goto :goto_2

    .line 62
    :cond_3
    invoke-virtual {p1, v3}, LG3/E;->x0(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result v2

    .line 66
    goto :goto_2

    .line 67
    :cond_4
    sget-object v3, LY3/u;->q:Ljava/lang/Object;

    .line 68
    .line 69
    goto :goto_2

    .line 70
    :cond_5
    invoke-virtual {v0}, LE3/a;->w()Z

    .line 71
    .line 72
    .line 73
    move-result p1

    .line 74
    if-eqz p1, :cond_8

    .line 75
    .line 76
    sget-object v3, LY3/u;->q:Ljava/lang/Object;

    .line 77
    .line 78
    goto :goto_2

    .line 79
    :cond_6
    invoke-static {v0}, La4/e;->a(LG3/j;)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v3

    .line 83
    if-eqz v3, :cond_8

    .line 84
    .line 85
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    invoke-virtual {p1}, Ljava/lang/Class;->isArray()Z

    .line 90
    .line 91
    .line 92
    move-result p1

    .line 93
    if-eqz p1, :cond_8

    .line 94
    .line 95
    invoke-static {v3}, La4/c;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v3

    .line 99
    goto :goto_2

    .line 100
    :cond_7
    :goto_1
    const/4 v2, 0x0

    .line 101
    :cond_8
    :goto_2
    new-instance p1, LY3/c;

    .line 102
    .line 103
    invoke-direct {p1, p2, p4, p5, p6}, LY3/c;-><init>(LZ3/i;ZLS3/h;LG3/o;)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {p1, v3, v2}, LY3/c;->G(Ljava/lang/Object;Z)LY3/B;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    return-object p1
.end method

.method public m(LG3/E;LZ3/e;LG3/c;ZLS3/h;LG3/o;)LG3/o;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/E;",
            "LZ3/e;",
            "LG3/c;",
            "Z",
            "LS3/h;",
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;)",
            "LG3/o<",
            "*>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, LG3/E;->j0()LG3/C;

    .line 2
    .line 3
    .line 4
    move-result-object v6

    .line 5
    invoke-virtual {p0}, LW3/b;->w()Ljava/lang/Iterable;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 10
    .line 11
    .line 12
    move-result-object v7

    .line 13
    const/4 v8, 0x0

    .line 14
    move-object v0, v8

    .line 15
    :cond_0
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_1

    .line 20
    .line 21
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, LW3/s;

    .line 26
    .line 27
    move-object v1, v6

    .line 28
    move-object v2, p2

    .line 29
    move-object v3, p3

    .line 30
    move-object v4, p5

    .line 31
    move-object v5, p6

    .line 32
    invoke-interface/range {v0 .. v5}, LW3/s;->c(LG3/C;LZ3/e;LG3/c;LS3/h;LG3/o;)LG3/o;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    if-eqz v0, :cond_0

    .line 37
    .line 38
    :cond_1
    if-nez v0, :cond_8

    .line 39
    .line 40
    invoke-virtual {p0, p1, p2, p3}, LW3/b;->D(LG3/E;LG3/j;LG3/c;)LG3/o;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    if-nez v0, :cond_8

    .line 45
    .line 46
    invoke-virtual {p3, v8}, LG3/c;->l(Lv3/n$d;)Lv3/n$d;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    if-eqz p1, :cond_2

    .line 51
    .line 52
    invoke-virtual {p1}, Lv3/n$d;->m()Lv3/n$c;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    sget-object v1, Lv3/n$c;->e:Lv3/n$c;

    .line 57
    .line 58
    if-ne p1, v1, :cond_2

    .line 59
    .line 60
    return-object v8

    .line 61
    :cond_2
    invoke-virtual {p2}, LG3/j;->g()Ljava/lang/Class;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    const-class v1, Ljava/util/EnumSet;

    .line 66
    .line 67
    invoke-virtual {v1, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    if-eqz v1, :cond_4

    .line 72
    .line 73
    invoke-virtual {p2}, LZ3/d;->G()LG3/j;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    invoke-virtual {p1}, LG3/j;->r()Z

    .line 78
    .line 79
    .line 80
    move-result p4

    .line 81
    if-nez p4, :cond_3

    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_3
    move-object v8, p1

    .line 85
    :goto_0
    invoke-virtual {p0, v8}, LW3/b;->q(LG3/j;)LG3/o;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    goto :goto_3

    .line 90
    :cond_4
    invoke-virtual {p2}, LZ3/d;->G()LG3/j;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    invoke-virtual {v1}, LG3/j;->g()Ljava/lang/Class;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    invoke-virtual {p0, p1}, LW3/b;->I(Ljava/lang/Class;)Z

    .line 99
    .line 100
    .line 101
    move-result p1

    .line 102
    const-class v2, Ljava/lang/String;

    .line 103
    .line 104
    if-eqz p1, :cond_6

    .line 105
    .line 106
    if-ne v1, v2, :cond_5

    .line 107
    .line 108
    invoke-static {p6}, La4/h;->X(Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    move-result p1

    .line 112
    if-eqz p1, :cond_7

    .line 113
    .line 114
    sget-object p1, LX3/f;->d:LX3/f;

    .line 115
    .line 116
    :goto_1
    move-object v0, p1

    .line 117
    goto :goto_2

    .line 118
    :cond_5
    invoke-virtual {p2}, LZ3/d;->G()LG3/j;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    invoke-virtual {p0, p1, p4, p5, p6}, LW3/b;->r(LG3/j;ZLS3/h;LG3/o;)LW3/i;

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    goto :goto_1

    .line 127
    :cond_6
    if-ne v1, v2, :cond_7

    .line 128
    .line 129
    invoke-static {p6}, La4/h;->X(Ljava/lang/Object;)Z

    .line 130
    .line 131
    .line 132
    move-result p1

    .line 133
    if-eqz p1, :cond_7

    .line 134
    .line 135
    sget-object p1, LX3/p;->d:LX3/p;

    .line 136
    .line 137
    goto :goto_1

    .line 138
    :cond_7
    :goto_2
    if-nez v0, :cond_8

    .line 139
    .line 140
    invoke-virtual {p2}, LZ3/d;->G()LG3/j;

    .line 141
    .line 142
    .line 143
    move-result-object p1

    .line 144
    invoke-virtual {p0, p1, p4, p5, p6}, LW3/b;->n(LG3/j;ZLS3/h;LG3/o;)LW3/i;

    .line 145
    .line 146
    .line 147
    move-result-object v0

    .line 148
    :cond_8
    :goto_3
    iget-object p1, p0, LW3/b;->a:LI3/m;

    .line 149
    .line 150
    invoke-virtual {p1}, LI3/m;->b()Z

    .line 151
    .line 152
    .line 153
    move-result p1

    .line 154
    if-eqz p1, :cond_9

    .line 155
    .line 156
    iget-object p1, p0, LW3/b;->a:LI3/m;

    .line 157
    .line 158
    invoke-virtual {p1}, LI3/m;->e()Ljava/lang/Iterable;

    .line 159
    .line 160
    .line 161
    move-result-object p1

    .line 162
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 163
    .line 164
    .line 165
    move-result-object p1

    .line 166
    :goto_4
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 167
    .line 168
    .line 169
    move-result p4

    .line 170
    if-eqz p4, :cond_9

    .line 171
    .line 172
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    move-result-object p4

    .line 176
    check-cast p4, LW3/h;

    .line 177
    .line 178
    invoke-virtual {p4, v6, p2, p3, v0}, LW3/h;->d(LG3/C;LZ3/e;LG3/c;LG3/o;)LG3/o;

    .line 179
    .line 180
    .line 181
    move-result-object v0

    .line 182
    goto :goto_4

    .line 183
    :cond_9
    return-object v0
.end method

.method public n(LG3/j;ZLS3/h;LG3/o;)LW3/i;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/j;",
            "Z",
            "LS3/h;",
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;)",
            "LW3/i<",
            "*>;"
        }
    .end annotation

    .line 1
    new-instance v0, LY3/j;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2, p3, p4}, LY3/j;-><init>(LG3/j;ZLS3/h;LG3/o;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public o(LG3/E;LG3/j;LG3/c;Z)LG3/o;
    .locals 18
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/E;",
            "LG3/j;",
            "LG3/c;",
            "Z)",
            "LG3/o<",
            "*>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    move-object/from16 v8, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v7, p3

    .line 6
    .line 7
    invoke-virtual/range {p1 .. p1}, LG3/E;->j0()LG3/C;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-nez p4, :cond_1

    .line 12
    .line 13
    invoke-virtual/range {p2 .. p2}, LG3/j;->c0()Z

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    if-eqz v2, :cond_1

    .line 18
    .line 19
    invoke-virtual/range {p2 .. p2}, LG3/j;->q()Z

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    if-eqz v2, :cond_0

    .line 24
    .line 25
    invoke-virtual/range {p2 .. p2}, LG3/j;->G()LG3/j;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-virtual {v2}, LG3/j;->X()Z

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    if-nez v2, :cond_1

    .line 34
    .line 35
    :cond_0
    const/4 v2, 0x1

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    move/from16 v2, p4

    .line 38
    .line 39
    :goto_0
    invoke-virtual/range {p2 .. p2}, LG3/j;->G()LG3/j;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    invoke-virtual {v8, v0, v3}, LW3/b;->c(LG3/C;LG3/j;)LS3/h;

    .line 44
    .line 45
    .line 46
    move-result-object v16

    .line 47
    if-eqz v16, :cond_2

    .line 48
    .line 49
    const/4 v2, 0x0

    .line 50
    const/4 v4, 0x0

    .line 51
    goto :goto_1

    .line 52
    :cond_2
    move v4, v2

    .line 53
    :goto_1
    invoke-virtual/range {p3 .. p3}, LG3/c;->z()LO3/b;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    invoke-virtual {v8, v1, v2}, LW3/b;->h(LG3/E;LO3/a;)LG3/o;

    .line 58
    .line 59
    .line 60
    move-result-object v17

    .line 61
    invoke-virtual/range {p2 .. p2}, LG3/j;->u()Z

    .line 62
    .line 63
    .line 64
    move-result v2

    .line 65
    const/4 v3, 0x0

    .line 66
    if-eqz v2, :cond_8

    .line 67
    .line 68
    move-object/from16 v2, p2

    .line 69
    .line 70
    check-cast v2, LZ3/f;

    .line 71
    .line 72
    invoke-virtual/range {p3 .. p3}, LG3/c;->z()LO3/b;

    .line 73
    .line 74
    .line 75
    move-result-object v5

    .line 76
    invoke-virtual {v8, v1, v5}, LW3/b;->j(LG3/E;LO3/a;)LG3/o;

    .line 77
    .line 78
    .line 79
    move-result-object v5

    .line 80
    invoke-virtual {v2}, LZ3/f;->o0()Z

    .line 81
    .line 82
    .line 83
    move-result v6

    .line 84
    if-eqz v6, :cond_3

    .line 85
    .line 86
    check-cast v2, LZ3/g;

    .line 87
    .line 88
    move-object/from16 v0, p0

    .line 89
    .line 90
    move-object/from16 v1, p1

    .line 91
    .line 92
    move-object/from16 v3, p3

    .line 93
    .line 94
    move-object/from16 v6, v16

    .line 95
    .line 96
    move-object/from16 v7, v17

    .line 97
    .line 98
    invoke-virtual/range {v0 .. v7}, LW3/b;->v(LG3/E;LZ3/g;LG3/c;ZLG3/o;LS3/h;LG3/o;)LG3/o;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    return-object v0

    .line 103
    :cond_3
    invoke-virtual/range {p0 .. p0}, LW3/b;->w()Ljava/lang/Iterable;

    .line 104
    .line 105
    .line 106
    move-result-object v4

    .line 107
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 108
    .line 109
    .line 110
    move-result-object v4

    .line 111
    :cond_4
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 112
    .line 113
    .line 114
    move-result v6

    .line 115
    if-eqz v6, :cond_5

    .line 116
    .line 117
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object v3

    .line 121
    move-object v9, v3

    .line 122
    check-cast v9, LW3/s;

    .line 123
    .line 124
    move-object v10, v0

    .line 125
    move-object v11, v2

    .line 126
    move-object/from16 v12, p3

    .line 127
    .line 128
    move-object v13, v5

    .line 129
    move-object/from16 v14, v16

    .line 130
    .line 131
    move-object/from16 v15, v17

    .line 132
    .line 133
    invoke-interface/range {v9 .. v15}, LW3/s;->b(LG3/C;LZ3/f;LG3/c;LG3/o;LS3/h;LG3/o;)LG3/o;

    .line 134
    .line 135
    .line 136
    move-result-object v3

    .line 137
    if-eqz v3, :cond_4

    .line 138
    .line 139
    :cond_5
    if-nez v3, :cond_6

    .line 140
    .line 141
    invoke-virtual/range {p0 .. p3}, LW3/b;->D(LG3/E;LG3/j;LG3/c;)LG3/o;

    .line 142
    .line 143
    .line 144
    move-result-object v3

    .line 145
    :cond_6
    if-eqz v3, :cond_7

    .line 146
    .line 147
    iget-object v1, v8, LW3/b;->a:LI3/m;

    .line 148
    .line 149
    invoke-virtual {v1}, LI3/m;->b()Z

    .line 150
    .line 151
    .line 152
    move-result v1

    .line 153
    if-eqz v1, :cond_7

    .line 154
    .line 155
    iget-object v1, v8, LW3/b;->a:LI3/m;

    .line 156
    .line 157
    invoke-virtual {v1}, LI3/m;->e()Ljava/lang/Iterable;

    .line 158
    .line 159
    .line 160
    move-result-object v1

    .line 161
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 162
    .line 163
    .line 164
    move-result-object v1

    .line 165
    :goto_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 166
    .line 167
    .line 168
    move-result v4

    .line 169
    if-eqz v4, :cond_7

    .line 170
    .line 171
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 172
    .line 173
    .line 174
    move-result-object v4

    .line 175
    check-cast v4, LW3/h;

    .line 176
    .line 177
    invoke-virtual {v4, v0, v2, v7, v3}, LW3/h;->g(LG3/C;LZ3/f;LG3/c;LG3/o;)LG3/o;

    .line 178
    .line 179
    .line 180
    move-result-object v3

    .line 181
    goto :goto_2

    .line 182
    :cond_7
    return-object v3

    .line 183
    :cond_8
    invoke-virtual/range {p2 .. p2}, LG3/j;->o()Z

    .line 184
    .line 185
    .line 186
    move-result v2

    .line 187
    if-eqz v2, :cond_e

    .line 188
    .line 189
    move-object/from16 v9, p2

    .line 190
    .line 191
    check-cast v9, LZ3/d;

    .line 192
    .line 193
    invoke-virtual {v9}, LZ3/d;->q0()Z

    .line 194
    .line 195
    .line 196
    move-result v2

    .line 197
    if-eqz v2, :cond_9

    .line 198
    .line 199
    move-object v2, v9

    .line 200
    check-cast v2, LZ3/e;

    .line 201
    .line 202
    move-object/from16 v0, p0

    .line 203
    .line 204
    move-object/from16 v1, p1

    .line 205
    .line 206
    move-object/from16 v3, p3

    .line 207
    .line 208
    move-object/from16 v5, v16

    .line 209
    .line 210
    move-object/from16 v6, v17

    .line 211
    .line 212
    invoke-virtual/range {v0 .. v6}, LW3/b;->m(LG3/E;LZ3/e;LG3/c;ZLS3/h;LG3/o;)LG3/o;

    .line 213
    .line 214
    .line 215
    move-result-object v0

    .line 216
    return-object v0

    .line 217
    :cond_9
    invoke-virtual/range {p0 .. p0}, LW3/b;->w()Ljava/lang/Iterable;

    .line 218
    .line 219
    .line 220
    move-result-object v2

    .line 221
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 222
    .line 223
    .line 224
    move-result-object v10

    .line 225
    :goto_3
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    .line 226
    .line 227
    .line 228
    move-result v2

    .line 229
    if-eqz v2, :cond_b

    .line 230
    .line 231
    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 232
    .line 233
    .line 234
    move-result-object v2

    .line 235
    check-cast v2, LW3/s;

    .line 236
    .line 237
    move-object v3, v0

    .line 238
    move-object v4, v9

    .line 239
    move-object/from16 v5, p3

    .line 240
    .line 241
    move-object/from16 v6, v16

    .line 242
    .line 243
    move-object v11, v7

    .line 244
    move-object/from16 v7, v17

    .line 245
    .line 246
    invoke-interface/range {v2 .. v7}, LW3/s;->d(LG3/C;LZ3/d;LG3/c;LS3/h;LG3/o;)LG3/o;

    .line 247
    .line 248
    .line 249
    move-result-object v3

    .line 250
    if-eqz v3, :cond_a

    .line 251
    .line 252
    goto :goto_4

    .line 253
    :cond_a
    move-object v7, v11

    .line 254
    goto :goto_3

    .line 255
    :cond_b
    move-object v11, v7

    .line 256
    :goto_4
    if-nez v3, :cond_c

    .line 257
    .line 258
    invoke-virtual/range {p0 .. p3}, LW3/b;->D(LG3/E;LG3/j;LG3/c;)LG3/o;

    .line 259
    .line 260
    .line 261
    move-result-object v3

    .line 262
    :cond_c
    if-eqz v3, :cond_d

    .line 263
    .line 264
    iget-object v1, v8, LW3/b;->a:LI3/m;

    .line 265
    .line 266
    invoke-virtual {v1}, LI3/m;->b()Z

    .line 267
    .line 268
    .line 269
    move-result v1

    .line 270
    if-eqz v1, :cond_d

    .line 271
    .line 272
    iget-object v1, v8, LW3/b;->a:LI3/m;

    .line 273
    .line 274
    invoke-virtual {v1}, LI3/m;->e()Ljava/lang/Iterable;

    .line 275
    .line 276
    .line 277
    move-result-object v1

    .line 278
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 279
    .line 280
    .line 281
    move-result-object v1

    .line 282
    :goto_5
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 283
    .line 284
    .line 285
    move-result v2

    .line 286
    if-eqz v2, :cond_d

    .line 287
    .line 288
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 289
    .line 290
    .line 291
    move-result-object v2

    .line 292
    check-cast v2, LW3/h;

    .line 293
    .line 294
    invoke-virtual {v2, v0, v9, v11, v3}, LW3/h;->c(LG3/C;LZ3/d;LG3/c;LG3/o;)LG3/o;

    .line 295
    .line 296
    .line 297
    move-result-object v3

    .line 298
    goto :goto_5

    .line 299
    :cond_d
    return-object v3

    .line 300
    :cond_e
    move-object v11, v7

    .line 301
    invoke-virtual/range {p2 .. p2}, LG3/j;->m()Z

    .line 302
    .line 303
    .line 304
    move-result v0

    .line 305
    if-eqz v0, :cond_f

    .line 306
    .line 307
    move-object/from16 v2, p2

    .line 308
    .line 309
    check-cast v2, LZ3/a;

    .line 310
    .line 311
    move-object/from16 v0, p0

    .line 312
    .line 313
    move-object/from16 v1, p1

    .line 314
    .line 315
    move-object/from16 v3, p3

    .line 316
    .line 317
    move-object/from16 v5, v16

    .line 318
    .line 319
    move-object/from16 v6, v17

    .line 320
    .line 321
    invoke-virtual/range {v0 .. v6}, LW3/b;->k(LG3/E;LZ3/a;LG3/c;ZLS3/h;LG3/o;)LG3/o;

    .line 322
    .line 323
    .line 324
    move-result-object v0

    .line 325
    return-object v0

    .line 326
    :cond_f
    return-object v3
.end method

.method public p(LG3/C;LG3/j;LG3/c;)LG3/o;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/C;",
            "LG3/j;",
            "LG3/c;",
            ")",
            "LG3/o<",
            "*>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p3, v0}, LG3/c;->l(Lv3/n$d;)Lv3/n$d;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    invoke-virtual {v1}, Lv3/n$d;->m()Lv3/n$c;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    sget-object v3, Lv3/n$c;->e:Lv3/n$c;

    .line 13
    .line 14
    if-ne v2, v3, :cond_0

    .line 15
    .line 16
    check-cast p3, LO3/q;

    .line 17
    .line 18
    const-string p1, "declaringClass"

    .line 19
    .line 20
    invoke-virtual {p3, p1}, LO3/q;->U(Ljava/lang/String;)Z

    .line 21
    .line 22
    .line 23
    return-object v0

    .line 24
    :cond_0
    invoke-virtual {p2}, LG3/j;->g()Ljava/lang/Class;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-static {v0, p1, p3, v1}, LY3/m;->B(Ljava/lang/Class;LG3/C;LG3/c;Lv3/n$d;)LY3/m;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    iget-object v1, p0, LW3/b;->a:LI3/m;

    .line 33
    .line 34
    invoke-virtual {v1}, LI3/m;->b()Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-eqz v1, :cond_1

    .line 39
    .line 40
    iget-object v1, p0, LW3/b;->a:LI3/m;

    .line 41
    .line 42
    invoke-virtual {v1}, LI3/m;->e()Ljava/lang/Iterable;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 51
    .line 52
    .line 53
    move-result v2

    .line 54
    if-eqz v2, :cond_1

    .line 55
    .line 56
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    check-cast v2, LW3/h;

    .line 61
    .line 62
    invoke-virtual {v2, p1, p2, p3, v0}, LW3/h;->e(LG3/C;LG3/j;LG3/c;LG3/o;)LG3/o;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    goto :goto_0

    .line 67
    :cond_1
    return-object v0
.end method

.method public q(LG3/j;)LG3/o;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/j;",
            ")",
            "LG3/o<",
            "*>;"
        }
    .end annotation

    .line 1
    new-instance v0, LY3/n;

    .line 2
    .line 3
    invoke-direct {v0, p1}, LY3/n;-><init>(LG3/j;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public r(LG3/j;ZLS3/h;LG3/o;)LW3/i;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/j;",
            "Z",
            "LS3/h;",
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;)",
            "LW3/i<",
            "*>;"
        }
    .end annotation

    .line 1
    new-instance v0, LX3/e;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2, p3, p4}, LX3/e;-><init>(LG3/j;ZLS3/h;LG3/o;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public s(LG3/C;LG3/j;LG3/c;ZLG3/j;)LG3/o;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/C;",
            "LG3/j;",
            "LG3/c;",
            "Z",
            "LG3/j;",
            ")",
            "LG3/o<",
            "*>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    new-instance p2, LY3/r;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p5}, LW3/b;->c(LG3/C;LG3/j;)LS3/h;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-direct {p2, p5, p4, p1}, LY3/r;-><init>(LG3/j;ZLS3/h;)V

    .line 8
    .line 9
    .line 10
    return-object p2
.end method

.method public t(LG3/C;LG3/j;LG3/c;ZLG3/j;)LG3/o;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/C;",
            "LG3/j;",
            "LG3/c;",
            "Z",
            "LG3/j;",
            ")",
            "LG3/o<",
            "*>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    new-instance p2, LX3/g;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p5}, LW3/b;->c(LG3/C;LG3/j;)LS3/h;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-direct {p2, p5, p4, p1}, LX3/g;-><init>(LG3/j;ZLS3/h;)V

    .line 8
    .line 9
    .line 10
    return-object p2
.end method

.method public u(LG3/E;LG3/j;LG3/c;ZLG3/j;LG3/j;)LG3/o;
    .locals 14
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/E;",
            "LG3/j;",
            "LG3/c;",
            "Z",
            "LG3/j;",
            "LG3/j;",
            ")",
            "LG3/o<",
            "*>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    move-object v0, p0

    .line 2
    move-object v1, p1

    .line 3
    move-object/from16 v2, p3

    .line 4
    .line 5
    const-class v3, Ljava/util/Map$Entry;

    .line 6
    .line 7
    invoke-virtual {p1, v3}, LG3/E;->r(Ljava/lang/Class;)Lv3/n$d;

    .line 8
    .line 9
    .line 10
    move-result-object v4

    .line 11
    const/4 v5, 0x0

    .line 12
    invoke-virtual {v2, v5}, LG3/c;->l(Lv3/n$d;)Lv3/n$d;

    .line 13
    .line 14
    .line 15
    move-result-object v6

    .line 16
    invoke-static {v6, v4}, Lv3/n$d;->u(Lv3/n$d;Lv3/n$d;)Lv3/n$d;

    .line 17
    .line 18
    .line 19
    move-result-object v4

    .line 20
    invoke-virtual {v4}, Lv3/n$d;->m()Lv3/n$c;

    .line 21
    .line 22
    .line 23
    move-result-object v4

    .line 24
    sget-object v6, Lv3/n$c;->e:Lv3/n$c;

    .line 25
    .line 26
    if-ne v4, v6, :cond_0

    .line 27
    .line 28
    return-object v5

    .line 29
    :cond_0
    new-instance v4, LX3/h;

    .line 30
    .line 31
    invoke-virtual {p1}, LG3/E;->j0()LG3/C;

    .line 32
    .line 33
    .line 34
    move-result-object v6

    .line 35
    move-object/from16 v10, p6

    .line 36
    .line 37
    invoke-virtual {p0, v6, v10}, LW3/b;->c(LG3/C;LG3/j;)LS3/h;

    .line 38
    .line 39
    .line 40
    move-result-object v12

    .line 41
    const/4 v13, 0x0

    .line 42
    move-object v7, v4

    .line 43
    move-object/from16 v8, p6

    .line 44
    .line 45
    move-object/from16 v9, p5

    .line 46
    .line 47
    move/from16 v11, p4

    .line 48
    .line 49
    invoke-direct/range {v7 .. v13}, LX3/h;-><init>(LG3/j;LG3/j;LG3/j;ZLS3/h;LG3/d;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v4}, LX3/h;->B()LG3/j;

    .line 53
    .line 54
    .line 55
    move-result-object v6

    .line 56
    invoke-virtual {p0, p1, v2, v6, v3}, LW3/b;->i(LG3/E;LG3/c;LG3/j;Ljava/lang/Class;)Lv3/u$b;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    if-nez v2, :cond_1

    .line 61
    .line 62
    sget-object v3, Lv3/u$a;->g:Lv3/u$a;

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_1
    invoke-virtual {v2}, Lv3/u$b;->g()Lv3/u$a;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    :goto_0
    sget-object v7, Lv3/u$a;->g:Lv3/u$a;

    .line 70
    .line 71
    if-eq v3, v7, :cond_9

    .line 72
    .line 73
    sget-object v7, Lv3/u$a;->a:Lv3/u$a;

    .line 74
    .line 75
    if-ne v3, v7, :cond_2

    .line 76
    .line 77
    goto :goto_2

    .line 78
    :cond_2
    sget-object v7, LW3/b$a;->b:[I

    .line 79
    .line 80
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 81
    .line 82
    .line 83
    move-result v3

    .line 84
    aget v3, v7, v3

    .line 85
    .line 86
    const/4 v7, 0x1

    .line 87
    if-eq v3, v7, :cond_7

    .line 88
    .line 89
    const/4 v8, 0x2

    .line 90
    if-eq v3, v8, :cond_6

    .line 91
    .line 92
    const/4 v6, 0x3

    .line 93
    if-eq v3, v6, :cond_5

    .line 94
    .line 95
    const/4 v6, 0x4

    .line 96
    if-eq v3, v6, :cond_3

    .line 97
    .line 98
    goto :goto_1

    .line 99
    :cond_3
    invoke-virtual {v2}, Lv3/u$b;->f()Ljava/lang/Class;

    .line 100
    .line 101
    .line 102
    move-result-object v2

    .line 103
    invoke-virtual {p1, v5, v2}, LG3/E;->w0(LO3/s;Ljava/lang/Class;)Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object v5

    .line 107
    if-nez v5, :cond_4

    .line 108
    .line 109
    goto :goto_1

    .line 110
    :cond_4
    invoke-virtual {p1, v5}, LG3/E;->x0(Ljava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    move-result v7

    .line 114
    goto :goto_1

    .line 115
    :cond_5
    sget-object v5, LY3/u;->q:Ljava/lang/Object;

    .line 116
    .line 117
    goto :goto_1

    .line 118
    :cond_6
    invoke-virtual {v6}, LE3/a;->w()Z

    .line 119
    .line 120
    .line 121
    move-result v1

    .line 122
    if-eqz v1, :cond_8

    .line 123
    .line 124
    sget-object v5, LY3/u;->q:Ljava/lang/Object;

    .line 125
    .line 126
    goto :goto_1

    .line 127
    :cond_7
    invoke-static {v6}, La4/e;->a(LG3/j;)Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    move-result-object v5

    .line 131
    if-eqz v5, :cond_8

    .line 132
    .line 133
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 134
    .line 135
    .line 136
    move-result-object v1

    .line 137
    invoke-virtual {v1}, Ljava/lang/Class;->isArray()Z

    .line 138
    .line 139
    .line 140
    move-result v1

    .line 141
    if-eqz v1, :cond_8

    .line 142
    .line 143
    invoke-static {v5}, La4/c;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object v5

    .line 147
    :cond_8
    :goto_1
    invoke-virtual {v4, v5, v7}, LX3/h;->N(Ljava/lang/Object;Z)LX3/h;

    .line 148
    .line 149
    .line 150
    move-result-object v1

    .line 151
    return-object v1

    .line 152
    :cond_9
    :goto_2
    return-object v4
.end method

.method public v(LG3/E;LZ3/g;LG3/c;ZLG3/o;LS3/h;LG3/o;)LG3/o;
    .locals 18
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/E;",
            "LZ3/g;",
            "LG3/c;",
            "Z",
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;",
            "LS3/h;",
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;)",
            "LG3/o<",
            "*>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v8, p3

    .line 4
    .line 5
    const/4 v9, 0x0

    .line 6
    invoke-virtual {v8, v9}, LG3/c;->l(Lv3/n$d;)Lv3/n$d;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    invoke-virtual {v1}, Lv3/n$d;->m()Lv3/n$c;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    sget-object v2, Lv3/n$c;->e:Lv3/n$c;

    .line 17
    .line 18
    if-ne v1, v2, :cond_0

    .line 19
    .line 20
    return-object v9

    .line 21
    :cond_0
    invoke-virtual/range {p1 .. p1}, LG3/E;->j0()LG3/C;

    .line 22
    .line 23
    .line 24
    move-result-object v10

    .line 25
    invoke-virtual/range {p0 .. p0}, LW3/b;->w()Ljava/lang/Iterable;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 30
    .line 31
    .line 32
    move-result-object v11

    .line 33
    move-object v1, v9

    .line 34
    :cond_1
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    if-eqz v2, :cond_2

    .line 39
    .line 40
    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    check-cast v1, LW3/s;

    .line 45
    .line 46
    move-object v2, v10

    .line 47
    move-object/from16 v3, p2

    .line 48
    .line 49
    move-object/from16 v4, p3

    .line 50
    .line 51
    move-object/from16 v5, p5

    .line 52
    .line 53
    move-object/from16 v6, p6

    .line 54
    .line 55
    move-object/from16 v7, p7

    .line 56
    .line 57
    invoke-interface/range {v1 .. v7}, LW3/s;->a(LG3/C;LZ3/g;LG3/c;LG3/o;LS3/h;LG3/o;)LG3/o;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    if-eqz v1, :cond_1

    .line 62
    .line 63
    :cond_2
    if-nez v1, :cond_4

    .line 64
    .line 65
    invoke-virtual/range {p0 .. p3}, LW3/b;->D(LG3/E;LG3/j;LG3/c;)LG3/o;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    if-nez v1, :cond_4

    .line 70
    .line 71
    invoke-virtual {v0, v10, v8}, LW3/b;->z(LG3/C;LG3/c;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v17

    .line 75
    const-class v1, Ljava/util/Map;

    .line 76
    .line 77
    invoke-virtual/range {p3 .. p3}, LG3/c;->z()LO3/b;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    invoke-virtual {v10, v1, v2}, LI3/j;->x(Ljava/lang/Class;LO3/b;)Lv3/s$a;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    if-nez v1, :cond_3

    .line 86
    .line 87
    :goto_0
    move-object v11, v9

    .line 88
    goto :goto_1

    .line 89
    :cond_3
    invoke-virtual {v1}, Lv3/s$a;->i()Ljava/util/Set;

    .line 90
    .line 91
    .line 92
    move-result-object v9

    .line 93
    goto :goto_0

    .line 94
    :goto_1
    move-object/from16 v12, p2

    .line 95
    .line 96
    move/from16 v13, p4

    .line 97
    .line 98
    move-object/from16 v14, p6

    .line 99
    .line 100
    move-object/from16 v15, p5

    .line 101
    .line 102
    move-object/from16 v16, p7

    .line 103
    .line 104
    invoke-static/range {v11 .. v17}, LY3/u;->P(Ljava/util/Set;LG3/j;ZLS3/h;LG3/o;LG3/o;Ljava/lang/Object;)LY3/u;

    .line 105
    .line 106
    .line 107
    move-result-object v1

    .line 108
    move-object/from16 v2, p1

    .line 109
    .line 110
    invoke-virtual {v0, v2, v8, v1}, LW3/b;->g(LG3/E;LG3/c;LY3/u;)LY3/u;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    :cond_4
    iget-object v2, v0, LW3/b;->a:LI3/m;

    .line 115
    .line 116
    invoke-virtual {v2}, LI3/m;->b()Z

    .line 117
    .line 118
    .line 119
    move-result v2

    .line 120
    if-eqz v2, :cond_5

    .line 121
    .line 122
    iget-object v2, v0, LW3/b;->a:LI3/m;

    .line 123
    .line 124
    invoke-virtual {v2}, LI3/m;->e()Ljava/lang/Iterable;

    .line 125
    .line 126
    .line 127
    move-result-object v2

    .line 128
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 129
    .line 130
    .line 131
    move-result-object v2

    .line 132
    :goto_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 133
    .line 134
    .line 135
    move-result v3

    .line 136
    if-eqz v3, :cond_5

    .line 137
    .line 138
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    move-result-object v3

    .line 142
    check-cast v3, LW3/h;

    .line 143
    .line 144
    move-object/from16 v4, p2

    .line 145
    .line 146
    invoke-virtual {v3, v10, v4, v8, v1}, LW3/h;->h(LG3/C;LZ3/g;LG3/c;LG3/o;)LG3/o;

    .line 147
    .line 148
    .line 149
    move-result-object v1

    .line 150
    goto :goto_2

    .line 151
    :cond_5
    return-object v1
.end method

.method public abstract w()Ljava/lang/Iterable;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Iterable<",
            "LW3/s;",
            ">;"
        }
    .end annotation
.end method

.method public x(LG3/E;LO3/a;)La4/j;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/E;",
            "LO3/a;",
            ")",
            "La4/j<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, LG3/E;->o()LG3/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p2}, LG3/b;->d0(LO3/a;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    return-object p1

    .line 13
    :cond_0
    invoke-virtual {p1, p2, v0}, LG3/e;->m(LO3/a;Ljava/lang/Object;)La4/j;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

.method public y(LG3/E;LO3/a;LG3/o;)LG3/o;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/E;",
            "LO3/a;",
            "LG3/o<",
            "*>;)",
            "LG3/o<",
            "*>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, LW3/b;->x(LG3/E;LO3/a;)La4/j;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    if-nez p2, :cond_0

    .line 6
    .line 7
    return-object p3

    .line 8
    :cond_0
    invoke-virtual {p1}, LG3/E;->u()LZ3/n;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-interface {p2, p1}, La4/j;->a(LZ3/n;)LG3/j;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    new-instance v0, LY3/H;

    .line 17
    .line 18
    invoke-direct {v0, p2, p1, p3}, LY3/H;-><init>(La4/j;LG3/j;LG3/o;)V

    .line 19
    .line 20
    .line 21
    return-object v0
.end method

.method public z(LG3/C;LG3/c;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p1}, LI3/i;->l()LG3/b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p2}, LG3/c;->z()LO3/b;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    invoke-virtual {p1, p2}, LG3/b;->v(LO3/a;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
