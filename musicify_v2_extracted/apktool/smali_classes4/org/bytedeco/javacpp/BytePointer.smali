.class public Lorg/bytedeco/javacpp/BytePointer;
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
    const-class v0, Lorg/bytedeco/javacpp/BytePointer;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/bytedeco/javacpp/tools/Logger;->create(Ljava/lang/Class;)Lorg/bytedeco/javacpp/tools/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lorg/bytedeco/javacpp/BytePointer;->logger:Lorg/bytedeco/javacpp/tools/Logger;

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
    sget-object v1, Lorg/bytedeco/javacpp/BytePointer;->logger:Lorg/bytedeco/javacpp/tools/Logger;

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
    sget-object v1, Lorg/bytedeco/javacpp/BytePointer;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    .line 23
    .line 24
    new-instance v2, Ljava/lang/StringBuilder;

    .line 25
    .line 26
    const-string v3, "Could not load BytePointer: "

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

    .line 30
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    return-void
.end method

.method public constructor <init>(J)V
    .locals 4

    .line 16
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 17
    :try_start_0
    invoke-direct {p0, p1, p2}, Lorg/bytedeco/javacpp/BytePointer;->allocateArray(J)V

    const-wide/16 v0, 0x0

    cmp-long v2, p1, v0

    if-lez v2, :cond_1

    .line 18
    iget-wide v2, p0, Lorg/bytedeco/javacpp/Pointer;->address:J

    cmp-long p0, v2, v0

    if-eqz p0, :cond_0

    goto :goto_0

    .line 19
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

    .line 20
    :goto_1
    new-instance v0, Ljava/lang/OutOfMemoryError;

    const-string v1, "Cannot allocate new BytePointer("

    const-string v2, "): totalBytes = "

    .line 21
    invoke-static {p1, p2, v1, v2}, LH/a;->g(JLjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    .line 22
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

    .line 23
    invoke-virtual {v0, p0}, Ljava/lang/Throwable;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 24
    throw v0

    :catch_1
    move-exception p0

    .line 25
    new-instance p1, Ljava/lang/RuntimeException;

    const-string p2, "No native JavaCPP library in memory. (Has Loader.load() been called?)"

    invoke-direct {p1, p2, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p1
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 2

    .line 5
    invoke-virtual {p1}, Ljava/lang/String;->getBytes()[B

    move-result-object v0

    array-length v0, v0

    add-int/lit8 v0, v0, 0x1

    int-to-long v0, v0

    invoke-direct {p0, v0, v1}, Lorg/bytedeco/javacpp/BytePointer;-><init>(J)V

    .line 6
    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/BytePointer;->putString(Ljava/lang/String;)Lorg/bytedeco/javacpp/BytePointer;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/UnsupportedEncodingException;
        }
    .end annotation

    .line 1
    invoke-virtual {p1, p2}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    move-result-object v0

    array-length v0, v0

    add-int/lit8 v0, v0, 0x1

    int-to-long v0, v0

    invoke-direct {p0, v0, v1}, Lorg/bytedeco/javacpp/BytePointer;-><init>(J)V

    .line 2
    invoke-virtual {p0, p1, p2}, Lorg/bytedeco/javacpp/BytePointer;->putString(Ljava/lang/String;Ljava/lang/String;)Lorg/bytedeco/javacpp/BytePointer;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/nio/charset/Charset;)V
    .locals 2

    .line 3
    invoke-virtual {p1, p2}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    move-result-object v0

    array-length v0, v0

    add-int/lit8 v0, v0, 0x1

    int-to-long v0, v0

    invoke-direct {p0, v0, v1}, Lorg/bytedeco/javacpp/BytePointer;-><init>(J)V

    .line 4
    invoke-virtual {p0, p1, p2}, Lorg/bytedeco/javacpp/BytePointer;->putString(Ljava/lang/String;Ljava/nio/charset/Charset;)Lorg/bytedeco/javacpp/BytePointer;

    return-void
.end method

.method public constructor <init>(Ljava/nio/ByteBuffer;)V
    .locals 4

    .line 9
    invoke-direct {p0, p1}, Lorg/bytedeco/javacpp/Pointer;-><init>(Ljava/nio/Buffer;)V

    if-eqz p1, :cond_0

    .line 10
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->isDirect()Z

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->hasArray()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 11
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->array()[B

    move-result-object v0

    .line 12
    array-length v1, v0

    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->arrayOffset()I

    move-result v2

    sub-int/2addr v1, v2

    int-to-long v1, v1

    invoke-direct {p0, v1, v2}, Lorg/bytedeco/javacpp/BytePointer;->allocateArray(J)V

    .line 13
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->arrayOffset()I

    move-result v1

    array-length v2, v0

    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->arrayOffset()I

    move-result v3

    sub-int/2addr v2, v3

    invoke-virtual {p0, v0, v1, v2}, Lorg/bytedeco/javacpp/BytePointer;->put([BII)Lorg/bytedeco/javacpp/BytePointer;

    .line 14
    invoke-virtual {p1}, Ljava/nio/Buffer;->position()I

    move-result v0

    int-to-long v0, v0

    invoke-virtual {p0, v0, v1}, Lorg/bytedeco/javacpp/BytePointer;->position(J)Lorg/bytedeco/javacpp/BytePointer;

    .line 15
    invoke-virtual {p1}, Ljava/nio/Buffer;->limit()I

    move-result p1

    int-to-long v0, p1

    invoke-virtual {p0, v0, v1}, Lorg/bytedeco/javacpp/BytePointer;->limit(J)Lorg/bytedeco/javacpp/BytePointer;

    :cond_0
    return-void
.end method

.method public constructor <init>(Lorg/bytedeco/javacpp/Pointer;)V
    .locals 0

    .line 31
    invoke-direct {p0, p1}, Lorg/bytedeco/javacpp/Pointer;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    return-void
.end method

.method public varargs constructor <init>([B)V
    .locals 2

    .line 7
    array-length v0, p1

    int-to-long v0, v0

    invoke-direct {p0, v0, v1}, Lorg/bytedeco/javacpp/BytePointer;-><init>(J)V

    .line 8
    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/BytePointer;->put([B)Lorg/bytedeco/javacpp/BytePointer;

    return-void
.end method

.method private native allocateArray(J)V
.end method

.method public static native strcat(Lorg/bytedeco/javacpp/BytePointer;Lorg/bytedeco/javacpp/BytePointer;)Lorg/bytedeco/javacpp/BytePointer;
    .param p0    # Lorg/bytedeco/javacpp/BytePointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "char*"
            }
        .end annotation
    .end param
    .param p1    # Lorg/bytedeco/javacpp/BytePointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "char*"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "char*"
        }
    .end annotation
.end method

.method public static native strchr(Lorg/bytedeco/javacpp/BytePointer;I)Lorg/bytedeco/javacpp/BytePointer;
    .param p0    # Lorg/bytedeco/javacpp/BytePointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "char*"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "char*"
        }
    .end annotation
.end method

.method public static native strcmp(Lorg/bytedeco/javacpp/BytePointer;Lorg/bytedeco/javacpp/BytePointer;)I
    .param p0    # Lorg/bytedeco/javacpp/BytePointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "char*"
            }
        .end annotation
    .end param
    .param p1    # Lorg/bytedeco/javacpp/BytePointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "char*"
            }
        .end annotation
    .end param
