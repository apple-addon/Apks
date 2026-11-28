.class public final Lx7/f;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final w:Ljava/lang/String; = "X-Android-Sent-Millis"

.field public static final x:Ljava/lang/String; = "X-Android-Received-Millis"


# instance fields
.field public final a:Landroid/net/Uri;

.field public final b:Lx7/c;

.field public c:Ljava/util/Date;

.field public d:Ljava/util/Date;

.field public e:Ljava/util/Date;

.field public f:J

.field public g:J

.field public h:Z

.field public i:Z

.field public j:I

.field public k:I

.field public l:Z

.field public m:Z

.field public n:Ljava/lang/String;

.field public o:I

.field public p:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public q:Ljava/lang/String;

.field public r:Ljava/lang/String;

.field public s:J

.field public t:Ljava/lang/String;

.field public u:Ljava/lang/String;

.field public v:Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroid/net/Uri;Lx7/c;)V
    .locals 8

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, -0x1

    .line 5
    iput v0, p0, Lx7/f;->j:I

    .line 6
    .line 7
    iput v0, p0, Lx7/f;->k:I

    .line 8
    .line 9
    iput v0, p0, Lx7/f;->o:I

    .line 10
    .line 11
    invoke-static {}, Ljava/util/Collections;->emptySet()Ljava/util/Set;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Lx7/f;->p:Ljava/util/Set;

    .line 16
    .line 17
    const-wide/16 v0, -0x1

    .line 18
    .line 19
    iput-wide v0, p0, Lx7/f;->s:J

    .line 20
    .line 21
    iput-object p1, p0, Lx7/f;->a:Landroid/net/Uri;

    .line 22
    .line 23
    iput-object p2, p0, Lx7/f;->b:Lx7/c;

    .line 24
    .line 25
    new-instance p1, Lx7/f$a;

    .line 26
    .line 27
    invoke-direct {p1, p0}, Lx7/f$a;-><init>(Lx7/f;)V

    .line 28
    .line 29
    .line 30
    const/4 v0, 0x0

    .line 31
    const/4 v1, 0x0

    .line 32
    :goto_0
    invoke-virtual {p2}, Lx7/c;->n()I

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    if-ge v1, v2, :cond_11

    .line 37
    .line 38
    invoke-virtual {p2, v1}, Lx7/c;->h(I)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    invoke-virtual {p2, v1}, Lx7/c;->m(I)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    const-string v4, "Cache-Control"

    .line 47
    .line 48
    invoke-virtual {v4, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 49
    .line 50
    .line 51
    move-result v4

    .line 52
    if-eqz v4, :cond_0

    .line 53
    .line 54
    invoke-static {v3, p1}, Lx7/a;->a(Ljava/lang/String;Lx7/a$a;)V

    .line 55
    .line 56
    .line 57
    goto/16 :goto_2

    .line 58
    .line 59
    :cond_0
    const-string v4, "Date"

    .line 60
    .line 61
    invoke-virtual {v4, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 62
    .line 63
    .line 64
    move-result v4

    .line 65
    if-eqz v4, :cond_1

    .line 66
    .line 67
    invoke-static {v3}, Lv7/C;->b(Ljava/lang/String;)Ljava/util/Date;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    iput-object v2, p0, Lx7/f;->c:Ljava/util/Date;

    .line 72
    .line 73
    goto/16 :goto_2

    .line 74
    .line 75
    :cond_1
    const-string v4, "Expires"

    .line 76
    .line 77
    invoke-virtual {v4, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 78
    .line 79
    .line 80
    move-result v4

    .line 81
    if-eqz v4, :cond_2

    .line 82
    .line 83
    invoke-static {v3}, Lv7/C;->b(Ljava/lang/String;)Ljava/util/Date;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    iput-object v2, p0, Lx7/f;->e:Ljava/util/Date;

    .line 88
    .line 89
    goto/16 :goto_2

    .line 90
    .line 91
    :cond_2
    const-string v4, "Last-Modified"

    .line 92
    .line 93
    invoke-virtual {v4, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 94
    .line 95
    .line 96
    move-result v4

    .line 97
    if-eqz v4, :cond_3

    .line 98
    .line 99
    invoke-static {v3}, Lv7/C;->b(Ljava/lang/String;)Ljava/util/Date;

    .line 100
    .line 101
    .line 102
    move-result-object v2

    .line 103
    iput-object v2, p0, Lx7/f;->d:Ljava/util/Date;

    .line 104
    .line 105
    goto/16 :goto_2

    .line 106
    .line 107
    :cond_3
    const-string v4, "ETag"

    .line 108
    .line 109
    invoke-virtual {v4, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 110
    .line 111
    .line 112
    move-result v4

    .line 113
    if-eqz v4, :cond_4

    .line 114
    .line 115
    iput-object v3, p0, Lx7/f;->n:Ljava/lang/String;

    .line 116
    .line 117
    goto/16 :goto_2

    .line 118
    .line 119
    :cond_4
    const-string v4, "Pragma"

    .line 120
    .line 121
    invoke-virtual {v4, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 122
    .line 123
    .line 124
    move-result v4

    .line 125
    if-eqz v4, :cond_5

    .line 126
    .line 127
    const-string v2, "no-cache"

    .line 128
    .line 129
    invoke-virtual {v3, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 130
    .line 131
    .line 132
    move-result v2

    .line 133
    if-eqz v2, :cond_10

    .line 134
    .line 135
    const/4 v2, 0x1

    .line 136
    iput-boolean v2, p0, Lx7/f;->h:Z

    .line 137
    .line 138
    goto/16 :goto_2

    .line 139
    .line 140
    :cond_5
    const-string v4, "Age"

    .line 141
    .line 142
    invoke-virtual {v4, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 143
    .line 144
    .line 145
    move-result v4

    .line 146
    if-eqz v4, :cond_6

    .line 147
    .line 148
    invoke-static {v3}, Lx7/a;->b(Ljava/lang/String;)I

    .line 149
    .line 150
    .line 151
    move-result v2

    .line 152
    iput v2, p0, Lx7/f;->o:I

    .line 153
    .line 154
    goto/16 :goto_2

    .line 155
    .line 156
    :cond_6
    const-string v4, "Vary"

    .line 157
    .line 158
    invoke-virtual {v4, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 159
    .line 160
    .line 161
    move-result v4

    .line 162
    if-eqz v4, :cond_8

    .line 163
    .line 164
    iget-object v2, p0, Lx7/f;->p:Ljava/util/Set;

    .line 165
    .line 166
    invoke-interface {v2}, Ljava/util/Set;->isEmpty()Z

    .line 167
    .line 168
    .line 169
    move-result v2

    .line 170
    if-eqz v2, :cond_7

    .line 171
    .line 172
    new-instance v2, Ljava/util/TreeSet;

    .line 173
    .line 174
    sget-object v4, Ljava/lang/String;->CASE_INSENSITIVE_ORDER:Ljava/util/Comparator;

    .line 175
    .line 176
    invoke-direct {v2, v4}, Ljava/util/TreeSet;-><init>(Ljava/util/Comparator;)V

    .line 177
    .line 178
    .line 179
    iput-object v2, p0, Lx7/f;->p:Ljava/util/Set;

    .line 180
    .line 181
    :cond_7
    const-string v2, ","

    .line 182
    .line 183
    invoke-virtual {v3, v2}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object v2

    .line 187
    array-length v3, v2

    .line 188
    const/4 v4, 0x0

    .line 189
    :goto_1
    if-ge v4, v3, :cond_10

    .line 190
    .line 191
    aget-object v5, v2, v4

    .line 192
    .line 193
    iget-object v6, p0, Lx7/f;->p:Ljava/util/Set;

    .line 194
    .line 195
    invoke-virtual {v5}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object v5

    .line 199
    sget-object v7, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 200
    .line 201
    invoke-virtual {v5, v7}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object v5

    .line 205
    invoke-interface {v6, v5}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 206
    .line 207
    .line 208
    add-int/lit8 v4, v4, 0x1

    .line 209
    .line 210
    goto :goto_1

    .line 211
    :cond_8
    const-string v4, "Content-Encoding"

    .line 212
    .line 213
    invoke-virtual {v4, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 214
    .line 215
    .line 216
    move-result v4

    .line 217
    if-eqz v4, :cond_9

    .line 218
    .line 219
    iput-object v3, p0, Lx7/f;->q:Ljava/lang/String;

    .line 220
    .line 221
    goto :goto_2

    .line 222
    :cond_9
    const-string v4, "Transfer-Encoding"

    .line 223
    .line 224
    invoke-virtual {v4, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 225
    .line 226
    .line 227
    move-result v4

    .line 228
    if-eqz v4, :cond_a

    .line 229
    .line 230
    iput-object v3, p0, Lx7/f;->r:Ljava/lang/String;

    .line 231
    .line 232
    goto :goto_2

    .line 233
    :cond_a
    const-string v4, "Content-Length"

    .line 234
    .line 235
    invoke-virtual {v4, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 236
    .line 237
    .line 238
    move-result v4

    .line 239
    if-eqz v4, :cond_b

    .line 240
    .line 241
    :try_start_0
    invoke-static {v3}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 242
    .line 243
    .line 244
    move-result-wide v2

    .line 245
    iput-wide v2, p0, Lx7/f;->s:J
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 246
    .line 247
    goto :goto_2

    .line 248
    :cond_b
    const-string v4, "Connection"

    .line 249
    .line 250
    invoke-virtual {v4, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 251
    .line 252
    .line 253
    move-result v4

    .line 254
    if-eqz v4, :cond_c

    .line 255
    .line 256
    iput-object v3, p0, Lx7/f;->t:Ljava/lang/String;

    .line 257
    .line 258
    goto :goto_2

    .line 259
    :cond_c
    const-string v4, "Proxy-Authenticate"

    .line 260
    .line 261
    invoke-virtual {v4, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 262
    .line 263
    .line 264
    move-result v4

    .line 265
    if-eqz v4, :cond_d

    .line 266
    .line 267
    iput-object v3, p0, Lx7/f;->u:Ljava/lang/String;

    .line 268
    .line 269
    goto :goto_2

    .line 270
    :cond_d
    const-string v4, "WWW-Authenticate"

    .line 271
    .line 272
    invoke-virtual {v4, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 273
    .line 274
    .line 275
    move-result v4

    .line 276
    if-eqz v4, :cond_e

    .line 277
    .line 278
    iput-object v3, p0, Lx7/f;->v:Ljava/lang/String;

    .line 279
    .line 280
    goto :goto_2

    .line 281
    :cond_e
    const-string v4, "X-Android-Sent-Millis"

    .line 282
    .line 283
    invoke-virtual {v4, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 284
    .line 285
    .line 286
    move-result v4

    .line 287
    if-eqz v4, :cond_f

    .line 288
    .line 289
    invoke-static {v3}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 290
    .line 291
    .line 292
    move-result-wide v2

    .line 293
    iput-wide v2, p0, Lx7/f;->f:J

    .line 294
    .line 295
    goto :goto_2

    .line 296
    :cond_f
    const-string v4, "X-Android-Received-Millis"

    .line 297
    .line 298
    invoke-virtual {v4, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 299
    .line 300
    .line 301
    move-result v2

    .line 302
    if-eqz v2, :cond_10

    .line 303
    .line 304
    invoke-static {v3}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 305
    .line 306
    .line 307
    move-result-wide v2

    .line 308
    iput-wide v2, p0, Lx7/f;->g:J

    .line 309
    .line 310
    :catch_0
    :cond_10
    :goto_2
    add-int/lit8 v1, v1, 0x1

    .line 311
    .line 312
    goto/16 :goto_0

    .line 313
    .line 314
    :cond_11
    return-void
.end method

.method public static D(Ljava/lang/String;)Z
    .locals 1

    .line 1
    const-string v0, "Connection"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const-string v0, "Keep-Alive"

    .line 10
    .line 11
    invoke-virtual {p0, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    const-string v0, "Proxy-Authenticate"

    .line 18
    .line 19
    invoke-virtual {p0, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_0

    .line 24
    .line 25
    const-string v0, "Proxy-Authorization"

    .line 26
    .line 27
    invoke-virtual {p0, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-nez v0, :cond_0

    .line 32
    .line 33
    const-string v0, "TE"

    .line 34
    .line 35
    invoke-virtual {p0, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-nez v0, :cond_0

    .line 40
    .line 41
    const-string v0, "Trailers"

    .line 42
    .line 43
    invoke-virtual {p0, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    if-nez v0, :cond_0

    .line 48
    .line 49
    const-string v0, "Transfer-Encoding"

    .line 50
    .line 51
    invoke-virtual {p0, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    if-nez v0, :cond_0

    .line 56
    .line 57
    const-string v0, "Upgrade"

    .line 58
    .line 59
    invoke-virtual {p0, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 60
    .line 61
    .line 62
    move-result p0

    .line 63
    if-nez p0, :cond_0

    .line 64
    .line 65
    const/4 p0, 0x1

    .line 66
    goto :goto_0

    .line 67
    :cond_0
    const/4 p0, 0x0

    .line 68
    :goto_0
    return p0
.end method

.method public static synthetic a(Lx7/f;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lx7/f;->h:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic b(Lx7/f;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lx7/f;->i:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic c(Lx7/f;I)I
    .locals 0

    .line 1
    iput p1, p0, Lx7/f;->j:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic d(Lx7/f;I)I
    .locals 0

    .line 1
    iput p1, p0, Lx7/f;->k:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic e(Lx7/f;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lx7/f;->l:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic f(Lx7/f;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lx7/f;->m:Z

    .line 2
    .line 3
    return p1
.end method


# virtual methods
.method public A(Lx7/d;)Z
    .locals 3

    .line 1
    iget-object v0, p0, Lx7/f;->b:Lx7/c;

    .line 2
    .line 3
    invoke-virtual {v0}, Lx7/c;->j()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/16 v1, 0xc8

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    if-eq v0, v1, :cond_0

    .line 11
    .line 12
    const/16 v1, 0xcb

    .line 13
    .line 14
    if-eq v0, v1, :cond_0

    .line 15
    .line 16
    const/16 v1, 0x12c

    .line 17
    .line 18
    if-eq v0, v1, :cond_0

    .line 19
    .line 20
    const/16 v1, 0x12d

    .line 21
    .line 22
    if-eq v0, v1, :cond_0

    .line 23
    .line 24
    const/16 v1, 0x19a

    .line 25
    .line 26
    if-eq v0, v1, :cond_0

    .line 27
    .line 28
    return v2

    .line 29
    :cond_0
    invoke-virtual {p1}, Lx7/d;->v()Z

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    if-eqz p1, :cond_1

    .line 34
    .line 35
    iget-boolean p1, p0, Lx7/f;->l:Z

    .line 36
    .line 37
    if-nez p1, :cond_1

    .line 38
    .line 39
    iget-boolean p1, p0, Lx7/f;->m:Z

    .line 40
    .line 41
    if-nez p1, :cond_1

    .line 42
    .line 43
    iget p1, p0, Lx7/f;->k:I

    .line 44
    .line 45
    const/4 v0, -0x1

    .line 46
    if-ne p1, v0, :cond_1

    .line 47
    .line 48
    return v2

    .line 49
    :cond_1
    iget-boolean p1, p0, Lx7/f;->i:Z

    .line 50
    .line 51
    if-eqz p1, :cond_2

    .line 52
    .line 53
    return v2

    .line 54
    :cond_2
    const/4 p1, 0x1

    .line 55
    return p1
.end method

.method public B()Z
    .locals 2

    .line 1
    const-string v0, "chunked"

    .line 2
    .line 3
    iget-object v1, p0, Lx7/f;->r:Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public C()Z
    .locals 2

    .line 1
    const-string v0, "gzip"

    .line 2
    .line 3
    iget-object v1, p0, Lx7/f;->q:Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public final E()Z
    .locals 2

    .line 1
    iget v0, p0, Lx7/f;->j:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, Lx7/f;->e:Ljava/util/Date;

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    return v0
.end method

.method public F()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lx7/f;->m:Z

    .line 2
    .line 3
    return v0
.end method

.method public G()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lx7/f;->h:Z

    .line 2
    .line 3
    return v0
.end method

.method public H()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lx7/f;->i:Z

    .line 2
    .line 3
    return v0
.end method

.method public I()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lx7/f;->l:Z

    .line 2
    .line 3
    return v0
.end method

.method public J(JJ)V
    .locals 2

    .line 1
    iput-wide p1, p0, Lx7/f;->f:J

    .line 2
    .line 3
    iget-object v0, p0, Lx7/f;->b:Lx7/c;

    .line 4
    .line 5
    const-string v1, "X-Android-Sent-Millis"

    .line 6
    .line 7
    invoke-static {p1, p2}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {v0, v1, p1}, Lx7/c;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    iput-wide p3, p0, Lx7/f;->g:J

    .line 15
    .line 16
    iget-object p1, p0, Lx7/f;->b:Lx7/c;

    .line 17
    .line 18
    const-string p2, "X-Android-Received-Millis"

    .line 19
    .line 20
    invoke-static {p3, p4}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p3

    .line 24
    invoke-virtual {p1, p2, p3}, Lx7/c;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public K()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lx7/f;->q:Ljava/lang/String;

    .line 3
    .line 4
    iget-object v0, p0, Lx7/f;->b:Lx7/c;

    .line 5
    .line 6
    const-string v1, "Content-Encoding"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lx7/c;->p(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public L(Lx7/f;)Z
    .locals 5

    .line 1
    iget-object v0, p1, Lx7/f;->b:Lx7/c;

    .line 2
    .line 3
    invoke-virtual {v0}, Lx7/c;->j()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x130

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    if-ne v0, v1, :cond_0

    .line 11
    .line 12
    return v2

    .line 13
    :cond_0
    iget-object v0, p0, Lx7/f;->d:Ljava/util/Date;

    .line 14
    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    iget-object p1, p1, Lx7/f;->d:Ljava/util/Date;

    .line 18
    .line 19
    if-eqz p1, :cond_1

    .line 20
    .line 21
    invoke-virtual {p1}, Ljava/util/Date;->getTime()J

    .line 22
    .line 23
    .line 24
    move-result-wide v0

    .line 25
    iget-object p1, p0, Lx7/f;->d:Ljava/util/Date;

    .line 26
    .line 27
    invoke-virtual {p1}, Ljava/util/Date;->getTime()J

    .line 28
    .line 29
    .line 30
    move-result-wide v3

    .line 31
    cmp-long p1, v0, v3

    .line 32
    .line 33
    if-gez p1, :cond_1

    .line 34
    .line 35
    return v2

    .line 36
    :cond_1
    const/4 p1, 0x0

    .line 37
    return p1
.end method

.method public M(Ljava/util/Map;Ljava/util/Map;)Z
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;)Z"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lx7/f;->p:Ljava/util/Set;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Ljava/lang/String;

    .line 18
    .line 19
    invoke-interface {p1, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-interface {p2, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-static {v2, v1}, Lx7/b;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-nez v1, :cond_0

    .line 32
    .line 33
    const/4 p1, 0x0

    .line 34
    return p1

    .line 35
    :cond_1
    const/4 p1, 0x1

    .line 36
    return p1
.end method

.method public g(JLx7/d;)Lx7/g;
    .locals 8

    .line 1
    invoke-virtual {p0, p3}, Lx7/f;->A(Lx7/d;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    sget-object p1, Lx7/g;->c:Lx7/g;

    .line 8
    .line 9
    return-object p1

    .line 10
    :cond_0
    invoke-virtual {p3}, Lx7/d;->z()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_c

    .line 15
    .line 16
    invoke-virtual {p3}, Lx7/d;->w()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    goto/16 :goto_3

    .line 23
    .line 24
    :cond_1
    invoke-virtual {p0, p1, p2}, Lx7/f;->i(J)J

    .line 25
    .line 26
    .line 27
    move-result-wide p1

    .line 28
    invoke-virtual {p0}, Lx7/f;->j()J

    .line 29
    .line 30
    .line 31
    move-result-wide v0

    .line 32
    invoke-virtual {p3}, Lx7/d;->o()I

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    const/4 v3, -0x1

    .line 37
    if-eq v2, v3, :cond_2

    .line 38
    .line 39
    sget-object v2, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 40
    .line 41
    invoke-virtual {p3}, Lx7/d;->o()I

    .line 42
    .line 43
    .line 44
    move-result v4

    .line 45
    int-to-long v4, v4

    .line 46
    invoke-virtual {v2, v4, v5}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    .line 47
    .line 48
    .line 49
    move-result-wide v4

    .line 50
    invoke-static {v0, v1, v4, v5}, Ljava/lang/Math;->min(JJ)J

    .line 51
    .line 52
    .line 53
    move-result-wide v0

    .line 54
    :cond_2
    invoke-virtual {p3}, Lx7/d;->q()I

    .line 55
    .line 56
    .line 57
    move-result v2

    .line 58
    const-wide/16 v4, 0x0

    .line 59
    .line 60
    if-eq v2, v3, :cond_3

    .line 61
    .line 62
    sget-object v2, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 63
    .line 64
    invoke-virtual {p3}, Lx7/d;->q()I

    .line 65
    .line 66
    .line 67
    move-result v6

    .line 68
    int-to-long v6, v6

    .line 69
    invoke-virtual {v2, v6, v7}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    .line 70
    .line 71
    .line 72
    move-result-wide v6

    .line 73
    goto :goto_0

    .line 74
    :cond_3
    move-wide v6, v4

    .line 75
    :goto_0
    iget-boolean v2, p0, Lx7/f;->m:Z

    .line 76
    .line 77
    if-nez v2, :cond_4

    .line 78
    .line 79
    invoke-virtual {p3}, Lx7/d;->p()I

    .line 80
    .line 81
    .line 82
    move-result v2

    .line 83
    if-eq v2, v3, :cond_4

    .line 84
    .line 85
    sget-object v2, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 86
    .line 87
    invoke-virtual {p3}, Lx7/d;->p()I

    .line 88
    .line 89
    .line 90
    move-result v3

    .line 91
    int-to-long v3, v3

    .line 92
    invoke-virtual {v2, v3, v4}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    .line 93
    .line 94
    .line 95
    move-result-wide v4

    .line 96
    :cond_4
    iget-boolean v2, p0, Lx7/f;->h:Z

    .line 97
    .line 98
    if-nez v2, :cond_7

    .line 99
    .line 100
    add-long/2addr v6, p1

    .line 101
    add-long/2addr v4, v0

    .line 102
    cmp-long v2, v6, v4

    .line 103
    .line 104
    if-gez v2, :cond_7

    .line 105
    .line 106
    const-string p3, "Warning"

    .line 107
    .line 108
    cmp-long v2, v6, v0

    .line 109
    .line 110
    if-ltz v2, :cond_5

    .line 111
    .line 112
    iget-object v0, p0, Lx7/f;->b:Lx7/c;

    .line 113
    .line 114
    const-string v1, "110 HttpURLConnection \"Response is stale\""

    .line 115
    .line 116
    invoke-virtual {v0, p3, v1}, Lx7/c;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    :cond_5
    const-wide/32 v0, 0x5265c00

    .line 120
    .line 121
    .line 122
    cmp-long v2, p1, v0

    .line 123
    .line 124
    if-lez v2, :cond_6

    .line 125
    .line 126
    invoke-virtual {p0}, Lx7/f;->E()Z

    .line 127
    .line 128
    .line 129
    move-result p1

    .line 130
    if-eqz p1, :cond_6

    .line 131
    .line 132
    iget-object p1, p0, Lx7/f;->b:Lx7/c;

    .line 133
    .line 134
    const-string p2, "113 HttpURLConnection \"Heuristic expiration\""

    .line 135
    .line 136
    invoke-virtual {p1, p3, p2}, Lx7/c;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    :cond_6
    sget-object p1, Lx7/g;->a:Lx7/g;

    .line 140
    .line 141
    return-object p1

    .line 142
    :cond_7
    iget-object p1, p0, Lx7/f;->n:Ljava/lang/String;

    .line 143
    .line 144
    if-eqz p1, :cond_8

    .line 145
    .line 146
    invoke-virtual {p3, p1}, Lx7/d;->I(Ljava/lang/String;)V

    .line 147
    .line 148
    .line 149
    goto :goto_1

    .line 150
    :cond_8
    iget-object p1, p0, Lx7/f;->d:Ljava/util/Date;

    .line 151
    .line 152
    if-eqz p1, :cond_9

    .line 153
    .line 154
    invoke-virtual {p3, p1}, Lx7/d;->H(Ljava/util/Date;)V

    .line 155
    .line 156
    .line 157
    goto :goto_1

    .line 158
    :cond_9
    iget-object p1, p0, Lx7/f;->c:Ljava/util/Date;

    .line 159
    .line 160
    if-eqz p1, :cond_a

    .line 161
    .line 162
    invoke-virtual {p3, p1}, Lx7/d;->H(Ljava/util/Date;)V

    .line 163
    .line 164
    .line 165
    :cond_a
    :goto_1
    invoke-virtual {p3}, Lx7/d;->w()Z

    .line 166
    .line 167
    .line 168
    move-result p1

    .line 169
    if-eqz p1, :cond_b

    .line 170
    .line 171
    sget-object p1, Lx7/g;->b:Lx7/g;

    .line 172
    .line 173
    goto :goto_2

    .line 174
    :cond_b
    sget-object p1, Lx7/g;->c:Lx7/g;

    .line 175
    .line 176
    :goto_2
    return-object p1

    .line 177
    :cond_c
    :goto_3
    sget-object p1, Lx7/g;->c:Lx7/g;

    .line 178
    .line 179
    return-object p1
.end method

.method public h(Lx7/f;)Lx7/f;
    .locals 6

    .line 1
    new-instance v0, Lx7/c;

    .line 2
    .line 3
    invoke-direct {v0}, Lx7/c;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    const/4 v2, 0x0

    .line 8
    :goto_0
    iget-object v3, p0, Lx7/f;->b:Lx7/c;

    .line 9
    .line 10
    invoke-virtual {v3}, Lx7/c;->n()I

    .line 11
    .line 12
    .line 13
    move-result v3

    .line 14
    if-ge v2, v3, :cond_3

    .line 15
    .line 16
    iget-object v3, p0, Lx7/f;->b:Lx7/c;

    .line 17
    .line 18
    invoke-virtual {v3, v2}, Lx7/c;->h(I)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    iget-object v4, p0, Lx7/f;->b:Lx7/c;

    .line 23
    .line 24
    invoke-virtual {v4, v2}, Lx7/c;->m(I)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v4

    .line 28
    const-string v5, "Warning"

    .line 29
    .line 30
    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v5

    .line 34
    if-eqz v5, :cond_0

    .line 35
    .line 36
    const-string v5, "1"

    .line 37
    .line 38
    invoke-virtual {v4, v5}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 39
    .line 40
    .line 41
    move-result v5

    .line 42
    if-eqz v5, :cond_0

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_0
    invoke-static {v3}, Lx7/f;->D(Ljava/lang/String;)Z

    .line 46
    .line 47
    .line 48
    move-result v5

    .line 49
    if-eqz v5, :cond_1

    .line 50
    .line 51
    iget-object v5, p1, Lx7/f;->b:Lx7/c;

    .line 52
    .line 53
    invoke-virtual {v5, v3}, Lx7/c;->f(Ljava/lang/String;)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v5

    .line 57
    if-nez v5, :cond_2

    .line 58
    .line 59
    :cond_1
    invoke-virtual {v0, v3, v4}, Lx7/c;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    :cond_2
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_3
    :goto_2
    iget-object v2, p1, Lx7/f;->b:Lx7/c;

    .line 66
    .line 67
    invoke-virtual {v2}, Lx7/c;->n()I

    .line 68
    .line 69
    .line 70
    move-result v2

    .line 71
    if-ge v1, v2, :cond_5

    .line 72
    .line 73
    iget-object v2, p1, Lx7/f;->b:Lx7/c;

    .line 74
    .line 75
    invoke-virtual {v2, v1}, Lx7/c;->h(I)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    invoke-static {v2}, Lx7/f;->D(Ljava/lang/String;)Z

    .line 80
    .line 81
    .line 82
    move-result v3

    .line 83
    if-eqz v3, :cond_4

    .line 84
    .line 85
    iget-object v3, p1, Lx7/f;->b:Lx7/c;

    .line 86
    .line 87
    invoke-virtual {v3, v1}, Lx7/c;->m(I)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v3

    .line 91
    invoke-virtual {v0, v2, v3}, Lx7/c;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    :cond_4
    add-int/lit8 v1, v1, 0x1

    .line 95
    .line 96
    goto :goto_2

    .line 97
    :cond_5
    new-instance p1, Lx7/f;

    .line 98
    .line 99
    iget-object v1, p0, Lx7/f;->a:Landroid/net/Uri;

    .line 100
    .line 101
    invoke-direct {p1, v1, v0}, Lx7/f;-><init>(Landroid/net/Uri;Lx7/c;)V

    .line 102
    .line 103
    .line 104
    return-object p1
.end method

.method public final i(J)J
    .locals 7

    .line 1
    iget-object v0, p0, Lx7/f;->c:Ljava/util/Date;

    .line 2
    .line 3
    const-wide/16 v1, 0x0

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-wide v3, p0, Lx7/f;->g:J

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/util/Date;->getTime()J

    .line 10
    .line 11
    .line 12
    move-result-wide v5

    .line 13
    sub-long/2addr v3, v5

    .line 14
    invoke-static {v1, v2, v3, v4}, Ljava/lang/Math;->max(JJ)J

    .line 15
    .line 16
    .line 17
    move-result-wide v1

    .line 18
    :cond_0
    iget v0, p0, Lx7/f;->o:I

    .line 19
    .line 20
    const/4 v3, -0x1

    .line 21
    if-eq v0, v3, :cond_1

    .line 22
    .line 23
    sget-object v3, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 24
    .line 25
    int-to-long v4, v0

    .line 26
    invoke-virtual {v3, v4, v5}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    .line 27
    .line 28
    .line 29
    move-result-wide v3

    .line 30
    invoke-static {v1, v2, v3, v4}, Ljava/lang/Math;->max(JJ)J

    .line 31
    .line 32
    .line 33
    move-result-wide v1

    .line 34
    :cond_1
    iget-wide v3, p0, Lx7/f;->g:J

    .line 35
    .line 36
    iget-wide v5, p0, Lx7/f;->f:J

    .line 37
    .line 38
    sub-long v5, v3, v5

    .line 39
    .line 40
    sub-long/2addr p1, v3

    .line 41
    add-long/2addr v1, v5

    .line 42
    add-long/2addr v1, p1

    .line 43
    return-wide v1
.end method

.method public final j()J
    .locals 7

    .line 1
    iget v0, p0, Lx7/f;->j:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-eq v0, v1, :cond_0

    .line 5
    .line 6
    sget-object v1, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 7
    .line 8
    int-to-long v2, v0

    .line 9
    invoke-virtual {v1, v2, v3}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    return-wide v0

    .line 14
    :cond_0
    iget-object v0, p0, Lx7/f;->e:Ljava/util/Date;

    .line 15
    .line 16
    const-wide/16 v1, 0x0

    .line 17
    .line 18
    if-eqz v0, :cond_3

    .line 19
    .line 20
    iget-object v0, p0, Lx7/f;->c:Ljava/util/Date;

    .line 21
    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    invoke-virtual {v0}, Ljava/util/Date;->getTime()J

    .line 25
    .line 26
    .line 27
    move-result-wide v3

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    iget-wide v3, p0, Lx7/f;->g:J

    .line 30
    .line 31
    :goto_0
    iget-object v0, p0, Lx7/f;->e:Ljava/util/Date;

    .line 32
    .line 33
    invoke-virtual {v0}, Ljava/util/Date;->getTime()J

    .line 34
    .line 35
    .line 36
    move-result-wide v5

    .line 37
    sub-long/2addr v5, v3

    .line 38
    cmp-long v0, v5, v1

    .line 39
    .line 40
    if-lez v0, :cond_2

    .line 41
    .line 42
    move-wide v1, v5

    .line 43
    :cond_2
    return-wide v1

    .line 44
    :cond_3
    iget-object v0, p0, Lx7/f;->d:Ljava/util/Date;

    .line 45
    .line 46
    if-eqz v0, :cond_5

    .line 47
    .line 48
    iget-object v0, p0, Lx7/f;->a:Landroid/net/Uri;

    .line 49
    .line 50
    invoke-virtual {v0}, Landroid/net/Uri;->getEncodedQuery()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    if-nez v0, :cond_5

    .line 55
    .line 56
    iget-object v0, p0, Lx7/f;->c:Ljava/util/Date;

    .line 57
    .line 58
    if-eqz v0, :cond_4

    .line 59
    .line 60
    invoke-virtual {v0}, Ljava/util/Date;->getTime()J

    .line 61
    .line 62
    .line 63
    move-result-wide v3

    .line 64
    goto :goto_1

    .line 65
    :cond_4
    iget-wide v3, p0, Lx7/f;->f:J

    .line 66
    .line 67
    :goto_1
    iget-object v0, p0, Lx7/f;->d:Ljava/util/Date;

    .line 68
    .line 69
    invoke-virtual {v0}, Ljava/util/Date;->getTime()J

    .line 70
    .line 71
    .line 72
    move-result-wide v5

    .line 73
    sub-long/2addr v3, v5

    .line 74
    cmp-long v0, v3, v1

    .line 75
    .line 76
    if-lez v0, :cond_5

    .line 77
    .line 78
    const-wide/16 v0, 0xa

    .line 79
    .line 80
    div-long v1, v3, v0

    .line 81
    .line 82
    :cond_5
    return-wide v1
.end method

.method public k()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lx7/f;->t:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public l()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lx7/f;->q:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public m()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lx7/f;->s:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public n()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lx7/f;->n:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public o()Ljava/util/Date;
    .locals 1

    .line 1
    iget-object v0, p0, Lx7/f;->e:Ljava/util/Date;

    .line 2
    .line 3
    return-object v0
.end method

.method public p()Lx7/c;
    .locals 1

    .line 1
    iget-object v0, p0, Lx7/f;->b:Lx7/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public q()Ljava/util/Date;
    .locals 1

    .line 1
    iget-object v0, p0, Lx7/f;->d:Ljava/util/Date;

    .line 2
    .line 3
    return-object v0
.end method

.method public r()I
    .locals 1

    .line 1
    iget v0, p0, Lx7/f;->j:I

    .line 2
    .line 3
    return v0
.end method

.method public s()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lx7/f;->u:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public t()I
    .locals 1

    .line 1
    iget v0, p0, Lx7/f;->k:I

    .line 2
    .line 3
    return v0
.end method

.method public u()Ljava/util/Date;
    .locals 1

    .line 1
    iget-object v0, p0, Lx7/f;->c:Ljava/util/Date;

    .line 2
    .line 3
    return-object v0
.end method

.method public v()Landroid/net/Uri;
    .locals 1

    .line 1
    iget-object v0, p0, Lx7/f;->a:Landroid/net/Uri;

    .line 2
    .line 3
    return-object v0
.end method

.method public w()Ljava/util/Set;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lx7/f;->p:Ljava/util/Set;

    .line 2
    .line 3
    return-object v0
.end method

.method public x()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lx7/f;->v:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public y()Z
    .locals 2

    .line 1
    const-string v0, "close"

    .line 2
    .line 3
    iget-object v1, p0, Lx7/f;->t:Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public z()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lx7/f;->p:Ljava/util/Set;

    .line 2
    .line 3
    const-string v1, "*"

    .line 4
    .line 5
    invoke-interface {v0, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method
