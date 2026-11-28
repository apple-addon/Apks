.class public final Lta/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/google/android/exoplayer2/appleextersion/DecryptorProxy;


# instance fields
.field public final a:I

.field public final b:I

.field public c:Lcom/apple/android/music/renderer/javanative/SVDecryptor$SVDecryptorPtr;

.field public final d:Lorg/bytedeco/javacpp/IntPointer;


# direct methods
.method public constructor <init>(I[B[BZI)V
    .locals 10

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lta/c;->b:I

    .line 5
    .line 6
    const/4 v3, 0x0

    .line 7
    if-eqz p2, :cond_0

    .line 8
    .line 9
    move-object v4, p2

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move-object v4, v3

    .line 12
    :goto_0
    const/4 v9, 0x0

    .line 13
    if-eqz p2, :cond_1

    .line 14
    .line 15
    array-length v0, p2

    .line 16
    goto :goto_1

    .line 17
    :cond_1
    move v0, v9

    .line 18
    :goto_1
    if-eqz p3, :cond_2

    .line 19
    .line 20
    move-object v3, p3

    .line 21
    :cond_2
    if-eqz p3, :cond_3

    .line 22
    .line 23
    array-length v1, p3

    .line 24
    goto :goto_2

    .line 25
    :cond_3
    move v1, v9

    .line 26
    :goto_2
    new-instance v5, Lcom/apple/android/music/playback/foothill/FootHillContextProviderImpl;

    .line 27
    .line 28
    invoke-direct {v5}, Lcom/apple/android/music/playback/foothill/FootHillContextProviderImpl;-><init>()V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v5}, Lcom/apple/android/music/playback/foothill/FootHillContextProviderImpl;->contextIdentitifer()I

    .line 32
    .line 33
    .line 34
    move-result v8

    .line 35
    const/4 v6, 0x1

    .line 36
    move-object v2, v4

    .line 37
    move v4, v1

    .line 38
    move-object v1, v2

    .line 39
    move v7, p4

    .line 40
    move v5, p5

    .line 41
    move v2, v0

    .line 42
    move v0, p1

    .line 43
    invoke-static/range {v0 .. v8}, Lcom/apple/android/music/renderer/javanative/SVDecryptorFactory;->create(I[BI[BIIZZI)Lcom/apple/android/music/renderer/javanative/SVDecryptor$SVDecryptorPtr;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    iput-object v0, p0, Lta/c;->c:Lcom/apple/android/music/renderer/javanative/SVDecryptor$SVDecryptorPtr;

    .line 48
    .line 49
    new-instance v0, Lorg/bytedeco/javacpp/IntPointer;

    .line 50
    .line 51
    const-wide/16 v1, 0x1

    .line 52
    .line 53
    invoke-direct {v0, v1, v2}, Lorg/bytedeco/javacpp/IntPointer;-><init>(J)V

    .line 54
    .line 55
    .line 56
    iput-object v0, p0, Lta/c;->d:Lorg/bytedeco/javacpp/IntPointer;

    .line 57
    .line 58
    invoke-virtual {v0, v9}, Lorg/bytedeco/javacpp/IntPointer;->put(I)Lorg/bytedeco/javacpp/IntPointer;

    .line 59
    .line 60
    .line 61
    iput v5, p0, Lta/c;->a:I

    .line 62
    .line 63
    return-void
.end method


# virtual methods
.method public final decryptSample(Ljava/nio/ByteBuffer;)I
    .locals 3

    .line 1
    iget-object v0, p0, Lta/c;->c:Lcom/apple/android/music/renderer/javanative/SVDecryptor$SVDecryptorPtr;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {p1}, Ljava/nio/Buffer;->position()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-lez v0, :cond_1

    .line 10
    .line 11
    invoke-virtual {p1}, Ljava/nio/Buffer;->position()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-virtual {p1, v1}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 17
    .line 18
    .line 19
    iget-object v2, p0, Lta/c;->c:Lcom/apple/android/music/renderer/javanative/SVDecryptor$SVDecryptorPtr;

    .line 20
    .line 21
    invoke-virtual {v2}, Lcom/apple/android/music/renderer/javanative/SVDecryptor$SVDecryptorPtr;->get()Lcom/apple/android/music/renderer/javanative/SVDecryptor$SVDecryptorNative;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    iget-object p0, p0, Lta/c;->d:Lorg/bytedeco/javacpp/IntPointer;

    .line 26
    .line 27
    invoke-virtual {v2, p1, v0, p0}, Lcom/apple/android/music/renderer/javanative/SVDecryptor$SVDecryptorNative;->decryptSample(Ljava/nio/ByteBuffer;ILorg/bytedeco/javacpp/IntPointer;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/IntPointer;->get()I

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    if-gt v2, v0, :cond_0

    .line 35
    .line 36
    if-lez v2, :cond_0

    .line 37
    .line 38
    invoke-virtual {p1, v2}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    invoke-virtual {p1, v0}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 43
    .line 44
    .line 45
    :goto_0
    invoke-virtual {p0, v1}, Lorg/bytedeco/javacpp/IntPointer;->put(I)Lorg/bytedeco/javacpp/IntPointer;

    .line 46
    .line 47
    .line 48
    return v1

    .line 49
    :cond_1
    const/4 p0, -0x1

    .line 50
    return p0
.end method

.method public final protectionType()I
    .locals 0

    .line 1
    iget p0, p0, Lta/c;->b:I

    .line 2
    .line 3
    return p0
.end method

.method public final release()V
    .locals 1

    .line 1
    iget-object v0, p0, Lta/c;->c:Lcom/apple/android/music/renderer/javanative/SVDecryptor$SVDecryptorPtr;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lta/c;->c:Lcom/apple/android/music/renderer/javanative/SVDecryptor$SVDecryptorPtr;

    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public final trackType()I
    .locals 0

    .line 1
    iget p0, p0, Lta/c;->a:I

    .line 2
    .line 3
    return p0
.end method
