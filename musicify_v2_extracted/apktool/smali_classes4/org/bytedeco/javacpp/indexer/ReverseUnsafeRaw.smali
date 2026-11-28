.class Lorg/bytedeco/javacpp/indexer/ReverseUnsafeRaw;
.super Lorg/bytedeco/javacpp/indexer/UnsafeRaw;
.source "MusicApp"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lorg/bytedeco/javacpp/indexer/UnsafeRaw;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public getChar(J)C
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/UnsafeRaw;->getChar(J)C

    move-result p0

    invoke-static {p0}, Ljava/lang/Character;->reverseBytes(C)C

    move-result p0

    return p0
.end method

.method public getChar([BJ)C
    .locals 0

    .line 2
    invoke-super {p0, p1, p2, p3}, Lorg/bytedeco/javacpp/indexer/UnsafeRaw;->getChar([BJ)C

    move-result p0

    invoke-static {p0}, Ljava/lang/Character;->reverseBytes(C)C

    move-result p0

    return p0
.end method

.method public getDouble(J)D
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/UnsafeRaw;->getLong(J)J

    move-result-wide p0

    invoke-static {p0, p1}, Ljava/lang/Long;->reverseBytes(J)J

    move-result-wide p0

    invoke-static {p0, p1}, Ljava/lang/Double;->longBitsToDouble(J)D

    move-result-wide p0

    return-wide p0
.end method

.method public getDouble([BJ)D
    .locals 0

    .line 2
    invoke-super {p0, p1, p2, p3}, Lorg/bytedeco/javacpp/indexer/UnsafeRaw;->getLong([BJ)J

    move-result-wide p0

    invoke-static {p0, p1}, Ljava/lang/Long;->reverseBytes(J)J

    move-result-wide p0

    invoke-static {p0, p1}, Ljava/lang/Double;->longBitsToDouble(J)D

    move-result-wide p0

    return-wide p0
.end method

.method public getFloat(J)F
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/UnsafeRaw;->getInt(J)I

    move-result p0

    invoke-static {p0}, Ljava/lang/Integer;->reverseBytes(I)I

    move-result p0

    invoke-static {p0}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p0

    return p0
.end method

.method public getFloat([BJ)F
    .locals 0

    .line 2
    invoke-super {p0, p1, p2, p3}, Lorg/bytedeco/javacpp/indexer/UnsafeRaw;->getInt([BJ)I

    move-result p0

    invoke-static {p0}, Ljava/lang/Integer;->reverseBytes(I)I

    move-result p0

    invoke-static {p0}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p0

    return p0
.end method

.method public getInt(J)I
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/UnsafeRaw;->getInt(J)I

    move-result p0

    invoke-static {p0}, Ljava/lang/Integer;->reverseBytes(I)I

    move-result p0

    return p0
.end method

.method public getInt([BJ)I
    .locals 0

    .line 2
    invoke-super {p0, p1, p2, p3}, Lorg/bytedeco/javacpp/indexer/UnsafeRaw;->getInt([BJ)I

    move-result p0

    invoke-static {p0}, Ljava/lang/Integer;->reverseBytes(I)I

    move-result p0

    return p0
.end method

.method public getLong(J)J
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/UnsafeRaw;->getLong(J)J

    move-result-wide p0

    invoke-static {p0, p1}, Ljava/lang/Long;->reverseBytes(J)J

    move-result-wide p0

    return-wide p0
.end method

.method public getLong([BJ)J
    .locals 0

    .line 2
    invoke-super {p0, p1, p2, p3}, Lorg/bytedeco/javacpp/indexer/UnsafeRaw;->getLong([BJ)J

    move-result-wide p0

    invoke-static {p0, p1}, Ljava/lang/Long;->reverseBytes(J)J

    move-result-wide p0

    return-wide p0
.end method

.method public getShort(J)S
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/UnsafeRaw;->getShort(J)S

    move-result p0

    invoke-static {p0}, Ljava/lang/Short;->reverseBytes(S)S

    move-result p0

    return p0
.end method

.method public getShort([BJ)S
    .locals 0

    .line 2
    invoke-super {p0, p1, p2, p3}, Lorg/bytedeco/javacpp/indexer/UnsafeRaw;->getShort([BJ)S

    move-result p0

    invoke-static {p0}, Ljava/lang/Short;->reverseBytes(S)S

    move-result p0

    return p0
.end method

.method public putChar(JC)V
    .locals 0

    .line 1
    invoke-static {p3}, Ljava/lang/Character;->reverseBytes(C)C

    move-result p3

    invoke-super {p0, p1, p2, p3}, Lorg/bytedeco/javacpp/indexer/UnsafeRaw;->putChar(JC)V

    return-void
.end method

.method public putChar([BJC)V
    .locals 0

    .line 2
    invoke-static {p4}, Ljava/lang/Character;->reverseBytes(C)C

    move-result p4

    invoke-super {p0, p1, p2, p3, p4}, Lorg/bytedeco/javacpp/indexer/UnsafeRaw;->putChar([BJC)V

    return-void
.end method

.method public putDouble(JD)V
    .locals 0

    .line 1
    invoke-static {p3, p4}, Ljava/lang/Double;->doubleToRawLongBits(D)J

    move-result-wide p3

    invoke-static {p3, p4}, Ljava/lang/Long;->reverseBytes(J)J

    move-result-wide p3

    long-to-double p3, p3

    invoke-super {p0, p1, p2, p3, p4}, Lorg/bytedeco/javacpp/indexer/UnsafeRaw;->putDouble(JD)V

    return-void
.end method

.method public putDouble([BJD)V
    .locals 6

    .line 2
    invoke-static {p4, p5}, Ljava/lang/Double;->doubleToRawLongBits(D)J

    move-result-wide p4

    invoke-static {p4, p5}, Ljava/lang/Long;->reverseBytes(J)J

    move-result-wide p4

    long-to-double v4, p4

    move-object v0, p0

    move-object v1, p1

    move-wide v2, p2

    invoke-super/range {v0 .. v5}, Lorg/bytedeco/javacpp/indexer/UnsafeRaw;->putDouble([BJD)V

    return-void
.end method

.method public putFloat(JF)V
    .locals 0

    .line 1
    invoke-static {p3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p3

    invoke-static {p3}, Ljava/lang/Integer;->reverseBytes(I)I

    move-result p3

    int-to-float p3, p3

    invoke-super {p0, p1, p2, p3}, Lorg/bytedeco/javacpp/indexer/UnsafeRaw;->putFloat(JF)V

    return-void
.end method

.method public putFloat([BJF)V
    .locals 0

    .line 2
    invoke-static {p4}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p4

    invoke-static {p4}, Ljava/lang/Integer;->reverseBytes(I)I

    move-result p4

    int-to-float p4, p4

    invoke-super {p0, p1, p2, p3, p4}, Lorg/bytedeco/javacpp/indexer/UnsafeRaw;->putFloat([BJF)V

    return-void
.end method

.method public putInt(JI)V
    .locals 0

    .line 1
    invoke-static {p3}, Ljava/lang/Integer;->reverseBytes(I)I

    move-result p3

    invoke-super {p0, p1, p2, p3}, Lorg/bytedeco/javacpp/indexer/UnsafeRaw;->putInt(JI)V

    return-void
.end method

.method public putInt([BJI)V
    .locals 0

    .line 2
    invoke-static {p4}, Ljava/lang/Integer;->reverseBytes(I)I

    move-result p4

    invoke-super {p0, p1, p2, p3, p4}, Lorg/bytedeco/javacpp/indexer/UnsafeRaw;->putInt([BJI)V

    return-void
.end method

.method public putLong(JJ)V
    .locals 0

    .line 1
    invoke-static {p3, p4}, Ljava/lang/Long;->reverseBytes(J)J

    move-result-wide p3

    invoke-super {p0, p1, p2, p3, p4}, Lorg/bytedeco/javacpp/indexer/UnsafeRaw;->putLong(JJ)V

    return-void
.end method

.method public putLong([BJJ)V
    .locals 0

    .line 2
    invoke-static {p4, p5}, Ljava/lang/Long;->reverseBytes(J)J

    move-result-wide p4

    invoke-super/range {p0 .. p5}, Lorg/bytedeco/javacpp/indexer/UnsafeRaw;->putLong([BJJ)V

    return-void
.end method

.method public putShort(JS)V
    .locals 0

    .line 1
    invoke-static {p3}, Ljava/lang/Short;->reverseBytes(S)S

    move-result p3

    invoke-super {p0, p1, p2, p3}, Lorg/bytedeco/javacpp/indexer/UnsafeRaw;->putShort(JS)V

    return-void
.end method

.method public putShort([BJS)V
    .locals 0

    .line 2
    invoke-static {p4}, Ljava/lang/Short;->reverseBytes(S)S

    move-result p4

    invoke-super {p0, p1, p2, p3, p4}, Lorg/bytedeco/javacpp/indexer/UnsafeRaw;->putShort([BJS)V

    return-void
.end method
