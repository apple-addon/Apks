.class public LLb/X;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LLb/Y;


# static fields
.field public static final m:Lorg/slf4j/Logger;


# instance fields
.field public final a:LLb/W;

.field public final b:Z

.field public final c:Z

.field public final d:I

.field public final e:I

.field public volatile f:Z

.field public g:LLb/S;

.field public h:LLb/a0;

.field public i:LLb/Z;

.field public final j:Ljava/lang/String;

.field public k:LLb/m0;

.field public l:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, LLb/X;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/slf4j/LoggerFactory;->getLogger(Ljava/lang/Class;)Lorg/slf4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, LLb/X;->m:Lorg/slf4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(LLb/W;)V
    .locals 5

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, LLb/X;->f:Z

    .line 6
    .line 7
    const/4 v1, 0x7

    .line 8
    iput v1, p0, LLb/X;->l:I

    .line 9
    .line 10
    iput-object p1, p0, LLb/X;->a:LLb/W;

    .line 11
    .line 12
    invoke-virtual {p1}, LLb/W;->n()I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    const/16 v3, 0x200

    .line 17
    .line 18
    and-int/2addr v2, v3

    .line 19
    const/4 v4, 0x0

    .line 20
    if-ne v2, v3, :cond_0

    .line 21
    .line 22
    const/4 v2, 0x1

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 v2, 0x0

    .line 25
    :goto_0
    iput-boolean v2, p0, LLb/X;->b:Z

    .line 26
    .line 27
    invoke-virtual {p1}, LLb/W;->n()I

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    const/16 v3, 0x100

    .line 32
    .line 33
    and-int/2addr v2, v3

    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_1
    const/4 v0, 0x0

    .line 38
    :goto_1
    iput-boolean v0, p0, LLb/X;->c:Z

    .line 39
    .line 40
    invoke-virtual {p1}, LLb/W;->n()I

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    const v2, -0xff01

    .line 45
    .line 46
    .line 47
    and-int/2addr v0, v2

    .line 48
    or-int/lit8 v0, v0, 0x20

    .line 49
    .line 50
    iput v0, p0, LLb/X;->d:I

    .line 51
    .line 52
    invoke-virtual {p1}, LLb/W;->n()I

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    and-int/2addr v0, v1

    .line 57
    const/high16 v1, 0x20000

    .line 58
    .line 59
    or-int/2addr v0, v1

    .line 60
    iput v0, p0, LLb/X;->e:I

    .line 61
    .line 62
    invoke-virtual {p1}, LLb/P;->N0()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    iput-object p1, p0, LLb/X;->j:Ljava/lang/String;

    .line 67
    .line 68
    return-void
.end method


# virtual methods
.method public bridge synthetic B2()LLb/n0;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LLb/X;->e()LLb/m0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public E1([BII)I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LLb/X;->getInput()LLb/Z;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1, p2, p3}, LLb/T;->g([BII)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public bridge synthetic K2()Ldb/D;
    .locals 1

    .line 1
    invoke-virtual {p0}, LLb/X;->f()LLb/W;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public a(Ljava/lang/Class;)Ldb/C;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Ldb/C;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;)TT;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p1, v0}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    new-instance p1, Ljava/lang/ClassCastException;

    .line 13
    .line 14
    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    .line 15
    .line 16
    .line 17
    throw p1
.end method

