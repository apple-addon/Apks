.class public Lcom/apple/android/music/renderer/javanative/AutomationPtrVector$AutomationPtrVectorNative;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/renderer/javanative/AutomationPtrVector;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "AutomationPtrVectorNative"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "std::vector<std::shared_ptr<seamlesscomposer::Automation>>"
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
    value = ""
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 3
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 4
    invoke-direct {p0}, Lcom/apple/android/music/renderer/javanative/AutomationPtrVector$AutomationPtrVectorNative;->allocate()V

    return-void
.end method

.method public constructor <init>(J)V
    .locals 0

    .line 5
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 6
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/renderer/javanative/AutomationPtrVector$AutomationPtrVectorNative;->allocate(J)V

    return-void
.end method

.method public constructor <init>(Lorg/bytedeco/javacpp/Pointer;)V
    .locals 0

    .line 7
    invoke-direct {p0, p1}, Lorg/bytedeco/javacpp/Pointer;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    return-void
.end method

.method public varargs constructor <init>([Lcom/apple/android/music/renderer/javanative/Automation$AutomationNativePtr;)V
    .locals 2

    .line 1
    array-length v0, p1

    int-to-long v0, v0

    invoke-direct {p0, v0, v1}, Lcom/apple/android/music/renderer/javanative/AutomationPtrVector$AutomationPtrVectorNative;-><init>(J)V

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/renderer/javanative/AutomationPtrVector$AutomationPtrVectorNative;->put([Lcom/apple/android/music/renderer/javanative/Automation$AutomationNativePtr;)Lcom/apple/android/music/renderer/javanative/AutomationPtrVector$AutomationPtrVectorNative;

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
.method public native get(J)Lcom/apple/android/music/renderer/javanative/Automation$AutomationNativePtr;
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
    .end annotation
.end method

.method public native put(JLcom/apple/android/music/renderer/javanative/Automation$AutomationNativePtr;)Lcom/apple/android/music/renderer/javanative/AutomationPtrVector$AutomationPtrVectorNative;
    .param p1    # J
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "size_t"
            }
        .end annotation
    .end param
.end method

.method public varargs put([Lcom/apple/android/music/renderer/javanative/Automation$AutomationNativePtr;)Lcom/apple/android/music/renderer/javanative/AutomationPtrVector$AutomationPtrVectorNative;
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/renderer/javanative/AutomationPtrVector$AutomationPtrVectorNative;->size()J

    move-result-wide v0

    array-length v2, p1

    int-to-long v2, v2

    cmp-long v0, v0, v2

    if-gez v0, :cond_0

    .line 2
    array-length v0, p1

    int-to-long v0, v0

    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/renderer/javanative/AutomationPtrVector$AutomationPtrVectorNative;->resize(J)V

    :cond_0
    const/4 v0, 0x0

    .line 3
    :goto_0
    array-length v1, p1

    if-ge v0, v1, :cond_1

    int-to-long v1, v0

    .line 4
    aget-object v3, p1, v0

    invoke-virtual {p0, v1, v2, v3}, Lcom/apple/android/music/renderer/javanative/AutomationPtrVector$AutomationPtrVectorNative;->put(JLcom/apple/android/music/renderer/javanative/Automation$AutomationNativePtr;)Lcom/apple/android/music/renderer/javanative/AutomationPtrVector$AutomationPtrVectorNative;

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
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "size_t"
        }
    .end annotation
.end method
