.class public Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicyVector;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicyVector$Iterator;
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "std::vector<AMSCore::AgeGroupContentPolicy>"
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

    .line 4
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicyVector;->allocate()V

    return-void
.end method

.method public constructor <init>(J)V
    .locals 0

    .line 5
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    invoke-direct {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicyVector;->allocate(J)V

    return-void
.end method

.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicy;)V
    .locals 2

    const-wide/16 v0, 0x1

    .line 2
    invoke-direct {p0, v0, v1}, Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicyVector;-><init>(J)V

    const-wide/16 v0, 0x0

    invoke-virtual {p0, v0, v1, p1}, Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicyVector;->put(JLcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicy;)Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicyVector;

    return-void
.end method

.method public constructor <init>(Lorg/bytedeco/javacpp/Pointer;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lorg/bytedeco/javacpp/Pointer;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    return-void
.end method

.method public varargs constructor <init>([Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicy;)V
    .locals 2

    .line 3
    array-length v0, p1

    int-to-long v0, v0

    invoke-direct {p0, v0, v1}, Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicyVector;-><init>(J)V

    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicyVector;->put([Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicy;)Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicyVector;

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
.method public back()Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicy;
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicyVector;->size()J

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
    invoke-virtual {p0, v0, v1}, Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicyVector;->get(J)Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicy;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public native begin()Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicyVector$Iterator;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public clear()V
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    invoke-virtual {p0, v0, v1}, Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicyVector;->resize(J)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public empty()Z
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicyVector;->size()J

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

.method public native end()Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicyVector$Iterator;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native erase(Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicyVector$Iterator;)Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicyVector$Iterator;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicyVector$Iterator;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public front()Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicy;
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    invoke-virtual {p0, v0, v1}, Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicyVector;->get(J)Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicy;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public native get(J)Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicy;
    .param p1    # J
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "size_t"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Index;
        function = "at"
    .end annotation
.end method

.method public get()[Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicy;
    .locals 5

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicyVector;->size()J

    move-result-wide v0

    const-wide/32 v2, 0x7fffffff

    cmp-long v0, v0, v2

    if-gez v0, :cond_0

    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicyVector;->size()J

    move-result-wide v0

    long-to-int v0, v0

    goto :goto_0

    :cond_0
    const v0, 0x7fffffff

    :goto_0
    new-array v1, v0, [Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicy;

    const/4 v2, 0x0

    :goto_1
    if-ge v2, v0, :cond_1

    int-to-long v3, v2

    .line 2
    invoke-virtual {p0, v3, v4}, Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicyVector;->get(J)Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicy;

    move-result-object v3

    aput-object v3, v1, v2

    add-int/lit8 v2, v2, 0x1

    goto :goto_1

    :cond_1
    return-object v1
.end method

.method public native insert(Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicyVector$Iterator;Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicy;)Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicyVector$Iterator;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicyVector$Iterator;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p2    # Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicy;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public pop_back()Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicy;
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicyVector;->size()J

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
    invoke-virtual {p0, v0, v1}, Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicyVector;->get(J)Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicy;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    invoke-virtual {p0, v0, v1}, Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicyVector;->resize(J)V

    .line 13
    .line 14
    .line 15
    return-object v2
.end method

.method public push_back(Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicy;)Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicyVector;
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicyVector;->size()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    const-wide/16 v2, 0x1

    .line 6
    .line 7
    add-long/2addr v2, v0

    .line 8
    invoke-virtual {p0, v2, v3}, Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicyVector;->resize(J)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v0, v1, p1}, Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicyVector;->put(JLcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicy;)Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicyVector;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public native put(JLcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicy;)Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicyVector;
    .param p1    # J
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "size_t"
            }
        .end annotation
    .end param
.end method

.method public put(Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicy;)Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicyVector;
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicyVector;->size()J

    move-result-wide v0

    const-wide/16 v2, 0x1

    cmp-long v0, v0, v2

    if-eqz v0, :cond_0

    invoke-virtual {p0, v2, v3}, Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicyVector;->resize(J)V

    :cond_0
    const-wide/16 v0, 0x0

    .line 2
    invoke-virtual {p0, v0, v1, p1}, Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicyVector;->put(JLcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicy;)Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicyVector;

    move-result-object p0

    return-object p0
.end method

.method public native put(Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicyVector;)Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicyVector;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicyVector;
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

.method public varargs put([Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicy;)Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicyVector;
    .locals 4

    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicyVector;->size()J

    move-result-wide v0

    array-length v2, p1

    int-to-long v2, v2

    cmp-long v0, v0, v2

    if-eqz v0, :cond_0

    array-length v0, p1

    int-to-long v0, v0

    invoke-virtual {p0, v0, v1}, Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicyVector;->resize(J)V

    :cond_0
    const/4 v0, 0x0

    .line 4
    :goto_0
    array-length v1, p1

    if-ge v0, v1, :cond_1

    int-to-long v1, v0

    .line 5
    aget-object v3, p1, v0

    invoke-virtual {p0, v1, v2, v3}, Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicyVector;->put(JLcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicy;)Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicyVector;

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
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicyVector;->get()[Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicy;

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
