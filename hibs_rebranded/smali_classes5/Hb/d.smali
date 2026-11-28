.class public LHb/d;
.super LHb/b;
.source "SourceFile"


# static fields
.field public static final M:Lorg/slf4j/Logger;

.field public static final N:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "[B>;"
        }
    .end annotation
.end field


# instance fields
.field public I:[B

.field public J:Ljava/lang/String;

.field public K:[B

.field public L:[B


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, LHb/d;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/slf4j/LoggerFactory;->getLogger(Ljava/lang/Class;)Lorg/slf4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, LHb/d;->M:Lorg/slf4j/Logger;

    .line 8
    .line 9
    new-instance v0, Ljava/util/HashMap;

    .line 10
    .line 11
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 12
    .line 13
    .line 14
    sput-object v0, LHb/d;->N:Ljava/util/Map;

    .line 15
    .line 16
    return-void
.end method

.method public constructor <init>(Ldb/d;)V
    .locals 2

    .line 3
    invoke-static {p1}, LHb/d;->q(Ldb/d;)I

    move-result v0

    const/4 v1, 0x0

    invoke-direct {p0, p1, v0, v1, v1}, LHb/d;-><init>(Ldb/d;I[BLjava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Ldb/d;I[BLjava/lang/String;)V
    .locals 0

    .line 7
    invoke-direct {p0}, LHb/b;-><init>()V

    .line 8
    invoke-virtual {p0, p2}, LHb/b;->h(I)V

    .line 9
    invoke-virtual {p0, p3}, LHb/d;->x([B)V

    .line 10
    invoke-virtual {p0, p4}, LHb/d;->z(Ljava/lang/String;)V

    if-eqz p4, :cond_0

    .line 11
    invoke-static {p1}, LHb/d;->s(Ldb/d;)[B

    move-result-object p1

    invoke-virtual {p0, p1}, LHb/d;->A([B)V

    :cond_0
    return-void
.end method

.method public constructor <init>(Ldb/d;LHb/c;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0, v0}, LHb/d;-><init>(Ldb/d;LHb/c;[BLjava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Ldb/d;LHb/c;[BLjava/lang/String;)V
    .locals 2

    .line 4
    invoke-static {p1, p2}, LHb/d;->r(Ldb/d;LHb/c;)I

    move-result v0

    if-eqz p2, :cond_0

    if-nez p4, :cond_0

    const/4 v1, 0x4

    .line 5
    invoke-virtual {p2, v1}, LHb/b;->a(I)Z

    move-result p2

    if-eqz p2, :cond_0

    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    move-result-object p2

    invoke-interface {p2}, Ldb/i;->j0()Ljava/lang/String;

    move-result-object p4

    .line 6
    :cond_0
    invoke-direct {p0, p1, v0, p3, p4}, LHb/d;-><init>(Ldb/d;I[BLjava/lang/String;)V

    return-void
.end method

.method public constructor <init>([B)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 12
    invoke-direct {p0}, LHb/b;-><init>()V

    .line 13
    invoke-direct {p0, p1}, LHb/d;->w([B)V

    return-void
.end method

.method public static n([BI)Z
    .locals 2

    .line 1
    move v0, p1

    .line 2
    :goto_0
    add-int/lit8 v1, p1, 0x8

    .line 3
    .line 4
    if-ge v0, v1, :cond_1

    .line 5
    .line 6
    aget-byte v1, p0, v0

    .line 7
    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    const/4 p0, 0x0

    .line 11
    return p0

    .line 12
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_1
    const/4 p0, 0x1

    .line 16
    return p0
.end method

.method public static q(Ldb/d;)I
    .locals 1

    .line 1
    invoke-interface {p0}, Ldb/d;->b()Ldb/i;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, Ldb/i;->m0()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    const/4 p0, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 p0, 0x2

    .line 14
    :goto_0
    const v0, 0x2000200

    .line 15
    .line 16
    .line 17
    or-int/2addr p0, v0

    .line 18
    return p0
.end method

.method public static r(Ldb/d;LHb/c;)I
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    invoke-static {p0}, LHb/d;->q(Ldb/d;)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0

    .line 8
    :cond_0
    invoke-virtual {p1}, LHb/b;->b()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    and-int/lit8 v0, p1, 0x1

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    const/4 v0, 0x1

    .line 17
    goto :goto_0

    .line 18
    :cond_1
    const/4 v0, 0x2

    .line 19
    :goto_0
    const v1, 0x2000200

    .line 20
    .line 21
    .line 22
    or-int/2addr v1, v0

    .line 23
    and-int/lit8 p1, p1, 0x4

    .line 24
    .line 25
    if-eqz p1, :cond_2

    .line 26
    .line 27
    invoke-interface {p0}, Ldb/d;->b()Ldb/i;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    invoke-interface {p0}, Ldb/i;->j0()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    if-eqz p0, :cond_2

    .line 36
    .line 37
    const p0, 0x2010204

    .line 38
    .line 39
    .line 40
    or-int v1, v0, p0

    .line 41
    .line 42
    :cond_2
    return v1
.end method

.method public static s(Ldb/d;)[B
    .locals 3

    .line 1
    invoke-interface {p0}, Ldb/d;->b()Ldb/i;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ldb/i;->j0()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sget-object v1, LHb/d;->N:Ljava/util/Map;

    .line 10
    .line 11
    invoke-interface {v1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    check-cast v2, [B

    .line 16
    .line 17
    if-eqz v2, :cond_0

    .line 18
    .line 19
    return-object v2

    .line 20
    :cond_0
    invoke-static {p0, v0}, LHb/d;->v(Ldb/d;Ljava/lang/String;)[B

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    invoke-interface {v1, v0, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    return-object p0
.end method

.method public static v(Ldb/d;Ljava/lang/String;)[B
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v1, v0, [B

    .line 3
    .line 4
    const-string v2, "UTF-16LE"

    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    :try_start_0
    invoke-virtual {p1, v2}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    .line 9
    .line 10
    .line 11
    move-result-object v1
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 12
    goto :goto_0

    .line 13
    :catch_0
    move-exception p1

    .line 14
    sget-object v3, LHb/d;->M:Lorg/slf4j/Logger;

    .line 15
    .line 16
    const-string v4, "Failed to get domain bytes"

    .line 17
    .line 18
    invoke-interface {v3, v4, p1}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    :goto_0
    array-length p1, v1

    .line 22
    new-array v3, v0, [B

    .line 23
    .line 24
    invoke-interface {p0}, Ldb/d;->g()Ldb/r;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    invoke-interface {p0}, Ldb/r;->a()Ldb/s;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    invoke-interface {p0}, Ldb/b;->f()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    if-eqz p0, :cond_1

    .line 37
    .line 38
    :try_start_1
    invoke-virtual {p0, v2}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    .line 39
    .line 40
    .line 41
    move-result-object v3
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1

    .line 42
    goto :goto_1

    .line 43
    :catch_1
    move-exception p0

    .line 44
    sget-object v2, LHb/d;->M:Lorg/slf4j/Logger;

    .line 45
    .line 46
    const-string v4, "Failed to get host bytes"

    .line 47
    .line 48
    invoke-interface {v2, v4, p0}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 49
    .line 50
    .line 51
    :cond_1
    :goto_1
    array-length p0, v3

    .line 52
    if-lez p1, :cond_2

    .line 53
    .line 54
    add-int/lit8 v2, p1, 0x4

    .line 55
    .line 56
    goto :goto_2

    .line 57
    :cond_2
    const/4 v2, 0x0

    .line 58
    :goto_2
    if-lez p0, :cond_3

    .line 59
    .line 60
    add-int/lit8 v4, p0, 0x4

    .line 61
    .line 62
    goto :goto_3

    .line 63
    :cond_3
    const/4 v4, 0x0

    .line 64
    :goto_3
    add-int/2addr v2, v4

    .line 65
    const/4 v4, 0x4

    .line 66
    add-int/2addr v2, v4

    .line 67
    new-array v2, v2, [B

    .line 68
    .line 69
    if-lez p1, :cond_4

    .line 70
    .line 71
    const/4 v5, 0x2

    .line 72
    invoke-static {v2, v0, v5}, LHb/b;->m([BII)V

    .line 73
    .line 74
    .line 75
    invoke-static {v2, v5, p1}, LHb/b;->m([BII)V

    .line 76
    .line 77
    .line 78
    invoke-static {v1, v0, v2, v4, p1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 79
    .line 80
    .line 81
    add-int/2addr p1, v4

    .line 82
    goto :goto_4

    .line 83
    :cond_4
    const/4 p1, 0x0

    .line 84
    :goto_4
    if-lez p0, :cond_5

    .line 85
    .line 86
    const/4 v1, 0x1

    .line 87
    invoke-static {v2, p1, v1}, LHb/b;->m([BII)V

    .line 88
    .line 89
    .line 90
    add-int/lit8 v1, p1, 0x2

    .line 91
    .line 92
    invoke-static {v2, v1, p0}, LHb/b;->m([BII)V

    .line 93
    .line 94
    .line 95
    add-int/2addr p1, v4

    .line 96
    invoke-static {v3, v0, v2, p1, p0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 97
    .line 98
    .line 99
    :cond_5
    return-object v2
.end method

.method private w([B)V
    .locals 6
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
    sget-object v3, LHb/b;->B:[B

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
    invoke-static {p1, v2}, LHb/b;->e([BI)I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    const/4 v3, 0x2

    .line 31
    if-ne v1, v3, :cond_9

    .line 32
    .line 33
    const/16 v1, 0x14

    .line 34
    .line 35
    invoke-static {p1, v1}, LHb/b;->e([BI)I

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    invoke-virtual {p0, v1}, LHb/b;->h(I)V

    .line 40
    .line 41
    .line 42
    const/16 v3, 0xc

    .line 43
    .line 44
    invoke-static {p1, v3}, LHb/b;->d([BI)[B

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    const/16 v4, 0x10

    .line 49
    .line 50
    invoke-static {p1, v4}, LHb/b;->e([BI)I

    .line 51
    .line 52
    .line 53
    move-result v4

    .line 54
    array-length v5, v3

    .line 55
    if-eqz v5, :cond_3

    .line 56
    .line 57
    new-instance v5, Ljava/lang/String;

    .line 58
    .line 59
    and-int/lit8 v1, v1, 0x1

    .line 60
    .line 61
    if-eqz v1, :cond_2

    .line 62
    .line 63
    const-string v1, "UTF-16LE"

    .line 64
    .line 65
    goto :goto_1

    .line 66
    :cond_2
    invoke-static {}, LHb/b;->c()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    :goto_1
    invoke-direct {v5, v3, v1}, Ljava/lang/String;-><init>([BLjava/lang/String;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {p0, v5}, LHb/d;->z(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    :cond_3
    const/16 v1, 0x18

    .line 77
    .line 78
    invoke-static {p1, v1}, LHb/d;->n([BI)Z

    .line 79
    .line 80
    .line 81
    move-result v3

    .line 82
    if-nez v3, :cond_4

    .line 83
    .line 84
    new-array v3, v2, [B

    .line 85
    .line 86
    invoke-static {p1, v1, v3, v0, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {p0, v3}, LHb/d;->x([B)V

    .line 90
    .line 91
    .line 92
    :cond_4
    const/16 v1, 0x28

    .line 93
    .line 94
    if-lt v4, v1, :cond_8

    .line 95
    .line 96
    array-length v3, p1

    .line 97
    if-ge v3, v1, :cond_5

    .line 98
    .line 99
    goto :goto_2

    .line 100
    :cond_5
    const/16 v3, 0x20

    .line 101
    .line 102
    invoke-static {p1, v3}, LHb/d;->n([BI)Z

    .line 103
    .line 104
    .line 105
    move-result v5

    .line 106
    if-nez v5, :cond_6

    .line 107
    .line 108
    new-array v5, v2, [B

    .line 109
    .line 110
    invoke-static {p1, v3, v5, v0, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 111
    .line 112
    .line 113
    invoke-virtual {p0, v5}, LHb/d;->y([B)V

    .line 114
    .line 115
    .line 116
    :cond_6
    const/16 v0, 0x30

    .line 117
    .line 118
    if-lt v4, v0, :cond_8

    .line 119
    .line 120
    array-length v2, p1

    .line 121
    if-ge v2, v0, :cond_7

    .line 122
    .line 123
    goto :goto_2

    .line 124
    :cond_7
    invoke-static {p1, v1}, LHb/b;->d([BI)[B

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    array-length v0, p1

    .line 129
    if-eqz v0, :cond_8

    .line 130
    .line 131
    invoke-virtual {p0, p1}, LHb/d;->A([B)V

    .line 132
    .line 133
    .line 134
    :cond_8
    :goto_2
    return-void

    .line 135
    :cond_9
    new-instance p1, Ljava/io/IOException;

    .line 136
    .line 137
    const-string v0, "Not a Type 2 message."

    .line 138
    .line 139
    invoke-direct {p1, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    throw p1
.end method


# virtual methods
.method public A([B)V
    .locals 0

    .line 1
    iput-object p1, p0, LHb/d;->L:[B

    .line 2
    .line 3
    return-void
.end method

.method public i()[B
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LHb/b;->b()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, LHb/d;->t()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {p0}, LHb/d;->u()[B

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    const/4 v3, 0x0

    .line 14
    new-array v4, v3, [B

    .line 15
    .line 16
    const/4 v5, 0x4

    .line 17
    invoke-virtual {p0, v5}, LHb/b;->a(I)Z

    .line 18
    .line 19
    .line 20
    move-result v5

    .line 21
    const/16 v6, 0x30

    .line 22
    .line 23
    if-eqz v5, :cond_2

    .line 24
    .line 25
    if-eqz v1, :cond_1

    .line 26
    .line 27
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 28
    .line 29
    .line 30
    move-result v5

    .line 31
    if-eqz v5, :cond_1

    .line 32
    .line 33
    and-int/lit8 v4, v0, 0x1

    .line 34
    .line 35
    if-eqz v4, :cond_0

    .line 36
    .line 37
    const-string v4, "UTF-16LE"

    .line 38
    .line 39
    invoke-virtual {v1, v4}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    :goto_0
    move-object v4, v1

    .line 44
    goto :goto_1

    .line 45
    :cond_0
    invoke-virtual {v1}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-static {}, LHb/b;->c()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v4

    .line 53
    invoke-virtual {v1, v4}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    goto :goto_0

    .line 58
    :goto_1
    array-length v1, v4

    .line 59
    add-int/2addr v6, v1

    .line 60
    goto :goto_2

    .line 61
    :cond_1
    and-int/lit8 v0, v0, -0x5

    .line 62
    .line 63
    :cond_2
    :goto_2
    if-eqz v2, :cond_3

    .line 64
    .line 65
    array-length v1, v2

    .line 66
    add-int/2addr v6, v1

    .line 67
    const/high16 v1, 0x800000

    .line 68
    .line 69
    or-int/2addr v0, v1

    .line 70
    :cond_3
    const/high16 v1, 0x2000000

    .line 71
    .line 72
    invoke-virtual {p0, v1}, LHb/b;->a(I)Z

    .line 73
    .line 74
    .line 75
    move-result v5

    .line 76
    if-eqz v5, :cond_4

    .line 77
    .line 78
    add-int/lit8 v6, v6, 0x8

    .line 79
    .line 80
    :cond_4
    new-array v5, v6, [B

    .line 81
    .line 82
    sget-object v6, LHb/b;->B:[B

    .line 83
    .line 84
    array-length v7, v6

    .line 85
    invoke-static {v6, v3, v5, v3, v7}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 86
    .line 87
    .line 88
    array-length v6, v6

    .line 89
    const/4 v7, 0x2

    .line 90
    invoke-static {v5, v6, v7}, LHb/b;->l([BII)V

    .line 91
    .line 92
    .line 93
    add-int/lit8 v7, v6, 0x4

    .line 94
    .line 95
    invoke-static {v5, v7, v4}, LHb/b;->j([BI[B)I

    .line 96
    .line 97
    .line 98
    move-result v7

    .line 99
    add-int/lit8 v8, v6, 0xc

    .line 100
    .line 101
    invoke-static {v5, v8, v0}, LHb/b;->l([BII)V

    .line 102
    .line 103
    .line 104
    add-int/lit8 v0, v6, 0x10

    .line 105
    .line 106
    invoke-virtual {p0}, LHb/d;->o()[B

    .line 107
    .line 108
    .line 109
    move-result-object v8

    .line 110
    const/16 v9, 0x8

    .line 111
    .line 112
    if-eqz v8, :cond_5

    .line 113
    .line 114
    goto :goto_3

    .line 115
    :cond_5
    new-array v8, v9, [B

    .line 116
    .line 117
    :goto_3
    invoke-static {v8, v3, v5, v0, v9}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 118
    .line 119
    .line 120
    add-int/lit8 v0, v6, 0x18

    .line 121
    .line 122
    invoke-virtual {p0}, LHb/d;->p()[B

    .line 123
    .line 124
    .line 125
    move-result-object v8

    .line 126
    if-eqz v8, :cond_6

    .line 127
    .line 128
    goto :goto_4

    .line 129
    :cond_6
    new-array v8, v9, [B

    .line 130
    .line 131
    :goto_4
    invoke-static {v8, v3, v5, v0, v9}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 132
    .line 133
    .line 134
    add-int/lit8 v0, v6, 0x20

    .line 135
    .line 136
    invoke-static {v5, v0, v2}, LHb/b;->j([BI[B)I

    .line 137
    .line 138
    .line 139
    move-result v0

    .line 140
    add-int/lit8 v6, v6, 0x28

    .line 141
    .line 142
    invoke-virtual {p0, v1}, LHb/b;->a(I)Z

    .line 143
    .line 144
    .line 145
    move-result v1

    .line 146
    if-eqz v1, :cond_7

    .line 147
    .line 148
    sget-object v1, LHb/b;->C:[B

    .line 149
    .line 150
    array-length v8, v1

    .line 151
    invoke-static {v1, v3, v5, v6, v8}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 152
    .line 153
    .line 154
    array-length v1, v1

    .line 155
    add-int/2addr v6, v1

    .line 156
    :cond_7
    invoke-static {v5, v6, v7, v4}, LHb/b;->k([BII[B)I

    .line 157
    .line 158
    .line 159
    move-result v1

    .line 160
    add-int/2addr v6, v1

    .line 161
    invoke-static {v5, v6, v0, v2}, LHb/b;->k([BII[B)I

    .line 162
    .line 163
    .line 164
    return-object v5
.end method

.method public o()[B
    .locals 1

    .line 1
    iget-object v0, p0, LHb/d;->I:[B

    .line 2
    .line 3
    return-object v0
.end method

.method public p()[B
    .locals 1

    .line 1
    iget-object v0, p0, LHb/d;->K:[B

    .line 2
    .line 3
    return-object v0
.end method

.method public t()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LHb/d;->J:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 8

    .line 1
    invoke-virtual {p0}, LHb/d;->t()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, LHb/d;->o()[B

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {p0}, LHb/d;->p()[B

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-virtual {p0}, LHb/d;->u()[B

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
    invoke-virtual {p0}, LHb/b;->b()I

    .line 134
    .line 135
    .line 136
    move-result v0

    .line 137
    const/16 v1, 0x8

    .line 138
    .line 139
    invoke-static {v0, v1}, LNb/e;->c(II)Ljava/lang/String;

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

.method public u()[B
    .locals 1

    .line 1
    iget-object v0, p0, LHb/d;->L:[B

    .line 2
    .line 3
    return-object v0
.end method

.method public x([B)V
    .locals 0

    .line 1
    iput-object p1, p0, LHb/d;->I:[B

    .line 2
    .line 3
    return-void
.end method

.method public y([B)V
    .locals 0

    .line 1
    iput-object p1, p0, LHb/d;->K:[B

    .line 2
    .line 3
    return-void
.end method

.method public z(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, LHb/d;->J:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