.method public declared-synchronized c()LLb/S;
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, LLb/X;->f:Z

    .line 3
    .line 4
    if-eqz v0, :cond_6

    .line 5
    .line 6
    invoke-virtual {p0}, LLb/X;->isOpen()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_5

    .line 11
    .line 12
    invoke-virtual {p0}, LLb/X;->e()LLb/m0;

    .line 13
    .line 14
    .line 15
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    :try_start_1
    invoke-virtual {v0}, LLb/m0;->o()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_0

    .line 21
    .line 22
    iget-object v2, p0, LLb/X;->a:LLb/W;

    .line 23
    .line 24
    iget-object v3, p0, LLb/X;->j:Ljava/lang/String;

    .line 25
    .line 26
    iget v5, p0, LLb/X;->e:I

    .line 27
    .line 28
    iget v6, p0, LLb/X;->l:I

    .line 29
    .line 30
    const/16 v7, 0x80

    .line 31
    .line 32
    const/4 v8, 0x0

    .line 33
    const/4 v4, 0x0

    .line 34
    invoke-virtual/range {v2 .. v8}, LLb/P;->k2(Ljava/lang/String;IIIII)LLb/S;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    iput-object v1, p0, LLb/X;->g:LLb/S;

    .line 39
    .line 40
    invoke-virtual {v1}, LLb/S;->c()LLb/S;

    .line 41
    .line 42
    .line 43
    move-result-object v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 44
    :try_start_2
    invoke-virtual {v0}, LLb/m0;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 45
    .line 46
    .line 47
    monitor-exit p0

    .line 48
    return-object v1

    .line 49
    :catchall_0
    move-exception v0

    .line 50
    goto/16 :goto_4

    .line 51
    .line 52
    :catchall_1
    move-exception v1

    .line 53
    goto/16 :goto_2

    .line 54
    .line 55
    :cond_0
    :try_start_3
    iget-object v1, p0, LLb/X;->j:Ljava/lang/String;

    .line 56
    .line 57
    const-string v2, "\\pipe\\"

    .line 58
    .line 59
    invoke-virtual {v1, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 60
    .line 61
    .line 62
    move-result v1

    .line 63
    if-eqz v1, :cond_1

    .line 64
    .line 65
    new-instance v1, Lsb/i;

    .line 66
    .line 67
    invoke-virtual {v0}, LLb/m0;->b()Ldb/i;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    iget-object v3, p0, LLb/X;->j:Ljava/lang/String;

    .line 72
    .line 73
    invoke-direct {v1, v2, v3}, Lsb/i;-><init>(Ldb/i;Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    new-instance v2, Lsb/j;

    .line 77
    .line 78
    invoke-virtual {v0}, LLb/m0;->b()Ldb/i;

    .line 79
    .line 80
    .line 81
    move-result-object v3

    .line 82
    invoke-direct {v2, v3}, Lsb/j;-><init>(Ldb/i;)V

    .line 83
    .line 84
    .line 85
    const/4 v3, 0x0

    .line 86
    new-array v3, v3, [LLb/B;

    .line 87
    .line 88
    invoke-virtual {v0, v1, v2, v3}, LLb/m0;->i(Llb/c;Llb/d;[LLb/B;)Llb/d;

    .line 89
    .line 90
    .line 91
    :cond_1
    const/16 v1, 0x10

    .line 92
    .line 93
    invoke-virtual {v0, v1}, LLb/m0;->r(I)Z

    .line 94
    .line 95
    .line 96
    move-result v1

    .line 97
    if-nez v1, :cond_3

    .line 98
    .line 99
    iget-object v1, p0, LLb/X;->j:Ljava/lang/String;

    .line 100
    .line 101
    const-string v2, "\\pipe\\"

    .line 102
    .line 103
    invoke-virtual {v1, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 104
    .line 105
    .line 106
    move-result v1

    .line 107
    if-eqz v1, :cond_2

    .line 108
    .line 109
    goto :goto_0

    .line 110
    :cond_2
    iget-object v2, p0, LLb/X;->a:LLb/W;

    .line 111
    .line 112
    new-instance v1, Ljava/lang/StringBuilder;

    .line 113
    .line 114
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 115
    .line 116
    .line 117
    const-string v3, "\\pipe"

    .line 118
    .line 119
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 120
    .line 121
    .line 122
    invoke-virtual {p0}, LLb/X;->g()Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v3

    .line 126
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 127
    .line 128
    .line 129
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v3

    .line 133
    iget v4, p0, LLb/X;->d:I

    .line 134
    .line 135
    iget v5, p0, LLb/X;->e:I

    .line 136
    .line 137
    iget v6, p0, LLb/X;->l:I

    .line 138
    .line 139
    const/16 v7, 0x80

    .line 140
    .line 141
    const/4 v8, 0x0

    .line 142
    invoke-virtual/range {v2 .. v8}, LLb/P;->k2(Ljava/lang/String;IIIII)LLb/S;

    .line 143
    .line 144
    .line 145
    move-result-object v1

    .line 146
    iput-object v1, p0, LLb/X;->g:LLb/S;

    .line 147
    .line 148
    goto :goto_1

    .line 149
    :cond_3
    :goto_0
    iget-object v2, p0, LLb/X;->a:LLb/W;

    .line 150
    .line 151
    iget v3, p0, LLb/X;->d:I

    .line 152
    .line 153
    iget v4, p0, LLb/X;->e:I

    .line 154
    .line 155
    iget v5, p0, LLb/X;->l:I

    .line 156
    .line 157
    const/16 v6, 0x80

    .line 158
    .line 159
    const/4 v7, 0x0

    .line 160
    invoke-virtual/range {v2 .. v7}, LLb/P;->j2(IIIII)LLb/S;

    .line 161
    .line 162
    .line 163
    move-result-object v1

    .line 164
    iput-object v1, p0, LLb/X;->g:LLb/S;

    .line 165
    .line 166
    :goto_1
    iget-object v1, p0, LLb/X;->g:LLb/S;

    .line 167
    .line 168
    invoke-virtual {v1}, LLb/S;->c()LLb/S;

    .line 169
    .line 170
    .line 171
    move-result-object v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 172
    :try_start_4
    invoke-virtual {v0}, LLb/m0;->close()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 173
    .line 174
    .line 175
    monitor-exit p0

    .line 176
    return-object v1

    .line 177
    :goto_2
    :try_start_5
    throw v1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 178
    :catchall_2
    move-exception v2

    .line 179
    if-eqz v0, :cond_4

    .line 180
    .line 181
    :try_start_6
    invoke-virtual {v0}, LLb/m0;->close()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 182
    .line 183
    .line 184
    goto :goto_3

    .line 185
    :catchall_3
    move-exception v0

    .line 186
    :try_start_7
    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 187
    .line 188
    .line 189
    :cond_4
    :goto_3
    throw v2

    .line 190
    :cond_5
    sget-object v0, LLb/X;->m:Lorg/slf4j/Logger;

    .line 191
    .line 192
    const-string v1, "Pipe already open"

    .line 193
    .line 194
    invoke-interface {v0, v1}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 195
    .line 196
    .line 197
    iget-object v0, p0, LLb/X;->g:LLb/S;

    .line 198
    .line 199
    invoke-virtual {v0}, LLb/S;->c()LLb/S;

    .line 200
    .line 201
    .line 202
    move-result-object v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 203
    monitor-exit p0

    .line 204
    return-object v0

    .line 205
    :cond_6
    :try_start_8
    new-instance v0, LLb/O;

    .line 206
    .line 207
    const-string v1, "Pipe handle already closed"

    .line 208
    .line 209
    invoke-direct {v0, v1}, LLb/O;-><init>(Ljava/lang/String;)V

    .line 210
    .line 211
    .line 212
    throw v0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 213
    :goto_4
    monitor-exit p0

    .line 214
    throw v0
.end method

.method public declared-synchronized close()V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0}, LLb/X;->isOpen()Z

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    const/4 v1, 0x0

    .line 7
    iput-boolean v1, p0, LLb/X;->f:Z

    .line 8
    .line 9
    iget-object v1, p0, LLb/X;->i:LLb/Z;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    invoke-virtual {v1}, LLb/Z;->close()V

    .line 15
    .line 16
    .line 17
    iput-object v2, p0, LLb/X;->i:LLb/Z;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception v0

    .line 21
    goto :goto_3

    .line 22
    :cond_0
    :goto_0
    iget-object v1, p0, LLb/X;->h:LLb/a0;

    .line 23
    .line 24
    if-eqz v1, :cond_1

    .line 25
    .line 26
    invoke-virtual {v1}, LLb/a0;->close()V

    .line 27
    .line 28
    .line 29
    iput-object v2, p0, LLb/X;->h:LLb/a0;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    .line 31
    :cond_1
    if-eqz v0, :cond_2

    .line 32
    .line 33
    :try_start_1
    iget-object v0, p0, LLb/X;->g:LLb/S;

    .line 34
    .line 35
    invoke-virtual {v0}, LLb/S;->close()V

    .line 36
    .line 37
    .line 38
    goto :goto_1

    .line 39
    :catchall_1
    move-exception v0

    .line 40
    goto :goto_2

    .line 41
    :cond_2
    iget-object v0, p0, LLb/X;->g:LLb/S;

    .line 42
    .line 43
    if-eqz v0, :cond_3

    .line 44
    .line 45
    invoke-virtual {v0}, LLb/S;->release()V

    .line 46
    .line 47
    .line 48
    :cond_3
    :goto_1
    iput-object v2, p0, LLb/X;->g:LLb/S;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 49
    .line 50
    :try_start_2
    iget-object v0, p0, LLb/X;->k:LLb/m0;

    .line 51
    .line 52
    if-eqz v0, :cond_4

    .line 53
    .line 54
    invoke-virtual {v0}, LLb/m0;->release()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 55
    .line 56
    .line 57
    :cond_4
    monitor-exit p0

    .line 58
    return-void

    .line 59
    :goto_2
    :try_start_3
    iget-object v1, p0, LLb/X;->k:LLb/m0;

    .line 60
    .line 61
    if-eqz v1, :cond_5

    .line 62
    .line 63
    invoke-virtual {v1}, LLb/m0;->release()V

    .line 64
    .line 65
    .line 66
    :cond_5
    throw v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 67
    :goto_3
    monitor-exit p0

    .line 68
    throw v0
.end method

.method public e()LLb/m0;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LLb/X;->k:LLb/m0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LLb/X;->a:LLb/W;

    .line 6
    .line 7
    invoke-virtual {v0}, LLb/P;->k()LLb/m0;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, LLb/X;->k:LLb/m0;

    .line 12
    .line 13
    :cond_0
    iget-object v0, p0, LLb/X;->k:LLb/m0;

    .line 14
    .line 15
    invoke-virtual {v0}, LLb/m0;->c()LLb/m0;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    return-object v0
.end method

.method public f()LLb/W;
    .locals 1

    .line 1
    iget-object v0, p0, LLb/X;->a:LLb/W;

    .line 2
    .line 3
    return-object v0
.end method

.method public g()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LLb/X;->j:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public g1([BII[BI)I
    .locals 14
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move-object v1, p0

    .line 2
    move-object v0, p1

    .line 3
    move/from16 v6, p2

    .line 4
    .line 5
    move/from16 v7, p3

    .line 6
    .line 7
    move-object/from16 v8, p4

    .line 8
    .line 9
    invoke-virtual {p0}, LLb/X;->c()LLb/S;

    .line 10
    .line 11
    .line 12
    move-result-object v9

    .line 13
    :try_start_0
    invoke-virtual {v9}, LLb/S;->i()LLb/m0;

    .line 14
    .line 15
    .line 16
    move-result-object v10
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    :try_start_1
    invoke-virtual {v10}, LLb/m0;->o()Z

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    const/4 v11, 0x1

    .line 22
    const/4 v12, 0x0

    .line 23
    if-eqz v2, :cond_0

    .line 24
    .line 25
    new-instance v2, Lzb/a;

    .line 26
    .line 27
    invoke-virtual {v10}, LLb/m0;->b()Ldb/i;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    invoke-virtual {v9}, LLb/S;->g()[B

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    const v5, 0x11c017

    .line 36
    .line 37
    .line 38
    invoke-direct {v2, v3, v5, v4, v8}, Lzb/a;-><init>(Ldb/i;I[B[B)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v2, v11}, Lzb/a;->f1(I)V

    .line 42
    .line 43
    .line 44
    new-instance v3, LNb/a;

    .line 45
    .line 46
    invoke-direct {v3, p1, v6, v7}, LNb/a;-><init>([BII)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v2, v3}, Lzb/a;->g1(Ldb/p;)V

    .line 50
    .line 51
    .line 52
    move/from16 v0, p5

    .line 53
    .line 54
    invoke-virtual {v2, v0}, Lzb/a;->i1(I)V

    .line 55
    .line 56
    .line 57
    new-array v0, v11, [LLb/B;

    .line 58
    .line 59
    sget-object v3, LLb/B;->c:LLb/B;

    .line 60
    .line 61
    aput-object v3, v0, v12

    .line 62
    .line 63
    invoke-virtual {v10, v2, v0}, LLb/m0;->d1(Llb/f;[LLb/B;)Llb/d;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    check-cast v0, Lzb/b;

    .line 68
    .line 69
    invoke-virtual {v0}, Lzb/b;->j1()I

    .line 70
    .line 71
    .line 72
    move-result v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 73
    :try_start_2
    invoke-virtual {v10}, LLb/m0;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 74
    .line 75
    .line 76
    invoke-virtual {v9}, LLb/S;->close()V

    .line 77
    .line 78
    .line 79
    return v0

    .line 80
    :catchall_0
    move-exception v0

    .line 81
    move-object v2, v0

    .line 82
    goto/16 :goto_2

    .line 83
    .line 84
    :catchall_1
    move-exception v0

    .line 85
    move-object v2, v0

    .line 86
    goto/16 :goto_0

    .line 87
    .line 88
    :cond_0
    :try_start_3
    iget-boolean v2, v1, LLb/X;->b:Z

    .line 89
    .line 90
    if-eqz v2, :cond_2

    .line 91
    .line 92
    new-instance v13, Lsb/g;

    .line 93
    .line 94
    invoke-virtual {v10}, LLb/m0;->b()Ldb/i;

    .line 95
    .line 96
    .line 97
    move-result-object v3

    .line 98
    invoke-virtual {v9}, LLb/S;->f()I

    .line 99
    .line 100
    .line 101
    move-result v4

    .line 102
    move-object v2, v13

    .line 103
    move-object v5, p1

    .line 104
    move/from16 v6, p2

    .line 105
    .line 106
    move/from16 v7, p3

    .line 107
    .line 108
    invoke-direct/range {v2 .. v7}, Lsb/g;-><init>(Ldb/i;I[BII)V

    .line 109
    .line 110
    .line 111
    new-instance v0, Lsb/h;

    .line 112
    .line 113
    invoke-virtual {v10}, LLb/m0;->b()Ldb/i;

    .line 114
    .line 115
    .line 116
    move-result-object v2

    .line 117
    invoke-direct {v0, v2, v8}, Lsb/h;-><init>(Ldb/i;[B)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {p0}, LLb/X;->n()I

    .line 121
    .line 122
    .line 123
    move-result v2

    .line 124
    const/16 v3, 0x600

    .line 125
    .line 126
    and-int/2addr v2, v3

    .line 127
    if-ne v2, v3, :cond_1

    .line 128
    .line 129
    const/16 v2, 0x400

    .line 130
    .line 131
    invoke-virtual {v13, v2}, Lsb/a;->j1(I)V

    .line 132
    .line 133
    .line 134
    :cond_1
    new-array v2, v11, [LLb/B;

    .line 135
    .line 136
    sget-object v3, LLb/B;->c:LLb/B;

    .line 137
    .line 138
    aput-object v3, v2, v12

    .line 139
    .line 140
    invoke-virtual {v10, v13, v0, v2}, LLb/m0;->i(Llb/c;Llb/d;[LLb/B;)Llb/d;

    .line 141
    .line 142
    .line 143
    invoke-virtual {v0}, Lsb/h;->r1()I

    .line 144
    .line 145
    .line 146
    move-result v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 147
    :try_start_4
    invoke-virtual {v10}, LLb/m0;->close()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 148
    .line 149
    .line 150
    invoke-virtual {v9}, LLb/S;->close()V

    .line 151
    .line 152
    .line 153
    return v0

    .line 154
    :cond_2
    :try_start_5
    iget-boolean v2, v1, LLb/X;->c:Z

    .line 155
    .line 156
    if-eqz v2, :cond_3

    .line 157
    .line 158
    new-instance v2, Lsb/i;

    .line 159
    .line 160
    invoke-virtual {v10}, LLb/m0;->b()Ldb/i;

    .line 161
    .line 162
    .line 163
    move-result-object v3

    .line 164
    iget-object v4, v1, LLb/X;->j:Ljava/lang/String;

    .line 165
    .line 166
    invoke-direct {v2, v3, v4}, Lsb/i;-><init>(Ldb/i;Ljava/lang/String;)V

    .line 167
    .line 168
    .line 169
    new-instance v3, Lsb/j;

    .line 170
    .line 171
    invoke-virtual {v10}, LLb/m0;->b()Ldb/i;

    .line 172
    .line 173
    .line 174
    move-result-object v4

    .line 175
    invoke-direct {v3, v4}, Lsb/j;-><init>(Ldb/i;)V

    .line 176
    .line 177
    .line 178
    new-array v4, v12, [LLb/B;

    .line 179
    .line 180
    invoke-virtual {v10, v2, v3, v4}, LLb/m0;->i(Llb/c;Llb/d;[LLb/B;)Llb/d;

    .line 181
    .line 182
    .line 183
    new-instance v11, Lsb/d;

    .line 184
    .line 185
    invoke-virtual {v10}, LLb/m0;->b()Ldb/i;

    .line 186
    .line 187
    .line 188
    move-result-object v2

    .line 189
    invoke-direct {v11, v2, v8}, Lsb/d;-><init>(Ldb/i;[B)V

    .line 190
    .line 191
    .line 192
    new-instance v8, Lsb/c;

    .line 193
    .line 194
    invoke-virtual {v10}, LLb/m0;->b()Ldb/i;

    .line 195
    .line 196
    .line 197
    move-result-object v3

    .line 198
    iget-object v4, v1, LLb/X;->j:Ljava/lang/String;

    .line 199
    .line 200
    move-object v2, v8

    .line 201
    move-object v5, p1

    .line 202
    move/from16 v6, p2

    .line 203
    .line 204
    move/from16 v7, p3

    .line 205
    .line 206
    invoke-direct/range {v2 .. v7}, Lsb/c;-><init>(Ldb/i;Ljava/lang/String;[BII)V

    .line 207
    .line 208
    .line 209
    new-array v0, v12, [LLb/B;

    .line 210
    .line 211
    invoke-virtual {v10, v8, v11, v0}, LLb/m0;->i(Llb/c;Llb/d;[LLb/B;)Llb/d;

    .line 212
    .line 213
    .line 214
    invoke-virtual {v11}, Lsb/d;->r1()I

    .line 215
    .line 216
    .line 217
    move-result v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 218
    :try_start_6
    invoke-virtual {v10}, LLb/m0;->close()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 219
    .line 220
    .line 221
    invoke-virtual {v9}, LLb/S;->close()V

    .line 222
    .line 223
    .line 224
    return v0

    .line 225
    :cond_3
    :try_start_7
    invoke-virtual {p0}, LLb/X;->getOutput()LLb/a0;

    .line 226
    .line 227
    .line 228
    move-result-object v2

    .line 229
    invoke-virtual {p0}, LLb/X;->getInput()LLb/Z;

    .line 230
    .line 231
    .line 232
    move-result-object v3

    .line 233
    invoke-virtual {v2, p1, v6, v7}, LLb/U;->write([BII)V

    .line 234
    .line 235
    .line 236
    invoke-virtual {v3, v8}, LLb/T;->read([B)I

    .line 237
    .line 238
    .line 239
    move-result v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    .line 240
    :try_start_8
    invoke-virtual {v10}, LLb/m0;->close()V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 241
    .line 242
    .line 243
    invoke-virtual {v9}, LLb/S;->close()V

    .line 244
    .line 245
    .line 246
    return v0

    .line 247
    :goto_0
    :try_start_9
    throw v2
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_2

    .line 248
    :catchall_2
    move-exception v0

    .line 249
    move-object v3, v0

    .line 250
    if-eqz v10, :cond_4

    .line 251
    .line 252
    :try_start_a
    invoke-virtual {v10}, LLb/m0;->close()V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_3

    .line 253
    .line 254
    .line 255
    goto :goto_1

    .line 256
    :catchall_3
    move-exception v0

    .line 257
    move-object v4, v0

    .line 258
    :try_start_b
    invoke-virtual {v2, v4}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 259
    .line 260
    .line 261
    :cond_4
    :goto_1
    throw v3
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_0

    .line 262
    :goto_2
    :try_start_c
    throw v2
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_4

    .line 263
    :catchall_4
    move-exception v0

    .line 264
    move-object v3, v0

    .line 265
    if-eqz v9, :cond_5

    .line 266
    .line 267
    :try_start_d
    invoke-virtual {v9}, LLb/S;->close()V
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_5

    .line 268
    .line 269
    .line 270
    goto :goto_3

    .line 271
    :catchall_5
    move-exception v0

    .line 272
    move-object v4, v0

    .line 273
    invoke-virtual {v2, v4}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 274
    .line 275
    .line 276
    :cond_5
    :goto_3
    throw v3
.end method

.method public getInput()LLb/Z;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 2
    iget-boolean v0, p0, LLb/X;->f:Z

    if-eqz v0, :cond_3

    .line 3
    iget-object v0, p0, LLb/X;->i:LLb/Z;

    if-eqz v0, :cond_0

    return-object v0

    .line 4
    :cond_0
    invoke-virtual {p0}, LLb/X;->e()LLb/m0;

    move-result-object v0

    .line 5
    :try_start_0
    new-instance v1, LLb/Z;

    invoke-direct {v1, p0, v0}, LLb/Z;-><init>(LLb/X;LLb/m0;)V

    iput-object v1, p0, LLb/X;->i:LLb/Z;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v0, :cond_1

    .line 6
    invoke-virtual {v0}, LLb/m0;->close()V

    .line 7
    :cond_1
    iget-object v0, p0, LLb/X;->i:LLb/Z;

    return-object v0

    :catchall_0
    move-exception v1

    .line 8
    :try_start_1
    throw v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :catchall_1
    move-exception v2

    if-eqz v0, :cond_2

    .line 9
    :try_start_2
    invoke-virtual {v0}, LLb/m0;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    goto :goto_0

    :catchall_2
    move-exception v0

    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :cond_2
    :goto_0
    throw v2

    .line 10
    :cond_3
    new-instance v0, LLb/O;

    const-string v1, "Already closed"

    invoke-direct {v0, v1}, LLb/O;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public bridge synthetic getInput()Ljava/io/InputStream;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LLb/X;->getInput()LLb/Z;

    move-result-object v0

    return-object v0
.end method

.method public getOutput()LLb/a0;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 2
    iget-boolean v0, p0, LLb/X;->f:Z

    if-eqz v0, :cond_3

    .line 3
    iget-object v0, p0, LLb/X;->h:LLb/a0;

    if-eqz v0, :cond_0

    return-object v0

    .line 4
    :cond_0
    invoke-virtual {p0}, LLb/X;->e()LLb/m0;

    move-result-object v0

    .line 5
    :try_start_0
    new-instance v1, LLb/a0;

    invoke-direct {v1, p0, v0}, LLb/a0;-><init>(LLb/X;LLb/m0;)V

    iput-object v1, p0, LLb/X;->h:LLb/a0;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v0, :cond_1

    .line 6
    invoke-virtual {v0}, LLb/m0;->close()V

    .line 7
    :cond_1
    iget-object v0, p0, LLb/X;->h:LLb/a0;

    return-object v0

    :catchall_0
    move-exception v1

    .line 8
    :try_start_1
    throw v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :catchall_1
    move-exception v2

    if-eqz v0, :cond_2

    .line 9
    :try_start_2
    invoke-virtual {v0}, LLb/m0;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    goto :goto_0

    :catchall_2
    move-exception v0

    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :cond_2
    :goto_0
    throw v2

    .line 10
    :cond_3
    new-instance v0, LLb/O;

    const-string v1, "Already closed"

    invoke-direct {v0, v1}, LLb/O;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public bridge synthetic getOutput()Ljava/io/OutputStream;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LLb/X;->getOutput()LLb/a0;

    move-result-object v0

    return-object v0
.end method

.method public isOpen()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LLb/X;->f:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LLb/X;->g:LLb/S;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, LLb/S;->m1()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    :goto_0
    return v0
.end method

.method public isStale()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LLb/X;->f:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, LLb/X;->g:LLb/S;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, LLb/S;->m1()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    goto :goto_1

    .line 18
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 19
    :goto_1
    return v0
.end method

.method public n()I
    .locals 1

    .line 1
    iget-object v0, p0, LLb/X;->a:LLb/W;

    .line 2
    .line 3
    invoke-virtual {v0}, LLb/W;->n()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public bridge synthetic n0()Ldb/B;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LLb/X;->c()LLb/S;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public t()[B
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LLb/X;->e()LLb/m0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    :try_start_0
    invoke-virtual {v0}, LLb/m0;->e()LLb/f0;

    .line 6
    .line 7
    .line 8
    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    :try_start_1
    invoke-virtual {v1}, LLb/f0;->t()[B

    .line 10
    .line 11
    .line 12
    move-result-object v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 13
    :try_start_2
    invoke-virtual {v1}, LLb/f0;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0}, LLb/m0;->close()V

    .line 17
    .line 18
    .line 19
    return-object v2

    .line 20
    :catchall_0
    move-exception v1

    .line 21
    goto :goto_1

    .line 22
    :catchall_1
    move-exception v2

    .line 23
    :try_start_3
    throw v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 24
    :catchall_2
    move-exception v3

    .line 25
    if-eqz v1, :cond_0

    .line 26
    .line 27
    :try_start_4
    invoke-virtual {v1}, LLb/f0;->close()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :catchall_3
    move-exception v1

    .line 32
    :try_start_5
    invoke-virtual {v2, v1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 33
    .line 34
    .line 35
    :cond_0
    :goto_0
    throw v3
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 36
    :goto_1
    :try_start_6
    throw v1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    .line 37
    :catchall_4
    move-exception v2

    .line 38
    if-eqz v0, :cond_1

    .line 39
    .line 40
    :try_start_7
    invoke-virtual {v0}, LLb/m0;->close()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_5

    .line 41
    .line 42
    .line 43
    goto :goto_2

    .line 44
    :catchall_5
    move-exception v0

    .line 45
    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 46
    .line 47
    .line 48
    :cond_1
    :goto_2
    throw v2
.end method

.method public y([BII)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LLb/X;->getOutput()LLb/a0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-virtual {v0, p1, p2, p3, v1}, LLb/U;->i([BIII)V

    .line 7
    .line 8
    .line 9
    return-void
.end method
