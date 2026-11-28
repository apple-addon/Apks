.class public final Lׅ/fk;
.super Ljava/io/InputStream;
.source "_"


# instance fields
.field public final A:I

.field public B:Z

.field public final synthetic X:Lׅ/gk;


# direct methods
.method public constructor <init>(Lׅ/gk;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/fk;->X:Lׅ/gk;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/io/InputStream;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object p1, p1, Lׅ/gk;->К:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    iput p1, p0, Lׅ/fk;->A:I

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final read()I
    .locals 1

    .line 84
    const/4 v0, 0x0

    return v0
.end method

.method public final read([BII)I
    .locals 8

    .line 1
    iget p2, p0, Lׅ/fk;->A:I

    iget-object v0, p0, Lׅ/fk;->X:Lׅ/gk;

    iget-object v0, v0, Lׅ/gk;->К:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    move-result v0

    if-ge p2, v0, :cond_0

    goto/16 :goto_4

    .line 2
    :cond_0
    iget-boolean p2, p0, Lׅ/fk;->B:Z

    const/4 v0, -0x2

    const/4 v1, 0x0

    if-nez p2, :cond_4

    .line 3
    iget-object p2, p0, Lׅ/fk;->X:Lׅ/gk;

    iget p3, p2, Lׅ/gk;->H:I

    iget p2, p2, Lׅ/gk;->Р:I

    .line 4
    invoke-static {p2}, Lׅ/yn1;->K(I)I

    move-result p2

    const/4 v2, 0x1

    const/16 v3, 0x10

    if-le p2, v3, :cond_1

    const/4 v4, 0x1

    goto :goto_0

    :cond_1
    const/4 v4, 0x0

    :goto_0
    if-eqz v4, :cond_2

    const/16 v5, 0x44

    goto :goto_1

    :cond_2
    const/16 v5, 0x2c

    .line 5
    :goto_1
    invoke-static {v5}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    move-result-object v5

    sget-object v6, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    invoke-virtual {v5, v6}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    move-result-object v5

    const/16 v6, 0x52

    .line 6
    invoke-virtual {v5, v6}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    const/16 v6, 0x49

    .line 7
    invoke-virtual {v5, v6}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    const/16 v6, 0x46

    .line 8
    invoke-virtual {v5, v6}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 9
    invoke-virtual {v5, v6}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    const v6, 0x7fffffff

    .line 10
    invoke-virtual {v5, v6}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    const/16 v6, 0x57

    .line 11
    invoke-virtual {v5, v6}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    const/16 v6, 0x41

    .line 12
    invoke-virtual {v5, v6}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    const/16 v6, 0x56

    .line 13
    invoke-virtual {v5, v6}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    const/16 v6, 0x45

    .line 14
    invoke-virtual {v5, v6}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    const/16 v6, 0x66

    .line 15
    invoke-virtual {v5, v6}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    const/16 v6, 0x6d

    .line 16
    invoke-virtual {v5, v6}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    const/16 v6, 0x74

    .line 17
    invoke-virtual {v5, v6}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    const/16 v7, 0x20

    .line 18
    invoke-virtual {v5, v7}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    const/4 v7, 0x2

    if-eqz v4, :cond_3

    const/16 v4, 0x28

    .line 19
    invoke-virtual {v5, v4}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 20
    invoke-virtual {v5, v0}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 21
    invoke-virtual {v5, v7}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 22
    invoke-virtual {v5, p3}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    mul-int/lit8 p3, p3, 0x2

    mul-int p3, p3, p2

    .line 23
    div-int/lit8 p3, p3, 0x8

    invoke-virtual {v5, p3}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    mul-int/lit8 p3, p2, 0x2

    .line 24
    div-int/lit8 p3, p3, 0x8

    int-to-short p3, p3

    invoke-virtual {v5, p3}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    int-to-short p2, p2

    .line 25
    invoke-virtual {v5, p2}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    const/16 p3, 0x16

    .line 26
    invoke-virtual {v5, p3}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 27
    invoke-virtual {v5, p2}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    const/4 p2, 0x3

    .line 28
    invoke-virtual {v5, p2}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 29
    invoke-virtual {v5, v2}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 30
    invoke-virtual {v5, v1}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 31
    invoke-virtual {v5, v3}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    const/16 p2, -0x80

    .line 32
    invoke-virtual {v5, p2}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 33
    invoke-virtual {v5, v1}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 34
    invoke-virtual {v5, v1}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    const/16 p2, -0x56

    .line 35
    invoke-virtual {v5, p2}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 36
    invoke-virtual {v5, v1}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    const/16 p2, 0x38

    .line 37
    invoke-virtual {v5, p2}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    const/16 p2, -0x65

    .line 38
    invoke-virtual {v5, p2}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    const/16 p2, 0x71

    .line 39
    invoke-virtual {v5, p2}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    goto :goto_2

    .line 40
    :cond_3
    invoke-virtual {v5, v3}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 41
    invoke-virtual {v5, v2}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 42
    invoke-virtual {v5, v7}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 43
    invoke-virtual {v5, p3}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    mul-int/lit8 p3, p3, 0x2

    mul-int p3, p3, p2

    .line 44
    div-int/lit8 p3, p3, 0x8

    invoke-virtual {v5, p3}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    mul-int/lit8 p3, p2, 0x2

    .line 45
    div-int/lit8 p3, p3, 0x8

    int-to-short p3, p3

    invoke-virtual {v5, p3}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    int-to-short p2, p2

    .line 46
    invoke-virtual {v5, p2}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    :goto_2
    const/16 p2, 0x64

    .line 47
    invoke-virtual {v5, p2}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    const/16 p2, 0x61

    .line 48
    invoke-virtual {v5, p2}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 49
    invoke-virtual {v5, v6}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 50
    invoke-virtual {v5, p2}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 51
    invoke-virtual {v5, v1}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 52
    invoke-virtual {v5, v1}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 53
    invoke-virtual {v5}, Ljava/nio/Buffer;->limit()I

    move-result p2

    invoke-virtual {v5, p1, v1, p2}, Ljava/nio/ByteBuffer;->get([BII)Ljava/nio/ByteBuffer;

    .line 54
    invoke-virtual {v5}, Ljava/nio/Buffer;->limit()I

    .line 55
    iput-boolean v2, p0, Lׅ/fk;->B:Z

    .line 56
    invoke-virtual {v5}, Ljava/nio/Buffer;->limit()I

    move-result p1

    return p1

    :cond_4
    if-eqz p1, :cond_c

    if-lez p3, :cond_c

    .line 57
    :cond_5
    iget-object p2, p0, Lׅ/fk;->X:Lׅ/gk;

    iget-object p2, p2, Lׅ/gk;->Н:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 58
    monitor-enter p2

    .line 59
    :goto_3
    :try_start_0
    iget p3, p0, Lׅ/fk;->A:I

    iget-object v1, p0, Lׅ/fk;->X:Lׅ/gk;

    iget-object v1, v1, Lׅ/gk;->К:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    move-result v1

    if-ge p3, v1, :cond_6

    .line 60
    monitor-exit p2

    :goto_4
    const/4 p1, -0x1

    return p1

    :catchall_0
    move-exception p1

    goto :goto_9

    .line 61
    :cond_6
    invoke-virtual {p2}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    move-result p3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-gtz p3, :cond_7

    .line 62
    :try_start_1
    invoke-virtual {p2}, Ljava/lang/Object;->wait()V
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_3

    :catch_0
    move-exception p3

    .line 63
    :try_start_2
    const-string v1, "CcWebServer"

    const-string v2, ""

    invoke-static {v1, v2, p3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    goto :goto_3

    .line 64
    :cond_7
    monitor-exit p2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 65
    iget-object p2, p0, Lׅ/fk;->X:Lׅ/gk;

    iget-object p2, p2, Lׅ/gk;->у:Lcom/maxmpz/audioplayer/output/cc/NativeRef;

    .line 66
    iget-wide p2, p2, Lcom/maxmpz/audioplayer/output/cc/NativeRef;->В:J

    .line 67
    invoke-static {p2, p3, p1}, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->native_get_samples(J[B)I

    move-result p2

    if-ne p2, v0, :cond_8

    goto :goto_5

    :cond_8
    if-ltz p2, :cond_b

    if-nez p2, :cond_9

    const-wide/16 v1, 0x64

    .line 68
    invoke-static {v1, v2}, Landroid/os/SystemClock;->sleep(J)V

    .line 69
    :goto_5
    iget p3, p0, Lׅ/fk;->A:I

    iget-object v1, p0, Lׅ/fk;->X:Lׅ/gk;

    iget-object v1, v1, Lׅ/gk;->К:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    move-result v1

    if-ge p3, v1, :cond_5

    goto :goto_7

    .line 70
    :cond_9
    iget-object p1, p0, Lׅ/fk;->X:Lׅ/gk;

    iget-object p3, p1, Lׅ/gk;->Н:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 71
    iget p1, p1, Lׅ/gk;->р:I

    div-int p1, p2, p1

    .line 72
    monitor-enter p3

    neg-int p1, p1

    .line 73
    :try_start_3
    invoke-virtual {p3, p1}, Ljava/util/concurrent/atomic/AtomicInteger;->addAndGet(I)I

    move-result p1

    if-gez p1, :cond_a

    neg-int p1, p1

    .line 74
    invoke-virtual {p3, p1}, Ljava/util/concurrent/atomic/AtomicInteger;->addAndGet(I)I

    goto :goto_6

    :catchall_1
    move-exception p1

    goto :goto_8

    .line 75
    :cond_a
    :goto_6
    monitor-exit p3

    :goto_7
    return p2

    :goto_8
    monitor-exit p3
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    throw p1

    .line 76
    :cond_b
    new-instance p1, Ljava/io/IOException;

    const-string p3, "bytes="

    .line 77
    invoke-static {p2, p3}, Lׅ/cz0;->Н(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p2

    .line 78
    invoke-direct {p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 79
    :goto_9
    :try_start_4
    monitor-exit p2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    throw p1

    :cond_c
    return v1
.end method