.end method

.method public static native strcoll(Lorg/bytedeco/javacpp/BytePointer;Lorg/bytedeco/javacpp/BytePointer;)I
    .param p0    # Lorg/bytedeco/javacpp/BytePointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "char*"
            }
        .end annotation
    .end param
    .param p1    # Lorg/bytedeco/javacpp/BytePointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "char*"
            }
        .end annotation
    .end param
.end method

.method public static native strcpy(Lorg/bytedeco/javacpp/BytePointer;Lorg/bytedeco/javacpp/BytePointer;)Lorg/bytedeco/javacpp/BytePointer;
    .param p0    # Lorg/bytedeco/javacpp/BytePointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "char*"
            }
        .end annotation
    .end param
    .param p1    # Lorg/bytedeco/javacpp/BytePointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "char*"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "char*"
        }
    .end annotation
.end method

.method public static native strcspn(Lorg/bytedeco/javacpp/BytePointer;Lorg/bytedeco/javacpp/BytePointer;)J
    .param p0    # Lorg/bytedeco/javacpp/BytePointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "char*"
            }
        .end annotation
    .end param
    .param p1    # Lorg/bytedeco/javacpp/BytePointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "char*"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "size_t"
        }
    .end annotation
.end method

.method public static native strerror(I)Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "char*"
        }
    .end annotation
