.class public Lorg/greenrobot/essentials/hash/Murmur3A;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/zip/Checksum;


# static fields
.field private static final C1:I = -0x3361d2af

.field private static final C2:I = 0x1b873593

.field private static primitiveArrayUtils:Lorg/greenrobot/essentials/PrimitiveArrayUtils;


# instance fields
.field private h1:I

.field private length:I

.field private partialK1:I

.field private partialK1Pos:I

.field private final seed:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    invoke-static {}, Lorg/greenrobot/essentials/PrimitiveArrayUtils;->getInstance()Lorg/greenrobot/essentials/PrimitiveArrayUtils;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sput-object v0, Lorg/greenrobot/essentials/hash/Murmur3A;->primitiveArrayUtils:Lorg/greenrobot/essentials/PrimitiveArrayUtils;

    .line 6
    .line 7
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lorg/greenrobot/essentials/hash/Murmur3A;->seed:I

    return-void
.end method

.method public constructor <init>(I)V
    .locals 0

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Lorg/greenrobot/essentials/hash/Murmur3A;->seed:I

    .line 5
    iput p1, p0, Lorg/greenrobot/essentials/hash/Murmur3A;->h1:I

    return-void
.end method

.method private applyK1(I)V
    .locals 1

    .line 1
    const v0, -0x3361d2af    # -8.293031E7f

    .line 2
    .line 3
    .line 4
    mul-int p1, p1, v0

    .line 5
    .line 6
    shl-int/lit8 v0, p1, 0xf

    .line 7
    .line 8
    ushr-int/lit8 p1, p1, 0x11

    .line 9
    .line 10
    or-int/2addr p1, v0

    .line 11
    const v0, 0x1b873593

    .line 12
    .line 13
    .line 14
    mul-int p1, p1, v0

    .line 15
    .line 16
    iget v0, p0, Lorg/greenrobot/essentials/hash/Murmur3A;->h1:I

    .line 17
    .line 18
    xor-int/2addr p1, v0

    .line 19
    shl-int/lit8 v0, p1, 0xd

    .line 20
    .line 21
    ushr-int/lit8 p1, p1, 0x13

    .line 22
    .line 23
    or-int/2addr p1, v0

    .line 24
    mul-int/lit8 p1, p1, 0x5

    .line 25
    .line 26
    const v0, -0x19ab949c

    .line 27
    .line 28
    .line 29
    add-int/2addr p1, v0

    .line 30
    iput p1, p0, Lorg/greenrobot/essentials/hash/Murmur3A;->h1:I

    .line 31
    .line 32
    return-void
.end method


# virtual methods
.method public getValue()J
    .locals 5

    .line 1
    iget v0, p0, Lorg/greenrobot/essentials/hash/Murmur3A;->h1:I

    .line 2
    .line 3
    iget v1, p0, Lorg/greenrobot/essentials/hash/Murmur3A;->partialK1Pos:I

    .line 4
    .line 5
    if-lez v1, :cond_0

    .line 6
    .line 7
    iget v1, p0, Lorg/greenrobot/essentials/hash/Murmur3A;->partialK1:I

    .line 8
    .line 9
    const v2, -0x3361d2af    # -8.293031E7f

    .line 10
    .line 11
    .line 12
    mul-int v1, v1, v2

    .line 13
    .line 14
    shl-int/lit8 v2, v1, 0xf

    .line 15
    .line 16
    ushr-int/lit8 v1, v1, 0x11

    .line 17
    .line 18
    or-int/2addr v1, v2

    .line 19
    const v2, 0x1b873593

    .line 20
    .line 21
    .line 22
    mul-int v1, v1, v2

    .line 23
    .line 24
    xor-int/2addr v0, v1

    .line 25
    :cond_0
    iget v1, p0, Lorg/greenrobot/essentials/hash/Murmur3A;->length:I

    .line 26
    .line 27
    xor-int/2addr v0, v1

    .line 28
    ushr-int/lit8 v1, v0, 0x10

    .line 29
    .line 30
    xor-int/2addr v0, v1

    .line 31
    const v1, -0x7a143595

    .line 32
    .line 33
    .line 34
    mul-int v0, v0, v1

    .line 35
    .line 36
    ushr-int/lit8 v1, v0, 0xd

    .line 37
    .line 38
    xor-int/2addr v0, v1

    .line 39
    const v1, -0x3d4d51cb

    .line 40
    .line 41
    .line 42
    mul-int v0, v0, v1

    .line 43
    .line 44
    ushr-int/lit8 v1, v0, 0x10

    .line 45
    .line 46
    xor-int/2addr v0, v1

    .line 47
    const-wide v1, 0xffffffffL

    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    int-to-long v3, v0

    .line 53
    and-long v0, v3, v1

    .line 54
    .line 55
    return-wide v0
