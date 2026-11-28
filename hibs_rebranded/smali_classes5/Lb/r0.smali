.class public LLb/r0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ldb/M;


# static fields
.field public static final d:Lorg/slf4j/Logger;


# instance fields
.field public final a:LLb/S;

.field public final b:I

.field public final c:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, LLb/r0;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/slf4j/LoggerFactory;->getLogger(Ljava/lang/Class;)Lorg/slf4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, LLb/r0;->d:Lorg/slf4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(LLb/S;IZ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LLb/r0;->a:LLb/S;

    .line 5
    .line 6
    iput p2, p0, LLb/r0;->b:I

    .line 7
    .line 8
    iput-boolean p3, p0, LLb/r0;->c:Z

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public G0()Ljava/util/List;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ldb/q;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LLb/r0;->a:LLb/S;

    .line 2
    .line 3
    invoke-virtual {v0}, LLb/S;->m1()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_9

    .line 8
    .line 9
    iget-object v0, p0, LLb/r0;->a:LLb/S;

    .line 10
    .line 11
    invoke-virtual {v0}, LLb/S;->i()LLb/m0;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :try_start_0
    invoke-virtual {v0}, LLb/m0;->o()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    const/4 v2, 0x0

    .line 20
    const/4 v3, 0x1

    .line 21
    const/4 v4, 0x0

    .line 22
    if-eqz v1, :cond_0

    .line 23
    .line 24
    new-instance v1, LCb/a;

    .line 25
    .line 26
    invoke-virtual {v0}, LLb/m0;->b()Ldb/i;

    .line 27
    .line 28
    .line 29
    move-result-object v5

    .line 30
    iget-object v6, p0, LLb/r0;->a:LLb/S;

    .line 31
    .line 32
    invoke-virtual {v6}, LLb/S;->g()[B

    .line 33
    .line 34
    .line 35
    move-result-object v6

    .line 36
    invoke-direct {v1, v5, v6}, LCb/a;-><init>(Ldb/i;[B)V

    .line 37
    .line 38
    .line 39
    iget v5, p0, LLb/r0;->b:I

    .line 40
    .line 41
    invoke-virtual {v1, v5}, LCb/a;->f1(I)V

    .line 42
    .line 43
    .line 44
    iget-boolean v5, p0, LLb/r0;->c:Z

    .line 45
    .line 46
    invoke-virtual {v1, v5}, LCb/a;->g1(I)V

    .line 47
    .line 48
    .line 49
    move-object v5, v4

    .line 50
    goto :goto_0

    .line 51
    :catchall_0
    move-exception v1

    .line 52
    goto/16 :goto_1

    .line 53
    .line 54
    :cond_0
    const/16 v1, 0x10

    .line 55
    .line 56
    invoke-virtual {v0, v1}, LLb/m0;->r(I)Z

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    if-eqz v1, :cond_7

    .line 61
    .line 62
    new-instance v1, Ltb/b;

    .line 63
    .line 64
    invoke-virtual {v0}, LLb/m0;->b()Ldb/i;

    .line 65
    .line 66
    .line 67
    move-result-object v5

    .line 68
    iget-object v6, p0, LLb/r0;->a:LLb/S;

    .line 69
    .line 70
    invoke-virtual {v6}, LLb/S;->f()I

    .line 71
    .line 72
    .line 73
    move-result v6

    .line 74
    iget v7, p0, LLb/r0;->b:I

    .line 75
    .line 76
    iget-boolean v8, p0, LLb/r0;->c:Z

    .line 77
    .line 78
    invoke-direct {v1, v5, v6, v7, v8}, Ltb/b;-><init>(Ldb/i;IIZ)V

    .line 79
    .line 80
    .line 81
    new-instance v5, Ltb/c;

    .line 82
    .line 83
    invoke-virtual {v0}, LLb/m0;->b()Ldb/i;

    .line 84
    .line 85
    .line 86
    move-result-object v6

    .line 87
    invoke-direct {v5, v6}, Ltb/c;-><init>(Ldb/i;)V

    .line 88
    .line 89
    .line 90
    :goto_0
    sget-object v6, LLb/r0;->d:Lorg/slf4j/Logger;

    .line 91
    .line 92
    invoke-interface {v6}, Lorg/slf4j/Logger;->isTraceEnabled()Z

    .line 93
    .line 94
    .line 95
    move-result v7

    .line 96
    if-eqz v7, :cond_1

    .line 97
    .line 98
    new-instance v7, Ljava/lang/StringBuilder;

    .line 99
    .line 100
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 101
    .line 102
    .line 103
    const-string v8, "Sending NtTransNotifyChange for "

    .line 104
    .line 105
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    iget-object v8, p0, LLb/r0;->a:LLb/S;

    .line 109
    .line 110
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v7

    .line 117
    invoke-interface {v6, v7}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 118
    .line 119
    .line 120
    :cond_1
    const/4 v7, 0x2

    .line 121
    :try_start_1
    new-array v7, v7, [LLb/B;

    .line 122
    .line 123
    sget-object v8, LLb/B;->b:LLb/B;

    .line 124
    .line 125
    aput-object v8, v7, v2

    .line 126
    .line 127
    sget-object v2, LLb/B;->c:LLb/B;

    .line 128
    .line 129
    aput-object v2, v7, v3

    .line 130
    .line 131
    invoke-virtual {v0, v1, v5, v7}, LLb/m0;->i(Llb/c;Llb/d;[LLb/B;)Llb/d;

    .line 132
    .line 133
    .line 134
    move-result-object v1

    .line 135
    check-cast v1, Llb/e;
    :try_end_1
    .catch LLb/O; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 136
    .line 137
    :try_start_2
    invoke-interface {v6}, Lorg/slf4j/Logger;->isTraceEnabled()Z

    .line 138
    .line 139
    .line 140
    move-result v2

    .line 141
    if-eqz v2, :cond_2

    .line 142
    .line 143
    new-instance v2, Ljava/lang/StringBuilder;

    .line 144
    .line 145
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 146
    .line 147
    .line 148
    const-string v3, "Returned from NtTransNotifyChange "

    .line 149
    .line 150
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 151
    .line 152
    .line 153
    invoke-interface {v1}, LOb/e;->U()I

    .line 154
    .line 155
    .line 156
    move-result v3

    .line 157
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 158
    .line 159
    .line 160
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v2

    .line 164
    invoke-interface {v6, v2}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 165
    .line 166
    .line 167
    :cond_2
    invoke-interface {v1}, LOb/e;->n0()Z

    .line 168
    .line 169
    .line 170
    move-result v2

    .line 171
    if-eqz v2, :cond_5

    .line 172
    .line 173
    invoke-interface {v1}, LOb/e;->U()I

    .line 174
    .line 175
    .line 176
    move-result v2

    .line 177
    const/16 v3, 0x10b

    .line 178
    .line 179
    if-ne v2, v3, :cond_3

    .line 180
    .line 181
    iget-object v2, p0, LLb/r0;->a:LLb/S;

    .line 182
    .line 183
    invoke-virtual {v2}, LLb/S;->j()V

    .line 184
    .line 185
    .line 186
    :cond_3
    invoke-interface {v1}, LOb/e;->U()I

    .line 187
    .line 188
    .line 189
    move-result v2

    .line 190
    const/16 v3, 0x10c

    .line 191
    .line 192
    if-ne v2, v3, :cond_4

    .line 193
    .line 194
    invoke-interface {v1}, Llb/e;->M()Ljava/util/List;

    .line 195
    .line 196
    .line 197
    move-result-object v2

    .line 198
    invoke-interface {v2}, Ljava/util/List;->clear()V

    .line 199
    .line 200
    .line 201
    :cond_4
    invoke-interface {v1}, Llb/e;->M()Ljava/util/List;

    .line 202
    .line 203
    .line 204
    move-result-object v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 205
    invoke-virtual {v0}, LLb/m0;->close()V

    .line 206
    .line 207
    .line 208
    return-object v1

    .line 209
    :cond_5
    :try_start_3
    new-instance v1, Ldb/e;

    .line 210
    .line 211
    const-string v2, "Did not receive response"

    .line 212
    .line 213
    invoke-direct {v1, v2}, Ldb/e;-><init>(Ljava/lang/String;)V

    .line 214
    .line 215
    .line 216
    throw v1

    .line 217
    :catch_0
    move-exception v1

    .line 218
    invoke-virtual {v1}, LLb/O;->c()I

    .line 219
    .line 220
    .line 221
    move-result v2

    .line 222
    const v3, -0x3ffffee0    # -2.0000687f

    .line 223
    .line 224
    .line 225
    if-ne v2, v3, :cond_6

    .line 226
    .line 227
    sget-object v2, LLb/r0;->d:Lorg/slf4j/Logger;

    .line 228
    .line 229
    const-string v3, "Request was cancelled"

    .line 230
    .line 231
    invoke-interface {v2, v3, v1}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 232
    .line 233
    .line 234
    invoke-virtual {v0}, LLb/m0;->close()V

    .line 235
    .line 236
    .line 237
    return-object v4

    .line 238
    :cond_6
    :try_start_4
    throw v1

    .line 239
    :cond_7
    new-instance v1, LLb/q0;

    .line 240
    .line 241
    const-string v2, "Not supported without CAP_NT_SMBS"

    .line 242
    .line 243
    invoke-direct {v1, v2}, LLb/q0;-><init>(Ljava/lang/String;)V

    .line 244
    .line 245
    .line 246
    throw v1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 247
    :goto_1
    :try_start_5
    throw v1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 248
    :catchall_1
    move-exception v2

    .line 249
    if-eqz v0, :cond_8

    .line 250
    .line 251
    :try_start_6
    invoke-virtual {v0}, LLb/m0;->close()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 252
    .line 253
    .line 254
    goto :goto_2

    .line 255
    :catchall_2
    move-exception v0

    .line 256
    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 257
    .line 258
    .line 259
    :cond_8
    :goto_2
    throw v2

    .line 260
    :cond_9
    new-instance v0, LLb/O;

    .line 261
    .line 262
    const-string v1, "Watch was broken by tree disconnect"

    .line 263
    .line 264
    invoke-direct {v0, v1}, LLb/O;-><init>(Ljava/lang/String;)V

    .line 265
    .line 266
    .line 267
    throw v0
.end method

.method public bridge synthetic call()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LLb/r0;->call()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public call()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ldb/q;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 2
    invoke-virtual {p0}, LLb/r0;->G0()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public close()V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LLb/r0;->a:LLb/S;

    .line 2
    .line 3
    invoke-virtual {v0}, LLb/S;->m1()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LLb/r0;->a:LLb/S;

    .line 10
    .line 11
    const-wide/16 v1, 0x0

    .line 12
    .line 13
    invoke-virtual {v0, v1, v2}, LLb/S;->O1(J)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method
