.class public final synthetic Ll0/m0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I


# direct methods
.method public synthetic constructor <init>(II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Ll0/m0;->a:I

    .line 5
    .line 6
    iput p2, p0, Ll0/m0;->b:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    check-cast p1, Lk0/a;

    .line 2
    .line 3
    iget v0, p0, Ll0/m0;->a:I

    .line 4
    .line 5
    iget p0, p0, Ll0/m0;->b:I

    .line 6
    .line 7
    if-ltz v0, :cond_0

    .line 8
    .line 9
    if-ltz p0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 13
    .line 14
    const-string v2, "Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were "

    .line 15
    .line 16
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    const-string v2, " and "

    .line 23
    .line 24
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string v2, " respectively."

    .line 31
    .line 32
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-static {v1}, LR/d;->a(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    :goto_0
    const/4 v1, 0x0

    .line 43
    move v2, v1

    .line 44
    move v3, v2

    .line 45
    :goto_1
    const/16 v4, 0x20

    .line 46
    .line 47
    if-ge v2, v0, :cond_3

    .line 48
    .line 49
    add-int/lit8 v5, v3, 0x1

    .line 50
    .line 51
    iget-wide v6, p1, Lk0/a;->d:J

    .line 52
    .line 53
    sget v8, Lz1/W;->c:I

    .line 54
    .line 55
    shr-long/2addr v6, v4

    .line 56
    long-to-int v6, v6

    .line 57
    if-le v6, v5, :cond_2

    .line 58
    .line 59
    sub-int/2addr v6, v5

    .line 60
    add-int/lit8 v6, v6, -0x1

    .line 61
    .line 62
    iget-object v7, p1, Lk0/a;->b:Ll0/E0;

    .line 63
    .line 64
    invoke-virtual {v7, v6}, Ll0/E0;->charAt(I)C

    .line 65
    .line 66
    .line 67
    move-result v6

    .line 68
    iget-wide v8, p1, Lk0/a;->d:J

    .line 69
    .line 70
    shr-long/2addr v8, v4

    .line 71
    long-to-int v4, v8

    .line 72
    sub-int/2addr v4, v5

    .line 73
    invoke-virtual {v7, v4}, Ll0/E0;->charAt(I)C

    .line 74
    .line 75
    .line 76
    move-result v4

    .line 77
    invoke-static {v6}, Ljava/lang/Character;->isHighSurrogate(C)Z

    .line 78
    .line 79
    .line 80
    move-result v6

    .line 81
    if-eqz v6, :cond_1

    .line 82
    .line 83
    invoke-static {v4}, Ljava/lang/Character;->isLowSurrogate(C)Z

    .line 84
    .line 85
    .line 86
    move-result v4

    .line 87
    if-eqz v4, :cond_1

    .line 88
    .line 89
    add-int/lit8 v3, v3, 0x2

    .line 90
    .line 91
    goto :goto_2

    .line 92
    :cond_1
    move v3, v5

    .line 93
    :goto_2
    add-int/lit8 v2, v2, 0x1

    .line 94
    .line 95
    goto :goto_1

    .line 96
    :cond_2
    move v3, v6

    .line 97
    :cond_3
    move v0, v1

    .line 98
    :goto_3
    const-wide v5, 0xffffffffL

    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    if-ge v1, p0, :cond_6

    .line 104
    .line 105
    add-int/lit8 v2, v0, 0x1

    .line 106
    .line 107
    iget-wide v7, p1, Lk0/a;->d:J

    .line 108
    .line 109
    sget v9, Lz1/W;->c:I

    .line 110
    .line 111
    and-long/2addr v7, v5

    .line 112
    long-to-int v7, v7

    .line 113
    add-int/2addr v7, v2

    .line 114
    iget-object v8, p1, Lk0/a;->b:Ll0/E0;

    .line 115
    .line 116
    invoke-virtual {v8}, Ll0/E0;->length()I

    .line 117
    .line 118
    .line 119
    move-result v9

    .line 120
    if-ge v7, v9, :cond_5

    .line 121
    .line 122
    iget-wide v9, p1, Lk0/a;->d:J

    .line 123
    .line 124
    and-long/2addr v9, v5

    .line 125
    long-to-int v7, v9

    .line 126
    add-int/2addr v7, v2

    .line 127
    add-int/lit8 v7, v7, -0x1

    .line 128
    .line 129
    invoke-virtual {v8, v7}, Ll0/E0;->charAt(I)C

    .line 130
    .line 131
    .line 132
    move-result v7

    .line 133
    iget-wide v9, p1, Lk0/a;->d:J

    .line 134
    .line 135
    and-long/2addr v5, v9

    .line 136
    long-to-int v5, v5

    .line 137
    add-int/2addr v5, v2

    .line 138
    invoke-virtual {v8, v5}, Ll0/E0;->charAt(I)C

    .line 139
    .line 140
    .line 141
    move-result v5

    .line 142
    invoke-static {v7}, Ljava/lang/Character;->isHighSurrogate(C)Z

    .line 143
    .line 144
    .line 145
    move-result v6

    .line 146
    if-eqz v6, :cond_4

    .line 147
    .line 148
    invoke-static {v5}, Ljava/lang/Character;->isLowSurrogate(C)Z

    .line 149
    .line 150
    .line 151
    move-result v5

    .line 152
    if-eqz v5, :cond_4

    .line 153
    .line 154
    add-int/lit8 v0, v0, 0x2

    .line 155
    .line 156
    goto :goto_4

    .line 157
    :cond_4
    move v0, v2

    .line 158
    :goto_4
    add-int/lit8 v1, v1, 0x1

    .line 159
    .line 160
    goto :goto_3

    .line 161
    :cond_5
    invoke-virtual {v8}, Ll0/E0;->length()I

    .line 162
    .line 163
    .line 164
    move-result p0

    .line 165
    iget-wide v0, p1, Lk0/a;->d:J

    .line 166
    .line 167
    and-long/2addr v0, v5

    .line 168
    long-to-int v0, v0

    .line 169
    sub-int v0, p0, v0

    .line 170
    .line 171
    :cond_6
    iget-wide v1, p1, Lk0/a;->d:J

    .line 172
    .line 173
    sget p0, Lz1/W;->c:I

    .line 174
    .line 175
    and-long/2addr v1, v5

    .line 176
    long-to-int p0, v1

    .line 177
    add-int/2addr v0, p0

    .line 178
    invoke-static {p1, p0, v0}, Ll0/r0;->a(Lk0/a;II)V

    .line 179
    .line 180
    .line 181
    iget-wide v0, p1, Lk0/a;->d:J

    .line 182
    .line 183
    shr-long/2addr v0, v4

    .line 184
    long-to-int p0, v0

    .line 185
    sub-int v0, p0, v3

    .line 186
    .line 187
    invoke-static {p1, v0, p0}, Ll0/r0;->a(Lk0/a;II)V

    .line 188
    .line 189
    .line 190
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 191
    .line 192
    return-object p0
.end method
