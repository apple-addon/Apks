.class public final Le9/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Le9/j;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Le9/f$a;
    }
.end annotation


# static fields
.field public static final f:Lokio/ByteString;

.field public static final g:Lokio/ByteString;

.field public static final h:Lokio/ByteString;

.field public static final i:Lokio/ByteString;

.field public static final j:Lokio/ByteString;

.field public static final k:Lokio/ByteString;

.field public static final l:Lokio/ByteString;

.field public static final m:Lokio/ByteString;

.field public static final n:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lokio/ByteString;",
            ">;"
        }
    .end annotation
.end field

.field public static final o:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lokio/ByteString;",
            ">;"
        }
    .end annotation
.end field

.field public static final p:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lokio/ByteString;",
            ">;"
        }
    .end annotation
.end field

.field public static final q:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lokio/ByteString;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final b:Le9/s;

.field public final c:Ld9/d;

.field public d:Le9/h;

.field public e:Ld9/e;


# direct methods
.method static constructor <clinit>()V
    .locals 25

    .line 1
    const-string v0, "connection"

    .line 2
    .line 3
    invoke-static {v0}, Lokio/ByteString;->encodeUtf8(Ljava/lang/String;)Lokio/ByteString;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Le9/f;->f:Lokio/ByteString;

    .line 8
    .line 9
    const-string v1, "host"

    .line 10
    .line 11
    invoke-static {v1}, Lokio/ByteString;->encodeUtf8(Ljava/lang/String;)Lokio/ByteString;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    sput-object v1, Le9/f;->g:Lokio/ByteString;

    .line 16
    .line 17
    const-string v2, "keep-alive"

    .line 18
    .line 19
    invoke-static {v2}, Lokio/ByteString;->encodeUtf8(Ljava/lang/String;)Lokio/ByteString;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    sput-object v2, Le9/f;->h:Lokio/ByteString;

    .line 24
    .line 25
    const-string v3, "proxy-connection"

    .line 26
    .line 27
    invoke-static {v3}, Lokio/ByteString;->encodeUtf8(Ljava/lang/String;)Lokio/ByteString;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    sput-object v3, Le9/f;->i:Lokio/ByteString;

    .line 32
    .line 33
    const-string v4, "transfer-encoding"

    .line 34
    .line 35
    invoke-static {v4}, Lokio/ByteString;->encodeUtf8(Ljava/lang/String;)Lokio/ByteString;

    .line 36
    .line 37
    .line 38
    move-result-object v4

    .line 39
    sput-object v4, Le9/f;->j:Lokio/ByteString;

    .line 40
    .line 41
    const-string v5, "te"

    .line 42
    .line 43
    invoke-static {v5}, Lokio/ByteString;->encodeUtf8(Ljava/lang/String;)Lokio/ByteString;

    .line 44
    .line 45
    .line 46
    move-result-object v5

    .line 47
    sput-object v5, Le9/f;->k:Lokio/ByteString;

    .line 48
    .line 49
    const-string v6, "encoding"

    .line 50
    .line 51
    invoke-static {v6}, Lokio/ByteString;->encodeUtf8(Ljava/lang/String;)Lokio/ByteString;

    .line 52
    .line 53
    .line 54
    move-result-object v6

    .line 55
    sput-object v6, Le9/f;->l:Lokio/ByteString;

    .line 56
    .line 57
    const-string v7, "upgrade"

    .line 58
    .line 59
    invoke-static {v7}, Lokio/ByteString;->encodeUtf8(Ljava/lang/String;)Lokio/ByteString;

    .line 60
    .line 61
    .line 62
    move-result-object v7

    .line 63
    sput-object v7, Le9/f;->m:Lokio/ByteString;

    .line 64
    .line 65
    sget-object v8, Ld9/f;->e:Lokio/ByteString;

    .line 66
    .line 67
    sget-object v9, Ld9/f;->f:Lokio/ByteString;

    .line 68
    .line 69
    sget-object v10, Ld9/f;->g:Lokio/ByteString;

    .line 70
    .line 71
    sget-object v11, Ld9/f;->h:Lokio/ByteString;

    .line 72
    .line 73
    sget-object v12, Ld9/f;->i:Lokio/ByteString;

    .line 74
    .line 75
    sget-object v13, Ld9/f;->j:Lokio/ByteString;

    .line 76
    .line 77
    const/16 v14, 0xb

    .line 78
    .line 79
    new-array v15, v14, [Lokio/ByteString;

    .line 80
    .line 81
    const/16 v16, 0x0

    .line 82
    .line 83
    aput-object v0, v15, v16

    .line 84
    .line 85
    const/16 v17, 0x1

    .line 86
    .line 87
    aput-object v1, v15, v17

    .line 88
    .line 89
    const/16 v18, 0x2

    .line 90
    .line 91
    aput-object v2, v15, v18

    .line 92
    .line 93
    const/16 v19, 0x3

    .line 94
    .line 95
    aput-object v3, v15, v19

    .line 96
    .line 97
    const/16 v20, 0x4

    .line 98
    .line 99
    aput-object v4, v15, v20

    .line 100
    .line 101
    const/4 v14, 0x5

    .line 102
    aput-object v8, v15, v14

    .line 103
    .line 104
    const/16 v21, 0x6

    .line 105
    .line 106
    aput-object v9, v15, v21

    .line 107
    .line 108
    const/16 v22, 0x7

    .line 109
    .line 110
    aput-object v10, v15, v22

    .line 111
    .line 112
    const/16 v14, 0x8

    .line 113
    .line 114
    aput-object v11, v15, v14

    .line 115
    .line 116
    const/16 v23, 0x9

    .line 117
    .line 118
    aput-object v12, v15, v23

    .line 119
    .line 120
    const/16 v24, 0xa

    .line 121
    .line 122
    aput-object v13, v15, v24

    .line 123
    .line 124
    invoke-static {v15}, Lc9/j;->l([Ljava/lang/Object;)Ljava/util/List;

    .line 125
    .line 126
    .line 127
    move-result-object v15

    .line 128
    sput-object v15, Le9/f;->n:Ljava/util/List;

    .line 129
    .line 130
    const/4 v15, 0x5

    .line 131
    new-array v14, v15, [Lokio/ByteString;

    .line 132
    .line 133
    aput-object v0, v14, v16

    .line 134
    .line 135
    aput-object v1, v14, v17

    .line 136
    .line 137
    aput-object v2, v14, v18

    .line 138
    .line 139
    aput-object v3, v14, v19

    .line 140
    .line 141
    aput-object v4, v14, v20

    .line 142
    .line 143
    invoke-static {v14}, Lc9/j;->l([Ljava/lang/Object;)Ljava/util/List;

    .line 144
    .line 145
    .line 146
    move-result-object v14

    .line 147
    sput-object v14, Le9/f;->o:Ljava/util/List;

    .line 148
    .line 149
    const/16 v14, 0xe

    .line 150
    .line 151
    new-array v14, v14, [Lokio/ByteString;

    .line 152
    .line 153
    aput-object v0, v14, v16

    .line 154
    .line 155
    aput-object v1, v14, v17

    .line 156
    .line 157
    aput-object v2, v14, v18

    .line 158
    .line 159
    aput-object v3, v14, v19

    .line 160
    .line 161
    aput-object v5, v14, v20

    .line 162
    .line 163
    const/4 v15, 0x5

    .line 164
    aput-object v4, v14, v15

    .line 165
    .line 166
    aput-object v6, v14, v21

    .line 167
    .line 168
    aput-object v7, v14, v22

    .line 169
    .line 170
    const/16 v15, 0x8

    .line 171
    .line 172
    aput-object v8, v14, v15

    .line 173
    .line 174
    aput-object v9, v14, v23

    .line 175
    .line 176
    aput-object v10, v14, v24

    .line 177
    .line 178
    const/16 v8, 0xb

    .line 179
    .line 180
    aput-object v11, v14, v8

    .line 181
    .line 182
    const/16 v8, 0xc

    .line 183
    .line 184
    aput-object v12, v14, v8

    .line 185
    .line 186
    const/16 v8, 0xd

    .line 187
    .line 188
    aput-object v13, v14, v8

    .line 189
    .line 190
    invoke-static {v14}, Lc9/j;->l([Ljava/lang/Object;)Ljava/util/List;

    .line 191
    .line 192
    .line 193
    move-result-object v8

    .line 194
    sput-object v8, Le9/f;->p:Ljava/util/List;

    .line 195
    .line 196
    new-array v8, v15, [Lokio/ByteString;

    .line 197
    .line 198
    aput-object v0, v8, v16

    .line 199
    .line 200
    aput-object v1, v8, v17

    .line 201
    .line 202
    aput-object v2, v8, v18

    .line 203
    .line 204
    aput-object v3, v8, v19

    .line 205
    .line 206
    aput-object v5, v8, v20

    .line 207
    .line 208
    const/4 v0, 0x5

    .line 209
    aput-object v4, v8, v0

    .line 210
    .line 211
    aput-object v6, v8, v21

    .line 212
    .line 213
    aput-object v7, v8, v22

    .line 214
    .line 215
    invoke-static {v8}, Lc9/j;->l([Ljava/lang/Object;)Ljava/util/List;

    .line 216
    .line 217
    .line 218
    move-result-object v0

    .line 219
    sput-object v0, Le9/f;->q:Ljava/util/List;

    .line 220
    .line 221
    return-void
.end method

.method public constructor <init>(Le9/s;Ld9/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Le9/f;->b:Le9/s;

    .line 5
    .line 6
    iput-object p2, p0, Le9/f;->c:Ld9/d;

    .line 7
    .line 8
    return-void
.end method

.method public static synthetic g(Le9/f;)Le9/s;
    .locals 0

    .line 1
    iget-object p0, p0, Le9/f;->b:Le9/s;

    .line 2
    .line 3
    return-object p0
.end method

.method public static h(Lb9/y;)Ljava/util/List;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lb9/y;",
            ")",
            "Ljava/util/List<",
            "Ld9/f;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lb9/y;->i()Lb9/r;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-virtual {v0}, Lb9/r;->i()I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    add-int/lit8 v2, v2, 0x4

    .line 12
    .line 13
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 14
    .line 15
    .line 16
    new-instance v2, Ld9/f;

    .line 17
    .line 18
    sget-object v3, Ld9/f;->e:Lokio/ByteString;

    .line 19
    .line 20
    invoke-virtual {p0}, Lb9/y;->m()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v4

    .line 24
    invoke-direct {v2, v3, v4}, Ld9/f;-><init>(Lokio/ByteString;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    new-instance v2, Ld9/f;

    .line 31
    .line 32
    sget-object v3, Ld9/f;->f:Lokio/ByteString;

    .line 33
    .line 34
    invoke-virtual {p0}, Lb9/y;->k()Lb9/s;

    .line 35
    .line 36
    .line 37
    move-result-object v4

    .line 38
    invoke-static {v4}, Le9/n;->c(Lb9/s;)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v4

    .line 42
    invoke-direct {v2, v3, v4}, Ld9/f;-><init>(Lokio/ByteString;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    new-instance v2, Ld9/f;

    .line 49
    .line 50
    sget-object v3, Ld9/f;->h:Lokio/ByteString;

    .line 51
    .line 52
    invoke-virtual {p0}, Lb9/y;->k()Lb9/s;

    .line 53
    .line 54
    .line 55
    move-result-object v4

    .line 56
    invoke-static {v4}, Lc9/j;->j(Lb9/s;)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v4

    .line 60
    invoke-direct {v2, v3, v4}, Ld9/f;-><init>(Lokio/ByteString;Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    new-instance v2, Ld9/f;

    .line 67
    .line 68
    sget-object v3, Ld9/f;->g:Lokio/ByteString;

    .line 69
    .line 70
    invoke-virtual {p0}, Lb9/y;->k()Lb9/s;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    invoke-virtual {p0}, Lb9/s;->R()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    invoke-direct {v2, v3, p0}, Ld9/f;-><init>(Lokio/ByteString;Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    invoke-virtual {v0}, Lb9/r;->i()I

    .line 85
    .line 86
    .line 87
    move-result p0

    .line 88
    const/4 v2, 0x0

    .line 89
    :goto_0
    if-ge v2, p0, :cond_1

    .line 90
    .line 91
    invoke-virtual {v0, v2}, Lb9/r;->d(I)Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v3

    .line 95
    sget-object v4, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 96
    .line 97
    invoke-virtual {v3, v4}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v3

    .line 101
    invoke-static {v3}, Lokio/ByteString;->encodeUtf8(Ljava/lang/String;)Lokio/ByteString;

    .line 102
    .line 103
    .line 104
    move-result-object v3

    .line 105
    sget-object v4, Le9/f;->p:Ljava/util/List;

    .line 106
    .line 107
    invoke-interface {v4, v3}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    move-result v4

    .line 111
    if-nez v4, :cond_0

    .line 112
    .line 113
    new-instance v4, Ld9/f;

    .line 114
    .line 115
    invoke-virtual {v0, v2}, Lb9/r;->k(I)Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v5

    .line 119
    invoke-direct {v4, v3, v5}, Ld9/f;-><init>(Lokio/ByteString;Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    invoke-interface {v1, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 123
    .line 124
    .line 125
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 126
    .line 127
    goto :goto_0

    .line 128
    :cond_1
    return-object v1
.end method

.method public static i(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 p0, 0x0

    .line 7
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public static j(Ljava/util/List;)Lb9/A$b;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ld9/f;",
            ">;)",
            "Lb9/A$b;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Lb9/r$b;

    .line 2
    .line 3
    invoke-direct {v0}, Lb9/r$b;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    const/4 v2, 0x0

    .line 11
    const/4 v3, 0x0

    .line 12
    :goto_0
    if-ge v3, v1, :cond_2

    .line 13
    .line 14
    invoke-interface {p0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v4

    .line 18
    check-cast v4, Ld9/f;

    .line 19
    .line 20
    iget-object v4, v4, Ld9/f;->a:Lokio/ByteString;

    .line 21
    .line 22
    invoke-interface {p0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v5

    .line 26
    check-cast v5, Ld9/f;

    .line 27
    .line 28
    iget-object v5, v5, Ld9/f;->b:Lokio/ByteString;

    .line 29
    .line 30
    invoke-virtual {v5}, Lokio/ByteString;->utf8()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v5

    .line 34
    sget-object v6, Ld9/f;->d:Lokio/ByteString;

    .line 35
    .line 36
    invoke-virtual {v4, v6}, Lokio/ByteString;->equals(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v6

    .line 40
    if-eqz v6, :cond_0

    .line 41
    .line 42
    move-object v2, v5

    .line 43
    goto :goto_1

    .line 44
    :cond_0
    sget-object v6, Le9/f;->q:Ljava/util/List;

    .line 45
    .line 46
    invoke-interface {v6, v4}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v6

    .line 50
    if-nez v6, :cond_1

    .line 51
    .line 52
    invoke-virtual {v4}, Lokio/ByteString;->utf8()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v4

    .line 56
    invoke-virtual {v0, v4, v5}, Lb9/r$b;->c(Ljava/lang/String;Ljava/lang/String;)Lb9/r$b;

    .line 57
    .line 58
    .line 59
    :cond_1
    :goto_1
    add-int/lit8 v3, v3, 0x1

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_2
    if-eqz v2, :cond_3

    .line 63
    .line 64
    new-instance p0, Ljava/lang/StringBuilder;

    .line 65
    .line 66
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 67
    .line 68
    .line 69
    const-string v1, "HTTP/1.1 "

    .line 70
    .line 71
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    invoke-virtual {p0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    invoke-static {p0}, Le9/r;->b(Ljava/lang/String;)Le9/r;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    new-instance v1, Lb9/A$b;

    .line 86
    .line 87
    invoke-direct {v1}, Lb9/A$b;-><init>()V

    .line 88
    .line 89
    .line 90
    sget-object v2, Lb9/x;->e:Lb9/x;

    .line 91
    .line 92
    invoke-virtual {v1, v2}, Lb9/A$b;->x(Lb9/x;)Lb9/A$b;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    iget v2, p0, Le9/r;->b:I

    .line 97
    .line 98
    invoke-virtual {v1, v2}, Lb9/A$b;->q(I)Lb9/A$b;

    .line 99
    .line 100
    .line 101
    move-result-object v1

    .line 102
    iget-object p0, p0, Le9/r;->c:Ljava/lang/String;

    .line 103
    .line 104
    invoke-virtual {v1, p0}, Lb9/A$b;->u(Ljava/lang/String;)Lb9/A$b;

    .line 105
    .line 106
    .line 107
    move-result-object p0

    .line 108
    invoke-virtual {v0}, Lb9/r$b;->f()Lb9/r;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    invoke-virtual {p0, v0}, Lb9/A$b;->t(Lb9/r;)Lb9/A$b;

    .line 113
    .line 114
    .line 115
    move-result-object p0

    .line 116
    return-object p0

    .line 117
    :cond_3
    new-instance p0, Ljava/net/ProtocolException;

    .line 118
    .line 119
    const-string v0, "Expected \':status\' header not present"

    .line 120
    .line 121
    invoke-direct {p0, v0}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    throw p0
.end method

.method public static k(Ljava/util/List;)Lb9/A$b;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ld9/f;",
            ">;)",
            "Lb9/A$b;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Lb9/r$b;

    .line 2
    .line 3
    invoke-direct {v0}, Lb9/r$b;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    const/4 v2, 0x0

    .line 11
    const-string v3, "HTTP/1.1"

    .line 12
    .line 13
    const/4 v4, 0x0

    .line 14
    const/4 v5, 0x0

    .line 15
    :goto_0
    if-ge v5, v1, :cond_5

    .line 16
    .line 17
    invoke-interface {p0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v6

    .line 21
    check-cast v6, Ld9/f;

    .line 22
    .line 23
    iget-object v6, v6, Ld9/f;->a:Lokio/ByteString;

    .line 24
    .line 25
    invoke-interface {p0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v7

    .line 29
    check-cast v7, Ld9/f;

    .line 30
    .line 31
    iget-object v7, v7, Ld9/f;->b:Lokio/ByteString;

    .line 32
    .line 33
    invoke-virtual {v7}, Lokio/ByteString;->utf8()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v7

    .line 37
    const/4 v8, 0x0

    .line 38
    :goto_1
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 39
    .line 40
    .line 41
    move-result v9

    .line 42
    if-ge v8, v9, :cond_4

    .line 43
    .line 44
    invoke-virtual {v7, v4, v8}, Ljava/lang/String;->indexOf(II)I

    .line 45
    .line 46
    .line 47
    move-result v9

    .line 48
    const/4 v10, -0x1

    .line 49
    if-ne v9, v10, :cond_0

    .line 50
    .line 51
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 52
    .line 53
    .line 54
    move-result v9

    .line 55
    :cond_0
    invoke-virtual {v7, v8, v9}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v8

    .line 59
    sget-object v10, Ld9/f;->d:Lokio/ByteString;

    .line 60
    .line 61
    invoke-virtual {v6, v10}, Lokio/ByteString;->equals(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v10

    .line 65
    if-eqz v10, :cond_1

    .line 66
    .line 67
    move-object v2, v8

    .line 68
    goto :goto_2

    .line 69
    :cond_1
    sget-object v10, Ld9/f;->j:Lokio/ByteString;

    .line 70
    .line 71
    invoke-virtual {v6, v10}, Lokio/ByteString;->equals(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result v10

    .line 75
    if-eqz v10, :cond_2

    .line 76
    .line 77
    move-object v3, v8

    .line 78
    goto :goto_2

    .line 79
    :cond_2
    sget-object v10, Le9/f;->o:Ljava/util/List;

    .line 80
    .line 81
    invoke-interface {v10, v6}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result v10

    .line 85
    if-nez v10, :cond_3

    .line 86
    .line 87
    invoke-virtual {v6}, Lokio/ByteString;->utf8()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v10

    .line 91
    invoke-virtual {v0, v10, v8}, Lb9/r$b;->c(Ljava/lang/String;Ljava/lang/String;)Lb9/r$b;

    .line 92
    .line 93
    .line 94
    :cond_3
    :goto_2
    add-int/lit8 v8, v9, 0x1

    .line 95
    .line 96
    goto :goto_1

    .line 97
    :cond_4
    add-int/lit8 v5, v5, 0x1

    .line 98
    .line 99
    goto :goto_0

    .line 100
    :cond_5
    if-eqz v2, :cond_6

    .line 101
    .line 102
    new-instance p0, Ljava/lang/StringBuilder;

    .line 103
    .line 104
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 105
    .line 106
    .line 107
    invoke-virtual {p0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    const-string v1, " "

    .line 111
    .line 112
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 113
    .line 114
    .line 115
    invoke-virtual {p0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object p0

    .line 122
    invoke-static {p0}, Le9/r;->b(Ljava/lang/String;)Le9/r;

    .line 123
    .line 124
    .line 125
    move-result-object p0

    .line 126
    new-instance v1, Lb9/A$b;

    .line 127
    .line 128
    invoke-direct {v1}, Lb9/A$b;-><init>()V

    .line 129
    .line 130
    .line 131
    sget-object v2, Lb9/x;->d:Lb9/x;

    .line 132
    .line 133
    invoke-virtual {v1, v2}, Lb9/A$b;->x(Lb9/x;)Lb9/A$b;

    .line 134
    .line 135
    .line 136
    move-result-object v1

    .line 137
    iget v2, p0, Le9/r;->b:I

    .line 138
    .line 139
    invoke-virtual {v1, v2}, Lb9/A$b;->q(I)Lb9/A$b;

    .line 140
    .line 141
    .line 142
    move-result-object v1

    .line 143
    iget-object p0, p0, Le9/r;->c:Ljava/lang/String;

    .line 144
    .line 145
    invoke-virtual {v1, p0}, Lb9/A$b;->u(Ljava/lang/String;)Lb9/A$b;

    .line 146
    .line 147
    .line 148
    move-result-object p0

    .line 149
    invoke-virtual {v0}, Lb9/r$b;->f()Lb9/r;

    .line 150
    .line 151
    .line 152
    move-result-object v0

    .line 153
    invoke-virtual {p0, v0}, Lb9/A$b;->t(Lb9/r;)Lb9/A$b;

    .line 154
    .line 155
    .line 156
    move-result-object p0

    .line 157
    return-object p0

    .line 158
    :cond_6
    new-instance p0, Ljava/net/ProtocolException;

    .line 159
    .line 160
    const-string v0, "Expected \':status\' header not present"

    .line 161
    .line 162
    invoke-direct {p0, v0}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    .line 163
    .line 164
    .line 165
    throw p0
.end method

.method public static l(Lb9/y;)Ljava/util/List;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lb9/y;",
            ")",
            "Ljava/util/List<",
            "Ld9/f;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lb9/y;->i()Lb9/r;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-virtual {v0}, Lb9/r;->i()I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    add-int/lit8 v2, v2, 0x5

    .line 12
    .line 13
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 14
    .line 15
    .line 16
    new-instance v2, Ld9/f;

    .line 17
    .line 18
    sget-object v3, Ld9/f;->e:Lokio/ByteString;

    .line 19
    .line 20
    invoke-virtual {p0}, Lb9/y;->m()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v4

    .line 24
    invoke-direct {v2, v3, v4}, Ld9/f;-><init>(Lokio/ByteString;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    new-instance v2, Ld9/f;

    .line 31
    .line 32
    sget-object v3, Ld9/f;->f:Lokio/ByteString;

    .line 33
    .line 34
    invoke-virtual {p0}, Lb9/y;->k()Lb9/s;

    .line 35
    .line 36
    .line 37
    move-result-object v4

    .line 38
    invoke-static {v4}, Le9/n;->c(Lb9/s;)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v4

    .line 42
    invoke-direct {v2, v3, v4}, Ld9/f;-><init>(Lokio/ByteString;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    new-instance v2, Ld9/f;

    .line 49
    .line 50
    sget-object v3, Ld9/f;->j:Lokio/ByteString;

    .line 51
    .line 52
    const-string v4, "HTTP/1.1"

    .line 53
    .line 54
    invoke-direct {v2, v3, v4}, Ld9/f;-><init>(Lokio/ByteString;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    new-instance v2, Ld9/f;

    .line 61
    .line 62
    sget-object v3, Ld9/f;->i:Lokio/ByteString;

    .line 63
    .line 64
    invoke-virtual {p0}, Lb9/y;->k()Lb9/s;

    .line 65
    .line 66
    .line 67
    move-result-object v4

    .line 68
    invoke-static {v4}, Lc9/j;->j(Lb9/s;)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v4

    .line 72
    invoke-direct {v2, v3, v4}, Ld9/f;-><init>(Lokio/ByteString;Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    new-instance v2, Ld9/f;

    .line 79
    .line 80
    sget-object v3, Ld9/f;->g:Lokio/ByteString;

    .line 81
    .line 82
    invoke-virtual {p0}, Lb9/y;->k()Lb9/s;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    invoke-virtual {p0}, Lb9/s;->R()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    invoke-direct {v2, v3, p0}, Ld9/f;-><init>(Lokio/ByteString;Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    new-instance p0, Ljava/util/LinkedHashSet;

    .line 97
    .line 98
    invoke-direct {p0}, Ljava/util/LinkedHashSet;-><init>()V

    .line 99
    .line 100
    .line 101
    invoke-virtual {v0}, Lb9/r;->i()I

    .line 102
    .line 103
    .line 104
    move-result v2

    .line 105
    const/4 v3, 0x0

    .line 106
    const/4 v4, 0x0

    .line 107
    :goto_0
    if-ge v4, v2, :cond_4

    .line 108
    .line 109
    invoke-virtual {v0, v4}, Lb9/r;->d(I)Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v5

    .line 113
    sget-object v6, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 114
    .line 115
    invoke-virtual {v5, v6}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v5

    .line 119
    invoke-static {v5}, Lokio/ByteString;->encodeUtf8(Ljava/lang/String;)Lokio/ByteString;

    .line 120
    .line 121
    .line 122
    move-result-object v5

    .line 123
    sget-object v6, Le9/f;->n:Ljava/util/List;

    .line 124
    .line 125
    invoke-interface {v6, v5}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 126
    .line 127
    .line 128
    move-result v6

    .line 129
    if-eqz v6, :cond_0

    .line 130
    .line 131
    goto :goto_2

    .line 132
    :cond_0
    invoke-virtual {v0, v4}, Lb9/r;->k(I)Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v6

    .line 136
    invoke-interface {p0, v5}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 137
    .line 138
    .line 139
    move-result v7

    .line 140
    if-eqz v7, :cond_1

    .line 141
    .line 142
    new-instance v7, Ld9/f;

    .line 143
    .line 144
    invoke-direct {v7, v5, v6}, Ld9/f;-><init>(Lokio/ByteString;Ljava/lang/String;)V

    .line 145
    .line 146
    .line 147
    invoke-interface {v1, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 148
    .line 149
    .line 150
    goto :goto_2

    .line 151
    :cond_1
    const/4 v7, 0x0

    .line 152
    :goto_1
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 153
    .line 154
    .line 155
    move-result v8

    .line 156
    if-ge v7, v8, :cond_3

    .line 157
    .line 158
    invoke-interface {v1, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    move-result-object v8

    .line 162
    check-cast v8, Ld9/f;

    .line 163
    .line 164
    iget-object v8, v8, Ld9/f;->a:Lokio/ByteString;

    .line 165
    .line 166
    invoke-virtual {v8, v5}, Lokio/ByteString;->equals(Ljava/lang/Object;)Z

    .line 167
    .line 168
    .line 169
    move-result v8

    .line 170
    if-eqz v8, :cond_2

    .line 171
    .line 172
    invoke-interface {v1, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    move-result-object v8

    .line 176
    check-cast v8, Ld9/f;

    .line 177
    .line 178
    iget-object v8, v8, Ld9/f;->b:Lokio/ByteString;

    .line 179
    .line 180
    invoke-virtual {v8}, Lokio/ByteString;->utf8()Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    move-result-object v8

    .line 184
    invoke-static {v8, v6}, Le9/f;->i(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object v6

    .line 188
    new-instance v8, Ld9/f;

    .line 189
    .line 190
    invoke-direct {v8, v5, v6}, Ld9/f;-><init>(Lokio/ByteString;Ljava/lang/String;)V

    .line 191
    .line 192
    .line 193
    invoke-interface {v1, v7, v8}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 194
    .line 195
    .line 196
    goto :goto_2

    .line 197
    :cond_2
    add-int/lit8 v7, v7, 0x1

    .line 198
    .line 199
    goto :goto_1

    .line 200
    :cond_3
    :goto_2
    add-int/lit8 v4, v4, 0x1

    .line 201
    .line 202
    goto :goto_0

    .line 203
    :cond_4
    return-object v1
.end method


# virtual methods
.method public a()Lb9/A$b;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Le9/f;->c:Ld9/d;

    .line 2
    .line 3
    invoke-virtual {v0}, Ld9/d;->P0()Lb9/x;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Lb9/x;->e:Lb9/x;

    .line 8
    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Le9/f;->e:Ld9/e;

    .line 12
    .line 13
    invoke-virtual {v0}, Ld9/e;->s()Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-static {v0}, Le9/f;->j(Ljava/util/List;)Lb9/A$b;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget-object v0, p0, Le9/f;->e:Ld9/e;

    .line 23
    .line 24
    invoke-virtual {v0}, Ld9/e;->s()Ljava/util/List;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-static {v0}, Le9/f;->k(Ljava/util/List;)Lb9/A$b;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    :goto_0
    return-object v0
.end method

.method public b(Lb9/A;)Lb9/B;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Le9/f$a;

    .line 2
    .line 3
    iget-object v1, p0, Le9/f;->e:Ld9/e;

    .line 4
    .line 5
    invoke-virtual {v1}, Ld9/e;->u()Lokio/Source;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-direct {v0, p0, v1}, Le9/f$a;-><init>(Le9/f;Lokio/Source;)V

    .line 10
    .line 11
    .line 12
    new-instance v1, Le9/l;

    .line 13
    .line 14
    invoke-virtual {p1}, Lb9/A;->s()Lb9/r;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-static {v0}, Lokio/Okio;->buffer(Lokio/Source;)Lokio/BufferedSource;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-direct {v1, p1, v0}, Le9/l;-><init>(Lb9/r;Lokio/BufferedSource;)V

    .line 23
    .line 24
    .line 25
    return-object v1
.end method

.method public c(Lb9/y;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Le9/f;->e:Ld9/e;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Le9/f;->d:Le9/h;

    .line 7
    .line 8
    invoke-virtual {v0}, Le9/h;->G()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Le9/f;->d:Le9/h;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Le9/h;->t(Lb9/y;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    iget-object v1, p0, Le9/f;->c:Ld9/d;

    .line 18
    .line 19
    invoke-virtual {v1}, Ld9/d;->P0()Lb9/x;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    sget-object v2, Lb9/x;->e:Lb9/x;

    .line 24
    .line 25
    if-ne v1, v2, :cond_1

    .line 26
    .line 27
    invoke-static {p1}, Le9/f;->h(Lb9/y;)Ljava/util/List;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    invoke-static {p1}, Le9/f;->l(Lb9/y;)Ljava/util/List;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    :goto_0
    const/4 v1, 0x1

    .line 37
    iget-object v2, p0, Le9/f;->c:Ld9/d;

    .line 38
    .line 39
    invoke-virtual {v2, p1, v0, v1}, Ld9/d;->q1(Ljava/util/List;ZZ)Ld9/e;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    iput-object p1, p0, Le9/f;->e:Ld9/e;

    .line 44
    .line 45
    invoke-virtual {p1}, Ld9/e;->x()Lokio/Timeout;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    iget-object v0, p0, Le9/f;->d:Le9/h;

    .line 50
    .line 51
    iget-object v0, v0, Le9/h;->a:Lb9/w;

    .line 52
    .line 53
    invoke-virtual {v0}, Lb9/w;->u()I

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    int-to-long v0, v0

    .line 58
    sget-object v2, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 59
    .line 60
    invoke-virtual {p1, v0, v1, v2}, Lokio/Timeout;->timeout(JLjava/util/concurrent/TimeUnit;)Lokio/Timeout;

    .line 61
    .line 62
    .line 63
    iget-object p1, p0, Le9/f;->e:Ld9/e;

    .line 64
    .line 65
    invoke-virtual {p1}, Ld9/e;->E()Lokio/Timeout;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    iget-object v0, p0, Le9/f;->d:Le9/h;

    .line 70
    .line 71
    iget-object v0, v0, Le9/h;->a:Lb9/w;

    .line 72
    .line 73
    invoke-virtual {v0}, Lb9/w;->y()I

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    int-to-long v0, v0

    .line 78
    invoke-virtual {p1, v0, v1, v2}, Lokio/Timeout;->timeout(JLjava/util/concurrent/TimeUnit;)Lokio/Timeout;

    .line 79
    .line 80
    .line 81
    return-void
.end method

.method public cancel()V
    .locals 2

    .line 1
    iget-object v0, p0, Le9/f;->e:Ld9/e;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget-object v1, Ld9/a;->o:Ld9/a;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Ld9/e;->n(Ld9/a;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public d(Le9/o;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Le9/f;->e:Ld9/e;

    .line 2
    .line 3
    invoke-virtual {v0}, Ld9/e;->t()Lokio/Sink;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p1, v0}, Le9/o;->e(Lokio/Sink;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public e(Lb9/y;J)Lokio/Sink;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object p1, p0, Le9/f;->e:Ld9/e;

    .line 2
    .line 3
    invoke-virtual {p1}, Ld9/e;->t()Lokio/Sink;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public f(Le9/h;)V
    .locals 0

    .line 1
    iput-object p1, p0, Le9/f;->d:Le9/h;

    .line 2
    .line 3
    return-void
.end method

.method public finishRequest()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Le9/f;->e:Ld9/e;

    .line 2
    .line 3
    invoke-virtual {v0}, Ld9/e;->t()Lokio/Sink;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Lokio/Sink;->close()V

    .line 8
    .line 9
    .line 10
    return-void
.end method
