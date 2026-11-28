.class public final Ljk/u$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ljk/u;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public a:Ljava/lang/String;

.field public b:Ljava/lang/String;

.field public c:Ljava/lang/String;

.field public d:Ljava/lang/String;

.field public e:I

.field public final f:Ljava/util/ArrayList;

.field public g:Ljava/util/ArrayList;

.field public h:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, ""

    .line 5
    .line 6
    iput-object v0, p0, Ljk/u$a;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object v0, p0, Ljk/u$a;->c:Ljava/lang/String;

    .line 9
    .line 10
    const/4 v1, -0x1

    .line 11
    iput v1, p0, Ljk/u$a;->e:I

    .line 12
    .line 13
    new-instance v1, Ljava/util/ArrayList;

    .line 14
    .line 15
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 16
    .line 17
    .line 18
    iput-object v1, p0, Ljk/u$a;->f:Ljava/util/ArrayList;

    .line 19
    .line 20
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;Ljava/lang/String;)V
    .locals 4

    .line 1
    const-string v0, "name"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ljk/u$a;->g:Ljava/util/ArrayList;

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    new-instance v0, Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, Ljk/u$a;->g:Ljava/util/ArrayList;

    .line 16
    .line 17
    :cond_0
    iget-object v0, p0, Ljk/u$a;->g:Ljava/util/ArrayList;

    .line 18
    .line 19
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    const/4 v1, 0x0

    .line 23
    const-string v2, " !\"#$&\'(),/:;<=>?@[]\\^`{|}~"

    .line 24
    .line 25
    const/16 v3, 0xdb

    .line 26
    .line 27
    invoke-static {v1, v1, v3, p1, v2}, Ljk/u$b;->a(IIILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    iget-object p0, p0, Ljk/u$a;->g:Ljava/util/ArrayList;

    .line 35
    .line 36
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    if-eqz p2, :cond_1

    .line 40
    .line 41
    invoke-static {v1, v1, v3, p2, v2}, Ljk/u$b;->a(IIILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    goto :goto_0

    .line 46
    :cond_1
    const/4 p1, 0x0

    .line 47
    :goto_0
    invoke-interface {p0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    return-void
.end method

.method public final b()Ljk/u;
    .locals 13

    .line 1
    iget-object v1, p0, Ljk/u$a;->a:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v1, :cond_6

    .line 4
    .line 5
    iget-object v0, p0, Ljk/u$a;->b:Ljava/lang/String;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x7

    .line 9
    invoke-static {v2, v2, v0, v3}, Ljk/u$b;->c(IILjava/lang/String;I)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget-object v4, p0, Ljk/u$a;->c:Ljava/lang/String;

    .line 14
    .line 15
    invoke-static {v2, v2, v4, v3}, Ljk/u$b;->c(IILjava/lang/String;I)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v4

    .line 19
    move v5, v3

    .line 20
    move-object v3, v4

    .line 21
    iget-object v4, p0, Ljk/u$a;->d:Ljava/lang/String;

    .line 22
    .line 23
    if-eqz v4, :cond_5

    .line 24
    .line 25
    move v6, v5

    .line 26
    invoke-virtual {p0}, Ljk/u$a;->c()I

    .line 27
    .line 28
    .line 29
    move-result v5

    .line 30
    iget-object v7, p0, Ljk/u$a;->f:Ljava/util/ArrayList;

    .line 31
    .line 32
    move v8, v6

    .line 33
    new-instance v6, Ljava/util/ArrayList;

    .line 34
    .line 35
    const/16 v9, 0xa

    .line 36
    .line 37
    invoke-static {v7, v9}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 38
    .line 39
    .line 40
    move-result v10

    .line 41
    invoke-direct {v6, v10}, Ljava/util/ArrayList;-><init>(I)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v7}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 45
    .line 46
    .line 47
    move-result-object v7

    .line 48
    :goto_0
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 49
    .line 50
    .line 51
    move-result v10

    .line 52
    if-eqz v10, :cond_0

    .line 53
    .line 54
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v10

    .line 58
    check-cast v10, Ljava/lang/String;

    .line 59
    .line 60
    invoke-static {v2, v2, v10, v8}, Ljk/u$b;->c(IILjava/lang/String;I)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v10

    .line 64
    invoke-virtual {v6, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_0
    iget-object v7, p0, Ljk/u$a;->g:Ljava/util/ArrayList;

    .line 69
    .line 70
    const/4 v10, 0x0

    .line 71
    if-eqz v7, :cond_3

    .line 72
    .line 73
    new-instance v11, Ljava/util/ArrayList;

    .line 74
    .line 75
    invoke-static {v7, v9}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 76
    .line 77
    .line 78
    move-result v9

    .line 79
    invoke-direct {v11, v9}, Ljava/util/ArrayList;-><init>(I)V

    .line 80
    .line 81
    .line 82
    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 83
    .line 84
    .line 85
    move-result-object v7

    .line 86
    :goto_1
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 87
    .line 88
    .line 89
    move-result v9

    .line 90
    if-eqz v9, :cond_2

    .line 91
    .line 92
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v9

    .line 96
    check-cast v9, Ljava/lang/String;

    .line 97
    .line 98
    if-eqz v9, :cond_1

    .line 99
    .line 100
    const/4 v12, 0x3

    .line 101
    invoke-static {v2, v2, v9, v12}, Ljk/u$b;->c(IILjava/lang/String;I)Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v9

    .line 105
    goto :goto_2

    .line 106
    :cond_1
    move-object v9, v10

    .line 107
    :goto_2
    invoke-virtual {v11, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    goto :goto_1

    .line 111
    :cond_2
    move-object v7, v11

    .line 112
    goto :goto_3

    .line 113
    :cond_3
    move-object v7, v10

    .line 114
    :goto_3
    iget-object v9, p0, Ljk/u$a;->h:Ljava/lang/String;

    .line 115
    .line 116
    if-eqz v9, :cond_4

    .line 117
    .line 118
    invoke-static {v2, v2, v9, v8}, Ljk/u$b;->c(IILjava/lang/String;I)Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v10

    .line 122
    :cond_4
    move-object v8, v10

    .line 123
    invoke-virtual {p0}, Ljk/u$a;->toString()Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v9

    .line 127
    move-object v2, v0

    .line 128
    new-instance v0, Ljk/u;

    .line 129
    .line 130
    invoke-direct/range {v0 .. v9}, Ljk/u;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/util/ArrayList;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    return-object v0

    .line 134
    :cond_5
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 135
    .line 136
    const-string v0, "host == null"

    .line 137
    .line 138
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    throw p0

    .line 142
    :cond_6
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 143
    .line 144
    const-string v0, "scheme == null"

    .line 145
    .line 146
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 147
    .line 148
    .line 149
    throw p0
.end method

.method public final c()I
    .locals 2

    .line 1
    iget v0, p0, Ljk/u$a;->e:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-eq v0, v1, :cond_0

    .line 5
    .line 6
    return v0

    .line 7
    :cond_0
    iget-object p0, p0, Ljk/u$a;->a:Ljava/lang/String;

    .line 8
    .line 9
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    const-string v0, "http"

    .line 13
    .line 14
    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    const/16 v1, 0x50

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    const-string v0, "https"

    .line 24
    .line 25
    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    if-eqz p0, :cond_2

    .line 30
    .line 31
    const/16 v1, 0x1bb

    .line 32
    .line 33
    :cond_2
    :goto_0
    return v1
.end method

.method public final d(Ljk/u;Ljava/lang/String;)V
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    const/4 v4, 0x1

    .line 8
    const-string v5, "input"

    .line 9
    .line 10
    invoke-static {v2, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    sget-object v5, Lkk/b;->a:[B

    .line 14
    .line 15
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 16
    .line 17
    .line 18
    move-result v5

    .line 19
    const/4 v6, 0x0

    .line 20
    invoke-static {v6, v5, v2}, Lkk/b;->n(IILjava/lang/String;)I

    .line 21
    .line 22
    .line 23
    move-result v5

    .line 24
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 25
    .line 26
    .line 27
    move-result v7

    .line 28
    invoke-static {v5, v7, v2}, Lkk/b;->o(IILjava/lang/String;)I

    .line 29
    .line 30
    .line 31
    move-result v7

    .line 32
    sub-int v8, v7, v5

    .line 33
    .line 34
    const/4 v9, -0x1

    .line 35
    const/16 v10, 0x5b

    .line 36
    .line 37
    const/4 v11, 0x2

    .line 38
    const/16 v12, 0x3a

    .line 39
    .line 40
    if-ge v8, v11, :cond_0

    .line 41
    .line 42
    goto :goto_2

    .line 43
    :cond_0
    invoke-virtual {v2, v5}, Ljava/lang/String;->charAt(I)C

    .line 44
    .line 45
    .line 46
    move-result v8

    .line 47
    const/16 v13, 0x61

    .line 48
    .line 49
    invoke-static {v8, v13}, Lkotlin/jvm/internal/l;->h(II)I

    .line 50
    .line 51
    .line 52
    move-result v14

    .line 53
    const/16 v15, 0x41

    .line 54
    .line 55
    if-ltz v14, :cond_1

    .line 56
    .line 57
    const/16 v14, 0x7a

    .line 58
    .line 59
    invoke-static {v8, v14}, Lkotlin/jvm/internal/l;->h(II)I

    .line 60
    .line 61
    .line 62
    move-result v14

    .line 63
    if-lez v14, :cond_2

    .line 64
    .line 65
    :cond_1
    invoke-static {v8, v15}, Lkotlin/jvm/internal/l;->h(II)I

    .line 66
    .line 67
    .line 68
    move-result v14

    .line 69
    if-ltz v14, :cond_9

    .line 70
    .line 71
    const/16 v14, 0x5a

    .line 72
    .line 73
    invoke-static {v8, v14}, Lkotlin/jvm/internal/l;->h(II)I

    .line 74
    .line 75
    .line 76
    move-result v8

    .line 77
    if-lez v8, :cond_2

    .line 78
    .line 79
    goto :goto_2

    .line 80
    :cond_2
    add-int/lit8 v8, v5, 0x1

    .line 81
    .line 82
    :goto_0
    if-ge v8, v7, :cond_9

    .line 83
    .line 84
    invoke-virtual {v2, v8}, Ljava/lang/String;->charAt(I)C

    .line 85
    .line 86
    .line 87
    move-result v14

    .line 88
    if-gt v13, v14, :cond_3

    .line 89
    .line 90
    const/16 v13, 0x7b

    .line 91
    .line 92
    if-ge v14, v13, :cond_3

    .line 93
    .line 94
    goto :goto_1

    .line 95
    :cond_3
    if-gt v15, v14, :cond_4

    .line 96
    .line 97
    if-ge v14, v10, :cond_4

    .line 98
    .line 99
    goto :goto_1

    .line 100
    :cond_4
    const/16 v13, 0x30

    .line 101
    .line 102
    if-gt v13, v14, :cond_5

    .line 103
    .line 104
    if-ge v14, v12, :cond_5

    .line 105
    .line 106
    goto :goto_1

    .line 107
    :cond_5
    const/16 v13, 0x2b

    .line 108
    .line 109
    if-ne v14, v13, :cond_6

    .line 110
    .line 111
    goto :goto_1

    .line 112
    :cond_6
    const/16 v13, 0x2d

    .line 113
    .line 114
    if-ne v14, v13, :cond_7

    .line 115
    .line 116
    goto :goto_1

    .line 117
    :cond_7
    const/16 v13, 0x2e

    .line 118
    .line 119
    if-ne v14, v13, :cond_8

    .line 120
    .line 121
    :goto_1
    add-int/2addr v8, v4

    .line 122
    const/16 v13, 0x61

    .line 123
    .line 124
    goto :goto_0

    .line 125
    :cond_8
    if-ne v14, v12, :cond_9

    .line 126
    .line 127
    goto :goto_3

    .line 128
    :cond_9
    :goto_2
    move v8, v9

    .line 129
    :goto_3
    const-string v13, "http"

    .line 130
    .line 131
    const-string v14, "https"

    .line 132
    .line 133
    const-string v15, "this as java.lang.String\u2026ing(startIndex, endIndex)"

    .line 134
    .line 135
    if-eq v8, v9, :cond_c

    .line 136
    .line 137
    const/16 v16, 0x6

    .line 138
    .line 139
    const-string v3, "https:"

    .line 140
    .line 141
    invoke-static {v2, v3, v5, v4}, LGj/w;->D(Ljava/lang/String;Ljava/lang/String;IZ)Z

    .line 142
    .line 143
    .line 144
    move-result v3

    .line 145
    if-eqz v3, :cond_a

    .line 146
    .line 147
    iput-object v14, v0, Ljk/u$a;->a:Ljava/lang/String;

    .line 148
    .line 149
    add-int/lit8 v5, v5, 0x6

    .line 150
    .line 151
    goto :goto_4

    .line 152
    :cond_a
    const-string v3, "http:"

    .line 153
    .line 154
    invoke-static {v2, v3, v5, v4}, LGj/w;->D(Ljava/lang/String;Ljava/lang/String;IZ)Z

    .line 155
    .line 156
    .line 157
    move-result v3

    .line 158
    if-eqz v3, :cond_b

    .line 159
    .line 160
    iput-object v13, v0, Ljk/u$a;->a:Ljava/lang/String;

    .line 161
    .line 162
    add-int/lit8 v5, v5, 0x5

    .line 163
    .line 164
    goto :goto_4

    .line 165
    :cond_b
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 166
    .line 167
    new-instance v1, Ljava/lang/StringBuilder;

    .line 168
    .line 169
    const-string v3, "Expected URL scheme \'http\' or \'https\' but was \'"

    .line 170
    .line 171
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    invoke-virtual {v2, v6, v8}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object v2

    .line 178
    invoke-static {v2, v15}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 179
    .line 180
    .line 181
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 182
    .line 183
    .line 184
    const/16 v2, 0x27

    .line 185
    .line 186
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 187
    .line 188
    .line 189
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object v1

    .line 193
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 194
    .line 195
    .line 196
    throw v0

    .line 197
    :cond_c
    const/16 v16, 0x6

    .line 198
    .line 199
    if-eqz v1, :cond_33

    .line 200
    .line 201
    iget-object v3, v1, Ljk/u;->a:Ljava/lang/String;

    .line 202
    .line 203
    iput-object v3, v0, Ljk/u$a;->a:Ljava/lang/String;

    .line 204
    .line 205
    :goto_4
    move/from16 v17, v4

    .line 206
    .line 207
    move v3, v5

    .line 208
    move v8, v6

    .line 209
    :goto_5
    const/16 v4, 0x2f

    .line 210
    .line 211
    const/16 v10, 0x5c

    .line 212
    .line 213
    if-ge v3, v7, :cond_e

    .line 214
    .line 215
    invoke-virtual {v2, v3}, Ljava/lang/String;->charAt(I)C

    .line 216
    .line 217
    .line 218
    move-result v12

    .line 219
    if-eq v12, v10, :cond_d

    .line 220
    .line 221
    if-ne v12, v4, :cond_e

    .line 222
    .line 223
    :cond_d
    add-int/lit8 v8, v8, 0x1

    .line 224
    .line 225
    add-int/lit8 v3, v3, 0x1

    .line 226
    .line 227
    const/16 v10, 0x5b

    .line 228
    .line 229
    const/16 v12, 0x3a

    .line 230
    .line 231
    goto :goto_5

    .line 232
    :cond_e
    iget-object v3, v0, Ljk/u$a;->f:Ljava/util/ArrayList;

    .line 233
    .line 234
    const-string v12, " \"\'<>#"

    .line 235
    .line 236
    const-string v10, ""

    .line 237
    .line 238
    const/16 v4, 0x23

    .line 239
    .line 240
    if-ge v8, v11, :cond_12

    .line 241
    .line 242
    if-eqz v1, :cond_12

    .line 243
    .line 244
    iget-object v11, v0, Ljk/u$a;->a:Ljava/lang/String;

    .line 245
    .line 246
    iget-object v9, v1, Ljk/u;->a:Ljava/lang/String;

    .line 247
    .line 248
    invoke-static {v9, v11}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 249
    .line 250
    .line 251
    move-result v9

    .line 252
    if-nez v9, :cond_f

    .line 253
    .line 254
    goto :goto_7

    .line 255
    :cond_f
    invoke-virtual {v1}, Ljk/u;->e()Ljava/lang/String;

    .line 256
    .line 257
    .line 258
    move-result-object v8

    .line 259
    iput-object v8, v0, Ljk/u$a;->b:Ljava/lang/String;

    .line 260
    .line 261
    invoke-virtual {v1}, Ljk/u;->a()Ljava/lang/String;

    .line 262
    .line 263
    .line 264
    move-result-object v8

    .line 265
    iput-object v8, v0, Ljk/u$a;->c:Ljava/lang/String;

    .line 266
    .line 267
    iget-object v8, v1, Ljk/u;->d:Ljava/lang/String;

    .line 268
    .line 269
    iput-object v8, v0, Ljk/u$a;->d:Ljava/lang/String;

    .line 270
    .line 271
    iget v8, v1, Ljk/u;->e:I

    .line 272
    .line 273
    iput v8, v0, Ljk/u$a;->e:I

    .line 274
    .line 275
    invoke-virtual {v3}, Ljava/util/ArrayList;->clear()V

    .line 276
    .line 277
    .line 278
    invoke-virtual {v1}, Ljk/u;->c()Ljava/util/ArrayList;

    .line 279
    .line 280
    .line 281
    move-result-object v8

    .line 282
    invoke-virtual {v3, v8}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 283
    .line 284
    .line 285
    if-eq v5, v7, :cond_10

    .line 286
    .line 287
    invoke-virtual {v2, v5}, Ljava/lang/String;->charAt(I)C

    .line 288
    .line 289
    .line 290
    move-result v8

    .line 291
    if-ne v8, v4, :cond_23

    .line 292
    .line 293
    :cond_10
    invoke-virtual {v1}, Ljk/u;->d()Ljava/lang/String;

    .line 294
    .line 295
    .line 296
    move-result-object v1

    .line 297
    if-eqz v1, :cond_11

    .line 298
    .line 299
    const/16 v8, 0xd3

    .line 300
    .line 301
    invoke-static {v6, v6, v8, v1, v12}, Ljk/u$b;->a(IIILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 302
    .line 303
    .line 304
    move-result-object v1

    .line 305
    invoke-static {v1}, Ljk/u$b;->d(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 306
    .line 307
    .line 308
    move-result-object v1

    .line 309
    goto :goto_6

    .line 310
    :cond_11
    const/4 v1, 0x0

    .line 311
    :goto_6
    iput-object v1, v0, Ljk/u$a;->g:Ljava/util/ArrayList;

    .line 312
    .line 313
    goto/16 :goto_14

    .line 314
    .line 315
    :cond_12
    :goto_7
    add-int/2addr v5, v8

    .line 316
    move v1, v6

    .line 317
    move v8, v1

    .line 318
    :goto_8
    const-string v9, "@/\\?#"

    .line 319
    .line 320
    invoke-static {v5, v7, v2, v9}, Lkk/b;->f(IILjava/lang/String;Ljava/lang/String;)I

    .line 321
    .line 322
    .line 323
    move-result v9

    .line 324
    if-eq v9, v7, :cond_13

    .line 325
    .line 326
    invoke-virtual {v2, v9}, Ljava/lang/String;->charAt(I)C

    .line 327
    .line 328
    .line 329
    move-result v11

    .line 330
    :goto_9
    const/4 v6, -0x1

    .line 331
    goto :goto_a

    .line 332
    :cond_13
    const/4 v11, -0x1

    .line 333
    goto :goto_9

    .line 334
    :goto_a
    if-eq v11, v6, :cond_18

    .line 335
    .line 336
    if-eq v11, v4, :cond_18

    .line 337
    .line 338
    const/16 v6, 0x2f

    .line 339
    .line 340
    if-eq v11, v6, :cond_18

    .line 341
    .line 342
    const/16 v6, 0x5c

    .line 343
    .line 344
    if-eq v11, v6, :cond_18

    .line 345
    .line 346
    const/16 v6, 0x3f

    .line 347
    .line 348
    if-eq v11, v6, :cond_18

    .line 349
    .line 350
    const/16 v6, 0x40

    .line 351
    .line 352
    if-eq v11, v6, :cond_14

    .line 353
    .line 354
    :goto_b
    const/4 v6, 0x0

    .line 355
    goto :goto_8

    .line 356
    :cond_14
    const-string v6, " \"\':;<=>@[]^`{}|/\\?#"

    .line 357
    .line 358
    const-string v11, "%40"

    .line 359
    .line 360
    if-nez v1, :cond_17

    .line 361
    .line 362
    move/from16 p1, v1

    .line 363
    .line 364
    const/16 v4, 0x3a

    .line 365
    .line 366
    invoke-static {v2, v4, v5, v9}, Lkk/b;->g(Ljava/lang/String;CII)I

    .line 367
    .line 368
    .line 369
    move-result v1

    .line 370
    const/16 v4, 0xf0

    .line 371
    .line 372
    invoke-static {v5, v1, v4, v2, v6}, Ljk/u$b;->a(IIILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 373
    .line 374
    .line 375
    move-result-object v5

    .line 376
    if-eqz v8, :cond_15

    .line 377
    .line 378
    new-instance v8, Ljava/lang/StringBuilder;

    .line 379
    .line 380
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 381
    .line 382
    .line 383
    iget-object v4, v0, Ljk/u$a;->b:Ljava/lang/String;

    .line 384
    .line 385
    invoke-static {v8, v4, v11, v5}, LF9/k;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 386
    .line 387
    .line 388
    move-result-object v5

    .line 389
    :cond_15
    iput-object v5, v0, Ljk/u$a;->b:Ljava/lang/String;

    .line 390
    .line 391
    if-eq v1, v9, :cond_16

    .line 392
    .line 393
    add-int/lit8 v1, v1, 0x1

    .line 394
    .line 395
    const/16 v4, 0xf0

    .line 396
    .line 397
    invoke-static {v1, v9, v4, v2, v6}, Ljk/u$b;->a(IIILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 398
    .line 399
    .line 400
    move-result-object v1

    .line 401
    iput-object v1, v0, Ljk/u$a;->c:Ljava/lang/String;

    .line 402
    .line 403
    move/from16 v1, v17

    .line 404
    .line 405
    goto :goto_c

    .line 406
    :cond_16
    const/16 v4, 0xf0

    .line 407
    .line 408
    move/from16 v1, p1

    .line 409
    .line 410
    :goto_c
    move/from16 v8, v17

    .line 411
    .line 412
    goto :goto_d

    .line 413
    :cond_17
    move/from16 p1, v1

    .line 414
    .line 415
    const/16 v4, 0xf0

    .line 416
    .line 417
    new-instance v1, Ljava/lang/StringBuilder;

    .line 418
    .line 419
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 420
    .line 421
    .line 422
    iget-object v4, v0, Ljk/u$a;->c:Ljava/lang/String;

    .line 423
    .line 424
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 425
    .line 426
    .line 427
    invoke-virtual {v1, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 428
    .line 429
    .line 430
    const/16 v4, 0xf0

    .line 431
    .line 432
    invoke-static {v5, v9, v4, v2, v6}, Ljk/u$b;->a(IIILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 433
    .line 434
    .line 435
    move-result-object v5

    .line 436
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 437
    .line 438
    .line 439
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 440
    .line 441
    .line 442
    move-result-object v1

    .line 443
    iput-object v1, v0, Ljk/u$a;->c:Ljava/lang/String;

    .line 444
    .line 445
    move/from16 v1, p1

    .line 446
    .line 447
    :goto_d
    add-int/lit8 v5, v9, 0x1

    .line 448
    .line 449
    const/16 v4, 0x23

    .line 450
    .line 451
    goto :goto_b

    .line 452
    :cond_18
    move v1, v5

    .line 453
    :goto_e
    if-ge v1, v9, :cond_1d

    .line 454
    .line 455
    invoke-virtual {v2, v1}, Ljava/lang/String;->charAt(I)C

    .line 456
    .line 457
    .line 458
    move-result v4

    .line 459
    const/16 v6, 0x5b

    .line 460
    .line 461
    if-ne v4, v6, :cond_1b

    .line 462
    .line 463
    :cond_19
    add-int/lit8 v1, v1, 0x1

    .line 464
    .line 465
    if-ge v1, v9, :cond_1a

    .line 466
    .line 467
    invoke-virtual {v2, v1}, Ljava/lang/String;->charAt(I)C

    .line 468
    .line 469
    .line 470
    move-result v4

    .line 471
    const/16 v8, 0x5d

    .line 472
    .line 473
    if-ne v4, v8, :cond_19

    .line 474
    .line 475
    :cond_1a
    const/16 v8, 0x3a

    .line 476
    .line 477
    goto :goto_f

    .line 478
    :cond_1b
    const/16 v8, 0x3a

    .line 479
    .line 480
    if-ne v4, v8, :cond_1c

    .line 481
    .line 482
    goto :goto_10

    .line 483
    :cond_1c
    :goto_f
    add-int/lit8 v1, v1, 0x1

    .line 484
    .line 485
    goto :goto_e

    .line 486
    :cond_1d
    move v1, v9

    .line 487
    :goto_10
    add-int/lit8 v4, v1, 0x1

    .line 488
    .line 489
    const/4 v6, 0x4

    .line 490
    const/16 v8, 0x22

    .line 491
    .line 492
    if-ge v4, v9, :cond_20

    .line 493
    .line 494
    invoke-static {v5, v1, v2, v6}, Ljk/u$b;->c(IILjava/lang/String;I)Ljava/lang/String;

    .line 495
    .line 496
    .line 497
    move-result-object v6

    .line 498
    invoke-static {v6}, LBh/b;->k(Ljava/lang/String;)Ljava/lang/String;

    .line 499
    .line 500
    .line 501
    move-result-object v6

    .line 502
    iput-object v6, v0, Ljk/u$a;->d:Ljava/lang/String;

    .line 503
    .line 504
    const/16 v6, 0xf8

    .line 505
    .line 506
    :try_start_0
    invoke-static {v4, v9, v6, v2, v10}, Ljk/u$b;->a(IIILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 507
    .line 508
    .line 509
    move-result-object v6

    .line 510
    invoke-static {v6}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 511
    .line 512
    .line 513
    move-result v6
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 514
    move/from16 v11, v17

    .line 515
    .line 516
    if-gt v11, v6, :cond_1e

    .line 517
    .line 518
    const/high16 v11, 0x10000

    .line 519
    .line 520
    if-ge v6, v11, :cond_1e

    .line 521
    .line 522
    goto :goto_11

    .line 523
    :catch_0
    :cond_1e
    const/4 v6, -0x1

    .line 524
    :goto_11
    iput v6, v0, Ljk/u$a;->e:I

    .line 525
    .line 526
    const/4 v11, -0x1

    .line 527
    if-eq v6, v11, :cond_1f

    .line 528
    .line 529
    goto :goto_13

    .line 530
    :cond_1f
    new-instance v0, Ljava/lang/StringBuilder;

    .line 531
    .line 532
    const-string v1, "Invalid URL port: \""

    .line 533
    .line 534
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 535
    .line 536
    .line 537
    invoke-virtual {v2, v4, v9}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 538
    .line 539
    .line 540
    move-result-object v1

    .line 541
    invoke-static {v1, v15}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 542
    .line 543
    .line 544
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 545
    .line 546
    .line 547
    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 548
    .line 549
    .line 550
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 551
    .line 552
    .line 553
    move-result-object v0

    .line 554
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 555
    .line 556
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 557
    .line 558
    .line 559
    move-result-object v0

    .line 560
    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 561
    .line 562
    .line 563
    throw v1

    .line 564
    :cond_20
    const/4 v11, -0x1

    .line 565
    invoke-static {v5, v1, v2, v6}, Ljk/u$b;->c(IILjava/lang/String;I)Ljava/lang/String;

    .line 566
    .line 567
    .line 568
    move-result-object v4

    .line 569
    invoke-static {v4}, LBh/b;->k(Ljava/lang/String;)Ljava/lang/String;

    .line 570
    .line 571
    .line 572
    move-result-object v4

    .line 573
    iput-object v4, v0, Ljk/u$a;->d:Ljava/lang/String;

    .line 574
    .line 575
    iget-object v4, v0, Ljk/u$a;->a:Ljava/lang/String;

    .line 576
    .line 577
    invoke-static {v4}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 578
    .line 579
    .line 580
    invoke-virtual {v4, v13}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 581
    .line 582
    .line 583
    move-result v6

    .line 584
    if-eqz v6, :cond_21

    .line 585
    .line 586
    const/16 v4, 0x50

    .line 587
    .line 588
    goto :goto_12

    .line 589
    :cond_21
    invoke-virtual {v4, v14}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 590
    .line 591
    .line 592
    move-result v4

    .line 593
    if-eqz v4, :cond_22

    .line 594
    .line 595
    const/16 v4, 0x1bb

    .line 596
    .line 597
    goto :goto_12

    .line 598
    :cond_22
    move v4, v11

    .line 599
    :goto_12
    iput v4, v0, Ljk/u$a;->e:I

    .line 600
    .line 601
    :goto_13
    iget-object v4, v0, Ljk/u$a;->d:Ljava/lang/String;

    .line 602
    .line 603
    if-eqz v4, :cond_32

    .line 604
    .line 605
    move v5, v9

    .line 606
    :cond_23
    :goto_14
    const-string v1, "?#"

    .line 607
    .line 608
    invoke-static {v5, v7, v2, v1}, Lkk/b;->f(IILjava/lang/String;Ljava/lang/String;)I

    .line 609
    .line 610
    .line 611
    move-result v1

    .line 612
    if-ne v5, v1, :cond_25

    .line 613
    .line 614
    :cond_24
    const/16 v17, 0x1

    .line 615
    .line 616
    goto/16 :goto_1c

    .line 617
    .line 618
    :cond_25
    invoke-virtual {v2, v5}, Ljava/lang/String;->charAt(I)C

    .line 619
    .line 620
    .line 621
    move-result v4

    .line 622
    const/16 v6, 0x2f

    .line 623
    .line 624
    if-eq v4, v6, :cond_26

    .line 625
    .line 626
    const/16 v6, 0x5c

    .line 627
    .line 628
    if-ne v4, v6, :cond_27

    .line 629
    .line 630
    :cond_26
    const/16 v17, 0x1

    .line 631
    .line 632
    goto :goto_15

    .line 633
    :cond_27
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 634
    .line 635
    .line 636
    move-result v4

    .line 637
    const/16 v17, 0x1

    .line 638
    .line 639
    add-int/lit8 v4, v4, -0x1

    .line 640
    .line 641
    invoke-virtual {v3, v4, v10}, Ljava/util/ArrayList;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 642
    .line 643
    .line 644
    goto :goto_16

    .line 645
    :goto_15
    invoke-virtual {v3}, Ljava/util/ArrayList;->clear()V

    .line 646
    .line 647
    .line 648
    invoke-virtual {v3, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 649
    .line 650
    .line 651
    add-int/lit8 v5, v5, 0x1

    .line 652
    .line 653
    :goto_16
    if-ge v5, v1, :cond_24

    .line 654
    .line 655
    const-string v4, "/\\"

    .line 656
    .line 657
    invoke-static {v5, v1, v2, v4}, Lkk/b;->f(IILjava/lang/String;Ljava/lang/String;)I

    .line 658
    .line 659
    .line 660
    move-result v4

    .line 661
    if-ge v4, v1, :cond_28

    .line 662
    .line 663
    const/4 v6, 0x1

    .line 664
    goto :goto_17

    .line 665
    :cond_28
    const/4 v6, 0x0

    .line 666
    :goto_17
    const-string v8, " \"<>^`{}|/\\?#"

    .line 667
    .line 668
    const/16 v9, 0xf0

    .line 669
    .line 670
    invoke-static {v5, v4, v9, v2, v8}, Ljk/u$b;->a(IIILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 671
    .line 672
    .line 673
    move-result-object v5

    .line 674
    const-string v8, "."

    .line 675
    .line 676
    invoke-virtual {v5, v8}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 677
    .line 678
    .line 679
    move-result v8

    .line 680
    if-nez v8, :cond_2c

    .line 681
    .line 682
    const-string v8, "%2e"

    .line 683
    .line 684
    invoke-virtual {v5, v8}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 685
    .line 686
    .line 687
    move-result v8

    .line 688
    if-eqz v8, :cond_29

    .line 689
    .line 690
    goto :goto_19

    .line 691
    :cond_29
    const-string v8, ".."

    .line 692
    .line 693
    invoke-virtual {v5, v8}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 694
    .line 695
    .line 696
    move-result v8

    .line 697
    if-nez v8, :cond_2d

    .line 698
    .line 699
    const-string v8, "%2e."

    .line 700
    .line 701
    invoke-virtual {v5, v8}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 702
    .line 703
    .line 704
    move-result v8

    .line 705
    if-nez v8, :cond_2d

    .line 706
    .line 707
    const-string v8, ".%2e"

    .line 708
    .line 709
    invoke-virtual {v5, v8}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 710
    .line 711
    .line 712
    move-result v8

    .line 713
    if-nez v8, :cond_2d

    .line 714
    .line 715
    const-string v8, "%2e%2e"

    .line 716
    .line 717
    invoke-virtual {v5, v8}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 718
    .line 719
    .line 720
    move-result v8

    .line 721
    if-eqz v8, :cond_2a

    .line 722
    .line 723
    goto :goto_1a

    .line 724
    :cond_2a
    const/4 v11, 0x1

    .line 725
    invoke-static {v11, v3}, LJ3/c;->b(ILjava/util/ArrayList;)Ljava/lang/Object;

    .line 726
    .line 727
    .line 728
    move-result-object v8

    .line 729
    check-cast v8, Ljava/lang/CharSequence;

    .line 730
    .line 731
    invoke-interface {v8}, Ljava/lang/CharSequence;->length()I

    .line 732
    .line 733
    .line 734
    move-result v8

    .line 735
    if-nez v8, :cond_2b

    .line 736
    .line 737
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 738
    .line 739
    .line 740
    move-result v8

    .line 741
    sub-int/2addr v8, v11

    .line 742
    invoke-virtual {v3, v8, v5}, Ljava/util/ArrayList;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 743
    .line 744
    .line 745
    goto :goto_18

    .line 746
    :cond_2b
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 747
    .line 748
    .line 749
    :goto_18
    if-eqz v6, :cond_2c

    .line 750
    .line 751
    invoke-virtual {v3, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 752
    .line 753
    .line 754
    :cond_2c
    :goto_19
    const/16 v17, 0x1

    .line 755
    .line 756
    goto :goto_1b

    .line 757
    :cond_2d
    :goto_1a
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 758
    .line 759
    .line 760
    move-result v5

    .line 761
    const/16 v17, 0x1

    .line 762
    .line 763
    add-int/lit8 v5, v5, -0x1

    .line 764
    .line 765
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 766
    .line 767
    .line 768
    move-result-object v5

    .line 769
    check-cast v5, Ljava/lang/String;

    .line 770
    .line 771
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 772
    .line 773
    .line 774
    move-result v5

    .line 775
    if-nez v5, :cond_2e

    .line 776
    .line 777
    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    .line 778
    .line 779
    .line 780
    move-result v5

    .line 781
    if-nez v5, :cond_2e

    .line 782
    .line 783
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 784
    .line 785
    .line 786
    move-result v5

    .line 787
    add-int/lit8 v5, v5, -0x1

    .line 788
    .line 789
    invoke-virtual {v3, v5, v10}, Ljava/util/ArrayList;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 790
    .line 791
    .line 792
    goto :goto_1b

    .line 793
    :cond_2e
    invoke-virtual {v3, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 794
    .line 795
    .line 796
    :goto_1b
    if-eqz v6, :cond_2f

    .line 797
    .line 798
    add-int/lit8 v5, v4, 0x1

    .line 799
    .line 800
    goto/16 :goto_16

    .line 801
    .line 802
    :cond_2f
    move v5, v4

    .line 803
    goto/16 :goto_16

    .line 804
    .line 805
    :goto_1c
    if-ge v1, v7, :cond_30

    .line 806
    .line 807
    invoke-virtual {v2, v1}, Ljava/lang/String;->charAt(I)C

    .line 808
    .line 809
    .line 810
    move-result v3

    .line 811
    const/16 v6, 0x3f

    .line 812
    .line 813
    if-ne v3, v6, :cond_30

    .line 814
    .line 815
    const/16 v3, 0x23

    .line 816
    .line 817
    invoke-static {v2, v3, v1, v7}, Lkk/b;->g(Ljava/lang/String;CII)I

    .line 818
    .line 819
    .line 820
    move-result v4

    .line 821
    add-int/lit8 v1, v1, 0x1

    .line 822
    .line 823
    const/16 v3, 0xd0

    .line 824
    .line 825
    invoke-static {v1, v4, v3, v2, v12}, Ljk/u$b;->a(IIILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 826
    .line 827
    .line 828
    move-result-object v1

    .line 829
    invoke-static {v1}, Ljk/u$b;->d(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 830
    .line 831
    .line 832
    move-result-object v1

    .line 833
    iput-object v1, v0, Ljk/u$a;->g:Ljava/util/ArrayList;

    .line 834
    .line 835
    move v1, v4

    .line 836
    :cond_30
    if-ge v1, v7, :cond_31

    .line 837
    .line 838
    invoke-virtual {v2, v1}, Ljava/lang/String;->charAt(I)C

    .line 839
    .line 840
    .line 841
    move-result v3

    .line 842
    const/16 v4, 0x23

    .line 843
    .line 844
    if-ne v3, v4, :cond_31

    .line 845
    .line 846
    const/16 v17, 0x1

    .line 847
    .line 848
    add-int/lit8 v1, v1, 0x1

    .line 849
    .line 850
    const/16 v3, 0xb0

    .line 851
    .line 852
    invoke-static {v1, v7, v3, v2, v10}, Ljk/u$b;->a(IIILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 853
    .line 854
    .line 855
    move-result-object v1

    .line 856
    iput-object v1, v0, Ljk/u$a;->h:Ljava/lang/String;

    .line 857
    .line 858
    :cond_31
    return-void

    .line 859
    :cond_32
    new-instance v0, Ljava/lang/StringBuilder;

    .line 860
    .line 861
    const-string v3, "Invalid URL host: \""

    .line 862
    .line 863
    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 864
    .line 865
    .line 866
    invoke-virtual {v2, v5, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 867
    .line 868
    .line 869
    move-result-object v1

    .line 870
    invoke-static {v1, v15}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 871
    .line 872
    .line 873
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 874
    .line 875
    .line 876
    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 877
    .line 878
    .line 879
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 880
    .line 881
    .line 882
    move-result-object v0

    .line 883
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 884
    .line 885
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 886
    .line 887
    .line 888
    move-result-object v0

    .line 889
    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 890
    .line 891
    .line 892
    throw v1

    .line 893
    :cond_33
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 894
    .line 895
    .line 896
    move-result v0

    .line 897
    move/from16 v1, v16

    .line 898
    .line 899
    if-le v0, v1, :cond_34

    .line 900
    .line 901
    invoke-static {v1, v2}, LGj/B;->q0(ILjava/lang/String;)Ljava/lang/String;

    .line 902
    .line 903
    .line 904
    move-result-object v0

    .line 905
    const-string v1, "..."

    .line 906
    .line 907
    invoke-virtual {v0, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 908
    .line 909
    .line 910
    move-result-object v0

    .line 911
    goto :goto_1d

    .line 912
    :cond_34
    move-object v0, v2

    .line 913
    :goto_1d
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 914
    .line 915
    const-string v2, "Expected URL scheme \'http\' or \'https\' but no scheme was found for "

    .line 916
    .line 917
    invoke-static {v2, v0}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 918
    .line 919
    .line 920
    move-result-object v0

    .line 921
    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 922
    .line 923
    .line 924
    throw v1
.end method

.method public final toString()Ljava/lang/String;
    .locals 6

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Ljk/u$a;->a:Ljava/lang/String;

    .line 7
    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, "://"

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const-string v1, "//"

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    :goto_0
    iget-object v1, p0, Ljk/u$a;->b:Ljava/lang/String;

    .line 25
    .line 26
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    const/16 v2, 0x3a

    .line 31
    .line 32
    if-lez v1, :cond_1

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_1
    iget-object v1, p0, Ljk/u$a;->c:Ljava/lang/String;

    .line 36
    .line 37
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    if-lez v1, :cond_3

    .line 42
    .line 43
    :goto_1
    iget-object v1, p0, Ljk/u$a;->b:Ljava/lang/String;

    .line 44
    .line 45
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    iget-object v1, p0, Ljk/u$a;->c:Ljava/lang/String;

    .line 49
    .line 50
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    if-lez v1, :cond_2

    .line 55
    .line 56
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    iget-object v1, p0, Ljk/u$a;->c:Ljava/lang/String;

    .line 60
    .line 61
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    :cond_2
    const/16 v1, 0x40

    .line 65
    .line 66
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    :cond_3
    iget-object v1, p0, Ljk/u$a;->d:Ljava/lang/String;

    .line 70
    .line 71
    if-eqz v1, :cond_5

    .line 72
    .line 73
    invoke-static {v1, v2}, LGj/A;->G(Ljava/lang/CharSequence;C)Z

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    if-eqz v1, :cond_4

    .line 78
    .line 79
    const/16 v1, 0x5b

    .line 80
    .line 81
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    iget-object v1, p0, Ljk/u$a;->d:Ljava/lang/String;

    .line 85
    .line 86
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    const/16 v1, 0x5d

    .line 90
    .line 91
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    goto :goto_2

    .line 95
    :cond_4
    iget-object v1, p0, Ljk/u$a;->d:Ljava/lang/String;

    .line 96
    .line 97
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    :cond_5
    :goto_2
    iget v1, p0, Ljk/u$a;->e:I

    .line 101
    .line 102
    const/4 v3, -0x1

    .line 103
    if-ne v1, v3, :cond_6

    .line 104
    .line 105
    iget-object v1, p0, Ljk/u$a;->a:Ljava/lang/String;

    .line 106
    .line 107
    if-eqz v1, :cond_a

    .line 108
    .line 109
    :cond_6
    invoke-virtual {p0}, Ljk/u$a;->c()I

    .line 110
    .line 111
    .line 112
    move-result v1

    .line 113
    iget-object v4, p0, Ljk/u$a;->a:Ljava/lang/String;

    .line 114
    .line 115
    if-eqz v4, :cond_9

    .line 116
    .line 117
    const-string v5, "http"

    .line 118
    .line 119
    invoke-virtual {v4, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    move-result v5

    .line 123
    if-eqz v5, :cond_7

    .line 124
    .line 125
    const/16 v3, 0x50

    .line 126
    .line 127
    goto :goto_3

    .line 128
    :cond_7
    const-string v5, "https"

    .line 129
    .line 130
    invoke-virtual {v4, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 131
    .line 132
    .line 133
    move-result v4

    .line 134
    if-eqz v4, :cond_8

    .line 135
    .line 136
    const/16 v3, 0x1bb

    .line 137
    .line 138
    :cond_8
    :goto_3
    if-eq v1, v3, :cond_a

    .line 139
    .line 140
    :cond_9
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 141
    .line 142
    .line 143
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 144
    .line 145
    .line 146
    :cond_a
    iget-object v1, p0, Ljk/u$a;->f:Ljava/util/ArrayList;

    .line 147
    .line 148
    const-string v2, "<this>"

    .line 149
    .line 150
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 151
    .line 152
    .line 153
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 154
    .line 155
    .line 156
    move-result v2

    .line 157
    const/4 v3, 0x0

    .line 158
    :goto_4
    if-ge v3, v2, :cond_b

    .line 159
    .line 160
    const/16 v4, 0x2f

    .line 161
    .line 162
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 163
    .line 164
    .line 165
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object v4

    .line 169
    check-cast v4, Ljava/lang/String;

    .line 170
    .line 171
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 172
    .line 173
    .line 174
    add-int/lit8 v3, v3, 0x1

    .line 175
    .line 176
    goto :goto_4

    .line 177
    :cond_b
    iget-object v1, p0, Ljk/u$a;->g:Ljava/util/ArrayList;

    .line 178
    .line 179
    if-eqz v1, :cond_c

    .line 180
    .line 181
    const/16 v1, 0x3f

    .line 182
    .line 183
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 184
    .line 185
    .line 186
    iget-object v1, p0, Ljk/u$a;->g:Ljava/util/ArrayList;

    .line 187
    .line 188
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 189
    .line 190
    .line 191
    invoke-static {v1, v0}, Ljk/u$b;->e(Ljava/util/ArrayList;Ljava/lang/StringBuilder;)V

    .line 192
    .line 193
    .line 194
    :cond_c
    iget-object v1, p0, Ljk/u$a;->h:Ljava/lang/String;

    .line 195
    .line 196
    if-eqz v1, :cond_d

    .line 197
    .line 198
    const/16 v1, 0x23

    .line 199
    .line 200
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 201
    .line 202
    .line 203
    iget-object p0, p0, Ljk/u$a;->h:Ljava/lang/String;

    .line 204
    .line 205
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 206
    .line 207
    .line 208
    :cond_d
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object p0

    .line 212
    const-string v0, "StringBuilder().apply(builderAction).toString()"

    .line 213
    .line 214
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 215
    .line 216
    .line 217
    return-object p0
.end method
