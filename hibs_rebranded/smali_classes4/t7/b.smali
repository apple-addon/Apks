.class public Lt7/b;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic a(Lu7/Y;Lr7/y;Ljava/lang/String;ZLu7/C;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lt7/b;->c(Lu7/Y;Lr7/y;Ljava/lang/String;ZLu7/C;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static b(Ljava/nio/ByteBuffer;Ljava/lang/String;)V
    .locals 5

    .line 1
    const-string v0, "\\."

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    array-length v0, p1

    .line 8
    const/4 v1, 0x0

    .line 9
    const/4 v2, 0x0

    .line 10
    :goto_0
    if-ge v2, v0, :cond_0

    .line 11
    .line 12
    aget-object v3, p1, v2

    .line 13
    .line 14
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 15
    .line 16
    .line 17
    move-result v4

    .line 18
    int-to-byte v4, v4

    .line 19
    invoke-virtual {p0, v4}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v3}, Ljava/lang/String;->getBytes()[B

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    invoke-virtual {p0, v3}, Ljava/nio/ByteBuffer;->put([B)Ljava/nio/ByteBuffer;

    .line 27
    .line 28
    .line 29
    add-int/lit8 v2, v2, 0x1

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    invoke-virtual {p0, v1}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public static synthetic c(Lu7/Y;Lr7/y;Ljava/lang/String;ZLu7/C;)V
    .locals 0

    .line 1
    invoke-static {p1, p2, p3, p4}, Lt7/b;->f(Lr7/y;Ljava/lang/String;ZLu7/C;)Lu7/B;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, Lu7/Y;->M(Lu7/B;)Lu7/B;

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public static d(Ljava/lang/String;)Lu7/B;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lu7/B<",
            "Lt7/c;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lr7/y;->E()Lr7/y;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x0

    .line 7
    invoke-static {v0, p0, v1, v2}, Lt7/b;->f(Lr7/y;Ljava/lang/String;ZLu7/C;)Lu7/B;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static e(Lr7/y;Ljava/lang/String;)Lu7/B;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lr7/y;",
            "Ljava/lang/String;",
            ")",
            "Lu7/B<",
            "Lt7/c;",
            ">;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-static {p0, p1, v0, v1}, Lt7/b;->f(Lr7/y;Ljava/lang/String;ZLu7/C;)Lu7/B;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static f(Lr7/y;Ljava/lang/String;ZLu7/C;)Lu7/B;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lr7/y;",
            "Ljava/lang/String;",
            "Z",
            "Lu7/C<",
            "Lt7/c;",
            ">;)",
            "Lu7/B<",
            "Lt7/c;",
            ">;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-virtual {p0}, Lr7/y;->G()Z

    .line 4
    .line 5
    .line 6
    move-result v2

    .line 7
    if-nez v2, :cond_0

    .line 8
    .line 9
    new-instance v0, Lu7/Y;

    .line 10
    .line 11
    invoke-direct {v0}, Lu7/Y;-><init>()V

    .line 12
    .line 13
    .line 14
    new-instance v1, Lt7/a;

    .line 15
    .line 16
    move-object v3, v1

    .line 17
    move-object v4, v0

    .line 18
    move-object v5, p0

    .line 19
    move-object v6, p1

    .line 20
    move v7, p2

    .line 21
    move-object v8, p3

    .line 22
    invoke-direct/range {v3 .. v8}, Lt7/a;-><init>(Lu7/Y;Lr7/y;Ljava/lang/String;ZLu7/C;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0, v1}, Lr7/y;->b0(Ljava/lang/Runnable;)Lu7/a;

    .line 26
    .line 27
    .line 28
    return-object v0

    .line 29
    :cond_0
    const/16 v2, 0x400

    .line 30
    .line 31
    invoke-static {v2}, Lr7/G;->y(I)Ljava/nio/ByteBuffer;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    sget-object v3, Ljava/nio/ByteOrder;->BIG_ENDIAN:Ljava/nio/ByteOrder;

    .line 36
    .line 37
    invoke-virtual {v2, v3}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    new-instance v3, Ljava/util/Random;

    .line 42
    .line 43
    invoke-direct {v3}, Ljava/util/Random;-><init>()V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v3}, Ljava/util/Random;->nextInt()I

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    int-to-short v3, v3

    .line 51
    invoke-static {v1}, Lt7/b;->j(I)I

    .line 52
    .line 53
    .line 54
    move-result v4

    .line 55
    int-to-short v4, v4

    .line 56
    if-nez p2, :cond_1

    .line 57
    .line 58
    invoke-static {v4}, Lt7/b;->k(I)I

    .line 59
    .line 60
    .line 61
    move-result v4

    .line 62
    int-to-short v4, v4

    .line 63
    :cond_1
    invoke-virtual {v2, v3}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 64
    .line 65
    .line 66
    invoke-virtual {v2, v4}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 67
    .line 68
    .line 69
    if-eqz p2, :cond_2

    .line 70
    .line 71
    const/4 v3, 0x1

    .line 72
    goto :goto_0

    .line 73
    :cond_2
    const/4 v3, 0x2

    .line 74
    :goto_0
    invoke-virtual {v2, v3}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 75
    .line 76
    .line 77
    invoke-virtual {v2, v1}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 78
    .line 79
    .line 80
    invoke-virtual {v2, v1}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 81
    .line 82
    .line 83
    invoke-virtual {v2, v1}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 84
    .line 85
    .line 86
    invoke-static {v2, p1}, Lt7/b;->b(Ljava/nio/ByteBuffer;Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    if-eqz p2, :cond_3

    .line 90
    .line 91
    const/16 v3, 0xc

    .line 92
    .line 93
    goto :goto_1

    .line 94
    :cond_3
    const/4 v3, 0x1

    .line 95
    :goto_1
    invoke-virtual {v2, v3}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 96
    .line 97
    .line 98
    invoke-virtual {v2, v0}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 99
    .line 100
    .line 101
    if-nez p2, :cond_4

    .line 102
    .line 103
    invoke-static {v2, p1}, Lt7/b;->b(Ljava/nio/ByteBuffer;Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    const/16 p1, 0x1c

    .line 107
    .line 108
    invoke-virtual {v2, p1}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 109
    .line 110
    .line 111
    invoke-virtual {v2, v0}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 112
    .line 113
    .line 114
    :cond_4
    invoke-virtual {v2}, Ljava/nio/ByteBuffer;->flip()Ljava/nio/Buffer;

    .line 115
    .line 116
    .line 117
    const-string p1, "224.0.0.251"

    .line 118
    .line 119
    const/4 v3, 0x0

    .line 120
    if-nez p2, :cond_5

    .line 121
    .line 122
    :try_start_0
    new-instance v4, Ljava/net/InetSocketAddress;

    .line 123
    .line 124
    const-string v5, "8.8.8.8"

    .line 125
    .line 126
    const/16 v6, 0x35

    .line 127
    .line 128
    invoke-direct {v4, v5, v6}, Ljava/net/InetSocketAddress;-><init>(Ljava/lang/String;I)V

    .line 129
    .line 130
    .line 131
    invoke-virtual {p0, v4}, Lr7/y;->r(Ljava/net/SocketAddress;)Lr7/a;

    .line 132
    .line 133
    .line 134
    move-result-object p0

    .line 135
    goto :goto_2

    .line 136
    :catch_0
    move-exception p0

    .line 137
    goto :goto_4

    .line 138
    :cond_5
    invoke-static {}, Lr7/y;->E()Lr7/y;

    .line 139
    .line 140
    .line 141
    move-result-object p0

    .line 142
    invoke-virtual {p0, v3, v1, v0}, Lr7/y;->a0(Ljava/net/InetAddress;IZ)Lr7/a;

    .line 143
    .line 144
    .line 145
    move-result-object p0

    .line 146
    const-class v4, Ljava/net/DatagramSocket;

    .line 147
    .line 148
    const-string v5, "impl"

    .line 149
    .line 150
    invoke-virtual {v4, v5}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 151
    .line 152
    .line 153
    move-result-object v4

    .line 154
    invoke-virtual {v4, v0}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 155
    .line 156
    .line 157
    invoke-virtual {p0}, Lr7/b;->w()Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object v5

    .line 161
    invoke-virtual {v4, v5}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 162
    .line 163
    .line 164
    move-result-object v4

    .line 165
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 166
    .line 167
    .line 168
    move-result-object v5

    .line 169
    const-string v6, "join"

    .line 170
    .line 171
    new-array v7, v0, [Ljava/lang/Class;

    .line 172
    .line 173
    const-class v8, Ljava/net/InetAddress;

    .line 174
    .line 175
    aput-object v8, v7, v1

    .line 176
    .line 177
    invoke-virtual {v5, v6, v7}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 178
    .line 179
    .line 180
    move-result-object v5

    .line 181
    invoke-virtual {v5, v0}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 182
    .line 183
    .line 184
    new-array v6, v0, [Ljava/lang/Object;

    .line 185
    .line 186
    invoke-static {p1}, Ljava/net/InetAddress;->getByName(Ljava/lang/String;)Ljava/net/InetAddress;

    .line 187
    .line 188
    .line 189
    move-result-object v7

    .line 190
    aput-object v7, v6, v1

    .line 191
    .line 192
    invoke-virtual {v5, v4, v6}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 193
    .line 194
    .line 195
    invoke-virtual {p0}, Lr7/b;->w()Ljava/lang/Object;

    .line 196
    .line 197
    .line 198
    move-result-object v4

    .line 199
    check-cast v4, Ljava/net/DatagramSocket;

    .line 200
    .line 201
    invoke-virtual {v4, v0}, Ljava/net/DatagramSocket;->setBroadcast(Z)V

    .line 202
    .line 203
    .line 204
    :goto_2
    new-instance v4, Lt7/b$a;

    .line 205
    .line 206
    invoke-direct {v4, p0}, Lt7/b$a;-><init>(Lr7/a;)V

    .line 207
    .line 208
    .line 209
    new-instance v5, Lt7/b$b;

    .line 210
    .line 211
    invoke-direct {v5, p0, p2, v4, p3}, Lt7/b$b;-><init>(Lr7/a;ZLu7/Y;Lu7/C;)V

    .line 212
    .line 213
    .line 214
    invoke-virtual {p0, v5}, Lr7/b;->m(Ls7/d;)V

    .line 215
    .line 216
    .line 217
    if-nez p2, :cond_6

    .line 218
    .line 219
    new-instance p1, Lr7/G;

    .line 220
    .line 221
    new-array v0, v0, [Ljava/nio/ByteBuffer;

    .line 222
    .line 223
    aput-object v2, v0, v1

    .line 224
    .line 225
    invoke-direct {p1, v0}, Lr7/G;-><init>([Ljava/nio/ByteBuffer;)V

    .line 226
    .line 227
    .line 228
    invoke-virtual {p0, p1}, Lr7/b;->write(Lr7/G;)V

    .line 229
    .line 230
    .line 231
    goto :goto_3

    .line 232
    :cond_6
    new-instance v0, Ljava/net/InetSocketAddress;

    .line 233
    .line 234
    const/16 v1, 0x14e9

    .line 235
    .line 236
    invoke-direct {v0, p1, v1}, Ljava/net/InetSocketAddress;-><init>(Ljava/lang/String;I)V

    .line 237
    .line 238
    .line 239
    invoke-virtual {p0, v0, v2}, Lr7/a;->T(Ljava/net/InetSocketAddress;Ljava/nio/ByteBuffer;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 240
    .line 241
    .line 242
    :goto_3
    return-object v4

    .line 243
    :goto_4
    new-instance p1, Lu7/Y;

    .line 244
    .line 245
    invoke-direct {p1}, Lu7/Y;-><init>()V

    .line 246
    .line 247
    .line 248
    invoke-virtual {p1, p0}, Lu7/Y;->O(Ljava/lang/Exception;)Z

    .line 249
    .line 250
    .line 251
    if-eqz p2, :cond_7

    .line 252
    .line 253
    invoke-interface {p3, p0, v3}, Lu7/C;->c(Ljava/lang/Exception;Ljava/lang/Object;)V

    .line 254
    .line 255
    .line 256
    :cond_7
    return-object p1
.end method

.method public static g(Ljava/lang/String;Lu7/C;)Lu7/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lu7/C<",
            "Lt7/c;",
            ">;)",
            "Lu7/a;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lr7/y;->E()Lr7/y;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0, p0, p1}, Lt7/b;->h(Lr7/y;Ljava/lang/String;Lu7/C;)Lu7/a;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static h(Lr7/y;Ljava/lang/String;Lu7/C;)Lu7/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lr7/y;",
            "Ljava/lang/String;",
            "Lu7/C<",
            "Lt7/c;",
            ">;)",
            "Lu7/a;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {p0, p1, v0, p2}, Lt7/b;->f(Lr7/y;Ljava/lang/String;ZLu7/C;)Lu7/B;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    return-object p0
.end method

.method public static i(III)I
    .locals 0

    .line 1
    shl-int/2addr p1, p2

    .line 2
    or-int/2addr p0, p1

    .line 3
    return p0
.end method

.method public static j(I)I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p0, v0, v0}, Lt7/b;->i(III)I

    .line 3
    .line 4
    .line 5
    move-result p0

    .line 6
    return p0
.end method

.method public static k(I)I
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    const/16 v1, 0x8

    .line 3
    .line 4
    invoke-static {p0, v0, v1}, Lt7/b;->i(III)I

    .line 5
    .line 6
    .line 7
    move-result p0

    .line 8
    return p0
.end method
