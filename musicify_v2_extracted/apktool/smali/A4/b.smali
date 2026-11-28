.class public final LA4/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lw4/n;


# static fields
.field public static final g:Ljava/util/regex/Pattern;


# instance fields
.field public final a:Z

.field public final b:LA4/a;

.field public final c:LC3/K;

.field public d:Ljava/util/LinkedHashMap;

.field public e:F

.field public f:F


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "(?:(\\d+):)?(\\d+):(\\d+)[:.](\\d+)"

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, LA4/b;->g:Ljava/util/regex/Pattern;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Ljava/util/List;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "[B>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const v0, -0x800001

    .line 5
    .line 6
    .line 7
    iput v0, p0, LA4/b;->e:F

    .line 8
    .line 9
    iput v0, p0, LA4/b;->f:F

    .line 10
    .line 11
    new-instance v0, LC3/K;

    .line 12
    .line 13
    invoke-direct {v0}, LC3/K;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, LA4/b;->c:LC3/K;

    .line 17
    .line 18
    const/4 v0, 0x0

    .line 19
    if-eqz p1, :cond_0

    .line 20
    .line 21
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-nez v1, :cond_0

    .line 26
    .line 27
    const/4 v1, 0x1

    .line 28
    iput-boolean v1, p0, LA4/b;->a:Z

    .line 29
    .line 30
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    check-cast v0, [B

    .line 35
    .line 36
    sget v2, LC3/d0;->a:I

    .line 37
    .line 38
    new-instance v2, Ljava/lang/String;

    .line 39
    .line 40
    sget-object v3, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 41
    .line 42
    invoke-direct {v2, v0, v3}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    .line 43
    .line 44
    .line 45
    const-string v0, "Format:"

    .line 46
    .line 47
    invoke-virtual {v2, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    invoke-static {v0}, LF3/m;->n(Z)V

    .line 52
    .line 53
    .line 54
    invoke-static {v2}, LA4/a;->a(Ljava/lang/String;)LA4/a;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 59
    .line 60
    .line 61
    iput-object v0, p0, LA4/b;->b:LA4/a;

    .line 62
    .line 63
    new-instance v0, LC3/K;

    .line 64
    .line 65
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    check-cast p1, [B

    .line 70
    .line 71
    invoke-direct {v0, p1}, LC3/K;-><init>([B)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p0, v0, v3}, LA4/b;->d(LC3/K;Ljava/nio/charset/Charset;)V

    .line 75
    .line 76
    .line 77
    return-void

    .line 78
    :cond_0
    iput-boolean v0, p0, LA4/b;->a:Z

    .line 79
    .line 80
    const/4 p1, 0x0

    .line 81
    iput-object p1, p0, LA4/b;->b:LA4/a;

    .line 82
    .line 83
    return-void
.end method

.method public static c(JLjava/util/ArrayList;Ljava/util/ArrayList;)I
    .locals 3

    .line 1
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    add-int/lit8 v0, v0, -0x1

    .line 6
    .line 7
    :goto_0
    if-ltz v0, :cond_2

    .line 8
    .line 9
    invoke-virtual {p2, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    check-cast v1, Ljava/lang/Long;

    .line 14
    .line 15
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 16
    .line 17
    .line 18
    move-result-wide v1

    .line 19
    cmp-long v1, v1, p0

    .line 20
    .line 21
    if-nez v1, :cond_0

    .line 22
    .line 23
    return v0

    .line 24
    :cond_0
    invoke-virtual {p2, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    check-cast v1, Ljava/lang/Long;

    .line 29
    .line 30
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 31
    .line 32
    .line 33
    move-result-wide v1

    .line 34
    cmp-long v1, v1, p0

    .line 35
    .line 36
    if-gez v1, :cond_1

    .line 37
    .line 38
    add-int/lit8 v0, v0, 0x1

    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_1
    add-int/lit8 v0, v0, -0x1

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_2
    const/4 v0, 0x0

    .line 45
    :goto_1
    invoke-static {p0, p1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    invoke-virtual {p2, v0, p0}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    new-instance p0, Ljava/util/ArrayList;

    .line 53
    .line 54
    if-nez v0, :cond_3

    .line 55
    .line 56
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 57
    .line 58
    .line 59
    goto :goto_2

    .line 60
    :cond_3
    add-int/lit8 p1, v0, -0x1

    .line 61
    .line 62
    invoke-virtual {p3, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    check-cast p1, Ljava/util/Collection;

    .line 67
    .line 68
    invoke-direct {p0, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 69
    .line 70
    .line 71
    :goto_2
    invoke-virtual {p3, v0, p0}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    return v0
.end method

.method public static e(Ljava/lang/String;)J
    .locals 6

    .line 1
    sget-object v0, LA4/b;->g:Ljava/util/regex/Pattern;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {v0, p0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-virtual {p0}, Ljava/util/regex/Matcher;->matches()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    return-wide v0

    .line 23
    :cond_0
    const/4 v0, 0x1

    .line 24
    invoke-virtual {p0, v0}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    sget v1, LC3/d0;->a:I

    .line 29
    .line 30
    invoke-static {v0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 31
    .line 32
    .line 33
    move-result-wide v0

    .line 34
    const-wide v2, 0xd693a400L

    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    mul-long/2addr v0, v2

    .line 40
    const/4 v2, 0x2

    .line 41
    invoke-virtual {p0, v2}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    invoke-static {v2}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 46
    .line 47
    .line 48
    move-result-wide v2

    .line 49
    const-wide/32 v4, 0x3938700

    .line 50
    .line 51
    .line 52
    mul-long/2addr v2, v4

    .line 53
    add-long/2addr v2, v0

    .line 54
    const/4 v0, 0x3

    .line 55
    invoke-virtual {p0, v0}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    invoke-static {v0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 60
    .line 61
    .line 62
    move-result-wide v0

    .line 63
    const-wide/32 v4, 0xf4240

    .line 64
    .line 65
    .line 66
    mul-long/2addr v0, v4

    .line 67
    add-long/2addr v0, v2

    .line 68
    const/4 v2, 0x4

    .line 69
    invoke-virtual {p0, v2}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    invoke-static {p0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 74
    .line 75
    .line 76
    move-result-wide v2

    .line 77
    const-wide/16 v4, 0x2710

    .line 78
    .line 79
    mul-long/2addr v2, v4

    .line 80
    add-long/2addr v2, v0

    .line 81
    return-wide v2
.end method


# virtual methods
.method public final b([BIILw4/n$b;LC3/o;)V
    .locals 24
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([BII",
            "Lw4/n$b;",
            "LC3/o<",
            "Lw4/c;",
            ">;)V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p2

    .line 4
    .line 5
    move-object/from16 v2, p4

    .line 6
    .line 7
    new-instance v4, Ljava/util/ArrayList;

    .line 8
    .line 9
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 10
    .line 11
    .line 12
    new-instance v5, Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 15
    .line 16
    .line 17
    add-int v6, v1, p3

    .line 18
    .line 19
    iget-object v7, v0, LA4/b;->c:LC3/K;

    .line 20
    .line 21
    move-object/from16 v8, p1

    .line 22
    .line 23
    invoke-virtual {v7, v8, v6}, LC3/K;->L([BI)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v7, v1}, LC3/K;->N(I)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v7}, LC3/K;->J()Ljava/nio/charset/Charset;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    if-eqz v1, :cond_0

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    sget-object v1, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 37
    .line 38
    :goto_0
    iget-boolean v6, v0, LA4/b;->a:Z

    .line 39
    .line 40
    if-nez v6, :cond_1

    .line 41
    .line 42
    invoke-virtual {v0, v7, v1}, LA4/b;->d(LC3/K;Ljava/nio/charset/Charset;)V

    .line 43
    .line 44
    .line 45
    :cond_1
    if-eqz v6, :cond_2

    .line 46
    .line 47
    iget-object v6, v0, LA4/b;->b:LA4/a;

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_2
    const/4 v6, 0x0

    .line 51
    :goto_1
    invoke-virtual {v7, v1}, LC3/K;->n(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v9

    .line 55
    if-eqz v9, :cond_23

    .line 56
    .line 57
    const-string v14, "Format:"

    .line 58
    .line 59
    invoke-virtual {v9, v14}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 60
    .line 61
    .line 62
    move-result v14

    .line 63
    if-eqz v14, :cond_3

    .line 64
    .line 65
    invoke-static {v9}, LA4/a;->a(Ljava/lang/String;)LA4/a;

    .line 66
    .line 67
    .line 68
    move-result-object v6

    .line 69
    goto :goto_1

    .line 70
    :cond_3
    const-string v14, "Dialogue:"

    .line 71
    .line 72
    invoke-virtual {v9, v14}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 73
    .line 74
    .line 75
    move-result v15

    .line 76
    if-eqz v15, :cond_4

    .line 77
    .line 78
    if-nez v6, :cond_5

    .line 79
    .line 80
    const-string v10, "Skipping dialogue line before complete format: "

    .line 81
    .line 82
    invoke-virtual {v10, v9}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v9

    .line 86
    invoke-static {v9}, LC3/x;->g(Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    :cond_4
    :goto_2
    move-object/from16 v18, v1

    .line 90
    .line 91
    move-object/from16 v20, v6

    .line 92
    .line 93
    move-object/from16 v21, v7

    .line 94
    .line 95
    goto/16 :goto_15

    .line 96
    .line 97
    :cond_5
    invoke-virtual {v9, v14}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 98
    .line 99
    .line 100
    move-result v14

    .line 101
    invoke-static {v14}, LF3/m;->n(Z)V

    .line 102
    .line 103
    .line 104
    const/16 v14, 0x9

    .line 105
    .line 106
    invoke-virtual {v9, v14}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v14

    .line 110
    const-string v15, ","

    .line 111
    .line 112
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    iget v12, v6, LA4/a;->f:I

    .line 118
    .line 119
    invoke-virtual {v14, v15, v12}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v13

    .line 123
    array-length v14, v13

    .line 124
    if-eq v14, v12, :cond_6

    .line 125
    .line 126
    const-string v10, "Skipping dialogue line with fewer columns than format: "

    .line 127
    .line 128
    invoke-virtual {v10, v9}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v9

    .line 132
    invoke-static {v9}, LC3/x;->g(Ljava/lang/String;)V

    .line 133
    .line 134
    .line 135
    goto :goto_2

    .line 136
    :cond_6
    const/4 v12, -0x1

    .line 137
    iget v14, v6, LA4/a;->a:I

    .line 138
    .line 139
    if-eq v14, v12, :cond_7

    .line 140
    .line 141
    :try_start_0
    aget-object v15, v13, v14

    .line 142
    .line 143
    invoke-virtual {v15}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object v15

    .line 147
    invoke-static {v15}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 148
    .line 149
    .line 150
    move-result v14
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 151
    goto :goto_3

    .line 152
    :catch_0
    new-instance v15, Ljava/lang/StringBuilder;

    .line 153
    .line 154
    const-string v11, "Fail to parse layer: "

    .line 155
    .line 156
    invoke-direct {v15, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 157
    .line 158
    .line 159
    aget-object v11, v13, v14

    .line 160
    .line 161
    invoke-virtual {v15, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 162
    .line 163
    .line 164
    invoke-virtual {v15}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object v11

    .line 168
    invoke-static {v11}, LC3/x;->g(Ljava/lang/String;)V

    .line 169
    .line 170
    .line 171
    :cond_7
    const/4 v14, 0x0

    .line 172
    :goto_3
    iget v11, v6, LA4/a;->b:I

    .line 173
    .line 174
    aget-object v11, v13, v11

    .line 175
    .line 176
    invoke-static {v11}, LA4/b;->e(Ljava/lang/String;)J

    .line 177
    .line 178
    .line 179
    move-result-wide v10

    .line 180
    cmp-long v16, v10, p1

    .line 181
    .line 182
    const-string v15, "Skipping invalid timing: "

    .line 183
    .line 184
    if-nez v16, :cond_8

    .line 185
    .line 186
    invoke-virtual {v15, v9}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v9

    .line 190
    invoke-static {v9}, LC3/x;->g(Ljava/lang/String;)V

    .line 191
    .line 192
    .line 193
    goto :goto_2

    .line 194
    :cond_8
    iget v8, v6, LA4/a;->c:I

    .line 195
    .line 196
    aget-object v8, v13, v8

    .line 197
    .line 198
    move-object/from16 v18, v13

    .line 199
    .line 200
    invoke-static {v8}, LA4/b;->e(Ljava/lang/String;)J

    .line 201
    .line 202
    .line 203
    move-result-wide v12

    .line 204
    cmp-long v8, v12, p1

    .line 205
    .line 206
    if-eqz v8, :cond_9

    .line 207
    .line 208
    cmp-long v8, v12, v10

    .line 209
    .line 210
    if-gtz v8, :cond_a

    .line 211
    .line 212
    :cond_9
    move-object/from16 v18, v1

    .line 213
    .line 214
    move-object/from16 v20, v6

    .line 215
    .line 216
    move-object/from16 v21, v7

    .line 217
    .line 218
    goto/16 :goto_14

    .line 219
    .line 220
    :cond_a
    iget-object v8, v0, LA4/b;->d:Ljava/util/LinkedHashMap;

    .line 221
    .line 222
    if-eqz v8, :cond_b

    .line 223
    .line 224
    iget v9, v6, LA4/a;->d:I

    .line 225
    .line 226
    const/4 v15, -0x1

    .line 227
    if-eq v9, v15, :cond_b

    .line 228
    .line 229
    aget-object v9, v18, v9

    .line 230
    .line 231
    invoke-virtual {v9}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 232
    .line 233
    .line 234
    move-result-object v9

    .line 235
    invoke-virtual {v8, v9}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 236
    .line 237
    .line 238
    move-result-object v8

    .line 239
    check-cast v8, LA4/c;

    .line 240
    .line 241
    goto :goto_4

    .line 242
    :cond_b
    const/4 v8, 0x0

    .line 243
    :goto_4
    iget v9, v6, LA4/a;->e:I

    .line 244
    .line 245
    aget-object v9, v18, v9

    .line 246
    .line 247
    sget-object v15, LA4/c$b;->a:Ljava/util/regex/Pattern;

    .line 248
    .line 249
    invoke-virtual {v15, v9}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 250
    .line 251
    .line 252
    move-result-object v15

    .line 253
    move-object/from16 v18, v1

    .line 254
    .line 255
    move-object/from16 v20, v6

    .line 256
    .line 257
    const/4 v1, -0x1

    .line 258
    const/4 v6, 0x0

    .line 259
    :goto_5
    invoke-virtual {v15}, Ljava/util/regex/Matcher;->find()Z

    .line 260
    .line 261
    .line 262
    move-result v21

    .line 263
    if-eqz v21, :cond_f

    .line 264
    .line 265
    move-object/from16 v21, v7

    .line 266
    .line 267
    const/4 v7, 0x1

    .line 268
    invoke-virtual {v15, v7}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 269
    .line 270
    .line 271
    move-result-object v3

    .line 272
    move-object v7, v15

    .line 273
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 274
    .line 275
    .line 276
    :try_start_1
    invoke-static {v3}, LA4/c$b;->a(Ljava/lang/String;)Landroid/graphics/PointF;

    .line 277
    .line 278
    .line 279
    move-result-object v17
    :try_end_1
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_1

    .line 280
    if-eqz v17, :cond_c

    .line 281
    .line 282
    move-object/from16 v6, v17

    .line 283
    .line 284
    :catch_1
    :cond_c
    :try_start_2
    sget-object v15, LA4/c$b;->d:Ljava/util/regex/Pattern;

    .line 285
    .line 286
    invoke-virtual {v15, v3}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 287
    .line 288
    .line 289
    move-result-object v3

    .line 290
    invoke-virtual {v3}, Ljava/util/regex/Matcher;->find()Z

    .line 291
    .line 292
    .line 293
    move-result v15

    .line 294
    if-eqz v15, :cond_d

    .line 295
    .line 296
    const/4 v15, 0x1

    .line 297
    invoke-virtual {v3, v15}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 298
    .line 299
    .line 300
    move-result-object v3

    .line 301
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 302
    .line 303
    .line 304
    invoke-static {v3}, LA4/c;->a(Ljava/lang/String;)I

    .line 305
    .line 306
    .line 307
    move-result v3
    :try_end_2
    .catch Ljava/lang/RuntimeException; {:try_start_2 .. :try_end_2} :catch_2

    .line 308
    :goto_6
    const/4 v15, -0x1

    .line 309
    goto :goto_7

    .line 310
    :cond_d
    const/4 v3, -0x1

    .line 311
    goto :goto_6

    .line 312
    :goto_7
    if-eq v3, v15, :cond_e

    .line 313
    .line 314
    move v1, v3

    .line 315
    :catch_2
    :cond_e
    move-object v15, v7

    .line 316
    move-object/from16 v7, v21

    .line 317
    .line 318
    goto :goto_5

    .line 319
    :cond_f
    move-object/from16 v21, v7

    .line 320
    .line 321
    new-instance v3, LA4/c$b;

    .line 322
    .line 323
    sget-object v3, LA4/c$b;->a:Ljava/util/regex/Pattern;

    .line 324
    .line 325
    invoke-virtual {v3, v9}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 326
    .line 327
    .line 328
    move-result-object v3

    .line 329
    const-string v7, ""

    .line 330
    .line 331
    invoke-virtual {v3, v7}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    .line 332
    .line 333
    .line 334
    move-result-object v3

    .line 335
    const-string v7, "\\N"

    .line 336
    .line 337
    const-string v9, "\n"

    .line 338
    .line 339
    invoke-virtual {v3, v7, v9}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 340
    .line 341
    .line 342
    move-result-object v3

    .line 343
    const-string v7, "\\n"

    .line 344
    .line 345
    invoke-virtual {v3, v7, v9}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 346
    .line 347
    .line 348
    move-result-object v3

    .line 349
    const-string v7, "\\h"

    .line 350
    .line 351
    const-string v9, "\u00a0"

    .line 352
    .line 353
    invoke-virtual {v3, v7, v9}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 354
    .line 355
    .line 356
    move-result-object v3

    .line 357
    iget v7, v0, LA4/b;->e:F

    .line 358
    .line 359
    iget v9, v0, LA4/b;->f:F

    .line 360
    .line 361
    new-instance v15, Landroid/text/SpannableString;

    .line 362
    .line 363
    invoke-direct {v15, v3}, Landroid/text/SpannableString;-><init>(Ljava/lang/CharSequence;)V

    .line 364
    .line 365
    .line 366
    new-instance v3, LB3/a$a;

    .line 367
    .line 368
    invoke-direct {v3}, LB3/a$a;-><init>()V

    .line 369
    .line 370
    .line 371
    iput-object v15, v3, LB3/a$a;->a:Ljava/lang/CharSequence;

    .line 372
    .line 373
    const/4 v0, 0x0

    .line 374
    iput-object v0, v3, LB3/a$a;->b:Landroid/graphics/Bitmap;

    .line 375
    .line 376
    iput v14, v3, LB3/a$a;->r:I

    .line 377
    .line 378
    if-eqz v8, :cond_18

    .line 379
    .line 380
    const p1, -0x800001

    .line 381
    .line 382
    .line 383
    iget-object v0, v8, LA4/c;->c:Ljava/lang/Integer;

    .line 384
    .line 385
    if-eqz v0, :cond_10

    .line 386
    .line 387
    new-instance v14, Landroid/text/style/ForegroundColorSpan;

    .line 388
    .line 389
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 390
    .line 391
    .line 392
    move-result v0

    .line 393
    invoke-direct {v14, v0}, Landroid/text/style/ForegroundColorSpan;-><init>(I)V

    .line 394
    .line 395
    .line 396
    invoke-virtual {v15}, Landroid/text/SpannableString;->length()I

    .line 397
    .line 398
    .line 399
    move-result v0

    .line 400
    move/from16 v22, v7

    .line 401
    .line 402
    move/from16 v23, v9

    .line 403
    .line 404
    const/4 v7, 0x0

    .line 405
    const/16 v9, 0x21

    .line 406
    .line 407
    invoke-virtual {v15, v14, v7, v0, v9}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 408
    .line 409
    .line 410
    goto :goto_8

    .line 411
    :cond_10
    move/from16 v22, v7

    .line 412
    .line 413
    move/from16 v23, v9

    .line 414
    .line 415
    :goto_8
    iget v0, v8, LA4/c;->j:I

    .line 416
    .line 417
    const/4 v7, 0x3

    .line 418
    if-ne v0, v7, :cond_11

    .line 419
    .line 420
    iget-object v0, v8, LA4/c;->d:Ljava/lang/Integer;

    .line 421
    .line 422
    if-eqz v0, :cond_11

    .line 423
    .line 424
    new-instance v9, Landroid/text/style/BackgroundColorSpan;

    .line 425
    .line 426
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 427
    .line 428
    .line 429
    move-result v0

    .line 430
    invoke-direct {v9, v0}, Landroid/text/style/BackgroundColorSpan;-><init>(I)V

    .line 431
    .line 432
    .line 433
    invoke-virtual {v15}, Landroid/text/SpannableString;->length()I

    .line 434
    .line 435
    .line 436
    move-result v0

    .line 437
    const/16 v7, 0x21

    .line 438
    .line 439
    const/4 v14, 0x0

    .line 440
    invoke-virtual {v15, v9, v14, v0, v7}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 441
    .line 442
    .line 443
    :cond_11
    iget v0, v8, LA4/c;->e:F

    .line 444
    .line 445
    cmpl-float v7, v0, p1

    .line 446
    .line 447
    if-eqz v7, :cond_12

    .line 448
    .line 449
    cmpl-float v7, v23, p1

    .line 450
    .line 451
    if-eqz v7, :cond_12

    .line 452
    .line 453
    div-float v0, v0, v23

    .line 454
    .line 455
    iput v0, v3, LB3/a$a;->k:F

    .line 456
    .line 457
    const/4 v7, 0x1

    .line 458
    iput v7, v3, LB3/a$a;->j:I

    .line 459
    .line 460
    :cond_12
    move-object v0, v15

    .line 461
    iget-boolean v7, v8, LA4/c;->g:Z

    .line 462
    .line 463
    iget-boolean v9, v8, LA4/c;->f:Z

    .line 464
    .line 465
    if-eqz v9, :cond_13

    .line 466
    .line 467
    if-eqz v7, :cond_13

    .line 468
    .line 469
    new-instance v7, Landroid/text/style/StyleSpan;

    .line 470
    .line 471
    const/4 v9, 0x3

    .line 472
    invoke-direct {v7, v9}, Landroid/text/style/StyleSpan;-><init>(I)V

    .line 473
    .line 474
    .line 475
    invoke-virtual {v0}, Landroid/text/SpannableString;->length()I

    .line 476
    .line 477
    .line 478
    move-result v9

    .line 479
    const/4 v14, 0x0

    .line 480
    const/16 v15, 0x21

    .line 481
    .line 482
    invoke-virtual {v0, v7, v14, v9, v15}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 483
    .line 484
    .line 485
    goto :goto_9

    .line 486
    :cond_13
    const/4 v14, 0x0

    .line 487
    const/16 v15, 0x21

    .line 488
    .line 489
    if-eqz v9, :cond_14

    .line 490
    .line 491
    new-instance v7, Landroid/text/style/StyleSpan;

    .line 492
    .line 493
    const/4 v9, 0x1

    .line 494
    invoke-direct {v7, v9}, Landroid/text/style/StyleSpan;-><init>(I)V

    .line 495
    .line 496
    .line 497
    invoke-virtual {v0}, Landroid/text/SpannableString;->length()I

    .line 498
    .line 499
    .line 500
    move-result v9

    .line 501
    invoke-virtual {v0, v7, v14, v9, v15}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 502
    .line 503
    .line 504
    goto :goto_9

    .line 505
    :cond_14
    if-eqz v7, :cond_15

    .line 506
    .line 507
    new-instance v7, Landroid/text/style/StyleSpan;

    .line 508
    .line 509
    const/4 v9, 0x2

    .line 510
    invoke-direct {v7, v9}, Landroid/text/style/StyleSpan;-><init>(I)V

    .line 511
    .line 512
    .line 513
    invoke-virtual {v0}, Landroid/text/SpannableString;->length()I

    .line 514
    .line 515
    .line 516
    move-result v9

    .line 517
    invoke-virtual {v0, v7, v14, v9, v15}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 518
    .line 519
    .line 520
    :cond_15
    :goto_9
    iget-boolean v7, v8, LA4/c;->h:Z

    .line 521
    .line 522
    if-eqz v7, :cond_16

    .line 523
    .line 524
    new-instance v7, Landroid/text/style/UnderlineSpan;

    .line 525
    .line 526
    invoke-direct {v7}, Landroid/text/style/UnderlineSpan;-><init>()V

    .line 527
    .line 528
    .line 529
    invoke-virtual {v0}, Landroid/text/SpannableString;->length()I

    .line 530
    .line 531
    .line 532
    move-result v9

    .line 533
    invoke-virtual {v0, v7, v14, v9, v15}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 534
    .line 535
    .line 536
    :cond_16
    iget-boolean v7, v8, LA4/c;->i:Z

    .line 537
    .line 538
    if-eqz v7, :cond_17

    .line 539
    .line 540
    new-instance v7, Landroid/text/style/StrikethroughSpan;

    .line 541
    .line 542
    invoke-direct {v7}, Landroid/text/style/StrikethroughSpan;-><init>()V

    .line 543
    .line 544
    .line 545
    invoke-virtual {v0}, Landroid/text/SpannableString;->length()I

    .line 546
    .line 547
    .line 548
    move-result v9

    .line 549
    invoke-virtual {v0, v7, v14, v9, v15}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 550
    .line 551
    .line 552
    :cond_17
    :goto_a
    const/4 v15, -0x1

    .line 553
    goto :goto_b

    .line 554
    :cond_18
    move/from16 v22, v7

    .line 555
    .line 556
    move/from16 v23, v9

    .line 557
    .line 558
    const p1, -0x800001

    .line 559
    .line 560
    .line 561
    goto :goto_a

    .line 562
    :goto_b
    if-eq v1, v15, :cond_19

    .line 563
    .line 564
    move v15, v1

    .line 565
    goto :goto_c

    .line 566
    :cond_19
    if-eqz v8, :cond_1a

    .line 567
    .line 568
    iget v0, v8, LA4/c;->b:I

    .line 569
    .line 570
    move v15, v0

    .line 571
    :cond_1a
    :goto_c
    const-string v0, "Unknown alignment: "

    .line 572
    .line 573
    packed-switch v15, :pswitch_data_0

    .line 574
    .line 575
    .line 576
    :pswitch_0
    invoke-static {v15, v0}, LA3/f;->f(ILjava/lang/String;)V

    .line 577
    .line 578
    .line 579
    :pswitch_1
    const/4 v1, 0x0

    .line 580
    goto :goto_d

    .line 581
    :pswitch_2
    sget-object v1, Landroid/text/Layout$Alignment;->ALIGN_OPPOSITE:Landroid/text/Layout$Alignment;

    .line 582
    .line 583
    goto :goto_d

    .line 584
    :pswitch_3
    sget-object v1, Landroid/text/Layout$Alignment;->ALIGN_CENTER:Landroid/text/Layout$Alignment;

    .line 585
    .line 586
    goto :goto_d

    .line 587
    :pswitch_4
    sget-object v1, Landroid/text/Layout$Alignment;->ALIGN_NORMAL:Landroid/text/Layout$Alignment;

    .line 588
    .line 589
    :goto_d
    iput-object v1, v3, LB3/a$a;->c:Landroid/text/Layout$Alignment;

    .line 590
    .line 591
    const/high16 v1, -0x80000000

    .line 592
    .line 593
    packed-switch v15, :pswitch_data_1

    .line 594
    .line 595
    .line 596
    :pswitch_5
    invoke-static {v15, v0}, LA3/f;->f(ILjava/lang/String;)V

    .line 597
    .line 598
    .line 599
    :pswitch_6
    move v7, v1

    .line 600
    goto :goto_e

    .line 601
    :pswitch_7
    const/4 v7, 0x2

    .line 602
    goto :goto_e

    .line 603
    :pswitch_8
    const/4 v7, 0x1

    .line 604
    goto :goto_e

    .line 605
    :pswitch_9
    const/4 v7, 0x0

    .line 606
    :goto_e
    iput v7, v3, LB3/a$a;->i:I

    .line 607
    .line 608
    packed-switch v15, :pswitch_data_2

    .line 609
    .line 610
    .line 611
    :pswitch_a
    invoke-static {v15, v0}, LA3/f;->f(ILjava/lang/String;)V

    .line 612
    .line 613
    .line 614
    :pswitch_b
    move v15, v1

    .line 615
    goto :goto_f

    .line 616
    :pswitch_c
    const/4 v15, 0x0

    .line 617
    goto :goto_f

    .line 618
    :pswitch_d
    const/4 v15, 0x1

    .line 619
    goto :goto_f

    .line 620
    :pswitch_e
    const/4 v15, 0x2

    .line 621
    :goto_f
    iput v15, v3, LB3/a$a;->g:I

    .line 622
    .line 623
    if-eqz v6, :cond_1b

    .line 624
    .line 625
    cmpl-float v0, v23, p1

    .line 626
    .line 627
    if-eqz v0, :cond_1b

    .line 628
    .line 629
    cmpl-float v0, v22, p1

    .line 630
    .line 631
    if-eqz v0, :cond_1b

    .line 632
    .line 633
    iget v0, v6, Landroid/graphics/PointF;->x:F

    .line 634
    .line 635
    div-float v0, v0, v22

    .line 636
    .line 637
    iput v0, v3, LB3/a$a;->h:F

    .line 638
    .line 639
    iget v0, v6, Landroid/graphics/PointF;->y:F

    .line 640
    .line 641
    div-float v0, v0, v23

    .line 642
    .line 643
    iput v0, v3, LB3/a$a;->e:F

    .line 644
    .line 645
    const/4 v14, 0x0

    .line 646
    iput v14, v3, LB3/a$a;->f:I

    .line 647
    .line 648
    goto :goto_12

    .line 649
    :cond_1b
    iget v0, v3, LB3/a$a;->i:I

    .line 650
    .line 651
    const v1, 0x3d4ccccd    # 0.05f

    .line 652
    .line 653
    .line 654
    const/high16 v6, 0x3f000000    # 0.5f

    .line 655
    .line 656
    const v7, 0x3f733333    # 0.95f

    .line 657
    .line 658
    .line 659
    if-eqz v0, :cond_1e

    .line 660
    .line 661
    const/4 v9, 0x1

    .line 662
    if-eq v0, v9, :cond_1d

    .line 663
    .line 664
    const/4 v8, 0x2

    .line 665
    if-eq v0, v8, :cond_1c

    .line 666
    .line 667
    move/from16 v0, p1

    .line 668
    .line 669
    goto :goto_10

    .line 670
    :cond_1c
    move v0, v7

    .line 671
    goto :goto_10

    .line 672
    :cond_1d
    const/4 v8, 0x2

    .line 673
    move v0, v6

    .line 674
    goto :goto_10

    .line 675
    :cond_1e
    const/4 v8, 0x2

    .line 676
    const/4 v9, 0x1

    .line 677
    move v0, v1

    .line 678
    :goto_10
    iput v0, v3, LB3/a$a;->h:F

    .line 679
    .line 680
    if-eqz v15, :cond_21

    .line 681
    .line 682
    if-eq v15, v9, :cond_20

    .line 683
    .line 684
    if-eq v15, v8, :cond_1f

    .line 685
    .line 686
    move/from16 v14, p1

    .line 687
    .line 688
    goto :goto_11

    .line 689
    :cond_1f
    move v14, v7

    .line 690
    goto :goto_11

    .line 691
    :cond_20
    move v14, v6

    .line 692
    goto :goto_11

    .line 693
    :cond_21
    move v14, v1

    .line 694
    :goto_11
    iput v14, v3, LB3/a$a;->e:F

    .line 695
    .line 696
    const/4 v14, 0x0

    .line 697
    iput v14, v3, LB3/a$a;->f:I

    .line 698
    .line 699
    :goto_12
    invoke-virtual {v3}, LB3/a$a;->a()LB3/a;

    .line 700
    .line 701
    .line 702
    move-result-object v0

    .line 703
    invoke-static {v10, v11, v5, v4}, LA4/b;->c(JLjava/util/ArrayList;Ljava/util/ArrayList;)I

    .line 704
    .line 705
    .line 706
    move-result v1

    .line 707
    invoke-static {v12, v13, v5, v4}, LA4/b;->c(JLjava/util/ArrayList;Ljava/util/ArrayList;)I

    .line 708
    .line 709
    .line 710
    move-result v3

    .line 711
    :goto_13
    if-ge v1, v3, :cond_22

    .line 712
    .line 713
    invoke-virtual {v4, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 714
    .line 715
    .line 716
    move-result-object v6

    .line 717
    check-cast v6, Ljava/util/List;

    .line 718
    .line 719
    invoke-interface {v6, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 720
    .line 721
    .line 722
    add-int/lit8 v1, v1, 0x1

    .line 723
    .line 724
    goto :goto_13

    .line 725
    :goto_14
    invoke-virtual {v15, v9}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 726
    .line 727
    .line 728
    move-result-object v0

    .line 729
    invoke-static {v0}, LC3/x;->g(Ljava/lang/String;)V

    .line 730
    .line 731
    .line 732
    :cond_22
    :goto_15
    move-object/from16 v0, p0

    .line 733
    .line 734
    move-object/from16 v1, v18

    .line 735
    .line 736
    move-object/from16 v6, v20

    .line 737
    .line 738
    move-object/from16 v7, v21

    .line 739
    .line 740
    goto/16 :goto_1

    .line 741
    .line 742
    :cond_23
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 743
    .line 744
    .line 745
    .line 746
    .line 747
    const/4 v14, 0x0

    .line 748
    iget-wide v0, v2, Lw4/n$b;->a:J

    .line 749
    .line 750
    cmp-long v3, v0, p1

    .line 751
    .line 752
    if-eqz v3, :cond_24

    .line 753
    .line 754
    iget-boolean v2, v2, Lw4/n$b;->b:Z

    .line 755
    .line 756
    if-eqz v2, :cond_24

    .line 757
    .line 758
    new-instance v8, Ljava/util/ArrayList;

    .line 759
    .line 760
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 761
    .line 762
    .line 763
    goto :goto_16

    .line 764
    :cond_24
    const/4 v8, 0x0

    .line 765
    :goto_16
    move v11, v14

    .line 766
    :goto_17
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 767
    .line 768
    .line 769
    move-result v2

    .line 770
    if-ge v11, v2, :cond_2a

    .line 771
    .line 772
    invoke-virtual {v4, v11}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 773
    .line 774
    .line 775
    move-result-object v2

    .line 776
    move-object/from16 v17, v2

    .line 777
    .line 778
    check-cast v17, Ljava/util/List;

    .line 779
    .line 780
    invoke-interface/range {v17 .. v17}, Ljava/util/List;->isEmpty()Z

    .line 781
    .line 782
    .line 783
    move-result v2

    .line 784
    if-eqz v2, :cond_25

    .line 785
    .line 786
    if-eqz v11, :cond_25

    .line 787
    .line 788
    move-object/from16 v3, p5

    .line 789
    .line 790
    const/4 v15, 0x1

    .line 791
    goto :goto_19

    .line 792
    :cond_25
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 793
    .line 794
    .line 795
    move-result v2

    .line 796
    const/4 v15, 0x1

    .line 797
    sub-int/2addr v2, v15

    .line 798
    if-eq v11, v2, :cond_29

    .line 799
    .line 800
    invoke-virtual {v5, v11}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 801
    .line 802
    .line 803
    move-result-object v2

    .line 804
    check-cast v2, Ljava/lang/Long;

    .line 805
    .line 806
    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    .line 807
    .line 808
    .line 809
    move-result-wide v18

    .line 810
    add-int/lit8 v2, v11, 0x1

    .line 811
    .line 812
    invoke-virtual {v5, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 813
    .line 814
    .line 815
    move-result-object v2

    .line 816
    check-cast v2, Ljava/lang/Long;

    .line 817
    .line 818
    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    .line 819
    .line 820
    .line 821
    move-result-wide v2

    .line 822
    new-instance v16, Lw4/c;

    .line 823
    .line 824
    sub-long v20, v2, v18

    .line 825
    .line 826
    invoke-direct/range {v16 .. v21}, Lw4/c;-><init>(Ljava/util/List;JJ)V

    .line 827
    .line 828
    .line 829
    move-object/from16 v6, v16

    .line 830
    .line 831
    cmp-long v7, v0, p1

    .line 832
    .line 833
    if-eqz v7, :cond_26

    .line 834
    .line 835
    cmp-long v2, v2, v0

    .line 836
    .line 837
    if-ltz v2, :cond_27

    .line 838
    .line 839
    :cond_26
    move-object/from16 v3, p5

    .line 840
    .line 841
    goto :goto_18

    .line 842
    :cond_27
    if-eqz v8, :cond_28

    .line 843
    .line 844
    invoke-interface {v8, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 845
    .line 846
    .line 847
    :cond_28
    move-object/from16 v3, p5

    .line 848
    .line 849
    goto :goto_19

    .line 850
    :goto_18
    invoke-interface {v3, v6}, LC3/o;->accept(Ljava/lang/Object;)V

    .line 851
    .line 852
    .line 853
    :goto_19
    add-int/lit8 v11, v11, 0x1

    .line 854
    .line 855
    goto :goto_17

    .line 856
    :cond_29
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 857
    .line 858
    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 859
    .line 860
    .line 861
    throw v0

    .line 862
    :cond_2a
    move-object/from16 v3, p5

    .line 863
    .line 864
    if-eqz v8, :cond_2b

    .line 865
    .line 866
    invoke-interface {v8}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 867
    .line 868
    .line 869
    move-result-object v0

    .line 870
    :goto_1a
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 871
    .line 872
    .line 873
    move-result v1

    .line 874
    if-eqz v1, :cond_2b

    .line 875
    .line 876
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 877
    .line 878
    .line 879
    move-result-object v1

    .line 880
    check-cast v1, Lw4/c;

    .line 881
    .line 882
    invoke-interface {v3, v1}, LC3/o;->accept(Ljava/lang/Object;)V

    .line 883
    .line 884
    .line 885
    goto :goto_1a

    .line 886
    :cond_2b
    return-void

    .line 887
    :pswitch_data_0
    .packed-switch -0x1
        :pswitch_1
        :pswitch_0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_4
        :pswitch_3
        :pswitch_2
    .end packed-switch

    .line 888
    .line 889
    .line 890
    .line 891
    .line 892
    .line 893
    .line 894
    .line 895
    .line 896
    .line 897
    .line 898
    .line 899
    .line 900
    .line 901
    .line 902
    .line 903
    .line 904
    .line 905
    .line 906
    .line 907
    .line 908
    .line 909
    .line 910
    .line 911
    .line 912
    .line 913
    :pswitch_data_1
    .packed-switch -0x1
        :pswitch_6
        :pswitch_5
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_9
        :pswitch_8
        :pswitch_7
    .end packed-switch

    .line 914
    .line 915
    .line 916
    .line 917
    .line 918
    .line 919
    .line 920
    .line 921
    .line 922
    .line 923
    .line 924
    .line 925
    .line 926
    .line 927
    .line 928
    .line 929
    .line 930
    .line 931
    .line 932
    .line 933
    .line 934
    .line 935
    .line 936
    .line 937
    .line 938
    .line 939
    :pswitch_data_2
    .packed-switch -0x1
        :pswitch_b
        :pswitch_a
        :pswitch_e
        :pswitch_e
        :pswitch_e
        :pswitch_d
        :pswitch_d
        :pswitch_d
        :pswitch_c
        :pswitch_c
        :pswitch_c
    .end packed-switch
.end method

.method public final d(LC3/K;Ljava/nio/charset/Charset;)V
    .locals 30

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    const/4 v2, 0x6

    .line 4
    const/4 v3, 0x3

    .line 5
    const/4 v4, 0x7

    .line 6
    const/4 v5, -0x1

    .line 7
    const/4 v6, 0x2

    .line 8
    const/4 v7, 0x0

    .line 9
    const/16 v8, 0x8

    .line 10
    .line 11
    const/4 v9, 0x1

    .line 12
    :cond_0
    :goto_0
    invoke-virtual/range {p1 .. p2}, LC3/K;->n(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-eqz v0, :cond_27

    .line 17
    .line 18
    const-string v10, "[Script Info]"

    .line 19
    .line 20
    invoke-virtual {v10, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 21
    .line 22
    .line 23
    move-result v10

    .line 24
    const/high16 v11, 0x110000

    .line 25
    .line 26
    const/16 v12, 0x5b

    .line 27
    .line 28
    if-eqz v10, :cond_6

    .line 29
    .line 30
    :catch_0
    :goto_1
    invoke-virtual/range {p1 .. p2}, LC3/K;->n(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    if-eqz v0, :cond_0

    .line 35
    .line 36
    invoke-virtual/range {p1 .. p1}, LC3/K;->a()I

    .line 37
    .line 38
    .line 39
    move-result v10

    .line 40
    if-eqz v10, :cond_2

    .line 41
    .line 42
    invoke-virtual/range {p1 .. p2}, LC3/K;->h(Ljava/nio/charset/Charset;)I

    .line 43
    .line 44
    .line 45
    move-result v10

    .line 46
    if-eqz v10, :cond_1

    .line 47
    .line 48
    ushr-int/2addr v10, v8

    .line 49
    int-to-long v13, v10

    .line 50
    invoke-static {v13, v14}, LYf/b;->i1(J)I

    .line 51
    .line 52
    .line 53
    move-result v10

    .line 54
    goto :goto_2

    .line 55
    :cond_1
    move v10, v11

    .line 56
    :goto_2
    if-eq v10, v12, :cond_0

    .line 57
    .line 58
    :cond_2
    const-string v10, ":"

    .line 59
    .line 60
    invoke-virtual {v0, v10}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    array-length v10, v0

    .line 65
    if-eq v10, v6, :cond_3

    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_3
    aget-object v10, v0, v7

    .line 69
    .line 70
    invoke-virtual {v10}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v10

    .line 74
    invoke-static {v10}, LFi/i;->l(Ljava/lang/String;)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v10

    .line 78
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 79
    .line 80
    .line 81
    const-string v13, "playresx"

    .line 82
    .line 83
    invoke-virtual {v10, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result v13

    .line 87
    if-nez v13, :cond_5

    .line 88
    .line 89
    const-string v13, "playresy"

    .line 90
    .line 91
    invoke-virtual {v10, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    move-result v10

    .line 95
    if-nez v10, :cond_4

    .line 96
    .line 97
    goto :goto_1

    .line 98
    :cond_4
    :try_start_0
    aget-object v0, v0, v9

    .line 99
    .line 100
    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    invoke-static {v0}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 105
    .line 106
    .line 107
    move-result v0

    .line 108
    iput v0, v1, LA4/b;->f:F

    .line 109
    .line 110
    goto :goto_1

    .line 111
    :cond_5
    aget-object v0, v0, v9

    .line 112
    .line 113
    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    invoke-static {v0}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 118
    .line 119
    .line 120
    move-result v0

    .line 121
    iput v0, v1, LA4/b;->e:F
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 122
    .line 123
    goto :goto_1

    .line 124
    :cond_6
    const-string v10, "[V4+ Styles]"

    .line 125
    .line 126
    invoke-virtual {v10, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 127
    .line 128
    .line 129
    move-result v10

    .line 130
    if-eqz v10, :cond_25

    .line 131
    .line 132
    new-instance v10, Ljava/util/LinkedHashMap;

    .line 133
    .line 134
    invoke-direct {v10}, Ljava/util/LinkedHashMap;-><init>()V

    .line 135
    .line 136
    .line 137
    const/4 v13, 0x0

    .line 138
    move-object v14, v13

    .line 139
    :goto_3
    invoke-virtual/range {p1 .. p2}, LC3/K;->n(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v15

    .line 143
    if-eqz v15, :cond_23

    .line 144
    .line 145
    invoke-virtual/range {p1 .. p1}, LC3/K;->a()I

    .line 146
    .line 147
    .line 148
    move-result v0

    .line 149
    if-eqz v0, :cond_8

    .line 150
    .line 151
    invoke-virtual/range {p1 .. p2}, LC3/K;->h(Ljava/nio/charset/Charset;)I

    .line 152
    .line 153
    .line 154
    move-result v0

    .line 155
    if-eqz v0, :cond_7

    .line 156
    .line 157
    ushr-int/2addr v0, v8

    .line 158
    int-to-long v6, v0

    .line 159
    invoke-static {v6, v7}, LYf/b;->i1(J)I

    .line 160
    .line 161
    .line 162
    move-result v0

    .line 163
    goto :goto_4

    .line 164
    :cond_7
    move v0, v11

    .line 165
    :goto_4
    if-eq v0, v12, :cond_23

    .line 166
    .line 167
    :cond_8
    const-string v0, "Format:"

    .line 168
    .line 169
    invoke-virtual {v15, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 170
    .line 171
    .line 172
    move-result v0

    .line 173
    const-string v6, ","

    .line 174
    .line 175
    if-eqz v0, :cond_15

    .line 176
    .line 177
    invoke-virtual {v15, v4}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object v0

    .line 181
    invoke-static {v0, v6}, Landroid/text/TextUtils;->split(Ljava/lang/String;Ljava/lang/String;)[Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object v0

    .line 185
    move v7, v5

    .line 186
    move/from16 v18, v7

    .line 187
    .line 188
    move/from16 v19, v18

    .line 189
    .line 190
    move/from16 v20, v19

    .line 191
    .line 192
    move/from16 v21, v20

    .line 193
    .line 194
    move/from16 v22, v21

    .line 195
    .line 196
    move/from16 v23, v22

    .line 197
    .line 198
    move/from16 v24, v23

    .line 199
    .line 200
    move/from16 v25, v24

    .line 201
    .line 202
    move/from16 v26, v25

    .line 203
    .line 204
    const/4 v6, 0x0

    .line 205
    :goto_5
    array-length v14, v0

    .line 206
    if-ge v6, v14, :cond_13

    .line 207
    .line 208
    aget-object v14, v0, v6

    .line 209
    .line 210
    invoke-virtual {v14}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 211
    .line 212
    .line 213
    move-result-object v14

    .line 214
    invoke-static {v14}, LFi/i;->l(Ljava/lang/String;)Ljava/lang/String;

    .line 215
    .line 216
    .line 217
    move-result-object v14

    .line 218
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 219
    .line 220
    .line 221
    invoke-virtual {v14}, Ljava/lang/String;->hashCode()I

    .line 222
    .line 223
    .line 224
    move-result v15

    .line 225
    sparse-switch v15, :sswitch_data_0

    .line 226
    .line 227
    .line 228
    :goto_6
    move v14, v5

    .line 229
    goto/16 :goto_7

    .line 230
    .line 231
    :sswitch_0
    const-string v15, "outlinecolour"

    .line 232
    .line 233
    invoke-virtual {v14, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 234
    .line 235
    .line 236
    move-result v14

    .line 237
    if-nez v14, :cond_9

    .line 238
    .line 239
    goto :goto_6

    .line 240
    :cond_9
    const/16 v14, 0x9

    .line 241
    .line 242
    goto/16 :goto_7

    .line 243
    .line 244
    :sswitch_1
    const-string v15, "alignment"

    .line 245
    .line 246
    invoke-virtual {v14, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 247
    .line 248
    .line 249
    move-result v14

    .line 250
    if-nez v14, :cond_a

    .line 251
    .line 252
    goto :goto_6

    .line 253
    :cond_a
    move v14, v8

    .line 254
    goto/16 :goto_7

    .line 255
    .line 256
    :sswitch_2
    const-string v15, "borderstyle"

    .line 257
    .line 258
    invoke-virtual {v14, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 259
    .line 260
    .line 261
    move-result v14

    .line 262
    if-nez v14, :cond_b

    .line 263
    .line 264
    goto :goto_6

    .line 265
    :cond_b
    move v14, v4

    .line 266
    goto :goto_7

    .line 267
    :sswitch_3
    const-string v15, "fontsize"

    .line 268
    .line 269
    invoke-virtual {v14, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 270
    .line 271
    .line 272
    move-result v14

    .line 273
    if-nez v14, :cond_c

    .line 274
    .line 275
    goto :goto_6

    .line 276
    :cond_c
    move v14, v2

    .line 277
    goto :goto_7

    .line 278
    :sswitch_4
    const-string v15, "name"

    .line 279
    .line 280
    invoke-virtual {v14, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 281
    .line 282
    .line 283
    move-result v14

    .line 284
    if-nez v14, :cond_d

    .line 285
    .line 286
    goto :goto_6

    .line 287
    :cond_d
    const/4 v14, 0x5

    .line 288
    goto :goto_7

    .line 289
    :sswitch_5
    const-string v15, "bold"

    .line 290
    .line 291
    invoke-virtual {v14, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 292
    .line 293
    .line 294
    move-result v14

    .line 295
    if-nez v14, :cond_e

    .line 296
    .line 297
    goto :goto_6

    .line 298
    :cond_e
    const/4 v14, 0x4

    .line 299
    goto :goto_7

    .line 300
    :sswitch_6
    const-string v15, "primarycolour"

    .line 301
    .line 302
    invoke-virtual {v14, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 303
    .line 304
    .line 305
    move-result v14

    .line 306
    if-nez v14, :cond_f

    .line 307
    .line 308
    goto :goto_6

    .line 309
    :cond_f
    move v14, v3

    .line 310
    goto :goto_7

    .line 311
    :sswitch_7
    const-string v15, "strikeout"

    .line 312
    .line 313
    invoke-virtual {v14, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 314
    .line 315
    .line 316
    move-result v14

    .line 317
    if-nez v14, :cond_10

    .line 318
    .line 319
    goto :goto_6

    .line 320
    :cond_10
    const/4 v14, 0x2

    .line 321
    goto :goto_7

    .line 322
    :sswitch_8
    const-string v15, "underline"

    .line 323
    .line 324
    invoke-virtual {v14, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 325
    .line 326
    .line 327
    move-result v14

    .line 328
    if-nez v14, :cond_11

    .line 329
    .line 330
    goto :goto_6

    .line 331
    :cond_11
    move v14, v9

    .line 332
    goto :goto_7

    .line 333
    :sswitch_9
    const-string v15, "italic"

    .line 334
    .line 335
    invoke-virtual {v14, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 336
    .line 337
    .line 338
    move-result v14

    .line 339
    if-nez v14, :cond_12

    .line 340
    .line 341
    goto :goto_6

    .line 342
    :cond_12
    const/4 v14, 0x0

    .line 343
    :goto_7
    packed-switch v14, :pswitch_data_0

    .line 344
    .line 345
    .line 346
    goto :goto_8

    .line 347
    :pswitch_0
    move/from16 v20, v6

    .line 348
    .line 349
    goto :goto_8

    .line 350
    :pswitch_1
    move/from16 v18, v6

    .line 351
    .line 352
    goto :goto_8

    .line 353
    :pswitch_2
    move/from16 v26, v6

    .line 354
    .line 355
    goto :goto_8

    .line 356
    :pswitch_3
    move/from16 v21, v6

    .line 357
    .line 358
    goto :goto_8

    .line 359
    :pswitch_4
    move v7, v6

    .line 360
    goto :goto_8

    .line 361
    :pswitch_5
    move/from16 v22, v6

    .line 362
    .line 363
    goto :goto_8

    .line 364
    :pswitch_6
    move/from16 v19, v6

    .line 365
    .line 366
    goto :goto_8

    .line 367
    :pswitch_7
    move/from16 v25, v6

    .line 368
    .line 369
    goto :goto_8

    .line 370
    :pswitch_8
    move/from16 v24, v6

    .line 371
    .line 372
    goto :goto_8

    .line 373
    :pswitch_9
    move/from16 v23, v6

    .line 374
    .line 375
    :goto_8
    add-int/2addr v6, v9

    .line 376
    goto/16 :goto_5

    .line 377
    .line 378
    :cond_13
    if-eq v7, v5, :cond_14

    .line 379
    .line 380
    new-instance v16, LA4/c$a;

    .line 381
    .line 382
    array-length v0, v0

    .line 383
    move/from16 v27, v0

    .line 384
    .line 385
    move/from16 v17, v7

    .line 386
    .line 387
    invoke-direct/range {v16 .. v27}, LA4/c$a;-><init>(IIIIIIIIIII)V

    .line 388
    .line 389
    .line 390
    move-object/from16 v14, v16

    .line 391
    .line 392
    goto :goto_9

    .line 393
    :cond_14
    move-object v14, v13

    .line 394
    :goto_9
    const/4 v6, 0x2

    .line 395
    const/4 v7, 0x0

    .line 396
    goto/16 :goto_3

    .line 397
    .line 398
    :cond_15
    const-string v0, "Style:"

    .line 399
    .line 400
    invoke-virtual {v15, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 401
    .line 402
    .line 403
    move-result v7

    .line 404
    if-eqz v7, :cond_22

    .line 405
    .line 406
    if-nez v14, :cond_16

    .line 407
    .line 408
    const-string v0, "Skipping \'Style:\' line before \'Format:\' line: "

    .line 409
    .line 410
    invoke-virtual {v0, v15}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 411
    .line 412
    .line 413
    move-result-object v0

    .line 414
    invoke-static {v0}, LC3/x;->g(Ljava/lang/String;)V

    .line 415
    .line 416
    .line 417
    goto/16 :goto_17

    .line 418
    .line 419
    :cond_16
    invoke-virtual {v15, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 420
    .line 421
    .line 422
    move-result v0

    .line 423
    invoke-static {v0}, LF3/m;->n(Z)V

    .line 424
    .line 425
    .line 426
    invoke-virtual {v15, v2}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 427
    .line 428
    .line 429
    move-result-object v0

    .line 430
    invoke-static {v0, v6}, Landroid/text/TextUtils;->split(Ljava/lang/String;Ljava/lang/String;)[Ljava/lang/String;

    .line 431
    .line 432
    .line 433
    move-result-object v6

    .line 434
    array-length v0, v6

    .line 435
    iget v7, v14, LA4/c$a;->k:I

    .line 436
    .line 437
    const-string v2, "\'"

    .line 438
    .line 439
    if-eq v0, v7, :cond_17

    .line 440
    .line 441
    array-length v0, v6

    .line 442
    sget v6, LC3/d0;->a:I

    .line 443
    .line 444
    sget-object v6, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 445
    .line 446
    const-string v6, "Skipping malformed \'Style:\' line (expected "

    .line 447
    .line 448
    const-string v4, " values, found "

    .line 449
    .line 450
    const-string v8, "): \'"

    .line 451
    .line 452
    invoke-static {v6, v7, v4, v0, v8}, LA/e;->d(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 453
    .line 454
    .line 455
    move-result-object v0

    .line 456
    invoke-virtual {v0, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 457
    .line 458
    .line 459
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 460
    .line 461
    .line 462
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 463
    .line 464
    .line 465
    move-result-object v0

    .line 466
    invoke-static {v0}, LC3/x;->g(Ljava/lang/String;)V

    .line 467
    .line 468
    .line 469
    :goto_a
    move-object v0, v13

    .line 470
    goto/16 :goto_16

    .line 471
    .line 472
    :cond_17
    :try_start_1
    new-instance v19, LA4/c;

    .line 473
    .line 474
    iget v0, v14, LA4/c$a;->a:I

    .line 475
    .line 476
    aget-object v0, v6, v0

    .line 477
    .line 478
    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 479
    .line 480
    .line 481
    move-result-object v20

    .line 482
    iget v0, v14, LA4/c$a;->b:I

    .line 483
    .line 484
    if-eq v0, v5, :cond_18

    .line 485
    .line 486
    aget-object v0, v6, v0

    .line 487
    .line 488
    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 489
    .line 490
    .line 491
    move-result-object v0

    .line 492
    invoke-static {v0}, LA4/c;->a(Ljava/lang/String;)I

    .line 493
    .line 494
    .line 495
    move-result v0

    .line 496
    move/from16 v21, v0

    .line 497
    .line 498
    goto :goto_b

    .line 499
    :catch_1
    move-exception v0

    .line 500
    goto/16 :goto_15

    .line 501
    .line 502
    :cond_18
    move/from16 v21, v5

    .line 503
    .line 504
    :goto_b
    iget v0, v14, LA4/c$a;->c:I

    .line 505
    .line 506
    if-eq v0, v5, :cond_19

    .line 507
    .line 508
    aget-object v0, v6, v0

    .line 509
    .line 510
    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 511
    .line 512
    .line 513
    move-result-object v0

    .line 514
    invoke-static {v0}, LA4/c;->c(Ljava/lang/String;)Ljava/lang/Integer;

    .line 515
    .line 516
    .line 517
    move-result-object v0

    .line 518
    move-object/from16 v22, v0

    .line 519
    .line 520
    goto :goto_c

    .line 521
    :cond_19
    move-object/from16 v22, v13

    .line 522
    .line 523
    :goto_c
    iget v0, v14, LA4/c$a;->d:I

    .line 524
    .line 525
    if-eq v0, v5, :cond_1a

    .line 526
    .line 527
    aget-object v0, v6, v0

    .line 528
    .line 529
    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 530
    .line 531
    .line 532
    move-result-object v0

    .line 533
    invoke-static {v0}, LA4/c;->c(Ljava/lang/String;)Ljava/lang/Integer;

    .line 534
    .line 535
    .line 536
    move-result-object v0

    .line 537
    move-object/from16 v23, v0

    .line 538
    .line 539
    goto :goto_d

    .line 540
    :cond_1a
    move-object/from16 v23, v13

    .line 541
    .line 542
    :goto_d
    iget v0, v14, LA4/c$a;->e:I

    .line 543
    .line 544
    if-eq v0, v5, :cond_1b

    .line 545
    .line 546
    aget-object v0, v6, v0

    .line 547
    .line 548
    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 549
    .line 550
    .line 551
    move-result-object v7
    :try_end_1
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_1

    .line 552
    :try_start_2
    invoke-static {v7}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 553
    .line 554
    .line 555
    move-result v4
    :try_end_2
    .catch Ljava/lang/NumberFormatException; {:try_start_2 .. :try_end_2} :catch_2
    .catch Ljava/lang/RuntimeException; {:try_start_2 .. :try_end_2} :catch_1

    .line 556
    goto :goto_e

    .line 557
    :catch_2
    move-exception v0

    .line 558
    :try_start_3
    new-instance v8, Ljava/lang/StringBuilder;

    .line 559
    .line 560
    const-string v4, "Failed to parse font size: \'"

    .line 561
    .line 562
    invoke-direct {v8, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 563
    .line 564
    .line 565
    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 566
    .line 567
    .line 568
    invoke-virtual {v8, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 569
    .line 570
    .line 571
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 572
    .line 573
    .line 574
    move-result-object v4

    .line 575
    invoke-static {v4, v0}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 576
    .line 577
    .line 578
    const v4, -0x800001

    .line 579
    .line 580
    .line 581
    :goto_e
    move/from16 v24, v4

    .line 582
    .line 583
    goto :goto_f

    .line 584
    :cond_1b
    const v24, -0x800001

    .line 585
    .line 586
    .line 587
    :goto_f
    iget v0, v14, LA4/c$a;->f:I

    .line 588
    .line 589
    if-eq v0, v5, :cond_1c

    .line 590
    .line 591
    aget-object v0, v6, v0

    .line 592
    .line 593
    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 594
    .line 595
    .line 596
    move-result-object v0

    .line 597
    invoke-static {v0}, LA4/c;->b(Ljava/lang/String;)Z

    .line 598
    .line 599
    .line 600
    move-result v0

    .line 601
    if-eqz v0, :cond_1c

    .line 602
    .line 603
    move/from16 v25, v9

    .line 604
    .line 605
    goto :goto_10

    .line 606
    :cond_1c
    const/16 v25, 0x0

    .line 607
    .line 608
    :goto_10
    iget v0, v14, LA4/c$a;->g:I

    .line 609
    .line 610
    if-eq v0, v5, :cond_1d

    .line 611
    .line 612
    aget-object v0, v6, v0

    .line 613
    .line 614
    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 615
    .line 616
    .line 617
    move-result-object v0

    .line 618
    invoke-static {v0}, LA4/c;->b(Ljava/lang/String;)Z

    .line 619
    .line 620
    .line 621
    move-result v0

    .line 622
    if-eqz v0, :cond_1d

    .line 623
    .line 624
    move/from16 v26, v9

    .line 625
    .line 626
    goto :goto_11

    .line 627
    :cond_1d
    const/16 v26, 0x0

    .line 628
    .line 629
    :goto_11
    iget v0, v14, LA4/c$a;->h:I

    .line 630
    .line 631
    if-eq v0, v5, :cond_1e

    .line 632
    .line 633
    aget-object v0, v6, v0

    .line 634
    .line 635
    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 636
    .line 637
    .line 638
    move-result-object v0

    .line 639
    invoke-static {v0}, LA4/c;->b(Ljava/lang/String;)Z

    .line 640
    .line 641
    .line 642
    move-result v0

    .line 643
    if-eqz v0, :cond_1e

    .line 644
    .line 645
    move/from16 v27, v9

    .line 646
    .line 647
    goto :goto_12

    .line 648
    :cond_1e
    const/16 v27, 0x0

    .line 649
    .line 650
    :goto_12
    iget v0, v14, LA4/c$a;->i:I

    .line 651
    .line 652
    if-eq v0, v5, :cond_1f

    .line 653
    .line 654
    aget-object v0, v6, v0

    .line 655
    .line 656
    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 657
    .line 658
    .line 659
    move-result-object v0

    .line 660
    invoke-static {v0}, LA4/c;->b(Ljava/lang/String;)Z

    .line 661
    .line 662
    .line 663
    move-result v0

    .line 664
    if-eqz v0, :cond_1f

    .line 665
    .line 666
    move/from16 v28, v9

    .line 667
    .line 668
    goto :goto_13

    .line 669
    :cond_1f
    const/16 v28, 0x0

    .line 670
    .line 671
    :goto_13
    iget v0, v14, LA4/c$a;->j:I

    .line 672
    .line 673
    if-eq v0, v5, :cond_21

    .line 674
    .line 675
    aget-object v0, v6, v0

    .line 676
    .line 677
    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 678
    .line 679
    .line 680
    move-result-object v0
    :try_end_3
    .catch Ljava/lang/RuntimeException; {:try_start_3 .. :try_end_3} :catch_1

    .line 681
    :try_start_4
    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 682
    .line 683
    .line 684
    move-result-object v4

    .line 685
    invoke-static {v4}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 686
    .line 687
    .line 688
    move-result v4
    :try_end_4
    .catch Ljava/lang/NumberFormatException; {:try_start_4 .. :try_end_4} :catch_3
    .catch Ljava/lang/RuntimeException; {:try_start_4 .. :try_end_4} :catch_1

    .line 689
    if-eq v4, v9, :cond_20

    .line 690
    .line 691
    if-eq v4, v3, :cond_20

    .line 692
    .line 693
    :catch_3
    :try_start_5
    new-instance v4, Ljava/lang/StringBuilder;

    .line 694
    .line 695
    const-string v6, "Ignoring unknown BorderStyle: "

    .line 696
    .line 697
    invoke-direct {v4, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 698
    .line 699
    .line 700
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 701
    .line 702
    .line 703
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 704
    .line 705
    .line 706
    move-result-object v0

    .line 707
    invoke-static {v0}, LC3/x;->g(Ljava/lang/String;)V

    .line 708
    .line 709
    .line 710
    move v4, v5

    .line 711
    :cond_20
    move/from16 v29, v4

    .line 712
    .line 713
    goto :goto_14

    .line 714
    :cond_21
    move/from16 v29, v5

    .line 715
    .line 716
    :goto_14
    invoke-direct/range {v19 .. v29}, LA4/c;-><init>(Ljava/lang/String;ILjava/lang/Integer;Ljava/lang/Integer;FZZZZI)V
    :try_end_5
    .catch Ljava/lang/RuntimeException; {:try_start_5 .. :try_end_5} :catch_1

    .line 717
    .line 718
    .line 719
    move-object/from16 v0, v19

    .line 720
    .line 721
    goto :goto_16

    .line 722
    :goto_15
    new-instance v4, Ljava/lang/StringBuilder;

    .line 723
    .line 724
    const-string v6, "Skipping malformed \'Style:\' line: \'"

    .line 725
    .line 726
    invoke-direct {v4, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 727
    .line 728
    .line 729
    invoke-virtual {v4, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 730
    .line 731
    .line 732
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 733
    .line 734
    .line 735
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 736
    .line 737
    .line 738
    move-result-object v2

    .line 739
    invoke-static {v2, v0}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 740
    .line 741
    .line 742
    goto/16 :goto_a

    .line 743
    .line 744
    :goto_16
    if-eqz v0, :cond_22

    .line 745
    .line 746
    iget-object v2, v0, LA4/c;->a:Ljava/lang/String;

    .line 747
    .line 748
    invoke-interface {v10, v2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 749
    .line 750
    .line 751
    :cond_22
    :goto_17
    const/4 v2, 0x6

    .line 752
    const/4 v4, 0x7

    .line 753
    const/4 v6, 0x2

    .line 754
    const/4 v7, 0x0

    .line 755
    const/16 v8, 0x8

    .line 756
    .line 757
    goto/16 :goto_3

    .line 758
    .line 759
    :cond_23
    iput-object v10, v1, LA4/b;->d:Ljava/util/LinkedHashMap;

    .line 760
    .line 761
    :cond_24
    :goto_18
    const/4 v2, 0x6

    .line 762
    const/4 v4, 0x7

    .line 763
    const/4 v6, 0x2

    .line 764
    const/4 v7, 0x0

    .line 765
    const/16 v8, 0x8

    .line 766
    .line 767
    goto/16 :goto_0

    .line 768
    .line 769
    :cond_25
    const-string v2, "[V4 Styles]"

    .line 770
    .line 771
    invoke-virtual {v2, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 772
    .line 773
    .line 774
    move-result v2

    .line 775
    if-eqz v2, :cond_26

    .line 776
    .line 777
    const-string v0, "[V4 Styles] are not supported"

    .line 778
    .line 779
    invoke-static {v0}, LC3/x;->f(Ljava/lang/String;)V

    .line 780
    .line 781
    .line 782
    goto :goto_18

    .line 783
    :cond_26
    const-string v2, "[Events]"

    .line 784
    .line 785
    invoke-virtual {v2, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 786
    .line 787
    .line 788
    move-result v0

    .line 789
    if-eqz v0, :cond_24

    .line 790
    .line 791
    :cond_27
    return-void

    .line 792
    nop

    .line 793
    :sswitch_data_0
    .sparse-switch
        -0x4642c5d0 -> :sswitch_9
        -0x3d363934 -> :sswitch_8
        -0xb7325a4 -> :sswitch_7
        -0x43a3db2 -> :sswitch_6
        0x2e3a85 -> :sswitch_5
        0x337a8b -> :sswitch_4
        0x15d92cd0 -> :sswitch_3
        0x2dbc6505 -> :sswitch_2
        0x695fa1e3 -> :sswitch_1
        0x76840c8e -> :sswitch_0
    .end sparse-switch

    .line 794
    .line 795
    .line 796
    .line 797
    .line 798
    .line 799
    .line 800
    .line 801
    .line 802
    .line 803
    .line 804
    .line 805
    .line 806
    .line 807
    .line 808
    .line 809
    .line 810
    .line 811
    .line 812
    .line 813
    .line 814
    .line 815
    .line 816
    .line 817
    .line 818
    .line 819
    .line 820
    .line 821
    .line 822
    .line 823
    .line 824
    .line 825
    .line 826
    .line 827
    .line 828
    .line 829
    .line 830
    .line 831
    .line 832
    .line 833
    .line 834
    .line 835
    :pswitch_data_0
    .packed-switch 0x0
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
