.class public Lcom/hiby/music/sdk/util/IPUtil;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static ipv4Address2BinaryArray(Ljava/lang/String;)[B
    .locals 3

    .line 1
    const/4 v0, 0x4

    .line 2
    new-array v0, v0, [B

    .line 3
    .line 4
    const-string v1, "\\."

    .line 5
    .line 6
    invoke-virtual {p0, v1}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    const/4 v1, 0x0

    .line 11
    :goto_0
    array-length v2, p0

    .line 12
    if-ge v1, v2, :cond_0

    .line 13
    .line 14
    aget-object v2, p0, v1

    .line 15
    .line 16
    invoke-static {v2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    int-to-byte v2, v2

    .line 21
    aput-byte v2, v0, v1

    .line 22
    .line 23
    add-int/lit8 v1, v1, 0x1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    return-object v0
.end method

.method public static isInternalIp(Ljava/lang/String;)Z
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p0, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    invoke-static {p0}, Lcom/hiby/music/sdk/util/IPUtil;->ipv4Address2BinaryArray(Ljava/lang/String;)[B

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    aget-byte v1, p0, v0

    .line 10
    .line 11
    const/4 v2, 0x1

    .line 12
    aget-byte p0, p0, v2

    .line 13
    .line 14
    const/16 v3, -0x54

    .line 15
    .line 16
    if-eq v1, v3, :cond_2

    .line 17
    .line 18
    const/16 v3, -0x40

    .line 19
    .line 20
    if-eq v1, v3, :cond_3

    .line 21
    .line 22
    const/16 p0, 0xa

    .line 23
    .line 24
    if-eq v1, p0, :cond_1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    return v2

    .line 28
    :cond_2
    const/16 v1, 0x10

    .line 29
    .line 30
    if-lt p0, v1, :cond_3

    .line 31
    .line 32
    const/16 v1, 0x1f

    .line 33
    .line 34
    if-gt p0, v1, :cond_3

    .line 35
    .line 36
    return v2

    .line 37
    :cond_3
    const/16 v1, -0x58

    .line 38
    .line 39
    if-ne p0, v1, :cond_4

    .line 40
    .line 41
    return v2

    .line 42
    :cond_4
    :goto_0
    return v0
.end method
