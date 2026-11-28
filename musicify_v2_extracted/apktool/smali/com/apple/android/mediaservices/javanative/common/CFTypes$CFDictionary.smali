.class public Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;
.super Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Iterable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/mediaservices/javanative/common/CFTypes;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "CFDictionary"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;",
        "Ljava/lang/Iterable<",
        "Landroid/util/Pair<",
        "Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;",
        "Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;",
        ">;>;"
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "CFDictionaryRef"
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

.method public static native castToCFDictionary(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;)Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;
    .param p0    # Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "static_cast<CFDictionaryRef>"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = ""
    .end annotation
.end method

.method public static createMutable()Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;
    .locals 1

    const/16 v0, 0x10

    .line 1
    invoke-static {v0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;->createMutable(I)Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;

    move-result-object v0

    return-object v0
.end method

.method public static createMutable(I)Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;
    .locals 4

    .line 2
    new-instance v0, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;

    invoke-static {}, Lcom/apple/android/mediaservices/javanative/common/CFTypes;->kCFTypeDictionaryKeyCallBacks()Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionaryKeyCallBacks;

    move-result-object v1

    invoke-static {}, Lcom/apple/android/mediaservices/javanative/common/CFTypes;->kCFTypeDictionaryValueCallBacks()Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionaryValueCallBacks;

    move-result-object v2

    const/4 v3, 0x0

    invoke-static {v3, p0, v1, v2}, Lcom/apple/android/mediaservices/javanative/common/CFTypes;->CFDictionaryCreateMutable(Lorg/bytedeco/javacpp/Pointer;ILcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionaryKeyCallBacks;Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionaryValueCallBacks;)Lorg/bytedeco/javacpp/Pointer;

    move-result-object p0

    invoke-direct {v0, p0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    return-object v0
.end method


# virtual methods
.method public asJavaType()Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;->asMap()Ljava/util/Map;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public asMap()Ljava/util/Map;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "**>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;->size()J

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
    sget-object p0, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    .line 11
    .line 12
    return-object p0

    .line 13
    :cond_0
    new-instance v1, Ljava/util/HashMap;

    .line 14
    .line 15
    mul-int/lit8 v0, v0, 0x2

    .line 16
    .line 17
    invoke-direct {v1, v0}, Ljava/util/HashMap;-><init>(I)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;->iterator()Ljava/util/Iterator;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    check-cast v0, Landroid/util/Pair;

    .line 35
    .line 36
    :try_start_0
    iget-object v2, v0, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast v2, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;

    .line 39
    .line 40
    invoke-virtual {v2}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;->narrow()Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    invoke-virtual {v2}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;->asJavaType()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    iget-object v0, v0, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast v0, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;

    .line 51
    .line 52
    invoke-virtual {v0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;->narrow()Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-virtual {v0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;->asJavaType()Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    invoke-virtual {v1, v2, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/UnsupportedOperationException; {:try_start_0 .. :try_end_0} :catch_0

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :catch_0
    move-exception v0

    .line 65
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_1
    return-object v1

    .line 70
    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 71
    .line 72
    const-string v0, "Dictionary too large"

    .line 73
    .line 74
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    throw p0
.end method

.method public containsKey(Ljava/lang/String;)Z
    .locals 0

    .line 1
    invoke-static {p1}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFString;->valueOf(Ljava/lang/String;)Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFString;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    :try_start_0
    invoke-static {p0, p1}, Lcom/apple/android/mediaservices/javanative/common/CFTypes;->CFDictionaryContainsKey(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;)Z

    .line 6
    .line 7
    .line 8
    move-result p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    invoke-static {p1}, Lcom/apple/android/mediaservices/javanative/common/CFTypes;->CFRelease(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 13
    .line 14
    .line 15
    return p0

    .line 16
    :catchall_0
    move-exception p0

    .line 17
    invoke-static {p1}, Lcom/apple/android/mediaservices/javanative/common/CFTypes;->CFRelease(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 21
    .line 22
    .line 23
    throw p0
.end method

.method public get(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFString;)Lorg/bytedeco/javacpp/Pointer;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/mediaservices/javanative/common/CFTypes;->CFDictionaryGetValue(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;)Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;

    move-result-object p0

    return-object p0
.end method

.method public get(Ljava/lang/String;)Lorg/bytedeco/javacpp/Pointer;
    .locals 0

    .line 2
    invoke-static {p1}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFString;->valueOf(Ljava/lang/String;)Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFString;

    move-result-object p1

    .line 3
    :try_start_0
    invoke-virtual {p0, p1}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;->get(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFString;)Lorg/bytedeco/javacpp/Pointer;

    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    invoke-static {p1}, Lcom/apple/android/mediaservices/javanative/common/CFTypes;->CFRelease(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;)V

    .line 5
    invoke-virtual {p1}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    return-object p0

    :catchall_0
    move-exception p0

    .line 6
    invoke-static {p1}, Lcom/apple/android/mediaservices/javanative/common/CFTypes;->CFRelease(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;)V

    .line 7
    invoke-virtual {p1}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 8
    throw p0
.end method

.method public iterator()Ljava/util/Iterator;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "Landroid/util/Pair<",
            "Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;",
            "Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;",
            ">;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionaryIterator;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionaryIterator;-><init>(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;)V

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

.method public put(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFString;Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;)V
    .locals 0

    .line 8
    invoke-static {p0, p1, p2}, Lcom/apple/android/mediaservices/javanative/common/CFTypes;->CFDictionaryAddValue(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;)V

    return-void
.end method

.method public put(Ljava/lang/String;Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;)V
    .locals 0

    .line 1
    invoke-static {p1}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFString;->valueOf(Ljava/lang/String;)Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFString;

    move-result-object p1

    .line 2
    :try_start_0
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;->put(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFString;Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    invoke-static {p1}, Lcom/apple/android/mediaservices/javanative/common/CFTypes;->CFRelease(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;)V

    .line 4
    invoke-virtual {p1}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    return-void

    :catchall_0
    move-exception p0

    .line 5
    invoke-static {p1}, Lcom/apple/android/mediaservices/javanative/common/CFTypes;->CFRelease(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;)V

    .line 6
    invoke-virtual {p1}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 7
    throw p0
.end method

.method public size()J
    .locals 2

    .line 1
    invoke-static {p0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes;->CFDictionaryGetCount(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;)J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method
