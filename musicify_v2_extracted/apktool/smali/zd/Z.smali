.class public final Lzd/Z;
.super Lzd/T;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lzd/T<",
        "Ljava/util/UUID;",
        ">;"
    }
.end annotation


# static fields
.field public static final c:[C


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "0123456789abcdef"

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/String;->toCharArray()[C

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lzd/Z;->c:[C

    .line 8
    .line 9
    return-void
.end method

.method public static final o([BII)V
    .locals 2

    .line 1
    shr-int/lit8 v0, p1, 0x18

    .line 2
    .line 3
    int-to-byte v0, v0

    .line 4
    aput-byte v0, p0, p2

    .line 5
    .line 6
    add-int/lit8 v0, p2, 0x1

    .line 7
    .line 8
    shr-int/lit8 v1, p1, 0x10

    .line 9
    .line 10
    int-to-byte v1, v1

    .line 11
    aput-byte v1, p0, v0

    .line 12
    .line 13
    add-int/lit8 v0, p2, 0x2

    .line 14
    .line 15
    shr-int/lit8 v1, p1, 0x8

    .line 16
    .line 17
    int-to-byte v1, v1

    .line 18
    aput-byte v1, p0, v0

    .line 19
    .line 20
    add-int/lit8 p2, p2, 0x3

    .line 21
    .line 22
    int-to-byte p1, p1

    .line 23
    aput-byte p1, p0, p2

    .line 24
    .line 25
    return-void
.end method

.method public static p([CII)V
    .locals 3

    .line 1
    shr-int/lit8 v0, p1, 0xc

    .line 2
    .line 3
    and-int/lit8 v0, v0, 0xf

    .line 4
    .line 5
    sget-object v1, Lzd/Z;->c:[C

    .line 6
    .line 7
    aget-char v0, v1, v0

    .line 8
    .line 9
    aput-char v0, p0, p2

    .line 10
    .line 11
    add-int/lit8 v0, p2, 0x1

    .line 12
    .line 13
    shr-int/lit8 v2, p1, 0x8

    .line 14
    .line 15
    and-int/lit8 v2, v2, 0xf

    .line 16
    .line 17
    aget-char v2, v1, v2

    .line 18
    .line 19
    aput-char v2, p0, v0

    .line 20
    .line 21
    add-int/lit8 v0, p2, 0x2

    .line 22
    .line 23
    shr-int/lit8 v2, p1, 0x4

    .line 24
    .line 25
    and-int/lit8 v2, v2, 0xf

    .line 26
    .line 27
    aget-char v2, v1, v2

    .line 28
    .line 29
    aput-char v2, p0, v0

    .line 30
    .line 31
    add-int/lit8 p2, p2, 0x3

    .line 32
    .line 33
    and-int/lit8 p1, p1, 0xf

    .line 34
    .line 35
    aget-char p1, v1, p1

    .line 36
    .line 37
    aput-char p1, p0, p2

    .line 38
    .line 39
    return-void
.end method


# virtual methods
.method public final d(Ljava/lang/Object;Lod/w;)Z
    .locals 4

    .line 1
    check-cast p1, Ljava/util/UUID;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/util/UUID;->getLeastSignificantBits()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    const-wide/16 v2, 0x0

    .line 8
    .line 9
    cmp-long p0, v0, v2

    .line 10
    .line 11
    if-nez p0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p1}, Ljava/util/UUID;->getMostSignificantBits()J

    .line 14
    .line 15
    .line 16
    move-result-wide p0

    .line 17
    cmp-long p0, p0, v2

    .line 18
    .line 19
    if-nez p0, :cond_0

    .line 20
    .line 21
    const/4 p0, 0x1

    .line 22
    return p0

    .line 23
    :cond_0
    const/4 p0, 0x0

    .line 24
    return p0
.end method

.method public final f(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;)V
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    check-cast p1, Ljava/util/UUID;

    .line 2
    .line 3
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    instance-of p0, p2, LBd/s;

    .line 7
    .line 8
    const/4 p3, 0x4

    .line 9
    const/16 v0, 0x20

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    const/16 v2, 0x8

    .line 13
    .line 14
    if-eqz p0, :cond_0

    .line 15
    .line 16
    if-nez p0, :cond_0

    .line 17
    .line 18
    const/16 p0, 0x10

    .line 19
    .line 20
    new-array v3, p0, [B

    .line 21
    .line 22
    invoke-virtual {p1}, Ljava/util/UUID;->getMostSignificantBits()J

    .line 23
    .line 24
    .line 25
    move-result-wide v4

    .line 26
    invoke-virtual {p1}, Ljava/util/UUID;->getLeastSignificantBits()J

    .line 27
    .line 28
    .line 29
    move-result-wide v6

    .line 30
    shr-long v8, v4, v0

    .line 31
    .line 32
    long-to-int p1, v8

    .line 33
    invoke-static {v3, p1, v1}, Lzd/Z;->o([BII)V

    .line 34
    .line 35
    .line 36
    long-to-int p1, v4

    .line 37
    invoke-static {v3, p1, p3}, Lzd/Z;->o([BII)V

    .line 38
    .line 39
    .line 40
    shr-long v4, v6, v0

    .line 41
    .line 42
    long-to-int p1, v4

    .line 43
    invoke-static {v3, p1, v2}, Lzd/Z;->o([BII)V

    .line 44
    .line 45
    .line 46
    long-to-int p1, v6

    .line 47
    const/16 p3, 0xc

    .line 48
    .line 49
    invoke-static {v3, p1, p3}, Lzd/Z;->o([BII)V

    .line 50
    .line 51
    .line 52
    sget-object p1, Lcom/fasterxml/jackson/core/b;->b:Lcom/fasterxml/jackson/core/a;

    .line 53
    .line 54
    invoke-virtual {p2, p1, v3, v1, p0}, Lcom/fasterxml/jackson/core/f;->j(Lcom/fasterxml/jackson/core/a;[BII)V

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    :cond_0
    const/16 p0, 0x24

    .line 59
    .line 60
    new-array v3, p0, [C

    .line 61
    .line 62
    invoke-virtual {p1}, Ljava/util/UUID;->getMostSignificantBits()J

    .line 63
    .line 64
    .line 65
    move-result-wide v4

    .line 66
    shr-long v6, v4, v0

    .line 67
    .line 68
    long-to-int v6, v6

    .line 69
    shr-int/lit8 v7, v6, 0x10

    .line 70
    .line 71
    invoke-static {v3, v7, v1}, Lzd/Z;->p([CII)V

    .line 72
    .line 73
    .line 74
    invoke-static {v3, v6, p3}, Lzd/Z;->p([CII)V

    .line 75
    .line 76
    .line 77
    const/16 p3, 0x2d

    .line 78
    .line 79
    aput-char p3, v3, v2

    .line 80
    .line 81
    long-to-int v2, v4

    .line 82
    ushr-int/lit8 v4, v2, 0x10

    .line 83
    .line 84
    const/16 v5, 0x9

    .line 85
    .line 86
    invoke-static {v3, v4, v5}, Lzd/Z;->p([CII)V

    .line 87
    .line 88
    .line 89
    const/16 v4, 0xd

    .line 90
    .line 91
    aput-char p3, v3, v4

    .line 92
    .line 93
    const/16 v4, 0xe

    .line 94
    .line 95
    invoke-static {v3, v2, v4}, Lzd/Z;->p([CII)V

    .line 96
    .line 97
    .line 98
    const/16 v2, 0x12

    .line 99
    .line 100
    aput-char p3, v3, v2

    .line 101
    .line 102
    invoke-virtual {p1}, Ljava/util/UUID;->getLeastSignificantBits()J

    .line 103
    .line 104
    .line 105
    move-result-wide v4

    .line 106
    const/16 p1, 0x30

    .line 107
    .line 108
    ushr-long v6, v4, p1

    .line 109
    .line 110
    long-to-int p1, v6

    .line 111
    const/16 v2, 0x13

    .line 112
    .line 113
    invoke-static {v3, p1, v2}, Lzd/Z;->p([CII)V

    .line 114
    .line 115
    .line 116
    const/16 p1, 0x17

    .line 117
    .line 118
    aput-char p3, v3, p1

    .line 119
    .line 120
    ushr-long v6, v4, v0

    .line 121
    .line 122
    long-to-int p1, v6

    .line 123
    const/16 p3, 0x18

    .line 124
    .line 125
    invoke-static {v3, p1, p3}, Lzd/Z;->p([CII)V

    .line 126
    .line 127
    .line 128
    long-to-int p1, v4

    .line 129
    shr-int/lit8 p3, p1, 0x10

    .line 130
    .line 131
    const/16 v2, 0x1c

    .line 132
    .line 133
    invoke-static {v3, p3, v2}, Lzd/Z;->p([CII)V

    .line 134
    .line 135
    .line 136
    invoke-static {v3, p1, v0}, Lzd/Z;->p([CII)V

    .line 137
    .line 138
    .line 139
    invoke-virtual {p2, v3, v1, p0}, Lcom/fasterxml/jackson/core/f;->z0([CII)V

    .line 140
    .line 141
    .line 142
    return-void
.end method
