.class public final LVf/a$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LVf/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:[C

.field public final c:I

.field public final d:I

.field public final e:I

.field public final f:I

.field public final g:[B


# direct methods
.method public constructor <init>(Ljava/lang/String;[C)V
    .locals 7

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    iput-object p1, p0, LVf/a$a;->a:Ljava/lang/String;

    .line 8
    .line 9
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    iput-object p2, p0, LVf/a$a;->b:[C

    .line 13
    .line 14
    :try_start_0
    array-length p1, p2

    .line 15
    sget-object v0, Ljava/math/RoundingMode;->UNNECESSARY:Ljava/math/RoundingMode;

    .line 16
    .line 17
    invoke-static {p1}, LWf/b;->c(I)I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    iput p1, p0, LVf/a$a;->d:I
    :try_end_0
    .catch Ljava/lang/ArithmeticException; {:try_start_0 .. :try_end_0} :catch_1

    .line 22
    .line 23
    invoke-static {p1}, Ljava/lang/Integer;->lowestOneBit(I)I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    const/16 v1, 0x8

    .line 28
    .line 29
    invoke-static {v1, v0}, Ljava/lang/Math;->min(II)I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    :try_start_1
    div-int/2addr v1, v0

    .line 34
    iput v1, p0, LVf/a$a;->e:I

    .line 35
    .line 36
    div-int/2addr p1, v0

    .line 37
    iput p1, p0, LVf/a$a;->f:I
    :try_end_1
    .catch Ljava/lang/ArithmeticException; {:try_start_1 .. :try_end_1} :catch_0

    .line 38
    .line 39
    array-length p1, p2

    .line 40
    const/4 v0, 0x1

    .line 41
    sub-int/2addr p1, v0

    .line 42
    iput p1, p0, LVf/a$a;->c:I

    .line 43
    .line 44
    const/16 p1, 0x80

    .line 45
    .line 46
    new-array v1, p1, [B

    .line 47
    .line 48
    const/4 v2, -0x1

    .line 49
    invoke-static {v1, v2}, Ljava/util/Arrays;->fill([BB)V

    .line 50
    .line 51
    .line 52
    const/4 v3, 0x0

    .line 53
    move v4, v3

    .line 54
    :goto_0
    array-length v5, p2

    .line 55
    if-ge v4, v5, :cond_4

    .line 56
    .line 57
    aget-char v5, p2, v4

    .line 58
    .line 59
    if-ge v5, p1, :cond_0

    .line 60
    .line 61
    move v6, v0

    .line 62
    goto :goto_1

    .line 63
    :cond_0
    move v6, v3

    .line 64
    :goto_1
    if-eqz v6, :cond_3

    .line 65
    .line 66
    aget-byte v6, v1, v5

    .line 67
    .line 68
    if-ne v6, v2, :cond_1

    .line 69
    .line 70
    move v6, v0

    .line 71
    goto :goto_2

    .line 72
    :cond_1
    move v6, v3

    .line 73
    :goto_2
    if-eqz v6, :cond_2

    .line 74
    .line 75
    int-to-byte v6, v4

    .line 76
    aput-byte v6, v1, v5

    .line 77
    .line 78
    add-int/lit8 v4, v4, 0x1

    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 82
    .line 83
    invoke-static {v5}, Ljava/lang/Character;->valueOf(C)Ljava/lang/Character;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    const-string p2, "Duplicate character: %s"

    .line 92
    .line 93
    invoke-static {p2, p1}, LBd/c;->k(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    throw p0

    .line 101
    :cond_3
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 102
    .line 103
    invoke-static {v5}, Ljava/lang/Character;->valueOf(C)Ljava/lang/Character;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    const-string p2, "Non-ASCII character: %s"

    .line 112
    .line 113
    invoke-static {p2, p1}, LBd/c;->k(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    throw p0

    .line 121
    :cond_4
    iput-object v1, p0, LVf/a$a;->g:[B

    .line 122
    .line 123
    iget p1, p0, LVf/a$a;->e:I

    .line 124
    .line 125
    new-array p1, p1, [Z

    .line 126
    .line 127
    :goto_3
    iget p2, p0, LVf/a$a;->f:I

    .line 128
    .line 129
    if-ge v3, p2, :cond_5

    .line 130
    .line 131
    mul-int/lit8 p2, v3, 0x8

    .line 132
    .line 133
    iget v1, p0, LVf/a$a;->d:I

    .line 134
    .line 135
    sget-object v2, Ljava/math/RoundingMode;->CEILING:Ljava/math/RoundingMode;

    .line 136
    .line 137
    invoke-static {p2, v1}, LWf/b;->b(II)I

    .line 138
    .line 139
    .line 140
    move-result p2

    .line 141
    aput-boolean v0, p1, p2

    .line 142
    .line 143
    add-int/lit8 v3, v3, 0x1

    .line 144
    .line 145
    goto :goto_3

    .line 146
    :cond_5
    return-void

    .line 147
    :catch_0
    move-exception p0

    .line 148
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 149
    .line 150
    new-instance v0, Ljava/lang/String;

    .line 151
    .line 152
    invoke-direct {v0, p2}, Ljava/lang/String;-><init>([C)V

    .line 153
    .line 154
    .line 155
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 156
    .line 157
    .line 158
    move-result p2

    .line 159
    const-string v1, "Illegal alphabet "

    .line 160
    .line 161
    if-eqz p2, :cond_6

    .line 162
    .line 163
    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object p2

    .line 167
    goto :goto_4

    .line 168
    :cond_6
    new-instance p2, Ljava/lang/String;

    .line 169
    .line 170
    invoke-direct {p2, v1}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    .line 171
    .line 172
    .line 173
    :goto_4
    invoke-direct {p1, p2, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 174
    .line 175
    .line 176
    throw p1

    .line 177
    :catch_1
    move-exception p0

    .line 178
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 179
    .line 180
    array-length p2, p2

    .line 181
    const/16 v0, 0x23

    .line 182
    .line 183
    const-string v1, "Illegal alphabet length "

    .line 184
    .line 185
    invoke-static {v0, p2, v1}, LJ3/q;->b(IILjava/lang/String;)Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    move-result-object p2

    .line 189
    invoke-direct {p1, p2, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 190
    .line 191
    .line 192
    throw p1
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    instance-of v0, p1, LVf/a$a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, LVf/a$a;

    .line 6
    .line 7
    iget-object p0, p0, LVf/a$a;->b:[C

    .line 8
    .line 9
    iget-object p1, p1, LVf/a$a;->b:[C

    .line 10
    .line 11
    invoke-static {p0, p1}, Ljava/util/Arrays;->equals([C[C)Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    return p0

    .line 16
    :cond_0
    const/4 p0, 0x0

    .line 17
    return p0
.end method

.method public final hashCode()I
    .locals 0

    .line 1
    iget-object p0, p0, LVf/a$a;->b:[C

    .line 2
    .line 3
    invoke-static {p0}, Ljava/util/Arrays;->hashCode([C)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LVf/a$a;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method
