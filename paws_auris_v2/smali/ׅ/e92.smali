.class public final Lׅ/e92;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/c92;


# static fields
.field public static final О:Lׅ/vv0;


# instance fields
.field public A:Ljava/nio/channels/SelectionKey;

.field public final B:Ljava/util/concurrent/LinkedBlockingQueue;

.field public H:Ljava/lang/Integer;

.field public K:Ljava/nio/ByteBuffer;

.field public P:J

.field public X:Z

.field public p:Lׅ/l31;

.field public volatile x:I

.field public final y:Ljava/util/List;

.field public final А:Lׅ/j92;

.field public final В:Ljava/util/concurrent/LinkedBlockingQueue;

.field public final К:I

.field public Н:Ljava/lang/String;

.field public Р:Ljava/lang/Boolean;

.field public Х:Lׅ/i92;

.field public final р:Ljava/lang/Object;

.field public у:Lׅ/mv;

.field public х:Ljava/nio/channels/SocketChannel;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget v0, Lׅ/an0;->В:I

    .line 2
    .line 3
    const-class v0, Lׅ/e92;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, Lׅ/an0;->B(Ljava/lang/String;)Lׅ/vv0;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    sput-object v0, Lׅ/e92;->О:Lׅ/vv0;

    .line 14
    .line 15
    return-void
.end method

