.class public LLb/g;
.super LLb/h;
.source "SourceFile"


# static fields
.field public static final l:Lorg/slf4j/Logger;


# instance fields
.field public j:[B

.field public k:Lxb/b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, LLb/g;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/slf4j/LoggerFactory;->getLogger(Ljava/lang/Class;)Lorg/slf4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, LLb/g;->l:Lorg/slf4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(LLb/m0;Ldb/F;Ljava/lang/String;Ldb/w;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    invoke-direct/range {p0 .. p5}, LLb/h;-><init>(LLb/m0;Ldb/F;Ljava/lang/String;Ldb/w;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public D()LLb/k;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LLb/h;->p()LLb/m0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, LLb/h;->j()Ldb/F;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-interface {v1}, Ldb/F;->X1()Ldb/G;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-interface {v1}, Ldb/G;->k()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    new-instance v2, Lwb/e;

    .line 18
    .line 19
    invoke-virtual {v0}, LLb/m0;->b()Ldb/i;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    invoke-direct {v2, v3, v1}, Lwb/e;-><init>(Ldb/i;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const/4 v1, 0x1

    .line 27
    invoke-virtual {v2, v1}, Lwb/e;->g1(I)V

    .line 28
    .line 29
    .line 30
    const/16 v1, 0x81

    .line 31
    .line 32
    invoke-virtual {v2, v1}, Lwb/e;->h1(I)V

    .line 33
    .line 34
    .line 35
    new-instance v1, Lxb/a;

    .line 36
    .line 37
    invoke-virtual {v0}, LLb/m0;->b()Ldb/i;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    invoke-direct {v1, v3}, Lxb/a;-><init>(Ldb/i;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0}, LLb/h;->s()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    invoke-virtual {v1, v3}, Lxb/a;->h1(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v2, v1}, Lvb/b;->p0(Lvb/b;)Z

    .line 52
    .line 53
    .line 54
    const/4 v3, 0x0

    .line 55
    :try_start_0
    new-array v4, v3, [LLb/B;

    .line 56
    .line 57
    invoke-virtual {v0, v2, v4}, LLb/m0;->d1(Llb/f;[LLb/B;)Llb/d;

    .line 58
    .line 59
    .line 60
    move-result-object v4

    .line 61
    check-cast v4, Lwb/f;
    :try_end_0
    .catch LLb/O; {:try_start_0 .. :try_end_0} :catch_0

    .line 62
    .line 63
    invoke-virtual {v4}, Lwb/f;->j1()[B

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    iput-object v0, p0, LLb/g;->j:[B

    .line 68
    .line 69
    invoke-virtual {v1}, Lvb/c;->E0()Lvb/d;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    check-cast v0, Lxb/b;

    .line 74
    .line 75
    iput-object v0, p0, LLb/g;->k:Lxb/b;

    .line 76
    .line 77
    invoke-virtual {p0, v3}, LLb/h;->c(Z)LLb/k;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    if-nez v0, :cond_0

    .line 82
    .line 83
    invoke-virtual {p0}, LLb/h;->e()V

    .line 84
    .line 85
    .line 86
    :cond_0
    return-object v0

    .line 87
    :catch_0
    move-exception v4

    .line 88
    invoke-virtual {v2}, Lvb/c;->E0()Lvb/d;

    .line 89
    .line 90
    .line 91
    move-result-object v2

    .line 92
    check-cast v2, Lwb/f;

    .line 93
    .line 94
    if-eqz v2, :cond_1

    .line 95
    .line 96
    invoke-virtual {v2}, Lvb/d;->n0()Z

    .line 97
    .line 98
    .line 99
    move-result v5

    .line 100
    if-eqz v5, :cond_1

    .line 101
    .line 102
    invoke-virtual {v2}, Lvb/b;->G0()I

    .line 103
    .line 104
    .line 105
    move-result v5

    .line 106
    if-nez v5, :cond_1

    .line 107
    .line 108
    :try_start_1
    new-instance v5, Lwb/c;

    .line 109
    .line 110
    invoke-virtual {v0}, LLb/m0;->b()Ldb/i;

    .line 111
    .line 112
    .line 113
    move-result-object v6

    .line 114
    invoke-virtual {v2}, Lwb/f;->j1()[B

    .line 115
    .line 116
    .line 117
    move-result-object v2

    .line 118
    invoke-direct {v5, v6, v2}, Lwb/c;-><init>(Ldb/i;[B)V

    .line 119
    .line 120
    .line 121
    new-array v2, v3, [LLb/B;

    .line 122
    .line 123
    invoke-virtual {v0, v5, v2}, LLb/m0;->d1(Llb/f;[LLb/B;)Llb/d;
    :try_end_1
    .catch LLb/O; {:try_start_1 .. :try_end_1} :catch_1

    .line 124
    .line 125
    .line 126
    goto :goto_0

    .line 127
    :catch_1
    move-exception v0

    .line 128
    invoke-virtual {v4, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 129
    .line 130
    .line 131
    :cond_1
    :goto_0
    invoke-virtual {v1}, Lvb/c;->E0()Lvb/d;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    check-cast v0, Lxb/b;

    .line 136
    .line 137
    if-eqz v0, :cond_2

    .line 138
    .line 139
    invoke-virtual {v0}, Lvb/d;->n0()Z

    .line 140
    .line 141
    .line 142
    move-result v1

    .line 143
    if-eqz v1, :cond_2

    .line 144
    .line 145
    invoke-virtual {v0}, Lvb/b;->G0()I

    .line 146
    .line 147
    .line 148
    move-result v0

    .line 149
    const v1, -0x3ffffff1    # -2.0000036f

    .line 150
    .line 151
    .line 152
    if-ne v0, v1, :cond_2

    .line 153
    .line 154
    invoke-virtual {p0}, LLb/h;->e()V

    .line 155
    .line 156
    .line 157
    const/4 v0, 0x0

    .line 158
    return-object v0

    .line 159
    :cond_2
    throw v4
.end method

.method public f()V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    invoke-virtual {p0}, LLb/h;->p()LLb/m0;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    iget-object v2, p0, LLb/g;->j:[B

    .line 7
    .line 8
    if-eqz v2, :cond_0

    .line 9
    .line 10
    invoke-virtual {v1}, LLb/m0;->isConnected()Z

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    new-instance v2, Lwb/c;

    .line 17
    .line 18
    invoke-virtual {v1}, LLb/m0;->b()Ldb/i;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    iget-object v4, p0, LLb/g;->j:[B

    .line 23
    .line 24
    invoke-direct {v2, v3, v4}, Lwb/c;-><init>(Ldb/i;[B)V

    .line 25
    .line 26
    .line 27
    const/4 v3, 0x0

    .line 28
    new-array v3, v3, [LLb/B;

    .line 29
    .line 30
    invoke-virtual {v1, v2, v3}, LLb/m0;->d1(Llb/f;[LLb/B;)Llb/d;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :catchall_0
    move-exception v1

    .line 35
    goto :goto_1

    .line 36
    :cond_0
    :goto_0
    iput-object v0, p0, LLb/g;->j:[B

    .line 37
    .line 38
    return-void

    .line 39
    :goto_1
    iput-object v0, p0, LLb/g;->j:[B

    .line 40
    .line 41
    throw v1
.end method

.method public g()Z
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LLb/g;->k:Lxb/b;

    .line 2
    .line 3
    invoke-virtual {v0}, Lxb/b;->c1()[LLb/k;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p0}, LLb/h;->p()LLb/m0;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    new-instance v2, Lxb/a;

    .line 12
    .line 13
    invoke-virtual {v1}, LLb/m0;->b()Ldb/i;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    iget-object v4, p0, LLb/g;->j:[B

    .line 18
    .line 19
    invoke-direct {v2, v3, v4}, Lxb/a;-><init>(Ldb/i;[B)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, LLb/h;->s()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    invoke-virtual {v2, v3}, Lxb/a;->h1(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    array-length v3, v0

    .line 30
    const/4 v4, 0x1

    .line 31
    sub-int/2addr v3, v4

    .line 32
    aget-object v0, v0, v3

    .line 33
    .line 34
    invoke-interface {v0}, LLb/k;->x()I

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    invoke-virtual {v2, v0}, Lxb/a;->f1(I)V

    .line 39
    .line 40
    .line 41
    const/4 v0, 0x4

    .line 42
    invoke-virtual {v2, v0}, Lxb/a;->i1(B)V

    .line 43
    .line 44
    .line 45
    const v0, -0x7ffffffa

    .line 46
    .line 47
    .line 48
    const/4 v3, 0x0

    .line 49
    :try_start_0
    new-array v5, v3, [LLb/B;

    .line 50
    .line 51
    invoke-virtual {v1, v2, v5}, LLb/m0;->d1(Llb/f;[LLb/B;)Llb/d;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    check-cast v1, Lxb/b;

    .line 56
    .line 57
    invoke-virtual {v1}, Lvb/b;->G0()I

    .line 58
    .line 59
    .line 60
    move-result v2

    .line 61
    if-ne v2, v0, :cond_0

    .line 62
    .line 63
    return v3

    .line 64
    :cond_0
    iput-object v1, p0, LLb/g;->k:Lxb/b;
    :try_end_0
    .catch LLb/O; {:try_start_0 .. :try_end_0} :catch_0

    .line 65
    .line 66
    return v4

    .line 67
    :catch_0
    move-exception v1

    .line 68
    invoke-virtual {v1}, LLb/O;->c()I

    .line 69
    .line 70
    .line 71
    move-result v2

    .line 72
    if-ne v2, v0, :cond_1

    .line 73
    .line 74
    sget-object v0, LLb/g;->l:Lorg/slf4j/Logger;

    .line 75
    .line 76
    const-string v2, "End of listing"

    .line 77
    .line 78
    invoke-interface {v0, v2, v1}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 79
    .line 80
    .line 81
    return v3

    .line 82
    :cond_1
    throw v1
.end method

.method public k()[LLb/k;
    .locals 1

    .line 1
    iget-object v0, p0, LLb/g;->k:Lxb/b;

    .line 2
    .line 3
    invoke-virtual {v0}, Lxb/b;->c1()[LLb/k;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    new-array v0, v0, [LLb/k;

    .line 11
    .line 12
    :cond_0
    return-object v0
.end method

.method public u()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method
