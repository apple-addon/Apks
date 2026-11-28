.class public final Lcom/apple/android/music/storeapi/bplist/c;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/storeapi/bplist/c$b;
    }
.end annotation


# static fields
.field public static final a:Ljava/util/logging/Logger;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/apple/android/music/storeapi/bplist/c;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Ljava/util/logging/Logger;->getLogger(Ljava/lang/String;)Ljava/util/logging/Logger;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sput-object v0, Lcom/apple/android/music/storeapi/bplist/c;->a:Ljava/util/logging/Logger;

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static a(Ljava/lang/Object;Ljava/util/ArrayList;Ljava/util/IdentityHashMap;Lcom/apple/android/music/storeapi/bplist/c$b;)V
    .locals 7

    .line 1
    invoke-virtual {p2, p0}, Ljava/util/IdentityHashMap;->containsKey(Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    goto/16 :goto_7

    .line 8
    .line 9
    :cond_0
    instance-of v0, p0, Ljava/util/List;

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    if-eqz v0, :cond_2

    .line 13
    .line 14
    move-object v0, p0

    .line 15
    check-cast v0, Ljava/util/List;

    .line 16
    .line 17
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    new-instance v3, Lcom/apple/android/music/storeapi/bplist/a$a;

    .line 22
    .line 23
    invoke-direct {v3, v2}, Lcom/apple/android/music/storeapi/bplist/a$a;-><init>(I)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    iget v4, p3, Lcom/apple/android/music/storeapi/bplist/c$b;->a:I

    .line 30
    .line 31
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    invoke-virtual {p2, p0, v4}, Ljava/util/IdentityHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    iget p0, p3, Lcom/apple/android/music/storeapi/bplist/c$b;->a:I

    .line 39
    .line 40
    add-int/lit8 p0, p0, 0x1

    .line 41
    .line 42
    iput p0, p3, Lcom/apple/android/music/storeapi/bplist/c$b;->a:I

    .line 43
    .line 44
    :goto_0
    if-ge v1, v2, :cond_7

    .line 45
    .line 46
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    invoke-virtual {p2, p0}, Ljava/util/IdentityHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v4

    .line 54
    check-cast v4, Ljava/lang/Integer;

    .line 55
    .line 56
    if-eqz v4, :cond_1

    .line 57
    .line 58
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 59
    .line 60
    .line 61
    move-result p0

    .line 62
    iget-object v4, v3, Lcom/apple/android/music/storeapi/bplist/a$a;->a:[I

    .line 63
    .line 64
    aput p0, v4, v1

    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_1
    iget v4, p3, Lcom/apple/android/music/storeapi/bplist/c$b;->a:I

    .line 68
    .line 69
    iget-object v5, v3, Lcom/apple/android/music/storeapi/bplist/a$a;->a:[I

    .line 70
    .line 71
    aput v4, v5, v1

    .line 72
    .line 73
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/storeapi/bplist/c;->a(Ljava/lang/Object;Ljava/util/ArrayList;Ljava/util/IdentityHashMap;Lcom/apple/android/music/storeapi/bplist/c$b;)V

    .line 74
    .line 75
    .line 76
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_2
    instance-of v0, p0, Ljava/util/Set;

    .line 80
    .line 81
    if-eqz v0, :cond_4

    .line 82
    .line 83
    move-object v0, p0

    .line 84
    check-cast v0, Ljava/util/Set;

    .line 85
    .line 86
    invoke-interface {v0}, Ljava/util/Set;->size()I

    .line 87
    .line 88
    .line 89
    move-result v2

    .line 90
    new-instance v3, Lcom/apple/android/music/storeapi/bplist/a$e;

    .line 91
    .line 92
    invoke-direct {v3, v2}, Lcom/apple/android/music/storeapi/bplist/a$e;-><init>(I)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {p1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    iget v4, p3, Lcom/apple/android/music/storeapi/bplist/c$b;->a:I

    .line 99
    .line 100
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 101
    .line 102
    .line 103
    move-result-object v4

    .line 104
    invoke-virtual {p2, p0, v4}, Ljava/util/IdentityHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    iget p0, p3, Lcom/apple/android/music/storeapi/bplist/c$b;->a:I

    .line 108
    .line 109
    add-int/lit8 p0, p0, 0x1

    .line 110
    .line 111
    iput p0, p3, Lcom/apple/android/music/storeapi/bplist/c$b;->a:I

    .line 112
    .line 113
    invoke-interface {v0}, Ljava/util/Set;->toArray()[Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object p0

    .line 117
    :goto_2
    if-ge v1, v2, :cond_7

    .line 118
    .line 119
    aget-object v0, p0, v1

    .line 120
    .line 121
    invoke-virtual {p2, v0}, Ljava/util/IdentityHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object v4

    .line 125
    check-cast v4, Ljava/lang/Integer;

    .line 126
    .line 127
    if-eqz v4, :cond_3

    .line 128
    .line 129
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 130
    .line 131
    .line 132
    move-result v0

    .line 133
    iget-object v4, v3, Lcom/apple/android/music/storeapi/bplist/a$e;->a:[I

    .line 134
    .line 135
    aput v0, v4, v1

    .line 136
    .line 137
    goto :goto_3

    .line 138
    :cond_3
    iget v4, p3, Lcom/apple/android/music/storeapi/bplist/c$b;->a:I

    .line 139
    .line 140
    iget-object v5, v3, Lcom/apple/android/music/storeapi/bplist/a$e;->a:[I

    .line 141
    .line 142
    aput v4, v5, v1

    .line 143
    .line 144
    invoke-static {v0, p1, p2, p3}, Lcom/apple/android/music/storeapi/bplist/c;->a(Ljava/lang/Object;Ljava/util/ArrayList;Ljava/util/IdentityHashMap;Lcom/apple/android/music/storeapi/bplist/c$b;)V

    .line 145
    .line 146
    .line 147
    :goto_3
    add-int/lit8 v1, v1, 0x1

    .line 148
    .line 149
    goto :goto_2

    .line 150
    :cond_4
    instance-of v0, p0, Ljava/util/Map;

    .line 151
    .line 152
    if-eqz v0, :cond_8

    .line 153
    .line 154
    move-object v0, p0

    .line 155
    check-cast v0, Ljava/util/Map;

    .line 156
    .line 157
    invoke-interface {v0}, Ljava/util/Map;->size()I

    .line 158
    .line 159
    .line 160
    move-result v2

    .line 161
    new-instance v3, Lcom/apple/android/music/storeapi/bplist/a$b;

    .line 162
    .line 163
    invoke-direct {v3, v2}, Lcom/apple/android/music/storeapi/bplist/a$b;-><init>(I)V

    .line 164
    .line 165
    .line 166
    invoke-virtual {p1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 167
    .line 168
    .line 169
    iget v4, p3, Lcom/apple/android/music/storeapi/bplist/c$b;->a:I

    .line 170
    .line 171
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 172
    .line 173
    .line 174
    move-result-object v4

    .line 175
    invoke-virtual {p2, p0, v4}, Ljava/util/IdentityHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 176
    .line 177
    .line 178
    iget p0, p3, Lcom/apple/android/music/storeapi/bplist/c$b;->a:I

    .line 179
    .line 180
    add-int/lit8 p0, p0, 0x1

    .line 181
    .line 182
    iput p0, p3, Lcom/apple/android/music/storeapi/bplist/c$b;->a:I

    .line 183
    .line 184
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 185
    .line 186
    .line 187
    move-result-object p0

    .line 188
    invoke-interface {p0}, Ljava/util/Set;->toArray()[Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    move-result-object p0

    .line 192
    :goto_4
    if-ge v1, v2, :cond_7

    .line 193
    .line 194
    aget-object v0, p0, v1

    .line 195
    .line 196
    check-cast v0, Ljava/util/Map$Entry;

    .line 197
    .line 198
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 199
    .line 200
    .line 201
    move-result-object v4

    .line 202
    invoke-virtual {p2, v4}, Ljava/util/IdentityHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 203
    .line 204
    .line 205
    move-result-object v5

    .line 206
    check-cast v5, Ljava/lang/Integer;

    .line 207
    .line 208
    if-eqz v5, :cond_5

    .line 209
    .line 210
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    .line 211
    .line 212
    .line 213
    move-result v4

    .line 214
    iget-object v5, v3, Lcom/apple/android/music/storeapi/bplist/a$b;->a:[I

    .line 215
    .line 216
    aput v4, v5, v1

    .line 217
    .line 218
    goto :goto_5

    .line 219
    :cond_5
    iget v5, p3, Lcom/apple/android/music/storeapi/bplist/c$b;->a:I

    .line 220
    .line 221
    iget-object v6, v3, Lcom/apple/android/music/storeapi/bplist/a$b;->a:[I

    .line 222
    .line 223
    aput v5, v6, v1

    .line 224
    .line 225
    invoke-static {v4, p1, p2, p3}, Lcom/apple/android/music/storeapi/bplist/c;->a(Ljava/lang/Object;Ljava/util/ArrayList;Ljava/util/IdentityHashMap;Lcom/apple/android/music/storeapi/bplist/c$b;)V

    .line 226
    .line 227
    .line 228
    :goto_5
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 229
    .line 230
    .line 231
    move-result-object v0

    .line 232
    invoke-virtual {p2, v0}, Ljava/util/IdentityHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 233
    .line 234
    .line 235
    move-result-object v4

    .line 236
    check-cast v4, Ljava/lang/Integer;

    .line 237
    .line 238
    if-eqz v4, :cond_6

    .line 239
    .line 240
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 241
    .line 242
    .line 243
    move-result v0

    .line 244
    iget-object v4, v3, Lcom/apple/android/music/storeapi/bplist/a$b;->b:[I

    .line 245
    .line 246
    aput v0, v4, v1

    .line 247
    .line 248
    goto :goto_6

    .line 249
    :cond_6
    iget v4, p3, Lcom/apple/android/music/storeapi/bplist/c$b;->a:I

    .line 250
    .line 251
    iget-object v5, v3, Lcom/apple/android/music/storeapi/bplist/a$b;->b:[I

    .line 252
    .line 253
    aput v4, v5, v1

    .line 254
    .line 255
    invoke-static {v0, p1, p2, p3}, Lcom/apple/android/music/storeapi/bplist/c;->a(Ljava/lang/Object;Ljava/util/ArrayList;Ljava/util/IdentityHashMap;Lcom/apple/android/music/storeapi/bplist/c$b;)V

    .line 256
    .line 257
    .line 258
    :goto_6
    add-int/lit8 v1, v1, 0x1

    .line 259
    .line 260
    goto :goto_4

    .line 261
    :cond_7
    :goto_7
    return-void

    .line 262
    :cond_8
    invoke-virtual {p1, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 263
    .line 264
    .line 265
    iget p1, p3, Lcom/apple/android/music/storeapi/bplist/c$b;->a:I

    .line 266
    .line 267
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 268
    .line 269
    .line 270
    move-result-object p1

    .line 271
    invoke-virtual {p2, p0, p1}, Ljava/util/IdentityHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 272
    .line 273
    .line 274
    iget p0, p3, Lcom/apple/android/music/storeapi/bplist/c$b;->a:I

    .line 275
    .line 276
    add-int/lit8 p0, p0, 0x1

    .line 277
    .line 278
    iput p0, p3, Lcom/apple/android/music/storeapi/bplist/c$b;->a:I

    .line 279
    .line 280
    return-void
.end method

.method public static b(Ljava/io/ByteArrayOutputStream;JLcom/apple/android/music/storeapi/bplist/d;)V
    .locals 9

    .line 1
    const-wide v0, 0xffffffffL

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    cmp-long v0, p1, v0

    .line 7
    .line 8
    const/16 v1, 0x10

    .line 9
    .line 10
    const/16 v2, 0x18

    .line 11
    .line 12
    const/16 v3, 0x8

    .line 13
    .line 14
    const/16 v4, 0xf

    .line 15
    .line 16
    const-wide/16 v5, 0xff

    .line 17
    .line 18
    if-lez v0, :cond_0

    .line 19
    .line 20
    invoke-static {p3, v4}, Lcom/apple/android/music/storeapi/bplist/c;->i(Lcom/apple/android/music/storeapi/bplist/d;I)I

    .line 21
    .line 22
    .line 23
    move-result p3

    .line 24
    int-to-byte p3, p3

    .line 25
    invoke-virtual {p0, p3}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 26
    .line 27
    .line 28
    sget-object p3, Lcom/apple/android/music/storeapi/bplist/d;->kCFBinaryPlistMarkerInt:Lcom/apple/android/music/storeapi/bplist/d;

    .line 29
    .line 30
    const/4 v0, 0x3

    .line 31
    invoke-static {p3, v0}, Lcom/apple/android/music/storeapi/bplist/c;->i(Lcom/apple/android/music/storeapi/bplist/d;I)I

    .line 32
    .line 33
    .line 34
    move-result p3

    .line 35
    int-to-byte p3, p3

    .line 36
    invoke-virtual {p0, p3}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 37
    .line 38
    .line 39
    const/16 p3, 0x38

    .line 40
    .line 41
    ushr-long v7, p1, p3

    .line 42
    .line 43
    and-long/2addr v7, v5

    .line 44
    long-to-int p3, v7

    .line 45
    int-to-byte p3, p3

    .line 46
    invoke-virtual {p0, p3}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 47
    .line 48
    .line 49
    const/16 p3, 0x30

    .line 50
    .line 51
    ushr-long v7, p1, p3

    .line 52
    .line 53
    and-long/2addr v7, v5

    .line 54
    long-to-int p3, v7

    .line 55
    int-to-byte p3, p3

    .line 56
    invoke-virtual {p0, p3}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 57
    .line 58
    .line 59
    const/16 p3, 0x28

    .line 60
    .line 61
    ushr-long v7, p1, p3

    .line 62
    .line 63
    and-long/2addr v7, v5

    .line 64
    long-to-int p3, v7

    .line 65
    int-to-byte p3, p3

    .line 66
    invoke-virtual {p0, p3}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 67
    .line 68
    .line 69
    const/16 p3, 0x20

    .line 70
    .line 71
    ushr-long v7, p1, p3

    .line 72
    .line 73
    and-long/2addr v7, v5

    .line 74
    long-to-int p3, v7

    .line 75
    int-to-byte p3, p3

    .line 76
    invoke-virtual {p0, p3}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 77
    .line 78
    .line 79
    ushr-long v7, p1, v2

    .line 80
    .line 81
    and-long/2addr v7, v5

    .line 82
    long-to-int p3, v7

    .line 83
    int-to-byte p3, p3

    .line 84
    invoke-virtual {p0, p3}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 85
    .line 86
    .line 87
    ushr-long v0, p1, v1

    .line 88
    .line 89
    and-long/2addr v0, v5

    .line 90
    long-to-int p3, v0

    .line 91
    int-to-byte p3, p3

    .line 92
    invoke-virtual {p0, p3}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 93
    .line 94
    .line 95
    ushr-long v0, p1, v3

    .line 96
    .line 97
    and-long/2addr v0, v5

    .line 98
    long-to-int p3, v0

    .line 99
    int-to-byte p3, p3

    .line 100
    invoke-virtual {p0, p3}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 101
    .line 102
    .line 103
    and-long/2addr p1, v5

    .line 104
    long-to-int p1, p1

    .line 105
    int-to-byte p1, p1

    .line 106
    invoke-virtual {p0, p1}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 107
    .line 108
    .line 109
    return-void

    .line 110
    :cond_0
    const-wide/32 v7, 0xffff

    .line 111
    .line 112
    .line 113
    cmp-long v0, p1, v7

    .line 114
    .line 115
    if-lez v0, :cond_1

    .line 116
    .line 117
    invoke-static {p3, v4}, Lcom/apple/android/music/storeapi/bplist/c;->i(Lcom/apple/android/music/storeapi/bplist/d;I)I

    .line 118
    .line 119
    .line 120
    move-result p3

    .line 121
    int-to-byte p3, p3

    .line 122
    invoke-virtual {p0, p3}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 123
    .line 124
    .line 125
    sget-object p3, Lcom/apple/android/music/storeapi/bplist/d;->kCFBinaryPlistMarkerInt:Lcom/apple/android/music/storeapi/bplist/d;

    .line 126
    .line 127
    const/4 v0, 0x2

    .line 128
    invoke-static {p3, v0}, Lcom/apple/android/music/storeapi/bplist/c;->i(Lcom/apple/android/music/storeapi/bplist/d;I)I

    .line 129
    .line 130
    .line 131
    move-result p3

    .line 132
    int-to-byte p3, p3

    .line 133
    invoke-virtual {p0, p3}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 134
    .line 135
    .line 136
    ushr-long v7, p1, v2

    .line 137
    .line 138
    and-long/2addr v7, v5

    .line 139
    long-to-int p3, v7

    .line 140
    int-to-byte p3, p3

    .line 141
    invoke-virtual {p0, p3}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 142
    .line 143
    .line 144
    ushr-long v0, p1, v1

    .line 145
    .line 146
    and-long/2addr v0, v5

    .line 147
    long-to-int p3, v0

    .line 148
    int-to-byte p3, p3

    .line 149
    invoke-virtual {p0, p3}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 150
    .line 151
    .line 152
    ushr-long v0, p1, v3

    .line 153
    .line 154
    and-long/2addr v0, v5

    .line 155
    long-to-int p3, v0

    .line 156
    int-to-byte p3, p3

    .line 157
    invoke-virtual {p0, p3}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 158
    .line 159
    .line 160
    and-long/2addr p1, v5

    .line 161
    long-to-int p1, p1

    .line 162
    int-to-byte p1, p1

    .line 163
    invoke-virtual {p0, p1}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 164
    .line 165
    .line 166
    return-void

    .line 167
    :cond_1
    cmp-long v0, p1, v5

    .line 168
    .line 169
    if-lez v0, :cond_2

    .line 170
    .line 171
    invoke-static {p3, v4}, Lcom/apple/android/music/storeapi/bplist/c;->i(Lcom/apple/android/music/storeapi/bplist/d;I)I

    .line 172
    .line 173
    .line 174
    move-result p3

    .line 175
    int-to-byte p3, p3

    .line 176
    invoke-virtual {p0, p3}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 177
    .line 178
    .line 179
    sget-object p3, Lcom/apple/android/music/storeapi/bplist/d;->kCFBinaryPlistMarkerInt:Lcom/apple/android/music/storeapi/bplist/d;

    .line 180
    .line 181
    const/4 v0, 0x1

    .line 182
    invoke-static {p3, v0}, Lcom/apple/android/music/storeapi/bplist/c;->i(Lcom/apple/android/music/storeapi/bplist/d;I)I

    .line 183
    .line 184
    .line 185
    move-result p3

    .line 186
    int-to-byte p3, p3

    .line 187
    invoke-virtual {p0, p3}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 188
    .line 189
    .line 190
    ushr-long v0, p1, v3

    .line 191
    .line 192
    and-long/2addr v0, v5

    .line 193
    long-to-int p3, v0

    .line 194
    int-to-byte p3, p3

    .line 195
    invoke-virtual {p0, p3}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 196
    .line 197
    .line 198
    and-long/2addr p1, v5

    .line 199
    long-to-int p1, p1

    .line 200
    int-to-byte p1, p1

    .line 201
    invoke-virtual {p0, p1}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 202
    .line 203
    .line 204
    return-void

    .line 205
    :cond_2
    const-wide/16 v0, 0xf

    .line 206
    .line 207
    cmp-long v2, p1, v0

    .line 208
    .line 209
    if-ltz v2, :cond_3

    .line 210
    .line 211
    invoke-static {p3, v4}, Lcom/apple/android/music/storeapi/bplist/c;->i(Lcom/apple/android/music/storeapi/bplist/d;I)I

    .line 212
    .line 213
    .line 214
    move-result p3

    .line 215
    int-to-byte p3, p3

    .line 216
    invoke-virtual {p0, p3}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 217
    .line 218
    .line 219
    sget-object p3, Lcom/apple/android/music/storeapi/bplist/d;->kCFBinaryPlistMarkerInt:Lcom/apple/android/music/storeapi/bplist/d;

    .line 220
    .line 221
    const/4 v0, 0x0

    .line 222
    invoke-static {p3, v0}, Lcom/apple/android/music/storeapi/bplist/c;->i(Lcom/apple/android/music/storeapi/bplist/d;I)I

    .line 223
    .line 224
    .line 225
    move-result p3

    .line 226
    int-to-byte p3, p3

    .line 227
    invoke-virtual {p0, p3}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 228
    .line 229
    .line 230
    and-long/2addr p1, v5

    .line 231
    long-to-int p1, p1

    .line 232
    int-to-byte p1, p1

    .line 233
    invoke-virtual {p0, p1}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 234
    .line 235
    .line 236
    return-void

    .line 237
    :cond_3
    and-long/2addr p1, v0

    .line 238
    long-to-int p1, p1

    .line 239
    int-to-byte p1, p1

    .line 240
    invoke-static {p3, p1}, Lcom/apple/android/music/storeapi/bplist/c;->i(Lcom/apple/android/music/storeapi/bplist/d;I)I

    .line 241
    .line 242
    .line 243
    move-result p1

    .line 244
    int-to-byte p1, p1

    .line 245
    invoke-virtual {p0, p1}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 246
    .line 247
    .line 248
    return-void
.end method

.method public static c(Ljava/io/ByteArrayOutputStream;Lcom/apple/android/music/storeapi/bplist/d;Ljava/lang/Object;I)V
    .locals 18
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p3

    .line 4
    .line 5
    sget-object v2, Lcom/apple/android/music/storeapi/bplist/c$a;->a:[I

    .line 6
    .line 7
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Enum;->ordinal()I

    .line 8
    .line 9
    .line 10
    move-result v3

    .line 11
    aget v2, v2, v3

    .line 12
    .line 13
    const-string v3, "UTF-8"

    .line 14
    .line 15
    const/16 v4, 0x20

    .line 16
    .line 17
    const/16 v5, 0x28

    .line 18
    .line 19
    const/16 v6, 0x30

    .line 20
    .line 21
    const-wide/16 v7, 0xff

    .line 22
    .line 23
    const/16 v9, 0x38

    .line 24
    .line 25
    const/16 v10, 0x10

    .line 26
    .line 27
    const/16 v11, 0x18

    .line 28
    .line 29
    const/4 v12, 0x3

    .line 30
    const/16 v13, 0x8

    .line 31
    .line 32
    const/4 v14, 0x1

    .line 33
    const/4 v15, 0x0

    .line 34
    packed-switch v2, :pswitch_data_0

    .line 35
    .line 36
    .line 37
    sget-object v0, Ljava/util/logging/Level;->WARNING:Ljava/util/logging/Level;

    .line 38
    .line 39
    new-instance v1, Ljava/lang/StringBuilder;

    .line 40
    .line 41
    const-string v2, "Failed to translate binary plist marker "

    .line 42
    .line 43
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    move-object/from16 v2, p1

    .line 47
    .line 48
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    sget-object v2, Lcom/apple/android/music/storeapi/bplist/c;->a:Ljava/util/logging/Logger;

    .line 56
    .line 57
    invoke-virtual {v2, v0, v1}, Ljava/util/logging/Logger;->log(Ljava/util/logging/Level;Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    return-void

    .line 61
    :pswitch_0
    move-object/from16 v2, p2

    .line 62
    .line 63
    check-cast v2, Lcom/apple/android/music/storeapi/bplist/a$b;

    .line 64
    .line 65
    iget-object v3, v2, Lcom/apple/android/music/storeapi/bplist/a$b;->a:[I

    .line 66
    .line 67
    array-length v3, v3

    .line 68
    int-to-long v4, v3

    .line 69
    sget-object v6, Lcom/apple/android/music/storeapi/bplist/d;->kCFBinaryPlistMarkerDict:Lcom/apple/android/music/storeapi/bplist/d;

    .line 70
    .line 71
    invoke-static {v0, v4, v5, v6}, Lcom/apple/android/music/storeapi/bplist/c;->b(Ljava/io/ByteArrayOutputStream;JLcom/apple/android/music/storeapi/bplist/d;)V

    .line 72
    .line 73
    .line 74
    move v4, v15

    .line 75
    :goto_0
    if-ge v4, v3, :cond_0

    .line 76
    .line 77
    iget-object v5, v2, Lcom/apple/android/music/storeapi/bplist/a$b;->a:[I

    .line 78
    .line 79
    aget v5, v5, v4

    .line 80
    .line 81
    int-to-long v5, v5

    .line 82
    invoke-static {v0, v5, v6, v1}, Lcom/apple/android/music/storeapi/bplist/c;->d(Ljava/io/ByteArrayOutputStream;JI)V

    .line 83
    .line 84
    .line 85
    add-int/lit8 v4, v4, 0x1

    .line 86
    .line 87
    goto :goto_0

    .line 88
    :cond_0
    :goto_1
    if-ge v15, v3, :cond_1

    .line 89
    .line 90
    iget-object v4, v2, Lcom/apple/android/music/storeapi/bplist/a$b;->b:[I

    .line 91
    .line 92
    aget v4, v4, v15

    .line 93
    .line 94
    int-to-long v4, v4

    .line 95
    invoke-static {v0, v4, v5, v1}, Lcom/apple/android/music/storeapi/bplist/c;->d(Ljava/io/ByteArrayOutputStream;JI)V

    .line 96
    .line 97
    .line 98
    add-int/lit8 v15, v15, 0x1

    .line 99
    .line 100
    goto :goto_1

    .line 101
    :pswitch_1
    move-object/from16 v2, p2

    .line 102
    .line 103
    check-cast v2, Lcom/apple/android/music/storeapi/bplist/a$e;

    .line 104
    .line 105
    iget-object v3, v2, Lcom/apple/android/music/storeapi/bplist/a$e;->a:[I

    .line 106
    .line 107
    array-length v3, v3

    .line 108
    int-to-long v4, v3

    .line 109
    sget-object v6, Lcom/apple/android/music/storeapi/bplist/d;->kCFBinaryPlistMarkerSet:Lcom/apple/android/music/storeapi/bplist/d;

    .line 110
    .line 111
    invoke-static {v0, v4, v5, v6}, Lcom/apple/android/music/storeapi/bplist/c;->b(Ljava/io/ByteArrayOutputStream;JLcom/apple/android/music/storeapi/bplist/d;)V

    .line 112
    .line 113
    .line 114
    :goto_2
    if-ge v15, v3, :cond_1

    .line 115
    .line 116
    iget-object v4, v2, Lcom/apple/android/music/storeapi/bplist/a$e;->a:[I

    .line 117
    .line 118
    aget v4, v4, v15

    .line 119
    .line 120
    int-to-long v4, v4

    .line 121
    invoke-static {v0, v4, v5, v1}, Lcom/apple/android/music/storeapi/bplist/c;->d(Ljava/io/ByteArrayOutputStream;JI)V

    .line 122
    .line 123
    .line 124
    add-int/lit8 v15, v15, 0x1

    .line 125
    .line 126
    goto :goto_2

    .line 127
    :pswitch_2
    move-object/from16 v2, p2

    .line 128
    .line 129
    check-cast v2, Lcom/apple/android/music/storeapi/bplist/a$a;

    .line 130
    .line 131
    iget-object v3, v2, Lcom/apple/android/music/storeapi/bplist/a$a;->a:[I

    .line 132
    .line 133
    array-length v3, v3

    .line 134
    int-to-long v4, v3

    .line 135
    sget-object v6, Lcom/apple/android/music/storeapi/bplist/d;->kCFBinaryPlistMarkerArray:Lcom/apple/android/music/storeapi/bplist/d;

    .line 136
    .line 137
    invoke-static {v0, v4, v5, v6}, Lcom/apple/android/music/storeapi/bplist/c;->b(Ljava/io/ByteArrayOutputStream;JLcom/apple/android/music/storeapi/bplist/d;)V

    .line 138
    .line 139
    .line 140
    :goto_3
    if-ge v15, v3, :cond_1

    .line 141
    .line 142
    iget-object v4, v2, Lcom/apple/android/music/storeapi/bplist/a$a;->a:[I

    .line 143
    .line 144
    aget v4, v4, v15

    .line 145
    .line 146
    int-to-long v4, v4

    .line 147
    invoke-static {v0, v4, v5, v1}, Lcom/apple/android/music/storeapi/bplist/c;->d(Ljava/io/ByteArrayOutputStream;JI)V

    .line 148
    .line 149
    .line 150
    add-int/lit8 v15, v15, 0x1

    .line 151
    .line 152
    goto :goto_3

    .line 153
    :cond_1
    return-void

    .line 154
    :pswitch_3
    move-object/from16 v1, p2

    .line 155
    .line 156
    check-cast v1, Lcom/apple/android/music/storeapi/bplist/f;

    .line 157
    .line 158
    if-eqz v1, :cond_4

    .line 159
    .line 160
    iget v1, v1, Lcom/apple/android/music/storeapi/bplist/f;->a:I

    .line 161
    .line 162
    if-ltz v1, :cond_4

    .line 163
    .line 164
    const/16 v2, 0xff

    .line 165
    .line 166
    if-gt v1, v2, :cond_2

    .line 167
    .line 168
    sget-object v2, Lcom/apple/android/music/storeapi/bplist/d;->kCFBinaryPlistMarkerUID:Lcom/apple/android/music/storeapi/bplist/d;

    .line 169
    .line 170
    invoke-static {v2, v15}, Lcom/apple/android/music/storeapi/bplist/c;->i(Lcom/apple/android/music/storeapi/bplist/d;I)I

    .line 171
    .line 172
    .line 173
    move-result v2

    .line 174
    int-to-byte v2, v2

    .line 175
    invoke-virtual {v0, v2}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 176
    .line 177
    .line 178
    int-to-byte v1, v1

    .line 179
    invoke-virtual {v0, v1}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 180
    .line 181
    .line 182
    return-void

    .line 183
    :cond_2
    const v3, 0xffff

    .line 184
    .line 185
    .line 186
    if-gt v1, v3, :cond_3

    .line 187
    .line 188
    sget-object v3, Lcom/apple/android/music/storeapi/bplist/d;->kCFBinaryPlistMarkerUID:Lcom/apple/android/music/storeapi/bplist/d;

    .line 189
    .line 190
    invoke-static {v3, v14}, Lcom/apple/android/music/storeapi/bplist/c;->i(Lcom/apple/android/music/storeapi/bplist/d;I)I

    .line 191
    .line 192
    .line 193
    move-result v3

    .line 194
    int-to-byte v3, v3

    .line 195
    invoke-virtual {v0, v3}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 196
    .line 197
    .line 198
    ushr-int/lit8 v3, v1, 0x8

    .line 199
    .line 200
    and-int/2addr v3, v2

    .line 201
    int-to-byte v3, v3

    .line 202
    invoke-virtual {v0, v3}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 203
    .line 204
    .line 205
    and-int/2addr v1, v2

    .line 206
    int-to-byte v1, v1

    .line 207
    invoke-virtual {v0, v1}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 208
    .line 209
    .line 210
    return-void

    .line 211
    :cond_3
    sget-object v3, Lcom/apple/android/music/storeapi/bplist/d;->kCFBinaryPlistMarkerUID:Lcom/apple/android/music/storeapi/bplist/d;

    .line 212
    .line 213
    invoke-static {v3, v12}, Lcom/apple/android/music/storeapi/bplist/c;->i(Lcom/apple/android/music/storeapi/bplist/d;I)I

    .line 214
    .line 215
    .line 216
    move-result v3

    .line 217
    int-to-byte v3, v3

    .line 218
    invoke-virtual {v0, v3}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 219
    .line 220
    .line 221
    ushr-int/lit8 v3, v1, 0x18

    .line 222
    .line 223
    and-int/2addr v3, v2

    .line 224
    int-to-byte v3, v3

    .line 225
    invoke-virtual {v0, v3}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 226
    .line 227
    .line 228
    ushr-int/lit8 v3, v1, 0x10

    .line 229
    .line 230
    and-int/2addr v3, v2

    .line 231
    int-to-byte v3, v3

    .line 232
    invoke-virtual {v0, v3}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 233
    .line 234
    .line 235
    ushr-int/lit8 v3, v1, 0x8

    .line 236
    .line 237
    and-int/2addr v3, v2

    .line 238
    int-to-byte v3, v3

    .line 239
    invoke-virtual {v0, v3}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 240
    .line 241
    .line 242
    and-int/2addr v1, v2

    .line 243
    int-to-byte v1, v1

    .line 244
    invoke-virtual {v0, v1}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 245
    .line 246
    .line 247
    return-void

    .line 248
    :cond_4
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 249
    .line 250
    const-string v1, "UID should be non-null and positive"

    .line 251
    .line 252
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 253
    .line 254
    .line 255
    throw v0

    .line 256
    :pswitch_4
    move-object/from16 v1, p2

    .line 257
    .line 258
    check-cast v1, Ljava/lang/String;

    .line 259
    .line 260
    invoke-static {v3}, Ljava/nio/charset/Charset;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    .line 261
    .line 262
    .line 263
    move-result-object v2

    .line 264
    const-string v3, "UTF-16BE"

    .line 265
    .line 266
    invoke-static {v3}, Ljava/nio/charset/Charset;->isSupported(Ljava/lang/String;)Z

    .line 267
    .line 268
    .line 269
    move-result v4

    .line 270
    if-eqz v4, :cond_5

    .line 271
    .line 272
    invoke-static {v3}, Ljava/nio/charset/Charset;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    .line 273
    .line 274
    .line 275
    move-result-object v2

    .line 276
    :cond_5
    invoke-virtual {v1, v2}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 277
    .line 278
    .line 279
    move-result-object v2

    .line 280
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 281
    .line 282
    .line 283
    move-result v1

    .line 284
    int-to-long v3, v1

    .line 285
    sget-object v1, Lcom/apple/android/music/storeapi/bplist/d;->kCFBinaryPlistMarkerUnicode16String:Lcom/apple/android/music/storeapi/bplist/d;

    .line 286
    .line 287
    invoke-static {v0, v3, v4, v1}, Lcom/apple/android/music/storeapi/bplist/c;->b(Ljava/io/ByteArrayOutputStream;JLcom/apple/android/music/storeapi/bplist/d;)V

    .line 288
    .line 289
    .line 290
    invoke-virtual {v0, v2}, Ljava/io/OutputStream;->write([B)V

    .line 291
    .line 292
    .line 293
    return-void

    .line 294
    :pswitch_5
    move-object/from16 v1, p2

    .line 295
    .line 296
    check-cast v1, Ljava/lang/String;

    .line 297
    .line 298
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 299
    .line 300
    .line 301
    move-result v2

    .line 302
    int-to-long v4, v2

    .line 303
    sget-object v2, Lcom/apple/android/music/storeapi/bplist/d;->kCFBinaryPlistMarkerASCIIString:Lcom/apple/android/music/storeapi/bplist/d;

    .line 304
    .line 305
    invoke-static {v0, v4, v5, v2}, Lcom/apple/android/music/storeapi/bplist/c;->b(Ljava/io/ByteArrayOutputStream;JLcom/apple/android/music/storeapi/bplist/d;)V

    .line 306
    .line 307
    .line 308
    invoke-virtual {v1, v3}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    .line 309
    .line 310
    .line 311
    move-result-object v1

    .line 312
    invoke-virtual {v0, v1}, Ljava/io/OutputStream;->write([B)V

    .line 313
    .line 314
    .line 315
    return-void

    .line 316
    :pswitch_6
    move-object/from16 v1, p2

    .line 317
    .line 318
    check-cast v1, [B

    .line 319
    .line 320
    array-length v2, v1

    .line 321
    int-to-long v2, v2

    .line 322
    sget-object v4, Lcom/apple/android/music/storeapi/bplist/d;->kCFBinaryPlistMarkerData:Lcom/apple/android/music/storeapi/bplist/d;

    .line 323
    .line 324
    invoke-static {v0, v2, v3, v4}, Lcom/apple/android/music/storeapi/bplist/c;->b(Ljava/io/ByteArrayOutputStream;JLcom/apple/android/music/storeapi/bplist/d;)V

    .line 325
    .line 326
    .line 327
    invoke-virtual {v0, v1}, Ljava/io/OutputStream;->write([B)V

    .line 328
    .line 329
    .line 330
    return-void

    .line 331
    :pswitch_7
    move-object/from16 v1, p2

    .line 332
    .line 333
    check-cast v1, Ljava/util/Date;

    .line 334
    .line 335
    invoke-virtual {v1}, Ljava/util/Date;->getTime()J

    .line 336
    .line 337
    .line 338
    move-result-wide v1

    .line 339
    long-to-double v1, v1

    .line 340
    const-wide v14, 0x408f400000000000L    # 1000.0

    .line 341
    .line 342
    .line 343
    .line 344
    .line 345
    div-double/2addr v1, v14

    .line 346
    const-wide v14, 0x41cd27e440000000L    # 9.783072E8

    .line 347
    .line 348
    .line 349
    .line 350
    .line 351
    sub-double/2addr v1, v14

    .line 352
    sget-object v3, Lcom/apple/android/music/storeapi/bplist/d;->kCFBinaryPlistMarkerDate:Lcom/apple/android/music/storeapi/bplist/d;

    .line 353
    .line 354
    invoke-static {v3, v12}, Lcom/apple/android/music/storeapi/bplist/c;->i(Lcom/apple/android/music/storeapi/bplist/d;I)I

    .line 355
    .line 356
    .line 357
    move-result v3

    .line 358
    int-to-byte v3, v3

    .line 359
    invoke-virtual {v0, v3}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 360
    .line 361
    .line 362
    invoke-static {v1, v2}, Ljava/lang/Double;->doubleToRawLongBits(D)J

    .line 363
    .line 364
    .line 365
    move-result-wide v1

    .line 366
    ushr-long v14, v1, v9

    .line 367
    .line 368
    and-long/2addr v14, v7

    .line 369
    long-to-int v3, v14

    .line 370
    int-to-byte v3, v3

    .line 371
    invoke-virtual {v0, v3}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 372
    .line 373
    .line 374
    ushr-long v14, v1, v6

    .line 375
    .line 376
    and-long/2addr v14, v7

    .line 377
    long-to-int v3, v14

    .line 378
    int-to-byte v3, v3

    .line 379
    invoke-virtual {v0, v3}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 380
    .line 381
    .line 382
    ushr-long v5, v1, v5

    .line 383
    .line 384
    and-long/2addr v5, v7

    .line 385
    long-to-int v3, v5

    .line 386
    int-to-byte v3, v3

    .line 387
    invoke-virtual {v0, v3}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 388
    .line 389
    .line 390
    ushr-long v3, v1, v4

    .line 391
    .line 392
    and-long/2addr v3, v7

    .line 393
    long-to-int v3, v3

    .line 394
    int-to-byte v3, v3

    .line 395
    invoke-virtual {v0, v3}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 396
    .line 397
    .line 398
    ushr-long v3, v1, v11

    .line 399
    .line 400
    and-long/2addr v3, v7

    .line 401
    long-to-int v3, v3

    .line 402
    int-to-byte v3, v3

    .line 403
    invoke-virtual {v0, v3}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 404
    .line 405
    .line 406
    ushr-long v3, v1, v10

    .line 407
    .line 408
    and-long/2addr v3, v7

    .line 409
    long-to-int v3, v3

    .line 410
    int-to-byte v3, v3

    .line 411
    invoke-virtual {v0, v3}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 412
    .line 413
    .line 414
    ushr-long v3, v1, v13

    .line 415
    .line 416
    and-long/2addr v3, v7

    .line 417
    long-to-int v3, v3

    .line 418
    int-to-byte v3, v3

    .line 419
    invoke-virtual {v0, v3}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 420
    .line 421
    .line 422
    and-long/2addr v1, v7

    .line 423
    long-to-int v1, v1

    .line 424
    int-to-byte v1, v1

    .line 425
    invoke-virtual {v0, v1}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 426
    .line 427
    .line 428
    return-void

    .line 429
    :pswitch_8
    move-object/from16 v1, p2

    .line 430
    .line 431
    check-cast v1, Ljava/lang/Number;

    .line 432
    .line 433
    invoke-virtual {v1}, Ljava/lang/Number;->doubleValue()D

    .line 434
    .line 435
    .line 436
    move-result-wide v1

    .line 437
    sget-object v3, Lcom/apple/android/music/storeapi/bplist/d;->kCFBinaryPlistMarkerReal:Lcom/apple/android/music/storeapi/bplist/d;

    .line 438
    .line 439
    invoke-static {v3, v12}, Lcom/apple/android/music/storeapi/bplist/c;->i(Lcom/apple/android/music/storeapi/bplist/d;I)I

    .line 440
    .line 441
    .line 442
    move-result v3

    .line 443
    int-to-byte v3, v3

    .line 444
    invoke-virtual {v0, v3}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 445
    .line 446
    .line 447
    invoke-static {v1, v2}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 448
    .line 449
    .line 450
    move-result-wide v1

    .line 451
    ushr-long v14, v1, v9

    .line 452
    .line 453
    and-long/2addr v14, v7

    .line 454
    long-to-int v3, v14

    .line 455
    int-to-byte v3, v3

    .line 456
    invoke-virtual {v0, v3}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 457
    .line 458
    .line 459
    ushr-long v14, v1, v6

    .line 460
    .line 461
    and-long/2addr v14, v7

    .line 462
    long-to-int v3, v14

    .line 463
    int-to-byte v3, v3

    .line 464
    invoke-virtual {v0, v3}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 465
    .line 466
    .line 467
    ushr-long v5, v1, v5

    .line 468
    .line 469
    and-long/2addr v5, v7

    .line 470
    long-to-int v3, v5

    .line 471
    int-to-byte v3, v3

    .line 472
    invoke-virtual {v0, v3}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 473
    .line 474
    .line 475
    ushr-long v3, v1, v4

    .line 476
    .line 477
    and-long/2addr v3, v7

    .line 478
    long-to-int v3, v3

    .line 479
    int-to-byte v3, v3

    .line 480
    invoke-virtual {v0, v3}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 481
    .line 482
    .line 483
    ushr-long v3, v1, v11

    .line 484
    .line 485
    and-long/2addr v3, v7

    .line 486
    long-to-int v3, v3

    .line 487
    int-to-byte v3, v3

    .line 488
    invoke-virtual {v0, v3}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 489
    .line 490
    .line 491
    ushr-long v3, v1, v10

    .line 492
    .line 493
    and-long/2addr v3, v7

    .line 494
    long-to-int v3, v3

    .line 495
    int-to-byte v3, v3

    .line 496
    invoke-virtual {v0, v3}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 497
    .line 498
    .line 499
    ushr-long v3, v1, v13

    .line 500
    .line 501
    and-long/2addr v3, v7

    .line 502
    long-to-int v3, v3

    .line 503
    int-to-byte v3, v3

    .line 504
    invoke-virtual {v0, v3}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 505
    .line 506
    .line 507
    and-long/2addr v1, v7

    .line 508
    long-to-int v1, v1

    .line 509
    int-to-byte v1, v1

    .line 510
    invoke-virtual {v0, v1}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 511
    .line 512
    .line 513
    return-void

    .line 514
    :pswitch_9
    move-object/from16 v1, p2

    .line 515
    .line 516
    check-cast v1, Ljava/lang/Number;

    .line 517
    .line 518
    invoke-virtual {v1}, Ljava/lang/Number;->longValue()J

    .line 519
    .line 520
    .line 521
    move-result-wide v1

    .line 522
    const-wide/16 v16, 0x0

    .line 523
    .line 524
    cmp-long v3, v1, v16

    .line 525
    .line 526
    if-gez v3, :cond_6

    .line 527
    .line 528
    sget-object v3, Lcom/apple/android/music/storeapi/bplist/d;->kCFBinaryPlistMarkerInt:Lcom/apple/android/music/storeapi/bplist/d;

    .line 529
    .line 530
    invoke-static {v3, v12}, Lcom/apple/android/music/storeapi/bplist/c;->i(Lcom/apple/android/music/storeapi/bplist/d;I)I

    .line 531
    .line 532
    .line 533
    move-result v3

    .line 534
    int-to-byte v3, v3

    .line 535
    invoke-virtual {v0, v3}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 536
    .line 537
    .line 538
    ushr-long v14, v1, v9

    .line 539
    .line 540
    and-long/2addr v14, v7

    .line 541
    long-to-int v3, v14

    .line 542
    int-to-byte v3, v3

    .line 543
    invoke-virtual {v0, v3}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 544
    .line 545
    .line 546
    ushr-long v14, v1, v6

    .line 547
    .line 548
    and-long/2addr v14, v7

    .line 549
    long-to-int v3, v14

    .line 550
    int-to-byte v3, v3

    .line 551
    invoke-virtual {v0, v3}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 552
    .line 553
    .line 554
    ushr-long v5, v1, v5

    .line 555
    .line 556
    and-long/2addr v5, v7

    .line 557
    long-to-int v3, v5

    .line 558
    int-to-byte v3, v3

    .line 559
    invoke-virtual {v0, v3}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 560
    .line 561
    .line 562
    ushr-long v3, v1, v4

    .line 563
    .line 564
    and-long/2addr v3, v7

    .line 565
    long-to-int v3, v3

    .line 566
    int-to-byte v3, v3

    .line 567
    invoke-virtual {v0, v3}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 568
    .line 569
    .line 570
    ushr-long v3, v1, v11

    .line 571
    .line 572
    and-long/2addr v3, v7

    .line 573
    long-to-int v3, v3

    .line 574
    int-to-byte v3, v3

    .line 575
    invoke-virtual {v0, v3}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 576
    .line 577
    .line 578
    ushr-long v3, v1, v10

    .line 579
    .line 580
    and-long/2addr v3, v7

    .line 581
    long-to-int v3, v3

    .line 582
    int-to-byte v3, v3

    .line 583
    invoke-virtual {v0, v3}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 584
    .line 585
    .line 586
    ushr-long v3, v1, v13

    .line 587
    .line 588
    and-long/2addr v3, v7

    .line 589
    long-to-int v3, v3

    .line 590
    int-to-byte v3, v3

    .line 591
    invoke-virtual {v0, v3}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 592
    .line 593
    .line 594
    and-long/2addr v1, v7

    .line 595
    long-to-int v1, v1

    .line 596
    int-to-byte v1, v1

    .line 597
    invoke-virtual {v0, v1}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 598
    .line 599
    .line 600
    return-void

    .line 601
    :cond_6
    cmp-long v3, v1, v7

    .line 602
    .line 603
    if-gtz v3, :cond_7

    .line 604
    .line 605
    sget-object v3, Lcom/apple/android/music/storeapi/bplist/d;->kCFBinaryPlistMarkerInt:Lcom/apple/android/music/storeapi/bplist/d;

    .line 606
    .line 607
    invoke-static {v3, v15}, Lcom/apple/android/music/storeapi/bplist/c;->i(Lcom/apple/android/music/storeapi/bplist/d;I)I

    .line 608
    .line 609
    .line 610
    move-result v3

    .line 611
    int-to-byte v3, v3

    .line 612
    invoke-virtual {v0, v3}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 613
    .line 614
    .line 615
    and-long/2addr v1, v7

    .line 616
    long-to-int v1, v1

    .line 617
    int-to-byte v1, v1

    .line 618
    invoke-virtual {v0, v1}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 619
    .line 620
    .line 621
    return-void

    .line 622
    :cond_7
    const-wide/32 v15, 0xffff

    .line 623
    .line 624
    .line 625
    cmp-long v3, v1, v15

    .line 626
    .line 627
    if-gtz v3, :cond_8

    .line 628
    .line 629
    sget-object v3, Lcom/apple/android/music/storeapi/bplist/d;->kCFBinaryPlistMarkerInt:Lcom/apple/android/music/storeapi/bplist/d;

    .line 630
    .line 631
    invoke-static {v3, v14}, Lcom/apple/android/music/storeapi/bplist/c;->i(Lcom/apple/android/music/storeapi/bplist/d;I)I

    .line 632
    .line 633
    .line 634
    move-result v3

    .line 635
    int-to-byte v3, v3

    .line 636
    invoke-virtual {v0, v3}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 637
    .line 638
    .line 639
    ushr-long v3, v1, v13

    .line 640
    .line 641
    and-long/2addr v3, v7

    .line 642
    long-to-int v3, v3

    .line 643
    int-to-byte v3, v3

    .line 644
    invoke-virtual {v0, v3}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 645
    .line 646
    .line 647
    and-long/2addr v1, v7

    .line 648
    long-to-int v1, v1

    .line 649
    int-to-byte v1, v1

    .line 650
    invoke-virtual {v0, v1}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 651
    .line 652
    .line 653
    return-void

    .line 654
    :cond_8
    const-wide v14, 0xffffffffL

    .line 655
    .line 656
    .line 657
    .line 658
    .line 659
    cmp-long v3, v1, v14

    .line 660
    .line 661
    if-gtz v3, :cond_9

    .line 662
    .line 663
    sget-object v3, Lcom/apple/android/music/storeapi/bplist/d;->kCFBinaryPlistMarkerInt:Lcom/apple/android/music/storeapi/bplist/d;

    .line 664
    .line 665
    const/4 v4, 0x2

    .line 666
    invoke-static {v3, v4}, Lcom/apple/android/music/storeapi/bplist/c;->i(Lcom/apple/android/music/storeapi/bplist/d;I)I

    .line 667
    .line 668
    .line 669
    move-result v3

    .line 670
    int-to-byte v3, v3

    .line 671
    invoke-virtual {v0, v3}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 672
    .line 673
    .line 674
    ushr-long v3, v1, v11

    .line 675
    .line 676
    and-long/2addr v3, v7

    .line 677
    long-to-int v3, v3

    .line 678
    int-to-byte v3, v3

    .line 679
    invoke-virtual {v0, v3}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 680
    .line 681
    .line 682
    ushr-long v3, v1, v10

    .line 683
    .line 684
    and-long/2addr v3, v7

    .line 685
    long-to-int v3, v3

    .line 686
    int-to-byte v3, v3

    .line 687
    invoke-virtual {v0, v3}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 688
    .line 689
    .line 690
    ushr-long v3, v1, v13

    .line 691
    .line 692
    and-long/2addr v3, v7

    .line 693
    long-to-int v3, v3

    .line 694
    int-to-byte v3, v3

    .line 695
    invoke-virtual {v0, v3}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 696
    .line 697
    .line 698
    and-long/2addr v1, v7

    .line 699
    long-to-int v1, v1

    .line 700
    int-to-byte v1, v1

    .line 701
    invoke-virtual {v0, v1}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 702
    .line 703
    .line 704
    return-void

    .line 705
    :cond_9
    sget-object v3, Lcom/apple/android/music/storeapi/bplist/d;->kCFBinaryPlistMarkerInt:Lcom/apple/android/music/storeapi/bplist/d;

    .line 706
    .line 707
    invoke-static {v3, v12}, Lcom/apple/android/music/storeapi/bplist/c;->i(Lcom/apple/android/music/storeapi/bplist/d;I)I

    .line 708
    .line 709
    .line 710
    move-result v3

    .line 711
    int-to-byte v3, v3

    .line 712
    invoke-virtual {v0, v3}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 713
    .line 714
    .line 715
    ushr-long v14, v1, v9

    .line 716
    .line 717
    and-long/2addr v14, v7

    .line 718
    long-to-int v3, v14

    .line 719
    int-to-byte v3, v3

    .line 720
    invoke-virtual {v0, v3}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 721
    .line 722
    .line 723
    ushr-long v14, v1, v6

    .line 724
    .line 725
    and-long/2addr v14, v7

    .line 726
    long-to-int v3, v14

    .line 727
    int-to-byte v3, v3

    .line 728
    invoke-virtual {v0, v3}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 729
    .line 730
    .line 731
    ushr-long v5, v1, v5

    .line 732
    .line 733
    and-long/2addr v5, v7

    .line 734
    long-to-int v3, v5

    .line 735
    int-to-byte v3, v3

    .line 736
    invoke-virtual {v0, v3}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 737
    .line 738
    .line 739
    ushr-long v3, v1, v4

    .line 740
    .line 741
    and-long/2addr v3, v7

    .line 742
    long-to-int v3, v3

    .line 743
    int-to-byte v3, v3

    .line 744
    invoke-virtual {v0, v3}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 745
    .line 746
    .line 747
    ushr-long v3, v1, v11

    .line 748
    .line 749
    and-long/2addr v3, v7

    .line 750
    long-to-int v3, v3

    .line 751
    int-to-byte v3, v3

    .line 752
    invoke-virtual {v0, v3}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 753
    .line 754
    .line 755
    ushr-long v3, v1, v10

    .line 756
    .line 757
    and-long/2addr v3, v7

    .line 758
    long-to-int v3, v3

    .line 759
    int-to-byte v3, v3

    .line 760
    invoke-virtual {v0, v3}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 761
    .line 762
    .line 763
    ushr-long v3, v1, v13

    .line 764
    .line 765
    and-long/2addr v3, v7

    .line 766
    long-to-int v3, v3

    .line 767
    int-to-byte v3, v3

    .line 768
    invoke-virtual {v0, v3}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 769
    .line 770
    .line 771
    and-long/2addr v1, v7

    .line 772
    long-to-int v1, v1

    .line 773
    int-to-byte v1, v1

    .line 774
    invoke-virtual {v0, v1}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 775
    .line 776
    .line 777
    return-void

    .line 778
    :pswitch_a
    sget-object v1, Lcom/apple/android/music/storeapi/bplist/d;->kCFBinaryPlistMarkerFill:Lcom/apple/android/music/storeapi/bplist/d;

    .line 779
    .line 780
    iget v1, v1, Lcom/apple/android/music/storeapi/bplist/d;->_value:I

    .line 781
    .line 782
    int-to-byte v1, v1

    .line 783
    invoke-virtual {v0, v1}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 784
    .line 785
    .line 786
    return-void

    .line 787
    :pswitch_b
    move-object/from16 v1, p2

    .line 788
    .line 789
    check-cast v1, Ljava/lang/Boolean;

    .line 790
    .line 791
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 792
    .line 793
    .line 794
    move-result v1

    .line 795
    if-eqz v1, :cond_a

    .line 796
    .line 797
    sget-object v1, Lcom/apple/android/music/storeapi/bplist/d;->kCFBinaryPlistMarkerTrue:Lcom/apple/android/music/storeapi/bplist/d;

    .line 798
    .line 799
    :goto_4
    iget v1, v1, Lcom/apple/android/music/storeapi/bplist/d;->_value:I

    .line 800
    .line 801
    int-to-byte v1, v1

    .line 802
    goto :goto_5

    .line 803
    :cond_a
    sget-object v1, Lcom/apple/android/music/storeapi/bplist/d;->kCFBinaryPlistMarkerFalse:Lcom/apple/android/music/storeapi/bplist/d;

    .line 804
    .line 805
    goto :goto_4

    .line 806
    :goto_5
    invoke-virtual {v0, v1}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 807
    .line 808
    .line 809
    return-void

    .line 810
    :pswitch_c
    sget-object v1, Lcom/apple/android/music/storeapi/bplist/d;->kCFBinaryPlistMarkerNull:Lcom/apple/android/music/storeapi/bplist/d;

    .line 811
    .line 812
    iget v1, v1, Lcom/apple/android/music/storeapi/bplist/d;->_value:I

    .line 813
    .line 814
    int-to-byte v1, v1

    .line 815
    invoke-virtual {v0, v1}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 816
    .line 817
    .line 818
    return-void

    .line 819
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_c
        :pswitch_b
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static d(Ljava/io/ByteArrayOutputStream;JI)V
    .locals 7

    .line 1
    const/16 v0, 0x10

    .line 2
    .line 3
    const/16 v1, 0x18

    .line 4
    .line 5
    const-wide/16 v2, 0xff

    .line 6
    .line 7
    const/16 v4, 0x8

    .line 8
    .line 9
    if-ne p3, v4, :cond_0

    .line 10
    .line 11
    const/16 p3, 0x38

    .line 12
    .line 13
    ushr-long v5, p1, p3

    .line 14
    .line 15
    and-long/2addr v5, v2

    .line 16
    long-to-int p3, v5

    .line 17
    int-to-byte p3, p3

    .line 18
    invoke-virtual {p0, p3}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 19
    .line 20
    .line 21
    const/16 p3, 0x30

    .line 22
    .line 23
    ushr-long v5, p1, p3

    .line 24
    .line 25
    and-long/2addr v5, v2

    .line 26
    long-to-int p3, v5

    .line 27
    int-to-byte p3, p3

    .line 28
    invoke-virtual {p0, p3}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 29
    .line 30
    .line 31
    const/16 p3, 0x28

    .line 32
    .line 33
    ushr-long v5, p1, p3

    .line 34
    .line 35
    and-long/2addr v5, v2

    .line 36
    long-to-int p3, v5

    .line 37
    int-to-byte p3, p3

    .line 38
    invoke-virtual {p0, p3}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 39
    .line 40
    .line 41
    const/16 p3, 0x20

    .line 42
    .line 43
    ushr-long v5, p1, p3

    .line 44
    .line 45
    and-long/2addr v5, v2

    .line 46
    long-to-int p3, v5

    .line 47
    int-to-byte p3, p3

    .line 48
    invoke-virtual {p0, p3}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 49
    .line 50
    .line 51
    ushr-long v5, p1, v1

    .line 52
    .line 53
    and-long/2addr v5, v2

    .line 54
    long-to-int p3, v5

    .line 55
    int-to-byte p3, p3

    .line 56
    invoke-virtual {p0, p3}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 57
    .line 58
    .line 59
    ushr-long v0, p1, v0

    .line 60
    .line 61
    and-long/2addr v0, v2

    .line 62
    long-to-int p3, v0

    .line 63
    int-to-byte p3, p3

    .line 64
    invoke-virtual {p0, p3}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 65
    .line 66
    .line 67
    ushr-long v0, p1, v4

    .line 68
    .line 69
    and-long/2addr v0, v2

    .line 70
    long-to-int p3, v0

    .line 71
    int-to-byte p3, p3

    .line 72
    invoke-virtual {p0, p3}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 73
    .line 74
    .line 75
    and-long/2addr p1, v2

    .line 76
    long-to-int p1, p1

    .line 77
    int-to-byte p1, p1

    .line 78
    invoke-virtual {p0, p1}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 79
    .line 80
    .line 81
    return-void

    .line 82
    :cond_0
    const/4 v5, 0x4

    .line 83
    if-ne p3, v5, :cond_1

    .line 84
    .line 85
    ushr-long v5, p1, v1

    .line 86
    .line 87
    and-long/2addr v5, v2

    .line 88
    long-to-int p3, v5

    .line 89
    int-to-byte p3, p3

    .line 90
    invoke-virtual {p0, p3}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 91
    .line 92
    .line 93
    ushr-long v0, p1, v0

    .line 94
    .line 95
    and-long/2addr v0, v2

    .line 96
    long-to-int p3, v0

    .line 97
    int-to-byte p3, p3

    .line 98
    invoke-virtual {p0, p3}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 99
    .line 100
    .line 101
    ushr-long v0, p1, v4

    .line 102
    .line 103
    and-long/2addr v0, v2

    .line 104
    long-to-int p3, v0

    .line 105
    int-to-byte p3, p3

    .line 106
    invoke-virtual {p0, p3}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 107
    .line 108
    .line 109
    and-long/2addr p1, v2

    .line 110
    long-to-int p1, p1

    .line 111
    int-to-byte p1, p1

    .line 112
    invoke-virtual {p0, p1}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 113
    .line 114
    .line 115
    return-void

    .line 116
    :cond_1
    const/4 v0, 0x2

    .line 117
    if-ne p3, v0, :cond_2

    .line 118
    .line 119
    ushr-long v0, p1, v4

    .line 120
    .line 121
    and-long/2addr v0, v2

    .line 122
    long-to-int p3, v0

    .line 123
    int-to-byte p3, p3

    .line 124
    invoke-virtual {p0, p3}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 125
    .line 126
    .line 127
    and-long/2addr p1, v2

    .line 128
    long-to-int p1, p1

    .line 129
    int-to-byte p1, p1

    .line 130
    invoke-virtual {p0, p1}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 131
    .line 132
    .line 133
    return-void

    .line 134
    :cond_2
    const/4 v0, 0x1

    .line 135
    if-ne p3, v0, :cond_3

    .line 136
    .line 137
    and-long/2addr p1, v2

    .line 138
    long-to-int p1, p1

    .line 139
    int-to-byte p1, p1

    .line 140
    invoke-virtual {p0, p1}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 141
    .line 142
    .line 143
    :cond_3
    return-void
.end method

.method public static e(Lcom/apple/android/music/storeapi/bplist/a;)Ljava/util/ArrayList;
    .locals 6

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Ljava/util/IdentityHashMap;

    .line 7
    .line 8
    invoke-direct {v1}, Ljava/util/IdentityHashMap;-><init>()V

    .line 9
    .line 10
    .line 11
    new-instance v2, Lcom/apple/android/music/storeapi/bplist/c$b;

    .line 12
    .line 13
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 14
    .line 15
    .line 16
    const/4 v3, 0x0

    .line 17
    iput v3, v2, Lcom/apple/android/music/storeapi/bplist/c$b;->a:I

    .line 18
    .line 19
    iget-object v4, p0, Lcom/apple/android/music/storeapi/bplist/a;->a:Ljava/util/ArrayList;

    .line 20
    .line 21
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 22
    .line 23
    .line 24
    move-result v4

    .line 25
    :goto_0
    if-ge v3, v4, :cond_0

    .line 26
    .line 27
    iget-object v5, p0, Lcom/apple/android/music/storeapi/bplist/a;->a:Ljava/util/ArrayList;

    .line 28
    .line 29
    invoke-virtual {v5, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v5

    .line 33
    invoke-static {v5, v0, v1, v2}, Lcom/apple/android/music/storeapi/bplist/c;->a(Ljava/lang/Object;Ljava/util/ArrayList;Ljava/util/IdentityHashMap;Lcom/apple/android/music/storeapi/bplist/c$b;)V

    .line 34
    .line 35
    .line 36
    add-int/lit8 v3, v3, 0x1

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    invoke-virtual {v1}, Ljava/util/IdentityHashMap;->clear()V

    .line 40
    .line 41
    .line 42
    return-object v0
.end method

.method public static f(Ljava/lang/Object;)Lcom/apple/android/music/storeapi/bplist/d;
    .locals 2

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    sget-object p0, Lcom/apple/android/music/storeapi/bplist/d;->kCFBinaryPlistMarkerNull:Lcom/apple/android/music/storeapi/bplist/d;

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    instance-of v0, p0, Ljava/lang/String;

    .line 7
    .line 8
    if-eqz v0, :cond_2

    .line 9
    .line 10
    check-cast p0, Ljava/lang/String;

    .line 11
    .line 12
    const-string v0, "UTF-8"

    .line 13
    .line 14
    invoke-static {v0}, Ljava/nio/charset/Charset;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {p0, v0}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    array-length v0, v0

    .line 23
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    if-ne v0, p0, :cond_1

    .line 28
    .line 29
    sget-object p0, Lcom/apple/android/music/storeapi/bplist/d;->kCFBinaryPlistMarkerASCIIString:Lcom/apple/android/music/storeapi/bplist/d;

    .line 30
    .line 31
    return-object p0

    .line 32
    :cond_1
    sget-object p0, Lcom/apple/android/music/storeapi/bplist/d;->kCFBinaryPlistMarkerUnicode16String:Lcom/apple/android/music/storeapi/bplist/d;

    .line 33
    .line 34
    return-object p0

    .line 35
    :cond_2
    instance-of v0, p0, Ljava/lang/Byte;

    .line 36
    .line 37
    if-nez v0, :cond_e

    .line 38
    .line 39
    instance-of v0, p0, Ljava/lang/Short;

    .line 40
    .line 41
    if-nez v0, :cond_e

    .line 42
    .line 43
    instance-of v0, p0, Ljava/lang/Integer;

    .line 44
    .line 45
    if-nez v0, :cond_e

    .line 46
    .line 47
    instance-of v0, p0, Ljava/lang/Long;

    .line 48
    .line 49
    if-nez v0, :cond_e

    .line 50
    .line 51
    instance-of v0, p0, Ljava/math/BigInteger;

    .line 52
    .line 53
    if-eqz v0, :cond_3

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_3
    instance-of v0, p0, Ljava/lang/Float;

    .line 57
    .line 58
    if-nez v0, :cond_d

    .line 59
    .line 60
    instance-of v0, p0, Ljava/lang/Double;

    .line 61
    .line 62
    if-nez v0, :cond_d

    .line 63
    .line 64
    instance-of v0, p0, Ljava/math/BigDecimal;

    .line 65
    .line 66
    if-eqz v0, :cond_4

    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_4
    instance-of v0, p0, Ljava/lang/Boolean;

    .line 70
    .line 71
    if-eqz v0, :cond_6

    .line 72
    .line 73
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 74
    .line 75
    if-ne p0, v0, :cond_5

    .line 76
    .line 77
    sget-object p0, Lcom/apple/android/music/storeapi/bplist/d;->kCFBinaryPlistMarkerTrue:Lcom/apple/android/music/storeapi/bplist/d;

    .line 78
    .line 79
    return-object p0

    .line 80
    :cond_5
    sget-object p0, Lcom/apple/android/music/storeapi/bplist/d;->kCFBinaryPlistMarkerFalse:Lcom/apple/android/music/storeapi/bplist/d;

    .line 81
    .line 82
    return-object p0

    .line 83
    :cond_6
    instance-of v0, p0, [B

    .line 84
    .line 85
    if-eqz v0, :cond_7

    .line 86
    .line 87
    sget-object p0, Lcom/apple/android/music/storeapi/bplist/d;->kCFBinaryPlistMarkerData:Lcom/apple/android/music/storeapi/bplist/d;

    .line 88
    .line 89
    return-object p0

    .line 90
    :cond_7
    instance-of v0, p0, Ljava/util/Date;

    .line 91
    .line 92
    if-eqz v0, :cond_8

    .line 93
    .line 94
    sget-object p0, Lcom/apple/android/music/storeapi/bplist/d;->kCFBinaryPlistMarkerDate:Lcom/apple/android/music/storeapi/bplist/d;

    .line 95
    .line 96
    return-object p0

    .line 97
    :cond_8
    instance-of v0, p0, Ljava/util/Map;

    .line 98
    .line 99
    if-eqz v0, :cond_9

    .line 100
    .line 101
    sget-object p0, Lcom/apple/android/music/storeapi/bplist/d;->kCFBinaryPlistMarkerDict:Lcom/apple/android/music/storeapi/bplist/d;

    .line 102
    .line 103
    return-object p0

    .line 104
    :cond_9
    instance-of v0, p0, Ljava/util/List;

    .line 105
    .line 106
    if-eqz v0, :cond_a

    .line 107
    .line 108
    sget-object p0, Lcom/apple/android/music/storeapi/bplist/d;->kCFBinaryPlistMarkerArray:Lcom/apple/android/music/storeapi/bplist/d;

    .line 109
    .line 110
    return-object p0

    .line 111
    :cond_a
    instance-of v0, p0, Ljava/util/Set;

    .line 112
    .line 113
    if-eqz v0, :cond_b

    .line 114
    .line 115
    sget-object p0, Lcom/apple/android/music/storeapi/bplist/d;->kCFBinaryPlistMarkerSet:Lcom/apple/android/music/storeapi/bplist/d;

    .line 116
    .line 117
    return-object p0

    .line 118
    :cond_b
    instance-of p0, p0, Lcom/apple/android/music/storeapi/bplist/f;

    .line 119
    .line 120
    if-eqz p0, :cond_c

    .line 121
    .line 122
    sget-object p0, Lcom/apple/android/music/storeapi/bplist/d;->kCFBinaryPlistMarkerUID:Lcom/apple/android/music/storeapi/bplist/d;

    .line 123
    .line 124
    return-object p0

    .line 125
    :cond_c
    sget-object p0, Ljava/util/logging/Level;->WARNING:Ljava/util/logging/Level;

    .line 126
    .line 127
    const-string v0, "Unknown object type!, returning null"

    .line 128
    .line 129
    sget-object v1, Lcom/apple/android/music/storeapi/bplist/c;->a:Ljava/util/logging/Logger;

    .line 130
    .line 131
    invoke-virtual {v1, p0, v0}, Ljava/util/logging/Logger;->log(Ljava/util/logging/Level;Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    sget-object p0, Lcom/apple/android/music/storeapi/bplist/d;->kCFBinaryPlistMarkerNull:Lcom/apple/android/music/storeapi/bplist/d;

    .line 135
    .line 136
    return-object p0

    .line 137
    :cond_d
    :goto_0
    sget-object p0, Lcom/apple/android/music/storeapi/bplist/d;->kCFBinaryPlistMarkerReal:Lcom/apple/android/music/storeapi/bplist/d;

    .line 138
    .line 139
    return-object p0

    .line 140
    :cond_e
    :goto_1
    sget-object p0, Lcom/apple/android/music/storeapi/bplist/d;->kCFBinaryPlistMarkerInt:Lcom/apple/android/music/storeapi/bplist/d;

    .line 141
    .line 142
    return-object p0
.end method

.method public static g(J)[B
    .locals 3

    .line 1
    const/16 v0, 0x8

    .line 2
    .line 3
    new-array v0, v0, [B

    .line 4
    .line 5
    invoke-static {v0}, Ljava/nio/ByteBuffer;->wrap([B)Ljava/nio/ByteBuffer;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->asLongBuffer()Ljava/nio/LongBuffer;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    const/4 v2, 0x0

    .line 14
    invoke-virtual {v1, v2, p0, p1}, Ljava/nio/LongBuffer;->put(IJ)Ljava/nio/LongBuffer;

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method public static h(Lcom/apple/android/music/storeapi/bplist/a;)[B
    .locals 22

    .line 1
    :try_start_0
    new-instance v2, Ljava/io/ByteArrayOutputStream;

    .line 2
    .line 3
    invoke-direct {v2}, Ljava/io/ByteArrayOutputStream;-><init>()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_3
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 4
    .line 5
    .line 6
    :try_start_1
    const-string v0, "bplist00"

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/String;->getBytes()[B

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v2, v0}, Ljava/io/OutputStream;->write([B)V

    .line 13
    .line 14
    .line 15
    invoke-static/range {p0 .. p0}, Lcom/apple/android/music/storeapi/bplist/c;->e(Lcom/apple/android/music/storeapi/bplist/a;)Ljava/util/ArrayList;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 20
    .line 21
    .line 22
    move-result v3
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_2
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 23
    int-to-long v4, v3

    .line 24
    const-wide/16 v6, 0xff

    .line 25
    .line 26
    cmp-long v8, v4, v6

    .line 27
    .line 28
    const-wide v11, 0xffffffffL

    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    const/4 v13, 0x2

    .line 34
    const-wide/32 v14, 0xffff

    .line 35
    .line 36
    .line 37
    const/16 v16, 0x1

    .line 38
    .line 39
    if-gtz v8, :cond_0

    .line 40
    .line 41
    move/from16 v8, v16

    .line 42
    .line 43
    :goto_0
    const/16 v17, 0x0

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_0
    cmp-long v8, v4, v14

    .line 47
    .line 48
    if-gtz v8, :cond_1

    .line 49
    .line 50
    move v8, v13

    .line 51
    goto :goto_0

    .line 52
    :cond_1
    cmp-long v8, v4, v11

    .line 53
    .line 54
    if-gtz v8, :cond_2

    .line 55
    .line 56
    const/4 v8, 0x4

    .line 57
    goto :goto_0

    .line 58
    :cond_2
    const/16 v8, 0x8

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :goto_1
    :try_start_2
    new-array v1, v3, [J

    .line 62
    .line 63
    move-wide/from16 v18, v6

    .line 64
    .line 65
    const/4 v6, 0x0

    .line 66
    move v7, v6

    .line 67
    :goto_2
    if-ge v7, v3, :cond_6

    .line 68
    .line 69
    invoke-virtual {v0, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v9

    .line 73
    invoke-virtual {v2}, Ljava/io/ByteArrayOutputStream;->size()I

    .line 74
    .line 75
    .line 76
    move-result v10

    .line 77
    move-wide/from16 v20, v11

    .line 78
    .line 79
    int-to-long v11, v10

    .line 80
    aput-wide v11, v1, v7

    .line 81
    .line 82
    instance-of v10, v9, Lcom/apple/android/music/storeapi/bplist/a$a;

    .line 83
    .line 84
    if-eqz v10, :cond_3

    .line 85
    .line 86
    sget-object v10, Lcom/apple/android/music/storeapi/bplist/d;->kCFBinaryPlistMarkerArray:Lcom/apple/android/music/storeapi/bplist/d;

    .line 87
    .line 88
    invoke-static {v2, v10, v9, v8}, Lcom/apple/android/music/storeapi/bplist/c;->c(Ljava/io/ByteArrayOutputStream;Lcom/apple/android/music/storeapi/bplist/d;Ljava/lang/Object;I)V

    .line 89
    .line 90
    .line 91
    goto :goto_3

    .line 92
    :catchall_0
    move-exception v0

    .line 93
    move-object v1, v2

    .line 94
    goto/16 :goto_7

    .line 95
    .line 96
    :catch_0
    move-exception v0

    .line 97
    goto/16 :goto_6

    .line 98
    .line 99
    :cond_3
    instance-of v10, v9, Lcom/apple/android/music/storeapi/bplist/a$e;

    .line 100
    .line 101
    if-eqz v10, :cond_4

    .line 102
    .line 103
    sget-object v10, Lcom/apple/android/music/storeapi/bplist/d;->kCFBinaryPlistMarkerSet:Lcom/apple/android/music/storeapi/bplist/d;

    .line 104
    .line 105
    invoke-static {v2, v10, v9, v8}, Lcom/apple/android/music/storeapi/bplist/c;->c(Ljava/io/ByteArrayOutputStream;Lcom/apple/android/music/storeapi/bplist/d;Ljava/lang/Object;I)V

    .line 106
    .line 107
    .line 108
    goto :goto_3

    .line 109
    :cond_4
    instance-of v10, v9, Lcom/apple/android/music/storeapi/bplist/a$b;

    .line 110
    .line 111
    if-eqz v10, :cond_5

    .line 112
    .line 113
    sget-object v10, Lcom/apple/android/music/storeapi/bplist/d;->kCFBinaryPlistMarkerDict:Lcom/apple/android/music/storeapi/bplist/d;

    .line 114
    .line 115
    invoke-static {v2, v10, v9, v8}, Lcom/apple/android/music/storeapi/bplist/c;->c(Ljava/io/ByteArrayOutputStream;Lcom/apple/android/music/storeapi/bplist/d;Ljava/lang/Object;I)V

    .line 116
    .line 117
    .line 118
    goto :goto_3

    .line 119
    :cond_5
    invoke-static {v9}, Lcom/apple/android/music/storeapi/bplist/c;->f(Ljava/lang/Object;)Lcom/apple/android/music/storeapi/bplist/d;

    .line 120
    .line 121
    .line 122
    move-result-object v10

    .line 123
    invoke-static {v2, v10, v9, v8}, Lcom/apple/android/music/storeapi/bplist/c;->c(Ljava/io/ByteArrayOutputStream;Lcom/apple/android/music/storeapi/bplist/d;Ljava/lang/Object;I)V

    .line 124
    .line 125
    .line 126
    :goto_3
    add-int/lit8 v7, v7, 0x1

    .line 127
    .line 128
    move-wide/from16 v11, v20

    .line 129
    .line 130
    goto :goto_2

    .line 131
    :cond_6
    move-wide/from16 v20, v11

    .line 132
    .line 133
    invoke-virtual {v2}, Ljava/io/ByteArrayOutputStream;->size()I

    .line 134
    .line 135
    .line 136
    move-result v0

    .line 137
    int-to-long v9, v0

    .line 138
    cmp-long v0, v9, v18

    .line 139
    .line 140
    if-gtz v0, :cond_7

    .line 141
    .line 142
    move/from16 v13, v16

    .line 143
    .line 144
    goto :goto_4

    .line 145
    :cond_7
    cmp-long v0, v9, v14

    .line 146
    .line 147
    if-gtz v0, :cond_8

    .line 148
    .line 149
    goto :goto_4

    .line 150
    :cond_8
    cmp-long v0, v9, v20

    .line 151
    .line 152
    if-gtz v0, :cond_9

    .line 153
    .line 154
    const/4 v13, 0x4

    .line 155
    goto :goto_4

    .line 156
    :cond_9
    const/16 v13, 0x8

    .line 157
    .line 158
    :goto_4
    move v0, v6

    .line 159
    :goto_5
    if-ge v0, v3, :cond_a

    .line 160
    .line 161
    aget-wide v11, v1, v0

    .line 162
    .line 163
    invoke-static {v2, v11, v12, v13}, Lcom/apple/android/music/storeapi/bplist/c;->d(Ljava/io/ByteArrayOutputStream;JI)V

    .line 164
    .line 165
    .line 166
    add-int/lit8 v0, v0, 0x1

    .line 167
    .line 168
    goto :goto_5

    .line 169
    :cond_a
    const/4 v0, 0x5

    .line 170
    new-array v0, v0, [B

    .line 171
    .line 172
    invoke-virtual {v2, v0}, Ljava/io/OutputStream;->write([B)V

    .line 173
    .line 174
    .line 175
    invoke-virtual {v2, v6}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 176
    .line 177
    .line 178
    int-to-byte v0, v13

    .line 179
    invoke-virtual {v2, v0}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 180
    .line 181
    .line 182
    int-to-byte v0, v8

    .line 183
    invoke-virtual {v2, v0}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 184
    .line 185
    .line 186
    invoke-static {v4, v5}, Lcom/apple/android/music/storeapi/bplist/c;->g(J)[B

    .line 187
    .line 188
    .line 189
    move-result-object v0

    .line 190
    invoke-virtual {v2, v0}, Ljava/io/OutputStream;->write([B)V

    .line 191
    .line 192
    .line 193
    const-wide/16 v0, 0x0

    .line 194
    .line 195
    invoke-static {v0, v1}, Lcom/apple/android/music/storeapi/bplist/c;->g(J)[B

    .line 196
    .line 197
    .line 198
    move-result-object v0

    .line 199
    invoke-virtual {v2, v0}, Ljava/io/OutputStream;->write([B)V

    .line 200
    .line 201
    .line 202
    invoke-static {v9, v10}, Lcom/apple/android/music/storeapi/bplist/c;->g(J)[B

    .line 203
    .line 204
    .line 205
    move-result-object v0

    .line 206
    invoke-virtual {v2, v0}, Ljava/io/OutputStream;->write([B)V

    .line 207
    .line 208
    .line 209
    invoke-virtual {v2}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 210
    .line 211
    .line 212
    move-result-object v0
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 213
    :try_start_3
    invoke-virtual {v2}, Ljava/io/ByteArrayOutputStream;->close()V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_1

    .line 214
    .line 215
    .line 216
    :catch_1
    return-object v0

    .line 217
    :catch_2
    move-exception v0

    .line 218
    const/16 v17, 0x0

    .line 219
    .line 220
    goto :goto_6

    .line 221
    :catchall_1
    move-exception v0

    .line 222
    const/16 v17, 0x0

    .line 223
    .line 224
    move-object/from16 v1, v17

    .line 225
    .line 226
    goto :goto_7

    .line 227
    :catch_3
    move-exception v0

    .line 228
    const/16 v17, 0x0

    .line 229
    .line 230
    move-object/from16 v2, v17

    .line 231
    .line 232
    :goto_6
    :try_start_4
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 233
    .line 234
    .line 235
    if-eqz v2, :cond_b

    .line 236
    .line 237
    :try_start_5
    invoke-virtual {v2}, Ljava/io/ByteArrayOutputStream;->close()V
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_4

    .line 238
    .line 239
    .line 240
    :catch_4
    :cond_b
    return-object v17

    .line 241
    :goto_7
    if-eqz v1, :cond_c

    .line 242
    .line 243
    :try_start_6
    invoke-virtual {v1}, Ljava/io/ByteArrayOutputStream;->close()V
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_5

    .line 244
    .line 245
    .line 246
    :catch_5
    :cond_c
    throw v0
.end method

.method public static i(Lcom/apple/android/music/storeapi/bplist/d;I)I
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/storeapi/bplist/d;->_value:I

    .line 2
    .line 3
    const/16 v0, 0xf

    .line 4
    .line 5
    if-ge p1, v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    move p1, v0

    .line 9
    :goto_0
    or-int/2addr p0, p1

    .line 10
    return p0
.end method
