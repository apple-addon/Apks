.class public Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFData;
.super Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/mediaservices/javanative/common/CFTypes;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "CFData"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "CFDataRef"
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

.method public static valueOf([B)Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFData;
    .locals 2

    .line 1
    array-length v0, p0

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-static {v1, p0, v0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes;->CFDataCreate(Lorg/bytedeco/javacpp/Pointer;[BI)Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFData;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method


# virtual methods
.method public asJavaType()Ljava/lang/Object;
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFData;->size()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    new-array v1, v0, [B

    .line 6
    .line 7
    new-instance v2, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFRange;

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    invoke-direct {v2, v3, v0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFRange;-><init>(II)V

    .line 11
    .line 12
    .line 13
    invoke-static {p0, v2, v1}, Lcom/apple/android/mediaservices/javanative/common/CFTypes;->CFDataGetBytes(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFData;Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFRange;[B)V

    .line 14
    .line 15
    .line 16
    return-object v1
.end method

.method public narrow()Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;
    .locals 0

    .line 1
    return-object p0
.end method

.method public size()I
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes;->CFDataGetLength(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFData;)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method