.end method

.method public static native strlen(Lorg/bytedeco/javacpp/BytePointer;)J
    .param p0    # Lorg/bytedeco/javacpp/BytePointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "char*"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "size_t"
        }
    .end annotation
.end method

.method public static native strncat(Lorg/bytedeco/javacpp/BytePointer;Lorg/bytedeco/javacpp/BytePointer;J)Lorg/bytedeco/javacpp/BytePointer;
    .param p0    # Lorg/bytedeco/javacpp/BytePointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "char*"
            }
        .end annotation
    .end param
    .param p1    # Lorg/bytedeco/javacpp/BytePointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "char*"
            }
        .end annotation
    .end param
    .param p2    # J
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "size_t"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "char*"
        }
    .end annotation
.end method

.method public static native strncmp(Lorg/bytedeco/javacpp/BytePointer;Lorg/bytedeco/javacpp/BytePointer;J)I
    .param p0    # Lorg/bytedeco/javacpp/BytePointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "char*"
            }
        .end annotation
    .end param
    .param p1    # Lorg/bytedeco/javacpp/BytePointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "char*"
            }
        .end annotation
    .end param
    .param p2    # J
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "size_t"
            }
        .end annotation
    .end param
.end method

.method public static native strncpy(Lorg/bytedeco/javacpp/BytePointer;Lorg/bytedeco/javacpp/BytePointer;J)Lorg/bytedeco/javacpp/BytePointer;
    .param p0    # Lorg/bytedeco/javacpp/BytePointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "char*"
            }
        .end annotation
    .end param
    .param p1    # Lorg/bytedeco/javacpp/BytePointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "char*"
            }
        .end annotation
    .end param
    .param p2    # J
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "size_t"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "char*"
        }
    .end annotation
.end method

.method public static native strpbrk(Lorg/bytedeco/javacpp/BytePointer;Lorg/bytedeco/javacpp/BytePointer;)Lorg/bytedeco/javacpp/BytePointer;
    .param p0    # Lorg/bytedeco/javacpp/BytePointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "char*"
            }
        .end annotation
    .end param
    .param p1    # Lorg/bytedeco/javacpp/BytePointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "char*"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "char*"
        }
    .end annotation
.end method

.method public static native strrchr(Lorg/bytedeco/javacpp/BytePointer;I)Lorg/bytedeco/javacpp/BytePointer;
    .param p0    # Lorg/bytedeco/javacpp/BytePointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "char*"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "char*"
        }
    .end annotation
.end method

.method public static native strspn(Lorg/bytedeco/javacpp/BytePointer;Lorg/bytedeco/javacpp/BytePointer;)J
    .param p0    # Lorg/bytedeco/javacpp/BytePointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "char*"
            }
        .end annotation
    .end param
    .param p1    # Lorg/bytedeco/javacpp/BytePointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "char*"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "size_t"
        }
    .end annotation
.end method

.method public static native strstr(Lorg/bytedeco/javacpp/BytePointer;Lorg/bytedeco/javacpp/BytePointer;)Lorg/bytedeco/javacpp/BytePointer;
    .param p0    # Lorg/bytedeco/javacpp/BytePointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "char*"
            }
        .end annotation
    .end param
    .param p1    # Lorg/bytedeco/javacpp/BytePointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "char*"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "char*"
        }
    .end annotation
