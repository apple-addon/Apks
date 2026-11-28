.class public Lorg/bytedeco/javacpp/SizeTPointer;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "size_t"
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Properties;
    inherit = {
        Lorg/bytedeco/javacpp/presets/javacpp;
    }
.end annotation


# static fields
.field private static final logger:Lorg/bytedeco/javacpp/tools/Logger;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    const-class v0, Lorg/bytedeco/javacpp/SizeTPointer;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/bytedeco/javacpp/tools/Logger;->create(Ljava/lang/Class;)Lorg/bytedeco/javacpp/tools/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lorg/bytedeco/javacpp/SizeTPointer;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    .line 8
    .line 9
    :try_start_0
    invoke-static {}, Lorg/bytedeco/javacpp/Loader;->load()Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :catchall_0
    move-exception v0

    .line 14
    sget-object v1, Lorg/bytedeco/javacpp/SizeTPointer;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    .line 15
    .line 16
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Logger;->isDebugEnabled()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_0

    .line 21
    .line 22
    sget-object v1, Lorg/bytedeco/javacpp/SizeTPointer;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    .line 23
    .line 24
    new-instance v2, Ljava/lang/StringBuilder;

    .line 25
    .line 26
    const-string v3, "Could not load SizeTPointer: "

    .line 27
    .line 28
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-virtual {v1, v0}, Lorg/bytedeco/javacpp/tools/Logger;->debug(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    :cond_0
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 17
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    return-void
.end method

.method public constructor <init>(J)V
    .locals 4

    .line 3
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 4
    :try_start_0
    invoke-direct {p0, p1, p2}, Lorg/bytedeco/javacpp/SizeTPointer;->allocateArray(J)V

    const-wide/16 v0, 0x0

    cmp-long v2, p1, v0

    if-lez v2, :cond_1

    .line 5
    iget-wide v2, p0, Lorg/bytedeco/javacpp/Pointer;->address:J

    cmp-long p0, v2, v0

    if-eqz p0, :cond_0

    goto :goto_0

    .line 6
    :cond_0
    new-instance p0, Ljava/lang/OutOfMemoryError;

    const-string v0, "Native allocator returned address == 0"

    invoke-direct {p0, v0}, Ljava/lang/OutOfMemoryError;-><init>(Ljava/lang/String;)V

    throw p0
    :try_end_0
    .catch Ljava/lang/UnsatisfiedLinkError; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/OutOfMemoryError; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    move-exception p0

    goto :goto_1

    :cond_1
    :goto_0
    return-void

    .line 7
    :goto_1
    new-instance v0, Ljava/lang/OutOfMemoryError;

    const-string v1, "Cannot allocate new SizeTPointer("

    const-string v2, "): totalBytes = "

    .line 8
    invoke-static {p1, p2, v1, v2}, LH/a;->g(JLjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    .line 9
    invoke-static {}, Lorg/bytedeco/javacpp/Pointer;->totalBytes()J

    move-result-wide v1

    invoke-static {v1, v2}, Lorg/bytedeco/javacpp/Pointer;->formatBytes(J)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, ", physicalBytes = "

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {}, Lorg/bytedeco/javacpp/Pointer;->physicalBytes()J

    move-result-wide v1

    invoke-static {v1, v2}, Lorg/bytedeco/javacpp/Pointer;->formatBytes(J)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/OutOfMemoryError;-><init>(Ljava/lang/String;)V

    .line 10
    invoke-virtual {v0, p0}, Ljava/lang/Throwable;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 11
    throw v0

    :catch_1
    move-exception p0

    .line 12
    new-instance p1, Ljava/lang/RuntimeException;

    const-string p2, "No native JavaCPP library in memory. (Has Loader.load() been called?)"

    invoke-direct {p1, p2, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p1
.end method

.method public constructor <init>(Lorg/bytedeco/javacpp/Pointer;)V
    .locals 0

    .line 18
    invoke-direct {p0, p1}, Lorg/bytedeco/javacpp/Pointer;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    return-void
.end method

.method public varargs constructor <init>([J)V
    .locals 2

    .line 1
    array-length v0, p1

    int-to-long v0, v0

    invoke-direct {p0, v0, v1}, Lorg/bytedeco/javacpp/SizeTPointer;-><init>(J)V

    .line 2
    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/SizeTPointer;->put([J)Lorg/bytedeco/javacpp/SizeTPointer;

    return-void
.end method

.method private native allocateArray(J)V
.end method


# virtual methods
.method public bridge synthetic capacity(J)Lorg/bytedeco/javacpp/Pointer;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lorg/bytedeco/javacpp/SizeTPointer;->capacity(J)Lorg/bytedeco/javacpp/SizeTPointer;

    move-result-object p0

    return-object p0
.end method

.method public capacity(J)Lorg/bytedeco/javacpp/SizeTPointer;
    .locals 0

    .line 2
    invoke-super {p0, p1, p2}, Lorg/bytedeco/javacpp/Pointer;->capacity(J)Lorg/bytedeco/javacpp/Pointer;

    move-result-object p0

    check-cast p0, Lorg/bytedeco/javacpp/SizeTPointer;

    return-object p0
.end method

.method public get()J
    .locals 2

    const-wide/16 v0, 0x0

    .line 1
    invoke-virtual {p0, v0, v1}, Lorg/bytedeco/javacpp/SizeTPointer;->get(J)J

    move-result-wide v0

    return-wide v0
.end method

.method public native get(J)J
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "size_t"
        }
    .end annotation
.end method

.method public get([J)Lorg/bytedeco/javacpp/SizeTPointer;
    .locals 2

    .line 2
    array-length v0, p1

    const/4 v1, 0x0

    invoke-virtual {p0, p1, v1, v0}, Lorg/bytedeco/javacpp/SizeTPointer;->get([JII)Lorg/bytedeco/javacpp/SizeTPointer;

    move-result-object p0

    return-object p0
.end method

.method public get([JII)Lorg/bytedeco/javacpp/SizeTPointer;
    .locals 3

    move v0, p2

    :goto_0
    add-int v1, p2, p3

    if-ge v0, v1, :cond_0

    int-to-long v1, v0

    .line 3
    invoke-virtual {p0, v1, v2}, Lorg/bytedeco/javacpp/SizeTPointer;->get(J)J

    move-result-wide v1

    aput-wide v1, p1, v0

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-object p0
.end method

.method public bridge synthetic getPointer(J)Lorg/bytedeco/javacpp/Pointer;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lorg/bytedeco/javacpp/SizeTPointer;->getPointer(J)Lorg/bytedeco/javacpp/SizeTPointer;

    move-result-object p0

    return-object p0
.end method

.method public getPointer(J)Lorg/bytedeco/javacpp/SizeTPointer;
    .locals 1

    .line 2
    new-instance v0, Lorg/bytedeco/javacpp/SizeTPointer;

    invoke-direct {v0, p0}, Lorg/bytedeco/javacpp/SizeTPointer;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    invoke-virtual {v0, p1, p2}, Lorg/bytedeco/javacpp/Pointer;->offsetAddress(J)Lorg/bytedeco/javacpp/Pointer;

    move-result-object p0

    check-cast p0, Lorg/bytedeco/javacpp/SizeTPointer;

    return-object p0
.end method

.method public bridge synthetic limit(J)Lorg/bytedeco/javacpp/Pointer;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lorg/bytedeco/javacpp/SizeTPointer;->limit(J)Lorg/bytedeco/javacpp/SizeTPointer;

    move-result-object p0

    return-object p0
.end method

.method public limit(J)Lorg/bytedeco/javacpp/SizeTPointer;
    .locals 0

    .line 2
    invoke-super {p0, p1, p2}, Lorg/bytedeco/javacpp/Pointer;->limit(J)Lorg/bytedeco/javacpp/Pointer;

    move-result-object p0

    check-cast p0, Lorg/bytedeco/javacpp/SizeTPointer;

    return-object p0
.end method

.method public bridge synthetic position(J)Lorg/bytedeco/javacpp/Pointer;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lorg/bytedeco/javacpp/SizeTPointer;->position(J)Lorg/bytedeco/javacpp/SizeTPointer;

    move-result-object p0

    return-object p0
.end method

.method public position(J)Lorg/bytedeco/javacpp/SizeTPointer;
    .locals 0

    .line 2
    invoke-super {p0, p1, p2}, Lorg/bytedeco/javacpp/Pointer;->position(J)Lorg/bytedeco/javacpp/Pointer;

    move-result-object p0

    check-cast p0, Lorg/bytedeco/javacpp/SizeTPointer;

    return-object p0
.end method

.method public put(J)Lorg/bytedeco/javacpp/SizeTPointer;
    .locals 2

    const-wide/16 v0, 0x0

    .line 1
    invoke-virtual {p0, v0, v1, p1, p2}, Lorg/bytedeco/javacpp/SizeTPointer;->put(JJ)Lorg/bytedeco/javacpp/SizeTPointer;

    move-result-object p0

    return-object p0
.end method

.method public native put(JJ)Lorg/bytedeco/javacpp/SizeTPointer;
.end method

.method public varargs put([J)Lorg/bytedeco/javacpp/SizeTPointer;
    .locals 2

    .line 2
    array-length v0, p1

    const/4 v1, 0x0

    invoke-virtual {p0, p1, v1, v0}, Lorg/bytedeco/javacpp/SizeTPointer;->put([JII)Lorg/bytedeco/javacpp/SizeTPointer;

    move-result-object p0

    return-object p0
.end method

.method public put([JII)Lorg/bytedeco/javacpp/SizeTPointer;
    .locals 5

    move v0, p2

    :goto_0
    add-int v1, p2, p3

    if-ge v0, v1, :cond_0

    int-to-long v1, v0

    .line 3
    aget-wide v3, p1, v0

    invoke-virtual {p0, v1, v2, v3, v4}, Lorg/bytedeco/javacpp/SizeTPointer;->put(JJ)Lorg/bytedeco/javacpp/SizeTPointer;

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-object p0
.end method