.end method

.method public reset()V
    .locals 1

    .line 1
    iget v0, p0, Lorg/greenrobot/essentials/hash/Murmur3A;->seed:I

    .line 2
    .line 3
    iput v0, p0, Lorg/greenrobot/essentials/hash/Murmur3A;->h1:I

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    iput v0, p0, Lorg/greenrobot/essentials/hash/Murmur3A;->length:I

    .line 7
    .line 8
    iput v0, p0, Lorg/greenrobot/essentials/hash/Murmur3A;->partialK1Pos:I

    .line 9
    .line 10
    return-void
.end method

.method public update(I)V
    .locals 4

    .line 1
    iget v0, p0, Lorg/greenrobot/essentials/hash/Murmur3A;->partialK1Pos:I

    const/4 v1, 0x1

    if-eqz v0, :cond_3

    const/4 v2, 0x2

    if-eq v0, v1, :cond_2

    const/4 v3, 0x3

    if-eq v0, v2, :cond_1

    if-eq v0, v3, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    iget v0, p0, Lorg/greenrobot/essentials/hash/Murmur3A;->partialK1:I

    and-int/lit16 p1, p1, 0xff

    shl-int/lit8 p1, p1, 0x18

    or-int/2addr p1, v0

    iput p1, p0, Lorg/greenrobot/essentials/hash/Murmur3A;->partialK1:I

    .line 3
    invoke-direct {p0, p1}, Lorg/greenrobot/essentials/hash/Murmur3A;->applyK1(I)V

    const/4 p1, 0x0

    .line 4
    iput p1, p0, Lorg/greenrobot/essentials/hash/Murmur3A;->partialK1Pos:I

    goto :goto_0

    .line 5
    :cond_1
    iget v0, p0, Lorg/greenrobot/essentials/hash/Murmur3A;->partialK1:I

    and-int/lit16 p1, p1, 0xff

    shl-int/lit8 p1, p1, 0x10

    or-int/2addr p1, v0

    iput p1, p0, Lorg/greenrobot/essentials/hash/Murmur3A;->partialK1:I

    .line 6
    iput v3, p0, Lorg/greenrobot/essentials/hash/Murmur3A;->partialK1Pos:I

    goto :goto_0

    .line 7
    :cond_2
    iget v0, p0, Lorg/greenrobot/essentials/hash/Murmur3A;->partialK1:I

    and-int/lit16 p1, p1, 0xff

    shl-int/lit8 p1, p1, 0x8

    or-int/2addr p1, v0

    iput p1, p0, Lorg/greenrobot/essentials/hash/Murmur3A;->partialK1:I

    .line 8
    iput v2, p0, Lorg/greenrobot/essentials/hash/Murmur3A;->partialK1Pos:I

    goto :goto_0

    :cond_3
    and-int/lit16 p1, p1, 0xff

    .line 9
    iput p1, p0, Lorg/greenrobot/essentials/hash/Murmur3A;->partialK1:I

    .line 10
    iput v1, p0, Lorg/greenrobot/essentials/hash/Murmur3A;->partialK1Pos:I

    .line 11
    :goto_0
    iget p1, p0, Lorg/greenrobot/essentials/hash/Murmur3A;->length:I

    add-int/2addr p1, v1

    iput p1, p0, Lorg/greenrobot/essentials/hash/Murmur3A;->length:I

    return-void
