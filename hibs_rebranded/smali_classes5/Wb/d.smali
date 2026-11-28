.class public LWb/d;
.super LWb/b;
.source "SourceFile"


# static fields
.field public static final G:I

.field public static final H:Ljava/lang/String;

.field public static final I:[B


# instance fields
.field public C:[B

.field public D:Ljava/lang/String;

.field public E:[B

.field public F:[B


# direct methods
.method static constructor <clinit>()V
    .locals 9

    .line 1
    const-string v0, "jcifs.smb.client.useUnicode"

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {v0, v1}, LPb/a;->b(Ljava/lang/String;Z)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    const/4 v2, 0x2

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v0, 0x2

    .line 14
    :goto_0
    or-int/lit16 v0, v0, 0x200

    .line 15
    .line 16
    sput v0, LWb/d;->G:I

    .line 17
    .line 18
    const-string v0, "jcifs.smb.client.domain"

    .line 19
    .line 20
    const/4 v3, 0x0

    .line 21
    invoke-static {v0, v3}, LPb/a;->j(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    sput-object v0, LWb/d;->H:Ljava/lang/String;

    .line 26
    .line 27
    const/4 v3, 0x0

    .line 28
    new-array v4, v3, [B

    .line 29
    .line 30
    const-string v5, "UTF-16LE"

    .line 31
    .line 32
    if-eqz v0, :cond_1

    .line 33
    .line 34
    :try_start_0
    invoke-virtual {v0, v5}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    .line 35
    .line 36
    .line 37
    move-result-object v4
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 38
    :catch_0
    :cond_1
    array-length v0, v4

    .line 39
    new-array v6, v3, [B

    .line 40
    .line 41
    :try_start_1
    invoke-static {}, LVb/g;->u()LVb/g;

    .line 42
    .line 43
    .line 44
    move-result-object v7

    .line 45
    invoke-virtual {v7}, LVb/g;->s()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v7
    :try_end_1
    .catch Ljava/net/UnknownHostException; {:try_start_1 .. :try_end_1} :catch_1

    .line 49
    if-eqz v7, :cond_2

    .line 50
    .line 51
    :try_start_2
    invoke-virtual {v7, v5}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    .line 52
    .line 53
    .line 54
    move-result-object v6
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_1

    .line 55
    goto :goto_1

    .line 56
    :catch_1
    nop

    .line 57
    :cond_2
    :goto_1
    array-length v5, v6

    .line 58
    if-lez v0, :cond_3

    .line 59
    .line 60
    add-int/lit8 v7, v0, 0x4

    .line 61
    .line 62
    goto :goto_2

    .line 63
    :cond_3
    const/4 v7, 0x0

    .line 64
    :goto_2
    if-lez v5, :cond_4

    .line 65
    .line 66
    add-int/lit8 v8, v5, 0x4

    .line 67
    .line 68
    goto :goto_3

    .line 69
    :cond_4
    const/4 v8, 0x0

    .line 70
    :goto_3
    add-int/2addr v7, v8

    .line 71
    const/4 v8, 0x4

    .line 72
    add-int/2addr v7, v8

    .line 73
    new-array v7, v7, [B

    .line 74
    .line 75
    if-lez v0, :cond_5

    .line 76
    .line 77
    invoke-static {v7, v3, v2}, LWb/b;->l([BII)V

    .line 78
    .line 79
    .line 80
    invoke-static {v7, v2, v0}, LWb/b;->l([BII)V

    .line 81
    .line 82
    .line 83
    invoke-static {v4, v3, v7, v8, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 84
    .line 85
    .line 86
    add-int/2addr v0, v8

    .line 87
    goto :goto_4

    .line 88
    :cond_5
    const/4 v0, 0x0

    .line 89
    :goto_4
    if-lez v5, :cond_6

    .line 90
    .line 91
    invoke-static {v7, v0, v1}, LWb/b;->l([BII)V

    .line 92
    .line 93
    .line 94
    add-int/lit8 v1, v0, 0x2

    .line 95
    .line 96
    invoke-static {v7, v1, v5}, LWb/b;->l([BII)V

    .line 97
    .line 98
    .line 99
    add-int/2addr v0, v8

    .line 100
    invoke-static {v6, v3, v7, v0, v5}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 101
    .line 102
    .line 103
    :cond_6
    sput-object v7, LWb/d;->I:[B

    .line 104
    .line 105
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 3
    invoke-static {}, LWb/d;->p()I

    move-result v0

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1, v1}, LWb/d;-><init>(I[BLjava/lang/String;)V

    return-void
.end method

.method public constructor <init>(I[BLjava/lang/String;)V
    .locals 0

    .line 8
    invoke-direct {p0}, LWb/b;-><init>()V

    .line 9
    invoke-virtual {p0, p1}, LWb/b;->h(I)V

    .line 10
    invoke-virtual {p0, p2}, LWb/d;->v([B)V

    .line 11
    invoke-virtual {p0, p3}, LWb/d;->x(Ljava/lang/String;)V

    if-eqz p3, :cond_0

    .line 12
    invoke-static {}, LWb/d;->r()[B

    move-result-object p1

    invoke-virtual {p0, p1}, LWb/d;->y([B)V

    :cond_0
    return-void
.end method

.method public constructor <init>(LWb/c;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0, v0}, LWb/d;-><init>(LWb/c;[BLjava/lang/String;)V

    return-void
.end method

.method public constructor <init>(LWb/c;[BLjava/lang/String;)V
    .locals 2

    .line 4
    invoke-static {p1}, LWb/d;->q(LWb/c;)I

    move-result v0

    if-eqz p1, :cond_0

    if-nez p3, :cond_0

    const/4 v1, 0x4

    .line 5
    invoke-virtual {p1, v1}, LWb/b;->a(I)Z

    move-result p1

    if-eqz p1, :cond_0

    .line 6
    invoke-static {}, LWb/d;->o()Ljava/lang/String;

    move-result-object p3

    .line 7
    :cond_0
    invoke-direct {p0, v0, p2, p3}, LWb/d;-><init>(I[BLjava/lang/String;)V

    return-void
.end method

.method public constructor <init>([B)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 13
    invoke-direct {p0}, LWb/b;-><init>()V

    .line 14
    invoke-direct {p0, p1}, LWb/d;->u([B)V

    return-void
.end method

.method public static o()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, LWb/d;->H:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static p()I
    .locals 1

    .line 1
    sget v0, LWb/d;->G:I

    .line 2
    .line 3
    return v0
.end method

.method public static q(LWb/c;)I
    .locals 2

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    sget p0, LWb/d;->G:I

    .line 4
    .line 5
    return p0

    .line 6
    :cond_0
    invoke-virtual {p0}, LWb/b;->b()I

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    and-int/lit8 v0, p0, 0x1

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    goto :goto_0

    .line 16
    :cond_1
    const/4 v0, 0x2

    .line 17
    :goto_0
    or-int/lit16 v1, v0, 0x200

    .line 18
    .line 19
    and-int/lit8 p0, p0, 0x4

    .line 20
    .line 21
    if-eqz p0, :cond_2

    .line 22
    .line 23
    invoke-static {}, LWb/d;->o()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    if-eqz p0, :cond_2

    .line 28
    .line 29
    const p0, 0x10204

    .line 30
    .line 31
    .line 32
    or-int v1, v0, p0

    .line 33
    .line 34
    :cond_2
    return v1
.end method

.method public static r()[B
    .locals 1

    .line 1
    sget-object v0, LWb/d;->I:[B

    .line 2
    .line 3
    return-object v0
.end method

.method private u([B)V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    const/16 v2, 0x8

    .line 4
    .line 5
    if-ge v1, v2, :cond_1

    .line 6
    .line 7
    aget-byte v2, p1, v1

    .line 8
    .line 9
    sget-object v3, LWb/b;->z:[B

    .line 10
    .line 11
    aget-byte v3, v3, v1

    .line 12
    .line 13
    if-ne v2, v3, :cond_0

    .line 14
    .line 15
    add-int/lit8 v1, v1, 0x1

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    new-instance p1, Ljava/io/IOException;

    .line 19
    .line 20
    const-string v0, "Not an NTLMSSP message."

    .line 21
    .line 22
    invoke-direct {p1, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p1

    .line 26
    :cond_1
    invoke-static {p1, v2}, LWb/b;->e([BI)I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    const/4 v3, 0x2

    .line 31
    if-ne v1, v3, :cond_b

    .line 32
    .line 33
    const/16 v1, 0x14

    .line 34
    .line 35
    invoke-static {p1, v1}, LWb/b;->e([BI)I

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    invoke-virtual {p0, v1}, LWb/b;->h(I)V

    .line 40
    .line 41
    .line 42
    const/16 v3, 0xc

    .line 43
    .line 44
    invoke-static {p1, v3}, LWb/b;->d([BI)[B

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    array-length v4, v3

    .line 49
    if-eqz v4, :cond_3

    .line 50
    .line 51
    new-instance v4, Ljava/lang/String;

    .line 52
    .line 53
    and-int/lit8 v1, v1, 0x1

    .line 54
    .line 55
    if-eqz v1, :cond_2

    .line 56
    .line 57
    const-string v1, "UTF-16LE"

    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_2
    invoke-static {}, LWb/b;->c()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    :goto_1
    invoke-direct {v4, v3, v1}, Ljava/lang/String;-><init>([BLjava/lang/String;)V

    .line 65
    .line 66
    .line 67
    goto :goto_2

    .line 68
    :cond_3
    const/4 v4, 0x0

    .line 69
    :goto_2
    invoke-virtual {p0, v4}, LWb/d;->x(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    const/16 v1, 0x18

    .line 73
    .line 74
    const/16 v3, 0x18

    .line 75
    .line 76
    :goto_3
    const/16 v4, 0x20

    .line 77
    .line 78
    if-ge v3, v4, :cond_5

    .line 79
    .line 80
    aget-byte v5, p1, v3

    .line 81
    .line 82
    if-eqz v5, :cond_4

    .line 83
    .line 84
    new-array v3, v2, [B

    .line 85
    .line 86
    invoke-static {p1, v1, v3, v0, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {p0, v3}, LWb/d;->v([B)V

    .line 90
    .line 91
    .line 92
    goto :goto_4

    .line 93
    :cond_4
    add-int/lit8 v3, v3, 0x1

    .line 94
    .line 95
    goto :goto_3

    .line 96
    :cond_5
    :goto_4
    const/16 v1, 0x10

    .line 97
    .line 98
    invoke-static {p1, v1}, LWb/b;->e([BI)I

    .line 99
    .line 100
    .line 101
    move-result v1

    .line 102
    if-eq v1, v4, :cond_a

    .line 103
    .line 104
    array-length v3, p1

    .line 105
    if-ne v3, v4, :cond_6

    .line 106
    .line 107
    goto :goto_7

    .line 108
    :cond_6
    const/16 v3, 0x20

    .line 109
    .line 110
    :goto_5
    const/16 v5, 0x28

    .line 111
    .line 112
    if-ge v3, v5, :cond_8

    .line 113
    .line 114
    aget-byte v6, p1, v3

    .line 115
    .line 116
    if-eqz v6, :cond_7

    .line 117
    .line 118
    new-array v3, v2, [B

    .line 119
    .line 120
    invoke-static {p1, v4, v3, v0, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 121
    .line 122
    .line 123
    invoke-virtual {p0, v3}, LWb/d;->w([B)V

    .line 124
    .line 125
    .line 126
    goto :goto_6

    .line 127
    :cond_7
    add-int/lit8 v3, v3, 0x1

    .line 128
    .line 129
    goto :goto_5

    .line 130
    :cond_8
    :goto_6
    if-eq v1, v5, :cond_a

    .line 131
    .line 132
    array-length v0, p1

    .line 133
    if-ne v0, v5, :cond_9

    .line 134
    .line 135
    goto :goto_7

    .line 136
    :cond_9
    invoke-static {p1, v5}, LWb/b;->d([BI)[B

    .line 137
    .line 138
    .line 139
    move-result-object p1

    .line 140
    array-length v0, p1

    .line 141
    if-eqz v0, :cond_a

    .line 142
    .line 143
    invoke-virtual {p0, p1}, LWb/d;->y([B)V

    .line 144
    .line 145
    .line 146
    :cond_a
    :goto_7
    return-void

    .line 147
    :cond_b
    new-instance p1, Ljava/io/IOException;

    .line 148
    .line 149
    const-string v0, "Not a Type 2 message."

    .line 150
    .line 151
    invoke-direct {p1, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    throw p1
.end method


# virtual methods
.method public i()[B
    .locals 12

    .line 1
    :try_start_0
    invoke-virtual {p0}, LWb/d;->s()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, LWb/d;->m()[B

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {p0}, LWb/d;->n()[B

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-virtual {p0}, LWb/d;->t()[B

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    invoke-virtual {p0}, LWb/b;->b()I

    .line 18
    .line 19
    .line 20
    move-result v4

    .line 21
    const/4 v5, 0x0

    .line 22
    new-array v6, v5, [B

    .line 23
    .line 24
    and-int/lit8 v7, v4, 0x4

    .line 25
    .line 26
    if-eqz v7, :cond_2

    .line 27
    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 31
    .line 32
    .line 33
    move-result v7

    .line 34
    if-eqz v7, :cond_1

    .line 35
    .line 36
    and-int/lit8 v6, v4, 0x1

    .line 37
    .line 38
    if-eqz v6, :cond_0

    .line 39
    .line 40
    const-string v6, "UTF-16LE"

    .line 41
    .line 42
    invoke-virtual {v0, v6}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    :goto_0
    move-object v6, v0

    .line 47
    goto :goto_1

    .line 48
    :catch_0
    move-exception v0

    .line 49
    goto :goto_5

    .line 50
    :cond_0
    invoke-virtual {v0}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-static {}, LWb/b;->c()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v6

    .line 58
    invoke-virtual {v0, v6}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    goto :goto_0

    .line 63
    :cond_1
    and-int/lit8 v4, v4, -0x5

    .line 64
    .line 65
    :cond_2
    :goto_1
    const/16 v0, 0x8

    .line 66
    .line 67
    if-eqz v3, :cond_3

    .line 68
    .line 69
    const/high16 v7, 0x800000

    .line 70
    .line 71
    or-int/2addr v4, v7

    .line 72
    if-nez v2, :cond_3

    .line 73
    .line 74
    new-array v2, v0, [B

    .line 75
    .line 76
    :cond_3
    const/16 v7, 0x28

    .line 77
    .line 78
    const/16 v8, 0x20

    .line 79
    .line 80
    if-eqz v2, :cond_4

    .line 81
    .line 82
    const/16 v9, 0x28

    .line 83
    .line 84
    goto :goto_2

    .line 85
    :cond_4
    const/16 v9, 0x20

    .line 86
    .line 87
    :goto_2
    if-eqz v3, :cond_5

    .line 88
    .line 89
    add-int/lit8 v9, v9, 0x8

    .line 90
    .line 91
    :cond_5
    array-length v10, v6

    .line 92
    add-int/2addr v10, v9

    .line 93
    if-eqz v3, :cond_6

    .line 94
    .line 95
    array-length v11, v3

    .line 96
    goto :goto_3

    .line 97
    :cond_6
    const/4 v11, 0x0

    .line 98
    :goto_3
    add-int/2addr v10, v11

    .line 99
    new-array v10, v10, [B

    .line 100
    .line 101
    sget-object v11, LWb/b;->z:[B

    .line 102
    .line 103
    invoke-static {v11, v5, v10, v5, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 104
    .line 105
    .line 106
    const/4 v11, 0x2

    .line 107
    invoke-static {v10, v0, v11}, LWb/b;->k([BII)V

    .line 108
    .line 109
    .line 110
    const/16 v11, 0xc

    .line 111
    .line 112
    invoke-static {v10, v11, v9, v6}, LWb/b;->j([BII[B)V

    .line 113
    .line 114
    .line 115
    const/16 v11, 0x14

    .line 116
    .line 117
    invoke-static {v10, v11, v4}, LWb/b;->k([BII)V

    .line 118
    .line 119
    .line 120
    if-eqz v1, :cond_7

    .line 121
    .line 122
    goto :goto_4

    .line 123
    :cond_7
    new-array v1, v0, [B

    .line 124
    .line 125
    :goto_4
    const/16 v4, 0x18

    .line 126
    .line 127
    invoke-static {v1, v5, v10, v4, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 128
    .line 129
    .line 130
    if-eqz v2, :cond_8

    .line 131
    .line 132
    invoke-static {v2, v5, v10, v8, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 133
    .line 134
    .line 135
    :cond_8
    if-eqz v3, :cond_9

    .line 136
    .line 137
    array-length v0, v6

    .line 138
    add-int/2addr v9, v0

    .line 139
    invoke-static {v10, v7, v9, v3}, LWb/b;->j([BII[B)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 140
    .line 141
    .line 142
    :cond_9
    return-object v10

    .line 143
    :goto_5
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 144
    .line 145
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object v0

    .line 149
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    throw v1
.end method

.method public m()[B
    .locals 1

    .line 1
    iget-object v0, p0, LWb/d;->C:[B

    .line 2
    .line 3
    return-object v0
.end method

.method public n()[B
    .locals 1

    .line 1
    iget-object v0, p0, LWb/d;->E:[B

    .line 2
    .line 3
    return-object v0
.end method

.method public s()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LWb/d;->D:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public t()[B
    .locals 1

    .line 1
    iget-object v0, p0, LWb/d;->F:[B

    .line 2
    .line 3
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 8

    .line 1
    invoke-virtual {p0}, LWb/d;->s()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, LWb/d;->m()[B

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {p0}, LWb/d;->n()[B

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-virtual {p0}, LWb/d;->t()[B

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    new-instance v4, Ljava/lang/StringBuilder;

    .line 18
    .line 19
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 20
    .line 21
    .line 22
    const-string v5, "Type2Message[target="

    .line 23
    .line 24
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string v0, ",challenge="

    .line 31
    .line 32
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    const-string v0, " bytes>"

    .line 36
    .line 37
    const-string v5, "<"

    .line 38
    .line 39
    const-string v6, "null"

    .line 40
    .line 41
    if-nez v1, :cond_0

    .line 42
    .line 43
    move-object v1, v6

    .line 44
    goto :goto_0

    .line 45
    :cond_0
    new-instance v7, Ljava/lang/StringBuilder;

    .line 46
    .line 47
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    array-length v1, v1

    .line 54
    invoke-virtual {v7, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    :goto_0
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    const-string v1, ",context="

    .line 68
    .line 69
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    if-nez v2, :cond_1

    .line 73
    .line 74
    move-object v1, v6

    .line 75
    goto :goto_1

    .line 76
    :cond_1
    new-instance v1, Ljava/lang/StringBuilder;

    .line 77
    .line 78
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    array-length v2, v2

    .line 85
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    :goto_1
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    const-string v1, ",targetInformation="

    .line 99
    .line 100
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    if-nez v3, :cond_2

    .line 104
    .line 105
    goto :goto_2

    .line 106
    :cond_2
    new-instance v1, Ljava/lang/StringBuilder;

    .line 107
    .line 108
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    array-length v2, v3

    .line 115
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    .line 121
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v6

    .line 125
    :goto_2
    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    const-string v0, ",flags=0x"

    .line 129
    .line 130
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 131
    .line 132
    .line 133
    invoke-virtual {p0}, LWb/b;->b()I

    .line 134
    .line 135
    .line 136
    move-result v0

    .line 137
    const/16 v1, 0x8

    .line 138
    .line 139
    invoke-static {v0, v1}, LYb/e;->d(II)Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 144
    .line 145
    .line 146
    const-string v0, "]"

    .line 147
    .line 148
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 149
    .line 150
    .line 151
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    return-object v0
.end method

.method public v([B)V
    .locals 0

    .line 1
    iput-object p1, p0, LWb/d;->C:[B

    .line 2
    .line 3
    return-void
.end method

.method public w([B)V
    .locals 0

    .line 1
    iput-object p1, p0, LWb/d;->E:[B

    .line 2
    .line 3
    return-void
.end method

.method public x(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, LWb/d;->D:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public y([B)V
    .locals 0

    .line 1
    iput-object p1, p0, LWb/d;->F:[B

    .line 2
    .line 3
    return-void
.end method
