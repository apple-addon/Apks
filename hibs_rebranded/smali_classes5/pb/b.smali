.class public Lpb/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Llb/i;


# static fields
.field public static final f:Lorg/slf4j/Logger;


# instance fields
.field public a:Ljava/security/MessageDigest;

.field public b:[B

.field public c:Z

.field public d:I

.field public e:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lpb/b;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/slf4j/LoggerFactory;->getLogger(Ljava/lang/Class;)Lorg/slf4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lpb/b;->f:Lorg/slf4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(LLb/i0;LLb/z;)V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 21
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 22
    iput-boolean v0, p0, Lpb/b;->c:Z

    .line 23
    invoke-static {}, LNb/b;->f()Ljava/security/MessageDigest;

    move-result-object v1

    iput-object v1, p0, Lpb/b;->a:Ljava/security/MessageDigest;

    .line 24
    :try_start_0
    invoke-interface {p1}, LLb/i0;->H0()[B

    move-result-object v1

    .line 25
    invoke-interface {p1}, Ldb/I;->getContext()Ldb/d;

    move-result-object v2

    invoke-interface {v2}, Ldb/d;->b()Ldb/i;

    move-result-object v2

    invoke-interface {v2}, Ldb/i;->t0()I

    move-result v2

    const/16 v3, 0x18

    const/16 v4, 0x28

    const/16 v5, 0x10

    if-eqz v2, :cond_1

    const/4 v6, 0x1

    if-eq v2, v6, :cond_1

    const/4 v6, 0x2

    if-eq v2, v6, :cond_1

    const/4 v6, 0x3

    if-eq v2, v6, :cond_0

    const/4 v6, 0x4

    if-eq v2, v6, :cond_0

    const/4 v6, 0x5

    if-eq v2, v6, :cond_0

    .line 26
    new-array v2, v4, [B

    iput-object v2, p0, Lpb/b;->b:[B

    .line 27
    invoke-interface {p1}, Ldb/I;->getContext()Ldb/d;

    move-result-object v2

    iget-object v4, p0, Lpb/b;->b:[B

    invoke-virtual {p2, v2, v1, v4, v0}, LLb/z;->m(Ldb/d;[B[BI)V

    .line 28
    invoke-interface {p1}, Ldb/I;->getContext()Ldb/d;

    move-result-object v2

    invoke-virtual {p2, v2, v1}, LLb/z;->l(Ldb/d;[B)[B

    move-result-object p2

    iget-object v1, p0, Lpb/b;->b:[B

    invoke-static {p2, v0, v1, v5, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    goto :goto_0

    :catch_0
    move-exception p1

    goto :goto_1

    .line 29
    :cond_0
    new-array v2, v5, [B

    iput-object v2, p0, Lpb/b;->b:[B

    .line 30
    invoke-interface {p1}, Ldb/I;->getContext()Ldb/d;

    move-result-object v2

    iget-object v3, p0, Lpb/b;->b:[B

    invoke-virtual {p2, v2, v1, v3, v0}, LLb/z;->m(Ldb/d;[B[BI)V

    goto :goto_0

    .line 31
    :cond_1
    new-array v2, v4, [B

    iput-object v2, p0, Lpb/b;->b:[B

    .line 32
    invoke-interface {p1}, Ldb/I;->getContext()Ldb/d;

    move-result-object v2

    iget-object v4, p0, Lpb/b;->b:[B

    invoke-virtual {p2, v2, v1, v4, v0}, LLb/z;->m(Ldb/d;[B[BI)V

    .line 33
    invoke-interface {p1}, Ldb/I;->getContext()Ldb/d;

    move-result-object v2

    invoke-virtual {p2, v2, v1}, LLb/z;->l(Ldb/d;[B)[B

    move-result-object p2

    iget-object v1, p0, Lpb/b;->b:[B

    invoke-static {p2, v0, v1, v5, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 34
    :goto_0
    sget-object p2, Lpb/b;->f:Lorg/slf4j/Logger;

    invoke-interface {p2}, Lorg/slf4j/Logger;->isTraceEnabled()Z

    move-result v1

    if-eqz v1, :cond_2

    .line 35
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "LM_COMPATIBILITY="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-interface {p1}, Ldb/I;->getContext()Ldb/d;

    move-result-object p1

    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    move-result-object p1

    invoke-interface {p1}, Ldb/i;->t0()I

    move-result p1

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-interface {p2, p1}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 36
    iget-object p1, p0, Lpb/b;->b:[B

    array-length v1, p1

    invoke-static {p1, v0, v1}, LNb/e;->f([BII)Ljava/lang/String;

    move-result-object p1

    invoke-interface {p2, p1}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    :cond_2
    return-void

    .line 37
    :goto_1
    new-instance p2, LLb/O;

    const-string v0, ""

    invoke-direct {p2, v0, p1}, LLb/O;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p2
.end method

.method public constructor <init>([B)V
    .locals 1

    .line 12
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 13
    iput-boolean v0, p0, Lpb/b;->c:Z

    .line 14
    invoke-static {}, LNb/b;->f()Ljava/security/MessageDigest;

    move-result-object v0

    iput-object v0, p0, Lpb/b;->a:Ljava/security/MessageDigest;

    .line 15
    iput-object p1, p0, Lpb/b;->b:[B

    return-void
.end method

.method public constructor <init>([BI)V
    .locals 1

    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 17
    iput-boolean v0, p0, Lpb/b;->c:Z

    .line 18
    invoke-static {}, LNb/b;->f()Ljava/security/MessageDigest;

    move-result-object v0

    iput-object v0, p0, Lpb/b;->a:Ljava/security/MessageDigest;

    .line 19
    iput-object p1, p0, Lpb/b;->b:[B

    .line 20
    iput p2, p0, Lpb/b;->e:I

    return-void
.end method

.method public constructor <init>([BZ)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lpb/b;-><init>([BZI)V

    return-void
.end method

.method public constructor <init>([BZI)V
    .locals 2

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 4
    iput-boolean v0, p0, Lpb/b;->c:Z

    .line 5
    invoke-static {}, LNb/b;->f()Ljava/security/MessageDigest;

    move-result-object v1

    iput-object v1, p0, Lpb/b;->a:Ljava/security/MessageDigest;

    .line 6
    iput-object p1, p0, Lpb/b;->b:[B

    .line 7
    iput p3, p0, Lpb/b;->e:I

    .line 8
    iput-boolean p2, p0, Lpb/b;->c:Z

    .line 9
    sget-object p2, Lpb/b;->f:Lorg/slf4j/Logger;

    invoke-interface {p2}, Lorg/slf4j/Logger;->isTraceEnabled()Z

    move-result p3

    if-eqz p3, :cond_0

    .line 10
    const-string p3, "macSigningKey:"

    invoke-interface {p2, p3}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 11
    array-length p3, p1

    invoke-static {p1, v0, p3}, LNb/e;->f([BII)Ljava/lang/String;

    move-result-object p1

    invoke-interface {p2, p1}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    :cond_0
    return-void
.end method

.method public static e(Ldb/i;J[BI)V
    .locals 5

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    const-wide/16 v2, -0x1

    .line 4
    .line 5
    cmp-long v4, p1, v0

    .line 6
    .line 7
    if-eqz v4, :cond_4

    .line 8
    .line 9
    cmp-long v0, p1, v2

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    goto :goto_1

    .line 14
    :cond_0
    invoke-interface {p0}, Ldb/i;->s()Ljava/util/TimeZone;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    new-instance v1, Ljava/util/Date;

    .line 19
    .line 20
    invoke-direct {v1}, Ljava/util/Date;-><init>()V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/util/TimeZone;->inDaylightTime(Ljava/util/Date;)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    const-wide/32 v1, 0x36ee80

    .line 28
    .line 29
    .line 30
    if-eqz v0, :cond_2

    .line 31
    .line 32
    invoke-interface {p0}, Ldb/i;->s()Ljava/util/TimeZone;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    new-instance v0, Ljava/util/Date;

    .line 37
    .line 38
    invoke-direct {v0, p1, p2}, Ljava/util/Date;-><init>(J)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0, v0}, Ljava/util/TimeZone;->inDaylightTime(Ljava/util/Date;)Z

    .line 42
    .line 43
    .line 44
    move-result p0

    .line 45
    if-eqz p0, :cond_1

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_1
    sub-long/2addr p1, v1

    .line 49
    goto :goto_0

    .line 50
    :cond_2
    invoke-interface {p0}, Ldb/i;->s()Ljava/util/TimeZone;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    new-instance v0, Ljava/util/Date;

    .line 55
    .line 56
    invoke-direct {v0, p1, p2}, Ljava/util/Date;-><init>(J)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0, v0}, Ljava/util/TimeZone;->inDaylightTime(Ljava/util/Date;)Z

    .line 60
    .line 61
    .line 62
    move-result p0

    .line 63
    if-eqz p0, :cond_3

    .line 64
    .line 65
    add-long/2addr p1, v1

    .line 66
    :cond_3
    :goto_0
    const-wide/16 v0, 0x3e8

    .line 67
    .line 68
    div-long/2addr p1, v0

    .line 69
    long-to-int p0, p1

    .line 70
    int-to-long p0, p0

    .line 71
    invoke-static {p0, p1, p3, p4}, LFb/a;->g(J[BI)V

    .line 72
    .line 73
    .line 74
    return-void

    .line 75
    :cond_4
    :goto_1
    invoke-static {v2, v3, p3, p4}, LFb/a;->g(J[BI)V

    .line 76
    .line 77
    .line 78
    return-void
.end method


# virtual methods
.method public a([BIIILlb/b;)Z
    .locals 4

    .line 1
    check-cast p5, Lpb/c;

    .line 2
    .line 3
    invoke-virtual {p5}, Lpb/c;->s0()I

    .line 4
    .line 5
    .line 6
    move-result p3

    .line 7
    and-int/lit8 p3, p3, 0x4

    .line 8
    .line 9
    const/4 p4, 0x0

    .line 10
    if-nez p3, :cond_0

    .line 11
    .line 12
    sget-object p1, Lpb/b;->f:Lorg/slf4j/Logger;

    .line 13
    .line 14
    const-string p2, "Expected signed response, but is not signed"

    .line 15
    .line 16
    invoke-interface {p1, p2}, Lorg/slf4j/Logger;->warn(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    return p4

    .line 20
    :cond_0
    iget-object p3, p0, Lpb/b;->b:[B

    .line 21
    .line 22
    array-length v0, p3

    .line 23
    invoke-virtual {p0, p3, p4, v0}, Lpb/b;->d([BII)V

    .line 24
    .line 25
    .line 26
    const/16 p3, 0xe

    .line 27
    .line 28
    invoke-virtual {p0, p1, p2, p3}, Lpb/b;->d([BII)V

    .line 29
    .line 30
    .line 31
    add-int/lit8 p3, p2, 0xe

    .line 32
    .line 33
    const/16 v0, 0x8

    .line 34
    .line 35
    new-array v1, v0, [B

    .line 36
    .line 37
    invoke-virtual {p5}, Lpb/c;->x0()I

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    int-to-long v2, v2

    .line 42
    invoke-static {v2, v3, v1, p4}, LFb/a;->g(J[BI)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p0, v1, p4, v0}, Lpb/b;->d([BII)V

    .line 46
    .line 47
    .line 48
    add-int/lit8 p2, p2, 0x16

    .line 49
    .line 50
    invoke-virtual {p5}, Lpb/c;->X()I

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    const/16 v2, 0x2e

    .line 55
    .line 56
    if-ne v1, v2, :cond_1

    .line 57
    .line 58
    move-object v1, p5

    .line 59
    check-cast v1, Lqb/t;

    .line 60
    .line 61
    invoke-virtual {p5}, Lpb/c;->t0()I

    .line 62
    .line 63
    .line 64
    move-result p5

    .line 65
    invoke-virtual {v1}, Lqb/t;->f1()I

    .line 66
    .line 67
    .line 68
    move-result v2

    .line 69
    sub-int/2addr p5, v2

    .line 70
    add-int/lit8 p5, p5, -0x16

    .line 71
    .line 72
    invoke-virtual {p0, p1, p2, p5}, Lpb/b;->d([BII)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {v1}, Lqb/t;->e1()[B

    .line 76
    .line 77
    .line 78
    move-result-object p2

    .line 79
    invoke-virtual {v1}, Lqb/t;->h1()I

    .line 80
    .line 81
    .line 82
    move-result p5

    .line 83
    invoke-virtual {v1}, Lqb/t;->f1()I

    .line 84
    .line 85
    .line 86
    move-result v1

    .line 87
    invoke-virtual {p0, p2, p5, v1}, Lpb/b;->d([BII)V

    .line 88
    .line 89
    .line 90
    goto :goto_0

    .line 91
    :cond_1
    invoke-virtual {p5}, Lpb/c;->t0()I

    .line 92
    .line 93
    .line 94
    move-result p5

    .line 95
    add-int/lit8 p5, p5, -0x16

    .line 96
    .line 97
    invoke-virtual {p0, p1, p2, p5}, Lpb/b;->d([BII)V

    .line 98
    .line 99
    .line 100
    :goto_0
    invoke-virtual {p0}, Lpb/b;->c()[B

    .line 101
    .line 102
    .line 103
    move-result-object p2

    .line 104
    const/4 p5, 0x0

    .line 105
    :goto_1
    if-ge p5, v0, :cond_4

    .line 106
    .line 107
    aget-byte v1, p2, p5

    .line 108
    .line 109
    add-int v2, p3, p5

    .line 110
    .line 111
    aget-byte v2, p1, v2

    .line 112
    .line 113
    if-eq v1, v2, :cond_3

    .line 114
    .line 115
    sget-object p5, Lpb/b;->f:Lorg/slf4j/Logger;

    .line 116
    .line 117
    invoke-interface {p5}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 118
    .line 119
    .line 120
    move-result v1

    .line 121
    if-eqz v1, :cond_2

    .line 122
    .line 123
    const-string v1, "signature verification failure"

    .line 124
    .line 125
    invoke-interface {p5, v1}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    new-instance v1, Ljava/lang/StringBuilder;

    .line 129
    .line 130
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 131
    .line 132
    .line 133
    const-string v2, "Expect: "

    .line 134
    .line 135
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 136
    .line 137
    .line 138
    invoke-static {p2, p4, v0}, LNb/e;->f([BII)Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object p2

    .line 142
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 143
    .line 144
    .line 145
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object p2

    .line 149
    invoke-interface {p5, p2}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    new-instance p2, Ljava/lang/StringBuilder;

    .line 153
    .line 154
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 155
    .line 156
    .line 157
    const-string p4, "Have: "

    .line 158
    .line 159
    invoke-virtual {p2, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 160
    .line 161
    .line 162
    invoke-static {p1, p3, v0}, LNb/e;->f([BII)Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object p1

    .line 166
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 167
    .line 168
    .line 169
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object p1

    .line 173
    invoke-interface {p5, p1}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 174
    .line 175
    .line 176
    :cond_2
    const/4 p1, 0x1

    .line 177
    return p1

    .line 178
    :cond_3
    add-int/lit8 p5, p5, 0x1

    .line 179
    .line 180
    goto :goto_1

    .line 181
    :cond_4
    return p4
.end method

.method public b([BIILlb/b;Llb/b;)V
    .locals 5

    .line 1
    sget-object v0, Lpb/b;->f:Lorg/slf4j/Logger;

    .line 2
    .line 3
    invoke-interface {v0}, Lorg/slf4j/Logger;->isTraceEnabled()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    new-instance v1, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 12
    .line 13
    .line 14
    const-string v2, "Signing with seq "

    .line 15
    .line 16
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    iget v2, p0, Lpb/b;->e:I

    .line 20
    .line 21
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-interface {v0, v1}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    :cond_0
    move-object v0, p4

    .line 32
    check-cast v0, Lpb/c;

    .line 33
    .line 34
    iget v1, p0, Lpb/b;->e:I

    .line 35
    .line 36
    invoke-virtual {v0, v1}, Lpb/c;->Q0(I)V

    .line 37
    .line 38
    .line 39
    if-eqz p5, :cond_1

    .line 40
    .line 41
    check-cast p5, Lpb/c;

    .line 42
    .line 43
    iget v0, p0, Lpb/b;->e:I

    .line 44
    .line 45
    add-int/lit8 v0, v0, 0x1

    .line 46
    .line 47
    invoke-virtual {p5, v0}, Lpb/c;->Q0(I)V

    .line 48
    .line 49
    .line 50
    :cond_1
    :try_start_0
    iget-object p5, p0, Lpb/b;->b:[B

    .line 51
    .line 52
    array-length v0, p5

    .line 53
    const/4 v1, 0x0

    .line 54
    invoke-virtual {p0, p5, v1, v0}, Lpb/b;->d([BII)V

    .line 55
    .line 56
    .line 57
    add-int/lit8 p5, p2, 0xe

    .line 58
    .line 59
    const/4 v0, 0x0

    .line 60
    :goto_0
    const/16 v2, 0x8

    .line 61
    .line 62
    if-ge v0, v2, :cond_2

    .line 63
    .line 64
    add-int v2, p5, v0

    .line 65
    .line 66
    aput-byte v1, p1, v2

    .line 67
    .line 68
    add-int/lit8 v0, v0, 0x1

    .line 69
    .line 70
    goto :goto_0

    .line 71
    :catchall_0
    move-exception p1

    .line 72
    goto :goto_4

    .line 73
    :catch_0
    move-exception p1

    .line 74
    goto :goto_2

    .line 75
    :cond_2
    iget v0, p0, Lpb/b;->e:I

    .line 76
    .line 77
    int-to-long v3, v0

    .line 78
    invoke-static {v3, v4, p1, p5}, LFb/a;->g(J[BI)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {p0, p1, p2, p3}, Lpb/b;->d([BII)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {p0}, Lpb/b;->c()[B

    .line 85
    .line 86
    .line 87
    move-result-object p2

    .line 88
    invoke-static {p2, v1, p1, p5, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 89
    .line 90
    .line 91
    iget-boolean p2, p0, Lpb/b;->c:Z

    .line 92
    .line 93
    if-eqz p2, :cond_3

    .line 94
    .line 95
    iput-boolean v1, p0, Lpb/b;->c:Z

    .line 96
    .line 97
    const-string p2, "BSRSPYL "

    .line 98
    .line 99
    invoke-virtual {p2}, Ljava/lang/String;->getBytes()[B

    .line 100
    .line 101
    .line 102
    move-result-object p2

    .line 103
    invoke-static {p2, v1, p1, p5, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 104
    .line 105
    .line 106
    :cond_3
    instance-of p1, p4, Ltb/f;

    .line 107
    .line 108
    if-eqz p1, :cond_4

    .line 109
    .line 110
    :goto_1
    iget p1, p0, Lpb/b;->e:I

    .line 111
    .line 112
    add-int/lit8 p1, p1, 0x1

    .line 113
    .line 114
    iput p1, p0, Lpb/b;->e:I

    .line 115
    .line 116
    goto :goto_3

    .line 117
    :cond_4
    iget p1, p0, Lpb/b;->e:I

    .line 118
    .line 119
    add-int/lit8 p1, p1, 0x2

    .line 120
    .line 121
    iput p1, p0, Lpb/b;->e:I

    .line 122
    .line 123
    goto :goto_3

    .line 124
    :goto_2
    :try_start_1
    sget-object p2, Lpb/b;->f:Lorg/slf4j/Logger;

    .line 125
    .line 126
    const-string p3, "Signature failed"

    .line 127
    .line 128
    invoke-interface {p2, p3, p1}, Lorg/slf4j/Logger;->error(Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 129
    .line 130
    .line 131
    instance-of p1, p4, Ltb/f;

    .line 132
    .line 133
    if-eqz p1, :cond_4

    .line 134
    .line 135
    goto :goto_1

    .line 136
    :goto_3
    return-void

    .line 137
    :goto_4
    instance-of p2, p4, Ltb/f;

    .line 138
    .line 139
    if-eqz p2, :cond_5

    .line 140
    .line 141
    iget p2, p0, Lpb/b;->e:I

    .line 142
    .line 143
    add-int/lit8 p2, p2, 0x1

    .line 144
    .line 145
    iput p2, p0, Lpb/b;->e:I

    .line 146
    .line 147
    goto :goto_5

    .line 148
    :cond_5
    iget p2, p0, Lpb/b;->e:I

    .line 149
    .line 150
    add-int/lit8 p2, p2, 0x2

    .line 151
    .line 152
    iput p2, p0, Lpb/b;->e:I

    .line 153
    .line 154
    :goto_5
    throw p1
.end method

.method public c()[B
    .locals 4

    .line 1
    iget-object v0, p0, Lpb/b;->a:Ljava/security/MessageDigest;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/security/MessageDigest;->digest()[B

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Lpb/b;->f:Lorg/slf4j/Logger;

    .line 8
    .line 9
    invoke-interface {v1}, Lorg/slf4j/Logger;->isTraceEnabled()Z

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    const/4 v3, 0x0

    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    const-string v2, "digest: "

    .line 17
    .line 18
    invoke-interface {v1, v2}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    array-length v2, v0

    .line 22
    invoke-static {v0, v3, v2}, LNb/e;->f([BII)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    invoke-interface {v1, v2}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    :cond_0
    iput v3, p0, Lpb/b;->d:I

    .line 30
    .line 31
    return-object v0
.end method

.method public d([BII)V
    .locals 3

    .line 1
    sget-object v0, Lpb/b;->f:Lorg/slf4j/Logger;

    .line 2
    .line 3
    invoke-interface {v0}, Lorg/slf4j/Logger;->isTraceEnabled()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    new-instance v1, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 12
    .line 13
    .line 14
    const-string v2, "update: "

    .line 15
    .line 16
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    iget v2, p0, Lpb/b;->d:I

    .line 20
    .line 21
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    const-string v2, " "

    .line 25
    .line 26
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    const-string v2, ":"

    .line 33
    .line 34
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v1, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-interface {v0, v1}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    const/16 v1, 0x100

    .line 48
    .line 49
    invoke-static {p3, v1}, Ljava/lang/Math;->min(II)I

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    invoke-static {p1, p2, v1}, LNb/e;->f([BII)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    invoke-interface {v0, v1}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    :cond_0
    if-nez p3, :cond_1

    .line 61
    .line 62
    return-void

    .line 63
    :cond_1
    iget-object v0, p0, Lpb/b;->a:Ljava/security/MessageDigest;

    .line 64
    .line 65
    invoke-virtual {v0, p1, p2, p3}, Ljava/security/MessageDigest;->update([BII)V

    .line 66
    .line 67
    .line 68
    iget p1, p0, Lpb/b;->d:I

    .line 69
    .line 70
    add-int/lit8 p1, p1, 0x1

    .line 71
    .line 72
    iput p1, p0, Lpb/b;->d:I

    .line 73
    .line 74
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 4

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "MacSigningKey="

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lpb/b;->b:[B

    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    array-length v3, v1

    .line 15
    invoke-static {v1, v2, v3}, LNb/e;->f([BII)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    return-object v0
.end method
