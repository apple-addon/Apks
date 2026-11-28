.class public Lcom/apple/android/mediaservices/javanative/common/AndroidMediaServices$HeaderUtil;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/mediaservices/javanative/common/AndroidMediaServices;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "HeaderUtil"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "HeaderUtil"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static headersToPairs(Lcom/apple/android/mediaservices/javanative/http/HTTPMessage$Headers;)Ljava/util/List;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/mediaservices/javanative/http/HTTPMessage$Headers;",
            ")",
            "Ljava/util/List<",
            "Landroid/util/Pair<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/LinkedList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/LinkedList;-><init>()V

    .line 4
    .line 5
    .line 6
    if-eqz p0, :cond_2

    .line 7
    .line 8
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/Pointer;->address()J

    .line 9
    .line 10
    .line 11
    move-result-wide v1

    .line 12
    const-wide/16 v3, 0x0

    .line 13
    .line 14
    cmp-long v1, v1, v3

    .line 15
    .line 16
    if-nez v1, :cond_0

    .line 17
    .line 18
    goto :goto_1

    .line 19
    :cond_0
    invoke-static {p0}, Lcom/apple/android/mediaservices/javanative/common/AndroidMediaServices$HeaderUtil;->headersToVectors(Lcom/apple/android/mediaservices/javanative/http/HTTPMessage$Headers;)Lcom/apple/android/mediaservices/javanative/common/StringVector$StringVectorNative;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    const/4 v1, 0x0

    .line 24
    :goto_0
    int-to-long v2, v1

    .line 25
    invoke-virtual {p0}, Lcom/apple/android/mediaservices/javanative/common/StringVector$StringVectorNative;->size()J

    .line 26
    .line 27
    .line 28
    move-result-wide v4

    .line 29
    cmp-long v4, v2, v4

    .line 30
    .line 31
    if-gez v4, :cond_1

    .line 32
    .line 33
    invoke-virtual {p0, v2, v3}, Lcom/apple/android/mediaservices/javanative/common/StringVector$StringVectorNative;->get(J)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    add-int/lit8 v3, v1, 0x1

    .line 38
    .line 39
    int-to-long v3, v3

    .line 40
    invoke-virtual {p0, v3, v4}, Lcom/apple/android/mediaservices/javanative/common/StringVector$StringVectorNative;->get(J)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    new-instance v4, Landroid/util/Pair;

    .line 45
    .line 46
    invoke-direct {v4, v2, v3}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0, v4}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    add-int/lit8 v1, v1, 0x2

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_1
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 56
    .line 57
    .line 58
    :cond_2
    :goto_1
    return-object v0
.end method

.method private static native headersToVectors(Lcom/apple/android/mediaservices/javanative/http/HTTPMessage$Headers;)Lcom/apple/android/mediaservices/javanative/common/StringVector$StringVectorNative;
    .param p0    # Lcom/apple/android/mediaservices/javanative/http/HTTPMessage$Headers;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public static native responseBytes(Lcom/apple/android/mediaservices/javanative/http/HTTPMessage$HTTPMessageNative;Lorg/bytedeco/javacpp/IntPointer;)Lorg/bytedeco/javacpp/BytePointer;
    .param p0    # Lcom/apple/android/mediaservices/javanative/http/HTTPMessage$HTTPMessageNative;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation
.end method