.method public constructor <init>(Lׅ/j92;Ljava/util/List;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lׅ/e92;->X:Z

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    iput v1, p0, Lׅ/e92;->x:I

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    iput-object v1, p0, Lׅ/e92;->у:Lׅ/mv;

    .line 12
    .line 13
    invoke-static {v0}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Lׅ/e92;->K:Ljava/nio/ByteBuffer;

    .line 18
    .line 19
    iput-object v1, p0, Lׅ/e92;->Н:Ljava/lang/String;

    .line 20
    .line 21
    iput-object v1, p0, Lׅ/e92;->H:Ljava/lang/Integer;

    .line 22
    .line 23
    iput-object v1, p0, Lׅ/e92;->Р:Ljava/lang/Boolean;

    .line 24
    .line 25
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 26
    .line 27
    .line 28
    move-result-wide v0

    .line 29
    iput-wide v0, p0, Lׅ/e92;->P:J

    .line 30
    .line 31
    new-instance v0, Ljava/lang/Object;

    .line 32
    .line 33
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 34
    .line 35
    .line 36
    iput-object v0, p0, Lׅ/e92;->р:Ljava/lang/Object;

    .line 37
    .line 38
    iget v0, p0, Lׅ/e92;->К:I

    .line 39
    .line 40
    const/4 v1, 0x2

    .line 41
    if-eq v0, v1, :cond_2

    .line 42
    .line 43
    new-instance v0, Ljava/util/concurrent/LinkedBlockingQueue;

    .line 44
    .line 45
    invoke-direct {v0}, Ljava/util/concurrent/LinkedBlockingQueue;-><init>()V

    .line 46
    .line 47
    .line 48
    iput-object v0, p0, Lׅ/e92;->В:Ljava/util/concurrent/LinkedBlockingQueue;

    .line 49
    .line 50
    new-instance v0, Ljava/util/concurrent/LinkedBlockingQueue;

    .line 51
    .line 52
    invoke-direct {v0}, Ljava/util/concurrent/LinkedBlockingQueue;-><init>()V

    .line 53
    .line 54
    .line 55
    iput-object v0, p0, Lׅ/e92;->B:Ljava/util/concurrent/LinkedBlockingQueue;

    .line 56
    .line 57
    iput-object p1, p0, Lׅ/e92;->А:Lׅ/j92;

    .line 58
    .line 59
    iput v1, p0, Lׅ/e92;->К:I

    .line 60
    .line 61
    if-eqz p2, :cond_1

    .line 62
    .line 63
    invoke-interface {p2}, Ljava/util/List;->isEmpty()Z

    .line 64
    .line 65
    .line 66
    move-result p1

    .line 67
    if-eqz p1, :cond_0

    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_0
    iput-object p2, p0, Lׅ/e92;->y:Ljava/util/List;

    .line 71
    .line 72
    return-void

    .line 73
    :cond_1
    :goto_0
    new-instance p1, Ljava/util/ArrayList;

    .line 74
    .line 75
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 76
    .line 77
    .line 78
    iput-object p1, p0, Lׅ/e92;->y:Ljava/util/List;

    .line 79
    .line 80
    new-instance p2, Lׅ/mv;

    .line 81
    .line 82
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 83
    .line 84
    new-instance v1, Lׅ/i81;

    .line 85
    .line 86
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 87
    .line 88
    .line 89
    invoke-static {v1}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    const v2, 0x7fffffff

    .line 94
    .line 95
    .line 96
    invoke-direct {p2, v0, v1, v2}, Lׅ/mv;-><init>(Ljava/util/List;Ljava/util/List;I)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {p1, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    return-void

    .line 103
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 104
    .line 105
    const-string p2, "parameters must not be null"

    .line 106
    .line 107
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    throw p1
.end method

.method public static x(I)Ljava/nio/ByteBuffer;
    .locals 2

    .line 1
    const/16 v0, 0x194

    .line 2
    .line 3
    if-eq p0, v0, :cond_0

    .line 4
    .line 5
    const-string p0, "500 Internal Server Error"

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const-string p0, "404 WebSocket Upgrade Failure"

    .line 9
    .line 10
    :goto_0
    const-string v0, "HTTP/1.1 "

    .line 11
    .line 12
    const-string v1, "\r\nContent-Type: text/html\nServer: TooTallNate Java-WebSocket\r\nContent-Length: "

    .line 13
    .line 14
    invoke-static {v0, p0, v1}, Lׅ/hw1;->С(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    add-int/lit8 v1, v1, 0x30

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    const-string v1, "\r\n\r\n<html><head></head><body><h1>"

    .line 28
    .line 29
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    const-string p0, "</h1></body></html>"

    .line 36
    .line 37
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    sget-object v0, Lׅ/rk;->В:Ljava/nio/charset/CodingErrorAction;

    .line 45
    .line 46
    :try_start_0
    const-string v0, "ASCII"

    .line 47
    .line 48
    invoke-virtual {p0, v0}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    .line 49
    .line 50
    .line 51
    move-result-object p0
    :try_end_0
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_0 .. :try_end_0} :catch_0

    .line 52
    invoke-static {p0}, Ljava/nio/ByteBuffer;->wrap([B)Ljava/nio/ByteBuffer;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    return-object p0

    .line 57
    :catch_0
    new-instance p0, Lׅ/zm;

    .line 58
    .line 59
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 60
    .line 61
    .line 62
    throw p0
.end method


# virtual methods
.method public final A(Ljava/nio/ByteBuffer;)V
    .locals 13

    .line 1
    sget-object v0, Lׅ/e92;->О:Lׅ/vv0;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/nio/Buffer;->remaining()I

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Ljava/nio/Buffer;->remaining()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    const/16 v2, 0x3e8

    .line 11
    .line 12
    if-le v1, v2, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    new-instance v1, Ljava/lang/String;

    .line 16
    .line 17
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->array()[B

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-virtual {p1}, Ljava/nio/Buffer;->position()I

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    invoke-virtual {p1}, Ljava/nio/Buffer;->remaining()I

    .line 26
    .line 27
    .line 28
    move-result v4

    .line 29
    invoke-direct {v1, v2, v3, v4}, Ljava/lang/String;-><init>([BII)V

    .line 30
    .line 31
    .line 32
    :goto_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    .line 34
    .line 35
    iget v1, p0, Lׅ/e92;->x:I

    .line 36
    .line 37
    const/4 v2, 0x2

    .line 38
    const/4 v3, 0x1

    .line 39
    if-eq v1, v3, :cond_1

    .line 40
    .line 41
    iget v0, p0, Lׅ/e92;->x:I

    .line 42
    .line 43
    if-ne v0, v2, :cond_11

    .line 44
    .line 45
    invoke-virtual {p0, p1}, Lׅ/e92;->х(Ljava/nio/ByteBuffer;)V

    .line 46
    .line 47
    .line 48
    return-void

    .line 49
    :cond_1
    iget v1, p0, Lׅ/e92;->К:I

    .line 50
    .line 51
    iget-object v4, p0, Lׅ/e92;->А:Lׅ/j92;

    .line 52
    .line 53
    const-string v5, "draft "

    .line 54
    .line 55
    iget-object v6, p0, Lׅ/e92;->K:Ljava/nio/ByteBuffer;

    .line 56
    .line 57
    invoke-virtual {v6}, Ljava/nio/Buffer;->capacity()I

    .line 58
    .line 59
    .line 60
    move-result v6

    .line 61
    if-nez v6, :cond_2

    .line 62
    .line 63
    move-object v6, p1

    .line 64
    goto :goto_1

    .line 65
    :cond_2
    iget-object v6, p0, Lׅ/e92;->K:Ljava/nio/ByteBuffer;

    .line 66
    .line 67
    invoke-virtual {v6}, Ljava/nio/Buffer;->remaining()I

    .line 68
    .line 69
    .line 70
    move-result v6

    .line 71
    invoke-virtual {p1}, Ljava/nio/Buffer;->remaining()I

    .line 72
    .line 73
    .line 74
    move-result v7

    .line 75
    if-ge v6, v7, :cond_3

    .line 76
    .line 77
    iget-object v6, p0, Lׅ/e92;->K:Ljava/nio/ByteBuffer;

    .line 78
    .line 79
    invoke-virtual {v6}, Ljava/nio/Buffer;->capacity()I

    .line 80
    .line 81
    .line 82
    move-result v6

    .line 83
    invoke-virtual {p1}, Ljava/nio/Buffer;->remaining()I

    .line 84
    .line 85
    .line 86
    move-result v7

    .line 87
    add-int/2addr v7, v6

    .line 88
    invoke-static {v7}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    .line 89
    .line 90
    .line 91
    move-result-object v6

    .line 92
    iget-object v7, p0, Lׅ/e92;->K:Ljava/nio/ByteBuffer;

    .line 93
    .line 94
    invoke-virtual {v7}, Ljava/nio/ByteBuffer;->flip()Ljava/nio/Buffer;

    .line 95
    .line 96
    .line 97
    iget-object v7, p0, Lׅ/e92;->K:Ljava/nio/ByteBuffer;

    .line 98
    .line 99
    invoke-virtual {v6, v7}, Ljava/nio/ByteBuffer;->put(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;

    .line 100
    .line 101
    .line 102
    iput-object v6, p0, Lׅ/e92;->K:Ljava/nio/ByteBuffer;

    .line 103
    .line 104
    :cond_3
    iget-object v6, p0, Lׅ/e92;->K:Ljava/nio/ByteBuffer;

    .line 105
    .line 106
    invoke-virtual {v6, p1}, Ljava/nio/ByteBuffer;->put(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;

    .line 107
    .line 108
    .line 109
    iget-object v6, p0, Lׅ/e92;->K:Ljava/nio/ByteBuffer;

    .line 110
    .line 111
    invoke-virtual {v6}, Ljava/nio/ByteBuffer;->flip()Ljava/nio/Buffer;

    .line 112
    .line 113
    .line 114
    iget-object v6, p0, Lׅ/e92;->K:Ljava/nio/ByteBuffer;

    .line 115
    .line 116
    :goto_1
    invoke-virtual {v6}, Ljava/nio/ByteBuffer;->mark()Ljava/nio/Buffer;

    .line 117
    .line 118
    .line 119
    const/4 v7, 0x0

    .line 120
    const-string v8, "wrong http function"

    .line 121
    .line 122
    const/16 v9, 0x3ea

    .line 123
    .line 124
    if-ne v1, v2, :cond_d

    .line 125
    .line 126
    :try_start_0
    iget-object v2, p0, Lׅ/e92;->у:Lׅ/mv;

    .line 127
    .line 128
    if-nez v2, :cond_7

    .line 129
    .line 130
    iget-object v2, p0, Lׅ/e92;->y:Ljava/util/List;

    .line 131
    .line 132
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 133
    .line 134
    .line 135
    move-result-object v2

    .line 136
    :catch_0
    :cond_4
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 137
    .line 138
    .line 139
    move-result v5

    .line 140
    if-eqz v5, :cond_6

    .line 141
    .line 142
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    move-result-object v5

    .line 146
    check-cast v5, Lׅ/lv;

    .line 147
    .line 148
    invoke-virtual {v5}, Lׅ/lv;->В()Lׅ/mv;

    .line 149
    .line 150
    .line 151
    move-result-object v5
    :try_end_0
    .catch Lׅ/sg0; {:try_start_0 .. :try_end_0} :catch_4
    .catch Lׅ/ye0; {:try_start_0 .. :try_end_0} :catch_1

    .line 152
    :try_start_1
    iput v1, v5, Lׅ/lv;->В:I

    .line 153
    .line 154
    invoke-virtual {v6}, Ljava/nio/ByteBuffer;->reset()Ljava/nio/Buffer;

    .line 155
    .line 156
    .line 157
    invoke-virtual {v5, v6}, Lׅ/lv;->A(Ljava/nio/ByteBuffer;)Lׅ/ps;

    .line 158
    .line 159
    .line 160
    move-result-object v10

    .line 161
    instance-of v11, v10, Lׅ/v90;

    .line 162
    .line 163
    if-nez v11, :cond_5

    .line 164
    .line 165
    new-instance v5, Lׅ/qg0;

    .line 166
    .line 167
    invoke-direct {v5, v9, v8}, Lׅ/qg0;-><init>(ILjava/lang/String;)V

    .line 168
    .line 169
    .line 170
    invoke-virtual {p0, v5}, Lׅ/e92;->А(Lׅ/qg0;)V

    .line 171
    .line 172
    .line 173
    goto/16 :goto_5

    .line 174
    .line 175
    :catch_1
    move-exception v0

    .line 176
    goto/16 :goto_4

    .line 177
    .line 178
    :cond_5
    check-cast v10, Lׅ/v90;

    .line 179
    .line 180
    invoke-virtual {v5, v10}, Lׅ/mv;->Х(Lׅ/v90;)I

    .line 181
    .line 182
    .line 183
    move-result v11
    :try_end_1
    .catch Lׅ/sg0; {:try_start_1 .. :try_end_1} :catch_0
    .catch Lׅ/ye0; {:try_start_1 .. :try_end_1} :catch_1

    .line 184
    if-ne v11, v3, :cond_4

    .line 185
    .line 186
    :try_start_2
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 187
    .line 188
    .line 189
    new-instance v11, Lׅ/w90;

    .line 190
    .line 191
    const/4 v12, 0x2

    .line 192
    invoke-direct {v11, v12}, Lׅ/ps;-><init>(I)V
    :try_end_2
    .catch Lׅ/qg0; {:try_start_2 .. :try_end_2} :catch_3
    .catch Ljava/lang/RuntimeException; {:try_start_2 .. :try_end_2} :catch_2

    .line 193
    .line 194
    .line 195
    :try_start_3
    invoke-virtual {v5, v10, v11}, Lׅ/mv;->K(Lׅ/v90;Lׅ/w90;)Lׅ/w90;

    .line 196
    .line 197
    .line 198
    invoke-static {v11}, Lׅ/lv;->B(Lׅ/w90;)Ljava/util/List;

    .line 199
    .line 200
    .line 201
    move-result-object v11

    .line 202
    invoke-virtual {p0, v11}, Lׅ/e92;->K(Ljava/util/List;)V

    .line 203
    .line 204
    .line 205
    iput-object v5, p0, Lׅ/e92;->у:Lׅ/mv;

    .line 206
    .line 207
    invoke-virtual {p0, v10}, Lׅ/e92;->y(Lׅ/x90;)V

    .line 208
    .line 209
    .line 210
    goto :goto_2

    .line 211
    :catch_2
    move-exception v5

    .line 212
    const-string v10, "Closing due to internal server error"

    .line 213
    .line 214
    invoke-virtual {v0, v10, v5}, Lׅ/vv0;->B(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 215
    .line 216
    .line 217
    invoke-virtual {v4, p0, v5}, Lׅ/j92;->n(Lׅ/c92;Ljava/lang/Exception;)V

    .line 218
    .line 219
    .line 220
    const/16 v10, 0x1f4

    .line 221
    .line 222
    invoke-static {v10}, Lׅ/e92;->x(I)Ljava/nio/ByteBuffer;

    .line 223
    .line 224
    .line 225
    move-result-object v10

    .line 226
    invoke-virtual {p0, v10}, Lׅ/e92;->К(Ljava/nio/ByteBuffer;)V

    .line 227
    .line 228
    .line 229
    invoke-virtual {v5}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 230
    .line 231
    .line 232
    move-result-object v5

    .line 233
    const/4 v10, -0x1

    .line 234
    invoke-virtual {p0, v5, v10, v7}, Lׅ/e92;->X(Ljava/lang/String;IZ)V

    .line 235
    .line 236
    .line 237
    goto/16 :goto_5

    .line 238
    .line 239
    :catch_3
    move-exception v5

    .line 240
    invoke-virtual {p0, v5}, Lׅ/e92;->А(Lׅ/qg0;)V
    :try_end_3
    .catch Lׅ/sg0; {:try_start_3 .. :try_end_3} :catch_0
    .catch Lׅ/ye0; {:try_start_3 .. :try_end_3} :catch_1

    .line 241
    .line 242
    .line 243
    goto/16 :goto_5

    .line 244
    .line 245
    :catch_4
    move-exception v0

    .line 246
    goto/16 :goto_3

    .line 247
    .line 248
    :cond_6
    :try_start_4
    iget-object v0, p0, Lׅ/e92;->у:Lׅ/mv;

    .line 249
    .line 250
    if-nez v0, :cond_11

    .line 251
    .line 252
    new-instance v0, Lׅ/qg0;

    .line 253
    .line 254
    const-string v1, "no draft matches"

    .line 255
    .line 256
    invoke-direct {v0, v9, v1}, Lׅ/qg0;-><init>(ILjava/lang/String;)V

    .line 257
    .line 258
    .line 259
    invoke-virtual {p0, v0}, Lׅ/e92;->А(Lׅ/qg0;)V

    .line 260
    .line 261
    .line 262
    goto/16 :goto_5

    .line 263
    .line 264
    :cond_7
    invoke-virtual {v2, v6}, Lׅ/lv;->A(Ljava/nio/ByteBuffer;)Lׅ/ps;

    .line 265
    .line 266
    .line 267
    move-result-object v0

    .line 268
    instance-of v1, v0, Lׅ/v90;

    .line 269
    .line 270
    if-nez v1, :cond_8

    .line 271
    .line 272
    invoke-virtual {p0, v8, v9, v7}, Lׅ/e92;->X(Ljava/lang/String;IZ)V

    .line 273
    .line 274
    .line 275
    goto/16 :goto_5

    .line 276
    .line 277
    :cond_8
    check-cast v0, Lׅ/v90;

    .line 278
    .line 279
    iget-object v1, p0, Lׅ/e92;->у:Lׅ/mv;

    .line 280
    .line 281
    invoke-virtual {v1, v0}, Lׅ/mv;->Х(Lׅ/v90;)I

    .line 282
    .line 283
    .line 284
    move-result v1

    .line 285
    if-ne v1, v3, :cond_c

    .line 286
    .line 287
    invoke-virtual {p0, v0}, Lׅ/e92;->y(Lׅ/x90;)V
    :try_end_4
    .catch Lׅ/sg0; {:try_start_4 .. :try_end_4} :catch_4
    .catch Lׅ/ye0; {:try_start_4 .. :try_end_4} :catch_1

    .line 288
    .line 289
    .line 290
    :goto_2
    iget v0, p0, Lׅ/e92;->x:I

    .line 291
    .line 292
    const/4 v1, 0x3

    .line 293
    if-ne v0, v1, :cond_9

    .line 294
    .line 295
    goto/16 :goto_5

    .line 296
    .line 297
    :cond_9
    iget v0, p0, Lׅ/e92;->x:I

    .line 298
    .line 299
    const/4 v1, 0x4

    .line 300
    if-ne v0, v1, :cond_a

    .line 301
    .line 302
    goto/16 :goto_5

    .line 303
    .line 304
    :cond_a
    invoke-virtual {p1}, Ljava/nio/Buffer;->hasRemaining()Z

    .line 305
    .line 306
    .line 307
    move-result v0

    .line 308
    if-eqz v0, :cond_b

    .line 309
    .line 310
    invoke-virtual {p0, p1}, Lׅ/e92;->х(Ljava/nio/ByteBuffer;)V

    .line 311
    .line 312
    .line 313
    goto/16 :goto_5

    .line 314
    .line 315
    :cond_b
    iget-object p1, p0, Lׅ/e92;->K:Ljava/nio/ByteBuffer;

    .line 316
    .line 317
    invoke-virtual {p1}, Ljava/nio/Buffer;->hasRemaining()Z

    .line 318
    .line 319
    .line 320
    move-result p1

    .line 321
    if-eqz p1, :cond_11

    .line 322
    .line 323
    iget-object p1, p0, Lׅ/e92;->K:Ljava/nio/ByteBuffer;

    .line 324
    .line 325
    invoke-virtual {p0, p1}, Lׅ/e92;->х(Ljava/nio/ByteBuffer;)V

    .line 326
    .line 327
    .line 328
    goto/16 :goto_5

    .line 329
    .line 330
    :cond_c
    :try_start_5
    const-string v0, "the handshake did finally not match"

    .line 331
    .line 332
    invoke-virtual {p0, v0, v9, v7}, Lׅ/e92;->В(Ljava/lang/String;IZ)V

    .line 333
    .line 334
    .line 335
    goto :goto_5

    .line 336
    :cond_d
    if-ne v1, v3, :cond_11

    .line 337
    .line 338
    iget-object v0, p0, Lׅ/e92;->у:Lׅ/mv;

    .line 339
    .line 340
    iput v1, v0, Lׅ/lv;->В:I

    .line 341
    .line 342
    invoke-virtual {v0, v6}, Lׅ/lv;->A(Ljava/nio/ByteBuffer;)Lׅ/ps;

    .line 343
    .line 344
    .line 345
    move-result-object v0

    .line 346
    instance-of v1, v0, Lׅ/w90;

    .line 347
    .line 348
    if-nez v1, :cond_e

    .line 349
    .line 350
    invoke-virtual {p0, v8, v9, v7}, Lׅ/e92;->X(Ljava/lang/String;IZ)V

    .line 351
    .line 352
    .line 353
    goto :goto_5

    .line 354
    :cond_e
    check-cast v0, Lׅ/w90;

    .line 355
    .line 356
    iget-object v1, p0, Lׅ/e92;->у:Lׅ/mv;

    .line 357
    .line 358
    invoke-virtual {v1, v0}, Lׅ/mv;->х(Lׅ/w90;)I

    .line 359
    .line 360
    .line 361
    new-instance v0, Ljava/lang/StringBuilder;

    .line 362
    .line 363
    invoke-direct {v0, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 364
    .line 365
    .line 366
    iget-object v1, p0, Lׅ/e92;->у:Lׅ/mv;

    .line 367
    .line 368
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 369
    .line 370
    .line 371
    const-string v1, " refuses handshake"

    .line 372
    .line 373
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 374
    .line 375
    .line 376
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 377
    .line 378
    .line 379
    move-result-object v0

    .line 380
    invoke-virtual {p0, v0, v9, v7}, Lׅ/e92;->В(Ljava/lang/String;IZ)V
    :try_end_5
    .catch Lׅ/sg0; {:try_start_5 .. :try_end_5} :catch_4
    .catch Lׅ/ye0; {:try_start_5 .. :try_end_5} :catch_1

    .line 381
    .line 382
    .line 383
    goto :goto_5

    .line 384
    :goto_3
    :try_start_6
    iget v1, v0, Lׅ/qg0;->B:I

    .line 385
    .line 386
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 387
    .line 388
    .line 389
    move-result-object v0

    .line 390
    invoke-virtual {p0, v0, v1, v7}, Lׅ/e92;->В(Ljava/lang/String;IZ)V
    :try_end_6
    .catch Lׅ/ye0; {:try_start_6 .. :try_end_6} :catch_1

    .line 391
    .line 392
    .line 393
    goto :goto_5

    .line 394
    :goto_4
    iget-object v1, p0, Lׅ/e92;->K:Ljava/nio/ByteBuffer;

    .line 395
    .line 396
    invoke-virtual {v1}, Ljava/nio/Buffer;->capacity()I

    .line 397
    .line 398
    .line 399
    move-result v1

    .line 400
    if-nez v1, :cond_10

    .line 401
    .line 402
    invoke-virtual {v6}, Ljava/nio/ByteBuffer;->reset()Ljava/nio/Buffer;

    .line 403
    .line 404
    .line 405
    iget v0, v0, Lׅ/ye0;->B:I

    .line 406
    .line 407
    if-nez v0, :cond_f

    .line 408
    .line 409
    invoke-virtual {v6}, Ljava/nio/Buffer;->capacity()I

    .line 410
    .line 411
    .line 412
    move-result v0

    .line 413
    add-int/lit8 v0, v0, 0x10

    .line 414
    .line 415
    :cond_f
    invoke-static {v0}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    .line 416
    .line 417
    .line 418
    move-result-object v0

    .line 419
    iput-object v0, p0, Lׅ/e92;->K:Ljava/nio/ByteBuffer;

    .line 420
    .line 421
    invoke-virtual {v0, p1}, Ljava/nio/ByteBuffer;->put(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;

    .line 422
    .line 423
    .line 424
    goto :goto_5

    .line 425
    :cond_10
    iget-object p1, p0, Lׅ/e92;->K:Ljava/nio/ByteBuffer;

    .line 426
    .line 427
    invoke-virtual {p1}, Ljava/nio/Buffer;->limit()I

    .line 428
    .line 429
    .line 430
    move-result v0

    .line 431
    invoke-virtual {p1, v0}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 432
    .line 433
    .line 434
    iget-object p1, p0, Lׅ/e92;->K:Ljava/nio/ByteBuffer;

    .line 435
    .line 436
    invoke-virtual {p1}, Ljava/nio/Buffer;->capacity()I

    .line 437
    .line 438
    .line 439
    move-result v0

    .line 440
    invoke-virtual {p1, v0}, Ljava/nio/ByteBuffer;->limit(I)Ljava/nio/Buffer;

    .line 441
    .line 442
    .line 443
    :cond_11
    :goto_5
    return-void
.end method

.method public final declared-synchronized B(Ljava/lang/String;IZ)V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget p1, p0, Lׅ/e92;->x:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    const/4 p3, 0x4

    .line 5
    if-ne p1, p3, :cond_0

    .line 6
    .line 7
    monitor-exit p0

    .line 8
    return-void

    .line 9
    :cond_0
    :try_start_1
    iget p1, p0, Lׅ/e92;->x:I

    .line 10
    .line 11
    const/4 v0, 0x2

    .line 12
    if-ne p1, v0, :cond_1

    .line 13
    .line 14
    const/16 p1, 0x3ee

    .line 15
    .line 16
    if-ne p2, p1, :cond_1

    .line 17
    .line 18
    const/4 p1, 0x3

    .line 19
    iput p1, p0, Lׅ/e92;->x:I

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :catchall_0
    move-exception p1

    .line 23
    goto :goto_3

    .line 24
    :cond_1
    :goto_0
    iget-object p1, p0, Lׅ/e92;->A:Ljava/nio/channels/SelectionKey;

    .line 25
    .line 26
    if-eqz p1, :cond_2

    .line 27
    .line 28
    invoke-virtual {p1}, Ljava/nio/channels/SelectionKey;->cancel()V

    .line 29
    .line 30
    .line 31
    :cond_2
    iget-object p1, p0, Lׅ/e92;->х:Ljava/nio/channels/SocketChannel;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 32
    .line 33
    if-eqz p1, :cond_4

    .line 34
    .line 35
    :try_start_2
    invoke-interface {p1}, Ljava/nio/channels/Channel;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 36
    .line 37
    .line 38
    goto :goto_1

    .line 39
    :catch_0
    move-exception p1

    .line 40
    :try_start_3
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    const-string v1, "Broken pipe"

    .line 45
    .line 46
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    if-eqz v0, :cond_3

    .line 51
    .line 52
    sget-object p1, Lׅ/e92;->О:Lׅ/vv0;

    .line 53
    .line 54
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 55
    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_3
    sget-object v0, Lׅ/e92;->О:Lׅ/vv0;

    .line 59
    .line 60
    const-string v1, "Exception during channel.close()"

    .line 61
    .line 62
    invoke-virtual {v0, v1, p1}, Lׅ/vv0;->B(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 63
    .line 64
    .line 65
    iget-object v0, p0, Lׅ/e92;->А:Lׅ/j92;

    .line 66
    .line 67
    check-cast v0, Lׅ/yj;

    .line 68
    .line 69
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 70
    .line 71
    .line 72
    const-string v0, "CcWSServer"

    .line 73
    .line 74
    const-string v1, ""

    .line 75
    .line 76
    invoke-static {v0, v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 77
    .line 78
    .line 79
    :cond_4
    :goto_1
    :try_start_4
    iget-object p1, p0, Lׅ/e92;->А:Lׅ/j92;

    .line 80
    .line 81
    invoke-virtual {p1, p0, p2}, Lׅ/j92;->r(Lׅ/e92;I)V
    :try_end_4
    .catch Ljava/lang/RuntimeException; {:try_start_4 .. :try_end_4} :catch_1
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 82
    .line 83
    .line 84
    goto :goto_2

    .line 85
    :catch_1
    move-exception p1

    .line 86
    :try_start_5
    iget-object p2, p0, Lׅ/e92;->А:Lׅ/j92;

    .line 87
    .line 88
    check-cast p2, Lׅ/yj;

    .line 89
    .line 90
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 91
    .line 92
    .line 93
    const-string p2, "CcWSServer"

    .line 94
    .line 95
    const-string v0, ""

    .line 96
    .line 97
    invoke-static {p2, v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 98
    .line 99
    .line 100
    :goto_2
    iget-object p1, p0, Lׅ/e92;->у:Lׅ/mv;

    .line 101
    .line 102
    if-eqz p1, :cond_5

    .line 103
    .line 104
    const/4 p2, 0x0

    .line 105
    iput-object p2, p1, Lׅ/mv;->x:Ljava/nio/ByteBuffer;

    .line 106
    .line 107
    new-instance v0, Lׅ/qr;

    .line 108
    .line 109
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 110
    .line 111
    .line 112
    iput-object v0, p1, Lׅ/mv;->B:Lׅ/qr;

    .line 113
    .line 114
    iput-object p2, p1, Lׅ/mv;->A:Lׅ/ud0;

    .line 115
    .line 116
    :cond_5
    iput p3, p0, Lׅ/e92;->x:I
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 117
    .line 118
    monitor-exit p0

    .line 119
    return-void

    .line 120
    :goto_3
    :try_start_6
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 121
    throw p1
.end method

.method public final K(Ljava/util/List;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/e92;->р:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    check-cast v1, Ljava/nio/ByteBuffer;

    .line 19
    .line 20
    invoke-virtual {p0, v1}, Lׅ/e92;->К(Ljava/nio/ByteBuffer;)V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :catchall_0
    move-exception p1

    .line 25
    goto :goto_1

    .line 26
    :cond_0
    monitor-exit v0

    .line 27
    return-void

    .line 28
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 29
    throw p1
.end method

.method public final declared-synchronized X(Ljava/lang/String;IZ)V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Lׅ/e92;->X:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    monitor-exit p0

    .line 7
    return-void

    .line 8
    :cond_0
    :try_start_1
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    iput-object p2, p0, Lׅ/e92;->H:Ljava/lang/Integer;

    .line 13
    .line 14
    iput-object p1, p0, Lׅ/e92;->Н:Ljava/lang/String;

    .line 15
    .line 16
    invoke-static {p3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iput-object p1, p0, Lׅ/e92;->Р:Ljava/lang/Boolean;

    .line 21
    .line 22
    const/4 p1, 0x1

    .line 23
    iput-boolean p1, p0, Lׅ/e92;->X:Z

    .line 24
    .line 25
    iget-object p1, p0, Lׅ/e92;->А:Lׅ/j92;

    .line 26
    .line 27
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 28
    .line 29
    .line 30
    :try_start_2
    iget-object p2, p0, Lׅ/e92;->A:Ljava/nio/channels/SelectionKey;

    .line 31
    .line 32
    const/4 p3, 0x5

    .line 33
    invoke-virtual {p2, p3}, Ljava/nio/channels/SelectionKey;->interestOps(I)Ljava/nio/channels/SelectionKey;
    :try_end_2
    .catch Ljava/nio/channels/CancelledKeyException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :catch_0
    :try_start_3
    iget-object p2, p0, Lׅ/e92;->В:Ljava/util/concurrent/LinkedBlockingQueue;

    .line 38
    .line 39
    invoke-virtual {p2}, Ljava/util/concurrent/LinkedBlockingQueue;->clear()V

    .line 40
    .line 41
    .line 42
    :goto_0
    iget-object p1, p1, Lׅ/j92;->O:Ljava/nio/channels/Selector;

    .line 43
    .line 44
    invoke-virtual {p1}, Ljava/nio/channels/Selector;->wakeup()Ljava/nio/channels/Selector;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 45
    .line 46
    .line 47
    :try_start_4
    iget-object p1, p0, Lׅ/e92;->А:Lׅ/j92;

    .line 48
    .line 49
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_4
    .catch Ljava/lang/RuntimeException; {:try_start_4 .. :try_end_4} :catch_1
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 50
    .line 51
    .line 52
    goto :goto_1

    .line 53
    :catchall_0
    move-exception p1

    .line 54
    goto :goto_2

    .line 55
    :catch_1
    move-exception p1

    .line 56
    :try_start_5
    sget-object p2, Lׅ/e92;->О:Lׅ/vv0;

    .line 57
    .line 58
    const-string p3, "Exception in onWebsocketClosing"

    .line 59
    .line 60
    invoke-virtual {p2, p3, p1}, Lׅ/vv0;->B(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 61
    .line 62
    .line 63
    iget-object p2, p0, Lׅ/e92;->А:Lׅ/j92;

    .line 64
    .line 65
    check-cast p2, Lׅ/yj;

    .line 66
    .line 67
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 68
    .line 69
    .line 70
    const-string p2, "CcWSServer"

    .line 71
    .line 72
    const-string p3, ""

    .line 73
    .line 74
    invoke-static {p2, p3, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 75
    .line 76
    .line 77
    :goto_1
    iget-object p1, p0, Lׅ/e92;->у:Lׅ/mv;

    .line 78
    .line 79
    if-eqz p1, :cond_1

    .line 80
    .line 81
    const/4 p2, 0x0

    .line 82
    iput-object p2, p1, Lׅ/mv;->x:Ljava/nio/ByteBuffer;

    .line 83
    .line 84
    new-instance p3, Lׅ/qr;

    .line 85
    .line 86
    invoke-direct {p3}, Ljava/lang/Object;-><init>()V

    .line 87
    .line 88
    .line 89
    iput-object p3, p1, Lׅ/mv;->B:Lׅ/qr;

    .line 90
    .line 91
    iput-object p2, p1, Lׅ/mv;->A:Lׅ/ud0;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 92
    .line 93
    :cond_1
    monitor-exit p0

    .line 94
    return-void

    .line 95
    :goto_2
    :try_start_6
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 96
    throw p1
.end method

.method public final y(Lׅ/x90;)V
    .locals 2

    .line 1
    sget-object v0, Lׅ/e92;->О:Lׅ/vv0;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x2

    .line 7
    iput v0, p0, Lׅ/e92;->x:I

    .line 8
    .line 9
    :try_start_0
    iget-object v0, p0, Lׅ/e92;->А:Lׅ/j92;

    .line 10
    .line 11
    invoke-virtual {v0, p0, p1}, Lׅ/j92;->t(Lׅ/e92;Lׅ/x90;)V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :catch_0
    move-exception p1

    .line 16
    iget-object v0, p0, Lׅ/e92;->А:Lׅ/j92;

    .line 17
    .line 18
    check-cast v0, Lׅ/yj;

    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    .line 22
    .line 23
    const-string v0, "CcWSServer"

    .line 24
    .line 25
    const-string v1, ""

    .line 26
    .line 27
    invoke-static {v0, v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final А(Lׅ/qg0;)V
    .locals 2

    .line 1
    const/16 v0, 0x194

    .line 2
    .line 3
    invoke-static {v0}, Lׅ/e92;->x(I)Ljava/nio/ByteBuffer;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p0, v0}, Lׅ/e92;->К(Ljava/nio/ByteBuffer;)V

    .line 8
    .line 9
    .line 10
    iget v0, p1, Lׅ/qg0;->B:I

    .line 11
    .line 12
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    const/4 v1, 0x0

    .line 17
    invoke-virtual {p0, p1, v0, v1}, Lׅ/e92;->X(Ljava/lang/String;IZ)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final declared-synchronized В(Ljava/lang/String;IZ)V
    .locals 7

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget v0, p0, Lׅ/e92;->x:I

    .line 3
    .line 4
    const/4 v1, 0x3

    .line 5
    if-eq v0, v1, :cond_9

    .line 6
    .line 7
    iget v0, p0, Lׅ/e92;->x:I

    .line 8
    .line 9
    const/4 v2, 0x4

    .line 10
    if-eq v0, v2, :cond_9

    .line 11
    .line 12
    iget v0, p0, Lׅ/e92;->x:I

    .line 13
    .line 14
    const/4 v2, 0x1

    .line 15
    const/4 v3, 0x2

    .line 16
    const/4 v4, 0x0

    .line 17
    if-ne v0, v3, :cond_6

    .line 18
    .line 19
    const/16 v0, 0x3ee

    .line 20
    .line 21
    if-ne p2, v0, :cond_0

    .line 22
    .line 23
    iput v1, p0, Lׅ/e92;->x:I

    .line 24
    .line 25
    invoke-virtual {p0, p1, p2, v4}, Lׅ/e92;->X(Ljava/lang/String;IZ)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 26
    .line 27
    .line 28
    monitor-exit p0

    .line 29
    return-void

    .line 30
    :catchall_0
    move-exception p1

    .line 31
    goto/16 :goto_6

    .line 32
    .line 33
    :cond_0
    :try_start_1
    iget-object v5, p0, Lׅ/e92;->у:Lׅ/mv;

    .line 34
    .line 35
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 36
    .line 37
    .line 38
    if-nez p3, :cond_1

    .line 39
    .line 40
    :try_start_2
    iget-object v5, p0, Lׅ/e92;->А:Lׅ/j92;

    .line 41
    .line 42
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_2
    .catch Ljava/lang/RuntimeException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Lׅ/qg0; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :catch_0
    move-exception v2

    .line 47
    goto :goto_3

    .line 48
    :catch_1
    move-exception v5

    .line 49
    :try_start_3
    iget-object v6, p0, Lׅ/e92;->А:Lׅ/j92;

    .line 50
    .line 51
    invoke-virtual {v6, p0, v5}, Lׅ/j92;->n(Lׅ/c92;Ljava/lang/Exception;)V

    .line 52
    .line 53
    .line 54
    :cond_1
    :goto_0
    iget v5, p0, Lׅ/e92;->x:I

    .line 55
    .line 56
    if-ne v5, v3, :cond_2

    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_2
    const/4 v2, 0x0

    .line 60
    :goto_1
    if-eqz v2, :cond_5

    .line 61
    .line 62
    new-instance v2, Lׅ/am;

    .line 63
    .line 64
    invoke-direct {v2}, Lׅ/am;-><init>()V

    .line 65
    .line 66
    .line 67
    if-nez p1, :cond_3

    .line 68
    .line 69
    const-string v3, ""

    .line 70
    .line 71
    goto :goto_2

    .line 72
    :cond_3
    move-object v3, p1

    .line 73
    :goto_2
    iput-object v3, v2, Lׅ/am;->y:Ljava/lang/String;

    .line 74
    .line 75
    invoke-virtual {v2}, Lׅ/am;->х()V

    .line 76
    .line 77
    .line 78
    iput p2, v2, Lׅ/am;->x:I

    .line 79
    .line 80
    const/16 v3, 0x3f7

    .line 81
    .line 82
    if-ne p2, v3, :cond_4

    .line 83
    .line 84
    const/16 v3, 0x3ed

    .line 85
    .line 86
    iput v3, v2, Lׅ/am;->x:I

    .line 87
    .line 88
    const-string v3, ""

    .line 89
    .line 90
    iput-object v3, v2, Lׅ/am;->y:Ljava/lang/String;

    .line 91
    .line 92
    :cond_4
    invoke-virtual {v2}, Lׅ/am;->х()V

    .line 93
    .line 94
    .line 95
    invoke-virtual {v2}, Lׅ/am;->B()V

    .line 96
    .line 97
    .line 98
    invoke-static {v2}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 99
    .line 100
    .line 101
    move-result-object v2

    .line 102
    invoke-virtual {p0, v2}, Lׅ/e92;->у(Ljava/util/Collection;)V
    :try_end_3
    .catch Lׅ/qg0; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 103
    .line 104
    .line 105
    goto :goto_4

    .line 106
    :goto_3
    :try_start_4
    sget-object v3, Lׅ/e92;->О:Lׅ/vv0;

    .line 107
    .line 108
    const-string v5, "generated frame is invalid"

    .line 109
    .line 110
    invoke-virtual {v3, v5, v2}, Lׅ/vv0;->B(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 111
    .line 112
    .line 113
    iget-object v3, p0, Lׅ/e92;->А:Lׅ/j92;

    .line 114
    .line 115
    check-cast v3, Lׅ/yj;

    .line 116
    .line 117
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 118
    .line 119
    .line 120
    const-string v3, "CcWSServer"

    .line 121
    .line 122
    const-string v5, ""

    .line 123
    .line 124
    invoke-static {v3, v5, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 125
    .line 126
    .line 127
    const-string v2, "generated frame is invalid"

    .line 128
    .line 129
    invoke-virtual {p0, v2, v0, v4}, Lׅ/e92;->X(Ljava/lang/String;IZ)V

    .line 130
    .line 131
    .line 132
    :cond_5
    :goto_4
    invoke-virtual {p0, p1, p2, p3}, Lׅ/e92;->X(Ljava/lang/String;IZ)V

    .line 133
    .line 134
    .line 135
    goto :goto_5

    .line 136
    :cond_6
    const/4 v0, -0x3

    .line 137
    if-ne p2, v0, :cond_7

    .line 138
    .line 139
    invoke-virtual {p0, p1, v0, v2}, Lׅ/e92;->X(Ljava/lang/String;IZ)V

    .line 140
    .line 141
    .line 142
    goto :goto_5

    .line 143
    :cond_7
    const/16 v0, 0x3ea

    .line 144
    .line 145
    if-ne p2, v0, :cond_8

    .line 146
    .line 147
    invoke-virtual {p0, p1, p2, p3}, Lׅ/e92;->X(Ljava/lang/String;IZ)V

    .line 148
    .line 149
    .line 150
    goto :goto_5

    .line 151
    :cond_8
    const/4 p2, -0x1

    .line 152
    invoke-virtual {p0, p1, p2, v4}, Lׅ/e92;->X(Ljava/lang/String;IZ)V

    .line 153
    .line 154
    .line 155
    :goto_5
    iput v1, p0, Lׅ/e92;->x:I

    .line 156
    .line 157
    const/4 p1, 0x0

    .line 158
    iput-object p1, p0, Lׅ/e92;->K:Ljava/nio/ByteBuffer;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 159
    .line 160
    monitor-exit p0

    .line 161
    return-void

    .line 162
    :cond_9
    monitor-exit p0

    .line 163
    return-void

    .line 164
    :goto_6
    :try_start_5
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 165
    throw p1
.end method

.method public final К(Ljava/nio/ByteBuffer;)V
    .locals 3

    .line 1
    invoke-virtual {p1}, Ljava/nio/Buffer;->remaining()I

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Ljava/nio/Buffer;->remaining()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    const/16 v1, 0x3e8

    .line 9
    .line 10
    if-le v0, v1, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    new-instance v0, Ljava/lang/String;

    .line 14
    .line 15
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->array()[B

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-direct {v0, v1}, Ljava/lang/String;-><init>([B)V

    .line 20
    .line 21
    .line 22
    :goto_0
    sget-object v0, Lׅ/e92;->О:Lׅ/vv0;

    .line 23
    .line 24
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, Lׅ/e92;->В:Ljava/util/concurrent/LinkedBlockingQueue;

    .line 28
    .line 29
    invoke-interface {v0, p1}, Ljava/util/concurrent/BlockingQueue;->add(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    iget-object p1, p0, Lׅ/e92;->А:Lׅ/j92;

    .line 33
    .line 34
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    .line 36
    .line 37
    :try_start_0
    iget-object v1, p0, Lׅ/e92;->A:Ljava/nio/channels/SelectionKey;

    .line 38
    .line 39
    const/4 v2, 0x5

    .line 40
    invoke-virtual {v1, v2}, Ljava/nio/channels/SelectionKey;->interestOps(I)Ljava/nio/channels/SelectionKey;
    :try_end_0
    .catch Ljava/nio/channels/CancelledKeyException; {:try_start_0 .. :try_end_0} :catch_0

    .line 41
    .line 42
    .line 43
    goto :goto_1

    .line 44
    :catch_0
    invoke-virtual {v0}, Ljava/util/concurrent/LinkedBlockingQueue;->clear()V

    .line 45
    .line 46
    .line 47
    :goto_1
    iget-object p1, p1, Lׅ/j92;->O:Ljava/nio/channels/Selector;

    .line 48
    .line 49
    invoke-virtual {p1}, Ljava/nio/channels/Selector;->wakeup()Ljava/nio/channels/Selector;

    .line 50
    .line 51
    .line 52
    return-void
.end method

.method public final Х()V
    .locals 3

    .line 1
    iget v0, p0, Lׅ/e92;->x:I

    .line 2
    .line 3
    const-string v1, ""

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-ne v0, v2, :cond_0

    .line 7
    .line 8
    const/4 v0, -0x1

    .line 9
    invoke-virtual {p0, v1, v0, v2}, Lׅ/e92;->B(Ljava/lang/String;IZ)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    iget-boolean v0, p0, Lׅ/e92;->X:Z

    .line 14
    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    iget-object v0, p0, Lׅ/e92;->H:Ljava/lang/Integer;

    .line 18
    .line 19
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    iget-object v1, p0, Lׅ/e92;->Н:Ljava/lang/String;

    .line 24
    .line 25
    iget-object v2, p0, Lׅ/e92;->Р:Ljava/lang/Boolean;

    .line 26
    .line 27
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    invoke-virtual {p0, v1, v0, v2}, Lׅ/e92;->B(Ljava/lang/String;IZ)V

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :cond_1
    iget-object v0, p0, Lׅ/e92;->у:Lׅ/mv;

    .line 36
    .line 37
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 38
    .line 39
    .line 40
    iget-object v0, p0, Lׅ/e92;->у:Lׅ/mv;

    .line 41
    .line 42
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 43
    .line 44
    .line 45
    const/16 v0, 0x3ee

    .line 46
    .line 47
    invoke-virtual {p0, v1, v0, v2}, Lׅ/e92;->B(Ljava/lang/String;IZ)V

    .line 48
    .line 49
    .line 50
    return-void
.end method

.method public final у(Ljava/util/Collection;)V
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v1, v0, Lׅ/e92;->x:I

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    if-ne v1, v2, :cond_17

    .line 7
    .line 8
    if-eqz p1, :cond_16

    .line 9
    .line 10
    new-instance v1, Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 13
    .line 14
    .line 15
    invoke-interface/range {p1 .. p1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 20
    .line 21
    .line 22
    move-result v4

    .line 23
    if-eqz v4, :cond_15

    .line 24
    .line 25
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v4

    .line 29
    check-cast v4, Lׅ/ro;

    .line 30
    .line 31
    sget-object v5, Lׅ/e92;->О:Lׅ/vv0;

    .line 32
    .line 33
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 34
    .line 35
    .line 36
    iget-object v5, v0, Lׅ/e92;->у:Lׅ/mv;

    .line 37
    .line 38
    iget-object v6, v5, Lׅ/mv;->B:Lׅ/qr;

    .line 39
    .line 40
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 41
    .line 42
    .line 43
    sget-object v6, Lׅ/mv;->К:Lׅ/vv0;

    .line 44
    .line 45
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v4}, Lׅ/ro;->В()Ljava/nio/ByteBuffer;

    .line 49
    .line 50
    .line 51
    move-result-object v6

    .line 52
    iget v7, v5, Lׅ/lv;->В:I

    .line 53
    .line 54
    const/4 v8, 0x1

    .line 55
    if-ne v7, v8, :cond_0

    .line 56
    .line 57
    const/4 v7, 0x1

    .line 58
    goto :goto_1

    .line 59
    :cond_0
    const/4 v7, 0x0

    .line 60
    :goto_1
    invoke-virtual {v6}, Ljava/nio/Buffer;->remaining()I

    .line 61
    .line 62
    .line 63
    move-result v10

    .line 64
    const/16 v11, 0x7d

    .line 65
    .line 66
    const/16 v12, 0x8

    .line 67
    .line 68
    if-gt v10, v11, :cond_1

    .line 69
    .line 70
    const/4 v10, 0x1

    .line 71
    goto :goto_2

    .line 72
    :cond_1
    invoke-virtual {v6}, Ljava/nio/Buffer;->remaining()I

    .line 73
    .line 74
    .line 75
    move-result v10

    .line 76
    const v11, 0xffff

    .line 77
    .line 78
    .line 79
    if-gt v10, v11, :cond_2

    .line 80
    .line 81
    const/4 v10, 0x2

    .line 82
    goto :goto_2

    .line 83
    :cond_2
    const/16 v10, 0x8

    .line 84
    .line 85
    :goto_2
    if-le v10, v8, :cond_3

    .line 86
    .line 87
    add-int/lit8 v11, v10, 0x1

    .line 88
    .line 89
    goto :goto_3

    .line 90
    :cond_3
    move v11, v10

    .line 91
    :goto_3
    add-int/2addr v11, v8

    .line 92
    const/4 v13, 0x4

    .line 93
    if-eqz v7, :cond_4

    .line 94
    .line 95
    const/4 v14, 0x4

    .line 96
    goto :goto_4

    .line 97
    :cond_4
    const/4 v14, 0x0

    .line 98
    :goto_4
    add-int/2addr v11, v14

    .line 99
    invoke-virtual {v6}, Ljava/nio/Buffer;->remaining()I

    .line 100
    .line 101
    .line 102
    move-result v14

    .line 103
    add-int/2addr v14, v11

    .line 104
    invoke-static {v14}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    .line 105
    .line 106
    .line 107
    move-result-object v11

    .line 108
    iget v14, v4, Lׅ/ro;->B:I

    .line 109
    .line 110
    if-ne v14, v8, :cond_5

    .line 111
    .line 112
    const/4 v14, 0x0

    .line 113
    goto :goto_5

    .line 114
    :cond_5
    if-ne v14, v2, :cond_6

    .line 115
    .line 116
    const/4 v14, 0x1

    .line 117
    goto :goto_5

    .line 118
    :cond_6
    const/4 v15, 0x3

    .line 119
    if-ne v14, v15, :cond_7

    .line 120
    .line 121
    const/4 v14, 0x2

    .line 122
    goto :goto_5

    .line 123
    :cond_7
    const/4 v15, 0x6

    .line 124
    if-ne v14, v15, :cond_8

    .line 125
    .line 126
    const/16 v14, 0x8

    .line 127
    .line 128
    goto :goto_5

    .line 129
    :cond_8
    if-ne v14, v13, :cond_9

    .line 130
    .line 131
    const/16 v14, 0x9

    .line 132
    .line 133
    goto :goto_5

    .line 134
    :cond_9
    const/4 v15, 0x5

    .line 135
    if-ne v14, v15, :cond_14

    .line 136
    .line 137
    const/16 v14, 0xa

    .line 138
    .line 139
    :goto_5
    iget-boolean v4, v4, Lׅ/ro;->В:Z

    .line 140
    .line 141
    const/16 v15, -0x80

    .line 142
    .line 143
    if-eqz v4, :cond_a

    .line 144
    .line 145
    const/16 v4, -0x80

    .line 146
    .line 147
    goto :goto_6

    .line 148
    :cond_a
    const/4 v4, 0x0

    .line 149
    :goto_6
    int-to-byte v4, v4

    .line 150
    or-int/2addr v4, v14

    .line 151
    int-to-byte v4, v4

    .line 152
    invoke-virtual {v11, v4}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 153
    .line 154
    .line 155
    invoke-virtual {v6}, Ljava/nio/Buffer;->remaining()I

    .line 156
    .line 157
    .line 158
    move-result v4

    .line 159
    const/16 p1, 0x4

    .line 160
    .line 161
    int-to-long v13, v4

    .line 162
    new-array v4, v10, [B

    .line 163
    .line 164
    mul-int/lit8 v16, v10, 0x8

    .line 165
    .line 166
    add-int/lit8 v16, v16, -0x8

    .line 167
    .line 168
    const/4 v9, 0x0

    .line 169
    const/16 v17, 0x0

    .line 170
    .line 171
    :goto_7
    if-ge v9, v10, :cond_b

    .line 172
    .line 173
    mul-int/lit8 v18, v9, 0x8

    .line 174
    .line 175
    sub-int v18, v16, v18

    .line 176
    .line 177
    move-wide/from16 v19, v13

    .line 178
    .line 179
    ushr-long v12, v19, v18

    .line 180
    .line 181
    long-to-int v13, v12

    .line 182
    int-to-byte v12, v13

    .line 183
    aput-byte v12, v4, v9

    .line 184
    .line 185
    add-int/lit8 v9, v9, 0x1

    .line 186
    .line 187
    move-wide/from16 v13, v19

    .line 188
    .line 189
    const/16 v12, 0x8

    .line 190
    .line 191
    goto :goto_7

    .line 192
    :cond_b
    if-ne v10, v8, :cond_d

    .line 193
    .line 194
    aget-byte v4, v4, v17

    .line 195
    .line 196
    if-eqz v7, :cond_c

    .line 197
    .line 198
    goto :goto_8

    .line 199
    :cond_c
    const/4 v15, 0x0

    .line 200
    :goto_8
    or-int/2addr v4, v15

    .line 201
    int-to-byte v4, v4

    .line 202
    invoke-virtual {v11, v4}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 203
    .line 204
    .line 205
    goto :goto_b

    .line 206
    :cond_d
    if-ne v10, v2, :cond_f

    .line 207
    .line 208
    if-eqz v7, :cond_e

    .line 209
    .line 210
    goto :goto_9

    .line 211
    :cond_e
    const/4 v15, 0x0

    .line 212
    :goto_9
    or-int/lit8 v9, v15, 0x7e

    .line 213
    .line 214
    int-to-byte v9, v9

    .line 215
    invoke-virtual {v11, v9}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 216
    .line 217
    .line 218
    invoke-virtual {v11, v4}, Ljava/nio/ByteBuffer;->put([B)Ljava/nio/ByteBuffer;

    .line 219
    .line 220
    .line 221
    goto :goto_b

    .line 222
    :cond_f
    const/16 v9, 0x8

    .line 223
    .line 224
    if-ne v10, v9, :cond_13

    .line 225
    .line 226
    if-eqz v7, :cond_10

    .line 227
    .line 228
    goto :goto_a

    .line 229
    :cond_10
    const/4 v15, 0x0

    .line 230
    :goto_a
    or-int/lit8 v9, v15, 0x7f

    .line 231
    .line 232
    int-to-byte v9, v9

    .line 233
    invoke-virtual {v11, v9}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 234
    .line 235
    .line 236
    invoke-virtual {v11, v4}, Ljava/nio/ByteBuffer;->put([B)Ljava/nio/ByteBuffer;

    .line 237
    .line 238
    .line 239
    :goto_b
    if-eqz v7, :cond_11

    .line 240
    .line 241
    invoke-static/range {p1 .. p1}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    .line 242
    .line 243
    .line 244
    move-result-object v4

    .line 245
    iget-object v5, v5, Lׅ/mv;->y:Ljava/util/Random;

    .line 246
    .line 247
    invoke-virtual {v5}, Ljava/util/Random;->nextInt()I

    .line 248
    .line 249
    .line 250
    move-result v5

    .line 251
    invoke-virtual {v4, v5}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 252
    .line 253
    .line 254
    invoke-virtual {v4}, Ljava/nio/ByteBuffer;->array()[B

    .line 255
    .line 256
    .line 257
    move-result-object v5

    .line 258
    invoke-virtual {v11, v5}, Ljava/nio/ByteBuffer;->put([B)Ljava/nio/ByteBuffer;

    .line 259
    .line 260
    .line 261
    const/4 v9, 0x0

    .line 262
    :goto_c
    invoke-virtual {v6}, Ljava/nio/Buffer;->hasRemaining()Z

    .line 263
    .line 264
    .line 265
    move-result v5

    .line 266
    if-eqz v5, :cond_12

    .line 267
    .line 268
    invoke-virtual {v6}, Ljava/nio/ByteBuffer;->get()B

    .line 269
    .line 270
    .line 271
    move-result v5

    .line 272
    rem-int/lit8 v7, v9, 0x4

    .line 273
    .line 274
    invoke-virtual {v4, v7}, Ljava/nio/ByteBuffer;->get(I)B

    .line 275
    .line 276
    .line 277
    move-result v7

    .line 278
    xor-int/2addr v5, v7

    .line 279
    int-to-byte v5, v5

    .line 280
    invoke-virtual {v11, v5}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 281
    .line 282
    .line 283
    add-int/2addr v9, v8

    .line 284
    goto :goto_c

    .line 285
    :cond_11
    invoke-virtual {v11, v6}, Ljava/nio/ByteBuffer;->put(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;

    .line 286
    .line 287
    .line 288
    invoke-virtual {v6}, Ljava/nio/ByteBuffer;->flip()Ljava/nio/Buffer;

    .line 289
    .line 290
    .line 291
    :cond_12
    invoke-virtual {v11}, Ljava/nio/ByteBuffer;->flip()Ljava/nio/Buffer;

    .line 292
    .line 293
    .line 294
    invoke-virtual {v1, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 295
    .line 296
    .line 297
    goto/16 :goto_0

    .line 298
    .line 299
    :cond_13
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 300
    .line 301
    const-string v2, "Size representation not supported/specified"

    .line 302
    .line 303
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 304
    .line 305
    .line 306
    throw v1

    .line 307
    :cond_14
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 308
    .line 309
    packed-switch v14, :pswitch_data_0

    .line 310
    .line 311
    .line 312
    const/4 v1, 0x0

    .line 313
    throw v1

    .line 314
    :pswitch_0
    const-string v2, "CLOSING"

    .line 315
    .line 316
    goto :goto_d

    .line 317
    :pswitch_1
    const-string v2, "PONG"

    .line 318
    .line 319
    goto :goto_d

    .line 320
    :pswitch_2
    const-string v2, "PING"

    .line 321
    .line 322
    goto :goto_d

    .line 323
    :pswitch_3
    const-string v2, "BINARY"

    .line 324
    .line 325
    goto :goto_d

    .line 326
    :pswitch_4
    const-string v2, "TEXT"

    .line 327
    .line 328
    goto :goto_d

    .line 329
    :pswitch_5
    const-string v2, "CONTINUOUS"

    .line 330
    .line 331
    :goto_d
    const-string v3, "Don\'t know how to handle "

    .line 332
    .line 333
    invoke-virtual {v3, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 334
    .line 335
    .line 336
    move-result-object v2

    .line 337
    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 338
    .line 339
    .line 340
    throw v1

    .line 341
    :cond_15
    invoke-virtual {v0, v1}, Lׅ/e92;->K(Ljava/util/List;)V

    .line 342
    .line 343
    .line 344
    return-void

    .line 345
    :cond_16
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 346
    .line 347
    invoke-direct {v1}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 348
    .line 349
    .line 350
    throw v1

    .line 351
    :cond_17
    new-instance v1, Lׅ/m92;

    .line 352
    .line 353
    invoke-direct {v1}, Ljava/lang/RuntimeException;-><init>()V

    .line 354
    .line 355
    .line 356
    throw v1

    .line 357
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final х(Ljava/nio/ByteBuffer;)V
    .locals 7

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    const-string v1, "CcWSServer"

    .line 4
    .line 5
    iget-object v2, p0, Lׅ/e92;->А:Lׅ/j92;

    .line 6
    .line 7
    sget-object v3, Lׅ/e92;->О:Lׅ/vv0;

    .line 8
    .line 9
    const/4 v4, 0x0

    .line 10
    :try_start_0
    iget-object v5, p0, Lׅ/e92;->у:Lׅ/mv;

    .line 11
    .line 12
    invoke-virtual {v5, p1}, Lׅ/mv;->H(Ljava/nio/ByteBuffer;)Ljava/util/List;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 21
    .line 22
    .line 23
    move-result v5

    .line 24
    if-eqz v5, :cond_1

    .line 25
    .line 26
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v5

    .line 30
    check-cast v5, Lׅ/ro;

    .line 31
    .line 32
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    .line 34
    .line 35
    iget-object v6, p0, Lׅ/e92;->у:Lׅ/mv;

    .line 36
    .line 37
    invoke-virtual {v6, p0, v5}, Lׅ/mv;->Н(Lׅ/e92;Lׅ/ro;)V
    :try_end_0
    .catch Lׅ/dk0; {:try_start_0 .. :try_end_0} :catch_1
    .catch Lׅ/qg0; {:try_start_0 .. :try_end_0} :catch_0

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :catch_0
    move-exception p1

    .line 42
    goto :goto_1

    .line 43
    :catch_1
    move-exception p1

    .line 44
    goto :goto_2

    .line 45
    :goto_1
    const-string v5, "Closing due to invalid data in frame"

    .line 46
    .line 47
    invoke-virtual {v3, v5, p1}, Lׅ/vv0;->B(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 48
    .line 49
    .line 50
    check-cast v2, Lׅ/yj;

    .line 51
    .line 52
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 53
    .line 54
    .line 55
    invoke-static {v1, v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 56
    .line 57
    .line 58
    iget v0, p1, Lׅ/qg0;->B:I

    .line 59
    .line 60
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    invoke-virtual {p0, p1, v0, v4}, Lׅ/e92;->В(Ljava/lang/String;IZ)V

    .line 65
    .line 66
    .line 67
    goto :goto_3

    .line 68
    :goto_2
    iget v5, p1, Lׅ/dk0;->A:I

    .line 69
    .line 70
    const v6, 0x7fffffff

    .line 71
    .line 72
    .line 73
    if-ne v5, v6, :cond_0

    .line 74
    .line 75
    const-string v5, "Closing due to invalid size of frame"

    .line 76
    .line 77
    invoke-virtual {v3, v5, p1}, Lׅ/vv0;->B(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 78
    .line 79
    .line 80
    check-cast v2, Lׅ/yj;

    .line 81
    .line 82
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 83
    .line 84
    .line 85
    invoke-static {v1, v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 86
    .line 87
    .line 88
    :cond_0
    iget v0, p1, Lׅ/qg0;->B:I

    .line 89
    .line 90
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    invoke-virtual {p0, p1, v0, v4}, Lׅ/e92;->В(Ljava/lang/String;IZ)V

    .line 95
    .line 96
    .line 97
    :cond_1
    :goto_3
    return-void
.end method
