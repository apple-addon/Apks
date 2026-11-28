.class public Lorg/greenrobot/essentials/hash/PrimitiveDataChecksum;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/zip/Checksum;


# instance fields
.field private final checksum:Ljava/util/zip/Checksum;


# direct methods
.method public constructor <init>(Ljava/util/zip/Checksum;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lorg/greenrobot/essentials/hash/PrimitiveDataChecksum;->checksum:Ljava/util/zip/Checksum;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public getValue()J
    .locals 2

    .line 1
    iget-object v0, p0, Lorg/greenrobot/essentials/hash/PrimitiveDataChecksum;->checksum:Ljava/util/zip/Checksum;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/zip/Checksum;->getValue()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public reset()V
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/greenrobot/essentials/hash/PrimitiveDataChecksum;->checksum:Ljava/util/zip/Checksum;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/zip/Checksum;->reset()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public update(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/greenrobot/essentials/hash/PrimitiveDataChecksum;->checksum:Ljava/util/zip/Checksum;

    invoke-interface {v0, p1}, Ljava/util/zip/Checksum;->update(I)V

    return-void
.end method

.method public update([B)V
    .locals 2

    if-eqz p1, :cond_0

    const/4 v0, 0x0

    .line 3
    array-length v1, p1

    invoke-virtual {p0, p1, v0, v1}, Lorg/greenrobot/essentials/hash/PrimitiveDataChecksum;->update([BII)V

    :cond_0
    return-void
.end method

.method public update([BII)V
    .locals 1

    .line 2
    iget-object v0, p0, Lorg/greenrobot/essentials/hash/PrimitiveDataChecksum;->checksum:Ljava/util/zip/Checksum;

    invoke-interface {v0, p1, p2, p3}, Ljava/util/zip/Checksum;->update([BII)V

    return-void
.end method

.method public update([D)V
    .locals 4

    if-eqz p1, :cond_0

    .line 12
    array-length v0, p1

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_0

    aget-wide v2, p1, v1

    .line 13
    invoke-virtual {p0, v2, v3}, Lorg/greenrobot/essentials/hash/PrimitiveDataChecksum;->updateDouble(D)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method

.method public update([F)V
    .locals 3

    if-eqz p1, :cond_0

    .line 10
    array-length v0, p1

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_0

    aget v2, p1, v1

    .line 11
    invoke-virtual {p0, v2}, Lorg/greenrobot/essentials/hash/PrimitiveDataChecksum;->updateFloat(F)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method

.method public update([I)V
    .locals 3

    if-eqz p1, :cond_0

    .line 6
    array-length v0, p1

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_0

    aget v2, p1, v1

    .line 7
    invoke-virtual {p0, v2}, Lorg/greenrobot/essentials/hash/PrimitiveDataChecksum;->updateInt(I)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method

.method public update([J)V
    .locals 4

    if-eqz p1, :cond_0

    .line 8
    array-length v0, p1

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_0

    aget-wide v2, p1, v1

    .line 9
    invoke-virtual {p0, v2, v3}, Lorg/greenrobot/essentials/hash/PrimitiveDataChecksum;->updateLong(J)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method

.method public update([S)V
    .locals 3

    if-eqz p1, :cond_0

    .line 4
    array-length v0, p1

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_0

    aget-short v2, p1, v1

    .line 5
    invoke-virtual {p0, v2}, Lorg/greenrobot/essentials/hash/PrimitiveDataChecksum;->updateShort(S)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method

.method public updateBoolean(Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lorg/greenrobot/essentials/hash/PrimitiveDataChecksum;->update(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public updateDouble(D)V
    .locals 0

    .line 1
    invoke-static {p1, p2}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 2
    .line 3
    .line 4
    move-result-wide p1

    .line 5
    invoke-virtual {p0, p1, p2}, Lorg/greenrobot/essentials/hash/PrimitiveDataChecksum;->updateLong(J)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public updateFloat(F)V
    .locals 0

    .line 1
    invoke-static {p1}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    invoke-virtual {p0, p1}, Lorg/greenrobot/essentials/hash/PrimitiveDataChecksum;->updateInt(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public updateInt(I)V
    .locals 1

    .line 1
    ushr-int/lit8 v0, p1, 0x18

    .line 2
    .line 3
    and-int/lit16 v0, v0, 0xff

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Lorg/greenrobot/essentials/hash/PrimitiveDataChecksum;->update(I)V

    .line 6
    .line 7
    .line 8
    ushr-int/lit8 v0, p1, 0x10

    .line 9
    .line 10
    and-int/lit16 v0, v0, 0xff

    .line 11
    .line 12
    invoke-virtual {p0, v0}, Lorg/greenrobot/essentials/hash/PrimitiveDataChecksum;->update(I)V

    .line 13
    .line 14
    .line 15
    ushr-int/lit8 v0, p1, 0x8

    .line 16
    .line 17
    and-int/lit16 v0, v0, 0xff

    .line 18
    .line 19
    invoke-virtual {p0, v0}, Lorg/greenrobot/essentials/hash/PrimitiveDataChecksum;->update(I)V

    .line 20
    .line 21
    .line 22
    and-int/lit16 p1, p1, 0xff

    .line 23
    .line 24
    invoke-virtual {p0, p1}, Lorg/greenrobot/essentials/hash/PrimitiveDataChecksum;->update(I)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public updateLong(J)V
    .locals 2

    .line 1
    const/16 v0, 0x38

    .line 2
    .line 3
    ushr-long v0, p1, v0

    .line 4
    .line 5
    long-to-int v1, v0

    .line 6
    and-int/lit16 v0, v1, 0xff

    .line 7
    .line 8
    invoke-virtual {p0, v0}, Lorg/greenrobot/essentials/hash/PrimitiveDataChecksum;->update(I)V

    .line 9
    .line 10
    .line 11
    const/16 v0, 0x30

    .line 12
    .line 13
    ushr-long v0, p1, v0

    .line 14
    .line 15
    long-to-int v1, v0

    .line 16
    and-int/lit16 v0, v1, 0xff

    .line 17
    .line 18
    invoke-virtual {p0, v0}, Lorg/greenrobot/essentials/hash/PrimitiveDataChecksum;->update(I)V

    .line 19
    .line 20
    .line 21
    const/16 v0, 0x28

    .line 22
    .line 23
    ushr-long v0, p1, v0

    .line 24
    .line 25
    long-to-int v1, v0

    .line 26
    and-int/lit16 v0, v1, 0xff

    .line 27
    .line 28
    invoke-virtual {p0, v0}, Lorg/greenrobot/essentials/hash/PrimitiveDataChecksum;->update(I)V

    .line 29
    .line 30
    .line 31
    const/16 v0, 0x20

    .line 32
    .line 33
    ushr-long v0, p1, v0

    .line 34
    .line 35
    long-to-int v1, v0

    .line 36
    and-int/lit16 v0, v1, 0xff

    .line 37
    .line 38
    invoke-virtual {p0, v0}, Lorg/greenrobot/essentials/hash/PrimitiveDataChecksum;->update(I)V

    .line 39
    .line 40
    .line 41
    const/16 v0, 0x18

    .line 42
    .line 43
    ushr-long v0, p1, v0

    .line 44
    .line 45
    long-to-int v1, v0

    .line 46
    and-int/lit16 v0, v1, 0xff

    .line 47
    .line 48
    invoke-virtual {p0, v0}, Lorg/greenrobot/essentials/hash/PrimitiveDataChecksum;->update(I)V

    .line 49
    .line 50
    .line 51
    const/16 v0, 0x10

    .line 52
    .line 53
    ushr-long v0, p1, v0

    .line 54
    .line 55
    long-to-int v1, v0

    .line 56
    and-int/lit16 v0, v1, 0xff

    .line 57
    .line 58
    invoke-virtual {p0, v0}, Lorg/greenrobot/essentials/hash/PrimitiveDataChecksum;->update(I)V

    .line 59
    .line 60
    .line 61
    const/16 v0, 0x8

    .line 62
    .line 63
    ushr-long v0, p1, v0

    .line 64
    .line 65
    long-to-int v1, v0

    .line 66
    and-int/lit16 v0, v1, 0xff

    .line 67
    .line 68
    invoke-virtual {p0, v0}, Lorg/greenrobot/essentials/hash/PrimitiveDataChecksum;->update(I)V

    .line 69
    .line 70
    .line 71
    const-wide/16 v0, 0xff

    .line 72
    .line 73
    and-long/2addr p1, v0

    .line 74
    long-to-int p2, p1

    .line 75
    invoke-virtual {p0, p2}, Lorg/greenrobot/essentials/hash/PrimitiveDataChecksum;->update(I)V

    .line 76
    .line 77
    .line 78
    return-void
.end method

.method public updateShort(S)V
    .locals 1

    .line 1
    ushr-int/lit8 v0, p1, 0x8

    .line 2
    .line 3
    and-int/lit16 v0, v0, 0xff

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Lorg/greenrobot/essentials/hash/PrimitiveDataChecksum;->update(I)V

    .line 6
    .line 7
    .line 8
    and-int/lit16 p1, p1, 0xff

    .line 9
    .line 10
    invoke-virtual {p0, p1}, Lorg/greenrobot/essentials/hash/PrimitiveDataChecksum;->update(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public updateUtf8(Ljava/lang/String;)V
    .locals 2

    if-eqz p1, :cond_0

    .line 1
    :try_start_0
    const-string v0, "UTF-8"

    invoke-virtual {p1, v0}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    move-result-object p1
    :try_end_0
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_0 .. :try_end_0} :catch_0

    .line 2
    array-length v0, p1

    const/4 v1, 0x0

    invoke-virtual {p0, p1, v1, v0}, Lorg/greenrobot/essentials/hash/PrimitiveDataChecksum;->update([BII)V

    goto :goto_0

    :catch_0
    move-exception p1

    .line 3
    new-instance v0, Ljava/lang/RuntimeException;

    invoke-direct {v0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    throw v0

    :cond_0
    :goto_0
    return-void
.end method

.method public updateUtf8([Ljava/lang/String;)V
    .locals 3

    if-eqz p1, :cond_0

    .line 4
    array-length v0, p1

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_0

    aget-object v2, p1, v1

    .line 5
    invoke-virtual {p0, v2}, Lorg/greenrobot/essentials/hash/PrimitiveDataChecksum;->updateUtf8(Ljava/lang/String;)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method
