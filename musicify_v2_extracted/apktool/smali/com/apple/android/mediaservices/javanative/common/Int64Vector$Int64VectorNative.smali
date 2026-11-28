.class public Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/mediaservices/javanative/common/Int64Vector;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "Int64VectorNative"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "std::vector<int64_t>"
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
    value = ""
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 5
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 6
    invoke-direct {p0}, Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;->allocate()V

    return-void
.end method

.method public constructor <init>(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Long;",
            ">;)V"
        }
    .end annotation

    .line 3
    invoke-direct {p0}, Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;-><init>()V

    .line 4
    invoke-virtual {p0, p1}, Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;->put(Ljava/util/List;)Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;

    return-void
.end method

.method public constructor <init>(Lorg/bytedeco/javacpp/Pointer;)V
    .locals 0

    .line 7
    invoke-direct {p0, p1}, Lorg/bytedeco/javacpp/Pointer;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    return-void
.end method

.method public varargs constructor <init>([Ljava/lang/Long;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;-><init>()V

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;->put([Ljava/lang/Long;)Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;

    return-void
.end method

.method private native allocate()V
.end method


# virtual methods
.method public native clear()V
.end method

.method public native get(J)J
    .param p1    # J
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "size_t"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "int64_t"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "operator[]"
        }
    .end annotation
.end method

.method public native isEmpty()Z
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "empty"
        }
    .end annotation
.end method

.method public native popBack()V
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "pop_back"
        }
    .end annotation
.end method

.method public native pushBack(J)V
    .param p1    # J
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "int64_t"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "push_back"
        }
    .end annotation
.end method

.method public put(Ljava/util/List;)Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Long;",
            ">;)",
            "Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;"
        }
    .end annotation

    .line 3
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Long;

    .line 4
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    invoke-virtual {p0, v0, v1}, Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;->pushBack(J)V

    goto :goto_0

    :cond_0
    return-object p0
.end method

.method public varargs put([Ljava/lang/Long;)Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;
    .locals 4

    .line 1
    array-length v0, p1

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_0

    aget-object v2, p1, v1

    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    move-result-wide v2

    .line 2
    invoke-virtual {p0, v2, v3}, Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;->pushBack(J)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    return-object p0
.end method

.method public native size()J
.end method
