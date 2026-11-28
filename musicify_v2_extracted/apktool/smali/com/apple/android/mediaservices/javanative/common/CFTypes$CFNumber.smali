.class public Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFNumber;
.super Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/mediaservices/javanative/common/CFTypes;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "CFNumber"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "CFNumberRef"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;-><init>()V

    return-void
.end method

.method public constructor <init>(Lorg/bytedeco/javacpp/Pointer;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    return-void
.end method

.method public static s64BitvalueOf(J)Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFNumber;
    .locals 3

    .line 1
    new-instance v0, Lorg/bytedeco/javacpp/LongPointer;

    .line 2
    .line 3
    const-wide/16 v1, 0x1

    .line 4
    .line 5
    invoke-direct {v0, v1, v2}, Lorg/bytedeco/javacpp/LongPointer;-><init>(J)V

    .line 6
    .line 7
    .line 8
    const-wide/16 v1, 0x0

    .line 9
    .line 10
    invoke-virtual {v0, v1, v2, p0, p1}, Lorg/bytedeco/javacpp/LongPointer;->put(JJ)Lorg/bytedeco/javacpp/LongPointer;

    .line 11
    .line 12
    .line 13
    const/4 p0, 0x0

    .line 14
    const/4 p1, 0x4

    .line 15
    invoke-static {p0, p1, v0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes;->CFNumberCreate(Lorg/bytedeco/javacpp/Pointer;ILorg/bytedeco/javacpp/Pointer;)Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFNumber;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method

.method public static valueOf(D)Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFNumber;
    .locals 3

    .line 10
    new-instance v0, Lorg/bytedeco/javacpp/DoublePointer;

    const-wide/16 v1, 0x1

    invoke-direct {v0, v1, v2}, Lorg/bytedeco/javacpp/DoublePointer;-><init>(J)V

    const-wide/16 v1, 0x0

    .line 11
    invoke-virtual {v0, v1, v2, p0, p1}, Lorg/bytedeco/javacpp/DoublePointer;->put(JD)Lorg/bytedeco/javacpp/DoublePointer;

    const/4 p0, 0x0

    const/4 p1, 0x6

    .line 12
    invoke-static {p0, p1, v0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes;->CFNumberCreate(Lorg/bytedeco/javacpp/Pointer;ILorg/bytedeco/javacpp/Pointer;)Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFNumber;

    move-result-object p0

    return-object p0
.end method

.method public static valueOf(F)Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFNumber;
    .locals 3

    .line 7
    new-instance v0, Lorg/bytedeco/javacpp/FloatPointer;

    const-wide/16 v1, 0x1

    invoke-direct {v0, v1, v2}, Lorg/bytedeco/javacpp/FloatPointer;-><init>(J)V

    const-wide/16 v1, 0x0

    .line 8
    invoke-virtual {v0, v1, v2, p0}, Lorg/bytedeco/javacpp/FloatPointer;->put(JF)Lorg/bytedeco/javacpp/FloatPointer;

    const/4 p0, 0x5

    .line 9
    invoke-static {v0, p0, v0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes;->CFNumberCreate(Lorg/bytedeco/javacpp/Pointer;ILorg/bytedeco/javacpp/Pointer;)Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFNumber;

    move-result-object p0

    return-object p0
.end method

.method public static valueOf(I)Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFNumber;
    .locals 3

    .line 1
    new-instance v0, Lorg/bytedeco/javacpp/IntPointer;

    const-wide/16 v1, 0x1

    invoke-direct {v0, v1, v2}, Lorg/bytedeco/javacpp/IntPointer;-><init>(J)V

    const-wide/16 v1, 0x0

    .line 2
    invoke-virtual {v0, v1, v2, p0}, Lorg/bytedeco/javacpp/IntPointer;->put(JI)Lorg/bytedeco/javacpp/IntPointer;

    const/4 p0, 0x0

    const/4 v1, 0x3

    .line 3
    invoke-static {p0, v1, v0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes;->CFNumberCreate(Lorg/bytedeco/javacpp/Pointer;ILorg/bytedeco/javacpp/Pointer;)Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFNumber;

    move-result-object p0

    return-object p0
.end method

.method public static valueOf(J)Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFNumber;
    .locals 3

    .line 4
    new-instance v0, Lorg/bytedeco/javacpp/LongPointer;

    const-wide/16 v1, 0x1

    invoke-direct {v0, v1, v2}, Lorg/bytedeco/javacpp/LongPointer;-><init>(J)V

    const-wide/16 v1, 0x0

    .line 5
    invoke-virtual {v0, v1, v2, p0, p1}, Lorg/bytedeco/javacpp/LongPointer;->put(JJ)Lorg/bytedeco/javacpp/LongPointer;

    const/4 p0, 0x0

    const/4 p1, 0x4

    .line 6
    invoke-static {p0, p1, v0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes;->CFNumberCreate(Lorg/bytedeco/javacpp/Pointer;ILorg/bytedeco/javacpp/Pointer;)Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFNumber;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public asJavaType()Ljava/lang/Object;
    .locals 2

    .line 1
    invoke-static {p0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes;->CFNumberGetType(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFNumber;)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x4

    .line 6
    if-eq v0, v1, :cond_5

    .line 7
    .line 8
    const/16 v1, 0xa

    .line 9
    .line 10
    if-eq v0, v1, :cond_5

    .line 11
    .line 12
    const/16 v1, 0xb

    .line 13
    .line 14
    if-eq v0, v1, :cond_5

    .line 15
    .line 16
    const/16 v1, 0xe

    .line 17
    .line 18
    if-ne v0, v1, :cond_0

    .line 19
    .line 20
    goto :goto_2

    .line 21
    :cond_0
    const/4 v1, 0x5

    .line 22
    if-eq v0, v1, :cond_4

    .line 23
    .line 24
    const/16 v1, 0xc

    .line 25
    .line 26
    if-ne v0, v1, :cond_1

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_1
    const/4 v1, 0x6

    .line 30
    if-eq v0, v1, :cond_3

    .line 31
    .line 32
    const/16 v1, 0xd

    .line 33
    .line 34
    if-eq v0, v1, :cond_3

    .line 35
    .line 36
    const/16 v1, 0x10

    .line 37
    .line 38
    if-ne v0, v1, :cond_2

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFNumber;->intValue()I

    .line 42
    .line 43
    .line 44
    move-result p0

    .line 45
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    return-object p0

    .line 50
    :cond_3
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFNumber;->doubleValue()D

    .line 51
    .line 52
    .line 53
    move-result-wide v0

    .line 54
    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    return-object p0

    .line 59
    :cond_4
    :goto_1
    invoke-virtual {p0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFNumber;->floatValue()F

    .line 60
    .line 61
    .line 62
    move-result p0

    .line 63
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    return-object p0

    .line 68
    :cond_5
    :goto_2
    invoke-virtual {p0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFNumber;->longValue()J

    .line 69
    .line 70
    .line 71
    move-result-wide v0

    .line 72
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    return-object p0
.end method

.method public doubleValue()D
    .locals 3

    .line 1
    new-instance v0, Lorg/bytedeco/javacpp/DoublePointer;

    .line 2
    .line 3
    const-wide/16 v1, 0x1

    .line 4
    .line 5
    invoke-direct {v0, v1, v2}, Lorg/bytedeco/javacpp/DoublePointer;-><init>(J)V

    .line 6
    .line 7
    .line 8
    const/4 v1, 0x6

    .line 9
    invoke-static {p0, v1, v0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes;->CFNumberGetValue(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFNumber;ILorg/bytedeco/javacpp/Pointer;)Z

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/DoublePointer;->get()D

    .line 13
    .line 14
    .line 15
    move-result-wide v0

    .line 16
    return-wide v0
.end method

.method public floatValue()F
    .locals 3

    .line 1
    new-instance v0, Lorg/bytedeco/javacpp/FloatPointer;

    .line 2
    .line 3
    const-wide/16 v1, 0x1

    .line 4
    .line 5
    invoke-direct {v0, v1, v2}, Lorg/bytedeco/javacpp/FloatPointer;-><init>(J)V

    .line 6
    .line 7
    .line 8
    const/4 v1, 0x5

    .line 9
    invoke-static {p0, v1, v0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes;->CFNumberGetValue(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFNumber;ILorg/bytedeco/javacpp/Pointer;)Z

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/FloatPointer;->get()F

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    return p0
.end method

.method public intValue()I
    .locals 3

    .line 1
    new-instance v0, Lorg/bytedeco/javacpp/IntPointer;

    .line 2
    .line 3
    const-wide/16 v1, 0x1

    .line 4
    .line 5
    invoke-direct {v0, v1, v2}, Lorg/bytedeco/javacpp/IntPointer;-><init>(J)V

    .line 6
    .line 7
    .line 8
    const/4 v1, 0x3

    .line 9
    invoke-static {p0, v1, v0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes;->CFNumberGetValue(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFNumber;ILorg/bytedeco/javacpp/Pointer;)Z

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/IntPointer;->get()I

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    return p0
.end method

.method public longValue()J
    .locals 3

    .line 1
    new-instance v0, Lorg/bytedeco/javacpp/LongPointer;

    .line 2
    .line 3
    const-wide/16 v1, 0x1

    .line 4
    .line 5
    invoke-direct {v0, v1, v2}, Lorg/bytedeco/javacpp/LongPointer;-><init>(J)V

    .line 6
    .line 7
    .line 8
    const/4 v1, 0x4

    .line 9
    invoke-static {p0, v1, v0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes;->CFNumberGetValue(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFNumber;ILorg/bytedeco/javacpp/Pointer;)Z

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/LongPointer;->get()J

    .line 13
    .line 14
    .line 15
    move-result-wide v0

    .line 16
    return-wide v0
.end method

.method public narrow()Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;
    .locals 0

    .line 1
    return-object p0
.end method
