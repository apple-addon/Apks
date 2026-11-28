.class public final Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public data1:[B

.field public data2:[B

.field public persistentKey:Z

.field public protectionType:I


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->reset()V

    return-void
.end method

.method public constructor <init>(Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;)V
    .locals 2

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iget-object v0, p1, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->data1:[B

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, [B->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [B

    goto :goto_0

    :cond_0
    move-object v0, v1

    :goto_0
    iput-object v0, p0, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->data1:[B

    .line 5
    iget-object v0, p1, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->data2:[B

    if-eqz v0, :cond_1

    invoke-virtual {v0}, [B->clone()Ljava/lang/Object;

    move-result-object v0

    move-object v1, v0

    check-cast v1, [B

    :cond_1
    iput-object v1, p0, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->data2:[B

    .line 6
    iget v0, p1, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->protectionType:I

    iput v0, p0, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->protectionType:I

    .line 7
    iget-boolean p1, p1, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->persistentKey:Z

    iput-boolean p1, p0, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->persistentKey:Z

    return-void
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;

    .line 12
    .line 13
    iget-object v1, p0, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->data1:[B

    .line 14
    .line 15
    iget-object v3, p1, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->data1:[B

    .line 16
    .line 17
    invoke-static {v1, v3}, Ljava/util/Arrays;->equals([B[B)Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_2

    .line 22
    .line 23
    iget-object v1, p0, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->data2:[B

    .line 24
    .line 25
    iget-object v3, p1, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->data2:[B

    .line 26
    .line 27
    invoke-static {v1, v3}, Ljava/util/Arrays;->equals([B[B)Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-eqz v1, :cond_2

    .line 32
    .line 33
    iget v1, p0, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->protectionType:I

    .line 34
    .line 35
    iget v3, p1, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->protectionType:I

    .line 36
    .line 37
    if-ne v1, v3, :cond_2

    .line 38
    .line 39
    iget-boolean p0, p0, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->persistentKey:Z

    .line 40
    .line 41
    iget-boolean p1, p1, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->persistentKey:Z

    .line 42
    .line 43
    if-ne p0, p1, :cond_2

    .line 44
    .line 45
    return v0

    .line 46
    :cond_2
    return v2
.end method

.method public hasValidKeys()Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->data1:[B

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    array-length v0, v0

    .line 8
    if-lez v0, :cond_0

    .line 9
    .line 10
    move v0, v2

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    move v0, v1

    .line 13
    :goto_0
    iget-object p0, p0, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->data2:[B

    .line 14
    .line 15
    if-eqz p0, :cond_1

    .line 16
    .line 17
    array-length p0, p0

    .line 18
    if-lez p0, :cond_1

    .line 19
    .line 20
    move p0, v2

    .line 21
    goto :goto_1

    .line 22
    :cond_1
    move p0, v1

    .line 23
    :goto_1
    if-nez v0, :cond_3

    .line 24
    .line 25
    if-eqz p0, :cond_2

    .line 26
    .line 27
    goto :goto_2

    .line 28
    :cond_2
    return v1

    .line 29
    :cond_3
    :goto_2
    return v2
.end method

.method public hashCode()I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->data1:[B

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/Arrays;->hashCode([B)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    mul-int/lit8 v0, v0, 0x1f

    .line 8
    .line 9
    iget-object v1, p0, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->data2:[B

    .line 10
    .line 11
    invoke-static {v1}, Ljava/util/Arrays;->hashCode([B)I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    add-int/2addr v1, v0

    .line 16
    mul-int/lit8 v1, v1, 0x1f

    .line 17
    .line 18
    iget v0, p0, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->protectionType:I

    .line 19
    .line 20
    add-int/2addr v1, v0

    .line 21
    mul-int/lit8 v1, v1, 0x1f

    .line 22
    .line 23
    iget-boolean p0, p0, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->persistentKey:Z

    .line 24
    .line 25
    xor-int/lit8 p0, p0, 0x1

    .line 26
    .line 27
    add-int/2addr v1, p0

    .line 28
    return v1
.end method

.method public reset()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->data1:[B

    .line 3
    .line 4
    iput-object v0, p0, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->data2:[B

    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    iput v0, p0, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->protectionType:I

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-boolean v0, p0, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->persistentKey:Z

    .line 11
    .line 12
    return-void
.end method
