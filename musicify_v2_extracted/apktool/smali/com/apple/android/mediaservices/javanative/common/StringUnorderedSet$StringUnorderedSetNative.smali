.class public Lcom/apple/android/mediaservices/javanative/common/StringUnorderedSet$StringUnorderedSetNative;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/mediaservices/javanative/common/StringUnorderedSet;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "StringUnorderedSetNative"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "std::unordered_set<std::string>"
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
    value = ""
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 8
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 9
    invoke-direct {p0}, Lcom/apple/android/mediaservices/javanative/common/StringUnorderedSet$StringUnorderedSetNative;->allocate()V

    return-void
.end method

.method public constructor <init>(Ljava/util/Set;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 4
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 5
    invoke-direct {p0}, Lcom/apple/android/mediaservices/javanative/common/StringUnorderedSet$StringUnorderedSetNative;->allocate()V

    .line 6
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    .line 7
    invoke-virtual {p0, v0}, Lcom/apple/android/mediaservices/javanative/common/StringUnorderedSet$StringUnorderedSetNative;->insert(Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    return-void
.end method

.method public constructor <init>(Lorg/bytedeco/javacpp/Pointer;)V
    .locals 0

    .line 10
    invoke-direct {p0, p1}, Lorg/bytedeco/javacpp/Pointer;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    return-void
.end method

.method public varargs constructor <init>([Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 2
    invoke-direct {p0}, Lcom/apple/android/mediaservices/javanative/common/StringUnorderedSet$StringUnorderedSetNative;->allocate()V

    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/mediaservices/javanative/common/StringUnorderedSet$StringUnorderedSetNative;->insert([Ljava/lang/String;)Lcom/apple/android/mediaservices/javanative/common/StringUnorderedSet$StringUnorderedSetNative;

    return-void
.end method

.method private native allocate()V
.end method


# virtual methods
.method public varargs insert([Ljava/lang/String;)Lcom/apple/android/mediaservices/javanative/common/StringUnorderedSet$StringUnorderedSetNative;
    .locals 2

    const/4 v0, 0x0

    .line 1
    :goto_0
    array-length v1, p1

    if-ge v0, v1, :cond_0

    .line 2
    aget-object v1, p1, v0

    invoke-virtual {p0, v1}, Lcom/apple/android/mediaservices/javanative/common/StringUnorderedSet$StringUnorderedSetNative;->insert(Ljava/lang/String;)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-object p0
.end method

.method public native insert(Ljava/lang/String;)V
    .param p1    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
.end method

.method public native size()J
.end method