.end method

.method public update([B)V
    .locals 2

    .line 18
    array-length v0, p1

    const/4 v1, 0x0

    invoke-virtual {p0, p1, v1, v0}, Lorg/greenrobot/essentials/hash/Murmur3A;->update([BII)V

    return-void
.end method

.method public update([BII)V
    .locals 3

    .line 12
    :goto_0
    iget v0, p0, Lorg/greenrobot/essentials/hash/Murmur3A;->partialK1Pos:I

    if-eqz v0, :cond_0

    if-lez p3, :cond_0

    .line 13
    aget-byte v0, p1, p2

    invoke-virtual {p0, v0}, Lorg/greenrobot/essentials/hash/Murmur3A;->update(I)V

    add-int/lit8 p2, p2, 0x1

    add-int/lit8 p3, p3, -0x1

    goto :goto_0

    :cond_0
    and-int/lit8 v0, p3, 0x3

    add-int/2addr p3, p2

    sub-int/2addr p3, v0

    move v1, p2

    :goto_1
    if-ge v1, p3, :cond_1

    .line 14
    sget-object v2, Lorg/greenrobot/essentials/hash/Murmur3A;->primitiveArrayUtils:Lorg/greenrobot/essentials/PrimitiveArrayUtils;

    invoke-virtual {v2, p1, v1}, Lorg/greenrobot/essentials/PrimitiveArrayUtils;->getIntLE([BI)I

    move-result v2

    .line 15
    invoke-direct {p0, v2}, Lorg/greenrobot/essentials/hash/Murmur3A;->applyK1(I)V

    add-int/lit8 v1, v1, 0x4

    goto :goto_1

    .line 16
    :cond_1
    iget v1, p0, Lorg/greenrobot/essentials/hash/Murmur3A;->length:I

    sub-int p2, p3, p2

    add-int/2addr v1, p2

    iput v1, p0, Lorg/greenrobot/essentials/hash/Murmur3A;->length:I

    const/4 p2, 0x0

    :goto_2
    if-ge p2, v0, :cond_2

    add-int v1, p3, p2

    .line 17
    aget-byte v1, p1, v1

    invoke-virtual {p0, v1}, Lorg/greenrobot/essentials/hash/Murmur3A;->update(I)V

    add-int/lit8 p2, p2, 0x1

    goto :goto_2

    :cond_2
    return-void
.end method

.method public updateBoolean(Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lorg/greenrobot/essentials/hash/Murmur3A;->update(I)V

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
    invoke-virtual {p0, p1, p2}, Lorg/greenrobot/essentials/hash/Murmur3A;->updateLong(J)V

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
    invoke-virtual {p0, p1}, Lorg/greenrobot/essentials/hash/Murmur3A;->updateInt(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public updateInt(I)V
    .locals 2

    .line 1
    iget v0, p0, Lorg/greenrobot/essentials/hash/Murmur3A;->partialK1Pos:I

    if-eqz v0, :cond_3

    const/4 v1, 0x1

    if-eq v0, v1, :cond_2

    const/4 v1, 0x2

    if-eq v0, v1, :cond_1

    const/4 v1, 0x3

    if-eq v0, v1, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    iget v0, p0, Lorg/greenrobot/essentials/hash/Murmur3A;->partialK1:I

    and-int/lit16 v1, p1, 0xff

    shl-int/lit8 v1, v1, 0x18

    or-int/2addr v0, v1

    iput v0, p0, Lorg/greenrobot/essentials/hash/Murmur3A;->partialK1:I

    .line 3
    invoke-direct {p0, v0}, Lorg/greenrobot/essentials/hash/Murmur3A;->applyK1(I)V

    ushr-int/lit8 p1, p1, 0x8

    .line 4
    iput p1, p0, Lorg/greenrobot/essentials/hash/Murmur3A;->partialK1:I

    goto :goto_0

    .line 5
    :cond_1
    iget v0, p0, Lorg/greenrobot/essentials/hash/Murmur3A;->partialK1:I

    const v1, 0xffff

    and-int/2addr v1, p1

    shl-int/lit8 v1, v1, 0x10

    or-int/2addr v0, v1

    iput v0, p0, Lorg/greenrobot/essentials/hash/Murmur3A;->partialK1:I

    .line 6
    invoke-direct {p0, v0}, Lorg/greenrobot/essentials/hash/Murmur3A;->applyK1(I)V

    ushr-int/lit8 p1, p1, 0x10

    .line 7
    iput p1, p0, Lorg/greenrobot/essentials/hash/Murmur3A;->partialK1:I

    goto :goto_0

    .line 8
    :cond_2
    iget v0, p0, Lorg/greenrobot/essentials/hash/Murmur3A;->partialK1:I

    const v1, 0xffffff

    and-int/2addr v1, p1

    shl-int/lit8 v1, v1, 0x8

    or-int/2addr v0, v1

    iput v0, p0, Lorg/greenrobot/essentials/hash/Murmur3A;->partialK1:I

    .line 9
    invoke-direct {p0, v0}, Lorg/greenrobot/essentials/hash/Murmur3A;->applyK1(I)V

    ushr-int/lit8 p1, p1, 0x18

    .line 10
    iput p1, p0, Lorg/greenrobot/essentials/hash/Murmur3A;->partialK1:I

    goto :goto_0

    .line 11
    :cond_3
    invoke-direct {p0, p1}, Lorg/greenrobot/essentials/hash/Murmur3A;->applyK1(I)V

    .line 12
    :goto_0
    iget p1, p0, Lorg/greenrobot/essentials/hash/Murmur3A;->length:I

    add-int/lit8 p1, p1, 0x4

    iput p1, p0, Lorg/greenrobot/essentials/hash/Murmur3A;->length:I

    return-void
.end method

.method public varargs updateInt([I)V
    .locals 3

    .line 13
    iget v0, p0, Lorg/greenrobot/essentials/hash/Murmur3A;->partialK1Pos:I

    const/4 v1, 0x0

    if-nez v0, :cond_1

    .line 14
    array-length v0, p1

    :goto_0
    if-ge v1, v0, :cond_0

    aget v2, p1, v1

    .line 15
    invoke-direct {p0, v2}, Lorg/greenrobot/essentials/hash/Murmur3A;->applyK1(I)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    .line 16
    :cond_0
    iget v0, p0, Lorg/greenrobot/essentials/hash/Murmur3A;->length:I

    array-length p1, p1

    mul-int/lit8 p1, p1, 0x4

    add-int/2addr v0, p1

    iput v0, p0, Lorg/greenrobot/essentials/hash/Murmur3A;->length:I

    goto :goto_2

    .line 17
    :cond_1
    array-length v0, p1

    :goto_1
    if-ge v1, v0, :cond_2

    aget v2, p1, v1

    .line 18
    invoke-virtual {p0, v2}, Lorg/greenrobot/essentials/hash/Murmur3A;->updateInt(I)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    :cond_2
    :goto_2
    return-void
.end method

.method public updateLong(J)V
    .locals 8

    .line 1
    iget v0, p0, Lorg/greenrobot/essentials/hash/Murmur3A;->partialK1Pos:I

    const/16 v1, 0x8

    if-eqz v0, :cond_3

    const/4 v2, 0x1

    const/16 v3, 0x18

    if-eq v0, v2, :cond_2

    const/4 v2, 0x2

    if-eq v0, v2, :cond_1

    const/4 v2, 0x3

    if-eq v0, v2, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    iget v0, p0, Lorg/greenrobot/essentials/hash/Murmur3A;->partialK1:I

    int-to-long v4, v0

    const-wide/16 v6, 0xff

    and-long/2addr v6, p1

    shl-long v2, v6, v3

    or-long/2addr v2, v4

    long-to-int v0, v2

    iput v0, p0, Lorg/greenrobot/essentials/hash/Murmur3A;->partialK1:I

    .line 3
    invoke-direct {p0, v0}, Lorg/greenrobot/essentials/hash/Murmur3A;->applyK1(I)V

    ushr-long v2, p1, v1

    long-to-int v0, v2

    .line 4
    invoke-direct {p0, v0}, Lorg/greenrobot/essentials/hash/Murmur3A;->applyK1(I)V

    const/16 v0, 0x28

    ushr-long/2addr p1, v0

    long-to-int p2, p1

    .line 5
    iput p2, p0, Lorg/greenrobot/essentials/hash/Murmur3A;->partialK1:I

    goto :goto_0

    .line 6
    :cond_1
    iget v0, p0, Lorg/greenrobot/essentials/hash/Murmur3A;->partialK1:I

    int-to-long v2, v0

    const-wide/32 v4, 0xffff

    and-long/2addr v4, p1

    const/16 v0, 0x10

    shl-long/2addr v4, v0

    or-long/2addr v2, v4

    long-to-int v3, v2

    iput v3, p0, Lorg/greenrobot/essentials/hash/Murmur3A;->partialK1:I

    .line 7
    invoke-direct {p0, v3}, Lorg/greenrobot/essentials/hash/Murmur3A;->applyK1(I)V

    ushr-long v2, p1, v0

    long-to-int v0, v2

    .line 8
    invoke-direct {p0, v0}, Lorg/greenrobot/essentials/hash/Murmur3A;->applyK1(I)V

    const/16 v0, 0x30

    ushr-long/2addr p1, v0

    long-to-int p2, p1

    .line 9
    iput p2, p0, Lorg/greenrobot/essentials/hash/Murmur3A;->partialK1:I

    goto :goto_0

    .line 10
    :cond_2
    iget v0, p0, Lorg/greenrobot/essentials/hash/Murmur3A;->partialK1:I

    int-to-long v4, v0

    const-wide/32 v6, 0xffffff

    and-long/2addr v6, p1

    shl-long/2addr v6, v1

    or-long/2addr v4, v6

    long-to-int v0, v4

    iput v0, p0, Lorg/greenrobot/essentials/hash/Murmur3A;->partialK1:I

    .line 11
    invoke-direct {p0, v0}, Lorg/greenrobot/essentials/hash/Murmur3A;->applyK1(I)V

    ushr-long v2, p1, v3

    long-to-int v0, v2

    .line 12
    invoke-direct {p0, v0}, Lorg/greenrobot/essentials/hash/Murmur3A;->applyK1(I)V

    const/16 v0, 0x38

    ushr-long/2addr p1, v0

    long-to-int p2, p1

    .line 13
    iput p2, p0, Lorg/greenrobot/essentials/hash/Murmur3A;->partialK1:I

    goto :goto_0

    :cond_3
    long-to-int v0, p1

    .line 14
    invoke-direct {p0, v0}, Lorg/greenrobot/essentials/hash/Murmur3A;->applyK1(I)V

    const/16 v0, 0x20

    ushr-long/2addr p1, v0

    long-to-int p2, p1

    .line 15
    invoke-direct {p0, p2}, Lorg/greenrobot/essentials/hash/Murmur3A;->applyK1(I)V

    .line 16
    :goto_0
    iget p1, p0, Lorg/greenrobot/essentials/hash/Murmur3A;->length:I

    add-int/2addr p1, v1

    iput p1, p0, Lorg/greenrobot/essentials/hash/Murmur3A;->length:I

    return-void
.end method

.method public varargs updateLong([J)V
    .locals 5

    .line 17
    iget v0, p0, Lorg/greenrobot/essentials/hash/Murmur3A;->partialK1Pos:I

    const/4 v1, 0x0

    if-nez v0, :cond_1

    .line 18
    array-length v0, p1

    :goto_0
    if-ge v1, v0, :cond_0

    aget-wide v2, p1, v1

    long-to-int v4, v2

    .line 19
    invoke-direct {p0, v4}, Lorg/greenrobot/essentials/hash/Murmur3A;->applyK1(I)V

    const/16 v4, 0x20

    ushr-long/2addr v2, v4

    long-to-int v3, v2

    .line 20
    invoke-direct {p0, v3}, Lorg/greenrobot/essentials/hash/Murmur3A;->applyK1(I)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    .line 21
    :cond_0
    iget v0, p0, Lorg/greenrobot/essentials/hash/Murmur3A;->length:I

    array-length p1, p1

    mul-int/lit8 p1, p1, 0x8

    add-int/2addr v0, p1

    iput v0, p0, Lorg/greenrobot/essentials/hash/Murmur3A;->length:I

    goto :goto_2

    .line 22
    :cond_1
    array-length v0, p1

    :goto_1
    if-ge v1, v0, :cond_2

    aget-wide v2, p1, v1

    .line 23
    invoke-virtual {p0, v2, v3}, Lorg/greenrobot/essentials/hash/Murmur3A;->updateLong(J)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    :cond_2
    :goto_2
    return-void
.end method

.method public updateShort(S)V
    .locals 5

    .line 1
    iget v0, p0, Lorg/greenrobot/essentials/hash/Murmur3A;->partialK1Pos:I

    const v1, 0xffff

    const/4 v2, 0x2

    if-eqz v0, :cond_3

    const/4 v3, 0x3

    const/4 v4, 0x1

    if-eq v0, v4, :cond_2

    if-eq v0, v2, :cond_1

    if-eq v0, v3, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    iget v0, p0, Lorg/greenrobot/essentials/hash/Murmur3A;->partialK1:I

    and-int/lit16 v1, p1, 0xff

    shl-int/lit8 v1, v1, 0x18

    or-int/2addr v0, v1

    iput v0, p0, Lorg/greenrobot/essentials/hash/Murmur3A;->partialK1:I

    .line 3
    invoke-direct {p0, v0}, Lorg/greenrobot/essentials/hash/Murmur3A;->applyK1(I)V

    shr-int/lit8 p1, p1, 0x8

    and-int/lit16 p1, p1, 0xff

    .line 4
    iput p1, p0, Lorg/greenrobot/essentials/hash/Murmur3A;->partialK1:I

    .line 5
    iput v4, p0, Lorg/greenrobot/essentials/hash/Murmur3A;->partialK1Pos:I

    goto :goto_0

    .line 6
    :cond_1
    iget v0, p0, Lorg/greenrobot/essentials/hash/Murmur3A;->partialK1:I

    and-int/2addr p1, v1

    shl-int/lit8 p1, p1, 0x10

    or-int/2addr p1, v0

    iput p1, p0, Lorg/greenrobot/essentials/hash/Murmur3A;->partialK1:I

    .line 7
    invoke-direct {p0, p1}, Lorg/greenrobot/essentials/hash/Murmur3A;->applyK1(I)V

    const/4 p1, 0x0

    .line 8
    iput p1, p0, Lorg/greenrobot/essentials/hash/Murmur3A;->partialK1Pos:I

    goto :goto_0

    .line 9
    :cond_2
    iget v0, p0, Lorg/greenrobot/essentials/hash/Murmur3A;->partialK1:I

    and-int/2addr p1, v1

    shl-int/lit8 p1, p1, 0x8

    or-int/2addr p1, v0

    iput p1, p0, Lorg/greenrobot/essentials/hash/Murmur3A;->partialK1:I

    .line 10
    iput v3, p0, Lorg/greenrobot/essentials/hash/Murmur3A;->partialK1Pos:I

    goto :goto_0

    :cond_3
    and-int/2addr p1, v1

    .line 11
    iput p1, p0, Lorg/greenrobot/essentials/hash/Murmur3A;->partialK1:I

    .line 12
    iput v2, p0, Lorg/greenrobot/essentials/hash/Murmur3A;->partialK1Pos:I

    .line 13
    :goto_0
    iget p1, p0, Lorg/greenrobot/essentials/hash/Murmur3A;->length:I

    add-int/2addr p1, v2

    iput p1, p0, Lorg/greenrobot/essentials/hash/Murmur3A;->length:I

    return-void
.end method

.method public varargs updateShort([S)V
    .locals 6

    .line 14
    array-length v0, p1

    const/4 v1, 0x0

    if-lez v0, :cond_4

    .line 15
    iget v2, p0, Lorg/greenrobot/essentials/hash/Murmur3A;->partialK1Pos:I

    const/4 v3, 0x2

    if-eqz v2, :cond_0

    if-ne v2, v3, :cond_4

    :cond_0
    const v4, 0xffff

    if-ne v2, v3, :cond_1

    .line 16
    iget v2, p0, Lorg/greenrobot/essentials/hash/Murmur3A;->partialK1:I

    aget-short v5, p1, v1

    and-int/2addr v5, v4

    shl-int/lit8 v5, v5, 0x10

    or-int/2addr v2, v5

    iput v2, p0, Lorg/greenrobot/essentials/hash/Murmur3A;->partialK1:I

    .line 17
    invoke-direct {p0, v2}, Lorg/greenrobot/essentials/hash/Murmur3A;->applyK1(I)V

    .line 18
    iput v1, p0, Lorg/greenrobot/essentials/hash/Murmur3A;->partialK1Pos:I

    add-int/lit8 v0, v0, -0x1

    const/4 v1, 0x1

    :cond_1
    and-int/lit8 v0, v0, -0x2

    add-int/2addr v0, v1

    :goto_0
    if-ge v1, v0, :cond_2

    .line 19
    aget-short v2, p1, v1

    and-int/2addr v2, v4

    add-int/lit8 v5, v1, 0x1

    aget-short v5, p1, v5

    and-int/2addr v5, v4

    shl-int/lit8 v5, v5, 0x10

    or-int/2addr v2, v5

    .line 20
    invoke-direct {p0, v2}, Lorg/greenrobot/essentials/hash/Murmur3A;->applyK1(I)V

    add-int/lit8 v1, v1, 0x2

    goto :goto_0

    .line 21
    :cond_2
    array-length v1, p1

    if-ge v0, v1, :cond_3

    .line 22
    aget-short v0, p1, v0

    and-int/2addr v0, v4

    iput v0, p0, Lorg/greenrobot/essentials/hash/Murmur3A;->partialK1:I

    .line 23
    iput v3, p0, Lorg/greenrobot/essentials/hash/Murmur3A;->partialK1Pos:I

    .line 24
    :cond_3
    iget v0, p0, Lorg/greenrobot/essentials/hash/Murmur3A;->length:I

    array-length p1, p1

    mul-int/lit8 p1, p1, 0x2

    add-int/2addr v0, p1

    iput v0, p0, Lorg/greenrobot/essentials/hash/Murmur3A;->length:I

    goto :goto_2

    .line 25
    :cond_4
    array-length v0, p1

    :goto_1
    if-ge v1, v0, :cond_5

    aget-short v2, p1, v1

    .line 26
    invoke-virtual {p0, v2}, Lorg/greenrobot/essentials/hash/Murmur3A;->updateShort(S)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    :cond_5
    :goto_2
    return-void
.end method
