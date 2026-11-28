.class public final Lcom/google/crypto/tink/shaded/protobuf/U;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/google/crypto/tink/shaded/protobuf/f0;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lcom/google/crypto/tink/shaded/protobuf/f0<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final a:Lcom/google/crypto/tink/shaded/protobuf/P;

.field public final b:Lcom/google/crypto/tink/shaded/protobuf/l0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/crypto/tink/shaded/protobuf/l0<",
            "**>;"
        }
    .end annotation
.end field

.field public final c:Z

.field public final d:Lcom/google/crypto/tink/shaded/protobuf/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/crypto/tink/shaded/protobuf/p<",
            "*>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/google/crypto/tink/shaded/protobuf/l0;Lcom/google/crypto/tink/shaded/protobuf/p;Lcom/google/crypto/tink/shaded/protobuf/P;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/crypto/tink/shaded/protobuf/l0<",
            "**>;",
            "Lcom/google/crypto/tink/shaded/protobuf/p<",
            "*>;",
            "Lcom/google/crypto/tink/shaded/protobuf/P;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/U;->b:Lcom/google/crypto/tink/shaded/protobuf/l0;

    .line 5
    .line 6
    invoke-virtual {p2, p3}, Lcom/google/crypto/tink/shaded/protobuf/p;->e(Lcom/google/crypto/tink/shaded/protobuf/P;)Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    iput-boolean p1, p0, Lcom/google/crypto/tink/shaded/protobuf/U;->c:Z

    .line 11
    .line 12
    iput-object p2, p0, Lcom/google/crypto/tink/shaded/protobuf/U;->d:Lcom/google/crypto/tink/shaded/protobuf/p;

    .line 13
    .line 14
    iput-object p3, p0, Lcom/google/crypto/tink/shaded/protobuf/U;->a:Lcom/google/crypto/tink/shaded/protobuf/P;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;[BIILcom/google/crypto/tink/shaded/protobuf/e$a;)V
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;[BII",
            "Lcom/google/crypto/tink/shaded/protobuf/e$a;",
            ")V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v2, p2

    .line 4
    .line 5
    move/from16 v4, p4

    .line 6
    .line 7
    move-object/from16 v6, p5

    .line 8
    .line 9
    const/4 v7, 0x3

    .line 10
    move-object/from16 v1, p1

    .line 11
    .line 12
    check-cast v1, Lcom/google/crypto/tink/shaded/protobuf/w;

    .line 13
    .line 14
    iget-object v3, v1, Lcom/google/crypto/tink/shaded/protobuf/w;->unknownFields:Lcom/google/crypto/tink/shaded/protobuf/m0;

    .line 15
    .line 16
    sget-object v5, Lcom/google/crypto/tink/shaded/protobuf/m0;->f:Lcom/google/crypto/tink/shaded/protobuf/m0;

    .line 17
    .line 18
    if-ne v3, v5, :cond_0

    .line 19
    .line 20
    new-instance v3, Lcom/google/crypto/tink/shaded/protobuf/m0;

    .line 21
    .line 22
    invoke-direct {v3}, Lcom/google/crypto/tink/shaded/protobuf/m0;-><init>()V

    .line 23
    .line 24
    .line 25
    iput-object v3, v1, Lcom/google/crypto/tink/shaded/protobuf/w;->unknownFields:Lcom/google/crypto/tink/shaded/protobuf/m0;

    .line 26
    .line 27
    :cond_0
    move-object v5, v3

    .line 28
    move-object/from16 v1, p1

    .line 29
    .line 30
    check-cast v1, Lcom/google/crypto/tink/shaded/protobuf/w$c;

    .line 31
    .line 32
    iget-object v3, v1, Lcom/google/crypto/tink/shaded/protobuf/w$c;->extensions:Lcom/google/crypto/tink/shaded/protobuf/s;

    .line 33
    .line 34
    iget-boolean v8, v3, Lcom/google/crypto/tink/shaded/protobuf/s;->b:Z

    .line 35
    .line 36
    if-eqz v8, :cond_1

    .line 37
    .line 38
    invoke-virtual {v3}, Lcom/google/crypto/tink/shaded/protobuf/s;->a()Lcom/google/crypto/tink/shaded/protobuf/s;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    iput-object v3, v1, Lcom/google/crypto/tink/shaded/protobuf/w$c;->extensions:Lcom/google/crypto/tink/shaded/protobuf/s;

    .line 43
    .line 44
    :cond_1
    const/4 v8, 0x0

    .line 45
    move/from16 v1, p3

    .line 46
    .line 47
    move-object v3, v8

    .line 48
    :goto_0
    if-ge v1, v4, :cond_c

    .line 49
    .line 50
    move-object v9, v3

    .line 51
    invoke-static {v2, v1, v6}, Lcom/google/crypto/tink/shaded/protobuf/e;->k([BILcom/google/crypto/tink/shaded/protobuf/e$a;)I

    .line 52
    .line 53
    .line 54
    move-result v3

    .line 55
    iget v1, v6, Lcom/google/crypto/tink/shaded/protobuf/e$a;->a:I

    .line 56
    .line 57
    const/16 v10, 0xb

    .line 58
    .line 59
    iget-object v11, v0, Lcom/google/crypto/tink/shaded/protobuf/U;->a:Lcom/google/crypto/tink/shaded/protobuf/P;

    .line 60
    .line 61
    iget-object v12, v0, Lcom/google/crypto/tink/shaded/protobuf/U;->d:Lcom/google/crypto/tink/shaded/protobuf/p;

    .line 62
    .line 63
    const/4 v13, 0x2

    .line 64
    iget-object v14, v6, Lcom/google/crypto/tink/shaded/protobuf/e$a;->d:Lcom/google/crypto/tink/shaded/protobuf/o;

    .line 65
    .line 66
    if-eq v1, v10, :cond_4

    .line 67
    .line 68
    and-int/lit8 v10, v1, 0x7

    .line 69
    .line 70
    if-ne v10, v13, :cond_3

    .line 71
    .line 72
    ushr-int/lit8 v9, v1, 0x3

    .line 73
    .line 74
    invoke-virtual {v12, v14, v11, v9}, Lcom/google/crypto/tink/shaded/protobuf/p;->b(Lcom/google/crypto/tink/shaded/protobuf/o;Lcom/google/crypto/tink/shaded/protobuf/P;I)Lcom/google/crypto/tink/shaded/protobuf/w$e;

    .line 75
    .line 76
    .line 77
    move-result-object v9

    .line 78
    if-nez v9, :cond_2

    .line 79
    .line 80
    invoke-static/range {v1 .. v6}, Lcom/google/crypto/tink/shaded/protobuf/e;->i(I[BIILcom/google/crypto/tink/shaded/protobuf/m0;Lcom/google/crypto/tink/shaded/protobuf/e$a;)I

    .line 81
    .line 82
    .line 83
    move-result v1

    .line 84
    :goto_1
    move-object v3, v9

    .line 85
    goto :goto_0

    .line 86
    :cond_2
    sget-object v0, Lcom/google/crypto/tink/shaded/protobuf/b0;->c:Lcom/google/crypto/tink/shaded/protobuf/b0;

    .line 87
    .line 88
    throw v8

    .line 89
    :cond_3
    invoke-static {v1, v2, v3, v4, v6}, Lcom/google/crypto/tink/shaded/protobuf/e;->n(I[BIILcom/google/crypto/tink/shaded/protobuf/e$a;)I

    .line 90
    .line 91
    .line 92
    move-result v1

    .line 93
    goto :goto_1

    .line 94
    :cond_4
    const/4 v1, 0x0

    .line 95
    move-object v10, v8

    .line 96
    :goto_2
    if-ge v3, v4, :cond_a

    .line 97
    .line 98
    invoke-static {v2, v3, v6}, Lcom/google/crypto/tink/shaded/protobuf/e;->k([BILcom/google/crypto/tink/shaded/protobuf/e$a;)I

    .line 99
    .line 100
    .line 101
    move-result v3

    .line 102
    iget v15, v6, Lcom/google/crypto/tink/shaded/protobuf/e$a;->a:I

    .line 103
    .line 104
    move-object/from16 p1, v8

    .line 105
    .line 106
    ushr-int/lit8 v8, v15, 0x3

    .line 107
    .line 108
    and-int/lit8 v7, v15, 0x7

    .line 109
    .line 110
    if-eq v8, v13, :cond_7

    .line 111
    .line 112
    const/4 v13, 0x3

    .line 113
    if-eq v8, v13, :cond_5

    .line 114
    .line 115
    goto :goto_4

    .line 116
    :cond_5
    if-nez v9, :cond_6

    .line 117
    .line 118
    const/4 v8, 0x2

    .line 119
    if-ne v7, v8, :cond_8

    .line 120
    .line 121
    invoke-static {v2, v3, v6}, Lcom/google/crypto/tink/shaded/protobuf/e;->a([BILcom/google/crypto/tink/shaded/protobuf/e$a;)I

    .line 122
    .line 123
    .line 124
    move-result v3

    .line 125
    iget-object v7, v6, Lcom/google/crypto/tink/shaded/protobuf/e$a;->c:Ljava/lang/Object;

    .line 126
    .line 127
    move-object v10, v7

    .line 128
    check-cast v10, Lcom/google/crypto/tink/shaded/protobuf/h;

    .line 129
    .line 130
    :goto_3
    move-object/from16 v8, p1

    .line 131
    .line 132
    const/4 v7, 0x3

    .line 133
    const/4 v13, 0x2

    .line 134
    goto :goto_2

    .line 135
    :cond_6
    sget-object v0, Lcom/google/crypto/tink/shaded/protobuf/b0;->c:Lcom/google/crypto/tink/shaded/protobuf/b0;

    .line 136
    .line 137
    throw p1

    .line 138
    :cond_7
    if-nez v7, :cond_8

    .line 139
    .line 140
    invoke-static {v2, v3, v6}, Lcom/google/crypto/tink/shaded/protobuf/e;->k([BILcom/google/crypto/tink/shaded/protobuf/e$a;)I

    .line 141
    .line 142
    .line 143
    move-result v3

    .line 144
    iget v1, v6, Lcom/google/crypto/tink/shaded/protobuf/e$a;->a:I

    .line 145
    .line 146
    invoke-virtual {v12, v14, v11, v1}, Lcom/google/crypto/tink/shaded/protobuf/p;->b(Lcom/google/crypto/tink/shaded/protobuf/o;Lcom/google/crypto/tink/shaded/protobuf/P;I)Lcom/google/crypto/tink/shaded/protobuf/w$e;

    .line 147
    .line 148
    .line 149
    move-result-object v9

    .line 150
    goto :goto_3

    .line 151
    :cond_8
    :goto_4
    const/16 v7, 0xc

    .line 152
    .line 153
    if-ne v15, v7, :cond_9

    .line 154
    .line 155
    goto :goto_5

    .line 156
    :cond_9
    invoke-static {v15, v2, v3, v4, v6}, Lcom/google/crypto/tink/shaded/protobuf/e;->n(I[BIILcom/google/crypto/tink/shaded/protobuf/e$a;)I

    .line 157
    .line 158
    .line 159
    move-result v3

    .line 160
    goto :goto_3

    .line 161
    :cond_a
    move-object/from16 p1, v8

    .line 162
    .line 163
    :goto_5
    const/16 v16, 0x3

    .line 164
    .line 165
    if-eqz v10, :cond_b

    .line 166
    .line 167
    shl-int/lit8 v1, v1, 0x3

    .line 168
    .line 169
    const/4 v8, 0x2

    .line 170
    or-int/2addr v1, v8

    .line 171
    invoke-virtual {v5, v1, v10}, Lcom/google/crypto/tink/shaded/protobuf/m0;->b(ILjava/lang/Object;)V

    .line 172
    .line 173
    .line 174
    :cond_b
    move-object/from16 v8, p1

    .line 175
    .line 176
    move v1, v3

    .line 177
    move-object v3, v9

    .line 178
    move/from16 v7, v16

    .line 179
    .line 180
    goto/16 :goto_0

    .line 181
    .line 182
    :cond_c
    if-ne v1, v4, :cond_d

    .line 183
    .line 184
    return-void

    .line 185
    :cond_d
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/z;->e()Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 186
    .line 187
    .line 188
    move-result-object v0

    .line 189
    throw v0
.end method

.method public final b(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/U;->b:Lcom/google/crypto/tink/shaded/protobuf/l0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/l0;->j(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/google/crypto/tink/shaded/protobuf/U;->d:Lcom/google/crypto/tink/shaded/protobuf/p;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/google/crypto/tink/shaded/protobuf/p;->f(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final c(Ljava/lang/Object;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)Z"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/google/crypto/tink/shaded/protobuf/U;->d:Lcom/google/crypto/tink/shaded/protobuf/p;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/google/crypto/tink/shaded/protobuf/p;->c(Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/s;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/s;->d()Z

    .line 8
    .line 9
    .line 10
    const/4 p0, 0x1

    .line 11
    return p0
.end method

.method public final d()Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/google/crypto/tink/shaded/protobuf/U;->a:Lcom/google/crypto/tink/shaded/protobuf/P;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/google/crypto/tink/shaded/protobuf/P;->e()Lcom/google/crypto/tink/shaded/protobuf/w$a;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/w$a;->g()Lcom/google/crypto/tink/shaded/protobuf/w;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public final e(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/e0;Lcom/google/crypto/tink/shaded/protobuf/o;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Lcom/google/crypto/tink/shaded/protobuf/e0;",
            "Lcom/google/crypto/tink/shaded/protobuf/o;",
            ")V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v5, p0, Lcom/google/crypto/tink/shaded/protobuf/U;->b:Lcom/google/crypto/tink/shaded/protobuf/l0;

    .line 2
    .line 3
    invoke-virtual {v5, p1}, Lcom/google/crypto/tink/shaded/protobuf/l0;->f(Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/m0;

    .line 4
    .line 5
    .line 6
    move-result-object v6

    .line 7
    iget-object v3, p0, Lcom/google/crypto/tink/shaded/protobuf/U;->d:Lcom/google/crypto/tink/shaded/protobuf/p;

    .line 8
    .line 9
    invoke-virtual {v3, p1}, Lcom/google/crypto/tink/shaded/protobuf/p;->d(Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/s;

    .line 10
    .line 11
    .line 12
    move-result-object v4

    .line 13
    :goto_0
    :try_start_0
    invoke-interface {p2}, Lcom/google/crypto/tink/shaded/protobuf/e0;->A()I

    .line 14
    .line 15
    .line 16
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    const v1, 0x7fffffff

    .line 18
    .line 19
    .line 20
    if-ne v0, v1, :cond_0

    .line 21
    .line 22
    invoke-virtual {v5, p1, v6}, Lcom/google/crypto/tink/shaded/protobuf/l0;->n(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    move-object v0, p0

    .line 27
    move-object v1, p2

    .line 28
    move-object v2, p3

    .line 29
    :try_start_1
    invoke-virtual/range {v0 .. v6}, Lcom/google/crypto/tink/shaded/protobuf/U;->k(Lcom/google/crypto/tink/shaded/protobuf/e0;Lcom/google/crypto/tink/shaded/protobuf/o;Lcom/google/crypto/tink/shaded/protobuf/p;Lcom/google/crypto/tink/shaded/protobuf/s;Lcom/google/crypto/tink/shaded/protobuf/l0;Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 33
    if-eqz p0, :cond_1

    .line 34
    .line 35
    move-object p0, v0

    .line 36
    move-object p2, v1

    .line 37
    move-object p3, v2

    .line 38
    goto :goto_0

    .line 39
    :cond_1
    invoke-virtual {v5, p1, v6}, Lcom/google/crypto/tink/shaded/protobuf/l0;->n(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :catchall_0
    move-exception v0

    .line 44
    move-object p0, v0

    .line 45
    invoke-virtual {v5, p1, v6}, Lcom/google/crypto/tink/shaded/protobuf/l0;->n(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    throw p0
.end method

.method public final f(Lcom/google/crypto/tink/shaded/protobuf/w;Lcom/google/crypto/tink/shaded/protobuf/w;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/U;->b:Lcom/google/crypto/tink/shaded/protobuf/l0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/l0;->g(Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/m0;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0, p2}, Lcom/google/crypto/tink/shaded/protobuf/l0;->g(Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/m0;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v1, v0}, Lcom/google/crypto/tink/shaded/protobuf/m0;->equals(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    const/4 p0, 0x0

    .line 18
    return p0

    .line 19
    :cond_0
    iget-boolean v0, p0, Lcom/google/crypto/tink/shaded/protobuf/U;->c:Z

    .line 20
    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    iget-object p0, p0, Lcom/google/crypto/tink/shaded/protobuf/U;->d:Lcom/google/crypto/tink/shaded/protobuf/p;

    .line 24
    .line 25
    invoke-virtual {p0, p1}, Lcom/google/crypto/tink/shaded/protobuf/p;->c(Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/s;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {p0, p2}, Lcom/google/crypto/tink/shaded/protobuf/p;->c(Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/s;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    invoke-virtual {p1, p0}, Lcom/google/crypto/tink/shaded/protobuf/s;->equals(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result p0

    .line 37
    return p0

    .line 38
    :cond_1
    const/4 p0, 0x1

    .line 39
    return p0
.end method

.method public final g(Lcom/google/crypto/tink/shaded/protobuf/w;)I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/U;->b:Lcom/google/crypto/tink/shaded/protobuf/l0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/l0;->g(Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/m0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/m0;->hashCode()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iget-boolean v1, p0, Lcom/google/crypto/tink/shaded/protobuf/U;->c:Z

    .line 12
    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    iget-object p0, p0, Lcom/google/crypto/tink/shaded/protobuf/U;->d:Lcom/google/crypto/tink/shaded/protobuf/p;

    .line 16
    .line 17
    invoke-virtual {p0, p1}, Lcom/google/crypto/tink/shaded/protobuf/p;->c(Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/s;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    mul-int/lit8 v0, v0, 0x35

    .line 22
    .line 23
    iget-object p0, p0, Lcom/google/crypto/tink/shaded/protobuf/s;->a:Lcom/google/crypto/tink/shaded/protobuf/h0;

    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/i0;->hashCode()I

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    add-int/2addr p0, v0

    .line 30
    return p0

    .line 31
    :cond_0
    return v0
.end method

.method public final h(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/t0;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Lcom/google/crypto/tink/shaded/protobuf/t0;",
            ")V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/U;->d:Lcom/google/crypto/tink/shaded/protobuf/p;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/p;->c(Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/s;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/s;->f()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-nez v1, :cond_0

    .line 16
    .line 17
    iget-object p0, p0, Lcom/google/crypto/tink/shaded/protobuf/U;->b:Lcom/google/crypto/tink/shaded/protobuf/l0;

    .line 18
    .line 19
    invoke-virtual {p0, p1}, Lcom/google/crypto/tink/shaded/protobuf/l0;->g(Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/m0;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p0, p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/l0;->q(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/t0;)V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    check-cast p0, Ljava/util/Map$Entry;

    .line 32
    .line 33
    invoke-interface {p0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    check-cast p0, Lcom/google/crypto/tink/shaded/protobuf/s$b;

    .line 38
    .line 39
    invoke-interface {p0}, Lcom/google/crypto/tink/shaded/protobuf/s$b;->h()Lcom/google/crypto/tink/shaded/protobuf/s0;

    .line 40
    .line 41
    .line 42
    const/4 p0, 0x0

    .line 43
    throw p0
.end method

.method public final i(Lcom/google/crypto/tink/shaded/protobuf/a;)I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/U;->b:Lcom/google/crypto/tink/shaded/protobuf/l0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/l0;->g(Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/m0;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0, v1}, Lcom/google/crypto/tink/shaded/protobuf/l0;->i(Ljava/lang/Object;)I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iget-boolean v1, p0, Lcom/google/crypto/tink/shaded/protobuf/U;->c:Z

    .line 12
    .line 13
    if-eqz v1, :cond_2

    .line 14
    .line 15
    iget-object p0, p0, Lcom/google/crypto/tink/shaded/protobuf/U;->d:Lcom/google/crypto/tink/shaded/protobuf/p;

    .line 16
    .line 17
    invoke-virtual {p0, p1}, Lcom/google/crypto/tink/shaded/protobuf/p;->c(Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/s;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    iget-object p0, p0, Lcom/google/crypto/tink/shaded/protobuf/s;->a:Lcom/google/crypto/tink/shaded/protobuf/h0;

    .line 22
    .line 23
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/i0;->b:Ljava/util/List;

    .line 24
    .line 25
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    const/4 v1, 0x0

    .line 30
    if-gtz p1, :cond_1

    .line 31
    .line 32
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/i0;->d()Ljava/lang/Iterable;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    if-nez p1, :cond_0

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    check-cast p0, Ljava/util/Map$Entry;

    .line 52
    .line 53
    invoke-static {p0}, Lcom/google/crypto/tink/shaded/protobuf/s;->c(Ljava/util/Map$Entry;)I

    .line 54
    .line 55
    .line 56
    throw v1

    .line 57
    :cond_1
    const/4 p1, 0x0

    .line 58
    invoke-virtual {p0, p1}, Lcom/google/crypto/tink/shaded/protobuf/i0;->c(I)Ljava/util/Map$Entry;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    invoke-static {p0}, Lcom/google/crypto/tink/shaded/protobuf/s;->c(Ljava/util/Map$Entry;)I

    .line 63
    .line 64
    .line 65
    throw v1

    .line 66
    :cond_2
    :goto_0
    return v0
.end method

.method public final j(Lcom/google/crypto/tink/shaded/protobuf/w;Lcom/google/crypto/tink/shaded/protobuf/w;)V
    .locals 3

    .line 1
    sget-object v0, Lcom/google/crypto/tink/shaded/protobuf/g0;->a:Ljava/lang/Class;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/U;->b:Lcom/google/crypto/tink/shaded/protobuf/l0;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/l0;->g(Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/m0;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v0, p2}, Lcom/google/crypto/tink/shaded/protobuf/l0;->g(Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/m0;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-virtual {v0, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/l0;->k(Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/m0;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, p1, v1}, Lcom/google/crypto/tink/shaded/protobuf/l0;->o(Lcom/google/crypto/tink/shaded/protobuf/w;Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    iget-boolean v0, p0, Lcom/google/crypto/tink/shaded/protobuf/U;->c:Z

    .line 21
    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    iget-object p0, p0, Lcom/google/crypto/tink/shaded/protobuf/U;->d:Lcom/google/crypto/tink/shaded/protobuf/p;

    .line 25
    .line 26
    invoke-static {p0, p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/g0;->y(Lcom/google/crypto/tink/shaded/protobuf/p;Lcom/google/crypto/tink/shaded/protobuf/w;Lcom/google/crypto/tink/shaded/protobuf/w;)V

    .line 27
    .line 28
    .line 29
    :cond_0
    return-void
.end method

.method public final k(Lcom/google/crypto/tink/shaded/protobuf/e0;Lcom/google/crypto/tink/shaded/protobuf/o;Lcom/google/crypto/tink/shaded/protobuf/p;Lcom/google/crypto/tink/shaded/protobuf/s;Lcom/google/crypto/tink/shaded/protobuf/l0;Ljava/lang/Object;)Z
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<UT:",
            "Ljava/lang/Object;",
            "UB:",
            "Ljava/lang/Object;",
            "ET::",
            "Lcom/google/crypto/tink/shaded/protobuf/s$b<",
            "TET;>;>(",
            "Lcom/google/crypto/tink/shaded/protobuf/e0;",
            "Lcom/google/crypto/tink/shaded/protobuf/o;",
            "Lcom/google/crypto/tink/shaded/protobuf/p<",
            "TET;>;",
            "Lcom/google/crypto/tink/shaded/protobuf/s<",
            "TET;>;",
            "Lcom/google/crypto/tink/shaded/protobuf/l0<",
            "TUT;TUB;>;TUB;)Z"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Lcom/google/crypto/tink/shaded/protobuf/e0;->getTag()I

    .line 2
    .line 3
    .line 4
    move-result p4

    .line 5
    const/4 v0, 0x0

    .line 6
    const/16 v1, 0xb

    .line 7
    .line 8
    iget-object p0, p0, Lcom/google/crypto/tink/shaded/protobuf/U;->a:Lcom/google/crypto/tink/shaded/protobuf/P;

    .line 9
    .line 10
    if-eq p4, v1, :cond_2

    .line 11
    .line 12
    and-int/lit8 v1, p4, 0x7

    .line 13
    .line 14
    const/4 v2, 0x2

    .line 15
    if-ne v1, v2, :cond_1

    .line 16
    .line 17
    ushr-int/lit8 p4, p4, 0x3

    .line 18
    .line 19
    invoke-virtual {p3, p2, p0, p4}, Lcom/google/crypto/tink/shaded/protobuf/p;->b(Lcom/google/crypto/tink/shaded/protobuf/o;Lcom/google/crypto/tink/shaded/protobuf/P;I)Lcom/google/crypto/tink/shaded/protobuf/w$e;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    if-nez p0, :cond_0

    .line 24
    .line 25
    invoke-virtual {p5, p6, p1}, Lcom/google/crypto/tink/shaded/protobuf/l0;->l(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/e0;)Z

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    return p0

    .line 30
    :cond_0
    invoke-virtual {p3, p0}, Lcom/google/crypto/tink/shaded/protobuf/p;->h(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    throw v0

    .line 34
    :cond_1
    invoke-interface {p1}, Lcom/google/crypto/tink/shaded/protobuf/e0;->D()Z

    .line 35
    .line 36
    .line 37
    move-result p0

    .line 38
    return p0

    .line 39
    :cond_2
    const/4 p4, 0x0

    .line 40
    move-object v1, v0

    .line 41
    move-object v2, v1

    .line 42
    :cond_3
    :goto_0
    invoke-interface {p1}, Lcom/google/crypto/tink/shaded/protobuf/e0;->A()I

    .line 43
    .line 44
    .line 45
    move-result v3

    .line 46
    const v4, 0x7fffffff

    .line 47
    .line 48
    .line 49
    if-ne v3, v4, :cond_4

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_4
    invoke-interface {p1}, Lcom/google/crypto/tink/shaded/protobuf/e0;->getTag()I

    .line 53
    .line 54
    .line 55
    move-result v3

    .line 56
    const/16 v4, 0x10

    .line 57
    .line 58
    if-ne v3, v4, :cond_5

    .line 59
    .line 60
    invoke-interface {p1}, Lcom/google/crypto/tink/shaded/protobuf/e0;->g()I

    .line 61
    .line 62
    .line 63
    move-result p4

    .line 64
    invoke-virtual {p3, p2, p0, p4}, Lcom/google/crypto/tink/shaded/protobuf/p;->b(Lcom/google/crypto/tink/shaded/protobuf/o;Lcom/google/crypto/tink/shaded/protobuf/P;I)Lcom/google/crypto/tink/shaded/protobuf/w$e;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    goto :goto_0

    .line 69
    :cond_5
    const/16 v4, 0x1a

    .line 70
    .line 71
    if-ne v3, v4, :cond_7

    .line 72
    .line 73
    if-nez v1, :cond_6

    .line 74
    .line 75
    invoke-interface {p1}, Lcom/google/crypto/tink/shaded/protobuf/e0;->o()Lcom/google/crypto/tink/shaded/protobuf/h;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    goto :goto_0

    .line 80
    :cond_6
    invoke-virtual {p3, v1}, Lcom/google/crypto/tink/shaded/protobuf/p;->h(Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    throw v0

    .line 84
    :cond_7
    invoke-interface {p1}, Lcom/google/crypto/tink/shaded/protobuf/e0;->D()Z

    .line 85
    .line 86
    .line 87
    move-result v3

    .line 88
    if-nez v3, :cond_3

    .line 89
    .line 90
    :goto_1
    invoke-interface {p1}, Lcom/google/crypto/tink/shaded/protobuf/e0;->getTag()I

    .line 91
    .line 92
    .line 93
    move-result p0

    .line 94
    const/16 p1, 0xc

    .line 95
    .line 96
    if-ne p0, p1, :cond_a

    .line 97
    .line 98
    const/4 p0, 0x1

    .line 99
    if-eqz v2, :cond_9

    .line 100
    .line 101
    if-nez v1, :cond_8

    .line 102
    .line 103
    invoke-virtual {p5, p6, p4, v2}, Lcom/google/crypto/tink/shaded/protobuf/l0;->d(Ljava/lang/Object;ILcom/google/crypto/tink/shaded/protobuf/h;)V

    .line 104
    .line 105
    .line 106
    return p0

    .line 107
    :cond_8
    invoke-virtual {p3, v1}, Lcom/google/crypto/tink/shaded/protobuf/p;->i(Ljava/lang/Object;)V

    .line 108
    .line 109
    .line 110
    throw v0

    .line 111
    :cond_9
    return p0

    .line 112
    :cond_a
    new-instance p0, Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 113
    .line 114
    const-string p1, "Protocol message end-group tag did not match expected tag."

    .line 115
    .line 116
    invoke-direct {p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    throw p0
.end method
