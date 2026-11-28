.class public LBb/f;
.super Lvb/d;
.source "SourceFile"

# interfaces
.implements Llb/m;


# static fields
.field public static final R8:Lorg/slf4j/Logger;


# instance fields
.field public C2:I

.field public I2:I

.field public I4:Ldb/n;

.field public R4:Z

.field public V2:I

.field public V3:J

.field public b4:[LBb/c;

.field public h3:I

.field public h4:[B

.field public h5:I

.field public h6:I

.field public p2:I

.field public q2:I

.field public q3:J

.field public x2:[B

.field public y2:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, LBb/f;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/slf4j/LoggerFactory;->getLogger(Ljava/lang/Class;)Lorg/slf4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, LBb/f;->R8:Lorg/slf4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Ldb/i;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lvb/d;-><init>(Ldb/i;)V

    .line 2
    .line 3
    .line 4
    const/16 p1, 0x10

    .line 5
    .line 6
    new-array p1, p1, [B

    .line 7
    .line 8
    iput-object p1, p0, LBb/f;->x2:[B

    .line 9
    .line 10
    const/4 p1, -0x1

    .line 11
    iput p1, p0, LBb/f;->h5:I

    .line 12
    .line 13
    iput p1, p0, LBb/f;->h6:I

    .line 14
    .line 15
    return-void
.end method

.method public static b1(LBb/e;LBb/a;)Z
    .locals 7

    .line 1
    invoke-virtual {p1}, LBb/a;->d()[I

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_7

    .line 7
    .line 8
    invoke-virtual {p1}, LBb/a;->d()[I

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    array-length v0, v0

    .line 13
    const/4 v2, 0x1

    .line 14
    if-eq v0, v2, :cond_0

    .line 15
    .line 16
    goto :goto_2

    .line 17
    :cond_0
    invoke-virtual {p0}, LBb/e;->i1()[LBb/b;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    array-length v0, p0

    .line 22
    const/4 v3, 0x0

    .line 23
    const/4 v4, 0x0

    .line 24
    :goto_0
    if-ge v4, v0, :cond_2

    .line 25
    .line 26
    aget-object v5, p0, v4

    .line 27
    .line 28
    instance-of v6, v5, LBb/a;

    .line 29
    .line 30
    if-eqz v6, :cond_1

    .line 31
    .line 32
    check-cast v5, LBb/a;

    .line 33
    .line 34
    move-object v3, v5

    .line 35
    :cond_1
    add-int/lit8 v4, v4, 0x1

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_2
    if-nez v3, :cond_3

    .line 39
    .line 40
    return v1

    .line 41
    :cond_3
    invoke-virtual {v3}, LBb/a;->d()[I

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    array-length v0, p0

    .line 46
    const/4 v3, 0x0

    .line 47
    const/4 v4, 0x0

    .line 48
    :goto_1
    if-ge v3, v0, :cond_5

    .line 49
    .line 50
    aget v5, p0, v3

    .line 51
    .line 52
    invoke-virtual {p1}, LBb/a;->d()[I

    .line 53
    .line 54
    .line 55
    move-result-object v6

    .line 56
    aget v6, v6, v1

    .line 57
    .line 58
    if-ne v5, v6, :cond_4

    .line 59
    .line 60
    const/4 v4, 0x1

    .line 61
    :cond_4
    add-int/lit8 v3, v3, 0x1

    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_5
    if-nez v4, :cond_6

    .line 65
    .line 66
    sget-object p0, LBb/f;->R8:Lorg/slf4j/Logger;

    .line 67
    .line 68
    const-string p1, "Server returned invalid cipher selection"

    .line 69
    .line 70
    invoke-interface {p0, p1}, Lorg/slf4j/Logger;->error(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    return v1

    .line 74
    :cond_6
    return v2

    .line 75
    :cond_7
    :goto_2
    sget-object p0, LBb/f;->R8:Lorg/slf4j/Logger;

    .line 76
    .line 77
    const-string p1, "Server returned no cipher selection"

    .line 78
    .line 79
    invoke-interface {p0, p1}, Lorg/slf4j/Logger;->error(Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    return v1
.end method

.method public static d1(LBb/e;LBb/d;)Z
    .locals 7

    .line 1
    invoke-virtual {p1}, LBb/d;->d()[I

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_7

    .line 7
    .line 8
    invoke-virtual {p1}, LBb/d;->d()[I

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    array-length v0, v0

    .line 13
    const/4 v2, 0x1

    .line 14
    if-eq v0, v2, :cond_0

    .line 15
    .line 16
    goto :goto_2

    .line 17
    :cond_0
    invoke-virtual {p0}, LBb/e;->i1()[LBb/b;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    array-length v0, p0

    .line 22
    const/4 v3, 0x0

    .line 23
    const/4 v4, 0x0

    .line 24
    :goto_0
    if-ge v4, v0, :cond_2

    .line 25
    .line 26
    aget-object v5, p0, v4

    .line 27
    .line 28
    instance-of v6, v5, LBb/d;

    .line 29
    .line 30
    if-eqz v6, :cond_1

    .line 31
    .line 32
    check-cast v5, LBb/d;

    .line 33
    .line 34
    move-object v3, v5

    .line 35
    :cond_1
    add-int/lit8 v4, v4, 0x1

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_2
    if-nez v3, :cond_3

    .line 39
    .line 40
    return v1

    .line 41
    :cond_3
    invoke-virtual {v3}, LBb/d;->d()[I

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    array-length v0, p0

    .line 46
    const/4 v3, 0x0

    .line 47
    const/4 v4, 0x0

    .line 48
    :goto_1
    if-ge v3, v0, :cond_5

    .line 49
    .line 50
    aget v5, p0, v3

    .line 51
    .line 52
    invoke-virtual {p1}, LBb/d;->d()[I

    .line 53
    .line 54
    .line 55
    move-result-object v6

    .line 56
    aget v6, v6, v1

    .line 57
    .line 58
    if-ne v5, v6, :cond_4

    .line 59
    .line 60
    const/4 v4, 0x1

    .line 61
    :cond_4
    add-int/lit8 v3, v3, 0x1

    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_5
    if-nez v4, :cond_6

    .line 65
    .line 66
    sget-object p0, LBb/f;->R8:Lorg/slf4j/Logger;

    .line 67
    .line 68
    const-string p1, "Server returned invalid hash selection"

    .line 69
    .line 70
    invoke-interface {p0, p1}, Lorg/slf4j/Logger;->error(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    return v1

    .line 74
    :cond_6
    return v2

    .line 75
    :cond_7
    :goto_2
    sget-object p0, LBb/f;->R8:Lorg/slf4j/Logger;

    .line 76
    .line 77
    const-string p1, "Server returned no hash selection"

    .line 78
    .line 79
    invoke-interface {p0, p1}, Lorg/slf4j/Logger;->error(Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    return v1
.end method

.method public static e1(I)LBb/c;
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eq p0, v0, :cond_1

    .line 3
    .line 4
    const/4 v0, 0x2

    .line 5
    if-eq p0, v0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x0

    .line 8
    return-object p0

    .line 9
    :cond_0
    new-instance p0, LBb/a;

    .line 10
    .line 11
    invoke-direct {p0}, LBb/a;-><init>()V

    .line 12
    .line 13
    .line 14
    return-object p0

    .line 15
    :cond_1
    new-instance p0, LBb/d;

    .line 16
    .line 17
    invoke-direct {p0}, LBb/d;-><init>()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method


# virtual methods
.method public C()Z
    .locals 1

    .line 1
    iget v0, p0, LBb/f;->p2:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, 0x2

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    return v0
.end method

.method public L()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lvb/b;->u0()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public M0([BI)I
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Llb/h;
        }
    .end annotation

    .line 1
    invoke-static {p1, p2}, LFb/a;->a([BI)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/16 v1, 0x41

    .line 6
    .line 7
    if-ne v0, v1, :cond_5

    .line 8
    .line 9
    add-int/lit8 v0, p2, 0x2

    .line 10
    .line 11
    invoke-static {p1, v0}, LFb/a;->a([BI)I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    iput v0, p0, LBb/f;->p2:I

    .line 16
    .line 17
    add-int/lit8 v0, p2, 0x4

    .line 18
    .line 19
    invoke-static {p1, v0}, LFb/a;->a([BI)I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    iput v0, p0, LBb/f;->q2:I

    .line 24
    .line 25
    add-int/lit8 v0, p2, 0x6

    .line 26
    .line 27
    invoke-static {p1, v0}, LFb/a;->a([BI)I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    add-int/lit8 v1, p2, 0x8

    .line 32
    .line 33
    iget-object v2, p0, LBb/f;->x2:[B

    .line 34
    .line 35
    const/16 v3, 0x10

    .line 36
    .line 37
    const/4 v4, 0x0

    .line 38
    invoke-static {p1, v1, v2, v4, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 39
    .line 40
    .line 41
    add-int/lit8 v1, p2, 0x18

    .line 42
    .line 43
    invoke-static {p1, v1}, LFb/a;->b([BI)I

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    iput v1, p0, LBb/f;->y2:I

    .line 48
    .line 49
    add-int/lit8 v1, p2, 0x1c

    .line 50
    .line 51
    invoke-static {p1, v1}, LFb/a;->b([BI)I

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    iput v1, p0, LBb/f;->I2:I

    .line 56
    .line 57
    add-int/lit8 v1, p2, 0x20

    .line 58
    .line 59
    invoke-static {p1, v1}, LFb/a;->b([BI)I

    .line 60
    .line 61
    .line 62
    move-result v1

    .line 63
    iput v1, p0, LBb/f;->V2:I

    .line 64
    .line 65
    add-int/lit8 v1, p2, 0x24

    .line 66
    .line 67
    invoke-static {p1, v1}, LFb/a;->b([BI)I

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    iput v1, p0, LBb/f;->h3:I

    .line 72
    .line 73
    add-int/lit8 v1, p2, 0x28

    .line 74
    .line 75
    invoke-static {p1, v1}, LFb/a;->d([BI)J

    .line 76
    .line 77
    .line 78
    move-result-wide v1

    .line 79
    iput-wide v1, p0, LBb/f;->q3:J

    .line 80
    .line 81
    add-int/lit8 v1, p2, 0x30

    .line 82
    .line 83
    invoke-static {p1, v1}, LFb/a;->d([BI)J

    .line 84
    .line 85
    .line 86
    move-result-wide v1

    .line 87
    iput-wide v1, p0, LBb/f;->V3:J

    .line 88
    .line 89
    add-int/lit8 v1, p2, 0x38

    .line 90
    .line 91
    invoke-static {p1, v1}, LFb/a;->a([BI)I

    .line 92
    .line 93
    .line 94
    move-result v1

    .line 95
    add-int/lit8 v2, p2, 0x3a

    .line 96
    .line 97
    invoke-static {p1, v2}, LFb/a;->a([BI)I

    .line 98
    .line 99
    .line 100
    move-result v2

    .line 101
    add-int/lit8 v3, p2, 0x3c

    .line 102
    .line 103
    invoke-static {p1, v3}, LFb/a;->b([BI)I

    .line 104
    .line 105
    .line 106
    move-result v3

    .line 107
    add-int/lit8 v5, p2, 0x40

    .line 108
    .line 109
    invoke-virtual {p0}, Lvb/b;->A0()I

    .line 110
    .line 111
    .line 112
    move-result v6

    .line 113
    add-int/2addr v1, v6

    .line 114
    add-int v7, v1, v2

    .line 115
    .line 116
    array-length v8, p1

    .line 117
    if-ge v7, v8, :cond_0

    .line 118
    .line 119
    new-array v7, v2, [B

    .line 120
    .line 121
    iput-object v7, p0, LBb/f;->h4:[B

    .line 122
    .line 123
    invoke-static {p1, v1, v7, v4, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 124
    .line 125
    .line 126
    add-int/2addr v5, v2

    .line 127
    :cond_0
    sub-int v1, v5, v6

    .line 128
    .line 129
    rem-int/lit8 v1, v1, 0x8

    .line 130
    .line 131
    add-int/2addr v5, v1

    .line 132
    iget v1, p0, LBb/f;->q2:I

    .line 133
    .line 134
    const/16 v2, 0x311

    .line 135
    .line 136
    if-ne v1, v2, :cond_4

    .line 137
    .line 138
    if-eqz v3, :cond_4

    .line 139
    .line 140
    if-eqz v0, :cond_4

    .line 141
    .line 142
    invoke-virtual {p0}, Lvb/b;->A0()I

    .line 143
    .line 144
    .line 145
    move-result v1

    .line 146
    add-int/2addr v1, v3

    .line 147
    new-array v2, v0, [LBb/c;

    .line 148
    .line 149
    :goto_0
    if-ge v4, v0, :cond_3

    .line 150
    .line 151
    invoke-static {p1, v1}, LFb/a;->a([BI)I

    .line 152
    .line 153
    .line 154
    move-result v3

    .line 155
    add-int/lit8 v6, v1, 0x2

    .line 156
    .line 157
    invoke-static {p1, v6}, LFb/a;->a([BI)I

    .line 158
    .line 159
    .line 160
    move-result v6

    .line 161
    add-int/lit8 v1, v1, 0x8

    .line 162
    .line 163
    invoke-static {v3}, LBb/f;->e1(I)LBb/c;

    .line 164
    .line 165
    .line 166
    move-result-object v3

    .line 167
    if-eqz v3, :cond_1

    .line 168
    .line 169
    invoke-interface {v3, p1, v1, v6}, Ldb/k;->g([BII)I

    .line 170
    .line 171
    .line 172
    aput-object v3, v2, v4

    .line 173
    .line 174
    :cond_1
    add-int/2addr v1, v6

    .line 175
    add-int/lit8 v3, v0, -0x1

    .line 176
    .line 177
    if-eq v4, v3, :cond_2

    .line 178
    .line 179
    invoke-virtual {p0, v1}, Lvb/b;->L0(I)I

    .line 180
    .line 181
    .line 182
    move-result v3

    .line 183
    add-int/2addr v1, v3

    .line 184
    :cond_2
    add-int/lit8 v4, v4, 0x1

    .line 185
    .line 186
    goto :goto_0

    .line 187
    :cond_3
    iput-object v2, p0, LBb/f;->b4:[LBb/c;

    .line 188
    .line 189
    invoke-static {v5, v1}, Ljava/lang/Math;->max(II)I

    .line 190
    .line 191
    .line 192
    move-result p1

    .line 193
    sub-int/2addr p1, p2

    .line 194
    return p1

    .line 195
    :cond_4
    sub-int/2addr v5, p2

    .line 196
    return v5

    .line 197
    :cond_5
    new-instance p1, Llb/h;

    .line 198
    .line 199
    const-string p2, "Structure size is not 65"

    .line 200
    .line 201
    invoke-direct {p1, p2}, Llb/h;-><init>(Ljava/lang/String;)V

    .line 202
    .line 203
    .line 204
    throw p1
.end method

.method public Q(LOb/e;)V
    .locals 0

    .line 1
    return-void
.end method

.method public S(Ldb/d;Llb/l;)Z
    .locals 9

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0}, Lvb/d;->n0()Z

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    const/4 v2, 0x0

    .line 7
    if-eqz v1, :cond_b

    .line 8
    .line 9
    invoke-virtual {p0}, Lvb/b;->G0()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    goto/16 :goto_3

    .line 16
    .line 17
    :cond_0
    invoke-interface {p2}, Llb/l;->h()Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_1

    .line 22
    .line 23
    invoke-virtual {p0}, LBb/f;->d()Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-nez v1, :cond_1

    .line 28
    .line 29
    sget-object p1, LBb/f;->R8:Lorg/slf4j/Logger;

    .line 30
    .line 31
    const-string p2, "Signing is enforced but server does not allow it"

    .line 32
    .line 33
    invoke-interface {p1, p2}, Lorg/slf4j/Logger;->error(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    return v2

    .line 37
    :cond_1
    invoke-virtual {p0}, LBb/f;->h1()I

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    const/16 v3, 0x2ff

    .line 42
    .line 43
    if-ne v1, v3, :cond_2

    .line 44
    .line 45
    sget-object p1, LBb/f;->R8:Lorg/slf4j/Logger;

    .line 46
    .line 47
    const-string p2, "Server returned ANY dialect"

    .line 48
    .line 49
    invoke-interface {p1, p2}, Lorg/slf4j/Logger;->error(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    return v2

    .line 53
    :cond_2
    check-cast p2, LBb/e;

    .line 54
    .line 55
    invoke-static {}, Ldb/n;->values()[Ldb/n;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    array-length v3, v1

    .line 60
    const/4 v4, 0x0

    .line 61
    const/4 v5, 0x0

    .line 62
    :goto_0
    if-ge v5, v3, :cond_5

    .line 63
    .line 64
    aget-object v6, v1, v5

    .line 65
    .line 66
    invoke-virtual {v6}, Ldb/n;->d()Z

    .line 67
    .line 68
    .line 69
    move-result v7

    .line 70
    if-nez v7, :cond_3

    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_3
    invoke-virtual {v6}, Ldb/n;->c()I

    .line 74
    .line 75
    .line 76
    move-result v7

    .line 77
    invoke-virtual {p0}, LBb/f;->h1()I

    .line 78
    .line 79
    .line 80
    move-result v8

    .line 81
    if-ne v7, v8, :cond_4

    .line 82
    .line 83
    move-object v4, v6

    .line 84
    :cond_4
    :goto_1
    add-int/2addr v5, v0

    .line 85
    goto :goto_0

    .line 86
    :cond_5
    if-nez v4, :cond_6

    .line 87
    .line 88
    sget-object p1, LBb/f;->R8:Lorg/slf4j/Logger;

    .line 89
    .line 90
    const-string p2, "Server returned an unknown dialect"

    .line 91
    .line 92
    invoke-interface {p1, p2}, Lorg/slf4j/Logger;->error(Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    return v2

    .line 96
    :cond_6
    invoke-virtual {p0}, Lvb/b;->t0()Ldb/i;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    invoke-interface {v1}, Ldb/i;->k()Ldb/n;

    .line 101
    .line 102
    .line 103
    move-result-object v1

    .line 104
    invoke-virtual {v4, v1}, Ldb/n;->a(Ldb/n;)Z

    .line 105
    .line 106
    .line 107
    move-result v1

    .line 108
    if-eqz v1, :cond_a

    .line 109
    .line 110
    invoke-virtual {p0}, Lvb/b;->t0()Ldb/i;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    invoke-interface {v1}, Ldb/i;->n0()Ldb/n;

    .line 115
    .line 116
    .line 117
    move-result-object v1

    .line 118
    invoke-virtual {v4, v1}, Ldb/n;->b(Ldb/n;)Z

    .line 119
    .line 120
    .line 121
    move-result v1

    .line 122
    if-nez v1, :cond_7

    .line 123
    .line 124
    goto :goto_2

    .line 125
    :cond_7
    iput-object v4, p0, LBb/f;->I4:Ldb/n;

    .line 126
    .line 127
    invoke-virtual {p2}, LBb/e;->f1()I

    .line 128
    .line 129
    .line 130
    move-result v1

    .line 131
    iget v3, p0, LBb/f;->y2:I

    .line 132
    .line 133
    and-int/2addr v1, v3

    .line 134
    iput v1, p0, LBb/f;->C2:I

    .line 135
    .line 136
    and-int/lit8 v1, v1, 0x40

    .line 137
    .line 138
    if-eqz v1, :cond_8

    .line 139
    .line 140
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 141
    .line 142
    .line 143
    move-result-object v1

    .line 144
    invoke-interface {v1}, Ldb/i;->o()Z

    .line 145
    .line 146
    .line 147
    move-result v1

    .line 148
    iput-boolean v1, p0, LBb/f;->R4:Z

    .line 149
    .line 150
    :cond_8
    iget-object v1, p0, LBb/f;->I4:Ldb/n;

    .line 151
    .line 152
    sget-object v3, Ldb/n;->h:Ldb/n;

    .line 153
    .line 154
    invoke-virtual {v1, v3}, Ldb/n;->a(Ldb/n;)Z

    .line 155
    .line 156
    .line 157
    move-result v1

    .line 158
    if-eqz v1, :cond_9

    .line 159
    .line 160
    iget v1, p0, LBb/f;->C2:I

    .line 161
    .line 162
    invoke-virtual {p0, p2, v1}, LBb/f;->c1(LBb/e;I)Z

    .line 163
    .line 164
    .line 165
    move-result p2

    .line 166
    if-nez p2, :cond_9

    .line 167
    .line 168
    return v2

    .line 169
    :cond_9
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 170
    .line 171
    .line 172
    move-result-object p2

    .line 173
    invoke-interface {p2}, Ldb/i;->g()I

    .line 174
    .line 175
    .line 176
    move-result p2

    .line 177
    add-int/lit8 v1, p2, -0x50

    .line 178
    .line 179
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 180
    .line 181
    .line 182
    move-result-object v2

    .line 183
    invoke-interface {v2}, Ldb/i;->getReceiveBufferSize()I

    .line 184
    .line 185
    .line 186
    move-result v2

    .line 187
    iget v3, p0, LBb/f;->V2:I

    .line 188
    .line 189
    invoke-static {v2, v3}, Ljava/lang/Math;->min(II)I

    .line 190
    .line 191
    .line 192
    move-result v2

    .line 193
    invoke-static {v1, v2}, Ljava/lang/Math;->min(II)I

    .line 194
    .line 195
    .line 196
    move-result v1

    .line 197
    and-int/lit8 v1, v1, -0x8

    .line 198
    .line 199
    iput v1, p0, LBb/f;->V2:I

    .line 200
    .line 201
    add-int/lit8 v1, p2, -0x70

    .line 202
    .line 203
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 204
    .line 205
    .line 206
    move-result-object p1

    .line 207
    invoke-interface {p1}, Ldb/i;->getSendBufferSize()I

    .line 208
    .line 209
    .line 210
    move-result p1

    .line 211
    iget v2, p0, LBb/f;->h3:I

    .line 212
    .line 213
    invoke-static {p1, v2}, Ljava/lang/Math;->min(II)I

    .line 214
    .line 215
    .line 216
    move-result p1

    .line 217
    invoke-static {v1, p1}, Ljava/lang/Math;->min(II)I

    .line 218
    .line 219
    .line 220
    move-result p1

    .line 221
    and-int/lit8 p1, p1, -0x8

    .line 222
    .line 223
    iput p1, p0, LBb/f;->h3:I

    .line 224
    .line 225
    add-int/lit16 p2, p2, -0x200

    .line 226
    .line 227
    iget p1, p0, LBb/f;->I2:I

    .line 228
    .line 229
    invoke-static {p2, p1}, Ljava/lang/Math;->min(II)I

    .line 230
    .line 231
    .line 232
    move-result p1

    .line 233
    and-int/lit8 p1, p1, -0x8

    .line 234
    .line 235
    iput p1, p0, LBb/f;->I2:I

    .line 236
    .line 237
    return v0

    .line 238
    :cond_a
    :goto_2
    sget-object p1, LBb/f;->R8:Lorg/slf4j/Logger;

    .line 239
    .line 240
    invoke-virtual {p0}, Lvb/b;->t0()Ldb/i;

    .line 241
    .line 242
    .line 243
    move-result-object p2

    .line 244
    invoke-interface {p2}, Ldb/i;->k()Ldb/n;

    .line 245
    .line 246
    .line 247
    move-result-object p2

    .line 248
    invoke-virtual {p0}, Lvb/b;->t0()Ldb/i;

    .line 249
    .line 250
    .line 251
    move-result-object v1

    .line 252
    invoke-interface {v1}, Ldb/i;->n0()Ldb/n;

    .line 253
    .line 254
    .line 255
    move-result-object v1

    .line 256
    const/4 v3, 0x3

    .line 257
    new-array v3, v3, [Ljava/lang/Object;

    .line 258
    .line 259
    aput-object v4, v3, v2

    .line 260
    .line 261
    aput-object p2, v3, v0

    .line 262
    .line 263
    const/4 p2, 0x2

    .line 264
    aput-object v1, v3, p2

    .line 265
    .line 266
    const-string p2, "Server selected an disallowed dialect version %s (min: %s max: %s)"

    .line 267
    .line 268
    invoke-static {p2, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 269
    .line 270
    .line 271
    move-result-object p2

    .line 272
    invoke-interface {p1, p2}, Lorg/slf4j/Logger;->error(Ljava/lang/String;)V

    .line 273
    .line 274
    .line 275
    :cond_b
    :goto_3
    return v2
.end method

.method public T()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, LBb/f;->C()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public W(I)Z
    .locals 1

    .line 1
    iget v0, p0, LBb/f;->C2:I

    .line 2
    .line 3
    and-int/2addr v0, p1

    .line 4
    if-ne v0, p1, :cond_0

    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 p1, 0x0

    .line 9
    :goto_0
    return p1
.end method

.method public W0([BI)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public final c1(LBb/e;I)Z
    .locals 10

    .line 1
    iget-object v0, p0, LBb/f;->b4:[LBb/c;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_c

    .line 5
    .line 6
    array-length v2, v0

    .line 7
    if-nez v2, :cond_0

    .line 8
    .line 9
    goto/16 :goto_2

    .line 10
    .line 11
    :cond_0
    array-length v2, v0

    .line 12
    const/4 v3, 0x0

    .line 13
    const/4 v4, 0x0

    .line 14
    const/4 v5, 0x0

    .line 15
    :goto_0
    const/4 v6, 0x1

    .line 16
    if-ge v3, v2, :cond_8

    .line 17
    .line 18
    aget-object v7, v0, v3

    .line 19
    .line 20
    if-nez v7, :cond_1

    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_1
    const/4 v8, 0x2

    .line 24
    if-nez v5, :cond_3

    .line 25
    .line 26
    invoke-interface {v7}, LBb/c;->c()I

    .line 27
    .line 28
    .line 29
    move-result v9

    .line 30
    if-ne v9, v8, :cond_3

    .line 31
    .line 32
    check-cast v7, LBb/a;

    .line 33
    .line 34
    invoke-static {p1, v7}, LBb/f;->b1(LBb/e;LBb/a;)Z

    .line 35
    .line 36
    .line 37
    move-result v5

    .line 38
    if-nez v5, :cond_2

    .line 39
    .line 40
    return v1

    .line 41
    :cond_2
    invoke-virtual {v7}, LBb/a;->d()[I

    .line 42
    .line 43
    .line 44
    move-result-object v5

    .line 45
    aget v5, v5, v1

    .line 46
    .line 47
    iput v5, p0, LBb/f;->h5:I

    .line 48
    .line 49
    iput-boolean v6, p0, LBb/f;->R4:Z

    .line 50
    .line 51
    const/4 v5, 0x1

    .line 52
    goto :goto_1

    .line 53
    :cond_3
    invoke-interface {v7}, LBb/c;->c()I

    .line 54
    .line 55
    .line 56
    move-result v9

    .line 57
    if-ne v9, v8, :cond_4

    .line 58
    .line 59
    sget-object p1, LBb/f;->R8:Lorg/slf4j/Logger;

    .line 60
    .line 61
    const-string p2, "Multiple encryption negotiate contexts"

    .line 62
    .line 63
    invoke-interface {p1, p2}, Lorg/slf4j/Logger;->error(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    return v1

    .line 67
    :cond_4
    if-nez v4, :cond_6

    .line 68
    .line 69
    invoke-interface {v7}, LBb/c;->c()I

    .line 70
    .line 71
    .line 72
    move-result v8

    .line 73
    if-ne v8, v6, :cond_6

    .line 74
    .line 75
    check-cast v7, LBb/d;

    .line 76
    .line 77
    invoke-static {p1, v7}, LBb/f;->d1(LBb/e;LBb/d;)Z

    .line 78
    .line 79
    .line 80
    move-result v4

    .line 81
    if-nez v4, :cond_5

    .line 82
    .line 83
    return v1

    .line 84
    :cond_5
    invoke-virtual {v7}, LBb/d;->d()[I

    .line 85
    .line 86
    .line 87
    move-result-object v4

    .line 88
    aget v4, v4, v1

    .line 89
    .line 90
    iput v4, p0, LBb/f;->h6:I

    .line 91
    .line 92
    const/4 v4, 0x1

    .line 93
    goto :goto_1

    .line 94
    :cond_6
    invoke-interface {v7}, LBb/c;->c()I

    .line 95
    .line 96
    .line 97
    move-result v7

    .line 98
    if-ne v7, v6, :cond_7

    .line 99
    .line 100
    sget-object p1, LBb/f;->R8:Lorg/slf4j/Logger;

    .line 101
    .line 102
    const-string p2, "Multiple preauth negotiate contexts"

    .line 103
    .line 104
    invoke-interface {p1, p2}, Lorg/slf4j/Logger;->error(Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    return v1

    .line 108
    :cond_7
    :goto_1
    add-int/lit8 v3, v3, 0x1

    .line 109
    .line 110
    goto :goto_0

    .line 111
    :cond_8
    if-nez v4, :cond_9

    .line 112
    .line 113
    sget-object p1, LBb/f;->R8:Lorg/slf4j/Logger;

    .line 114
    .line 115
    const-string p2, "Missing preauth negotiate context"

    .line 116
    .line 117
    invoke-interface {p1, p2}, Lorg/slf4j/Logger;->error(Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    return v1

    .line 121
    :cond_9
    if-nez v5, :cond_a

    .line 122
    .line 123
    and-int/lit8 p1, p2, 0x40

    .line 124
    .line 125
    if-eqz p1, :cond_a

    .line 126
    .line 127
    sget-object p1, LBb/f;->R8:Lorg/slf4j/Logger;

    .line 128
    .line 129
    const-string p2, "Missing encryption negotiate context"

    .line 130
    .line 131
    invoke-interface {p1, p2}, Lorg/slf4j/Logger;->error(Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    return v1

    .line 135
    :cond_a
    if-nez v5, :cond_b

    .line 136
    .line 137
    sget-object p1, LBb/f;->R8:Lorg/slf4j/Logger;

    .line 138
    .line 139
    const-string p2, "No encryption support"

    .line 140
    .line 141
    invoke-interface {p1, p2}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 142
    .line 143
    .line 144
    :cond_b
    return v6

    .line 145
    :cond_c
    :goto_2
    sget-object p1, LBb/f;->R8:Lorg/slf4j/Logger;

    .line 146
    .line 147
    const-string p2, "Response lacks negotiate contexts"

    .line 148
    .line 149
    invoke-interface {p1, p2}, Lorg/slf4j/Logger;->error(Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    return v1
.end method

.method public d()Z
    .locals 2

    .line 1
    iget v0, p0, LBb/f;->p2:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    and-int/2addr v0, v1

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v1, 0x0

    .line 9
    :goto_0
    return v1
.end method

.method public final f1()I
    .locals 1

    .line 1
    iget v0, p0, LBb/f;->y2:I

    .line 2
    .line 3
    return v0
.end method

.method public g()I
    .locals 1

    .line 1
    invoke-virtual {p0}, LBb/f;->i1()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public final g1()I
    .locals 1

    .line 1
    iget v0, p0, LBb/f;->C2:I

    .line 2
    .line 3
    return v0
.end method

.method public getReceiveBufferSize()I
    .locals 1

    .line 1
    iget v0, p0, LBb/f;->V2:I

    .line 2
    .line 3
    return v0
.end method

.method public getSendBufferSize()I
    .locals 1

    .line 1
    iget v0, p0, LBb/f;->h3:I

    .line 2
    .line 3
    return v0
.end method

.method public h1()I
    .locals 1

    .line 1
    iget v0, p0, LBb/f;->q2:I

    .line 2
    .line 3
    return v0
.end method

.method public i1()I
    .locals 1

    .line 1
    iget v0, p0, LBb/f;->I2:I

    .line 2
    .line 3
    return v0
.end method

.method public j1()[LBb/c;
    .locals 1

    .line 1
    iget-object v0, p0, LBb/f;->b4:[LBb/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public k1()[B
    .locals 1

    .line 1
    iget-object v0, p0, LBb/f;->h4:[B

    .line 2
    .line 3
    return-object v0
.end method

.method public l(Llb/b;)V
    .locals 0

    .line 1
    return-void
.end method

.method public l1()I
    .locals 1

    .line 1
    iget v0, p0, LBb/f;->p2:I

    .line 2
    .line 3
    return v0
.end method

.method public m(Ldb/d;Z)Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Lvb/b;->t0()Ldb/i;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p2, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method public m0()Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Lvb/b;->t0()Ldb/i;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ldb/i;->p0()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    invoke-virtual {p0, v0}, LBb/f;->W(I)Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    :goto_0
    return v0
.end method

.method public m1()I
    .locals 1

    .line 1
    iget v0, p0, LBb/f;->h5:I

    .line 2
    .line 3
    return v0
.end method

.method public n1()I
    .locals 1

    .line 1
    iget v0, p0, LBb/f;->h6:I

    .line 2
    .line 3
    return v0
.end method

.method public o1()[B
    .locals 1

    .line 1
    iget-object v0, p0, LBb/f;->x2:[B

    .line 2
    .line 3
    return-object v0
.end method

.method public p1()J
    .locals 2

    .line 1
    iget-wide v0, p0, LBb/f;->V3:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public q()Ldb/n;
    .locals 1

    .line 1
    iget-object v0, p0, LBb/f;->I4:Ldb/n;

    .line 2
    .line 3
    return-object v0
.end method

.method public q1()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LBb/f;->R4:Z

    .line 2
    .line 3
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 5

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
    const-string v2, "Smb2NegotiateResponse["

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-super {p0}, Lvb/b;->toString()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    const-string v2, ",dialectRevision="

    .line 21
    .line 22
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    iget v2, p0, LBb/f;->q2:I

    .line 26
    .line 27
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string v2, ",securityMode=0x"

    .line 31
    .line 32
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    iget v2, p0, LBb/f;->p2:I

    .line 36
    .line 37
    const/4 v3, 0x1

    .line 38
    invoke-static {v2, v3}, LNb/e;->c(II)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    const-string v2, ",capabilities=0x"

    .line 46
    .line 47
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    iget v2, p0, LBb/f;->y2:I

    .line 51
    .line 52
    const/16 v3, 0x8

    .line 53
    .line 54
    invoke-static {v2, v3}, LNb/e;->c(II)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    const-string v2, ",serverTime="

    .line 62
    .line 63
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    new-instance v2, Ljava/util/Date;

    .line 67
    .line 68
    iget-wide v3, p0, LBb/f;->q3:J

    .line 69
    .line 70
    invoke-direct {v2, v3, v4}, Ljava/util/Date;-><init>(J)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    invoke-direct {v0, v1}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    return-object v0
.end method