.end method

.method public static native strtok(Lorg/bytedeco/javacpp/BytePointer;Lorg/bytedeco/javacpp/BytePointer;)Lorg/bytedeco/javacpp/BytePointer;
    .param p0    # Lorg/bytedeco/javacpp/BytePointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "char*"
            }
        .end annotation
    .end param
    .param p1    # Lorg/bytedeco/javacpp/BytePointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "char*"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "char*"
        }
    .end annotation
.end method

.method public static native strxfrm(Lorg/bytedeco/javacpp/BytePointer;Lorg/bytedeco/javacpp/BytePointer;J)J
    .param p0    # Lorg/bytedeco/javacpp/BytePointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "char*"
            }
        .end annotation
    .end param
    .param p1    # Lorg/bytedeco/javacpp/BytePointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "char*"
            }
        .end annotation
    .end param
    .param p2    # J
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "size_t"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "size_t"
        }
    .end annotation
.end method


# virtual methods
.method public bridge synthetic asBuffer()Ljava/nio/Buffer;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/BytePointer;->asBuffer()Ljava/nio/ByteBuffer;

    move-result-object p0

    return-object p0
.end method

.method public final asBuffer()Ljava/nio/ByteBuffer;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/Pointer;->asByteBuffer()Ljava/nio/ByteBuffer;

    move-result-object p0

    return-object p0
.end method

.method public capacity(J)Lorg/bytedeco/javacpp/BytePointer;
    .locals 0

    .line 2
    invoke-super {p0, p1, p2}, Lorg/bytedeco/javacpp/Pointer;->capacity(J)Lorg/bytedeco/javacpp/Pointer;

    move-result-object p0

    check-cast p0, Lorg/bytedeco/javacpp/BytePointer;

    return-object p0
.end method

.method public bridge synthetic capacity(J)Lorg/bytedeco/javacpp/Pointer;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lorg/bytedeco/javacpp/BytePointer;->capacity(J)Lorg/bytedeco/javacpp/BytePointer;

    move-result-object p0

    return-object p0
.end method

.method public get()B
    .locals 2

    const-wide/16 v0, 0x0

    .line 1
    invoke-virtual {p0, v0, v1}, Lorg/bytedeco/javacpp/BytePointer;->get(J)B

    move-result p0

    return p0
.end method

.method public native get(J)B
.end method

