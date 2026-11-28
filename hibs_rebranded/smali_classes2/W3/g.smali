.class public LW3/g;
.super LW3/b;
.source "SourceFile"

# interfaces
.implements Ljava/io/Serializable;


# static fields
.field public static final d:LW3/g;

.field private static final serialVersionUID:J = 0x1L


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LW3/g;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LW3/g;-><init>(LI3/m;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LW3/g;->d:LW3/g;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(LI3/m;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LW3/b;-><init>(LI3/m;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public L(LI3/m;)LW3/r;
    .locals 2

    .line 1
    iget-object v0, p0, LW3/b;->a:LI3/m;

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const-class v1, LW3/g;

    .line 11
    .line 12
    if-ne v0, v1, :cond_1

    .line 13
    .line 14
    new-instance v0, LW3/g;

    .line 15
    .line 16
    invoke-direct {v0, p1}, LW3/g;-><init>(LI3/m;)V

    .line 17
    .line 18
    .line 19
    return-object v0

    .line 20
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 21
    .line 22
    new-instance v0, Ljava/lang/StringBuilder;

    .line 23
    .line 24
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 25
    .line 26
    .line 27
    const-string v1, "Subtype of BeanSerializerFactory ("

    .line 28
    .line 29
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string v1, ") has not properly overridden method \'withAdditionalSerializers\': cannot instantiate subtype with additional serializer definitions"

    .line 44
    .line 45
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw p1
.end method

.method public M(LG3/E;LO3/s;LW3/m;ZLO3/h;)LW3/d;
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    move-object v0, p0

    .line 2
    move-object v2, p1

    .line 3
    move-object/from16 v9, p5

    .line 4
    .line 5
    invoke-virtual {p2}, LO3/s;->c()LG3/y;

    .line 6
    .line 7
    .line 8
    move-result-object v4

    .line 9
    invoke-virtual/range {p5 .. p5}, LO3/a;->h()LG3/j;

    .line 10
    .line 11
    .line 12
    move-result-object v10

    .line 13
    new-instance v1, LG3/d$b;

    .line 14
    .line 15
    invoke-virtual {p2}, LO3/s;->i()LG3/y;

    .line 16
    .line 17
    .line 18
    move-result-object v6

    .line 19
    invoke-virtual {p2}, LO3/s;->getMetadata()LG3/x;

    .line 20
    .line 21
    .line 22
    move-result-object v8

    .line 23
    move-object v3, v1

    .line 24
    move-object v5, v10

    .line 25
    move-object/from16 v7, p5

    .line 26
    .line 27
    invoke-direct/range {v3 .. v8}, LG3/d$b;-><init>(LG3/y;LG3/j;LG3/y;LO3/h;LG3/x;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0, p1, v9}, LW3/b;->G(LG3/E;LO3/a;)LG3/o;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    instance-of v4, v3, LW3/p;

    .line 35
    .line 36
    if-eqz v4, :cond_0

    .line 37
    .line 38
    move-object v4, v3

    .line 39
    check-cast v4, LW3/p;

    .line 40
    .line 41
    invoke-interface {v4, p1}, LW3/p;->c(LG3/E;)V

    .line 42
    .line 43
    .line 44
    :cond_0
    invoke-virtual {p1, v3, v1}, LG3/E;->s0(LG3/o;LG3/d;)LG3/o;

    .line 45
    .line 46
    .line 47
    move-result-object v5

    .line 48
    invoke-virtual {v10}, LG3/j;->q()Z

    .line 49
    .line 50
    .line 51
    move-result v1

    .line 52
    if-nez v1, :cond_2

    .line 53
    .line 54
    invoke-virtual {v10}, LE3/a;->w()Z

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    if-eqz v1, :cond_1

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_1
    const/4 v1, 0x0

    .line 62
    :goto_0
    move-object v7, v1

    .line 63
    goto :goto_2

    .line 64
    :cond_2
    :goto_1
    invoke-virtual {p1}, LG3/E;->j0()LG3/C;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    invoke-virtual {p0, v10, v1, v9}, LW3/g;->Y(LG3/j;LG3/C;LO3/h;)LS3/h;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    goto :goto_0

    .line 73
    :goto_2
    invoke-virtual {p1}, LG3/E;->j0()LG3/C;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    invoke-virtual {p0, v10, v1, v9}, LW3/g;->Z(LG3/j;LG3/C;LO3/h;)LS3/h;

    .line 78
    .line 79
    .line 80
    move-result-object v6

    .line 81
    move-object v1, p3

    .line 82
    move-object v2, p1

    .line 83
    move-object v3, p2

    .line 84
    move-object v4, v10

    .line 85
    move-object/from16 v8, p5

    .line 86
    .line 87
    move v9, p4

    .line 88
    invoke-virtual/range {v1 .. v9}, LW3/m;->b(LG3/E;LO3/s;LG3/j;LG3/o;LS3/h;LS3/h;LO3/h;Z)LW3/d;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    return-object v1
.end method

.method public N(LG3/E;LG3/j;LG3/c;Z)LG3/o;
    .locals 4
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
    invoke-virtual {p1}, LG3/E;->j0()LG3/C;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p2}, LG3/j;->q()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x0

    .line 10
    if-eqz v1, :cond_1

    .line 11
    .line 12
    if-nez p4, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0, v0, p3, v2}, LW3/b;->K(LG3/C;LG3/c;LS3/h;)Z

    .line 15
    .line 16
    .line 17
    move-result p4

    .line 18
    :cond_0
    invoke-virtual {p0, p1, p2, p3, p4}, LW3/b;->o(LG3/E;LG3/j;LG3/c;Z)LG3/o;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    if-eqz v1, :cond_5

    .line 23
    .line 24
    return-object v1

    .line 25
    :cond_1
    invoke-virtual {p2}, LE3/a;->w()Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_2

    .line 30
    .line 31
    move-object v1, p2

    .line 32
    check-cast v1, LZ3/i;

    .line 33
    .line 34
    invoke-virtual {p0, p1, v1, p3, p4}, LW3/b;->B(LG3/E;LZ3/i;LG3/c;Z)LG3/o;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    goto :goto_0

    .line 39
    :cond_2
    invoke-virtual {p0}, LW3/g;->w()Ljava/lang/Iterable;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    :cond_3
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 48
    .line 49
    .line 50
    move-result v3

    .line 51
    if-eqz v3, :cond_4

    .line 52
    .line 53
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    check-cast v2, LW3/s;

    .line 58
    .line 59
    invoke-interface {v2, v0, p2, p3}, LW3/s;->g(LG3/C;LG3/j;LG3/c;)LG3/o;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    if-eqz v2, :cond_3

    .line 64
    .line 65
    :cond_4
    move-object v1, v2

    .line 66
    :goto_0
    if-nez v1, :cond_5

    .line 67
    .line 68
    invoke-virtual {p0, p1, p2, p3}, LW3/b;->D(LG3/E;LG3/j;LG3/c;)LG3/o;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    :cond_5
    if-nez v1, :cond_6

    .line 73
    .line 74
    invoke-virtual {p0, p2, v0, p3, p4}, LW3/b;->E(LG3/j;LG3/C;LG3/c;Z)LG3/o;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    if-nez v1, :cond_6

    .line 79
    .line 80
    invoke-virtual {p0, p1, p2, p3, p4}, LW3/b;->F(LG3/E;LG3/j;LG3/c;Z)LG3/o;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    if-nez v1, :cond_6

    .line 85
    .line 86
    invoke-virtual {p0, p1, p2, p3, p4}, LW3/g;->V(LG3/E;LG3/j;LG3/c;Z)LG3/o;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    if-nez v1, :cond_6

    .line 91
    .line 92
    invoke-virtual {p3}, LG3/c;->x()Ljava/lang/Class;

    .line 93
    .line 94
    .line 95
    move-result-object p2

    .line 96
    invoke-virtual {p1, p2}, LG3/E;->r0(Ljava/lang/Class;)LG3/o;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    :cond_6
    if-eqz v1, :cond_7

    .line 101
    .line 102
    iget-object p1, p0, LW3/b;->a:LI3/m;

    .line 103
    .line 104
    invoke-virtual {p1}, LI3/m;->b()Z

    .line 105
    .line 106
    .line 107
    move-result p1

    .line 108
    if-eqz p1, :cond_7

    .line 109
    .line 110
    iget-object p1, p0, LW3/b;->a:LI3/m;

    .line 111
    .line 112
    invoke-virtual {p1}, LI3/m;->e()Ljava/lang/Iterable;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 121
    .line 122
    .line 123
    move-result p2

    .line 124
    if-eqz p2, :cond_7

    .line 125
    .line 126
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    move-result-object p2

    .line 130
    check-cast p2, LW3/h;

    .line 131
    .line 132
    invoke-virtual {p2, v0, p3, v1}, LW3/h;->i(LG3/C;LG3/c;LG3/o;)LG3/o;

    .line 133
    .line 134
    .line 135
    move-result-object v1

    .line 136
    goto :goto_1

    .line 137
    :cond_7
    return-object v1
.end method

.method public O(LG3/E;LG3/j;LG3/c;Z)LG3/o;
    .locals 15
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/E;",
            "LG3/j;",
            "LG3/c;",
            "Z)",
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
    move-object v1, p0

    .line 2
    move-object/from16 v2, p1

    .line 3
    .line 4
    move-object/from16 v3, p3

    .line 5
    .line 6
    invoke-virtual/range {p3 .. p3}, LG3/c;->x()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const-class v4, Ljava/lang/Object;

    .line 11
    .line 12
    if-ne v0, v4, :cond_0

    .line 13
    .line 14
    invoke-virtual {v2, v4}, LG3/E;->r0(Ljava/lang/Class;)LG3/o;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    return-object v0

    .line 19
    :cond_0
    invoke-virtual/range {p1 .. p1}, LG3/E;->j0()LG3/C;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {p0, v3}, LW3/g;->Q(LG3/c;)LW3/f;

    .line 24
    .line 25
    .line 26
    move-result-object v4

    .line 27
    invoke-virtual {v4, v0}, LW3/f;->m(LG3/C;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0, v2, v3, v4}, LW3/g;->W(LG3/E;LG3/c;LW3/f;)Ljava/util/List;

    .line 31
    .line 32
    .line 33
    move-result-object v5

    .line 34
    if-nez v5, :cond_1

    .line 35
    .line 36
    new-instance v5, Ljava/util/ArrayList;

    .line 37
    .line 38
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    invoke-virtual {p0, v2, v3, v4, v5}, LW3/g;->e0(LG3/E;LG3/c;LW3/f;Ljava/util/List;)Ljava/util/List;

    .line 43
    .line 44
    .line 45
    move-result-object v5

    .line 46
    :goto_0
    invoke-virtual/range {p1 .. p1}, LG3/E;->o()LG3/b;

    .line 47
    .line 48
    .line 49
    move-result-object v6

    .line 50
    invoke-virtual/range {p3 .. p3}, LG3/c;->z()LO3/b;

    .line 51
    .line 52
    .line 53
    move-result-object v7

    .line 54
    invoke-virtual {v6, v0, v7, v5}, LG3/b;->f(LI3/i;LO3/b;Ljava/util/List;)V

    .line 55
    .line 56
    .line 57
    iget-object v6, v1, LW3/b;->a:LI3/m;

    .line 58
    .line 59
    invoke-virtual {v6}, LI3/m;->b()Z

    .line 60
    .line 61
    .line 62
    move-result v6

    .line 63
    if-eqz v6, :cond_2

    .line 64
    .line 65
    iget-object v6, v1, LW3/b;->a:LI3/m;

    .line 66
    .line 67
    invoke-virtual {v6}, LI3/m;->e()Ljava/lang/Iterable;

    .line 68
    .line 69
    .line 70
    move-result-object v6

    .line 71
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 72
    .line 73
    .line 74
    move-result-object v6

    .line 75
    :goto_1
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 76
    .line 77
    .line 78
    move-result v7

    .line 79
    if-eqz v7, :cond_2

    .line 80
    .line 81
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v7

    .line 85
    check-cast v7, LW3/h;

    .line 86
    .line 87
    invoke-virtual {v7, v0, v3, v5}, LW3/h;->a(LG3/C;LG3/c;Ljava/util/List;)Ljava/util/List;

    .line 88
    .line 89
    .line 90
    move-result-object v5

    .line 91
    goto :goto_1

    .line 92
    :cond_2
    invoke-virtual {p0, v0, v3, v5}, LW3/g;->U(LG3/C;LG3/c;Ljava/util/List;)Ljava/util/List;

    .line 93
    .line 94
    .line 95
    move-result-object v5

    .line 96
    iget-object v6, v1, LW3/b;->a:LI3/m;

    .line 97
    .line 98
    invoke-virtual {v6}, LI3/m;->b()Z

    .line 99
    .line 100
    .line 101
    move-result v6

    .line 102
    if-eqz v6, :cond_3

    .line 103
    .line 104
    iget-object v6, v1, LW3/b;->a:LI3/m;

    .line 105
    .line 106
    invoke-virtual {v6}, LI3/m;->e()Ljava/lang/Iterable;

    .line 107
    .line 108
    .line 109
    move-result-object v6

    .line 110
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 111
    .line 112
    .line 113
    move-result-object v6

    .line 114
    :goto_2
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 115
    .line 116
    .line 117
    move-result v7

    .line 118
    if-eqz v7, :cond_3

    .line 119
    .line 120
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object v7

    .line 124
    check-cast v7, LW3/h;

    .line 125
    .line 126
    invoke-virtual {v7, v0, v3, v5}, LW3/h;->j(LG3/C;LG3/c;Ljava/util/List;)Ljava/util/List;

    .line 127
    .line 128
    .line 129
    move-result-object v5

    .line 130
    goto :goto_2

    .line 131
    :cond_3
    invoke-virtual {p0, v2, v3, v5}, LW3/g;->S(LG3/E;LG3/c;Ljava/util/List;)LX3/i;

    .line 132
    .line 133
    .line 134
    move-result-object v6

    .line 135
    invoke-virtual {v4, v6}, LW3/f;->p(LX3/i;)V

    .line 136
    .line 137
    .line 138
    invoke-virtual {v4, v5}, LW3/f;->q(Ljava/util/List;)V

    .line 139
    .line 140
    .line 141
    invoke-virtual {p0, v0, v3}, LW3/b;->z(LG3/C;LG3/c;)Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object v5

    .line 145
    invoke-virtual {v4, v5}, LW3/f;->n(Ljava/lang/Object;)V

    .line 146
    .line 147
    .line 148
    invoke-virtual/range {p3 .. p3}, LG3/c;->b()LO3/h;

    .line 149
    .line 150
    .line 151
    move-result-object v5

    .line 152
    if-eqz v5, :cond_5

    .line 153
    .line 154
    invoke-virtual {v5}, LO3/a;->h()LG3/j;

    .line 155
    .line 156
    .line 157
    move-result-object v7

    .line 158
    invoke-virtual {v7}, LG3/j;->G()LG3/j;

    .line 159
    .line 160
    .line 161
    move-result-object v13

    .line 162
    invoke-virtual {p0, v0, v13}, LW3/b;->c(LG3/C;LG3/j;)LS3/h;

    .line 163
    .line 164
    .line 165
    move-result-object v9

    .line 166
    invoke-virtual {p0, v2, v5}, LW3/b;->G(LG3/E;LO3/a;)LG3/o;

    .line 167
    .line 168
    .line 169
    move-result-object v6

    .line 170
    if-nez v6, :cond_4

    .line 171
    .line 172
    sget-object v6, LG3/q;->q:LG3/q;

    .line 173
    .line 174
    invoke-virtual {v0, v6}, LI3/i;->T(LG3/q;)Z

    .line 175
    .line 176
    .line 177
    move-result v8

    .line 178
    const/4 v11, 0x0

    .line 179
    const/4 v12, 0x0

    .line 180
    const/4 v6, 0x0

    .line 181
    const/4 v10, 0x0

    .line 182
    invoke-static/range {v6 .. v12}, LY3/u;->P(Ljava/util/Set;LG3/j;ZLS3/h;LG3/o;LG3/o;Ljava/lang/Object;)LY3/u;

    .line 183
    .line 184
    .line 185
    move-result-object v6

    .line 186
    :cond_4
    move-object v12, v6

    .line 187
    invoke-virtual {v5}, LO3/a;->getName()Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object v6

    .line 191
    invoke-static {v6}, LG3/y;->a(Ljava/lang/String;)LG3/y;

    .line 192
    .line 193
    .line 194
    move-result-object v7

    .line 195
    new-instance v14, LG3/d$b;

    .line 196
    .line 197
    const/4 v9, 0x0

    .line 198
    sget-object v11, LG3/x;->i:LG3/x;

    .line 199
    .line 200
    move-object v6, v14

    .line 201
    move-object v8, v13

    .line 202
    move-object v10, v5

    .line 203
    invoke-direct/range {v6 .. v11}, LG3/d$b;-><init>(LG3/y;LG3/j;LG3/y;LO3/h;LG3/x;)V

    .line 204
    .line 205
    .line 206
    new-instance v6, LW3/a;

    .line 207
    .line 208
    invoke-direct {v6, v14, v5, v12}, LW3/a;-><init>(LG3/d;LO3/h;LG3/o;)V

    .line 209
    .line 210
    .line 211
    invoke-virtual {v4, v6}, LW3/f;->l(LW3/a;)V

    .line 212
    .line 213
    .line 214
    :cond_5
    invoke-virtual {p0, v0, v4}, LW3/g;->c0(LG3/C;LW3/f;)V

    .line 215
    .line 216
    .line 217
    iget-object v5, v1, LW3/b;->a:LI3/m;

    .line 218
    .line 219
    invoke-virtual {v5}, LI3/m;->b()Z

    .line 220
    .line 221
    .line 222
    move-result v5

    .line 223
    if-eqz v5, :cond_6

    .line 224
    .line 225
    iget-object v5, v1, LW3/b;->a:LI3/m;

    .line 226
    .line 227
    invoke-virtual {v5}, LI3/m;->e()Ljava/lang/Iterable;

    .line 228
    .line 229
    .line 230
    move-result-object v5

    .line 231
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 232
    .line 233
    .line 234
    move-result-object v5

    .line 235
    :goto_3
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 236
    .line 237
    .line 238
    move-result v6

    .line 239
    if-eqz v6, :cond_6

    .line 240
    .line 241
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 242
    .line 243
    .line 244
    move-result-object v6

    .line 245
    check-cast v6, LW3/h;

    .line 246
    .line 247
    invoke-virtual {v6, v0, v3, v4}, LW3/h;->k(LG3/C;LG3/c;LW3/f;)LW3/f;

    .line 248
    .line 249
    .line 250
    move-result-object v4

    .line 251
    goto :goto_3

    .line 252
    :cond_6
    :try_start_0
    invoke-virtual {v4}, LW3/f;->a()LG3/o;

    .line 253
    .line 254
    .line 255
    move-result-object v2
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 256
    if-nez v2, :cond_7

    .line 257
    .line 258
    move-object/from16 v5, p2

    .line 259
    .line 260
    move/from16 v6, p4

    .line 261
    .line 262
    invoke-virtual {p0, v0, v5, v3, v6}, LW3/b;->C(LG3/C;LG3/j;LG3/c;Z)LG3/o;

    .line 263
    .line 264
    .line 265
    move-result-object v2

    .line 266
    if-nez v2, :cond_7

    .line 267
    .line 268
    invoke-virtual/range {p3 .. p3}, LG3/c;->F()Z

    .line 269
    .line 270
    .line 271
    move-result v0

    .line 272
    if-eqz v0, :cond_7

    .line 273
    .line 274
    invoke-virtual {v4}, LW3/f;->b()LW3/e;

    .line 275
    .line 276
    .line 277
    move-result-object v0

    .line 278
    return-object v0

    .line 279
    :cond_7
    return-object v2

    .line 280
    :catch_0
    move-exception v0

    .line 281
    move-object v4, v0

    .line 282
    invoke-virtual/range {p3 .. p3}, LG3/c;->E()LG3/j;

    .line 283
    .line 284
    .line 285
    move-result-object v0

    .line 286
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 287
    .line 288
    .line 289
    move-result-object v5

    .line 290
    invoke-virtual {v5}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 291
    .line 292
    .line 293
    move-result-object v5

    .line 294
    invoke-virtual {v4}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 295
    .line 296
    .line 297
    move-result-object v4

    .line 298
    const/4 v6, 0x3

    .line 299
    new-array v6, v6, [Ljava/lang/Object;

    .line 300
    .line 301
    const/4 v7, 0x0

    .line 302
    aput-object v0, v6, v7

    .line 303
    .line 304
    const/4 v0, 0x1

    .line 305
    aput-object v5, v6, v0

    .line 306
    .line 307
    const/4 v0, 0x2

    .line 308
    aput-object v4, v6, v0

    .line 309
    .line 310
    const-string v0, "Failed to construct BeanSerializer for %s: (%s) %s"

    .line 311
    .line 312
    invoke-virtual {v2, v3, v0, v6}, LG3/E;->G0(LG3/c;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 313
    .line 314
    .line 315
    move-result-object v0

    .line 316
    check-cast v0, LG3/o;

    .line 317
    .line 318
    return-object v0
.end method

.method public P(LG3/E;LG3/c;)LG3/o;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/E;",
            "LG3/c;",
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

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p2}, LG3/c;->E()LG3/j;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, LG3/q;->q:LG3/q;

    .line 6
    .line 7
    invoke-virtual {p1, v1}, LG3/E;->w(LG3/q;)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    invoke-virtual {p0, p1, v0, p2, v1}, LW3/g;->O(LG3/E;LG3/j;LG3/c;Z)LG3/o;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public Q(LG3/c;)LW3/f;
    .locals 1

    .line 1
    new-instance v0, LW3/f;

    .line 2
    .line 3
    invoke-direct {v0, p1}, LW3/f;-><init>(LG3/c;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public R(LW3/d;[Ljava/lang/Class;)LW3/d;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LW3/d;",
            "[",
            "Ljava/lang/Class<",
            "*>;)",
            "LW3/d;"
        }
    .end annotation

    .line 1
    invoke-static {p1, p2}, LX3/d;->a(LW3/d;[Ljava/lang/Class;)LW3/d;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public S(LG3/E;LG3/c;Ljava/util/List;)LX3/i;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/E;",
            "LG3/c;",
            "Ljava/util/List<",
            "LW3/d;",
            ">;)",
            "LX3/i;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, LG3/c;->D()LO3/z;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return-object v1

    .line 9
    :cond_0
    invoke-virtual {v0}, LO3/z;->c()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    const-class v3, Lv3/M$d;

    .line 14
    .line 15
    const/4 v4, 0x0

    .line 16
    if-ne v2, v3, :cond_4

    .line 17
    .line 18
    invoke-virtual {v0}, LO3/z;->d()LG3/y;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p1}, LG3/y;->d()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-interface {p3}, Ljava/util/List;->size()I

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    const/4 v3, 0x0

    .line 31
    :goto_0
    if-eq v3, v2, :cond_3

    .line 32
    .line 33
    invoke-interface {p3, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v5

    .line 37
    check-cast v5, LW3/d;

    .line 38
    .line 39
    invoke-virtual {v5}, LW3/d;->getName()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v6

    .line 43
    invoke-virtual {p1, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v6

    .line 47
    if-eqz v6, :cond_2

    .line 48
    .line 49
    if-lez v3, :cond_1

    .line 50
    .line 51
    invoke-interface {p3, v3}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    invoke-interface {p3, v4, v5}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    :cond_1
    invoke-virtual {v5}, LW3/d;->getType()LG3/j;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    new-instance p2, LX3/j;

    .line 62
    .line 63
    invoke-direct {p2, v0, v5}, LX3/j;-><init>(LO3/z;LW3/d;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v0}, LO3/z;->b()Z

    .line 67
    .line 68
    .line 69
    move-result p3

    .line 70
    invoke-static {p1, v1, p2, p3}, LX3/i;->a(LG3/j;LG3/y;Lv3/L;Z)LX3/i;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    return-object p1

    .line 75
    :cond_2
    add-int/lit8 v3, v3, 0x1

    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_3
    new-instance p3, Ljava/lang/IllegalArgumentException;

    .line 79
    .line 80
    new-instance v0, Ljava/lang/StringBuilder;

    .line 81
    .line 82
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 83
    .line 84
    .line 85
    const-string v1, "Invalid Object Id definition for "

    .line 86
    .line 87
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    invoke-virtual {p2}, LG3/c;->x()Ljava/lang/Class;

    .line 91
    .line 92
    .line 93
    move-result-object p2

    .line 94
    invoke-virtual {p2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object p2

    .line 98
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    const-string p2, ": cannot find property with name \'"

    .line 102
    .line 103
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    const-string p1, "\'"

    .line 110
    .line 111
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    invoke-direct {p3, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    throw p3

    .line 122
    :cond_4
    invoke-virtual {p1, v2}, LG3/e;->l(Ljava/lang/reflect/Type;)LG3/j;

    .line 123
    .line 124
    .line 125
    move-result-object p3

    .line 126
    invoke-virtual {p1}, LG3/E;->u()LZ3/n;

    .line 127
    .line 128
    .line 129
    move-result-object v1

    .line 130
    const-class v2, Lv3/L;

    .line 131
    .line 132
    invoke-virtual {v1, p3, v2}, LZ3/n;->f0(LG3/j;Ljava/lang/Class;)[LG3/j;

    .line 133
    .line 134
    .line 135
    move-result-object p3

    .line 136
    aget-object p3, p3, v4

    .line 137
    .line 138
    invoke-virtual {p2}, LG3/c;->z()LO3/b;

    .line 139
    .line 140
    .line 141
    move-result-object p2

    .line 142
    invoke-virtual {p1, p2, v0}, LG3/e;->x(LO3/a;LO3/z;)Lv3/L;

    .line 143
    .line 144
    .line 145
    move-result-object p1

    .line 146
    invoke-virtual {v0}, LO3/z;->d()LG3/y;

    .line 147
    .line 148
    .line 149
    move-result-object p2

    .line 150
    invoke-virtual {v0}, LO3/z;->b()Z

    .line 151
    .line 152
    .line 153
    move-result v0

    .line 154
    invoke-static {p3, p2, p1, v0}, LX3/i;->a(LG3/j;LG3/y;Lv3/L;Z)LX3/i;

    .line 155
    .line 156
    .line 157
    move-result-object p1

    .line 158
    return-object p1
.end method

.method public T(LG3/C;LG3/c;)LW3/m;
    .locals 1

    .line 1
    new-instance v0, LW3/m;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2}, LW3/m;-><init>(LG3/C;LG3/c;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public U(LG3/C;LG3/c;Ljava/util/List;)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/C;",
            "LG3/c;",
            "Ljava/util/List<",
            "LW3/d;",
            ">;)",
            "Ljava/util/List<",
            "LW3/d;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, LG3/c;->x()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p2}, LG3/c;->z()LO3/b;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    invoke-virtual {p1, v0, p2}, LI3/j;->x(Ljava/lang/Class;LO3/b;)Lv3/s$a;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    if-eqz p1, :cond_1

    .line 14
    .line 15
    invoke-virtual {p1}, Lv3/s$a;->i()Ljava/util/Set;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-interface {p1}, Ljava/util/Set;->isEmpty()Z

    .line 20
    .line 21
    .line 22
    move-result p2

    .line 23
    if-nez p2, :cond_1

    .line 24
    .line 25
    invoke-interface {p3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    :cond_0
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_1

    .line 34
    .line 35
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    check-cast v0, LW3/d;

    .line 40
    .line 41
    invoke-virtual {v0}, LW3/d;->getName()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-interface {p1, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    if-eqz v0, :cond_0

    .line 50
    .line 51
    invoke-interface {p2}, Ljava/util/Iterator;->remove()V

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_1
    return-object p3
.end method

.method public V(LG3/E;LG3/j;LG3/c;Z)LG3/o;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/E;",
            "LG3/j;",
            "LG3/c;",
            "Z)",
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
    invoke-virtual {p2}, LG3/j;->g()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, v0}, LW3/g;->b0(Ljava/lang/Class;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p2}, LG3/j;->r()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    const/4 p1, 0x0

    .line 18
    return-object p1

    .line 19
    :cond_0
    invoke-virtual {p0, p1, p2, p3, p4}, LW3/g;->O(LG3/E;LG3/j;LG3/c;Z)LG3/o;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    return-object p1
.end method

.method public W(LG3/E;LG3/c;LW3/f;)Ljava/util/List;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/E;",
            "LG3/c;",
            "LW3/f;",
            ")",
            "Ljava/util/List<",
            "LW3/d;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, LG3/c;->t()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p1}, LG3/E;->j0()LG3/C;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {p0, v1, p2, v0}, LW3/g;->d0(LG3/C;LG3/c;Ljava/util/List;)V

    .line 10
    .line 11
    .line 12
    sget-object v2, LG3/q;->k:LG3/q;

    .line 13
    .line 14
    invoke-virtual {v1, v2}, LI3/i;->T(LG3/q;)Z

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    if-eqz v2, :cond_0

    .line 19
    .line 20
    invoke-virtual {p0, v1, p2, v0}, LW3/g;->f0(LG3/C;LG3/c;Ljava/util/List;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    const/4 v3, 0x0

    .line 28
    if-eqz v2, :cond_1

    .line 29
    .line 30
    return-object v3

    .line 31
    :cond_1
    invoke-virtual {p0, v1, p2, v3}, LW3/b;->K(LG3/C;LG3/c;LS3/h;)Z

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    invoke-virtual {p0, v1, p2}, LW3/g;->T(LG3/C;LG3/c;)LW3/m;

    .line 36
    .line 37
    .line 38
    move-result-object p2

    .line 39
    new-instance v1, Ljava/util/ArrayList;

    .line 40
    .line 41
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    invoke-direct {v1, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 46
    .line 47
    .line 48
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    :cond_2
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 53
    .line 54
    .line 55
    move-result v3

    .line 56
    if-eqz v3, :cond_6

    .line 57
    .line 58
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v3

    .line 62
    move-object v6, v3

    .line 63
    check-cast v6, LO3/s;

    .line 64
    .line 65
    invoke-virtual {v6}, LO3/s;->r()LO3/h;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    invoke-virtual {v6}, LO3/s;->M()Z

    .line 70
    .line 71
    .line 72
    move-result v4

    .line 73
    if-eqz v4, :cond_3

    .line 74
    .line 75
    if-eqz v3, :cond_2

    .line 76
    .line 77
    invoke-virtual {p3, v3}, LW3/f;->r(LO3/h;)V

    .line 78
    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_3
    invoke-virtual {v6}, LO3/s;->p()LG3/b$a;

    .line 82
    .line 83
    .line 84
    move-result-object v4

    .line 85
    if-eqz v4, :cond_4

    .line 86
    .line 87
    invoke-virtual {v4}, LG3/b$a;->d()Z

    .line 88
    .line 89
    .line 90
    move-result v4

    .line 91
    if-eqz v4, :cond_4

    .line 92
    .line 93
    goto :goto_0

    .line 94
    :cond_4
    instance-of v4, v3, LO3/i;

    .line 95
    .line 96
    if-eqz v4, :cond_5

    .line 97
    .line 98
    move-object v9, v3

    .line 99
    check-cast v9, LO3/i;

    .line 100
    .line 101
    move-object v4, p0

    .line 102
    move-object v5, p1

    .line 103
    move-object v7, p2

    .line 104
    move v8, v2

    .line 105
    invoke-virtual/range {v4 .. v9}, LW3/g;->M(LG3/E;LO3/s;LW3/m;ZLO3/h;)LW3/d;

    .line 106
    .line 107
    .line 108
    move-result-object v3

    .line 109
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    goto :goto_0

    .line 113
    :cond_5
    move-object v9, v3

    .line 114
    check-cast v9, LO3/f;

    .line 115
    .line 116
    move-object v4, p0

    .line 117
    move-object v5, p1

    .line 118
    move-object v7, p2

    .line 119
    move v8, v2

    .line 120
    invoke-virtual/range {v4 .. v9}, LW3/g;->M(LG3/E;LO3/s;LW3/m;ZLO3/h;)LW3/d;

    .line 121
    .line 122
    .line 123
    move-result-object v3

    .line 124
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 125
    .line 126
    .line 127
    goto :goto_0

    .line 128
    :cond_6
    return-object v1
.end method

.method public X(LG3/E;LG3/j;LG3/c;)LG3/o;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/E;",
            "LG3/j;",
            "LG3/c;",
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

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    sget-object v0, LG3/q;->q:LG3/q;

    .line 2
    .line 3
    invoke-virtual {p1, v0}, LG3/E;->w(LG3/q;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    invoke-virtual {p0, p1, p2, p3, v0}, LW3/g;->V(LG3/E;LG3/j;LG3/c;Z)LG3/o;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public Y(LG3/j;LG3/C;LO3/h;)LS3/h;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, LG3/j;->G()LG3/j;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p2}, LI3/i;->l()LG3/b;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1, p2, p3, p1}, LG3/b;->R(LI3/i;LO3/h;LG3/j;)LS3/g;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    if-nez p1, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0, p2, v0}, LW3/b;->c(LG3/C;LG3/j;)LS3/h;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-virtual {p2}, LI3/j;->K()LS3/d;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v1, p2, p3, v0}, LS3/d;->d(LI3/i;LO3/h;LG3/j;)Ljava/util/Collection;

    .line 25
    .line 26
    .line 27
    move-result-object p3

    .line 28
    invoke-interface {p1, p2, v0, p3}, LS3/g;->f(LG3/C;LG3/j;Ljava/util/Collection;)LS3/h;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    :goto_0
    return-object p1
.end method

.method public Z(LG3/j;LG3/C;LO3/h;)LS3/h;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, LI3/i;->l()LG3/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p2, p3, p1}, LG3/b;->X(LI3/i;LO3/h;LG3/j;)LS3/g;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0, p2, p1}, LW3/b;->c(LG3/C;LG3/j;)LS3/h;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-virtual {p2}, LI3/j;->K()LS3/d;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v1, p2, p3, p1}, LS3/d;->d(LI3/i;LO3/h;LG3/j;)Ljava/util/Collection;

    .line 21
    .line 22
    .line 23
    move-result-object p3

    .line 24
    invoke-interface {v0, p2, p1, p3}, LS3/g;->f(LG3/C;LG3/j;Ljava/util/Collection;)LS3/h;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    :goto_0
    return-object p1
.end method

.method public b(LG3/E;LG3/j;)LG3/o;
    .locals 6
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

    .line 1
    invoke-virtual {p1}, LG3/E;->j0()LG3/C;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p2}, LG3/C;->S0(LG3/j;)LG3/c;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1}, LG3/c;->z()LO3/b;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-virtual {p0, p1, v2}, LW3/b;->G(LG3/E;LO3/a;)LG3/o;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    if-eqz v2, :cond_0

    .line 18
    .line 19
    return-object v2

    .line 20
    :cond_0
    invoke-virtual {v0}, LI3/i;->l()LG3/b;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    const/4 v4, 0x0

    .line 25
    if-nez v3, :cond_1

    .line 26
    .line 27
    move-object v3, p2

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    :try_start_0
    invoke-virtual {v1}, LG3/c;->z()LO3/b;

    .line 30
    .line 31
    .line 32
    move-result-object v5

    .line 33
    invoke-virtual {v3, v0, v5, p2}, LG3/b;->M0(LI3/i;LO3/a;LG3/j;)LG3/j;

    .line 34
    .line 35
    .line 36
    move-result-object v3
    :try_end_0
    .catch LG3/l; {:try_start_0 .. :try_end_0} :catch_0

    .line 37
    :goto_0
    const/4 v5, 0x1

    .line 38
    if-ne v3, p2, :cond_2

    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_2
    invoke-virtual {p2}, LG3/j;->g()Ljava/lang/Class;

    .line 42
    .line 43
    .line 44
    move-result-object p2

    .line 45
    invoke-virtual {v3, p2}, LG3/j;->k(Ljava/lang/Class;)Z

    .line 46
    .line 47
    .line 48
    move-result p2

    .line 49
    if-nez p2, :cond_3

    .line 50
    .line 51
    invoke-virtual {v0, v3}, LG3/C;->S0(LG3/j;)LG3/c;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    :cond_3
    const/4 v4, 0x1

    .line 56
    :goto_1
    invoke-virtual {v1}, LG3/c;->v()La4/j;

    .line 57
    .line 58
    .line 59
    move-result-object p2

    .line 60
    if-nez p2, :cond_4

    .line 61
    .line 62
    invoke-virtual {p0, p1, v3, v1, v4}, LW3/g;->N(LG3/E;LG3/j;LG3/c;Z)LG3/o;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    return-object p1

    .line 67
    :cond_4
    invoke-virtual {p1}, LG3/E;->u()LZ3/n;

    .line 68
    .line 69
    .line 70
    move-result-object v4

    .line 71
    invoke-interface {p2, v4}, La4/j;->a(LZ3/n;)LG3/j;

    .line 72
    .line 73
    .line 74
    move-result-object v4

    .line 75
    invoke-virtual {v3}, LG3/j;->g()Ljava/lang/Class;

    .line 76
    .line 77
    .line 78
    move-result-object v3

    .line 79
    invoke-virtual {v4, v3}, LG3/j;->k(Ljava/lang/Class;)Z

    .line 80
    .line 81
    .line 82
    move-result v3

    .line 83
    if-nez v3, :cond_5

    .line 84
    .line 85
    invoke-virtual {v0, v4}, LG3/C;->S0(LG3/j;)LG3/c;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    invoke-virtual {v1}, LG3/c;->z()LO3/b;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    invoke-virtual {p0, p1, v0}, LW3/b;->G(LG3/E;LO3/a;)LG3/o;

    .line 94
    .line 95
    .line 96
    move-result-object v2

    .line 97
    :cond_5
    if-nez v2, :cond_6

    .line 98
    .line 99
    invoke-virtual {v4}, LG3/j;->X()Z

    .line 100
    .line 101
    .line 102
    move-result v0

    .line 103
    if-nez v0, :cond_6

    .line 104
    .line 105
    invoke-virtual {p0, p1, v4, v1, v5}, LW3/g;->N(LG3/E;LG3/j;LG3/c;Z)LG3/o;

    .line 106
    .line 107
    .line 108
    move-result-object v2

    .line 109
    :cond_6
    new-instance p1, LY3/H;

    .line 110
    .line 111
    invoke-direct {p1, p2, v4, v2}, LY3/H;-><init>(La4/j;LG3/j;LG3/o;)V

    .line 112
    .line 113
    .line 114
    return-object p1

    .line 115
    :catch_0
    move-exception p2

    .line 116
    invoke-virtual {p2}, LG3/l;->getMessage()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object p2

    .line 120
    new-array v0, v4, [Ljava/lang/Object;

    .line 121
    .line 122
    invoke-virtual {p1, v1, p2, v0}, LG3/E;->G0(LG3/c;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    check-cast p1, LG3/o;

    .line 127
    .line 128
    return-object p1
.end method

.method public b0(Ljava/lang/Class;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)Z"
        }
    .end annotation

    .line 1
    invoke-static {p1}, La4/h;->e(Ljava/lang/Class;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-static {p1}, La4/h;->b0(Ljava/lang/Class;)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-nez p1, :cond_0

    .line 12
    .line 13
    const/4 p1, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 p1, 0x0

    .line 16
    :goto_0
    return p1
.end method

.method public c0(LG3/C;LW3/f;)V
    .locals 8

    .line 1
    invoke-virtual {p2}, LW3/f;->i()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, LG3/q;->s:LG3/q;

    .line 6
    .line 7
    invoke-virtual {p1, v1}, LI3/i;->T(LG3/q;)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    new-array v2, v1, [LW3/d;

    .line 16
    .line 17
    const/4 v3, 0x0

    .line 18
    const/4 v4, 0x0

    .line 19
    :goto_0
    if-ge v3, v1, :cond_3

    .line 20
    .line 21
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v5

    .line 25
    check-cast v5, LW3/d;

    .line 26
    .line 27
    invoke-virtual {v5}, LW3/d;->H()[Ljava/lang/Class;

    .line 28
    .line 29
    .line 30
    move-result-object v6

    .line 31
    if-eqz v6, :cond_1

    .line 32
    .line 33
    array-length v7, v6

    .line 34
    if-nez v7, :cond_0

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_0
    add-int/lit8 v4, v4, 0x1

    .line 38
    .line 39
    invoke-virtual {p0, v5, v6}, LW3/g;->R(LW3/d;[Ljava/lang/Class;)LW3/d;

    .line 40
    .line 41
    .line 42
    move-result-object v5

    .line 43
    aput-object v5, v2, v3

    .line 44
    .line 45
    goto :goto_2

    .line 46
    :cond_1
    :goto_1
    if-eqz p1, :cond_2

    .line 47
    .line 48
    aput-object v5, v2, v3

    .line 49
    .line 50
    :cond_2
    :goto_2
    add-int/lit8 v3, v3, 0x1

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_3
    if-eqz p1, :cond_4

    .line 54
    .line 55
    if-nez v4, :cond_4

    .line 56
    .line 57
    return-void

    .line 58
    :cond_4
    invoke-virtual {p2, v2}, LW3/f;->o([LW3/d;)V

    .line 59
    .line 60
    .line 61
    return-void
.end method

.method public d0(LG3/C;LG3/c;Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/C;",
            "LG3/c;",
            "Ljava/util/List<",
            "LO3/s;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, LI3/i;->l()LG3/b;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    new-instance v0, Ljava/util/HashMap;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-interface {p3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    .line 13
    move-result-object p3

    .line 14
    :cond_0
    :goto_0
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_4

    .line 19
    .line 20
    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    check-cast v1, LO3/s;

    .line 25
    .line 26
    invoke-virtual {v1}, LO3/s;->r()LO3/h;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    if-nez v2, :cond_1

    .line 31
    .line 32
    invoke-interface {p3}, Ljava/util/Iterator;->remove()V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    invoke-virtual {v1}, LO3/s;->D()Ljava/lang/Class;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    check-cast v2, Ljava/lang/Boolean;

    .line 45
    .line 46
    if-nez v2, :cond_3

    .line 47
    .line 48
    invoke-virtual {p1, v1}, LI3/j;->p(Ljava/lang/Class;)LI3/c;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    invoke-virtual {v2}, LI3/c;->f()Ljava/lang/Boolean;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    if-nez v2, :cond_2

    .line 57
    .line 58
    invoke-virtual {p1, v1}, LI3/i;->P(Ljava/lang/Class;)LG3/c;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    invoke-virtual {v2}, LG3/c;->z()LO3/b;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    invoke-virtual {p2, v2}, LG3/b;->H0(LO3/b;)Ljava/lang/Boolean;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    if-nez v2, :cond_2

    .line 71
    .line 72
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 73
    .line 74
    :cond_2
    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    :cond_3
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 78
    .line 79
    .line 80
    move-result v1

    .line 81
    if-eqz v1, :cond_0

    .line 82
    .line 83
    invoke-interface {p3}, Ljava/util/Iterator;->remove()V

    .line 84
    .line 85
    .line 86
    goto :goto_0

    .line 87
    :cond_4
    return-void
.end method

.method public e0(LG3/E;LG3/c;LW3/f;Ljava/util/List;)Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/E;",
            "LG3/c;",
            "LW3/f;",
            "Ljava/util/List<",
            "LW3/d;",
            ">;)",
            "Ljava/util/List<",
            "LW3/d;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-interface {p4}, Ljava/util/List;->size()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const/4 p2, 0x0

    .line 6
    :goto_0
    if-ge p2, p1, :cond_3

    .line 7
    .line 8
    invoke-interface {p4, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p3

    .line 12
    check-cast p3, LW3/d;

    .line 13
    .line 14
    invoke-virtual {p3}, LW3/d;->G()LS3/h;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    if-eqz v0, :cond_2

    .line 19
    .line 20
    invoke-virtual {v0}, LS3/h;->e()Lv3/F$a;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    sget-object v2, Lv3/F$a;->d:Lv3/F$a;

    .line 25
    .line 26
    if-eq v1, v2, :cond_0

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_0
    invoke-virtual {v0}, LS3/h;->c()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-static {v0}, LG3/y;->a(Ljava/lang/String;)LG3/y;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-interface {p4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    :cond_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    if-eqz v2, :cond_2

    .line 46
    .line 47
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    check-cast v2, LW3/d;

    .line 52
    .line 53
    if-eq v2, p3, :cond_1

    .line 54
    .line 55
    invoke-virtual {v2, v0}, LW3/d;->S(LG3/y;)Z

    .line 56
    .line 57
    .line 58
    move-result v2

    .line 59
    if-eqz v2, :cond_1

    .line 60
    .line 61
    const/4 v0, 0x0

    .line 62
    invoke-virtual {p3, v0}, LW3/d;->w(LS3/h;)V

    .line 63
    .line 64
    .line 65
    :cond_2
    :goto_1
    add-int/lit8 p2, p2, 0x1

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_3
    return-object p4
.end method

.method public f0(LG3/C;LG3/c;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/C;",
            "LG3/c;",
            "Ljava/util/List<",
            "LO3/s;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-interface {p3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    if-eqz p2, :cond_1

    .line 10
    .line 11
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    check-cast p2, LO3/s;

    .line 16
    .line 17
    invoke-virtual {p2}, LO3/s;->k()Z

    .line 18
    .line 19
    .line 20
    move-result p3

    .line 21
    if-nez p3, :cond_0

    .line 22
    .line 23
    invoke-virtual {p2}, LO3/s;->K()Z

    .line 24
    .line 25
    .line 26
    move-result p2

    .line 27
    if-nez p2, :cond_0

    .line 28
    .line 29
    invoke-interface {p1}, Ljava/util/Iterator;->remove()V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    return-void
.end method

.method public w()Ljava/lang/Iterable;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Iterable<",
            "LW3/s;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LW3/b;->a:LI3/m;

    .line 2
    .line 3
    invoke-virtual {v0}, LI3/m;->f()Ljava/lang/Iterable;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
