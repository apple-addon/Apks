.class public abstract LXb/y;
.super LZb/b;
.source "SourceFile"

# interfaces
.implements LZb/a;
.implements LXb/h0;


# static fields
.field public static final C:[B

.field public static final C1:B = -0x60t

.field public static final D:B = 0x0t

.field public static final E:B = 0x1t

.field public static final H:B = 0x4t

.field public static final I:B = 0x6t

.field public static final I1:B = -0x5ft

.field public static final K:B = 0x7t

.field public static final L:B = 0x8t

.field public static final M:B = 0xbt

.field public static final O:B = 0x10t

.field public static final Q:B = 0x25t

.field public static final T:B = 0x26t

.field public static final T1:B = -0x5et

.field public static final X:B = 0x2at

.field public static final Y:B = 0x2bt

.field public static final Z:B = 0x2dt

.field public static final b1:B = 0x2ft

.field public static final g1:B = 0x32t

.field public static final h1:B = 0x34t

.field public static final k0:B = 0x2et

.field public static final k1:B = 0x71t

.field public static final p1:B = 0x72t

.field public static final q1:B = 0x73t

.field public static final x1:B = 0x74t

.field public static final y1:B = 0x75t

.field public static z:LYb/f;


# instance fields
.field public c:B

.field public d:B

.field public e:I

.field public f:I

.field public g:I

.field public h:I

.field public i:I

.field public j:I

.field public k:I

.field public l:I

.field public m:I

.field public n:I

.field public o:I

.field public p:Z

.field public q:Z

.field public r:Z

.field public s:J

.field public t:I

.field public u:Z

.field public v:LXb/v;

.field public w:Ljava/lang/String;

.field public x:LXb/z;

.field public y:LXb/y;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    invoke-static {}, LYb/f;->c()LYb/f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sput-object v0, LXb/y;->z:LYb/f;

    .line 6
    .line 7
    const/16 v0, 0x18

    .line 8
    .line 9
    new-array v0, v0, [B

    .line 10
    .line 11
    fill-array-data v0, :array_0

    .line 12
    .line 13
    .line 14
    sput-object v0, LXb/y;->C:[B

    .line 15
    .line 16
    return-void

    .line 17
    :array_0
    .array-data 1
        -0x1t
        0x53t
        0x4dt
        0x42t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
    .end array-data
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, LZb/b;-><init>()V

    .line 2
    .line 3
    .line 4
    const-wide/16 v0, 0x1

    .line 5
    .line 6
    iput-wide v0, p0, LXb/y;->s:J

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, LXb/y;->v:LXb/v;

    .line 10
    .line 11
    iput-object v0, p0, LXb/y;->x:LXb/z;

    .line 12
    .line 13
    const/16 v0, 0x18

    .line 14
    .line 15
    iput-byte v0, p0, LXb/y;->d:B

    .line 16
    .line 17
    sget v0, LXb/h0;->Q5:I

    .line 18
    .line 19
    iput v0, p0, LXb/y;->k:I

    .line 20
    .line 21
    const/4 v0, 0x0

    .line 22
    iput v0, p0, LXb/y;->g:I

    .line 23
    .line 24
    return-void
.end method

.method public static B(J[BI)V
    .locals 3

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    cmp-long v2, p0, v0

    .line 4
    .line 5
    if-eqz v2, :cond_0

    .line 6
    .line 7
    const-wide v0, 0xa9730b66800L

    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    add-long/2addr p0, v0

    .line 13
    const-wide/16 v0, 0x2710

    .line 14
    .line 15
    mul-long p0, p0, v0

    .line 16
    .line 17
    :cond_0
    invoke-static {p0, p1, p2, p3}, LXb/y;->x(J[BI)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public static C(J[BI)V
    .locals 5

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    const-wide/16 v2, -0x1

    .line 4
    .line 5
    cmp-long v4, p0, v0

    .line 6
    .line 7
    if-eqz v4, :cond_4

    .line 8
    .line 9
    cmp-long v0, p0, v2

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    goto :goto_2

    .line 14
    :cond_0
    sget-object v0, LXb/h0;->a6:Ljava/util/TimeZone;

    .line 15
    .line 16
    monitor-enter v0

    .line 17
    :try_start_0
    new-instance v1, Ljava/util/Date;

    .line 18
    .line 19
    invoke-direct {v1}, Ljava/util/Date;-><init>()V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, v1}, Ljava/util/TimeZone;->inDaylightTime(Ljava/util/Date;)Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    const-wide/32 v2, 0x36ee80

    .line 27
    .line 28
    .line 29
    if-eqz v1, :cond_2

    .line 30
    .line 31
    new-instance v1, Ljava/util/Date;

    .line 32
    .line 33
    invoke-direct {v1, p0, p1}, Ljava/util/Date;-><init>(J)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0, v1}, Ljava/util/TimeZone;->inDaylightTime(Ljava/util/Date;)Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    if-eqz v1, :cond_1

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_1
    sub-long/2addr p0, v2

    .line 44
    goto :goto_0

    .line 45
    :catchall_0
    move-exception p0

    .line 46
    goto :goto_1

    .line 47
    :cond_2
    new-instance v1, Ljava/util/Date;

    .line 48
    .line 49
    invoke-direct {v1, p0, p1}, Ljava/util/Date;-><init>(J)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0, v1}, Ljava/util/TimeZone;->inDaylightTime(Ljava/util/Date;)Z

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    if-eqz v1, :cond_3

    .line 57
    .line 58
    add-long/2addr p0, v2

    .line 59
    :cond_3
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 60
    const-wide/16 v0, 0x3e8

    .line 61
    .line 62
    div-long/2addr p0, v0

    .line 63
    long-to-int p1, p0

    .line 64
    int-to-long p0, p1

    .line 65
    invoke-static {p0, p1, p2, p3}, LXb/y;->w(J[BI)V

    .line 66
    .line 67
    .line 68
    return-void

    .line 69
    :goto_1
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 70
    throw p0

    .line 71
    :cond_4
    :goto_2
    invoke-static {v2, v3, p2, p3}, LXb/y;->w(J[BI)V

    .line 72
    .line 73
    .line 74
    return-void
.end method

.method public static g([BI)I
    .locals 1

    .line 1
    aget-byte v0, p0, p1

    .line 2
    .line 3
    and-int/lit16 v0, v0, 0xff

    .line 4
    .line 5
    add-int/lit8 p1, p1, 0x1

    .line 6
    .line 7
    aget-byte p0, p0, p1

    .line 8
    .line 9
    and-int/lit16 p0, p0, 0xff

    .line 10
    .line 11
    shl-int/lit8 p0, p0, 0x8

    .line 12
    .line 13
    add-int/2addr v0, p0

    .line 14
    return v0
.end method

.method public static h([BI)I
    .locals 2

    .line 1
    aget-byte v0, p0, p1

    .line 2
    .line 3
    and-int/lit16 v0, v0, 0xff

    .line 4
    .line 5
    add-int/lit8 v1, p1, 0x1

    .line 6
    .line 7
    aget-byte v1, p0, v1

    .line 8
    .line 9
    and-int/lit16 v1, v1, 0xff

    .line 10
    .line 11
    shl-int/lit8 v1, v1, 0x8

    .line 12
    .line 13
    add-int/2addr v0, v1

    .line 14
    add-int/lit8 v1, p1, 0x2

    .line 15
    .line 16
    aget-byte v1, p0, v1

    .line 17
    .line 18
    and-int/lit16 v1, v1, 0xff

    .line 19
    .line 20
    shl-int/lit8 v1, v1, 0x10

    .line 21
    .line 22
    add-int/2addr v0, v1

    .line 23
    add-int/lit8 p1, p1, 0x3

    .line 24
    .line 25
    aget-byte p0, p0, p1

    .line 26
    .line 27
    and-int/lit16 p0, p0, 0xff

    .line 28
    .line 29
    shl-int/lit8 p0, p0, 0x18

    .line 30
    .line 31
    add-int/2addr v0, p0

    .line 32
    return v0
.end method

.method public static j([BI)J
    .locals 4

    .line 1
    invoke-static {p0, p1}, LXb/y;->h([BI)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    int-to-long v0, v0

    .line 6
    const-wide v2, 0xffffffffL

    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    and-long/2addr v0, v2

    .line 12
    add-int/lit8 p1, p1, 0x4

    .line 13
    .line 14
    invoke-static {p0, p1}, LXb/y;->h([BI)I

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    int-to-long p0, p0

    .line 19
    const/16 v2, 0x20

    .line 20
    .line 21
    shl-long/2addr p0, v2

    .line 22
    add-long/2addr v0, p0

    .line 23
    return-wide v0
.end method

.method public static p([BI)J
    .locals 4

    .line 1
    invoke-static {p0, p1}, LXb/y;->h([BI)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    add-int/lit8 p1, p1, 0x4

    .line 6
    .line 7
    invoke-static {p0, p1}, LXb/y;->h([BI)I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    int-to-long p0, p0

    .line 12
    const/16 v1, 0x20

    .line 13
    .line 14
    shl-long/2addr p0, v1

    .line 15
    int-to-long v0, v0

    .line 16
    const-wide v2, 0xffffffffL

    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    and-long/2addr v0, v2

    .line 22
    or-long/2addr p0, v0

    .line 23
    const-wide/16 v0, 0x2710

    .line 24
    .line 25
    div-long/2addr p0, v0

    .line 26
    const-wide v0, 0xa9730b66800L

    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    sub-long/2addr p0, v0

    .line 32
    return-wide p0
.end method

.method public static q([BI)J
    .locals 2

    .line 1
    invoke-static {p0, p1}, LXb/y;->h([BI)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    int-to-long p0, p0

    .line 6
    const-wide/16 v0, 0x3e8

    .line 7
    .line 8
    mul-long p0, p0, v0

    .line 9
    .line 10
    return-wide p0
.end method

.method public static v(J[BI)V
    .locals 1

    .line 1
    long-to-int v0, p0

    .line 2
    int-to-byte v0, v0

    .line 3
    aput-byte v0, p2, p3

    .line 4
    .line 5
    add-int/lit8 p3, p3, 0x1

    .line 6
    .line 7
    const/16 v0, 0x8

    .line 8
    .line 9
    shr-long/2addr p0, v0

    .line 10
    long-to-int p1, p0

    .line 11
    int-to-byte p0, p1

    .line 12
    aput-byte p0, p2, p3

    .line 13
    .line 14
    return-void
.end method

.method public static w(J[BI)V
    .locals 3

    .line 1
    long-to-int v0, p0

    .line 2
    int-to-byte v0, v0

    .line 3
    aput-byte v0, p2, p3

    .line 4
    .line 5
    add-int/lit8 v0, p3, 0x1

    .line 6
    .line 7
    const/16 v1, 0x8

    .line 8
    .line 9
    shr-long v1, p0, v1

    .line 10
    .line 11
    long-to-int v2, v1

    .line 12
    int-to-byte v1, v2

    .line 13
    aput-byte v1, p2, v0

    .line 14
    .line 15
    add-int/lit8 v0, p3, 0x2

    .line 16
    .line 17
    const/16 v1, 0x10

    .line 18
    .line 19
    shr-long v1, p0, v1

    .line 20
    .line 21
    long-to-int v2, v1

    .line 22
    int-to-byte v1, v2

    .line 23
    aput-byte v1, p2, v0

    .line 24
    .line 25
    add-int/lit8 p3, p3, 0x3

    .line 26
    .line 27
    const/16 v0, 0x18

    .line 28
    .line 29
    shr-long/2addr p0, v0

    .line 30
    long-to-int p1, p0

    .line 31
    int-to-byte p0, p1

    .line 32
    aput-byte p0, p2, p3

    .line 33
    .line 34
    return-void
.end method

.method public static x(J[BI)V
    .locals 3

    .line 1
    long-to-int v0, p0

    .line 2
    int-to-byte v0, v0

    .line 3
    aput-byte v0, p2, p3

    .line 4
    .line 5
    add-int/lit8 v0, p3, 0x1

    .line 6
    .line 7
    const/16 v1, 0x8

    .line 8
    .line 9
    shr-long v1, p0, v1

    .line 10
    .line 11
    long-to-int v2, v1

    .line 12
    int-to-byte v1, v2

    .line 13
    aput-byte v1, p2, v0

    .line 14
    .line 15
    add-int/lit8 v0, p3, 0x2

    .line 16
    .line 17
    const/16 v1, 0x10

    .line 18
    .line 19
    shr-long v1, p0, v1

    .line 20
    .line 21
    long-to-int v2, v1

    .line 22
    int-to-byte v1, v2

    .line 23
    aput-byte v1, p2, v0

    .line 24
    .line 25
    add-int/lit8 v0, p3, 0x3

    .line 26
    .line 27
    const/16 v1, 0x18

    .line 28
    .line 29
    shr-long v1, p0, v1

    .line 30
    .line 31
    long-to-int v2, v1

    .line 32
    int-to-byte v1, v2

    .line 33
    aput-byte v1, p2, v0

    .line 34
    .line 35
    add-int/lit8 v0, p3, 0x4

    .line 36
    .line 37
    const/16 v1, 0x20

    .line 38
    .line 39
    shr-long v1, p0, v1

    .line 40
    .line 41
    long-to-int v2, v1

    .line 42
    int-to-byte v1, v2

    .line 43
    aput-byte v1, p2, v0

    .line 44
    .line 45
    add-int/lit8 v0, p3, 0x5

    .line 46
    .line 47
    const/16 v1, 0x28

    .line 48
    .line 49
    shr-long v1, p0, v1

    .line 50
    .line 51
    long-to-int v2, v1

    .line 52
    int-to-byte v1, v2

    .line 53
    aput-byte v1, p2, v0

    .line 54
    .line 55
    add-int/lit8 v0, p3, 0x6

    .line 56
    .line 57
    const/16 v1, 0x30

    .line 58
    .line 59
    shr-long v1, p0, v1

    .line 60
    .line 61
    long-to-int v2, v1

    .line 62
    int-to-byte v1, v2

    .line 63
    aput-byte v1, p2, v0

    .line 64
    .line 65
    add-int/lit8 p3, p3, 0x7

    .line 66
    .line 67
    const/16 v0, 0x38

    .line 68
    .line 69
    shr-long/2addr p0, v0

    .line 70
    long-to-int p1, p0

    .line 71
    int-to-byte p0, p1

    .line 72
    aput-byte p0, p2, p3

    .line 73
    .line 74
    return-void
.end method


# virtual methods
.method public A(Ljava/lang/String;[BIZ)I
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p4, :cond_1

    .line 3
    .line 4
    :try_start_0
    iget p4, p0, LXb/y;->e:I

    .line 5
    .line 6
    sub-int p4, p3, p4

    .line 7
    .line 8
    rem-int/lit8 p4, p4, 0x2
    :try_end_0
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_0 .. :try_end_0} :catch_2

    .line 9
    .line 10
    if-eqz p4, :cond_0

    .line 11
    .line 12
    add-int/lit8 p4, p3, 0x1

    .line 13
    .line 14
    :try_start_1
    aput-byte v0, p2, p3

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :catch_0
    move-exception p1

    .line 18
    goto :goto_1

    .line 19
    :cond_0
    move p4, p3

    .line 20
    :goto_0
    const-string v1, "UTF-16LE"

    .line 21
    .line 22
    invoke-virtual {p1, v1}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    mul-int/lit8 v2, v2, 0x2

    .line 31
    .line 32
    invoke-static {v1, v0, p2, p4, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 36
    .line 37
    .line 38
    move-result p1
    :try_end_1
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_1 .. :try_end_1} :catch_0

    .line 39
    mul-int/lit8 p1, p1, 0x2

    .line 40
    .line 41
    add-int/2addr p4, p1

    .line 42
    add-int/lit8 p1, p4, 0x1

    .line 43
    .line 44
    :try_start_2
    aput-byte v0, p2, p4
    :try_end_2
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_2 .. :try_end_2} :catch_1

    .line 45
    .line 46
    add-int/lit8 p4, p4, 0x2

    .line 47
    .line 48
    :try_start_3
    aput-byte v0, p2, p1
    :try_end_3
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_3 .. :try_end_3} :catch_0

    .line 49
    .line 50
    goto :goto_2

    .line 51
    :catch_1
    move-exception p2

    .line 52
    move p4, p1

    .line 53
    move-object p1, p2

    .line 54
    goto :goto_1

    .line 55
    :catch_2
    move-exception p1

    .line 56
    move p4, p3

    .line 57
    goto :goto_1

    .line 58
    :cond_1
    :try_start_4
    sget-object p4, LXb/h0;->c6:Ljava/lang/String;

    .line 59
    .line 60
    invoke-virtual {p1, p4}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    array-length p4, p1

    .line 65
    invoke-static {p1, v0, p2, p3, p4}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 66
    .line 67
    .line 68
    array-length p1, p1
    :try_end_4
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_4 .. :try_end_4} :catch_2

    .line 69
    add-int/2addr p1, p3

    .line 70
    add-int/lit8 p4, p1, 0x1

    .line 71
    .line 72
    :try_start_5
    aput-byte v0, p2, p1
    :try_end_5
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_5 .. :try_end_5} :catch_0

    .line 73
    .line 74
    goto :goto_2

    .line 75
    :goto_1
    sget p2, LYb/f;->b:I

    .line 76
    .line 77
    const/4 v0, 0x1

    .line 78
    if-le p2, v0, :cond_2

    .line 79
    .line 80
    sget-object p2, LXb/y;->z:LYb/f;

    .line 81
    .line 82
    invoke-virtual {p1, p2}, Ljava/lang/Throwable;->printStackTrace(Ljava/io/PrintStream;)V

    .line 83
    .line 84
    .line 85
    :cond_2
    :goto_2
    sub-int/2addr p4, p3

    .line 86
    return p4
.end method

.method public a([BI)I
    .locals 6

    .line 1
    iput p2, p0, LXb/y;->e:I

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, LXb/y;->e([BI)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    add-int/2addr v0, p2

    .line 8
    add-int/lit8 v1, v0, 0x1

    .line 9
    .line 10
    aget-byte v0, p1, v0

    .line 11
    .line 12
    iput v0, p0, LXb/y;->n:I

    .line 13
    .line 14
    const/4 v2, 0x5

    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    invoke-virtual {p0, p1, v1}, LXb/y;->k([BI)I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    iget v3, p0, LXb/y;->n:I

    .line 22
    .line 23
    mul-int/lit8 v3, v3, 0x2

    .line 24
    .line 25
    if-eq v0, v3, :cond_0

    .line 26
    .line 27
    sget v3, LYb/f;->b:I

    .line 28
    .line 29
    if-lt v3, v2, :cond_0

    .line 30
    .line 31
    sget-object v3, LXb/y;->z:LYb/f;

    .line 32
    .line 33
    new-instance v4, Ljava/lang/StringBuilder;

    .line 34
    .line 35
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 36
    .line 37
    .line 38
    const-string v5, "wordCount * 2="

    .line 39
    .line 40
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    iget v5, p0, LXb/y;->n:I

    .line 44
    .line 45
    mul-int/lit8 v5, v5, 0x2

    .line 46
    .line 47
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    const-string v5, " but readParameterWordsWireFormat returned "

    .line 51
    .line 52
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    invoke-virtual {v3, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    :cond_0
    iget v0, p0, LXb/y;->n:I

    .line 66
    .line 67
    mul-int/lit8 v0, v0, 0x2

    .line 68
    .line 69
    add-int/2addr v1, v0

    .line 70
    :cond_1
    invoke-static {p1, v1}, LXb/y;->g([BI)I

    .line 71
    .line 72
    .line 73
    move-result v0

    .line 74
    iput v0, p0, LXb/y;->o:I

    .line 75
    .line 76
    add-int/lit8 v1, v1, 0x2

    .line 77
    .line 78
    if-eqz v0, :cond_3

    .line 79
    .line 80
    invoke-virtual {p0, p1, v1}, LXb/y;->d([BI)I

    .line 81
    .line 82
    .line 83
    move-result p1

    .line 84
    iget v0, p0, LXb/y;->o:I

    .line 85
    .line 86
    if-eq p1, v0, :cond_2

    .line 87
    .line 88
    sget v0, LYb/f;->b:I

    .line 89
    .line 90
    if-lt v0, v2, :cond_2

    .line 91
    .line 92
    sget-object v0, LXb/y;->z:LYb/f;

    .line 93
    .line 94
    new-instance v2, Ljava/lang/StringBuilder;

    .line 95
    .line 96
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 97
    .line 98
    .line 99
    const-string v3, "byteCount="

    .line 100
    .line 101
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    iget v3, p0, LXb/y;->o:I

    .line 105
    .line 106
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    const-string v3, " but readBytesWireFormat returned "

    .line 110
    .line 111
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 115
    .line 116
    .line 117
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    invoke-virtual {v0, p1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    :cond_2
    iget p1, p0, LXb/y;->o:I

    .line 125
    .line 126
    add-int/2addr v1, p1

    .line 127
    :cond_3
    sub-int/2addr v1, p2

    .line 128
    iput v1, p0, LXb/y;->f:I

    .line 129
    .line 130
    return v1
.end method

.method public b([BI)I
    .locals 8

    .line 1
    iput p2, p0, LXb/y;->e:I

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, LXb/y;->u([BI)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    add-int/2addr v0, p2

    .line 8
    add-int/lit8 v1, v0, 0x1

    .line 9
    .line 10
    invoke-virtual {p0, p1, v1}, LXb/y;->y([BI)I

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    div-int/lit8 v3, v2, 0x2

    .line 15
    .line 16
    and-int/lit16 v3, v3, 0xff

    .line 17
    .line 18
    int-to-byte v3, v3

    .line 19
    aput-byte v3, p1, v0

    .line 20
    .line 21
    add-int/2addr v1, v2

    .line 22
    div-int/lit8 v2, v2, 0x2

    .line 23
    .line 24
    iput v2, p0, LXb/y;->n:I

    .line 25
    .line 26
    add-int/lit8 v0, v1, 0x2

    .line 27
    .line 28
    invoke-virtual {p0, p1, v0}, LXb/y;->t([BI)I

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    iput v0, p0, LXb/y;->o:I

    .line 33
    .line 34
    add-int/lit8 v2, v1, 0x1

    .line 35
    .line 36
    and-int/lit16 v3, v0, 0xff

    .line 37
    .line 38
    int-to-byte v3, v3

    .line 39
    aput-byte v3, p1, v1

    .line 40
    .line 41
    add-int/lit8 v1, v1, 0x2

    .line 42
    .line 43
    shr-int/lit8 v3, v0, 0x8

    .line 44
    .line 45
    and-int/lit16 v3, v3, 0xff

    .line 46
    .line 47
    int-to-byte v3, v3

    .line 48
    aput-byte v3, p1, v2

    .line 49
    .line 50
    add-int/2addr v1, v0

    .line 51
    sub-int v5, v1, p2

    .line 52
    .line 53
    iput v5, p0, LXb/y;->f:I

    .line 54
    .line 55
    iget-object v2, p0, LXb/y;->x:LXb/z;

    .line 56
    .line 57
    if-eqz v2, :cond_0

    .line 58
    .line 59
    iget v4, p0, LXb/y;->e:I

    .line 60
    .line 61
    iget-object v7, p0, LXb/y;->y:LXb/y;

    .line 62
    .line 63
    move-object v3, p1

    .line 64
    move-object v6, p0

    .line 65
    invoke-virtual/range {v2 .. v7}, LXb/z;->b([BIILXb/y;LXb/y;)V

    .line 66
    .line 67
    .line 68
    :cond_0
    iget p1, p0, LXb/y;->f:I

    .line 69
    .line 70
    return p1
.end method

.method public c()Z
    .locals 2

    .line 1
    iget-byte v0, p0, LXb/y;->d:B

    .line 2
    .line 3
    const/16 v1, 0x80

    .line 4
    .line 5
    and-int/2addr v0, v1

    .line 6
    if-ne v0, v1, :cond_0

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    return v0
.end method

.method public abstract d([BI)I
.end method

.method public e([BI)I
    .locals 1

    .line 1
    add-int/lit8 v0, p2, 0x4

    .line 2
    .line 3
    aget-byte v0, p1, v0

    .line 4
    .line 5
    iput-byte v0, p0, LXb/y;->c:B

    .line 6
    .line 7
    add-int/lit8 v0, p2, 0x5

    .line 8
    .line 9
    invoke-static {p1, v0}, LXb/y;->h([BI)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    iput v0, p0, LXb/y;->h:I

    .line 14
    .line 15
    add-int/lit8 v0, p2, 0x9

    .line 16
    .line 17
    aget-byte v0, p1, v0

    .line 18
    .line 19
    iput-byte v0, p0, LXb/y;->d:B

    .line 20
    .line 21
    add-int/lit8 v0, p2, 0xa

    .line 22
    .line 23
    invoke-static {p1, v0}, LXb/y;->g([BI)I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    iput v0, p0, LXb/y;->i:I

    .line 28
    .line 29
    add-int/lit8 v0, p2, 0x18

    .line 30
    .line 31
    invoke-static {p1, v0}, LXb/y;->g([BI)I

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    iput v0, p0, LXb/y;->j:I

    .line 36
    .line 37
    add-int/lit8 v0, p2, 0x1a

    .line 38
    .line 39
    invoke-static {p1, v0}, LXb/y;->g([BI)I

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    iput v0, p0, LXb/y;->k:I

    .line 44
    .line 45
    add-int/lit8 v0, p2, 0x1c

    .line 46
    .line 47
    invoke-static {p1, v0}, LXb/y;->g([BI)I

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    iput v0, p0, LXb/y;->l:I

    .line 52
    .line 53
    add-int/lit8 p2, p2, 0x1e

    .line 54
    .line 55
    invoke-static {p1, p2}, LXb/y;->g([BI)I

    .line 56
    .line 57
    .line 58
    move-result p1

    .line 59
    iput p1, p0, LXb/y;->m:I

    .line 60
    .line 61
    const/16 p1, 0x20

    .line 62
    .line 63
    return p1
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    instance-of v0, p1, LXb/y;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, LXb/y;

    .line 6
    .line 7
    iget p1, p1, LXb/y;->m:I

    .line 8
    .line 9
    iget v0, p0, LXb/y;->m:I

    .line 10
    .line 11
    if-ne p1, v0, :cond_0

    .line 12
    .line 13
    const/4 p1, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 p1, 0x0

    .line 16
    :goto_0
    return p1
.end method

.method public hashCode()I
    .locals 1

    .line 1
    iget v0, p0, LXb/y;->m:I

    .line 2
    .line 3
    return v0
.end method

.method public abstract k([BI)I
.end method

.method public l([BI)Ljava/lang/String;
    .locals 2

    .line 1
    const/16 v0, 0x100

    .line 2
    .line 3
    iget-boolean v1, p0, LXb/y;->p:Z

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2, v0, v1}, LXb/y;->n([BIIZ)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public m([BIIIZ)Ljava/lang/String;
    .locals 4

    .line 1
    const-string v0, "zero termination not found"

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/16 v2, 0x80

    .line 5
    .line 6
    if-eqz p5, :cond_6

    .line 7
    .line 8
    :try_start_0
    iget p5, p0, LXb/y;->e:I

    .line 9
    .line 10
    sub-int p5, p2, p5

    .line 11
    .line 12
    rem-int/lit8 p5, p5, 0x2

    .line 13
    .line 14
    if-eqz p5, :cond_0

    .line 15
    .line 16
    add-int/lit8 p2, p2, 0x1

    .line 17
    .line 18
    :cond_0
    :goto_0
    add-int p5, p2, v1

    .line 19
    .line 20
    add-int/lit8 v3, p5, 0x1

    .line 21
    .line 22
    if-ge v3, p3, :cond_5

    .line 23
    .line 24
    aget-byte p5, p1, p5

    .line 25
    .line 26
    if-nez p5, :cond_1

    .line 27
    .line 28
    aget-byte p5, p1, v3

    .line 29
    .line 30
    if-nez p5, :cond_1

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :catch_0
    move-exception p1

    .line 34
    goto :goto_4

    .line 35
    :cond_1
    if-le v1, p4, :cond_4

    .line 36
    .line 37
    sget p3, LYb/f;->b:I

    .line 38
    .line 39
    if-lez p3, :cond_3

    .line 40
    .line 41
    sget-object p3, Ljava/lang/System;->err:Ljava/io/PrintStream;

    .line 42
    .line 43
    if-ge p4, v2, :cond_2

    .line 44
    .line 45
    add-int/lit8 v2, p4, 0x8

    .line 46
    .line 47
    :cond_2
    invoke-static {p3, p1, p2, v2}, LYb/e;->a(Ljava/io/PrintStream;[BII)V

    .line 48
    .line 49
    .line 50
    :cond_3
    new-instance p1, Ljava/lang/RuntimeException;

    .line 51
    .line 52
    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw p1

    .line 56
    :cond_4
    add-int/lit8 v1, v1, 0x2

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_5
    :goto_1
    new-instance p3, Ljava/lang/String;

    .line 60
    .line 61
    const-string p4, "UTF-16LE"

    .line 62
    .line 63
    invoke-direct {p3, p1, p2, v1, p4}, Ljava/lang/String;-><init>([BIILjava/lang/String;)V

    .line 64
    .line 65
    .line 66
    goto :goto_5

    .line 67
    :cond_6
    :goto_2
    if-ge p2, p3, :cond_b

    .line 68
    .line 69
    add-int p5, p2, v1

    .line 70
    .line 71
    aget-byte p5, p1, p5

    .line 72
    .line 73
    if-nez p5, :cond_7

    .line 74
    .line 75
    goto :goto_3

    .line 76
    :cond_7
    if-le v1, p4, :cond_a

    .line 77
    .line 78
    sget p3, LYb/f;->b:I

    .line 79
    .line 80
    if-lez p3, :cond_9

    .line 81
    .line 82
    sget-object p3, Ljava/lang/System;->err:Ljava/io/PrintStream;

    .line 83
    .line 84
    if-ge p4, v2, :cond_8

    .line 85
    .line 86
    add-int/lit8 v2, p4, 0x8

    .line 87
    .line 88
    :cond_8
    invoke-static {p3, p1, p2, v2}, LYb/e;->a(Ljava/io/PrintStream;[BII)V

    .line 89
    .line 90
    .line 91
    :cond_9
    new-instance p1, Ljava/lang/RuntimeException;

    .line 92
    .line 93
    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    throw p1

    .line 97
    :cond_a
    add-int/lit8 v1, v1, 0x1

    .line 98
    .line 99
    goto :goto_2

    .line 100
    :cond_b
    :goto_3
    new-instance p3, Ljava/lang/String;

    .line 101
    .line 102
    sget-object p4, LXb/h0;->c6:Ljava/lang/String;

    .line 103
    .line 104
    invoke-direct {p3, p1, p2, v1, p4}, Ljava/lang/String;-><init>([BIILjava/lang/String;)V
    :try_end_0
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_0 .. :try_end_0} :catch_0

    .line 105
    .line 106
    .line 107
    goto :goto_5

    .line 108
    :goto_4
    sget p2, LYb/f;->b:I

    .line 109
    .line 110
    const/4 p3, 0x1

    .line 111
    if-le p2, p3, :cond_c

    .line 112
    .line 113
    sget-object p2, LXb/y;->z:LYb/f;

    .line 114
    .line 115
    invoke-virtual {p1, p2}, Ljava/lang/Throwable;->printStackTrace(Ljava/io/PrintStream;)V

    .line 116
    .line 117
    .line 118
    :cond_c
    const/4 p3, 0x0

    .line 119
    :goto_5
    return-object p3
.end method

.method public n([BIIZ)Ljava/lang/String;
    .locals 4

    .line 1
    const-string v0, "zero termination not found"

    .line 2
    .line 3
    const/16 v1, 0x80

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-eqz p4, :cond_5

    .line 7
    .line 8
    :try_start_0
    iget p4, p0, LXb/y;->e:I

    .line 9
    .line 10
    sub-int p4, p2, p4

    .line 11
    .line 12
    rem-int/lit8 p4, p4, 0x2

    .line 13
    .line 14
    if-eqz p4, :cond_0

    .line 15
    .line 16
    add-int/lit8 p2, p2, 0x1

    .line 17
    .line 18
    :cond_0
    add-int p4, p2, v2

    .line 19
    .line 20
    aget-byte v3, p1, p4

    .line 21
    .line 22
    if-nez v3, :cond_2

    .line 23
    .line 24
    add-int/lit8 p4, p4, 0x1

    .line 25
    .line 26
    aget-byte p4, p1, p4

    .line 27
    .line 28
    if-eqz p4, :cond_1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    new-instance p3, Ljava/lang/String;

    .line 32
    .line 33
    const-string p4, "UTF-16LE"

    .line 34
    .line 35
    invoke-direct {p3, p1, p2, v2, p4}, Ljava/lang/String;-><init>([BIILjava/lang/String;)V

    .line 36
    .line 37
    .line 38
    goto :goto_2

    .line 39
    :catch_0
    move-exception p1

    .line 40
    goto :goto_1

    .line 41
    :cond_2
    :goto_0
    add-int/lit8 v2, v2, 0x2

    .line 42
    .line 43
    if-le v2, p3, :cond_0

    .line 44
    .line 45
    sget p4, LYb/f;->b:I

    .line 46
    .line 47
    if-lez p4, :cond_4

    .line 48
    .line 49
    sget-object p4, Ljava/lang/System;->err:Ljava/io/PrintStream;

    .line 50
    .line 51
    if-ge p3, v1, :cond_3

    .line 52
    .line 53
    add-int/lit8 v1, p3, 0x8

    .line 54
    .line 55
    :cond_3
    invoke-static {p4, p1, p2, v1}, LYb/e;->a(Ljava/io/PrintStream;[BII)V

    .line 56
    .line 57
    .line 58
    :cond_4
    new-instance p1, Ljava/lang/RuntimeException;

    .line 59
    .line 60
    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    throw p1

    .line 64
    :cond_5
    add-int p4, p2, v2

    .line 65
    .line 66
    aget-byte p4, p1, p4

    .line 67
    .line 68
    if-eqz p4, :cond_8

    .line 69
    .line 70
    add-int/lit8 v2, v2, 0x1

    .line 71
    .line 72
    if-le v2, p3, :cond_5

    .line 73
    .line 74
    sget p4, LYb/f;->b:I

    .line 75
    .line 76
    if-lez p4, :cond_7

    .line 77
    .line 78
    sget-object p4, Ljava/lang/System;->err:Ljava/io/PrintStream;

    .line 79
    .line 80
    if-ge p3, v1, :cond_6

    .line 81
    .line 82
    add-int/lit8 v1, p3, 0x8

    .line 83
    .line 84
    :cond_6
    invoke-static {p4, p1, p2, v1}, LYb/e;->a(Ljava/io/PrintStream;[BII)V

    .line 85
    .line 86
    .line 87
    :cond_7
    new-instance p1, Ljava/lang/RuntimeException;

    .line 88
    .line 89
    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    throw p1

    .line 93
    :cond_8
    new-instance p3, Ljava/lang/String;

    .line 94
    .line 95
    sget-object p4, LXb/h0;->c6:Ljava/lang/String;

    .line 96
    .line 97
    invoke-direct {p3, p1, p2, v2, p4}, Ljava/lang/String;-><init>([BIILjava/lang/String;)V
    :try_end_0
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_0 .. :try_end_0} :catch_0

    .line 98
    .line 99
    .line 100
    goto :goto_2

    .line 101
    :goto_1
    sget p2, LYb/f;->b:I

    .line 102
    .line 103
    const/4 p3, 0x1

    .line 104
    if-le p2, p3, :cond_9

    .line 105
    .line 106
    sget-object p2, LXb/y;->z:LYb/f;

    .line 107
    .line 108
    invoke-virtual {p1, p2}, Ljava/lang/Throwable;->printStackTrace(Ljava/io/PrintStream;)V

    .line 109
    .line 110
    .line 111
    :cond_9
    const/4 p3, 0x0

    .line 112
    :goto_2
    return-object p3
.end method

.method public o([BII)I
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    add-int v1, p2, v0

    .line 3
    .line 4
    aget-byte v1, p1, v1

    .line 5
    .line 6
    if-eqz v1, :cond_1

    .line 7
    .line 8
    add-int/lit8 v1, v0, 0x1

    .line 9
    .line 10
    if-gt v0, p3, :cond_0

    .line 11
    .line 12
    move v0, v1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    new-instance p1, Ljava/lang/RuntimeException;

    .line 15
    .line 16
    new-instance p2, Ljava/lang/StringBuilder;

    .line 17
    .line 18
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 19
    .line 20
    .line 21
    const-string p3, "zero termination not found: "

    .line 22
    .line 23
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    throw p1

    .line 37
    :cond_1
    return v0
.end method

.method public r()V
    .locals 1

    .line 1
    const/16 v0, 0x18

    .line 2
    .line 3
    iput-byte v0, p0, LXb/y;->d:B

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    iput v0, p0, LXb/y;->i:I

    .line 7
    .line 8
    iput v0, p0, LXb/y;->h:I

    .line 9
    .line 10
    iput-boolean v0, p0, LXb/y;->q:Z

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    iput-object v0, p0, LXb/y;->x:LXb/z;

    .line 14
    .line 15
    return-void
.end method

.method public s(Ljava/lang/String;I)I
    .locals 2

    .line 1
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    add-int/lit8 v0, v0, 0x1

    .line 6
    .line 7
    iget-boolean v1, p0, LXb/y;->p:Z

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    mul-int/lit8 p1, p1, 0x2

    .line 16
    .line 17
    add-int/lit8 v0, p1, 0x2

    .line 18
    .line 19
    rem-int/lit8 p2, p2, 0x2

    .line 20
    .line 21
    if-eqz p2, :cond_0

    .line 22
    .line 23
    add-int/lit8 p1, p1, 0x3

    .line 24
    .line 25
    move v0, p1

    .line 26
    :cond_0
    return v0
.end method

.method public abstract t([BI)I
.end method

.method public toString()Ljava/lang/String;
    .locals 6

    .line 1
    iget-byte v0, p0, LXb/y;->c:B

    .line 2
    .line 3
    const/4 v1, 0x4

    .line 4
    if-eqz v0, :cond_c

    .line 5
    .line 6
    const/4 v2, 0x1

    .line 7
    if-eq v0, v2, :cond_b

    .line 8
    .line 9
    if-eq v0, v1, :cond_a

    .line 10
    .line 11
    const/16 v2, 0x10

    .line 12
    .line 13
    if-eq v0, v2, :cond_9

    .line 14
    .line 15
    const/16 v2, 0x32

    .line 16
    .line 17
    if-eq v0, v2, :cond_8

    .line 18
    .line 19
    const/16 v2, 0x34

    .line 20
    .line 21
    if-eq v0, v2, :cond_7

    .line 22
    .line 23
    const/4 v2, 0x6

    .line 24
    if-eq v0, v2, :cond_6

    .line 25
    .line 26
    const/4 v2, 0x7

    .line 27
    if-eq v0, v2, :cond_5

    .line 28
    .line 29
    const/16 v2, 0x8

    .line 30
    .line 31
    if-eq v0, v2, :cond_4

    .line 32
    .line 33
    const/16 v2, 0x25

    .line 34
    .line 35
    if-eq v0, v2, :cond_3

    .line 36
    .line 37
    const/16 v2, 0x26

    .line 38
    .line 39
    if-eq v0, v2, :cond_2

    .line 40
    .line 41
    const/16 v2, 0x2a

    .line 42
    .line 43
    if-eq v0, v2, :cond_1

    .line 44
    .line 45
    const/16 v2, 0x2b

    .line 46
    .line 47
    if-eq v0, v2, :cond_0

    .line 48
    .line 49
    packed-switch v0, :pswitch_data_0

    .line 50
    .line 51
    .line 52
    packed-switch v0, :pswitch_data_1

    .line 53
    .line 54
    .line 55
    packed-switch v0, :pswitch_data_2

    .line 56
    .line 57
    .line 58
    const-string v0, "UNKNOWN"

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :pswitch_0
    const-string v0, "SMB_COM_TREE_CONNECT_ANDX"

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :pswitch_1
    const-string v0, "SMB_COM_LOGOFF_ANDX"

    .line 65
    .line 66
    goto :goto_0

    .line 67
    :pswitch_2
    const-string v0, "SMB_COM_SESSION_SETUP_ANDX"

    .line 68
    .line 69
    goto :goto_0

    .line 70
    :pswitch_3
    const-string v0, "SMB_COM_NEGOTIATE"

    .line 71
    .line 72
    goto :goto_0

    .line 73
    :pswitch_4
    const-string v0, "SMB_COM_TREE_DISCONNECT"

    .line 74
    .line 75
    goto :goto_0

    .line 76
    :pswitch_5
    const-string v0, "SMB_COM_WRITE_ANDX"

    .line 77
    .line 78
    goto :goto_0

    .line 79
    :pswitch_6
    const-string v0, "SMB_COM_READ_ANDX"

    .line 80
    .line 81
    goto :goto_0

    .line 82
    :pswitch_7
    const-string v0, "SMB_COM_OPEN_ANDX"

    .line 83
    .line 84
    goto :goto_0

    .line 85
    :pswitch_8
    const-string v0, "SMB_COM_NT_CREATE_ANDX"

    .line 86
    .line 87
    goto :goto_0

    .line 88
    :pswitch_9
    const-string v0, "SMB_COM_NT_TRANSACT_SECONDARY"

    .line 89
    .line 90
    goto :goto_0

    .line 91
    :pswitch_a
    const-string v0, "SMB_COM_NT_TRANSACT"

    .line 92
    .line 93
    goto :goto_0

    .line 94
    :cond_0
    const-string v0, "SMB_COM_ECHO"

    .line 95
    .line 96
    goto :goto_0

    .line 97
    :cond_1
    const-string v0, "SMB_COM_MOVE"

    .line 98
    .line 99
    goto :goto_0

    .line 100
    :cond_2
    const-string v0, "SMB_COM_TRANSACTION_SECONDARY"

    .line 101
    .line 102
    goto :goto_0

    .line 103
    :cond_3
    const-string v0, "SMB_COM_TRANSACTION"

    .line 104
    .line 105
    goto :goto_0

    .line 106
    :cond_4
    const-string v0, "SMB_COM_QUERY_INFORMATION"

    .line 107
    .line 108
    goto :goto_0

    .line 109
    :cond_5
    const-string v0, "SMB_COM_RENAME"

    .line 110
    .line 111
    goto :goto_0

    .line 112
    :cond_6
    const-string v0, "SMB_COM_DELETE"

    .line 113
    .line 114
    goto :goto_0

    .line 115
    :cond_7
    const-string v0, "SMB_COM_FIND_CLOSE2"

    .line 116
    .line 117
    goto :goto_0

    .line 118
    :cond_8
    const-string v0, "SMB_COM_TRANSACTION2"

    .line 119
    .line 120
    goto :goto_0

    .line 121
    :cond_9
    const-string v0, "SMB_COM_CHECK_DIRECTORY"

    .line 122
    .line 123
    goto :goto_0

    .line 124
    :cond_a
    const-string v0, "SMB_COM_CLOSE"

    .line 125
    .line 126
    goto :goto_0

    .line 127
    :cond_b
    const-string v0, "SMB_COM_DELETE_DIRECTORY"

    .line 128
    .line 129
    goto :goto_0

    .line 130
    :cond_c
    const-string v0, "SMB_COM_CREATE_DIRECTORY"

    .line 131
    .line 132
    :goto_0
    iget v2, p0, LXb/y;->h:I

    .line 133
    .line 134
    if-nez v2, :cond_d

    .line 135
    .line 136
    const-string v2, "0"

    .line 137
    .line 138
    goto :goto_1

    .line 139
    :cond_d
    invoke-static {v2}, LXb/i0;->a(I)Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v2

    .line 143
    :goto_1
    new-instance v3, Ljava/lang/String;

    .line 144
    .line 145
    new-instance v4, Ljava/lang/StringBuilder;

    .line 146
    .line 147
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 148
    .line 149
    .line 150
    const-string v5, "command="

    .line 151
    .line 152
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 153
    .line 154
    .line 155
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 156
    .line 157
    .line 158
    const-string v0, ",received="

    .line 159
    .line 160
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 161
    .line 162
    .line 163
    iget-boolean v0, p0, LXb/y;->q:Z

    .line 164
    .line 165
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 166
    .line 167
    .line 168
    const-string v0, ",errorCode="

    .line 169
    .line 170
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 171
    .line 172
    .line 173
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 174
    .line 175
    .line 176
    const-string v0, ",flags=0x"

    .line 177
    .line 178
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 179
    .line 180
    .line 181
    iget-byte v0, p0, LXb/y;->d:B

    .line 182
    .line 183
    and-int/lit16 v0, v0, 0xff

    .line 184
    .line 185
    invoke-static {v0, v1}, LYb/e;->d(II)Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    move-result-object v0

    .line 189
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 190
    .line 191
    .line 192
    const-string v0, ",flags2=0x"

    .line 193
    .line 194
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 195
    .line 196
    .line 197
    iget v0, p0, LXb/y;->i:I

    .line 198
    .line 199
    invoke-static {v0, v1}, LYb/e;->d(II)Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object v0

    .line 203
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 204
    .line 205
    .line 206
    const-string v0, ",signSeq="

    .line 207
    .line 208
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 209
    .line 210
    .line 211
    iget v0, p0, LXb/y;->t:I

    .line 212
    .line 213
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 214
    .line 215
    .line 216
    const-string v0, ",tid="

    .line 217
    .line 218
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 219
    .line 220
    .line 221
    iget v0, p0, LXb/y;->j:I

    .line 222
    .line 223
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 224
    .line 225
    .line 226
    const-string v0, ",pid="

    .line 227
    .line 228
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 229
    .line 230
    .line 231
    iget v0, p0, LXb/y;->k:I

    .line 232
    .line 233
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 234
    .line 235
    .line 236
    const-string v0, ",uid="

    .line 237
    .line 238
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 239
    .line 240
    .line 241
    iget v0, p0, LXb/y;->l:I

    .line 242
    .line 243
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 244
    .line 245
    .line 246
    const-string v0, ",mid="

    .line 247
    .line 248
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 249
    .line 250
    .line 251
    iget v0, p0, LXb/y;->m:I

    .line 252
    .line 253
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 254
    .line 255
    .line 256
    const-string v0, ",wordCount="

    .line 257
    .line 258
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 259
    .line 260
    .line 261
    iget v0, p0, LXb/y;->n:I

    .line 262
    .line 263
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 264
    .line 265
    .line 266
    const-string v0, ",byteCount="

    .line 267
    .line 268
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 269
    .line 270
    .line 271
    iget v0, p0, LXb/y;->o:I

    .line 272
    .line 273
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 274
    .line 275
    .line 276
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 277
    .line 278
    .line 279
    move-result-object v0

    .line 280
    invoke-direct {v3, v0}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    .line 281
    .line 282
    .line 283
    return-object v3

    .line 284
    nop

    .line 285
    :pswitch_data_0
    .packed-switch -0x60
        :pswitch_a
        :pswitch_9
        :pswitch_8
    .end packed-switch

    .line 286
    .line 287
    .line 288
    .line 289
    .line 290
    .line 291
    .line 292
    .line 293
    .line 294
    .line 295
    :pswitch_data_1
    .packed-switch 0x2d
        :pswitch_7
        :pswitch_6
        :pswitch_5
    .end packed-switch

    .line 296
    .line 297
    .line 298
    .line 299
    .line 300
    .line 301
    .line 302
    .line 303
    .line 304
    .line 305
    :pswitch_data_2
    .packed-switch 0x71
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public u([BI)I
    .locals 3

    .line 1
    sget-object v0, LXb/y;->C:[B

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    array-length v2, v0

    .line 5
    invoke-static {v0, v1, p1, p2, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 6
    .line 7
    .line 8
    add-int/lit8 v0, p2, 0x4

    .line 9
    .line 10
    iget-byte v1, p0, LXb/y;->c:B

    .line 11
    .line 12
    aput-byte v1, p1, v0

    .line 13
    .line 14
    add-int/lit8 v0, p2, 0x9

    .line 15
    .line 16
    iget-byte v1, p0, LXb/y;->d:B

    .line 17
    .line 18
    aput-byte v1, p1, v0

    .line 19
    .line 20
    iget v0, p0, LXb/y;->i:I

    .line 21
    .line 22
    int-to-long v0, v0

    .line 23
    add-int/lit8 v2, p2, 0xa

    .line 24
    .line 25
    invoke-static {v0, v1, p1, v2}, LXb/y;->v(J[BI)V

    .line 26
    .line 27
    .line 28
    add-int/lit8 v0, p2, 0x18

    .line 29
    .line 30
    iget v1, p0, LXb/y;->j:I

    .line 31
    .line 32
    int-to-long v1, v1

    .line 33
    invoke-static {v1, v2, p1, v0}, LXb/y;->v(J[BI)V

    .line 34
    .line 35
    .line 36
    iget v0, p0, LXb/y;->k:I

    .line 37
    .line 38
    int-to-long v0, v0

    .line 39
    add-int/lit8 v2, p2, 0x1a

    .line 40
    .line 41
    invoke-static {v0, v1, p1, v2}, LXb/y;->v(J[BI)V

    .line 42
    .line 43
    .line 44
    iget v0, p0, LXb/y;->l:I

    .line 45
    .line 46
    int-to-long v0, v0

    .line 47
    add-int/lit8 v2, p2, 0x1c

    .line 48
    .line 49
    invoke-static {v0, v1, p1, v2}, LXb/y;->v(J[BI)V

    .line 50
    .line 51
    .line 52
    iget v0, p0, LXb/y;->m:I

    .line 53
    .line 54
    int-to-long v0, v0

    .line 55
    add-int/lit8 p2, p2, 0x1e

    .line 56
    .line 57
    invoke-static {v0, v1, p1, p2}, LXb/y;->v(J[BI)V

    .line 58
    .line 59
    .line 60
    const/16 p1, 0x20

    .line 61
    .line 62
    return p1
.end method

.method public abstract y([BI)I
.end method

.method public z(Ljava/lang/String;[BI)I
    .locals 1

    .line 1
    iget-boolean v0, p0, LXb/y;->p:Z

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3, v0}, LXb/y;->A(Ljava/lang/String;[BIZ)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method
