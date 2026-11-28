.class public Lorg/bytedeco/javacpp/PointerPointer;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<P:",
        "Lorg/bytedeco/javacpp/Pointer;",
        ">",
        "Lorg/bytedeco/javacpp/Pointer;"
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Properties;
    inherit = {
        Lorg/bytedeco/javacpp/presets/javacpp;
    }
.end annotation


# static fields
.field private static final logger:Lorg/bytedeco/javacpp/tools/Logger;


# instance fields
.field private pointerArray:[Lorg/bytedeco/javacpp/Pointer;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[TP;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    const-class v0, Lorg/bytedeco/javacpp/PointerPointer;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/bytedeco/javacpp/tools/Logger;->create(Ljava/lang/Class;)Lorg/bytedeco/javacpp/tools/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lorg/bytedeco/javacpp/PointerPointer;->logger:Lorg/bytedeco/javacpp/tools/Logger;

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
    sget-object v1, Lorg/bytedeco/javacpp/PointerPointer;->logger:Lorg/bytedeco/javacpp/tools/Logger;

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
    sget-object v1, Lorg/bytedeco/javacpp/PointerPointer;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    .line 23
    .line 24
    new-instance v2, Ljava/lang/StringBuilder;

    .line 25
    .line 26
    const-string v3, "Could not load PointerPointer: "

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
    invoke-direct {p0, p1, p2}, Lorg/bytedeco/javacpp/PointerPointer;->allocateArray(J)V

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

    const-string v1, "Cannot allocate new PointerPointer("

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

.method public constructor <init>(Lorg/bytedeco/javacpp/Pointer;)V
    .locals 0

    .line 27
    invoke-direct {p0, p1}, Lorg/bytedeco/javacpp/Pointer;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    return-void
.end method

.method public varargs constructor <init>([Ljava/lang/String;)V
    .locals 2

    .line 1
    array-length v0, p1

    int-to-long v0, v0

    invoke-direct {p0, v0, v1}, Lorg/bytedeco/javacpp/PointerPointer;-><init>(J)V

    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/PointerPointer;->putString([Ljava/lang/String;)Lorg/bytedeco/javacpp/PointerPointer;

    return-void
.end method

.method public constructor <init>([Ljava/lang/String;Ljava/lang/String;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/UnsupportedEncodingException;
        }
    .end annotation

    .line 2
    array-length v0, p1

    int-to-long v0, v0

    invoke-direct {p0, v0, v1}, Lorg/bytedeco/javacpp/PointerPointer;-><init>(J)V

    invoke-virtual {p0, p1, p2}, Lorg/bytedeco/javacpp/PointerPointer;->putString([Ljava/lang/String;Ljava/lang/String;)Lorg/bytedeco/javacpp/PointerPointer;

    return-void
.end method

.method public constructor <init>([Ljava/lang/String;Ljava/nio/charset/Charset;)V
    .locals 2

    .line 3
    array-length v0, p1

    int-to-long v0, v0

    invoke-direct {p0, v0, v1}, Lorg/bytedeco/javacpp/PointerPointer;-><init>(J)V

    invoke-virtual {p0, p1, p2}, Lorg/bytedeco/javacpp/PointerPointer;->putString([Ljava/lang/String;Ljava/nio/charset/Charset;)Lorg/bytedeco/javacpp/PointerPointer;

    return-void
.end method

.method public varargs constructor <init>([Lorg/bytedeco/javacpp/Pointer;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([TP;)V"
        }
    .end annotation

    .line 4
    array-length v0, p1

    int-to-long v0, v0

    invoke-direct {p0, v0, v1}, Lorg/bytedeco/javacpp/PointerPointer;-><init>(J)V

    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/PointerPointer;->put([Lorg/bytedeco/javacpp/Pointer;)Lorg/bytedeco/javacpp/PointerPointer;

    return-void
.end method

.method public varargs constructor <init>([[B)V
    .locals 2

    .line 5
    array-length v0, p1

    int-to-long v0, v0

    invoke-direct {p0, v0, v1}, Lorg/bytedeco/javacpp/PointerPointer;-><init>(J)V

    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/PointerPointer;->put([[B)Lorg/bytedeco/javacpp/PointerPointer;

    return-void
.end method

.method public varargs constructor <init>([[C)V
    .locals 2

    .line 11
    array-length v0, p1

    int-to-long v0, v0

    invoke-direct {p0, v0, v1}, Lorg/bytedeco/javacpp/PointerPointer;-><init>(J)V

    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/PointerPointer;->put([[C)Lorg/bytedeco/javacpp/PointerPointer;

    return-void
.end method

.method public varargs constructor <init>([[D)V
    .locals 2

    .line 10
    array-length v0, p1

    int-to-long v0, v0

    invoke-direct {p0, v0, v1}, Lorg/bytedeco/javacpp/PointerPointer;-><init>(J)V

    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/PointerPointer;->put([[D)Lorg/bytedeco/javacpp/PointerPointer;

    return-void
.end method

.method public varargs constructor <init>([[F)V
    .locals 2

    .line 9
    array-length v0, p1

    int-to-long v0, v0

    invoke-direct {p0, v0, v1}, Lorg/bytedeco/javacpp/PointerPointer;-><init>(J)V

    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/PointerPointer;->put([[F)Lorg/bytedeco/javacpp/PointerPointer;

    return-void
.end method

.method public varargs constructor <init>([[I)V
    .locals 2

    .line 7
    array-length v0, p1

    int-to-long v0, v0

    invoke-direct {p0, v0, v1}, Lorg/bytedeco/javacpp/PointerPointer;-><init>(J)V

    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/PointerPointer;->put([[I)Lorg/bytedeco/javacpp/PointerPointer;

    return-void
.end method

.method public varargs constructor <init>([[J)V
    .locals 2

    .line 8
    array-length v0, p1

    int-to-long v0, v0

    invoke-direct {p0, v0, v1}, Lorg/bytedeco/javacpp/PointerPointer;-><init>(J)V

    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/PointerPointer;->put([[J)Lorg/bytedeco/javacpp/PointerPointer;

    return-void
.end method

.method public varargs constructor <init>([[S)V
    .locals 2

    .line 6
    array-length v0, p1

    int-to-long v0, v0

    invoke-direct {p0, v0, v1}, Lorg/bytedeco/javacpp/PointerPointer;-><init>(J)V

    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/PointerPointer;->put([[S)Lorg/bytedeco/javacpp/PointerPointer;

    return-void
.end method

.method private native allocateArray(J)V
.end method


# virtual methods
.method public bridge synthetic capacity(J)Lorg/bytedeco/javacpp/Pointer;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lorg/bytedeco/javacpp/PointerPointer;->capacity(J)Lorg/bytedeco/javacpp/PointerPointer;

    move-result-object p0

    return-object p0
.end method

.method public capacity(J)Lorg/bytedeco/javacpp/PointerPointer;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)",
            "Lorg/bytedeco/javacpp/PointerPointer<",
            "TP;>;"
        }
    .end annotation

    .line 2
    invoke-super {p0, p1, p2}, Lorg/bytedeco/javacpp/Pointer;->capacity(J)Lorg/bytedeco/javacpp/Pointer;

    move-result-object p0

    check-cast p0, Lorg/bytedeco/javacpp/PointerPointer;

    return-object p0
.end method

.method public get()Lorg/bytedeco/javacpp/Pointer;
    .locals 2

    const-wide/16 v0, 0x0

    .line 1
    invoke-virtual {p0, v0, v1}, Lorg/bytedeco/javacpp/PointerPointer;->get(J)Lorg/bytedeco/javacpp/Pointer;

    move-result-object p0

    return-object p0
.end method

.method public get(J)Lorg/bytedeco/javacpp/Pointer;
    .locals 1

    .line 3
    const-class v0, Lorg/bytedeco/javacpp/Pointer;

    invoke-virtual {p0, v0, p1, p2}, Lorg/bytedeco/javacpp/PointerPointer;->get(Ljava/lang/Class;J)Lorg/bytedeco/javacpp/Pointer;

    move-result-object p0

    return-object p0
.end method

.method public get(Ljava/lang/Class;)Lorg/bytedeco/javacpp/Pointer;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "TP;>;)TP;"
        }
    .end annotation

    const-wide/16 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0, v1}, Lorg/bytedeco/javacpp/PointerPointer;->get(Ljava/lang/Class;J)Lorg/bytedeco/javacpp/Pointer;

    move-result-object p0

    return-object p0
.end method

.method public native get(Ljava/lang/Class;J)Lorg/bytedeco/javacpp/Pointer;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "TP;>;J)TP;"
        }
    .end annotation
.end method

.method public bridge synthetic getPointer(J)Lorg/bytedeco/javacpp/Pointer;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lorg/bytedeco/javacpp/PointerPointer;->getPointer(J)Lorg/bytedeco/javacpp/PointerPointer;

    move-result-object p0

    return-object p0
.end method

.method public getPointer(J)Lorg/bytedeco/javacpp/PointerPointer;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)",
            "Lorg/bytedeco/javacpp/PointerPointer<",
            "TP;>;"
        }
    .end annotation

    .line 2
    new-instance v0, Lorg/bytedeco/javacpp/PointerPointer;

    invoke-direct {v0, p0}, Lorg/bytedeco/javacpp/PointerPointer;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    invoke-virtual {v0, p1, p2}, Lorg/bytedeco/javacpp/Pointer;->offsetAddress(J)Lorg/bytedeco/javacpp/Pointer;

    move-result-object p0

    check-cast p0, Lorg/bytedeco/javacpp/PointerPointer;

    return-object p0
.end method

.method public getString(J)Ljava/lang/String;
    .locals 1

    .line 1
    const-class v0, Lorg/bytedeco/javacpp/BytePointer;

    invoke-virtual {p0, v0, p1, p2}, Lorg/bytedeco/javacpp/PointerPointer;->get(Ljava/lang/Class;J)Lorg/bytedeco/javacpp/Pointer;

    move-result-object p0

    check-cast p0, Lorg/bytedeco/javacpp/BytePointer;

    if-eqz p0, :cond_0

    .line 2
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/BytePointer;->getString()Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_0
    const/4 p0, 0x0

    return-object p0
.end method

.method public getString(JLjava/lang/String;)Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/UnsupportedEncodingException;
        }
    .end annotation

    .line 3
    const-class v0, Lorg/bytedeco/javacpp/BytePointer;

    invoke-virtual {p0, v0, p1, p2}, Lorg/bytedeco/javacpp/PointerPointer;->get(Ljava/lang/Class;J)Lorg/bytedeco/javacpp/Pointer;

    move-result-object p0

    check-cast p0, Lorg/bytedeco/javacpp/BytePointer;

    if-eqz p0, :cond_0

    .line 4
    invoke-virtual {p0, p3}, Lorg/bytedeco/javacpp/BytePointer;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_0
    const/4 p0, 0x0

    return-object p0
.end method

.method public getString(JLjava/nio/charset/Charset;)Ljava/lang/String;
    .locals 1

    .line 5
    const-class v0, Lorg/bytedeco/javacpp/BytePointer;

    invoke-virtual {p0, v0, p1, p2}, Lorg/bytedeco/javacpp/PointerPointer;->get(Ljava/lang/Class;J)Lorg/bytedeco/javacpp/Pointer;

    move-result-object p0

    check-cast p0, Lorg/bytedeco/javacpp/BytePointer;

    if-eqz p0, :cond_0

    .line 6
    invoke-virtual {p0, p3}, Lorg/bytedeco/javacpp/BytePointer;->getString(Ljava/nio/charset/Charset;)Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_0
    const/4 p0, 0x0

    return-object p0
.end method

.method public bridge synthetic limit(J)Lorg/bytedeco/javacpp/Pointer;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lorg/bytedeco/javacpp/PointerPointer;->limit(J)Lorg/bytedeco/javacpp/PointerPointer;

    move-result-object p0

    return-object p0
.end method

.method public limit(J)Lorg/bytedeco/javacpp/PointerPointer;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)",
            "Lorg/bytedeco/javacpp/PointerPointer<",
            "TP;>;"
        }
    .end annotation

    .line 2
    invoke-super {p0, p1, p2}, Lorg/bytedeco/javacpp/Pointer;->limit(J)Lorg/bytedeco/javacpp/Pointer;

    move-result-object p0

    check-cast p0, Lorg/bytedeco/javacpp/PointerPointer;

    return-object p0
.end method

.method public bridge synthetic position(J)Lorg/bytedeco/javacpp/Pointer;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lorg/bytedeco/javacpp/PointerPointer;->position(J)Lorg/bytedeco/javacpp/PointerPointer;

    move-result-object p0

    return-object p0
.end method

.method public position(J)Lorg/bytedeco/javacpp/PointerPointer;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)",
            "Lorg/bytedeco/javacpp/PointerPointer<",
            "TP;>;"
        }
    .end annotation

    .line 2
    invoke-super {p0, p1, p2}, Lorg/bytedeco/javacpp/Pointer;->position(J)Lorg/bytedeco/javacpp/Pointer;

    move-result-object p0

    check-cast p0, Lorg/bytedeco/javacpp/PointerPointer;

    return-object p0
.end method

.method public bridge synthetic put(Lorg/bytedeco/javacpp/Pointer;)Lorg/bytedeco/javacpp/Pointer;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/PointerPointer;->put(Lorg/bytedeco/javacpp/Pointer;)Lorg/bytedeco/javacpp/PointerPointer;

    move-result-object p0

    return-object p0
.end method

.method public native put(JLorg/bytedeco/javacpp/Pointer;)Lorg/bytedeco/javacpp/PointerPointer;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Lorg/bytedeco/javacpp/Pointer;",
            ")",
            "Lorg/bytedeco/javacpp/PointerPointer<",
            "TP;>;"
        }
    .end annotation
.end method

.method public put(Lorg/bytedeco/javacpp/Pointer;)Lorg/bytedeco/javacpp/PointerPointer;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/bytedeco/javacpp/Pointer;",
            ")",
            "Lorg/bytedeco/javacpp/PointerPointer<",
            "TP;>;"
        }
    .end annotation

    const-wide/16 v0, 0x0

    .line 33
    invoke-virtual {p0, v0, v1, p1}, Lorg/bytedeco/javacpp/PointerPointer;->put(JLorg/bytedeco/javacpp/Pointer;)Lorg/bytedeco/javacpp/PointerPointer;

    move-result-object p0

    return-object p0
.end method

.method public varargs put([Lorg/bytedeco/javacpp/Pointer;)Lorg/bytedeco/javacpp/PointerPointer;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([TP;)",
            "Lorg/bytedeco/javacpp/PointerPointer<",
            "TP;>;"
        }
    .end annotation

    .line 2
    iput-object p1, p0, Lorg/bytedeco/javacpp/PointerPointer;->pointerArray:[Lorg/bytedeco/javacpp/Pointer;

    const/4 v0, 0x0

    .line 3
    :goto_0
    array-length v1, p1

    if-ge v0, v1, :cond_0

    int-to-long v1, v0

    .line 4
    aget-object v3, p1, v0

    invoke-virtual {p0, v1, v2, v3}, Lorg/bytedeco/javacpp/PointerPointer;->put(JLorg/bytedeco/javacpp/Pointer;)Lorg/bytedeco/javacpp/PointerPointer;

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-object p0
.end method

.method public varargs put([[B)Lorg/bytedeco/javacpp/PointerPointer;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([[B)",
            "Lorg/bytedeco/javacpp/PointerPointer<",
            "TP;>;"
        }
    .end annotation

    .line 5
    array-length v0, p1

    new-array v0, v0, [Lorg/bytedeco/javacpp/BytePointer;

    iput-object v0, p0, Lorg/bytedeco/javacpp/PointerPointer;->pointerArray:[Lorg/bytedeco/javacpp/Pointer;

    const/4 v0, 0x0

    .line 6
    :goto_0
    array-length v1, p1

    if-ge v0, v1, :cond_1

    .line 7
    iget-object v1, p0, Lorg/bytedeco/javacpp/PointerPointer;->pointerArray:[Lorg/bytedeco/javacpp/Pointer;

    aget-object v2, p1, v0

    if-eqz v2, :cond_0

    new-instance v2, Lorg/bytedeco/javacpp/BytePointer;

    aget-object v3, p1, v0

    invoke-direct {v2, v3}, Lorg/bytedeco/javacpp/BytePointer;-><init>([B)V

    goto :goto_1

    :cond_0
    const/4 v2, 0x0

    :goto_1
    aput-object v2, v1, v0

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    .line 8
    :cond_1
    iget-object p1, p0, Lorg/bytedeco/javacpp/PointerPointer;->pointerArray:[Lorg/bytedeco/javacpp/Pointer;

    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/PointerPointer;->put([Lorg/bytedeco/javacpp/Pointer;)Lorg/bytedeco/javacpp/PointerPointer;

    move-result-object p0

    return-object p0
.end method

.method public varargs put([[C)Lorg/bytedeco/javacpp/PointerPointer;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([[C)",
            "Lorg/bytedeco/javacpp/PointerPointer<",
            "TP;>;"
        }
    .end annotation

    .line 29
    array-length v0, p1

    new-array v0, v0, [Lorg/bytedeco/javacpp/CharPointer;

    iput-object v0, p0, Lorg/bytedeco/javacpp/PointerPointer;->pointerArray:[Lorg/bytedeco/javacpp/Pointer;

    const/4 v0, 0x0

    .line 30
    :goto_0
    array-length v1, p1

    if-ge v0, v1, :cond_1

    .line 31
    iget-object v1, p0, Lorg/bytedeco/javacpp/PointerPointer;->pointerArray:[Lorg/bytedeco/javacpp/Pointer;

    aget-object v2, p1, v0

    if-eqz v2, :cond_0

    new-instance v2, Lorg/bytedeco/javacpp/CharPointer;

    aget-object v3, p1, v0

    invoke-direct {v2, v3}, Lorg/bytedeco/javacpp/CharPointer;-><init>([C)V

    goto :goto_1

    :cond_0
    const/4 v2, 0x0

    :goto_1
    aput-object v2, v1, v0

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    .line 32
    :cond_1
    iget-object p1, p0, Lorg/bytedeco/javacpp/PointerPointer;->pointerArray:[Lorg/bytedeco/javacpp/Pointer;

    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/PointerPointer;->put([Lorg/bytedeco/javacpp/Pointer;)Lorg/bytedeco/javacpp/PointerPointer;

    move-result-object p0

    return-object p0
.end method

.method public varargs put([[D)Lorg/bytedeco/javacpp/PointerPointer;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([[D)",
            "Lorg/bytedeco/javacpp/PointerPointer<",
            "TP;>;"
        }
    .end annotation

    .line 25
    array-length v0, p1

    new-array v0, v0, [Lorg/bytedeco/javacpp/DoublePointer;

    iput-object v0, p0, Lorg/bytedeco/javacpp/PointerPointer;->pointerArray:[Lorg/bytedeco/javacpp/Pointer;

    const/4 v0, 0x0

    .line 26
    :goto_0
    array-length v1, p1

    if-ge v0, v1, :cond_1

    .line 27
    iget-object v1, p0, Lorg/bytedeco/javacpp/PointerPointer;->pointerArray:[Lorg/bytedeco/javacpp/Pointer;

    aget-object v2, p1, v0

    if-eqz v2, :cond_0

    new-instance v2, Lorg/bytedeco/javacpp/DoublePointer;

    aget-object v3, p1, v0

    invoke-direct {v2, v3}, Lorg/bytedeco/javacpp/DoublePointer;-><init>([D)V

    goto :goto_1

    :cond_0
    const/4 v2, 0x0

    :goto_1
    aput-object v2, v1, v0

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    .line 28
    :cond_1
    iget-object p1, p0, Lorg/bytedeco/javacpp/PointerPointer;->pointerArray:[Lorg/bytedeco/javacpp/Pointer;

    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/PointerPointer;->put([Lorg/bytedeco/javacpp/Pointer;)Lorg/bytedeco/javacpp/PointerPointer;

    move-result-object p0

    return-object p0
.end method

.method public varargs put([[F)Lorg/bytedeco/javacpp/PointerPointer;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([[F)",
            "Lorg/bytedeco/javacpp/PointerPointer<",
            "TP;>;"
        }
    .end annotation

    .line 21
    array-length v0, p1

    new-array v0, v0, [Lorg/bytedeco/javacpp/FloatPointer;

    iput-object v0, p0, Lorg/bytedeco/javacpp/PointerPointer;->pointerArray:[Lorg/bytedeco/javacpp/Pointer;

    const/4 v0, 0x0

    .line 22
    :goto_0
    array-length v1, p1

    if-ge v0, v1, :cond_1

    .line 23
    iget-object v1, p0, Lorg/bytedeco/javacpp/PointerPointer;->pointerArray:[Lorg/bytedeco/javacpp/Pointer;

    aget-object v2, p1, v0

    if-eqz v2, :cond_0

    new-instance v2, Lorg/bytedeco/javacpp/FloatPointer;

    aget-object v3, p1, v0

    invoke-direct {v2, v3}, Lorg/bytedeco/javacpp/FloatPointer;-><init>([F)V

    goto :goto_1

    :cond_0
    const/4 v2, 0x0

    :goto_1
    aput-object v2, v1, v0

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    .line 24
    :cond_1
    iget-object p1, p0, Lorg/bytedeco/javacpp/PointerPointer;->pointerArray:[Lorg/bytedeco/javacpp/Pointer;

    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/PointerPointer;->put([Lorg/bytedeco/javacpp/Pointer;)Lorg/bytedeco/javacpp/PointerPointer;

    move-result-object p0

    return-object p0
.end method

.method public varargs put([[I)Lorg/bytedeco/javacpp/PointerPointer;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([[I)",
            "Lorg/bytedeco/javacpp/PointerPointer<",
            "TP;>;"
        }
    .end annotation

    .line 13
    array-length v0, p1

    new-array v0, v0, [Lorg/bytedeco/javacpp/IntPointer;

    iput-object v0, p0, Lorg/bytedeco/javacpp/PointerPointer;->pointerArray:[Lorg/bytedeco/javacpp/Pointer;

    const/4 v0, 0x0

    .line 14
    :goto_0
    array-length v1, p1

    if-ge v0, v1, :cond_1

    .line 15
    iget-object v1, p0, Lorg/bytedeco/javacpp/PointerPointer;->pointerArray:[Lorg/bytedeco/javacpp/Pointer;

    aget-object v2, p1, v0

    if-eqz v2, :cond_0

    new-instance v2, Lorg/bytedeco/javacpp/IntPointer;

    aget-object v3, p1, v0

    invoke-direct {v2, v3}, Lorg/bytedeco/javacpp/IntPointer;-><init>([I)V

    goto :goto_1

    :cond_0
    const/4 v2, 0x0

    :goto_1
    aput-object v2, v1, v0

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    .line 16
    :cond_1
    iget-object p1, p0, Lorg/bytedeco/javacpp/PointerPointer;->pointerArray:[Lorg/bytedeco/javacpp/Pointer;

    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/PointerPointer;->put([Lorg/bytedeco/javacpp/Pointer;)Lorg/bytedeco/javacpp/PointerPointer;

    move-result-object p0

    return-object p0
.end method

.method public varargs put([[J)Lorg/bytedeco/javacpp/PointerPointer;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([[J)",
            "Lorg/bytedeco/javacpp/PointerPointer<",
            "TP;>;"
        }
    .end annotation

    .line 17
    array-length v0, p1

    new-array v0, v0, [Lorg/bytedeco/javacpp/LongPointer;

    iput-object v0, p0, Lorg/bytedeco/javacpp/PointerPointer;->pointerArray:[Lorg/bytedeco/javacpp/Pointer;

    const/4 v0, 0x0

    .line 18
    :goto_0
    array-length v1, p1

    if-ge v0, v1, :cond_1

    .line 19
    iget-object v1, p0, Lorg/bytedeco/javacpp/PointerPointer;->pointerArray:[Lorg/bytedeco/javacpp/Pointer;

    aget-object v2, p1, v0

    if-eqz v2, :cond_0

    new-instance v2, Lorg/bytedeco/javacpp/LongPointer;

    aget-object v3, p1, v0

    invoke-direct {v2, v3}, Lorg/bytedeco/javacpp/LongPointer;-><init>([J)V

    goto :goto_1

    :cond_0
    const/4 v2, 0x0

    :goto_1
    aput-object v2, v1, v0

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    .line 20
    :cond_1
    iget-object p1, p0, Lorg/bytedeco/javacpp/PointerPointer;->pointerArray:[Lorg/bytedeco/javacpp/Pointer;

    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/PointerPointer;->put([Lorg/bytedeco/javacpp/Pointer;)Lorg/bytedeco/javacpp/PointerPointer;

    move-result-object p0

    return-object p0
.end method

.method public varargs put([[S)Lorg/bytedeco/javacpp/PointerPointer;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([[S)",
            "Lorg/bytedeco/javacpp/PointerPointer<",
            "TP;>;"
        }
    .end annotation

    .line 9
    array-length v0, p1

    new-array v0, v0, [Lorg/bytedeco/javacpp/ShortPointer;

    iput-object v0, p0, Lorg/bytedeco/javacpp/PointerPointer;->pointerArray:[Lorg/bytedeco/javacpp/Pointer;

    const/4 v0, 0x0

    .line 10
    :goto_0
    array-length v1, p1

    if-ge v0, v1, :cond_1

    .line 11
    iget-object v1, p0, Lorg/bytedeco/javacpp/PointerPointer;->pointerArray:[Lorg/bytedeco/javacpp/Pointer;

    aget-object v2, p1, v0

    if-eqz v2, :cond_0

    new-instance v2, Lorg/bytedeco/javacpp/ShortPointer;

    aget-object v3, p1, v0

    invoke-direct {v2, v3}, Lorg/bytedeco/javacpp/ShortPointer;-><init>([S)V

    goto :goto_1

    :cond_0
    const/4 v2, 0x0

    :goto_1
    aput-object v2, v1, v0

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    .line 12
    :cond_1
    iget-object p1, p0, Lorg/bytedeco/javacpp/PointerPointer;->pointerArray:[Lorg/bytedeco/javacpp/Pointer;

    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/PointerPointer;->put([Lorg/bytedeco/javacpp/Pointer;)Lorg/bytedeco/javacpp/PointerPointer;

    move-result-object p0

    return-object p0
.end method

.method public varargs putString([Ljava/lang/String;)Lorg/bytedeco/javacpp/PointerPointer;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Ljava/lang/String;",
            ")",
            "Lorg/bytedeco/javacpp/PointerPointer<",
            "TP;>;"
        }
    .end annotation

    .line 1
    array-length v0, p1

    new-array v0, v0, [Lorg/bytedeco/javacpp/BytePointer;

    iput-object v0, p0, Lorg/bytedeco/javacpp/PointerPointer;->pointerArray:[Lorg/bytedeco/javacpp/Pointer;

    const/4 v0, 0x0

    .line 2
    :goto_0
    array-length v1, p1

    if-ge v0, v1, :cond_1

    .line 3
    iget-object v1, p0, Lorg/bytedeco/javacpp/PointerPointer;->pointerArray:[Lorg/bytedeco/javacpp/Pointer;

    aget-object v2, p1, v0

    if-eqz v2, :cond_0

    new-instance v2, Lorg/bytedeco/javacpp/BytePointer;

    aget-object v3, p1, v0

    invoke-direct {v2, v3}, Lorg/bytedeco/javacpp/BytePointer;-><init>(Ljava/lang/String;)V

    goto :goto_1

    :cond_0
    const/4 v2, 0x0

    :goto_1
    aput-object v2, v1, v0

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    .line 4
    :cond_1
    iget-object p1, p0, Lorg/bytedeco/javacpp/PointerPointer;->pointerArray:[Lorg/bytedeco/javacpp/Pointer;

    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/PointerPointer;->put([Lorg/bytedeco/javacpp/Pointer;)Lorg/bytedeco/javacpp/PointerPointer;

    move-result-object p0

    return-object p0
.end method

.method public putString([Ljava/lang/String;Ljava/lang/String;)Lorg/bytedeco/javacpp/PointerPointer;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")",
            "Lorg/bytedeco/javacpp/PointerPointer<",
            "TP;>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/UnsupportedEncodingException;
        }
    .end annotation

    .line 5
    array-length v0, p1

    new-array v0, v0, [Lorg/bytedeco/javacpp/BytePointer;

    iput-object v0, p0, Lorg/bytedeco/javacpp/PointerPointer;->pointerArray:[Lorg/bytedeco/javacpp/Pointer;

    const/4 v0, 0x0

    .line 6
    :goto_0
    array-length v1, p1

    if-ge v0, v1, :cond_1

    .line 7
    iget-object v1, p0, Lorg/bytedeco/javacpp/PointerPointer;->pointerArray:[Lorg/bytedeco/javacpp/Pointer;

    aget-object v2, p1, v0

    if-eqz v2, :cond_0

    new-instance v2, Lorg/bytedeco/javacpp/BytePointer;

    aget-object v3, p1, v0

    invoke-direct {v2, v3, p2}, Lorg/bytedeco/javacpp/BytePointer;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_1

    :cond_0
    const/4 v2, 0x0

    :goto_1
    aput-object v2, v1, v0

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    .line 8
    :cond_1
    iget-object p1, p0, Lorg/bytedeco/javacpp/PointerPointer;->pointerArray:[Lorg/bytedeco/javacpp/Pointer;

    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/PointerPointer;->put([Lorg/bytedeco/javacpp/Pointer;)Lorg/bytedeco/javacpp/PointerPointer;

    move-result-object p0

    return-object p0
.end method

.method public putString([Ljava/lang/String;Ljava/nio/charset/Charset;)Lorg/bytedeco/javacpp/PointerPointer;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Ljava/lang/String;",
            "Ljava/nio/charset/Charset;",
            ")",
            "Lorg/bytedeco/javacpp/PointerPointer<",
            "TP;>;"
        }
    .end annotation

    .line 9
    array-length v0, p1

    new-array v0, v0, [Lorg/bytedeco/javacpp/BytePointer;

    iput-object v0, p0, Lorg/bytedeco/javacpp/PointerPointer;->pointerArray:[Lorg/bytedeco/javacpp/Pointer;

    const/4 v0, 0x0

    .line 10
    :goto_0
    array-length v1, p1

    if-ge v0, v1, :cond_1

    .line 11
    iget-object v1, p0, Lorg/bytedeco/javacpp/PointerPointer;->pointerArray:[Lorg/bytedeco/javacpp/Pointer;

    aget-object v2, p1, v0

    if-eqz v2, :cond_0

    new-instance v2, Lorg/bytedeco/javacpp/BytePointer;

    aget-object v3, p1, v0

    invoke-direct {v2, v3, p2}, Lorg/bytedeco/javacpp/BytePointer;-><init>(Ljava/lang/String;Ljava/nio/charset/Charset;)V

    goto :goto_1

    :cond_0
    const/4 v2, 0x0

    :goto_1
    aput-object v2, v1, v0

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    .line 12
    :cond_1
    iget-object p1, p0, Lorg/bytedeco/javacpp/PointerPointer;->pointerArray:[Lorg/bytedeco/javacpp/Pointer;

    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/PointerPointer;->put([Lorg/bytedeco/javacpp/Pointer;)Lorg/bytedeco/javacpp/PointerPointer;

    move-result-object p0

    return-object p0
.end method
