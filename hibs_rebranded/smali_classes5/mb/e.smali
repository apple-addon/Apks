.class public Lmb/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ldb/k;


# instance fields
.field public a:I

.field public b:I

.field public c:I

.field public d:I

.field public e:I

.field public f:Ljava/lang/String;

.field public g:I

.field public h:Ljava/lang/String;

.field public i:Ljava/lang/String;

.field public j:Ljava/lang/String;

.field public k:[Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lmb/e;->h:Ljava/lang/String;

    .line 6
    .line 7
    iput-object v0, p0, Lmb/e;->i:Ljava/lang/String;

    .line 8
    .line 9
    iput-object v0, p0, Lmb/e;->j:Ljava/lang/String;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    new-array v0, v0, [Ljava/lang/String;

    .line 13
    .line 14
    iput-object v0, p0, Lmb/e;->k:[Ljava/lang/String;

    .line 15
    .line 16
    return-void
.end method

.method public static r([BII)Ljava/lang/String;
    .locals 1

    .line 1
    rem-int/lit8 v0, p1, 0x2

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    add-int/lit8 p1, p1, 0x1

    .line 6
    .line 7
    :cond_0
    invoke-static {p0, p1, p2}, LNb/f;->b([BII)I

    .line 8
    .line 9
    .line 10
    move-result p2

    .line 11
    invoke-static {p0, p1, p2}, LNb/f;->d([BII)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method


# virtual methods
.method public final d()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lmb/e;->f:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final f()[Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lmb/e;->k:[Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public g([BII)I
    .locals 5

    .line 1
    invoke-static {p1, p2}, LFb/a;->a([BI)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iput v0, p0, Lmb/e;->a:I

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    const/4 v2, 0x3

    .line 9
    if-eq v0, v2, :cond_1

    .line 10
    .line 11
    if-ne v0, v1, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    new-instance p1, Ldb/x;

    .line 15
    .line 16
    new-instance p2, Ljava/lang/StringBuilder;

    .line 17
    .line 18
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 19
    .line 20
    .line 21
    const-string p3, "Version "

    .line 22
    .line 23
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    iget p3, p0, Lmb/e;->a:I

    .line 27
    .line 28
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    const-string p3, " referral not supported. Please report this to jcifs at samba dot org."

    .line 32
    .line 33
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    invoke-direct {p1, p2}, Ldb/x;-><init>(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    throw p1

    .line 44
    :cond_1
    :goto_0
    add-int/lit8 v0, p2, 0x2

    .line 45
    .line 46
    invoke-static {p1, v0}, LFb/a;->a([BI)I

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    iput v0, p0, Lmb/e;->b:I

    .line 51
    .line 52
    add-int/lit8 v0, p2, 0x4

    .line 53
    .line 54
    invoke-static {p1, v0}, LFb/a;->a([BI)I

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    iput v0, p0, Lmb/e;->c:I

    .line 59
    .line 60
    add-int/lit8 v0, p2, 0x6

    .line 61
    .line 62
    invoke-static {p1, v0}, LFb/a;->a([BI)I

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    iput v0, p0, Lmb/e;->d:I

    .line 67
    .line 68
    add-int/lit8 v0, p2, 0x8

    .line 69
    .line 70
    iget v3, p0, Lmb/e;->a:I

    .line 71
    .line 72
    if-ne v3, v2, :cond_7

    .line 73
    .line 74
    invoke-static {p1, v0}, LFb/a;->a([BI)I

    .line 75
    .line 76
    .line 77
    move-result v0

    .line 78
    iput v0, p0, Lmb/e;->e:I

    .line 79
    .line 80
    add-int/lit8 v0, p2, 0xa

    .line 81
    .line 82
    invoke-static {p1, v0}, LFb/a;->a([BI)I

    .line 83
    .line 84
    .line 85
    move-result v0

    .line 86
    iput v0, p0, Lmb/e;->g:I

    .line 87
    .line 88
    add-int/lit8 v0, p2, 0xc

    .line 89
    .line 90
    iget v1, p0, Lmb/e;->d:I

    .line 91
    .line 92
    and-int/lit8 v1, v1, 0x2

    .line 93
    .line 94
    if-nez v1, :cond_4

    .line 95
    .line 96
    invoke-static {p1, v0}, LFb/a;->a([BI)I

    .line 97
    .line 98
    .line 99
    move-result v0

    .line 100
    add-int/lit8 v1, p2, 0xe

    .line 101
    .line 102
    invoke-static {p1, v1}, LFb/a;->a([BI)I

    .line 103
    .line 104
    .line 105
    move-result v1

    .line 106
    add-int/lit8 v2, p2, 0x10

    .line 107
    .line 108
    invoke-static {p1, v2}, LFb/a;->a([BI)I

    .line 109
    .line 110
    .line 111
    move-result v2

    .line 112
    if-lez v0, :cond_2

    .line 113
    .line 114
    add-int/2addr v0, p2

    .line 115
    invoke-static {p1, v0, p3}, Lmb/e;->r([BII)Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    iput-object v0, p0, Lmb/e;->h:Ljava/lang/String;

    .line 120
    .line 121
    :cond_2
    if-lez v2, :cond_3

    .line 122
    .line 123
    add-int/2addr v2, p2

    .line 124
    invoke-static {p1, v2, p3}, Lmb/e;->r([BII)Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    iput-object v0, p0, Lmb/e;->i:Ljava/lang/String;

    .line 129
    .line 130
    :cond_3
    if-lez v1, :cond_8

    .line 131
    .line 132
    add-int/2addr p2, v1

    .line 133
    invoke-static {p1, p2, p3}, Lmb/e;->r([BII)Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object p1

    .line 137
    iput-object p1, p0, Lmb/e;->f:Ljava/lang/String;

    .line 138
    .line 139
    goto :goto_2

    .line 140
    :cond_4
    invoke-static {p1, v0}, LFb/a;->a([BI)I

    .line 141
    .line 142
    .line 143
    move-result v0

    .line 144
    add-int/lit8 v1, p2, 0xe

    .line 145
    .line 146
    invoke-static {p1, v1}, LFb/a;->a([BI)I

    .line 147
    .line 148
    .line 149
    move-result v1

    .line 150
    add-int/lit8 v2, p2, 0x10

    .line 151
    .line 152
    invoke-static {p1, v2}, LFb/a;->a([BI)I

    .line 153
    .line 154
    .line 155
    move-result v2

    .line 156
    if-lez v0, :cond_5

    .line 157
    .line 158
    add-int/2addr v0, p2

    .line 159
    invoke-static {p1, v0, p3}, Lmb/e;->r([BII)Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object v0

    .line 163
    iput-object v0, p0, Lmb/e;->j:Ljava/lang/String;

    .line 164
    .line 165
    :cond_5
    if-lez v2, :cond_8

    .line 166
    .line 167
    new-instance v0, Ljava/util/ArrayList;

    .line 168
    .line 169
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 170
    .line 171
    .line 172
    const/4 v3, 0x0

    .line 173
    :goto_1
    if-ge v3, v1, :cond_6

    .line 174
    .line 175
    add-int v4, p2, v2

    .line 176
    .line 177
    invoke-static {p1, v4, p3}, Lmb/e;->r([BII)Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object v4

    .line 181
    invoke-interface {v0, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 182
    .line 183
    .line 184
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 185
    .line 186
    .line 187
    move-result v4

    .line 188
    mul-int/lit8 v4, v4, 0x2

    .line 189
    .line 190
    add-int/lit8 v4, v4, 0x2

    .line 191
    .line 192
    add-int/2addr v2, v4

    .line 193
    add-int/lit8 v3, v3, 0x1

    .line 194
    .line 195
    goto :goto_1

    .line 196
    :cond_6
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 197
    .line 198
    .line 199
    move-result p1

    .line 200
    new-array p1, p1, [Ljava/lang/String;

    .line 201
    .line 202
    invoke-interface {v0, p1}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 203
    .line 204
    .line 205
    move-result-object p1

    .line 206
    check-cast p1, [Ljava/lang/String;

    .line 207
    .line 208
    iput-object p1, p0, Lmb/e;->k:[Ljava/lang/String;

    .line 209
    .line 210
    goto :goto_2

    .line 211
    :cond_7
    if-ne v3, v1, :cond_8

    .line 212
    .line 213
    invoke-static {p1, v0, p3}, Lmb/e;->r([BII)Ljava/lang/String;

    .line 214
    .line 215
    .line 216
    move-result-object p1

    .line 217
    iput-object p1, p0, Lmb/e;->i:Ljava/lang/String;

    .line 218
    .line 219
    :cond_8
    :goto_2
    iget p1, p0, Lmb/e;->b:I

    .line 220
    .line 221
    return p1
.end method

.method public final h()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lmb/e;->i:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final i()I
    .locals 1

    .line 1
    iget v0, p0, Lmb/e;->e:I

    .line 2
    .line 3
    return v0
.end method

.method public final k()I
    .locals 1

    .line 1
    iget v0, p0, Lmb/e;->d:I

    .line 2
    .line 3
    return v0
.end method

.method public final l()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lmb/e;->h:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final m()I
    .locals 1

    .line 1
    iget v0, p0, Lmb/e;->c:I

    .line 2
    .line 3
    return v0
.end method

.method public final n()I
    .locals 1

    .line 1
    iget v0, p0, Lmb/e;->b:I

    .line 2
    .line 3
    return v0
.end method

.method public final o()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lmb/e;->j:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final p()I
    .locals 1

    .line 1
    iget v0, p0, Lmb/e;->g:I

    .line 2
    .line 3
    return v0
.end method

.method public final q()I
    .locals 1

    .line 1
    iget v0, p0, Lmb/e;->a:I

    .line 2
    .line 3
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/String;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v2, "Referral[version="

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    iget v2, p0, Lmb/e;->a:I

    .line 14
    .line 15
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    const-string v2, ",size="

    .line 19
    .line 20
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    iget v2, p0, Lmb/e;->b:I

    .line 24
    .line 25
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    const-string v2, ",serverType="

    .line 29
    .line 30
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    iget v2, p0, Lmb/e;->c:I

    .line 34
    .line 35
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    const-string v2, ",flags="

    .line 39
    .line 40
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    iget v2, p0, Lmb/e;->d:I

    .line 44
    .line 45
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    const-string v2, ",proximity="

    .line 49
    .line 50
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    iget v2, p0, Lmb/e;->e:I

    .line 54
    .line 55
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    const-string v2, ",ttl="

    .line 59
    .line 60
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    iget v2, p0, Lmb/e;->g:I

    .line 64
    .line 65
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    const-string v2, ",path="

    .line 69
    .line 70
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    iget-object v2, p0, Lmb/e;->h:Ljava/lang/String;

    .line 74
    .line 75
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    const-string v2, ",altPath="

    .line 79
    .line 80
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    iget-object v2, p0, Lmb/e;->f:Ljava/lang/String;

    .line 84
    .line 85
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    const-string v2, ",node="

    .line 89
    .line 90
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    iget-object v2, p0, Lmb/e;->i:Ljava/lang/String;

    .line 94
    .line 95
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    const-string v2, "]"

    .line 99
    .line 100
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v1

    .line 107
    invoke-direct {v0, v1}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    return-object v0
.end method
