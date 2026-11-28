.class public Lorg/bytedeco/javacpp/IntPointer;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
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
    const-class v0, Lorg/bytedeco/javacpp/IntPointer;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/bytedeco/javacpp/tools/Logger;->create(Ljava/lang/Class;)Lorg/bytedeco/javacpp/tools/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lorg/bytedeco/javacpp/IntPointer;->logger:Lorg/bytedeco/javacpp/tools/Logger;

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
    sget-object v1, Lorg/bytedeco/javacpp/IntPointer;->logger:Lorg/bytedeco/javacpp/tools/Logger;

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
    sget-object v1, Lorg/bytedeco/javacpp/IntPointer;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    .line 23
    .line 24
    new-instance v2, Ljava/lang/StringBuilder;

    .line 25
    .line 26
    const-string v3, "Could not load IntPointer: "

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

    .line 26
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    return-void
.end method

.method public constructor <init>(J)V
    .locals 4

    .line 12
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 13
    :try_start_0
    invoke-direct {p0, p1, p2}, Lorg/bytedeco/javacpp/IntPointer;->allocateArray(J)V

    const-wide/16 v0, 0x0

    cmp-long v2, p1, v0

    if-lez v2, :cond_1

    .line 14
    iget-wide v2, p0, Lorg/bytedeco/javacpp/Pointer;->address:J

    cmp-long p0, v2, v0

    if-eqz p0, :cond_0

    goto :goto_0

    .line 15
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

    .line 16
    :goto_1
    new-instance v0, Ljava/lang/OutOfMemoryError;

    const-string v1, "Cannot allocate new IntPointer("

    const-string v2, "): totalBytes = "

    .line 17
    invoke-static {p1, p2, v1, v2}, LH/a;->g(JLjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    .line 18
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

    .line 19
    invoke-virtual {v0, p0}, Ljava/lang/Throwable;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 20
    throw v0

    :catch_1
    move-exception p0

    .line 21
    new-instance p1, Ljava/lang/RuntimeException;

    const-string p2, "No native JavaCPP library in memory. (Has Loader.load() been called?)"

    invoke-direct {p1, p2, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p1
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v0

    add-int/lit8 v0, v0, 0x1

    int-to-long v0, v0

    invoke-direct {p0, v0, v1}, Lorg/bytedeco/javacpp/IntPointer;-><init>(J)V

    .line 2
    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/IntPointer;->putString(Ljava/lang/String;)Lorg/bytedeco/javacpp/IntPointer;

    return-void
.end method

.method public constructor <init>(Ljava/nio/IntBuffer;)V
    .locals 4

    .line 5
    invoke-direct {p0, p1}, Lorg/bytedeco/javacpp/Pointer;-><init>(Ljava/nio/Buffer;)V

    if-eqz p1, :cond_0

    .line 6
    invoke-virtual {p1}, Ljava/nio/IntBuffer;->isDirect()Z

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {p1}, Ljava/nio/IntBuffer;->hasArray()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 7
    invoke-virtual {p1}, Ljava/nio/IntBuffer;->array()[I

    move-result-object v0

    .line 8
    array-length v1, v0

    invoke-virtual {p1}, Ljava/nio/IntBuffer;->arrayOffset()I

    move-result v2

    sub-int/2addr v1, v2

    int-to-long v1, v1

    invoke-direct {p0, v1, v2}, Lorg/bytedeco/javacpp/IntPointer;->allocateArray(J)V

    .line 9
    invoke-virtual {p1}, Ljava/nio/IntBuffer;->arrayOffset()I

    move-result v1

    array-length v2, v0

    invoke-virtual {p1}, Ljava/nio/IntBuffer;->arrayOffset()I

    move-result v3

    sub-int/2addr v2, v3

    invoke-virtual {p0, v0, v1, v2}, Lorg/bytedeco/javacpp/IntPointer;->put([III)Lorg/bytedeco/javacpp/IntPointer;

    .line 10
    invoke-virtual {p1}, Ljava/nio/Buffer;->position()I

    move-result v0

    int-to-long v0, v0

    invoke-virtual {p0, v0, v1}, Lorg/bytedeco/javacpp/IntPointer;->position(J)Lorg/bytedeco/javacpp/IntPointer;

    .line 11
    invoke-virtual {p1}, Ljava/nio/Buffer;->limit()I

    move-result p1

    int-to-long v0, p1

    invoke-virtual {p0, v0, v1}, Lorg/bytedeco/javacpp/IntPointer;->limit(J)Lorg/bytedeco/javacpp/IntPointer;

    :cond_0
    return-void
.end method

.method public constructor <init>(Lorg/bytedeco/javacpp/Pointer;)V
    .locals 0

    .line 27
    invoke-direct {p0, p1}, Lorg/bytedeco/javacpp/Pointer;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    return-void
.end method

.method public varargs constructor <init>([I)V
    .locals 2

    .line 3
    array-length v0, p1

    int-to-long v0, v0

    invoke-direct {p0, v0, v1}, Lorg/bytedeco/javacpp/IntPointer;-><init>(J)V

    .line 4
    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/IntPointer;->put([I)Lorg/bytedeco/javacpp/IntPointer;

    return-void
.end method

.method private native allocateArray(J)V
.end method


# virtual methods
.method public bridge synthetic asBuffer()Ljava/nio/Buffer;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/IntPointer;->asBuffer()Ljava/nio/IntBuffer;

    move-result-object p0

    return-object p0
.end method

.method public final asBuffer()Ljava/nio/IntBuffer;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/Pointer;->asByteBuffer()Ljava/nio/ByteBuffer;

    move-result-object p0

    invoke-virtual {p0}, Ljava/nio/ByteBuffer;->asIntBuffer()Ljava/nio/IntBuffer;

    move-result-object p0

    return-object p0
.end method

.method public capacity(J)Lorg/bytedeco/javacpp/IntPointer;
    .locals 0

    .line 2
    invoke-super {p0, p1, p2}, Lorg/bytedeco/javacpp/Pointer;->capacity(J)Lorg/bytedeco/javacpp/Pointer;

    move-result-object p0

    check-cast p0, Lorg/bytedeco/javacpp/IntPointer;

    return-object p0
.end method

.method public bridge synthetic capacity(J)Lorg/bytedeco/javacpp/Pointer;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lorg/bytedeco/javacpp/IntPointer;->capacity(J)Lorg/bytedeco/javacpp/IntPointer;

    move-result-object p0

    return-object p0
.end method

.method public get()I
    .locals 2

    const-wide/16 v0, 0x0

    .line 1
    invoke-virtual {p0, v0, v1}, Lorg/bytedeco/javacpp/IntPointer;->get(J)I

    move-result p0

    return p0
.end method

.method public native get(J)I
.end method

.method public get([I)Lorg/bytedeco/javacpp/IntPointer;
    .locals 2

    .line 2
    array-length v0, p1

    const/4 v1, 0x0

    invoke-virtual {p0, p1, v1, v0}, Lorg/bytedeco/javacpp/IntPointer;->get([III)Lorg/bytedeco/javacpp/IntPointer;

    move-result-object p0

    return-object p0
.end method

.method public native get([III)Lorg/bytedeco/javacpp/IntPointer;
.end method

.method public getPointer(J)Lorg/bytedeco/javacpp/IntPointer;
    .locals 1

    .line 2
    new-instance v0, Lorg/bytedeco/javacpp/IntPointer;

    invoke-direct {v0, p0}, Lorg/bytedeco/javacpp/IntPointer;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    invoke-virtual {v0, p1, p2}, Lorg/bytedeco/javacpp/Pointer;->offsetAddress(J)Lorg/bytedeco/javacpp/Pointer;

    move-result-object p0

    check-cast p0, Lorg/bytedeco/javacpp/IntPointer;

    return-object p0
.end method

.method public bridge synthetic getPointer(J)Lorg/bytedeco/javacpp/Pointer;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lorg/bytedeco/javacpp/IntPointer;->getPointer(J)Lorg/bytedeco/javacpp/IntPointer;

    move-result-object p0

    return-object p0
.end method

.method public getString()Ljava/lang/String;
    .locals 3

    .line 1
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/IntPointer;->getStringCodePoints()[I

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    new-instance v0, Ljava/lang/String;

    .line 6
    .line 7
    array-length v1, p0

    .line 8
    const/4 v2, 0x0

    .line 9
    invoke-direct {v0, p0, v2, v1}, Ljava/lang/String;-><init>([III)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public getStringCodePoints()[I
    .locals 5

    .line 1
    iget-wide v0, p0, Lorg/bytedeco/javacpp/Pointer;->limit:J

    .line 2
    .line 3
    iget-wide v2, p0, Lorg/bytedeco/javacpp/Pointer;->position:J

    .line 4
    .line 5
    cmp-long v4, v0, v2

    .line 6
    .line 7
    if-lez v4, :cond_0

    .line 8
    .line 9
    sub-long/2addr v0, v2

    .line 10
    const-wide/32 v2, 0x7fffffff

    .line 11
    .line 12
    .line 13
    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->min(JJ)J

    .line 14
    .line 15
    .line 16
    move-result-wide v0

    .line 17
    long-to-int v0, v0

    .line 18
    new-array v0, v0, [I

    .line 19
    .line 20
    invoke-virtual {p0, v0}, Lorg/bytedeco/javacpp/IntPointer;->get([I)Lorg/bytedeco/javacpp/IntPointer;

    .line 21
    .line 22
    .line 23
    return-object v0

    .line 24
    :cond_0
    const/16 v0, 0x10

    .line 25
    .line 26
    new-array v0, v0, [I

    .line 27
    .line 28
    const/4 v1, 0x0

    .line 29
    move v2, v1

    .line 30
    :cond_1
    :goto_0
    int-to-long v3, v2

    .line 31
    invoke-virtual {p0, v3, v4}, Lorg/bytedeco/javacpp/IntPointer;->get(J)I

    .line 32
    .line 33
    .line 34
    move-result v3

    .line 35
    aput v3, v0, v2

    .line 36
    .line 37
    if-eqz v3, :cond_2

    .line 38
    .line 39
    add-int/lit8 v2, v2, 0x1

    .line 40
    .line 41
    array-length v3, v0

    .line 42
    if-lt v2, v3, :cond_1

    .line 43
    .line 44
    array-length v3, v0

    .line 45
    mul-int/lit8 v3, v3, 0x2

    .line 46
    .line 47
    new-array v3, v3, [I

    .line 48
    .line 49
    array-length v4, v0

    .line 50
    invoke-static {v0, v1, v3, v1, v4}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 51
    .line 52
    .line 53
    move-object v0, v3

    .line 54
    goto :goto_0

    .line 55
    :cond_2
    new-array p0, v2, [I

    .line 56
    .line 57
    invoke-static {v0, v1, p0, v1, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 58
    .line 59
    .line 60
    return-object p0
.end method

.method public limit(J)Lorg/bytedeco/javacpp/IntPointer;
    .locals 0

    .line 2
    invoke-super {p0, p1, p2}, Lorg/bytedeco/javacpp/Pointer;->limit(J)Lorg/bytedeco/javacpp/Pointer;

    move-result-object p0

    check-cast p0, Lorg/bytedeco/javacpp/IntPointer;

    return-object p0
.end method

.method public bridge synthetic limit(J)Lorg/bytedeco/javacpp/Pointer;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lorg/bytedeco/javacpp/IntPointer;->limit(J)Lorg/bytedeco/javacpp/IntPointer;

    move-result-object p0

    return-object p0
.end method

.method public position(J)Lorg/bytedeco/javacpp/IntPointer;
    .locals 0

    .line 2
    invoke-super {p0, p1, p2}, Lorg/bytedeco/javacpp/Pointer;->position(J)Lorg/bytedeco/javacpp/Pointer;

    move-result-object p0

    check-cast p0, Lorg/bytedeco/javacpp/IntPointer;

    return-object p0
.end method

.method public bridge synthetic position(J)Lorg/bytedeco/javacpp/Pointer;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lorg/bytedeco/javacpp/IntPointer;->position(J)Lorg/bytedeco/javacpp/IntPointer;

    move-result-object p0

    return-object p0
.end method

.method public put(I)Lorg/bytedeco/javacpp/IntPointer;
    .locals 2

    const-wide/16 v0, 0x0

    .line 1
    invoke-virtual {p0, v0, v1, p1}, Lorg/bytedeco/javacpp/IntPointer;->put(JI)Lorg/bytedeco/javacpp/IntPointer;

    move-result-object p0

    return-object p0
.end method

.method public native put(JI)Lorg/bytedeco/javacpp/IntPointer;
.end method

.method public varargs put([I)Lorg/bytedeco/javacpp/IntPointer;
    .locals 2

    .line 2
    array-length v0, p1

    const/4 v1, 0x0

    invoke-virtual {p0, p1, v1, v0}, Lorg/bytedeco/javacpp/IntPointer;->put([III)Lorg/bytedeco/javacpp/IntPointer;

    move-result-object p0

    return-object p0
.end method

.method public native put([III)Lorg/bytedeco/javacpp/IntPointer;
.end method

.method public putString(Ljava/lang/String;)Lorg/bytedeco/javacpp/IntPointer;
    .locals 5

    .line 1
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    new-array v1, v0, [I

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    move v3, v2

    .line 9
    :goto_0
    if-ge v3, v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p1, v3}, Ljava/lang/String;->codePointAt(I)I

    .line 12
    .line 13
    .line 14
    move-result v4

    .line 15
    aput v4, v1, v3

    .line 16
    .line 17
    add-int/lit8 v3, v3, 0x1

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-virtual {p0, v1}, Lorg/bytedeco/javacpp/IntPointer;->put([I)Lorg/bytedeco/javacpp/IntPointer;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    int-to-long v0, v0

    .line 25
    invoke-virtual {p0, v0, v1, v2}, Lorg/bytedeco/javacpp/IntPointer;->put(JI)Lorg/bytedeco/javacpp/IntPointer;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    invoke-virtual {p0, v0, v1}, Lorg/bytedeco/javacpp/IntPointer;->limit(J)Lorg/bytedeco/javacpp/IntPointer;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    return-object p0
.end method

.method public sizeof()I
    .locals 2

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-class v1, Lorg/bytedeco/javacpp/IntPointer;

    .line 6
    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x4

    .line 10
    return p0

    .line 11
    :cond_0
    invoke-super {p0}, Lorg/bytedeco/javacpp/Pointer;->sizeof()I

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    return p0
.end method
