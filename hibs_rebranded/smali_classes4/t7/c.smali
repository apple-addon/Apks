.class public Lt7/c;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/net/InetAddress;",
            ">;"
        }
    .end annotation
.end field

.field public b:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public c:Lv7/G;

.field public d:Ljava/net/InetSocketAddress;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lt7/c;->a:Ljava/util/ArrayList;

    .line 10
    .line 11
    new-instance v0, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lt7/c;->b:Ljava/util/ArrayList;

    .line 17
    .line 18
    new-instance v0, Lv7/G;

    .line 19
    .line 20
    invoke-direct {v0}, Lv7/G;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lt7/c;->c:Lv7/G;

    .line 24
    .line 25
    return-void
.end method

.method public static a(Lr7/G;)Lt7/c;
    .locals 11

    .line 1
    invoke-virtual {p0}, Lr7/G;->n()Ljava/nio/ByteBuffer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->duplicate()Ljava/nio/ByteBuffer;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {p0, v1}, Lr7/G;->a(Ljava/nio/ByteBuffer;)Lr7/G;

    .line 10
    .line 11
    .line 12
    sget-object v1, Ljava/nio/ByteOrder;->BIG_ENDIAN:Ljava/nio/ByteOrder;

    .line 13
    .line 14
    invoke-virtual {p0, v1}, Lr7/G;->B(Ljava/nio/ByteOrder;)Lr7/G;

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Lr7/G;->v()S

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Lr7/G;->v()S

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0}, Lr7/G;->v()S

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    invoke-virtual {p0}, Lr7/G;->v()S

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    invoke-virtual {p0}, Lr7/G;->v()S

    .line 32
    .line 33
    .line 34
    move-result v3

    .line 35
    invoke-virtual {p0}, Lr7/G;->v()S

    .line 36
    .line 37
    .line 38
    move-result v4

    .line 39
    const/4 v5, 0x0

    .line 40
    const/4 v6, 0x0

    .line 41
    :goto_0
    if-ge v6, v1, :cond_0

    .line 42
    .line 43
    invoke-static {p0, v0}, Lt7/c;->b(Lr7/G;Ljava/nio/ByteBuffer;)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    invoke-virtual {p0}, Lr7/G;->v()S

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0}, Lr7/G;->v()S

    .line 50
    .line 51
    .line 52
    add-int/lit8 v6, v6, 0x1

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_0
    new-instance v1, Lt7/c;

    .line 56
    .line 57
    invoke-direct {v1}, Lt7/c;-><init>()V

    .line 58
    .line 59
    .line 60
    const/4 v6, 0x0

    .line 61
    :goto_1
    const/16 v7, 0x10

    .line 62
    .line 63
    if-ge v6, v2, :cond_4

    .line 64
    .line 65
    invoke-static {p0, v0}, Lt7/c;->b(Lr7/G;Ljava/nio/ByteBuffer;)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    invoke-virtual {p0}, Lr7/G;->v()S

    .line 69
    .line 70
    .line 71
    move-result v8

    .line 72
    invoke-virtual {p0}, Lr7/G;->v()S

    .line 73
    .line 74
    .line 75
    invoke-virtual {p0}, Lr7/G;->s()I

    .line 76
    .line 77
    .line 78
    invoke-virtual {p0}, Lr7/G;->v()S

    .line 79
    .line 80
    .line 81
    move-result v9

    .line 82
    const/4 v10, 0x1

    .line 83
    if-ne v8, v10, :cond_1

    .line 84
    .line 85
    :try_start_0
    new-array v7, v9, [B

    .line 86
    .line 87
    invoke-virtual {p0, v7}, Lr7/G;->l([B)V

    .line 88
    .line 89
    .line 90
    iget-object v8, v1, Lt7/c;->a:Ljava/util/ArrayList;

    .line 91
    .line 92
    invoke-static {v7}, Ljava/net/InetAddress;->getByAddress([B)Ljava/net/InetAddress;

    .line 93
    .line 94
    .line 95
    move-result-object v7

    .line 96
    invoke-virtual {v8, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    goto :goto_2

    .line 100
    :cond_1
    const/16 v10, 0xc

    .line 101
    .line 102
    if-ne v8, v10, :cond_2

    .line 103
    .line 104
    iget-object v7, v1, Lt7/c;->b:Ljava/util/ArrayList;

    .line 105
    .line 106
    invoke-static {p0, v0}, Lt7/c;->b(Lr7/G;Ljava/nio/ByteBuffer;)Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v8

    .line 110
    invoke-virtual {v7, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    goto :goto_2

    .line 114
    :cond_2
    if-ne v8, v7, :cond_3

    .line 115
    .line 116
    new-instance v7, Lr7/G;

    .line 117
    .line 118
    invoke-direct {v7}, Lr7/G;-><init>()V

    .line 119
    .line 120
    .line 121
    invoke-virtual {p0, v7, v9}, Lr7/G;->k(Lr7/G;I)V

    .line 122
    .line 123
    .line 124
    invoke-virtual {v1, v7}, Lt7/c;->c(Lr7/G;)V

    .line 125
    .line 126
    .line 127
    goto :goto_2

    .line 128
    :cond_3
    new-array v7, v9, [B

    .line 129
    .line 130
    invoke-virtual {p0, v7}, Lr7/G;->l([B)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 131
    .line 132
    .line 133
    :catch_0
    :goto_2
    add-int/lit8 v6, v6, 0x1

    .line 134
    .line 135
    goto :goto_1

    .line 136
    :cond_4
    const/4 v2, 0x0

    .line 137
    :goto_3
    if-ge v2, v3, :cond_5

    .line 138
    .line 139
    invoke-static {p0, v0}, Lt7/c;->b(Lr7/G;Ljava/nio/ByteBuffer;)Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    invoke-virtual {p0}, Lr7/G;->v()S

    .line 143
    .line 144
    .line 145
    invoke-virtual {p0}, Lr7/G;->v()S

    .line 146
    .line 147
    .line 148
    invoke-virtual {p0}, Lr7/G;->s()I

    .line 149
    .line 150
    .line 151
    invoke-virtual {p0}, Lr7/G;->v()S

    .line 152
    .line 153
    .line 154
    move-result v6

    .line 155
    :try_start_1
    new-array v6, v6, [B

    .line 156
    .line 157
    invoke-virtual {p0, v6}, Lr7/G;->l([B)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 158
    .line 159
    .line 160
    :catch_1
    add-int/lit8 v2, v2, 0x1

    .line 161
    .line 162
    goto :goto_3

    .line 163
    :cond_5
    :goto_4
    if-ge v5, v4, :cond_7

    .line 164
    .line 165
    invoke-static {p0, v0}, Lt7/c;->b(Lr7/G;Ljava/nio/ByteBuffer;)Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    invoke-virtual {p0}, Lr7/G;->v()S

    .line 169
    .line 170
    .line 171
    move-result v2

    .line 172
    invoke-virtual {p0}, Lr7/G;->v()S

    .line 173
    .line 174
    .line 175
    invoke-virtual {p0}, Lr7/G;->s()I

    .line 176
    .line 177
    .line 178
    invoke-virtual {p0}, Lr7/G;->v()S

    .line 179
    .line 180
    .line 181
    move-result v3

    .line 182
    if-ne v2, v7, :cond_6

    .line 183
    .line 184
    :try_start_2
    new-instance v2, Lr7/G;

    .line 185
    .line 186
    invoke-direct {v2}, Lr7/G;-><init>()V

    .line 187
    .line 188
    .line 189
    invoke-virtual {p0, v2, v3}, Lr7/G;->k(Lr7/G;I)V

    .line 190
    .line 191
    .line 192
    invoke-virtual {v1, v2}, Lt7/c;->c(Lr7/G;)V

    .line 193
    .line 194
    .line 195
    goto :goto_5

    .line 196
    :cond_6
    new-array v2, v3, [B

    .line 197
    .line 198
    invoke-virtual {p0, v2}, Lr7/G;->l([B)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    .line 199
    .line 200
    .line 201
    :catch_2
    :goto_5
    add-int/lit8 v5, v5, 0x1

    .line 202
    .line 203
    goto :goto_4

    .line 204
    :cond_7
    return-object v1
.end method

.method public static b(Lr7/G;Ljava/nio/ByteBuffer;)Ljava/lang/String;
    .locals 6

    .line 1
    sget-object v0, Ljava/nio/ByteOrder;->BIG_ENDIAN:Ljava/nio/ByteOrder;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lr7/G;->B(Ljava/nio/ByteOrder;)Lr7/G;

    .line 4
    .line 5
    .line 6
    const-string v0, ""

    .line 7
    .line 8
    :goto_0
    invoke-virtual {p0}, Lr7/G;->h()B

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    and-int/lit16 v2, v1, 0xff

    .line 13
    .line 14
    if-eqz v2, :cond_3

    .line 15
    .line 16
    and-int/lit16 v3, v1, 0xc0

    .line 17
    .line 18
    const-string v4, "."

    .line 19
    .line 20
    const/16 v5, 0xc0

    .line 21
    .line 22
    if-ne v3, v5, :cond_1

    .line 23
    .line 24
    and-int/lit8 v1, v1, 0x3f

    .line 25
    .line 26
    shl-int/lit8 v1, v1, 0x8

    .line 27
    .line 28
    invoke-virtual {p0}, Lr7/G;->h()B

    .line 29
    .line 30
    .line 31
    move-result p0

    .line 32
    and-int/lit16 p0, p0, 0xff

    .line 33
    .line 34
    or-int/2addr p0, v1

    .line 35
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    if-lez v1, :cond_0

    .line 40
    .line 41
    new-instance v1, Ljava/lang/StringBuilder;

    .line 42
    .line 43
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    :cond_0
    new-instance v1, Lr7/G;

    .line 57
    .line 58
    invoke-direct {v1}, Lr7/G;-><init>()V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->duplicate()Ljava/nio/ByteBuffer;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    new-array p0, p0, [B

    .line 66
    .line 67
    invoke-virtual {v2, p0}, Ljava/nio/ByteBuffer;->get([B)Ljava/nio/ByteBuffer;

    .line 68
    .line 69
    .line 70
    invoke-virtual {v1, v2}, Lr7/G;->a(Ljava/nio/ByteBuffer;)Lr7/G;

    .line 71
    .line 72
    .line 73
    new-instance p0, Ljava/lang/StringBuilder;

    .line 74
    .line 75
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 76
    .line 77
    .line 78
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    invoke-static {v1, p1}, Lt7/c;->b(Lr7/G;Ljava/nio/ByteBuffer;)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object p0

    .line 92
    return-object p0

    .line 93
    :cond_1
    new-array v1, v2, [B

    .line 94
    .line 95
    invoke-virtual {p0, v1}, Lr7/G;->l([B)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 99
    .line 100
    .line 101
    move-result v2

    .line 102
    if-lez v2, :cond_2

    .line 103
    .line 104
    new-instance v2, Ljava/lang/StringBuilder;

    .line 105
    .line 106
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 107
    .line 108
    .line 109
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 110
    .line 111
    .line 112
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 113
    .line 114
    .line 115
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    :cond_2
    new-instance v2, Ljava/lang/StringBuilder;

    .line 120
    .line 121
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 122
    .line 123
    .line 124
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 125
    .line 126
    .line 127
    new-instance v0, Ljava/lang/String;

    .line 128
    .line 129
    invoke-direct {v0, v1}, Ljava/lang/String;-><init>([B)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 133
    .line 134
    .line 135
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    goto/16 :goto_0

    .line 140
    .line 141
    :cond_3
    return-object v0
.end method


# virtual methods
.method public c(Lr7/G;)V
    .locals 4

    .line 1
    :goto_0
    invoke-virtual {p1}, Lr7/G;->w()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Lr7/G;->h()B

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    and-int/lit16 v0, v0, 0xff

    .line 12
    .line 13
    new-array v0, v0, [B

    .line 14
    .line 15
    invoke-virtual {p1, v0}, Lr7/G;->l([B)V

    .line 16
    .line 17
    .line 18
    new-instance v1, Ljava/lang/String;

    .line 19
    .line 20
    invoke-direct {v1, v0}, Ljava/lang/String;-><init>([B)V

    .line 21
    .line 22
    .line 23
    const-string v0, "="

    .line 24
    .line 25
    invoke-virtual {v1, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    iget-object v1, p0, Lt7/c;->c:Lv7/G;

    .line 30
    .line 31
    const/4 v2, 0x0

    .line 32
    aget-object v2, v0, v2

    .line 33
    .line 34
    const/4 v3, 0x1

    .line 35
    aget-object v0, v0, v3

    .line 36
    .line 37
    invoke-virtual {v1, v2, v0}, Lv7/G;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 5

    .line 1
    iget-object v0, p0, Lt7/c;->a:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "addresses:\n"

    .line 8
    .line 9
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    const-string v3, "\n"

    .line 14
    .line 15
    if-eqz v2, :cond_0

    .line 16
    .line 17
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    check-cast v2, Ljava/net/InetAddress;

    .line 22
    .line 23
    new-instance v4, Ljava/lang/StringBuilder;

    .line 24
    .line 25
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v2}, Ljava/net/InetAddress;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    goto :goto_0

    .line 46
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 47
    .line 48
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    const-string v1, "names:\n"

    .line 55
    .line 56
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    iget-object v1, p0, Lt7/c;->b:Ljava/util/ArrayList;

    .line 64
    .line 65
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 70
    .line 71
    .line 72
    move-result v2

    .line 73
    if-eqz v2, :cond_1

    .line 74
    .line 75
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    check-cast v2, Ljava/lang/String;

    .line 80
    .line 81
    new-instance v4, Ljava/lang/StringBuilder;

    .line 82
    .line 83
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 84
    .line 85
    .line 86
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    goto :goto_1

    .line 100
    :cond_1
    return-object v0
.end method
