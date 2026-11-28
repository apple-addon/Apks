.class public final Ljh/e;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ljh/e$c;,
        Ljh/e$b;,
        Ljh/e$d;
    }
.end annotation


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Z

.field public final c:Lfh/d;

.field public final d:Lih/a;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/nio/charset/Charset;ZLih/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ljh/e;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-boolean p3, p0, Ljh/e;->b:Z

    .line 7
    .line 8
    new-instance p3, Lfh/d;

    .line 9
    .line 10
    invoke-direct {p3, p1, p2}, Lfh/d;-><init>(Ljava/lang/String;Ljava/nio/charset/Charset;)V

    .line 11
    .line 12
    .line 13
    iput-object p3, p0, Ljh/e;->c:Lfh/d;

    .line 14
    .line 15
    iput-object p4, p0, Ljh/e;->d:Lih/a;

    .line 16
    .line 17
    return-void
.end method

.method public static a([[[Ljh/e$b;ILjh/e$b;)V
    .locals 3

    .line 1
    iget v0, p2, Ljh/e$b;->d:I

    .line 2
    .line 3
    add-int/2addr p1, v0

    .line 4
    aget-object p0, p0, p1

    .line 5
    .line 6
    iget p1, p2, Ljh/e$b;->c:I

    .line 7
    .line 8
    aget-object p0, p0, p1

    .line 9
    .line 10
    iget-object p1, p2, Ljh/e$b;->a:Lih/b;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    if-nez p1, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    sget-object v1, Ljh/e$a;->b:[I

    .line 17
    .line 18
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    aget v1, v1, v2

    .line 23
    .line 24
    const/4 v2, 0x1

    .line 25
    if-eq v1, v2, :cond_3

    .line 26
    .line 27
    const/4 v0, 0x2

    .line 28
    if-eq v1, v0, :cond_1

    .line 29
    .line 30
    const/4 v2, 0x3

    .line 31
    if-eq v1, v2, :cond_3

    .line 32
    .line 33
    const/4 v0, 0x4

    .line 34
    if-ne v1, v0, :cond_2

    .line 35
    .line 36
    :cond_1
    move v0, v2

    .line 37
    goto :goto_0

    .line 38
    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 39
    .line 40
    new-instance p2, Ljava/lang/StringBuilder;

    .line 41
    .line 42
    const-string v0, "Illegal mode "

    .line 43
    .line 44
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    throw p0

    .line 58
    :cond_3
    :goto_0
    aget-object p1, p0, v0

    .line 59
    .line 60
    if-eqz p1, :cond_5

    .line 61
    .line 62
    iget v1, p2, Ljh/e$b;->f:I

    .line 63
    .line 64
    iget p1, p1, Ljh/e$b;->f:I

    .line 65
    .line 66
    if-le p1, v1, :cond_4

    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_4
    return-void

    .line 70
    :cond_5
    :goto_1
    aput-object p2, p0, v0

    .line 71
    .line 72
    return-void
.end method

.method public static c(Lih/b;C)Z
    .locals 2

    .line 1
    sget-object v0, Ljh/e$a;->b:[I

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    aget p0, v0, p0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    if-eq p0, v0, :cond_5

    .line 11
    .line 12
    const/4 v1, 0x2

    .line 13
    if-eq p0, v1, :cond_1

    .line 14
    .line 15
    const/4 v1, 0x3

    .line 16
    if-eq p0, v1, :cond_0

    .line 17
    .line 18
    const/4 p1, 0x4

    .line 19
    if-eq p0, p1, :cond_3

    .line 20
    .line 21
    goto :goto_2

    .line 22
    :cond_0
    const/16 p0, 0x30

    .line 23
    .line 24
    if-lt p1, p0, :cond_4

    .line 25
    .line 26
    const/16 p0, 0x39

    .line 27
    .line 28
    if-gt p1, p0, :cond_4

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_1
    const/16 p0, 0x60

    .line 32
    .line 33
    const/4 v1, -0x1

    .line 34
    if-ge p1, p0, :cond_2

    .line 35
    .line 36
    sget-object p0, Ljh/c;->a:[I

    .line 37
    .line 38
    aget p0, p0, p1

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_2
    sget-object p0, Ljh/c;->a:[I

    .line 42
    .line 43
    move p0, v1

    .line 44
    :goto_0
    if-eq p0, v1, :cond_4

    .line 45
    .line 46
    :cond_3
    :goto_1
    return v0

    .line 47
    :cond_4
    :goto_2
    const/4 p0, 0x0

    .line 48
    return p0

    .line 49
    :cond_5
    invoke-static {p1}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    invoke-static {p0}, Ljh/c;->b(Ljava/lang/String;)Z

    .line 54
    .line 55
    .line 56
    move-result p0

    .line 57
    return p0
.end method

.method public static e(Ljh/e$d;)Lih/c;
    .locals 1

    .line 1
    sget-object v0, Ljh/e$a;->a:[I

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    aget p0, v0, p0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    if-eq p0, v0, :cond_1

    .line 11
    .line 12
    const/4 v0, 0x2

    .line 13
    if-eq p0, v0, :cond_0

    .line 14
    .line 15
    const/16 p0, 0x28

    .line 16
    .line 17
    invoke-static {p0}, Lih/c;->a(I)Lih/c;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0

    .line 22
    :cond_0
    const/16 p0, 0x1a

    .line 23
    .line 24
    invoke-static {p0}, Lih/c;->a(I)Lih/c;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0

    .line 29
    :cond_1
    const/16 p0, 0x9

    .line 30
    .line 31
    invoke-static {p0}, Lih/c;->a(I)Lih/c;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    return-object p0
.end method


# virtual methods
.method public final b(Lih/c;[[[Ljh/e$b;ILjh/e$b;)V
    .locals 12

    .line 1
    move v3, p3

    .line 2
    iget-object v0, p0, Ljh/e;->c:Lfh/d;

    .line 3
    .line 4
    iget-object v2, v0, Lfh/d;->a:[Ljava/nio/charset/CharsetEncoder;

    .line 5
    .line 6
    array-length v2, v2

    .line 7
    const-string v8, ""

    .line 8
    .line 9
    iget-object v9, v0, Lfh/d;->a:[Ljava/nio/charset/CharsetEncoder;

    .line 10
    .line 11
    iget v0, v0, Lfh/d;->b:I

    .line 12
    .line 13
    iget-object v10, p0, Ljh/e;->a:Ljava/lang/String;

    .line 14
    .line 15
    if-ltz v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {v10, p3}, Ljava/lang/String;->charAt(I)C

    .line 18
    .line 19
    .line 20
    move-result v4

    .line 21
    aget-object v5, v9, v0

    .line 22
    .line 23
    new-instance v6, Ljava/lang/StringBuilder;

    .line 24
    .line 25
    invoke-direct {v6, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    invoke-virtual {v5, v4}, Ljava/nio/charset/CharsetEncoder;->canEncode(Ljava/lang/CharSequence;)Z

    .line 36
    .line 37
    .line 38
    move-result v4

    .line 39
    if-eqz v4, :cond_0

    .line 40
    .line 41
    add-int/lit8 v2, v0, 0x1

    .line 42
    .line 43
    :goto_0
    move v11, v2

    .line 44
    goto :goto_1

    .line 45
    :cond_0
    const/4 v0, 0x0

    .line 46
    goto :goto_0

    .line 47
    :goto_1
    move v4, v0

    .line 48
    :goto_2
    if-ge v4, v11, :cond_2

    .line 49
    .line 50
    invoke-virtual {v10, p3}, Ljava/lang/String;->charAt(I)C

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    aget-object v2, v9, v4

    .line 55
    .line 56
    new-instance v5, Ljava/lang/StringBuilder;

    .line 57
    .line 58
    invoke-direct {v5, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-virtual {v2, v0}, Ljava/nio/charset/CharsetEncoder;->canEncode(Ljava/lang/CharSequence;)Z

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    if-eqz v0, :cond_1

    .line 73
    .line 74
    new-instance v0, Ljh/e$b;

    .line 75
    .line 76
    sget-object v2, Lih/b;->BYTE:Lih/b;

    .line 77
    .line 78
    const/4 v5, 0x1

    .line 79
    move-object v1, p0

    .line 80
    move-object v7, p1

    .line 81
    move-object/from16 v6, p4

    .line 82
    .line 83
    invoke-direct/range {v0 .. v7}, Ljh/e$b;-><init>(Ljh/e;Lih/b;IIILjh/e$b;Lih/c;)V

    .line 84
    .line 85
    .line 86
    invoke-static {p2, p3, v0}, Ljh/e;->a([[[Ljh/e$b;ILjh/e$b;)V

    .line 87
    .line 88
    .line 89
    :cond_1
    add-int/lit8 v4, v4, 0x1

    .line 90
    .line 91
    goto :goto_2

    .line 92
    :cond_2
    sget-object v2, Lih/b;->KANJI:Lih/b;

    .line 93
    .line 94
    invoke-virtual {v10, p3}, Ljava/lang/String;->charAt(I)C

    .line 95
    .line 96
    .line 97
    move-result v0

    .line 98
    invoke-static {v2, v0}, Ljh/e;->c(Lih/b;C)Z

    .line 99
    .line 100
    .line 101
    move-result v0

    .line 102
    if-eqz v0, :cond_3

    .line 103
    .line 104
    new-instance v0, Ljh/e$b;

    .line 105
    .line 106
    const/4 v5, 0x1

    .line 107
    const/4 v4, 0x0

    .line 108
    move-object v1, p0

    .line 109
    move-object v7, p1

    .line 110
    move-object/from16 v6, p4

    .line 111
    .line 112
    invoke-direct/range {v0 .. v7}, Ljh/e$b;-><init>(Ljh/e;Lih/b;IIILjh/e$b;Lih/c;)V

    .line 113
    .line 114
    .line 115
    invoke-static {p2, p3, v0}, Ljh/e;->a([[[Ljh/e$b;ILjh/e$b;)V

    .line 116
    .line 117
    .line 118
    :cond_3
    invoke-virtual {v10}, Ljava/lang/String;->length()I

    .line 119
    .line 120
    .line 121
    move-result v8

    .line 122
    sget-object v2, Lih/b;->ALPHANUMERIC:Lih/b;

    .line 123
    .line 124
    invoke-virtual {v10, p3}, Ljava/lang/String;->charAt(I)C

    .line 125
    .line 126
    .line 127
    move-result v0

    .line 128
    invoke-static {v2, v0}, Ljh/e;->c(Lih/b;C)Z

    .line 129
    .line 130
    .line 131
    move-result v0

    .line 132
    const/4 v9, 0x2

    .line 133
    const/4 v11, 0x1

    .line 134
    if-eqz v0, :cond_6

    .line 135
    .line 136
    new-instance v0, Ljh/e$b;

    .line 137
    .line 138
    add-int/lit8 v1, v3, 0x1

    .line 139
    .line 140
    if-ge v1, v8, :cond_5

    .line 141
    .line 142
    invoke-virtual {v10, v1}, Ljava/lang/String;->charAt(I)C

    .line 143
    .line 144
    .line 145
    move-result v1

    .line 146
    invoke-static {v2, v1}, Ljh/e;->c(Lih/b;C)Z

    .line 147
    .line 148
    .line 149
    move-result v1

    .line 150
    if-nez v1, :cond_4

    .line 151
    .line 152
    goto :goto_3

    .line 153
    :cond_4
    move v5, v9

    .line 154
    goto :goto_4

    .line 155
    :cond_5
    :goto_3
    move v5, v11

    .line 156
    :goto_4
    const/4 v4, 0x0

    .line 157
    move-object v1, p0

    .line 158
    move-object v7, p1

    .line 159
    move-object/from16 v6, p4

    .line 160
    .line 161
    invoke-direct/range {v0 .. v7}, Ljh/e$b;-><init>(Ljh/e;Lih/b;IIILjh/e$b;Lih/c;)V

    .line 162
    .line 163
    .line 164
    invoke-static {p2, p3, v0}, Ljh/e;->a([[[Ljh/e$b;ILjh/e$b;)V

    .line 165
    .line 166
    .line 167
    :cond_6
    sget-object v2, Lih/b;->NUMERIC:Lih/b;

    .line 168
    .line 169
    invoke-virtual {v10, p3}, Ljava/lang/String;->charAt(I)C

    .line 170
    .line 171
    .line 172
    move-result v0

    .line 173
    invoke-static {v2, v0}, Ljh/e;->c(Lih/b;C)Z

    .line 174
    .line 175
    .line 176
    move-result v0

    .line 177
    if-eqz v0, :cond_b

    .line 178
    .line 179
    new-instance v0, Ljh/e$b;

    .line 180
    .line 181
    add-int/lit8 v1, v3, 0x1

    .line 182
    .line 183
    if-ge v1, v8, :cond_a

    .line 184
    .line 185
    invoke-virtual {v10, v1}, Ljava/lang/String;->charAt(I)C

    .line 186
    .line 187
    .line 188
    move-result v1

    .line 189
    invoke-static {v2, v1}, Ljh/e;->c(Lih/b;C)Z

    .line 190
    .line 191
    .line 192
    move-result v1

    .line 193
    if-nez v1, :cond_7

    .line 194
    .line 195
    goto :goto_6

    .line 196
    :cond_7
    add-int/lit8 v1, v3, 0x2

    .line 197
    .line 198
    if-ge v1, v8, :cond_9

    .line 199
    .line 200
    invoke-virtual {v10, v1}, Ljava/lang/String;->charAt(I)C

    .line 201
    .line 202
    .line 203
    move-result v1

    .line 204
    invoke-static {v2, v1}, Ljh/e;->c(Lih/b;C)Z

    .line 205
    .line 206
    .line 207
    move-result v1

    .line 208
    if-nez v1, :cond_8

    .line 209
    .line 210
    goto :goto_5

    .line 211
    :cond_8
    const/4 v9, 0x3

    .line 212
    :cond_9
    :goto_5
    move v5, v9

    .line 213
    goto :goto_7

    .line 214
    :cond_a
    :goto_6
    move v5, v11

    .line 215
    :goto_7
    const/4 v4, 0x0

    .line 216
    move-object v1, p0

    .line 217
    move-object v7, p1

    .line 218
    move-object/from16 v6, p4

    .line 219
    .line 220
    invoke-direct/range {v0 .. v7}, Ljh/e$b;-><init>(Ljh/e;Lih/b;IIILjh/e$b;Lih/c;)V

    .line 221
    .line 222
    .line 223
    invoke-static {p2, p3, v0}, Ljh/e;->a([[[Ljh/e$b;ILjh/e$b;)V

    .line 224
    .line 225
    .line 226
    :cond_b
    return-void
.end method

.method public final d(Lih/c;)Ljh/e$c;
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LE8/i;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ljh/e;->a:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    add-int/lit8 v2, v1, 0x1

    .line 8
    .line 9
    iget-object v3, p0, Ljh/e;->c:Lfh/d;

    .line 10
    .line 11
    iget-object v4, v3, Lfh/d;->a:[Ljava/nio/charset/CharsetEncoder;

    .line 12
    .line 13
    array-length v4, v4

    .line 14
    const/4 v5, 0x3

    .line 15
    new-array v5, v5, [I

    .line 16
    .line 17
    const/4 v6, 0x2

    .line 18
    const/4 v7, 0x4

    .line 19
    aput v7, v5, v6

    .line 20
    .line 21
    const/4 v6, 0x1

    .line 22
    aput v4, v5, v6

    .line 23
    .line 24
    const/4 v4, 0x0

    .line 25
    aput v2, v5, v4

    .line 26
    .line 27
    const-class v2, Ljh/e$b;

    .line 28
    .line 29
    invoke-static {v2, v5}, Ljava/lang/reflect/Array;->newInstance(Ljava/lang/Class;[I)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    check-cast v2, [[[Ljh/e$b;

    .line 34
    .line 35
    const/4 v5, 0x0

    .line 36
    invoke-virtual {p0, p1, v2, v4, v5}, Ljh/e;->b(Lih/c;[[[Ljh/e$b;ILjh/e$b;)V

    .line 37
    .line 38
    .line 39
    :goto_0
    iget-object v5, v3, Lfh/d;->a:[Ljava/nio/charset/CharsetEncoder;

    .line 40
    .line 41
    if-gt v6, v1, :cond_3

    .line 42
    .line 43
    move v8, v4

    .line 44
    :goto_1
    array-length v9, v5

    .line 45
    if-ge v8, v9, :cond_2

    .line 46
    .line 47
    move v9, v4

    .line 48
    :goto_2
    if-ge v9, v7, :cond_1

    .line 49
    .line 50
    aget-object v10, v2, v6

    .line 51
    .line 52
    aget-object v10, v10, v8

    .line 53
    .line 54
    aget-object v10, v10, v9

    .line 55
    .line 56
    if-eqz v10, :cond_0

    .line 57
    .line 58
    if-ge v6, v1, :cond_0

    .line 59
    .line 60
    invoke-virtual {p0, p1, v2, v6, v10}, Ljh/e;->b(Lih/c;[[[Ljh/e$b;ILjh/e$b;)V

    .line 61
    .line 62
    .line 63
    :cond_0
    add-int/lit8 v9, v9, 0x1

    .line 64
    .line 65
    goto :goto_2

    .line 66
    :cond_1
    add-int/lit8 v8, v8, 0x1

    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_2
    add-int/lit8 v6, v6, 0x1

    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_3
    const/4 v3, -0x1

    .line 73
    const v6, 0x7fffffff

    .line 74
    .line 75
    .line 76
    move v9, v4

    .line 77
    move v8, v6

    .line 78
    move v6, v3

    .line 79
    :goto_3
    array-length v10, v5

    .line 80
    if-ge v9, v10, :cond_6

    .line 81
    .line 82
    move v10, v4

    .line 83
    :goto_4
    if-ge v10, v7, :cond_5

    .line 84
    .line 85
    aget-object v11, v2, v1

    .line 86
    .line 87
    aget-object v11, v11, v9

    .line 88
    .line 89
    aget-object v11, v11, v10

    .line 90
    .line 91
    if-eqz v11, :cond_4

    .line 92
    .line 93
    iget v11, v11, Ljh/e$b;->f:I

    .line 94
    .line 95
    if-ge v11, v8, :cond_4

    .line 96
    .line 97
    move v3, v9

    .line 98
    move v6, v10

    .line 99
    move v8, v11

    .line 100
    :cond_4
    add-int/lit8 v10, v10, 0x1

    .line 101
    .line 102
    goto :goto_4

    .line 103
    :cond_5
    add-int/lit8 v9, v9, 0x1

    .line 104
    .line 105
    goto :goto_3

    .line 106
    :cond_6
    if-ltz v3, :cond_7

    .line 107
    .line 108
    new-instance v0, Ljh/e$c;

    .line 109
    .line 110
    aget-object v1, v2, v1

    .line 111
    .line 112
    aget-object v1, v1, v3

    .line 113
    .line 114
    aget-object v1, v1, v6

    .line 115
    .line 116
    invoke-direct {v0, p0, p1, v1}, Ljh/e$c;-><init>(Ljh/e;Lih/c;Ljh/e$b;)V

    .line 117
    .line 118
    .line 119
    return-object v0

    .line 120
    :cond_7
    new-instance p0, LE8/i;

    .line 121
    .line 122
    const-string p1, "Internal error: failed to encode \""

    .line 123
    .line 124
    const-string v1, "\""

    .line 125
    .line 126
    invoke-static {p1, v0, v1}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object p1

    .line 130
    invoke-direct {p0, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    throw p0
.end method
