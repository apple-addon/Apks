.class public Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFArray;
.super Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Iterable;
.implements Ljava/util/RandomAccess;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/mediaservices/javanative/common/CFTypes;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "CFArray"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;",
        "Ljava/lang/Iterable<",
        "Lorg/bytedeco/javacpp/Pointer;",
        ">;",
        "Ljava/util/RandomAccess;"
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "CFArrayRef"
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Opaque;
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

.method public static native castToCFArray(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;)Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFArray;
    .param p0    # Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "static_cast<CFArrayRef>"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = ""
    .end annotation
.end method

.method public static createMutable()Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFArray;
    .locals 1

    const/16 v0, 0x10

    .line 1
    invoke-static {v0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFArray;->createMutable(I)Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFArray;

    move-result-object v0

    return-object v0
.end method

.method public static createMutable(I)Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFArray;
    .locals 3

    .line 2
    new-instance v0, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFArray;

    const/4 v1, 0x0

    invoke-static {}, Lcom/apple/android/mediaservices/javanative/common/CFTypes;->kCFTypeArrayCallBacks()Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFArrayCallBacks;

    move-result-object v2

    invoke-static {v1, p0, v2}, Lcom/apple/android/mediaservices/javanative/common/CFTypes;->CFArrayCreateMutable(Lorg/bytedeco/javacpp/Pointer;ILcom/apple/android/mediaservices/javanative/common/CFTypes$CFArrayCallBacks;)Lorg/bytedeco/javacpp/Pointer;

    move-result-object p0

    invoke-direct {v0, p0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFArray;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    return-object v0
.end method


# virtual methods
.method public add(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/mediaservices/javanative/common/CFTypes;->CFArrayAppendValue(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFArray;Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public asJavaType()Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFArray;->asList()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public asList()Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "*>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFArray;->size()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    long-to-int v0, v0

    .line 6
    if-ltz v0, :cond_2

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    sget-object p0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 11
    .line 12
    return-object p0

    .line 13
    :cond_0
    new-instance v1, Ljava/util/ArrayList;

    .line 14
    .line 15
    invoke-direct {v1, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 16
    .line 17
    .line 18
    const/4 v2, 0x0

    .line 19
    :goto_0
    if-ge v2, v0, :cond_1

    .line 20
    .line 21
    invoke-virtual {p0, v2}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFArray;->get(I)Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    invoke-virtual {v3}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;->narrow()Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    invoke-virtual {v3}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;->asJavaType()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    add-int/lit8 v2, v2, 0x1

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    return-object v1

    .line 40
    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 41
    .line 42
    const-string v0, "Array too large"

    .line 43
    .line 44
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw p0
.end method

.method public get(I)Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;
    .locals 2

    .line 1
    int-to-long v0, p1

    .line 2
    invoke-static {p0, v0, v1}, Lcom/apple/android/mediaservices/javanative/common/CFTypes;->CFArrayGetValueAtIndex(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFArray;J)Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    return-object p0
.end method

.method public iterator()Ljava/util/Iterator;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "Lorg/bytedeco/javacpp/Pointer;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFArrayIterator;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFArrayIterator;-><init>(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFArray;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public narrow()Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;
    .locals 0

    .line 1
    return-object p0
.end method

.method public size()J
    .locals 2

    .line 1
    invoke-static {p0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes;->CFArrayGetCount(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFArray;)J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method
