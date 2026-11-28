.class public final LW/z0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LW/N;


# instance fields
.field public final a:LF/G;

.field public final b:[Ljava/lang/Object;

.field public final c:I


# direct methods
.method public constructor <init>(Lui/f;LW/r;)V
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lui/f;",
            "LW/r<",
            "*>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p2}, LW/r;->i()LW/y0;

    .line 5
    .line 6
    .line 7
    move-result-object p2

    .line 8
    iget v0, p1, Lui/d;->a:I

    .line 9
    .line 10
    if-ltz v0, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const-string v1, "negative nearestRange.first"

    .line 14
    .line 15
    invoke-static {v1}, LR/d;->c(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    :goto_0
    iget v1, p2, LW/y0;->b:I

    .line 19
    .line 20
    add-int/lit8 v1, v1, -0x1

    .line 21
    .line 22
    iget p1, p1, Lui/d;->b:I

    .line 23
    .line 24
    invoke-static {p1, v1}, Ljava/lang/Math;->min(II)I

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    if-ge p1, v0, :cond_1

    .line 29
    .line 30
    sget-object p1, LF/O;->a:LF/G;

    .line 31
    .line 32
    const-string p2, "null cannot be cast to non-null type androidx.collection.ObjectIntMap<K of androidx.collection.ObjectIntMapKt.emptyObjectIntMap>"

    .line 33
    .line 34
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    iput-object p1, p0, LW/z0;->a:LF/G;

    .line 38
    .line 39
    const/4 p1, 0x0

    .line 40
    new-array p2, p1, [Ljava/lang/Object;

    .line 41
    .line 42
    iput-object p2, p0, LW/z0;->b:[Ljava/lang/Object;

    .line 43
    .line 44
    iput p1, p0, LW/z0;->c:I

    .line 45
    .line 46
    return-void

    .line 47
    :cond_1
    sub-int v1, p1, v0

    .line 48
    .line 49
    add-int/lit8 v1, v1, 0x1

    .line 50
    .line 51
    new-array v2, v1, [Ljava/lang/Object;

    .line 52
    .line 53
    iput-object v2, p0, LW/z0;->b:[Ljava/lang/Object;

    .line 54
    .line 55
    iput v0, p0, LW/z0;->c:I

    .line 56
    .line 57
    new-instance v2, LF/G;

    .line 58
    .line 59
    invoke-direct {v2, v1}, LF/G;-><init>(I)V

    .line 60
    .line 61
    .line 62
    const-string v1, ", size "

    .line 63
    .line 64
    const-string v3, "Index "

    .line 65
    .line 66
    if-ltz v0, :cond_2

    .line 67
    .line 68
    iget v4, p2, LW/y0;->b:I

    .line 69
    .line 70
    if-ge v0, v4, :cond_2

    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_2
    invoke-static {v0, v3, v1}, LJ3/e;->c(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    move-result-object v4

    .line 77
    iget v5, p2, LW/y0;->b:I

    .line 78
    .line 79
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v4

    .line 86
    invoke-static {v4}, LR/d;->e(Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    :goto_1
    if-ltz p1, :cond_3

    .line 90
    .line 91
    iget v4, p2, LW/y0;->b:I

    .line 92
    .line 93
    if-ge p1, v4, :cond_3

    .line 94
    .line 95
    goto :goto_2

    .line 96
    :cond_3
    invoke-static {p1, v3, v1}, LJ3/e;->c(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    iget v3, p2, LW/y0;->b:I

    .line 101
    .line 102
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    invoke-static {v1}, LR/d;->e(Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    :goto_2
    if-lt p1, v0, :cond_4

    .line 113
    .line 114
    goto :goto_3

    .line 115
    :cond_4
    new-instance v1, Ljava/lang/StringBuilder;

    .line 116
    .line 117
    const-string v3, "toIndex ("

    .line 118
    .line 119
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 123
    .line 124
    .line 125
    const-string v3, ") should be not smaller than fromIndex ("

    .line 126
    .line 127
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 128
    .line 129
    .line 130
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 131
    .line 132
    .line 133
    const/16 v3, 0x29

    .line 134
    .line 135
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 136
    .line 137
    .line 138
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v1

    .line 142
    invoke-static {v1}, LR/d;->a(Ljava/lang/String;)V

    .line 143
    .line 144
    .line 145
    :goto_3
    iget-object p2, p2, LW/y0;->a:LB0/c;

    .line 146
    .line 147
    invoke-static {v0, p2}, LFi/i;->b(ILB0/c;)I

    .line 148
    .line 149
    .line 150
    move-result v1

    .line 151
    iget-object v3, p2, LB0/c;->a:[Ljava/lang/Object;

    .line 152
    .line 153
    aget-object v3, v3, v1

    .line 154
    .line 155
    check-cast v3, LW/g;

    .line 156
    .line 157
    iget v3, v3, LW/g;->a:I

    .line 158
    .line 159
    :goto_4
    if-gt v3, p1, :cond_8

    .line 160
    .line 161
    iget-object v4, p2, LB0/c;->a:[Ljava/lang/Object;

    .line 162
    .line 163
    aget-object v4, v4, v1

    .line 164
    .line 165
    check-cast v4, LW/g;

    .line 166
    .line 167
    iget-object v5, v4, LW/g;->c:LW/r$a;

    .line 168
    .line 169
    invoke-interface {v5}, LW/r$a;->getKey()Loi/l;

    .line 170
    .line 171
    .line 172
    move-result-object v5

    .line 173
    iget v6, v4, LW/g;->a:I

    .line 174
    .line 175
    invoke-static {v0, v6}, Ljava/lang/Math;->max(II)I

    .line 176
    .line 177
    .line 178
    move-result v7

    .line 179
    iget v8, v4, LW/g;->b:I

    .line 180
    .line 181
    add-int/2addr v8, v6

    .line 182
    add-int/lit8 v8, v8, -0x1

    .line 183
    .line 184
    invoke-static {p1, v8}, Ljava/lang/Math;->min(II)I

    .line 185
    .line 186
    .line 187
    move-result v8

    .line 188
    if-gt v7, v8, :cond_7

    .line 189
    .line 190
    :goto_5
    if-eqz v5, :cond_5

    .line 191
    .line 192
    sub-int v9, v7, v6

    .line 193
    .line 194
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 195
    .line 196
    .line 197
    move-result-object v9

    .line 198
    invoke-interface {v5, v9}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 199
    .line 200
    .line 201
    move-result-object v9

    .line 202
    if-nez v9, :cond_6

    .line 203
    .line 204
    :cond_5
    new-instance v9, LW/e;

    .line 205
    .line 206
    invoke-direct {v9, v7}, LW/e;-><init>(I)V

    .line 207
    .line 208
    .line 209
    :cond_6
    invoke-virtual {v2, v7, v9}, LF/G;->h(ILjava/lang/Object;)V

    .line 210
    .line 211
    .line 212
    iget-object v10, p0, LW/z0;->b:[Ljava/lang/Object;

    .line 213
    .line 214
    iget v11, p0, LW/z0;->c:I

    .line 215
    .line 216
    sub-int v11, v7, v11

    .line 217
    .line 218
    aput-object v9, v10, v11

    .line 219
    .line 220
    if-eq v7, v8, :cond_7

    .line 221
    .line 222
    add-int/lit8 v7, v7, 0x1

    .line 223
    .line 224
    goto :goto_5

    .line 225
    :cond_7
    sget-object v5, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 226
    .line 227
    iget v4, v4, LW/g;->b:I

    .line 228
    .line 229
    add-int/2addr v3, v4

    .line 230
    add-int/lit8 v1, v1, 0x1

    .line 231
    .line 232
    goto :goto_4

    .line 233
    :cond_8
    iput-object v2, p0, LW/z0;->a:LF/G;

    .line 234
    .line 235
    return-void
.end method


# virtual methods
.method public final a(I)Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, LW/z0;->c:I

    .line 2
    .line 3
    sub-int/2addr p1, v0

    .line 4
    if-ltz p1, :cond_0

    .line 5
    .line 6
    iget-object p0, p0, LW/z0;->b:[Ljava/lang/Object;

    .line 7
    .line 8
    array-length v0, p0

    .line 9
    if-ge p1, v0, :cond_0

    .line 10
    .line 11
    aget-object p0, p0, p1

    .line 12
    .line 13
    return-object p0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    return-object p0
.end method

.method public final b(Ljava/lang/Object;)I
    .locals 0

    .line 1
    iget-object p0, p0, LW/z0;->a:LF/G;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LF/N;->a(Ljava/lang/Object;)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-ltz p1, :cond_0

    .line 8
    .line 9
    iget-object p0, p0, LF/N;->c:[I

    .line 10
    .line 11
    aget p0, p0, p1

    .line 12
    .line 13
    return p0

    .line 14
    :cond_0
    const/4 p0, -0x1

    .line 15
    return p0
.end method
