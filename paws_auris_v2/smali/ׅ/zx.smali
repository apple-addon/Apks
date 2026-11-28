.class public final Lׅ/zx;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public A:I

.field public B:Ljava/lang/String;

.field public X:Lׅ/q9;

.field public x:Lׅ/zx;

.field public y:Lׅ/p90;

.field public А:Ljava/lang/String;

.field public В:Ljava/lang/String;

.field public Х:I

.field public х:I


# direct methods
.method public static B(Ljava/lang/String;)Ljava/lang/String;
    .locals 7

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    return-object p0

    .line 4
    :cond_0
    invoke-virtual {p0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    const-string v0, "  "

    .line 9
    .line 10
    invoke-virtual {p0, v0}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    const/4 v1, -0x1

    .line 15
    if-ne v0, v1, :cond_1

    .line 16
    .line 17
    return-object p0

    .line 18
    :cond_1
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    new-instance v1, Ljava/lang/StringBuffer;

    .line 23
    .line 24
    invoke-direct {v1, v0}, Ljava/lang/StringBuffer;-><init>(I)V

    .line 25
    .line 26
    .line 27
    const/4 v2, 0x0

    .line 28
    const/4 v3, 0x0

    .line 29
    const/4 v4, 0x0

    .line 30
    :goto_0
    if-ge v3, v0, :cond_4

    .line 31
    .line 32
    invoke-virtual {p0, v3}, Ljava/lang/String;->charAt(I)C

    .line 33
    .line 34
    .line 35
    move-result v5

    .line 36
    const/16 v6, 0x20

    .line 37
    .line 38
    if-ne v5, v6, :cond_3

    .line 39
    .line 40
    if-nez v4, :cond_2

    .line 41
    .line 42
    invoke-virtual {v1, v5}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 43
    .line 44
    .line 45
    :cond_2
    const/4 v4, 0x1

    .line 46
    goto :goto_1

    .line 47
    :cond_3
    invoke-virtual {v1, v5}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 48
    .line 49
    .line 50
    const/4 v4, 0x0

    .line 51
    :goto_1
    add-int/lit8 v3, v3, 0x1

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_4
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    return-object p0
.end method


# virtual methods
.method public final А(Lׅ/q9;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 7

    .line 1
    const-string v0, "xmlns"

    .line 2
    .line 3
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_e

    .line 8
    .line 9
    const-string v0, "xmlns:"

    .line 10
    .line 11
    invoke-virtual {p2, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    goto/16 :goto_4

    .line 18
    .line 19
    :cond_0
    const/4 v0, 0x1

    .line 20
    invoke-virtual {p0, p2, v0}, Lׅ/zx;->В(Ljava/lang/String;Z)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    const/16 v2, 0x3a

    .line 25
    .line 26
    invoke-virtual {p2, v2}, Ljava/lang/String;->indexOf(I)I

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    const/4 v3, -0x1

    .line 31
    if-ne v2, v3, :cond_1

    .line 32
    .line 33
    move-object v2, p2

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    add-int/2addr v2, v0

    .line 36
    invoke-virtual {p2, v2}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    invoke-virtual {v2}, Ljava/lang/String;->intern()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    :goto_0
    invoke-virtual {p1, p2}, Lׅ/q9;->getIndex(Ljava/lang/String;)I

    .line 45
    .line 46
    .line 47
    move-result v4

    .line 48
    const-string v5, "CDATA"

    .line 49
    .line 50
    if-ne v4, v3, :cond_a

    .line 51
    .line 52
    invoke-virtual {p2}, Ljava/lang/String;->intern()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p2

    .line 56
    if-nez p3, :cond_2

    .line 57
    .line 58
    move-object p3, v5

    .line 59
    :cond_2
    invoke-virtual {p3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v3

    .line 63
    if-nez v3, :cond_3

    .line 64
    .line 65
    invoke-static {p4}, Lׅ/zx;->B(Ljava/lang/String;)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p4

    .line 69
    :cond_3
    iget v3, p1, Lׅ/q9;->В:I

    .line 70
    .line 71
    add-int/2addr v3, v0

    .line 72
    if-gtz v3, :cond_4

    .line 73
    .line 74
    goto :goto_3

    .line 75
    :cond_4
    iget-object v4, p1, Lׅ/q9;->B:[Ljava/lang/String;

    .line 76
    .line 77
    if-eqz v4, :cond_7

    .line 78
    .line 79
    array-length v5, v4

    .line 80
    if-nez v5, :cond_5

    .line 81
    .line 82
    goto :goto_1

    .line 83
    :cond_5
    array-length v5, v4

    .line 84
    mul-int/lit8 v6, v3, 0x5

    .line 85
    .line 86
    if-lt v5, v6, :cond_6

    .line 87
    .line 88
    goto :goto_3

    .line 89
    :cond_6
    array-length v4, v4

    .line 90
    goto :goto_2

    .line 91
    :cond_7
    :goto_1
    const/16 v4, 0x19

    .line 92
    .line 93
    :goto_2
    mul-int/lit8 v5, v3, 0x5

    .line 94
    .line 95
    if-ge v4, v5, :cond_8

    .line 96
    .line 97
    mul-int/lit8 v4, v4, 0x2

    .line 98
    .line 99
    goto :goto_2

    .line 100
    :cond_8
    new-array v3, v4, [Ljava/lang/String;

    .line 101
    .line 102
    iget v4, p1, Lׅ/q9;->В:I

    .line 103
    .line 104
    if-lez v4, :cond_9

    .line 105
    .line 106
    iget-object v5, p1, Lׅ/q9;->B:[Ljava/lang/String;

    .line 107
    .line 108
    if-eqz v5, :cond_9

    .line 109
    .line 110
    mul-int/lit8 v4, v4, 0x5

    .line 111
    .line 112
    const/4 v6, 0x0

    .line 113
    invoke-static {v5, v6, v3, v6, v4}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 114
    .line 115
    .line 116
    :cond_9
    iput-object v3, p1, Lׅ/q9;->B:[Ljava/lang/String;

    .line 117
    .line 118
    :goto_3
    iget-object v3, p1, Lׅ/q9;->B:[Ljava/lang/String;

    .line 119
    .line 120
    iget v4, p1, Lׅ/q9;->В:I

    .line 121
    .line 122
    mul-int/lit8 v5, v4, 0x5

    .line 123
    .line 124
    aput-object v1, v3, v5

    .line 125
    .line 126
    add-int/lit8 v1, v5, 0x1

    .line 127
    .line 128
    aput-object v2, v3, v1

    .line 129
    .line 130
    add-int/lit8 v1, v5, 0x2

    .line 131
    .line 132
    aput-object p2, v3, v1

    .line 133
    .line 134
    add-int/lit8 p2, v5, 0x3

    .line 135
    .line 136
    aput-object p3, v3, p2

    .line 137
    .line 138
    add-int/lit8 v5, v5, 0x4

    .line 139
    .line 140
    aput-object p4, v3, v5

    .line 141
    .line 142
    add-int/2addr v4, v0

    .line 143
    iput v4, p1, Lׅ/q9;->В:I

    .line 144
    .line 145
    return-void

    .line 146
    :cond_a
    if-nez p3, :cond_b

    .line 147
    .line 148
    invoke-virtual {p1, v4}, Lׅ/q9;->getType(I)Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object p3

    .line 152
    :cond_b
    invoke-virtual {p3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 153
    .line 154
    .line 155
    move-result v0

    .line 156
    if-nez v0, :cond_c

    .line 157
    .line 158
    invoke-static {p4}, Lׅ/zx;->B(Ljava/lang/String;)Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object p4

    .line 162
    :cond_c
    if-ltz v4, :cond_d

    .line 163
    .line 164
    iget v0, p1, Lׅ/q9;->В:I

    .line 165
    .line 166
    if-ge v4, v0, :cond_d

    .line 167
    .line 168
    iget-object p1, p1, Lׅ/q9;->B:[Ljava/lang/String;

    .line 169
    .line 170
    mul-int/lit8 v4, v4, 0x5

    .line 171
    .line 172
    aput-object v1, p1, v4

    .line 173
    .line 174
    add-int/lit8 v0, v4, 0x1

    .line 175
    .line 176
    aput-object v2, p1, v0

    .line 177
    .line 178
    add-int/lit8 v0, v4, 0x2

    .line 179
    .line 180
    aput-object p2, p1, v0

    .line 181
    .line 182
    add-int/lit8 p2, v4, 0x3

    .line 183
    .line 184
    aput-object p3, p1, p2

    .line 185
    .line 186
    add-int/lit8 v4, v4, 0x4

    .line 187
    .line 188
    aput-object p4, p1, v4

    .line 189
    .line 190
    return-void

    .line 191
    :cond_d
    const-string p1, "Attempt to modify attribute at illegal index: "

    .line 192
    .line 193
    invoke-static {v4, p1}, Lׅ/cz0;->Н(ILjava/lang/String;)Ljava/lang/String;

    .line 194
    .line 195
    .line 196
    move-result-object p1

    .line 197
    new-instance p2, Ljava/lang/ArrayIndexOutOfBoundsException;

    .line 198
    .line 199
    invoke-direct {p2, p1}, Ljava/lang/ArrayIndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 200
    .line 201
    .line 202
    throw p2

    .line 203
    :cond_e
    :goto_4
    return-void
.end method

.method public final В(Ljava/lang/String;Z)Ljava/lang/String;
    .locals 2

    .line 1
    const/16 v0, 0x3a

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/String;->indexOf(I)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, -0x1

    .line 8
    if-ne v0, v1, :cond_1

    .line 9
    .line 10
    if-eqz p2, :cond_0

    .line 11
    .line 12
    const-string p1, ""

    .line 13
    .line 14
    return-object p1

    .line 15
    :cond_0
    iget-object p1, p0, Lׅ/zx;->y:Lׅ/p90;

    .line 16
    .line 17
    iget-object p1, p1, Lׅ/p90;->А:Ljava/lang/String;

    .line 18
    .line 19
    return-object p1

    .line 20
    :cond_1
    const/4 p2, 0x0

    .line 21
    invoke-virtual {p1, p2, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    const-string p2, "xml"

    .line 26
    .line 27
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result p2

    .line 31
    if-eqz p2, :cond_2

    .line 32
    .line 33
    const-string p1, "http://www.w3.org/XML/1998/namespace"

    .line 34
    .line 35
    return-object p1

    .line 36
    :cond_2
    const-string p2, "urn:x-prefix:"

    .line 37
    .line 38
    invoke-virtual {p2, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-virtual {p1}, Ljava/lang/String;->intern()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    return-object p1
.end method
