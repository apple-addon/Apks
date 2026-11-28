.class public final Lta/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/google/android/exoplayer2/appleextersion/DecryptoProxyWrapper;


# instance fields
.field public final a:I

.field public b:Lta/c;


# direct methods
.method public constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lta/b;->a:I

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final createDecryptoProxy(Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;)V
    .locals 8

    .line 1
    iget v1, p1, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->protectionType:I

    .line 2
    .line 3
    iget v7, p0, Lta/b;->a:I

    .line 4
    .line 5
    const/4 v3, 0x3

    .line 6
    if-ne v1, v3, :cond_0

    .line 7
    .line 8
    iget-object v4, p1, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->data1:[B

    .line 9
    .line 10
    iget-object v5, p1, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->data2:[B

    .line 11
    .line 12
    new-instance v2, Lta/c;

    .line 13
    .line 14
    const/4 v6, 0x0

    .line 15
    invoke-direct/range {v2 .. v7}, Lta/c;-><init>(I[B[BZI)V

    .line 16
    .line 17
    .line 18
    iput-object v2, p0, Lta/b;->b:Lta/c;

    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    const/4 v5, 0x0

    .line 22
    const/4 v3, 0x2

    .line 23
    if-ne v1, v3, :cond_1

    .line 24
    .line 25
    new-instance v2, Lta/c;

    .line 26
    .line 27
    iget-object v4, p1, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->data1:[B

    .line 28
    .line 29
    const/4 v6, 0x0

    .line 30
    invoke-direct/range {v2 .. v7}, Lta/c;-><init>(I[B[BZI)V

    .line 31
    .line 32
    .line 33
    iput-object v2, p0, Lta/b;->b:Lta/c;

    .line 34
    .line 35
    return-void

    .line 36
    :cond_1
    const/4 v3, 0x6

    .line 37
    if-ne v1, v3, :cond_2

    .line 38
    .line 39
    new-instance v2, Lta/c;

    .line 40
    .line 41
    iget-object v4, p1, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->data1:[B

    .line 42
    .line 43
    const/4 v6, 0x0

    .line 44
    invoke-direct/range {v2 .. v7}, Lta/c;-><init>(I[B[BZI)V

    .line 45
    .line 46
    .line 47
    iput-object v2, p0, Lta/b;->b:Lta/c;

    .line 48
    .line 49
    return-void

    .line 50
    :cond_2
    const/4 v0, 0x5

    .line 51
    if-eq v1, v0, :cond_4

    .line 52
    .line 53
    const/4 v0, 0x7

    .line 54
    if-ne v1, v0, :cond_3

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_3
    return-void

    .line 58
    :cond_4
    :goto_0
    iget-object v2, p1, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->data1:[B

    .line 59
    .line 60
    new-instance v0, Lta/c;

    .line 61
    .line 62
    iget-boolean v4, p1, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->persistentKey:Z

    .line 63
    .line 64
    const/4 v3, 0x0

    .line 65
    move v5, v7

    .line 66
    invoke-direct/range {v0 .. v5}, Lta/c;-><init>(I[B[BZI)V

    .line 67
    .line 68
    .line 69
    iput-object v0, p0, Lta/b;->b:Lta/c;

    .line 70
    .line 71
    return-void
.end method

.method public final decryptSample(Ljava/nio/ByteBuffer;)I
    .locals 1

    .line 1
    iget-object v0, p0, Lta/b;->b:Lta/c;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/google/android/exoplayer2/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lta/b;->b:Lta/c;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lta/c;->decryptSample(Ljava/nio/ByteBuffer;)I

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    return p0
.end method

.method public final destroyDecryptoProxy()V
    .locals 1

    .line 1
    iget-object v0, p0, Lta/b;->b:Lta/c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lta/c;->release()V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lta/b;->b:Lta/c;

    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public final isDecryptoProxyValid()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lta/b;->b:Lta/c;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x1

    .line 6
    return p0

    .line 7
    :cond_0
    const/4 p0, 0x0

    .line 8
    return p0
.end method
