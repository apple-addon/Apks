.class public Lcom/google/android/exoplayer2/source/hls/HlsSampleAESKeyManager;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/android/exoplayer2/source/hls/HlsSampleAESKeyManager$HlsSampleAESKey;
    }
.end annotation


# instance fields
.field private currentKeyHashCode:I

.field private sampleAESKeys:Ljava/util/LinkedList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/LinkedList<",
            "Lcom/google/android/exoplayer2/source/hls/HlsSampleAESKeyManager$HlsSampleAESKey;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/google/android/exoplayer2/source/hls/HlsSampleAESKeyManager;->currentKeyHashCode:I

    .line 6
    .line 7
    new-instance v0, Ljava/util/LinkedList;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/util/LinkedList;-><init>()V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Lcom/google/android/exoplayer2/source/hls/HlsSampleAESKeyManager;->sampleAESKeys:Ljava/util/LinkedList;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public addSampleKey(I[BIZ)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/exoplayer2/source/hls/HlsSampleAESKeyManager;->sampleAESKeys:Ljava/util/LinkedList;

    .line 2
    .line 3
    new-instance v1, Lcom/google/android/exoplayer2/source/hls/HlsSampleAESKeyManager$HlsSampleAESKey;

    .line 4
    .line 5
    invoke-direct {v1, p1, p2, p3, p4}, Lcom/google/android/exoplayer2/source/hls/HlsSampleAESKeyManager$HlsSampleAESKey;-><init>(I[BIZ)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    if-nez p2, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-virtual {p2}, Ljava/lang/Object;->hashCode()I

    .line 15
    .line 16
    .line 17
    :goto_0
    iget-object p0, p0, Lcom/google/android/exoplayer2/source/hls/HlsSampleAESKeyManager;->sampleAESKeys:Ljava/util/LinkedList;

    .line 18
    .line 19
    invoke-virtual {p0}, Ljava/util/LinkedList;->size()I

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public clear()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/exoplayer2/source/hls/HlsSampleAESKeyManager;->sampleAESKeys:Ljava/util/LinkedList;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/util/LinkedList;->clear()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public getSampleKey(I)Lcom/google/android/exoplayer2/source/hls/HlsSampleAESKeyManager$HlsSampleAESKey;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/google/android/exoplayer2/source/hls/HlsSampleAESKeyManager;->sampleAESKeys:Ljava/util/LinkedList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/google/android/exoplayer2/source/hls/HlsSampleAESKeyManager$HlsSampleAESKey;

    .line 18
    .line 19
    iget v2, v1, Lcom/google/android/exoplayer2/source/hls/HlsSampleAESKeyManager$HlsSampleAESKey;->sourceId:I

    .line 20
    .line 21
    if-ne v2, p1, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_1
    const/4 v1, 0x0

    .line 25
    :goto_0
    iget-object p1, v1, Lcom/google/android/exoplayer2/source/hls/HlsSampleAESKeyManager$HlsSampleAESKey;->aesSampleKey:[B

    .line 26
    .line 27
    if-eqz p1, :cond_3

    .line 28
    .line 29
    iget v0, p0, Lcom/google/android/exoplayer2/source/hls/HlsSampleAESKeyManager;->currentKeyHashCode:I

    .line 30
    .line 31
    if-eqz v0, :cond_2

    .line 32
    .line 33
    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    if-eq v0, p1, :cond_3

    .line 38
    .line 39
    :cond_2
    iget-object p1, v1, Lcom/google/android/exoplayer2/source/hls/HlsSampleAESKeyManager$HlsSampleAESKey;->aesSampleKey:[B

    .line 40
    .line 41
    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    .line 42
    .line 43
    .line 44
    iget-object p1, v1, Lcom/google/android/exoplayer2/source/hls/HlsSampleAESKeyManager$HlsSampleAESKey;->aesSampleKey:[B

    .line 45
    .line 46
    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    iput p1, p0, Lcom/google/android/exoplayer2/source/hls/HlsSampleAESKeyManager;->currentKeyHashCode:I

    .line 51
    .line 52
    :cond_3
    return-object v1
.end method

.method public isEmpty()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/exoplayer2/source/hls/HlsSampleAESKeyManager;->sampleAESKeys:Ljava/util/LinkedList;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public peekLastSampleKey()Lcom/google/android/exoplayer2/source/hls/HlsSampleAESKeyManager$HlsSampleAESKey;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/exoplayer2/source/hls/HlsSampleAESKeyManager;->sampleAESKeys:Ljava/util/LinkedList;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/util/LinkedList;->peekLast()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/google/android/exoplayer2/source/hls/HlsSampleAESKeyManager$HlsSampleAESKey;

    .line 8
    .line 9
    return-object p0
.end method

.method public removeSampleKey(I)V
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/google/android/exoplayer2/source/hls/HlsSampleAESKeyManager;->sampleAESKeys:Ljava/util/LinkedList;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/util/AbstractCollection;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Lcom/google/android/exoplayer2/source/hls/HlsSampleAESKeyManager$HlsSampleAESKey;

    .line 18
    .line 19
    iget v1, v0, Lcom/google/android/exoplayer2/source/hls/HlsSampleAESKeyManager$HlsSampleAESKey;->sourceId:I

    .line 20
    .line 21
    if-ne v1, p1, :cond_0

    .line 22
    .line 23
    iget-object p1, v0, Lcom/google/android/exoplayer2/source/hls/HlsSampleAESKeyManager$HlsSampleAESKey;->aesSampleKey:[B

    .line 24
    .line 25
    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    .line 26
    .line 27
    .line 28
    invoke-interface {p0}, Ljava/util/Iterator;->remove()V

    .line 29
    .line 30
    .line 31
    :cond_1
    return-void
.end method
