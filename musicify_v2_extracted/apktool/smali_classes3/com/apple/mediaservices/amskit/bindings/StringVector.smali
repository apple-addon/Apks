.class public Lcom/apple/mediaservices/amskit/bindings/StringVector;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/bindings/StringVector$Iterator;
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "std::vector<std::string>"
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Properties;
    inherit = {
        Lcom/apple/mediaservices/amskit/bindings/NativeLibraryConfig;
    }
.end annotation


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/Loader;->load()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 6
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/bindings/StringVector;->allocate()V

    return-void
.end method

.method public constructor <init>(J)V
    .locals 0

    .line 7
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    invoke-direct {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/StringVector;->allocate(J)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 2

    const-wide/16 v0, 0x1

    .line 4
    invoke-direct {p0, v0, v1}, Lcom/apple/mediaservices/amskit/bindings/StringVector;-><init>(J)V

    const-wide/16 v0, 0x0

    invoke-virtual {p0, v0, v1, p1}, Lcom/apple/mediaservices/amskit/bindings/StringVector;->put(JLjava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/StringVector;

    return-void
.end method

.method public constructor <init>(Lorg/bytedeco/javacpp/BytePointer;)V
    .locals 2

    const-wide/16 v0, 0x1

    .line 2
    invoke-direct {p0, v0, v1}, Lcom/apple/mediaservices/amskit/bindings/StringVector;-><init>(J)V

    const-wide/16 v0, 0x0

    invoke-virtual {p0, v0, v1, p1}, Lcom/apple/mediaservices/amskit/bindings/StringVector;->put(JLorg/bytedeco/javacpp/BytePointer;)Lcom/apple/mediaservices/amskit/bindings/StringVector;

    return-void
.end method

.method public constructor <init>(Lorg/bytedeco/javacpp/Pointer;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lorg/bytedeco/javacpp/Pointer;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    return-void
.end method

.method public varargs constructor <init>([Ljava/lang/String;)V
    .locals 2

    .line 5
    array-length v0, p1

    int-to-long v0, v0

    invoke-direct {p0, v0, v1}, Lcom/apple/mediaservices/amskit/bindings/StringVector;-><init>(J)V

    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/StringVector;->put([Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/StringVector;

    return-void
.end method

.method public varargs constructor <init>([Lorg/bytedeco/javacpp/BytePointer;)V
    .locals 2

    .line 3
    array-length v0, p1

    int-to-long v0, v0

    invoke-direct {p0, v0, v1}, Lcom/apple/mediaservices/amskit/bindings/StringVector;-><init>(J)V

    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/StringVector;->put([Lorg/bytedeco/javacpp/BytePointer;)Lcom/apple/mediaservices/amskit/bindings/StringVector;

    return-void
.end method

.method private native allocate()V
.end method

.method private native allocate(J)V
    .param p1    # J
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "size_t"
            }
        .end annotation
    .end param
.end method


# virtual methods
.method public back()Lorg/bytedeco/javacpp/BytePointer;
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/StringVector;->size()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    const-wide/16 v2, 0x1

    .line 6
    .line 7
    sub-long/2addr v0, v2

    .line 8
    invoke-virtual {p0, v0, v1}, Lcom/apple/mediaservices/amskit/bindings/StringVector;->get(J)Lorg/bytedeco/javacpp/BytePointer;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public native begin()Lcom/apple/mediaservices/amskit/bindings/StringVector$Iterator;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public clear()V
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    invoke-virtual {p0, v0, v1}, Lcom/apple/mediaservices/amskit/bindings/StringVector;->resize(J)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public empty()Z
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/StringVector;->size()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    const-wide/16 v2, 0x0

    .line 6
    .line 7
    cmp-long p0, v0, v2

    .line 8
    .line 9
    if-nez p0, :cond_0

    .line 10
    .line 11
    const/4 p0, 0x1

    .line 12
    return p0

    .line 13
    :cond_0
    const/4 p0, 0x0

    .line 14
    return p0
.end method

.method public native end()Lcom/apple/mediaservices/amskit/bindings/StringVector$Iterator;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native erase(Lcom/apple/mediaservices/amskit/bindings/StringVector$Iterator;)Lcom/apple/mediaservices/amskit/bindings/StringVector$Iterator;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/StringVector$Iterator;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public front()Lorg/bytedeco/javacpp/BytePointer;
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    invoke-virtual {p0, v0, v1}, Lcom/apple/mediaservices/amskit/bindings/StringVector;->get(J)Lorg/bytedeco/javacpp/BytePointer;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public native get(J)Lorg/bytedeco/javacpp/BytePointer;
    .param p1    # J
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "size_t"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Index;
        function = "at"
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
    .end annotation
.end method

.method public get()[Lorg/bytedeco/javacpp/BytePointer;
    .locals 5

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/StringVector;->size()J

    move-result-wide v0

    const-wide/32 v2, 0x7fffffff

    cmp-long v0, v0, v2

    if-gez v0, :cond_0

    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/StringVector;->size()J

    move-result-wide v0

    long-to-int v0, v0

    goto :goto_0

    :cond_0
    const v0, 0x7fffffff

    :goto_0
    new-array v1, v0, [Lorg/bytedeco/javacpp/BytePointer;

    const/4 v2, 0x0

    :goto_1
    if-ge v2, v0, :cond_1

    int-to-long v3, v2

    .line 2
    invoke-virtual {p0, v3, v4}, Lcom/apple/mediaservices/amskit/bindings/StringVector;->get(J)Lorg/bytedeco/javacpp/BytePointer;

    move-result-object v3

    aput-object v3, v1, v2

    add-int/lit8 v2, v2, 0x1

    goto :goto_1

    :cond_1
    return-object v1
.end method

.method public native insert(Lcom/apple/mediaservices/amskit/bindings/StringVector$Iterator;Lorg/bytedeco/javacpp/BytePointer;)Lcom/apple/mediaservices/amskit/bindings/StringVector$Iterator;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/StringVector$Iterator;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p2    # Lorg/bytedeco/javacpp/BytePointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public pop_back()Lorg/bytedeco/javacpp/BytePointer;
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/StringVector;->size()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    const-wide/16 v2, 0x1

    .line 6
    .line 7
    sub-long/2addr v0, v2

    .line 8
    invoke-virtual {p0, v0, v1}, Lcom/apple/mediaservices/amskit/bindings/StringVector;->get(J)Lorg/bytedeco/javacpp/BytePointer;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    invoke-virtual {p0, v0, v1}, Lcom/apple/mediaservices/amskit/bindings/StringVector;->resize(J)V

    .line 13
    .line 14
    .line 15
    return-object v2
.end method

.method public push_back(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/StringVector;
    .locals 4

    .line 4
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/StringVector;->size()J

    move-result-wide v0

    const-wide/16 v2, 0x1

    add-long/2addr v2, v0

    .line 5
    invoke-virtual {p0, v2, v3}, Lcom/apple/mediaservices/amskit/bindings/StringVector;->resize(J)V

    .line 6
    invoke-virtual {p0, v0, v1, p1}, Lcom/apple/mediaservices/amskit/bindings/StringVector;->put(JLjava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/StringVector;

    move-result-object p0

    return-object p0
.end method

.method public push_back(Lorg/bytedeco/javacpp/BytePointer;)Lcom/apple/mediaservices/amskit/bindings/StringVector;
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/StringVector;->size()J

    move-result-wide v0

    const-wide/16 v2, 0x1

    add-long/2addr v2, v0

    .line 2
    invoke-virtual {p0, v2, v3}, Lcom/apple/mediaservices/amskit/bindings/StringVector;->resize(J)V

    .line 3
    invoke-virtual {p0, v0, v1, p1}, Lcom/apple/mediaservices/amskit/bindings/StringVector;->put(JLorg/bytedeco/javacpp/BytePointer;)Lcom/apple/mediaservices/amskit/bindings/StringVector;

    move-result-object p0

    return-object p0
.end method

.method public native put(JLjava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/StringVector;
    .param p1    # J
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "size_t"
            }
        .end annotation
    .end param
    .param p3    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Index;
        function = "at"
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/ValueSetter;
    .end annotation
.end method

.method public native put(JLorg/bytedeco/javacpp/BytePointer;)Lcom/apple/mediaservices/amskit/bindings/StringVector;
    .param p1    # J
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "size_t"
            }
        .end annotation
    .end param
.end method

.method public native put(Lcom/apple/mediaservices/amskit/bindings/StringVector;)Lcom/apple/mediaservices/amskit/bindings/StringVector;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/StringVector;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "operator ="
        }
    .end annotation
.end method

.method public put(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/StringVector;
    .locals 4

    .line 6
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/StringVector;->size()J

    move-result-wide v0

    const-wide/16 v2, 0x1

    cmp-long v0, v0, v2

    if-eqz v0, :cond_0

    invoke-virtual {p0, v2, v3}, Lcom/apple/mediaservices/amskit/bindings/StringVector;->resize(J)V

    :cond_0
    const-wide/16 v0, 0x0

    .line 7
    invoke-virtual {p0, v0, v1, p1}, Lcom/apple/mediaservices/amskit/bindings/StringVector;->put(JLjava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/StringVector;

    move-result-object p0

    return-object p0
.end method

.method public put(Lorg/bytedeco/javacpp/BytePointer;)Lcom/apple/mediaservices/amskit/bindings/StringVector;
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/StringVector;->size()J

    move-result-wide v0

    const-wide/16 v2, 0x1

    cmp-long v0, v0, v2

    if-eqz v0, :cond_0

    invoke-virtual {p0, v2, v3}, Lcom/apple/mediaservices/amskit/bindings/StringVector;->resize(J)V

    :cond_0
    const-wide/16 v0, 0x0

    .line 2
    invoke-virtual {p0, v0, v1, p1}, Lcom/apple/mediaservices/amskit/bindings/StringVector;->put(JLorg/bytedeco/javacpp/BytePointer;)Lcom/apple/mediaservices/amskit/bindings/StringVector;

    move-result-object p0

    return-object p0
.end method

.method public varargs put([Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/StringVector;
    .locals 4

    .line 8
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/StringVector;->size()J

    move-result-wide v0

    array-length v2, p1

    int-to-long v2, v2

    cmp-long v0, v0, v2

    if-eqz v0, :cond_0

    array-length v0, p1

    int-to-long v0, v0

    invoke-virtual {p0, v0, v1}, Lcom/apple/mediaservices/amskit/bindings/StringVector;->resize(J)V

    :cond_0
    const/4 v0, 0x0

    .line 9
    :goto_0
    array-length v1, p1

    if-ge v0, v1, :cond_1

    int-to-long v1, v0

    .line 10
    aget-object v3, p1, v0

    invoke-virtual {p0, v1, v2, v3}, Lcom/apple/mediaservices/amskit/bindings/StringVector;->put(JLjava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/StringVector;

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_1
    return-object p0
.end method

.method public varargs put([Lorg/bytedeco/javacpp/BytePointer;)Lcom/apple/mediaservices/amskit/bindings/StringVector;
    .locals 4

    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/StringVector;->size()J

    move-result-wide v0

    array-length v2, p1

    int-to-long v2, v2

    cmp-long v0, v0, v2

    if-eqz v0, :cond_0

    array-length v0, p1

    int-to-long v0, v0

    invoke-virtual {p0, v0, v1}, Lcom/apple/mediaservices/amskit/bindings/StringVector;->resize(J)V

    :cond_0
    const/4 v0, 0x0

    .line 4
    :goto_0
    array-length v1, p1

    if-ge v0, v1, :cond_1

    int-to-long v1, v0

    .line 5
    aget-object v3, p1, v0

    invoke-virtual {p0, v1, v2, v3}, Lcom/apple/mediaservices/amskit/bindings/StringVector;->put(JLorg/bytedeco/javacpp/BytePointer;)Lcom/apple/mediaservices/amskit/bindings/StringVector;

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_1
    return-object p0
.end method

.method public native resize(J)V
    .param p1    # J
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "size_t"
            }
        .end annotation
    .end param
.end method

.method public native size()J
.end method

.method public toString()Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/StringVector;->get()[Lorg/bytedeco/javacpp/BytePointer;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method