.method public get([B)Lorg/bytedeco/javacpp/BytePointer;
    .locals 2

    .line 2
    array-length v0, p1

    const/4 v1, 0x0

    invoke-virtual {p0, p1, v1, v0}, Lorg/bytedeco/javacpp/BytePointer;->get([BII)Lorg/bytedeco/javacpp/BytePointer;

    move-result-object p0

    return-object p0
.end method

.method public native get([BII)Lorg/bytedeco/javacpp/BytePointer;
.end method

.method public getBool()Z
    .locals 2

    const-wide/16 v0, 0x0

    .line 1
    invoke-virtual {p0, v0, v1}, Lorg/bytedeco/javacpp/BytePointer;->getBool(J)Z

    move-result p0

    return p0
.end method

.method public native getBool(J)Z
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "bool"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/ValueGetter;
    .end annotation
.end method

.method public getChar()C
    .locals 2

    const-wide/16 v0, 0x0

    .line 1
    invoke-virtual {p0, v0, v1}, Lorg/bytedeco/javacpp/BytePointer;->getChar(J)C

    move-result p0

    return p0
.end method

.method public native getChar(J)C
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "short"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/ValueGetter;
    .end annotation
.end method

.method public getDouble()D
    .locals 2

    const-wide/16 v0, 0x0

    .line 1
    invoke-virtual {p0, v0, v1}, Lorg/bytedeco/javacpp/BytePointer;->getDouble(J)D

    move-result-wide v0

    return-wide v0
.end method

.method public native getDouble(J)D
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "double"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/ValueGetter;
    .end annotation
.end method

.method public getFloat()F
    .locals 2

    const-wide/16 v0, 0x0

    .line 1
    invoke-virtual {p0, v0, v1}, Lorg/bytedeco/javacpp/BytePointer;->getFloat(J)F

    move-result p0

    return p0
.end method

.method public native getFloat(J)F
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "float"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/ValueGetter;
    .end annotation
.end method

.method public getInt()I
    .locals 2

    const-wide/16 v0, 0x0

    .line 1
    invoke-virtual {p0, v0, v1}, Lorg/bytedeco/javacpp/BytePointer;->getInt(J)I

    move-result p0

    return p0
.end method

.method public native getInt(J)I
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "int"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/ValueGetter;
    .end annotation
.end method

.method public getLong()J
    .locals 2

    const-wide/16 v0, 0x0

    .line 1
    invoke-virtual {p0, v0, v1}, Lorg/bytedeco/javacpp/BytePointer;->getLong(J)J

    move-result-wide v0

    return-wide v0
.end method

.method public native getLong(J)J
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "long long"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/ValueGetter;
    .end annotation
.end method

.method public getPointer(J)Lorg/bytedeco/javacpp/BytePointer;
    .locals 1

    .line 2
    new-instance v0, Lorg/bytedeco/javacpp/BytePointer;

    invoke-direct {v0, p0}, Lorg/bytedeco/javacpp/BytePointer;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    invoke-virtual {v0, p1, p2}, Lorg/bytedeco/javacpp/Pointer;->offsetAddress(J)Lorg/bytedeco/javacpp/Pointer;

    move-result-object p0

    check-cast p0, Lorg/bytedeco/javacpp/BytePointer;

    return-object p0
.end method

.method public bridge synthetic getPointer(J)Lorg/bytedeco/javacpp/Pointer;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lorg/bytedeco/javacpp/BytePointer;->getPointer(J)Lorg/bytedeco/javacpp/BytePointer;

    move-result-object p0

    return-object p0
.end method

.method public getPointerValue()Lorg/bytedeco/javacpp/Pointer;
    .locals 2

    const-wide/16 v0, 0x0

    .line 1
    invoke-virtual {p0, v0, v1}, Lorg/bytedeco/javacpp/BytePointer;->getPointerValue(J)Lorg/bytedeco/javacpp/Pointer;

    move-result-object p0

    return-object p0
.end method

.method public native getPointerValue(J)Lorg/bytedeco/javacpp/Pointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "void*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/ValueGetter;
    .end annotation
.end method

.method public getShort()S
    .locals 2

    const-wide/16 v0, 0x0

    .line 1
    invoke-virtual {p0, v0, v1}, Lorg/bytedeco/javacpp/BytePointer;->getShort(J)S

    move-result p0

    return p0
.end method

.method public native getShort(J)S
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "short"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/ValueGetter;
    .end annotation
.end method

.method public getString()Ljava/lang/String;
    .locals 1

    .line 3
    new-instance v0, Ljava/lang/String;

    invoke-virtual {p0}, Lorg/bytedeco/javacpp/BytePointer;->getStringBytes()[B

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/String;-><init>([B)V

    return-object v0
.end method

.method public getString(Ljava/lang/String;)Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/UnsupportedEncodingException;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/String;

    invoke-virtual {p0}, Lorg/bytedeco/javacpp/BytePointer;->getStringBytes()[B

    move-result-object p0

    invoke-direct {v0, p0, p1}, Ljava/lang/String;-><init>([BLjava/lang/String;)V

    return-object v0
.end method

.method public getString(Ljava/nio/charset/Charset;)Ljava/lang/String;
    .locals 1

    .line 2
    new-instance v0, Ljava/lang/String;

    invoke-virtual {p0}, Lorg/bytedeco/javacpp/BytePointer;->getStringBytes()[B

    move-result-object p0

    invoke-direct {v0, p0, p1}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    return-object v0
.end method

.method public getStringBytes()[B
    .locals 4

    .line 1
    iget-wide v0, p0, Lorg/bytedeco/javacpp/Pointer;->limit:J

    .line 2
    .line 3
    iget-wide v2, p0, Lorg/bytedeco/javacpp/Pointer;->position:J

    .line 4
    .line 5
    sub-long/2addr v0, v2

    .line 6
    const-wide/16 v2, 0x0

    .line 7
    .line 8
    cmp-long v2, v0, v2

    .line 9
    .line 10
    if-gtz v2, :cond_0

    .line 11
    .line 12
    invoke-static {p0}, Lorg/bytedeco/javacpp/BytePointer;->strlen(Lorg/bytedeco/javacpp/BytePointer;)J

    .line 13
    .line 14
    .line 15
    move-result-wide v0

    .line 16
    :cond_0
    const-wide/32 v2, 0x7fffffff

    .line 17
    .line 18
    .line 19
    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->min(JJ)J

    .line 20
    .line 21
    .line 22
    move-result-wide v0

    .line 23
    long-to-int v0, v0

    .line 24
    new-array v0, v0, [B

    .line 25
    .line 26
    invoke-virtual {p0, v0}, Lorg/bytedeco/javacpp/BytePointer;->get([B)Lorg/bytedeco/javacpp/BytePointer;

    .line 27
    .line 28
    .line 29
    return-object v0
.end method

.method public getUnsigned()I
    .locals 2

    const-wide/16 v0, 0x0

    .line 1
    invoke-virtual {p0, v0, v1}, Lorg/bytedeco/javacpp/BytePointer;->getUnsigned(J)I

    move-result p0

    return p0
.end method

.method public getUnsigned(J)I
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2}, Lorg/bytedeco/javacpp/BytePointer;->get(J)B

    move-result p0

    and-int/lit16 p0, p0, 0xff

    return p0
.end method

.method public limit(J)Lorg/bytedeco/javacpp/BytePointer;
    .locals 0

    .line 2
    invoke-super {p0, p1, p2}, Lorg/bytedeco/javacpp/Pointer;->limit(J)Lorg/bytedeco/javacpp/Pointer;

    move-result-object p0

    check-cast p0, Lorg/bytedeco/javacpp/BytePointer;

    return-object p0
.end method

.method public bridge synthetic limit(J)Lorg/bytedeco/javacpp/Pointer;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lorg/bytedeco/javacpp/BytePointer;->limit(J)Lorg/bytedeco/javacpp/BytePointer;

    move-result-object p0

    return-object p0
.end method

.method public position(J)Lorg/bytedeco/javacpp/BytePointer;
    .locals 0

    .line 2
    invoke-super {p0, p1, p2}, Lorg/bytedeco/javacpp/Pointer;->position(J)Lorg/bytedeco/javacpp/Pointer;

    move-result-object p0

    check-cast p0, Lorg/bytedeco/javacpp/BytePointer;

    return-object p0
.end method

.method public bridge synthetic position(J)Lorg/bytedeco/javacpp/Pointer;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lorg/bytedeco/javacpp/BytePointer;->position(J)Lorg/bytedeco/javacpp/BytePointer;

    move-result-object p0

    return-object p0
.end method

.method public put(B)Lorg/bytedeco/javacpp/BytePointer;
    .locals 2

    const-wide/16 v0, 0x0

    .line 1
    invoke-virtual {p0, v0, v1, p1}, Lorg/bytedeco/javacpp/BytePointer;->put(JB)Lorg/bytedeco/javacpp/BytePointer;

    move-result-object p0

    return-object p0
.end method

.method public native put(JB)Lorg/bytedeco/javacpp/BytePointer;
.end method

.method public varargs put([B)Lorg/bytedeco/javacpp/BytePointer;
    .locals 2

    .line 2
    array-length v0, p1

    const/4 v1, 0x0

    invoke-virtual {p0, p1, v1, v0}, Lorg/bytedeco/javacpp/BytePointer;->put([BII)Lorg/bytedeco/javacpp/BytePointer;

    move-result-object p0

    return-object p0
.end method

.method public native put([BII)Lorg/bytedeco/javacpp/BytePointer;
.end method

.method public native putBool(JZ)Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "bool"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/ValueSetter;
    .end annotation
.end method

.method public putBool(Z)Lorg/bytedeco/javacpp/BytePointer;
    .locals 2

    const-wide/16 v0, 0x0

    .line 1
    invoke-virtual {p0, v0, v1, p1}, Lorg/bytedeco/javacpp/BytePointer;->putBool(JZ)Lorg/bytedeco/javacpp/BytePointer;

    move-result-object p0

    return-object p0
.end method

.method public putChar(C)Lorg/bytedeco/javacpp/BytePointer;
    .locals 2

    const-wide/16 v0, 0x0

    .line 1
    invoke-virtual {p0, v0, v1, p1}, Lorg/bytedeco/javacpp/BytePointer;->putChar(JC)Lorg/bytedeco/javacpp/BytePointer;

    move-result-object p0

    return-object p0
.end method

.method public native putChar(JC)Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "short"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/ValueSetter;
    .end annotation
.end method

.method public putDouble(D)Lorg/bytedeco/javacpp/BytePointer;
    .locals 2

    const-wide/16 v0, 0x0

    .line 1
    invoke-virtual {p0, v0, v1, p1, p2}, Lorg/bytedeco/javacpp/BytePointer;->putDouble(JD)Lorg/bytedeco/javacpp/BytePointer;

    move-result-object p0

    return-object p0
.end method

.method public native putDouble(JD)Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "double"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/ValueSetter;
    .end annotation
.end method

.method public putFloat(F)Lorg/bytedeco/javacpp/BytePointer;
    .locals 2

    const-wide/16 v0, 0x0

    .line 1
    invoke-virtual {p0, v0, v1, p1}, Lorg/bytedeco/javacpp/BytePointer;->putFloat(JF)Lorg/bytedeco/javacpp/BytePointer;

    move-result-object p0

    return-object p0
.end method

.method public native putFloat(JF)Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "float"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/ValueSetter;
    .end annotation
.end method

.method public putInt(I)Lorg/bytedeco/javacpp/BytePointer;
    .locals 2

    const-wide/16 v0, 0x0

    .line 1
    invoke-virtual {p0, v0, v1, p1}, Lorg/bytedeco/javacpp/BytePointer;->putInt(JI)Lorg/bytedeco/javacpp/BytePointer;

    move-result-object p0

    return-object p0
.end method

.method public native putInt(JI)Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "int"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/ValueSetter;
    .end annotation
.end method

.method public putLong(J)Lorg/bytedeco/javacpp/BytePointer;
    .locals 2

    const-wide/16 v0, 0x0

    .line 1
    invoke-virtual {p0, v0, v1, p1, p2}, Lorg/bytedeco/javacpp/BytePointer;->putLong(JJ)Lorg/bytedeco/javacpp/BytePointer;

    move-result-object p0

    return-object p0
.end method

.method public native putLong(JJ)Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "long long"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/ValueSetter;
    .end annotation
.end method

.method public native putPointerValue(JLorg/bytedeco/javacpp/Pointer;)Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "void*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/ValueSetter;
    .end annotation
.end method

.method public putPointerValue(Lorg/bytedeco/javacpp/Pointer;)Lorg/bytedeco/javacpp/BytePointer;
    .locals 2

    const-wide/16 v0, 0x0

    .line 1
    invoke-virtual {p0, v0, v1, p1}, Lorg/bytedeco/javacpp/BytePointer;->putPointerValue(JLorg/bytedeco/javacpp/Pointer;)Lorg/bytedeco/javacpp/BytePointer;

    move-result-object p0

    return-object p0
.end method

.method public native putShort(JS)Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "short"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/ValueSetter;
    .end annotation
.end method

.method public putShort(S)Lorg/bytedeco/javacpp/BytePointer;
    .locals 2

    const-wide/16 v0, 0x0

    .line 1
    invoke-virtual {p0, v0, v1, p1}, Lorg/bytedeco/javacpp/BytePointer;->putShort(JS)Lorg/bytedeco/javacpp/BytePointer;

    move-result-object p0

    return-object p0
.end method

.method public putString(Ljava/lang/String;)Lorg/bytedeco/javacpp/BytePointer;
    .locals 3

    .line 5
    invoke-virtual {p1}, Ljava/lang/String;->getBytes()[B

    move-result-object p1

    .line 6
    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/BytePointer;->put([B)Lorg/bytedeco/javacpp/BytePointer;

    move-result-object p0

    array-length v0, p1

    int-to-long v0, v0

    const/4 v2, 0x0

    invoke-virtual {p0, v0, v1, v2}, Lorg/bytedeco/javacpp/BytePointer;->put(JB)Lorg/bytedeco/javacpp/BytePointer;

    move-result-object p0

    array-length p1, p1

    int-to-long v0, p1

    invoke-virtual {p0, v0, v1}, Lorg/bytedeco/javacpp/BytePointer;->limit(J)Lorg/bytedeco/javacpp/BytePointer;

    move-result-object p0

    return-object p0
.end method

.method public putString(Ljava/lang/String;Ljava/lang/String;)Lorg/bytedeco/javacpp/BytePointer;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/UnsupportedEncodingException;
        }
    .end annotation

    .line 1
    invoke-virtual {p1, p2}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    move-result-object p1

    .line 2
    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/BytePointer;->put([B)Lorg/bytedeco/javacpp/BytePointer;

    move-result-object p0

    array-length p2, p1

    int-to-long v0, p2

    const/4 p2, 0x0

    invoke-virtual {p0, v0, v1, p2}, Lorg/bytedeco/javacpp/BytePointer;->put(JB)Lorg/bytedeco/javacpp/BytePointer;

    move-result-object p0

    array-length p1, p1

    int-to-long p1, p1

    invoke-virtual {p0, p1, p2}, Lorg/bytedeco/javacpp/BytePointer;->limit(J)Lorg/bytedeco/javacpp/BytePointer;

    move-result-object p0

    return-object p0
.end method

.method public putString(Ljava/lang/String;Ljava/nio/charset/Charset;)Lorg/bytedeco/javacpp/BytePointer;
    .locals 2

    .line 3
    invoke-virtual {p1, p2}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    move-result-object p1

    .line 4
    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/BytePointer;->put([B)Lorg/bytedeco/javacpp/BytePointer;

    move-result-object p0

    array-length p2, p1

    int-to-long v0, p2

    const/4 p2, 0x0

    invoke-virtual {p0, v0, v1, p2}, Lorg/bytedeco/javacpp/BytePointer;->put(JB)Lorg/bytedeco/javacpp/BytePointer;

    move-result-object p0

    array-length p1, p1

    int-to-long p1, p1

    invoke-virtual {p0, p1, p2}, Lorg/bytedeco/javacpp/BytePointer;->limit(J)Lorg/bytedeco/javacpp/BytePointer;

    move-result-object p0

    return-object p0
.end method

.method public putUnsigned(I)Lorg/bytedeco/javacpp/BytePointer;
    .locals 2

    const-wide/16 v0, 0x0

    .line 1
    invoke-virtual {p0, v0, v1, p1}, Lorg/bytedeco/javacpp/BytePointer;->putUnsigned(JI)Lorg/bytedeco/javacpp/BytePointer;

    move-result-object p0

    return-object p0
.end method

.method public putUnsigned(JI)Lorg/bytedeco/javacpp/BytePointer;
    .locals 0

    int-to-byte p3, p3

    .line 2
    invoke-virtual {p0, p1, p2, p3}, Lorg/bytedeco/javacpp/BytePointer;->put(JB)Lorg/bytedeco/javacpp/BytePointer;

    move-result-object p0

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
    const-class v1, Lorg/bytedeco/javacpp/BytePointer;

    .line 6
    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x1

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
