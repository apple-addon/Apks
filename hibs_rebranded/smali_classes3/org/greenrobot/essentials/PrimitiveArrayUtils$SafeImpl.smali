.class Lorg/greenrobot/essentials/PrimitiveArrayUtils$SafeImpl;
.super Lorg/greenrobot/essentials/PrimitiveArrayUtils;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lorg/greenrobot/essentials/PrimitiveArrayUtils;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "SafeImpl"
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lorg/greenrobot/essentials/PrimitiveArrayUtils;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lorg/greenrobot/essentials/PrimitiveArrayUtils$1;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Lorg/greenrobot/essentials/PrimitiveArrayUtils$SafeImpl;-><init>()V

    return-void
.end method


# virtual methods
.method public getIntBE([BI)I
    .locals 2

    .line 1
    add-int/lit8 v0, p2, 0x3

    .line 2
    .line 3
    aget-byte v0, p1, v0

    .line 4
    .line 5
    and-int/lit16 v0, v0, 0xff

    .line 6
    .line 7
    add-int/lit8 v1, p2, 0x2

    .line 8
    .line 9
    aget-byte v1, p1, v1

    .line 10
    .line 11
    and-int/lit16 v1, v1, 0xff

    .line 12
    .line 13
    shl-int/lit8 v1, v1, 0x8

    .line 14
    .line 15
    or-int/2addr v0, v1

    .line 16
    add-int/lit8 v1, p2, 0x1

    .line 17
    .line 18
    aget-byte v1, p1, v1

    .line 19
    .line 20
    and-int/lit16 v1, v1, 0xff

    .line 21
    .line 22
    shl-int/lit8 v1, v1, 0x10

    .line 23
    .line 24
    or-int/2addr v0, v1

    .line 25
    aget-byte p1, p1, p2

    .line 26
    .line 27
    shl-int/lit8 p1, p1, 0x18

    .line 28
    .line 29
    or-int/2addr p1, v0

    .line 30
    return p1
.end method

.method public getIntLE([BI)I
    .locals 2

    .line 1
    aget-byte v0, p1, p2

    and-int/lit16 v0, v0, 0xff

    add-int/lit8 v1, p2, 0x1

    aget-byte v1, p1, v1

    and-int/lit16 v1, v1, 0xff

    shl-int/lit8 v1, v1, 0x8

    or-int/2addr v0, v1

    add-int/lit8 v1, p2, 0x2

    aget-byte v1, p1, v1

    and-int/lit16 v1, v1, 0xff

    shl-int/lit8 v1, v1, 0x10

    or-int/2addr v0, v1

    add-int/lit8 p2, p2, 0x3

    aget-byte p1, p1, p2

    shl-int/lit8 p1, p1, 0x18

    or-int/2addr p1, v0

    return p1
.end method

.method public getIntLE([CI)I
    .locals 2

    .line 2
    aget-char v0, p1, p2

    const v1, 0xffff

    and-int/2addr v0, v1

    add-int/lit8 p2, p2, 0x1

    aget-char p1, p1, p2

    and-int/2addr p1, v1

    shl-int/lit8 p1, p1, 0x10

    or-int/2addr p1, v0

    return p1
.end method

.method public getLongBE([BI)J
    .locals 7

    .line 1
    add-int/lit8 v0, p2, 0x7

    .line 2
    .line 3
    aget-byte v0, p1, v0

    .line 4
    .line 5
    and-int/lit16 v0, v0, 0xff

    .line 6
    .line 7
    add-int/lit8 v1, p2, 0x6

    .line 8
    .line 9
    aget-byte v1, p1, v1

    .line 10
    .line 11
    and-int/lit16 v1, v1, 0xff

    .line 12
    .line 13
    shl-int/lit8 v1, v1, 0x8

    .line 14
    .line 15
    or-int/2addr v0, v1

    .line 16
    add-int/lit8 v1, p2, 0x5

    .line 17
    .line 18
    aget-byte v1, p1, v1

    .line 19
    .line 20
    and-int/lit16 v1, v1, 0xff

    .line 21
    .line 22
    shl-int/lit8 v1, v1, 0x10

    .line 23
    .line 24
    or-int/2addr v0, v1

    .line 25
    int-to-long v0, v0

    .line 26
    add-int/lit8 v2, p2, 0x4

    .line 27
    .line 28
    aget-byte v2, p1, v2

    .line 29
    .line 30
    int-to-long v2, v2

    .line 31
    const-wide/16 v4, 0xff

    .line 32
    .line 33
    and-long/2addr v2, v4

    .line 34
    const/16 v6, 0x18

    .line 35
    .line 36
    shl-long/2addr v2, v6

    .line 37
    or-long/2addr v0, v2

    .line 38
    add-int/lit8 v2, p2, 0x3

    .line 39
    .line 40
    aget-byte v2, p1, v2

    .line 41
    .line 42
    int-to-long v2, v2

    .line 43
    and-long/2addr v2, v4

    .line 44
    const/16 v6, 0x20

    .line 45
    .line 46
    shl-long/2addr v2, v6

    .line 47
    or-long/2addr v0, v2

    .line 48
    add-int/lit8 v2, p2, 0x2

    .line 49
    .line 50
    aget-byte v2, p1, v2

    .line 51
    .line 52
    int-to-long v2, v2

    .line 53
    and-long/2addr v2, v4

    .line 54
    const/16 v6, 0x28

    .line 55
    .line 56
    shl-long/2addr v2, v6

    .line 57
    or-long/2addr v0, v2

    .line 58
    add-int/lit8 v2, p2, 0x1

    .line 59
    .line 60
    aget-byte v2, p1, v2

    .line 61
    .line 62
    int-to-long v2, v2

    .line 63
    and-long/2addr v2, v4

    .line 64
    const/16 v4, 0x30

    .line 65
    .line 66
    shl-long/2addr v2, v4

    .line 67
    or-long/2addr v0, v2

    .line 68
    aget-byte p1, p1, p2

    .line 69
    .line 70
    int-to-long p1, p1

    .line 71
    const/16 v2, 0x38

    .line 72
    .line 73
    shl-long/2addr p1, v2

    .line 74
    or-long/2addr p1, v0

    .line 75
    return-wide p1
.end method

.method public getLongLE([BI)J
    .locals 7

    .line 1
    aget-byte v0, p1, p2

    .line 2
    .line 3
    and-int/lit16 v0, v0, 0xff

    .line 4
    .line 5
    add-int/lit8 v1, p2, 0x1

    .line 6
    .line 7
    aget-byte v1, p1, v1

    .line 8
    .line 9
    and-int/lit16 v1, v1, 0xff

    .line 10
    .line 11
    shl-int/lit8 v1, v1, 0x8

    .line 12
    .line 13
    or-int/2addr v0, v1

    .line 14
    add-int/lit8 v1, p2, 0x2

    .line 15
    .line 16
    aget-byte v1, p1, v1

    .line 17
    .line 18
    and-int/lit16 v1, v1, 0xff

    .line 19
    .line 20
    shl-int/lit8 v1, v1, 0x10

    .line 21
    .line 22
    or-int/2addr v0, v1

    .line 23
    int-to-long v0, v0

    .line 24
    add-int/lit8 v2, p2, 0x3

    .line 25
    .line 26
    aget-byte v2, p1, v2

    .line 27
    .line 28
    int-to-long v2, v2

    .line 29
    const-wide/16 v4, 0xff

    .line 30
    .line 31
    and-long/2addr v2, v4

    .line 32
    const/16 v6, 0x18

    .line 33
    .line 34
    shl-long/2addr v2, v6

    .line 35
    or-long/2addr v0, v2

    .line 36
    add-int/lit8 v2, p2, 0x4

    .line 37
    .line 38
    aget-byte v2, p1, v2

    .line 39
    .line 40
    int-to-long v2, v2

    .line 41
    and-long/2addr v2, v4

    .line 42
    const/16 v6, 0x20

    .line 43
    .line 44
    shl-long/2addr v2, v6

    .line 45
    or-long/2addr v0, v2

    .line 46
    add-int/lit8 v2, p2, 0x5

    .line 47
    .line 48
    aget-byte v2, p1, v2

    .line 49
    .line 50
    int-to-long v2, v2

    .line 51
    and-long/2addr v2, v4

    .line 52
    const/16 v6, 0x28

    .line 53
    .line 54
    shl-long/2addr v2, v6

    .line 55
    or-long/2addr v0, v2

    .line 56
    add-int/lit8 v2, p2, 0x6

    .line 57
    .line 58
    aget-byte v2, p1, v2

    .line 59
    .line 60
    int-to-long v2, v2

    .line 61
    and-long/2addr v2, v4

    .line 62
    const/16 v4, 0x30

    .line 63
    .line 64
    shl-long/2addr v2, v4

    .line 65
    or-long/2addr v0, v2

    .line 66
    add-int/lit8 p2, p2, 0x7

    .line 67
    .line 68
    aget-byte p1, p1, p2

    .line 69
    .line 70
    int-to-long p1, p1

    .line 71
    const/16 v2, 0x38

    .line 72
    .line 73
    shl-long/2addr p1, v2

    .line 74
    or-long/2addr p1, v0

    .line 75
    return-wide p1
.end method
