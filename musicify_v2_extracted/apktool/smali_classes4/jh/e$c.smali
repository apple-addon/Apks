.class public final Ljh/e$c;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ljh/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ljh/e$c$a;
    }
.end annotation


# instance fields
.field public final a:Ljava/util/ArrayList;

.field public final b:Lih/c;

.field public final synthetic c:Ljh/e;


# direct methods
.method public constructor <init>(Ljh/e;Lih/c;Ljh/e$b;)V
    .locals 13

    .line 1
    move-object v6, p2

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, Ljh/e$c;->c:Ljh/e;

    .line 6
    .line 7
    new-instance v0, Ljava/util/ArrayList;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Ljh/e$c;->a:Ljava/util/ArrayList;

    .line 13
    .line 14
    const/4 v7, 0x0

    .line 15
    move-object/from16 v8, p3

    .line 16
    .line 17
    move v0, v7

    .line 18
    move v2, v0

    .line 19
    :goto_0
    const/4 v9, 0x1

    .line 20
    if-eqz v8, :cond_7

    .line 21
    .line 22
    iget v3, v8, Ljh/e$b;->d:I

    .line 23
    .line 24
    add-int v5, v0, v3

    .line 25
    .line 26
    sget-object v0, Lih/b;->BYTE:Lih/b;

    .line 27
    .line 28
    iget v4, v8, Ljh/e$b;->c:I

    .line 29
    .line 30
    iget-object v10, v8, Ljh/e$b;->e:Ljh/e$b;

    .line 31
    .line 32
    move v3, v2

    .line 33
    iget-object v2, v8, Ljh/e$b;->a:Lih/b;

    .line 34
    .line 35
    if-ne v2, v0, :cond_0

    .line 36
    .line 37
    if-nez v10, :cond_0

    .line 38
    .line 39
    if-nez v4, :cond_1

    .line 40
    .line 41
    :cond_0
    if-eqz v10, :cond_2

    .line 42
    .line 43
    iget v0, v10, Ljh/e$b;->c:I

    .line 44
    .line 45
    if-eq v4, v0, :cond_2

    .line 46
    .line 47
    :cond_1
    move v11, v9

    .line 48
    goto :goto_1

    .line 49
    :cond_2
    move v11, v7

    .line 50
    :goto_1
    if-eqz v11, :cond_3

    .line 51
    .line 52
    goto :goto_2

    .line 53
    :cond_3
    move v9, v3

    .line 54
    :goto_2
    if-eqz v10, :cond_5

    .line 55
    .line 56
    iget-object v0, v10, Ljh/e$b;->a:Lih/b;

    .line 57
    .line 58
    if-ne v0, v2, :cond_5

    .line 59
    .line 60
    if-eqz v11, :cond_4

    .line 61
    .line 62
    goto :goto_3

    .line 63
    :cond_4
    move v12, v5

    .line 64
    goto :goto_4

    .line 65
    :cond_5
    :goto_3
    iget-object v12, p0, Ljh/e$c;->a:Ljava/util/ArrayList;

    .line 66
    .line 67
    new-instance v0, Ljh/e$c$a;

    .line 68
    .line 69
    iget v3, v8, Ljh/e$b;->b:I

    .line 70
    .line 71
    move-object v1, p0

    .line 72
    invoke-direct/range {v0 .. v5}, Ljh/e$c$a;-><init>(Ljh/e$c;Lih/b;III)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {v12, v7, v0}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    move v12, v7

    .line 79
    :goto_4
    if-eqz v11, :cond_6

    .line 80
    .line 81
    iget-object v11, p0, Ljh/e$c;->a:Ljava/util/ArrayList;

    .line 82
    .line 83
    new-instance v0, Ljh/e$c$a;

    .line 84
    .line 85
    sget-object v2, Lih/b;->ECI:Lih/b;

    .line 86
    .line 87
    iget v3, v8, Ljh/e$b;->b:I

    .line 88
    .line 89
    iget v4, v8, Ljh/e$b;->c:I

    .line 90
    .line 91
    const/4 v5, 0x0

    .line 92
    move-object v1, p0

    .line 93
    invoke-direct/range {v0 .. v5}, Ljh/e$c$a;-><init>(Ljh/e$c;Lih/b;III)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {v11, v7, v0}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    :cond_6
    move v2, v9

    .line 100
    move-object v8, v10

    .line 101
    move v0, v12

    .line 102
    goto :goto_0

    .line 103
    :cond_7
    move v3, v2

    .line 104
    iget-boolean v0, p1, Ljh/e;->b:Z

    .line 105
    .line 106
    if-eqz v0, :cond_a

    .line 107
    .line 108
    iget-object v0, p0, Ljh/e$c;->a:Ljava/util/ArrayList;

    .line 109
    .line 110
    invoke-virtual {v0, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    check-cast v0, Ljh/e$c$a;

    .line 115
    .line 116
    if-eqz v0, :cond_8

    .line 117
    .line 118
    sget-object v2, Lih/b;->ECI:Lih/b;

    .line 119
    .line 120
    iget-object v0, v0, Ljh/e$c$a;->a:Lih/b;

    .line 121
    .line 122
    if-eq v0, v2, :cond_8

    .line 123
    .line 124
    if-eqz v3, :cond_8

    .line 125
    .line 126
    iget-object v8, p0, Ljh/e$c;->a:Ljava/util/ArrayList;

    .line 127
    .line 128
    new-instance v0, Ljh/e$c$a;

    .line 129
    .line 130
    const/4 v5, 0x0

    .line 131
    const/4 v3, 0x0

    .line 132
    const/4 v4, 0x0

    .line 133
    move-object v1, p0

    .line 134
    invoke-direct/range {v0 .. v5}, Ljh/e$c$a;-><init>(Ljh/e$c;Lih/b;III)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {v8, v7, v0}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 138
    .line 139
    .line 140
    :cond_8
    iget-object v0, p0, Ljh/e$c;->a:Ljava/util/ArrayList;

    .line 141
    .line 142
    invoke-virtual {v0, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    move-result-object v0

    .line 146
    check-cast v0, Ljh/e$c$a;

    .line 147
    .line 148
    iget-object v8, p0, Ljh/e$c;->a:Ljava/util/ArrayList;

    .line 149
    .line 150
    iget-object v0, v0, Ljh/e$c$a;->a:Lih/b;

    .line 151
    .line 152
    sget-object v2, Lih/b;->ECI:Lih/b;

    .line 153
    .line 154
    if-eq v0, v2, :cond_9

    .line 155
    .line 156
    goto :goto_5

    .line 157
    :cond_9
    move v7, v9

    .line 158
    :goto_5
    new-instance v0, Ljh/e$c$a;

    .line 159
    .line 160
    sget-object v2, Lih/b;->FNC1_FIRST_POSITION:Lih/b;

    .line 161
    .line 162
    const/4 v5, 0x0

    .line 163
    const/4 v3, 0x0

    .line 164
    const/4 v4, 0x0

    .line 165
    move-object v1, p0

    .line 166
    invoke-direct/range {v0 .. v5}, Ljh/e$c$a;-><init>(Ljh/e$c;Lih/b;III)V

    .line 167
    .line 168
    .line 169
    invoke-virtual {v8, v7, v0}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 170
    .line 171
    .line 172
    :cond_a
    iget v0, v6, Lih/c;->a:I

    .line 173
    .line 174
    sget-object v2, Ljh/e$a;->a:[I

    .line 175
    .line 176
    const/16 v3, 0x1a

    .line 177
    .line 178
    const/16 v4, 0x9

    .line 179
    .line 180
    if-gt v0, v4, :cond_b

    .line 181
    .line 182
    sget-object v5, Ljh/e$d;->SMALL:Ljh/e$d;

    .line 183
    .line 184
    goto :goto_6

    .line 185
    :cond_b
    if-gt v0, v3, :cond_c

    .line 186
    .line 187
    sget-object v5, Ljh/e$d;->MEDIUM:Ljh/e$d;

    .line 188
    .line 189
    goto :goto_6

    .line 190
    :cond_c
    sget-object v5, Ljh/e$d;->LARGE:Ljh/e$d;

    .line 191
    .line 192
    :goto_6
    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    .line 193
    .line 194
    .line 195
    move-result v5

    .line 196
    aget v2, v2, v5

    .line 197
    .line 198
    if-eq v2, v9, :cond_e

    .line 199
    .line 200
    const/4 v4, 0x2

    .line 201
    if-eq v2, v4, :cond_d

    .line 202
    .line 203
    const/16 v9, 0x1b

    .line 204
    .line 205
    const/16 v3, 0x28

    .line 206
    .line 207
    goto :goto_7

    .line 208
    :cond_d
    const/16 v9, 0xa

    .line 209
    .line 210
    goto :goto_7

    .line 211
    :cond_e
    move v3, v4

    .line 212
    :goto_7
    invoke-virtual {p0, p2}, Ljh/e$c;->a(Lih/c;)I

    .line 213
    .line 214
    .line 215
    move-result v2

    .line 216
    :goto_8
    iget-object v4, p1, Ljh/e;->d:Lih/a;

    .line 217
    .line 218
    if-ge v0, v3, :cond_f

    .line 219
    .line 220
    invoke-static {v0}, Lih/c;->a(I)Lih/c;

    .line 221
    .line 222
    .line 223
    move-result-object v5

    .line 224
    invoke-static {v2, v5, v4}, Ljh/c;->c(ILih/c;Lih/a;)Z

    .line 225
    .line 226
    .line 227
    move-result v5

    .line 228
    if-nez v5, :cond_f

    .line 229
    .line 230
    add-int/lit8 v0, v0, 0x1

    .line 231
    .line 232
    goto :goto_8

    .line 233
    :cond_f
    :goto_9
    if-le v0, v9, :cond_10

    .line 234
    .line 235
    add-int/lit8 v3, v0, -0x1

    .line 236
    .line 237
    invoke-static {v3}, Lih/c;->a(I)Lih/c;

    .line 238
    .line 239
    .line 240
    move-result-object v3

    .line 241
    invoke-static {v2, v3, v4}, Ljh/c;->c(ILih/c;Lih/a;)Z

    .line 242
    .line 243
    .line 244
    move-result v3

    .line 245
    if-eqz v3, :cond_10

    .line 246
    .line 247
    add-int/lit8 v0, v0, -0x1

    .line 248
    .line 249
    goto :goto_9

    .line 250
    :cond_10
    invoke-static {v0}, Lih/c;->a(I)Lih/c;

    .line 251
    .line 252
    .line 253
    move-result-object v0

    .line 254
    iput-object v0, p0, Ljh/e$c;->b:Lih/c;

    .line 255
    .line 256
    return-void
.end method


# virtual methods
.method public final a(Lih/c;)I
    .locals 11

    .line 1
    iget-object p0, p0, Ljh/e$c;->a:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const/4 v0, 0x0

    .line 8
    move v1, v0

    .line 9
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    if-eqz v2, :cond_8

    .line 14
    .line 15
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    check-cast v2, Ljh/e$c$a;

    .line 20
    .line 21
    iget-object v3, v2, Ljh/e$c$a;->a:Lih/b;

    .line 22
    .line 23
    invoke-virtual {v3, p1}, Lih/b;->e(Lih/c;)I

    .line 24
    .line 25
    .line 26
    move-result v4

    .line 27
    add-int/lit8 v5, v4, 0x4

    .line 28
    .line 29
    sget-object v6, Ljh/e$a;->b:[I

    .line 30
    .line 31
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 32
    .line 33
    .line 34
    move-result v3

    .line 35
    aget v3, v6, v3

    .line 36
    .line 37
    iget v6, v2, Ljh/e$c$a;->d:I

    .line 38
    .line 39
    const/4 v7, 0x1

    .line 40
    if-eq v3, v7, :cond_7

    .line 41
    .line 42
    const/4 v8, 0x2

    .line 43
    if-eq v3, v8, :cond_5

    .line 44
    .line 45
    const/4 v9, 0x4

    .line 46
    const/4 v10, 0x3

    .line 47
    if-eq v3, v10, :cond_2

    .line 48
    .line 49
    if-eq v3, v9, :cond_1

    .line 50
    .line 51
    const/4 v2, 0x5

    .line 52
    if-eq v3, v2, :cond_0

    .line 53
    .line 54
    goto :goto_3

    .line 55
    :cond_0
    add-int/lit8 v5, v4, 0xc

    .line 56
    .line 57
    goto :goto_3

    .line 58
    :cond_1
    invoke-virtual {v2}, Ljh/e$c$a;->a()I

    .line 59
    .line 60
    .line 61
    move-result v2

    .line 62
    mul-int/lit8 v2, v2, 0x8

    .line 63
    .line 64
    add-int/2addr v5, v2

    .line 65
    goto :goto_3

    .line 66
    :cond_2
    const/4 v2, 0x3

    .line 67
    const/16 v3, 0xa

    .line 68
    .line 69
    invoke-static {v6, v2, v3, v5}, LJ3/J;->b(IIII)I

    .line 70
    .line 71
    .line 72
    move-result v2

    .line 73
    rem-int/lit8 v6, v6, 0x3

    .line 74
    .line 75
    if-ne v6, v7, :cond_3

    .line 76
    .line 77
    goto :goto_1

    .line 78
    :cond_3
    if-ne v6, v8, :cond_4

    .line 79
    .line 80
    const/4 v9, 0x7

    .line 81
    goto :goto_1

    .line 82
    :cond_4
    move v9, v0

    .line 83
    :goto_1
    add-int v5, v2, v9

    .line 84
    .line 85
    goto :goto_3

    .line 86
    :cond_5
    const/4 v2, 0x2

    .line 87
    const/16 v3, 0xb

    .line 88
    .line 89
    invoke-static {v6, v2, v3, v5}, LJ3/J;->b(IIII)I

    .line 90
    .line 91
    .line 92
    move-result v2

    .line 93
    rem-int/lit8 v6, v6, 0x2

    .line 94
    .line 95
    if-ne v6, v7, :cond_6

    .line 96
    .line 97
    const/4 v3, 0x6

    .line 98
    goto :goto_2

    .line 99
    :cond_6
    move v3, v0

    .line 100
    :goto_2
    add-int v5, v2, v3

    .line 101
    .line 102
    goto :goto_3

    .line 103
    :cond_7
    mul-int/lit8 v6, v6, 0xd

    .line 104
    .line 105
    add-int/2addr v5, v6

    .line 106
    :goto_3
    add-int/2addr v1, v5

    .line 107
    goto :goto_0

    .line 108
    :cond_8
    return v1
.end method

.method public final toString()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Ljh/e$c;->a:Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-virtual {p0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    const/4 v1, 0x0

    .line 13
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    if-eqz v2, :cond_1

    .line 18
    .line 19
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    check-cast v2, Ljh/e$c$a;

    .line 24
    .line 25
    if-eqz v1, :cond_0

    .line 26
    .line 27
    const-string v1, ","

    .line 28
    .line 29
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    :cond_0
    invoke-virtual {v2}, Ljh/e$c$a;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    move-object v1, v2

    .line 40
    goto :goto_0

    .line 41
    :cond_1
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    return-object p0
.end method
