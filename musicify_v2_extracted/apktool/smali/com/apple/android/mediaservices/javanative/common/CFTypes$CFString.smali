.class public Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFString;
.super Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;
.source "MusicApp"

# interfaces
.implements Ljava/lang/CharSequence;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/mediaservices/javanative/common/CFTypes;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "CFString"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "CFStringRef"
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

.method public static valueOf(Ljava/lang/String;)Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFString;
    .locals 2

    const/4 v0, 0x0

    const v1, 0x8000100

    .line 1
    invoke-static {v0, p0, v1}, Lcom/apple/android/mediaservices/javanative/common/CFTypes;->CFStringCreateWithCString(Lorg/bytedeco/javacpp/Pointer;Ljava/lang/String;I)Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFString;

    move-result-object p0

    if-eqz p0, :cond_0

    return-object p0

    .line 2
    :cond_0
    new-instance p0, Ljava/lang/RuntimeException;

    const-string v0, "CFStringCreateWithCString returned null"

    invoke-direct {p0, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static valueOf([B)Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFString;
    .locals 4

    .line 3
    array-length v0, p0

    const v1, 0x8000100

    const/4 v2, 0x0

    const/4 v3, 0x0

    invoke-static {v3, p0, v0, v1, v2}, Lcom/apple/android/mediaservices/javanative/common/CFTypes;->CFStringCreateWithBytes(Lorg/bytedeco/javacpp/Pointer;[BIIZ)Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFString;

    move-result-object p0

    if-eqz p0, :cond_0

    return-object p0

    .line 4
    :cond_0
    new-instance p0, Ljava/lang/RuntimeException;

    const-string v0, "CFStringCreateWithCString returned null"

    invoke-direct {p0, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw p0
.end method


# virtual methods
.method public asJavaType()Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFString;->toString()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public charAt(I)C
    .locals 2

    .line 1
    int-to-long v0, p1

    .line 2
    invoke-static {p0, v0, v1}, Lcom/apple/android/mediaservices/javanative/common/CFTypes;->CFStringGetCharacterAtIndex(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFString;J)C

    .line 3
    .line 4
    .line 5
    move-result p0

    .line 6
    return p0
.end method

.method public length()I
    .locals 2

    .line 1
    invoke-static {p0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes;->CFStringGetLength(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFString;)J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    long-to-int p0, v0

    .line 6
    return p0
.end method

.method public narrow()Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;
    .locals 0

    .line 1
    return-object p0
.end method

.method public subSequence(II)Ljava/lang/CharSequence;
    .locals 2

    .line 1
    if-ne p2, p1, :cond_0

    .line 2
    .line 3
    const-string p0, ""

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFString;->length()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-ltz p1, :cond_1

    .line 11
    .line 12
    if-gt p1, p2, :cond_1

    .line 13
    .line 14
    if-gt p2, v0, :cond_1

    .line 15
    .line 16
    sub-int v0, p2, p1

    .line 17
    .line 18
    new-array v0, v0, [C

    .line 19
    .line 20
    new-instance v1, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFRange;

    .line 21
    .line 22
    invoke-direct {v1, p1, p2}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFRange;-><init>(II)V

    .line 23
    .line 24
    .line 25
    invoke-static {p0, v1, v0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes;->CFStringGetCharacters(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFString;Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFRange;[C)V

    .line 26
    .line 27
    .line 28
    new-instance p0, Ljava/lang/String;

    .line 29
    .line 30
    invoke-direct {p0, v0}, Ljava/lang/String;-><init>([C)V

    .line 31
    .line 32
    .line 33
    return-object p0

    .line 34
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 35
    .line 36
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 41
    .line 42
    .line 43
    move-result-object p2

    .line 44
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    filled-new-array {p1, p2, v0}, [Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    const-string p2, "Out of bounds subsequence request for %d,%d with string length %d"

    .line 53
    .line 54
    invoke-static {p2, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    throw p0
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFString;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    new-instance v1, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFRange;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v1, v2, v0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFRange;-><init>(II)V

    .line 9
    .line 10
    .line 11
    new-array v0, v0, [C

    .line 12
    .line 13
    invoke-static {p0, v1, v0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes;->CFStringGetCharacters(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFString;Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFRange;[C)V

    .line 14
    .line 15
    .line 16
    new-instance p0, Ljava/lang/String;

    .line 17
    .line 18
    invoke-direct {p0, v0}, Ljava/lang/String;-><init>([C)V

    .line 19
    .line 20
    .line 21
    return-object p0
.end method
