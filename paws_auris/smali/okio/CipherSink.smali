.class public final Lokio/CipherSink;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lokio/Sink;


# instance fields
.field public final A:Ljavax/crypto/Cipher;

.field public final B:Lokio/BufferedSink;

.field public final X:I

.field public x:Z


# direct methods
.method public constructor <init>(Lokio/BufferedSink;Ljavax/crypto/Cipher;)V
    .locals 1

    .line 1
    const-string v0, "sink"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "cipher"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lokio/CipherSink;->B:Lokio/BufferedSink;

    .line 15
    .line 16
    iput-object p2, p0, Lokio/CipherSink;->A:Ljavax/crypto/Cipher;

    .line 17
    .line 18
    invoke-virtual {p2}, Ljavax/crypto/Cipher;->getBlockSize()I

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    iput p1, p0, Lokio/CipherSink;->X:I

    .line 23
    .line 24
    if-lez p1, :cond_0

    .line 25
    .line 26
    return-void

    .line 27
    :cond_0
    new-instance p1, Ljava/lang/StringBuilder;

    .line 28
    .line 29
    const-string v0, "Block cipher required "

    .line 30
    .line 31
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 42
    .line 43
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    throw p2
.end method


# virtual methods
.method public close()V
    .locals 9

    .line 1
    iget-boolean v0, p0, Lokio/CipherSink;->x:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto :goto_3

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lokio/CipherSink;->x:Z

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iget-object v1, p0, Lokio/CipherSink;->A:Ljavax/crypto/Cipher;

    .line 11
    .line 12
    invoke-virtual {v1, v0}, Ljavax/crypto/Cipher;->getOutputSize(I)I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    iget-object v2, p0, Lokio/CipherSink;->B:Lokio/BufferedSink;

    .line 17
    .line 18
    const/4 v3, 0x0

    .line 19
    if-nez v0, :cond_1

    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_1
    const/16 v4, 0x2000

    .line 23
    .line 24
    if-le v0, v4, :cond_2

    .line 25
    .line 26
    :try_start_0
    invoke-virtual {v1}, Ljavax/crypto/Cipher;->doFinal()[B

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-interface {v2, v0}, Lokio/BufferedSink;->write([B)Lokio/BufferedSink;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 31
    .line 32
    .line 33
    goto :goto_1

    .line 34
    :catchall_0
    move-exception v0

    .line 35
    move-object v3, v0

    .line 36
    goto :goto_1

    .line 37
    :cond_2
    invoke-interface {v2}, Lokio/BufferedSink;->getBuffer()Lokio/Buffer;

    .line 38
    .line 39
    .line 40
    move-result-object v4

    .line 41
    invoke-virtual {v4, v0}, Lokio/Buffer;->writableSegment$okio(I)Lokio/Segment;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    :try_start_1
    iget-object v5, v0, Lokio/Segment;->data:[B

    .line 46
    .line 47
    iget v6, v0, Lokio/Segment;->limit:I

    .line 48
    .line 49
    invoke-virtual {v1, v5, v6}, Ljavax/crypto/Cipher;->doFinal([BI)I

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    iget v5, v0, Lokio/Segment;->limit:I

    .line 54
    .line 55
    add-int/2addr v5, v1

    .line 56
    iput v5, v0, Lokio/Segment;->limit:I

    .line 57
    .line 58
    invoke-virtual {v4}, Lokio/Buffer;->size()J

    .line 59
    .line 60
    .line 61
    move-result-wide v5

    .line 62
    int-to-long v7, v1

    .line 63
    add-long/2addr v5, v7

    .line 64
    invoke-virtual {v4, v5, v6}, Lokio/Buffer;->setSize$okio(J)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 65
    .line 66
    .line 67
    goto :goto_0

    .line 68
    :catchall_1
    move-exception v1

    .line 69
    move-object v3, v1

    .line 70
    :goto_0
    iget v1, v0, Lokio/Segment;->pos:I

    .line 71
    .line 72
    iget v5, v0, Lokio/Segment;->limit:I

    .line 73
    .line 74
    if-ne v1, v5, :cond_3

    .line 75
    .line 76
    invoke-virtual {v0}, Lokio/Segment;->pop()Lokio/Segment;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    iput-object v1, v4, Lokio/Buffer;->head:Lokio/Segment;

    .line 81
    .line 82
    invoke-static {v0}, Lokio/SegmentPool;->recycle(Lokio/Segment;)V

    .line 83
    .line 84
    .line 85
    :cond_3
    :goto_1
    :try_start_2
    invoke-interface {v2}, Lokio/Sink;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 86
    .line 87
    .line 88
    goto :goto_2

    .line 89
    :catchall_2
    move-exception v0

    .line 90
    if-nez v3, :cond_4

    .line 91
    .line 92
    move-object v3, v0

    .line 93
    :cond_4
    :goto_2
    if-nez v3, :cond_5

    .line 94
    .line 95
    :goto_3
    return-void

    .line 96
    :cond_5
    throw v3
.end method

.method public flush()V
    .locals 1

    .line 1
    iget-object v0, p0, Lokio/CipherSink;->B:Lokio/BufferedSink;

    .line 2
    .line 3
    invoke-interface {v0}, Lokio/BufferedSink;->flush()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final getCipher()Ljavax/crypto/Cipher;
    .locals 1

    .line 1
    iget-object v0, p0, Lokio/CipherSink;->A:Ljavax/crypto/Cipher;

    .line 2
    .line 3
    return-object v0
.end method

.method public timeout()Lokio/Timeout;
    .locals 1

    .line 1
    iget-object v0, p0, Lokio/CipherSink;->B:Lokio/BufferedSink;

    .line 2
    .line 3
    invoke-interface {v0}, Lokio/Sink;->timeout()Lokio/Timeout;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public write(Lokio/Buffer;J)V
    .locals 10

    .line 1
    const-string v0, "source"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lokio/Buffer;->size()J

    .line 7
    .line 8
    .line 9
    move-result-wide v1

    .line 10
    const-wide/16 v3, 0x0

    .line 11
    .line 12
    move-wide v5, p2

    .line 13
    invoke-static/range {v1 .. v6}, Lokio/-SegmentedByteString;->checkOffsetAndCount(JJJ)V

    .line 14
    .line 15
    .line 16
    iget-boolean p2, p0, Lokio/CipherSink;->x:Z

    .line 17
    .line 18
    if-nez p2, :cond_5

    .line 19
    .line 20
    move-wide p2, v5

    .line 21
    :goto_0
    const-wide/16 v0, 0x0

    .line 22
    .line 23
    cmp-long v2, p2, v0

    .line 24
    .line 25
    if-lez v2, :cond_4

    .line 26
    .line 27
    iget-object v0, p1, Lokio/Buffer;->head:Lokio/Segment;

    .line 28
    .line 29
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    iget v1, v0, Lokio/Segment;->limit:I

    .line 33
    .line 34
    iget v2, v0, Lokio/Segment;->pos:I

    .line 35
    .line 36
    sub-int/2addr v1, v2

    .line 37
    int-to-long v1, v1

    .line 38
    invoke-static {p2, p3, v1, v2}, Ljava/lang/Math;->min(JJ)J

    .line 39
    .line 40
    .line 41
    move-result-wide v1

    .line 42
    long-to-int v2, v1

    .line 43
    iget-object v1, p0, Lokio/CipherSink;->B:Lokio/BufferedSink;

    .line 44
    .line 45
    invoke-interface {v1}, Lokio/BufferedSink;->getBuffer()Lokio/Buffer;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    iget-object v4, p0, Lokio/CipherSink;->A:Ljavax/crypto/Cipher;

    .line 50
    .line 51
    invoke-virtual {v4, v2}, Ljavax/crypto/Cipher;->getOutputSize(I)I

    .line 52
    .line 53
    .line 54
    move-result v5

    .line 55
    move v7, v2

    .line 56
    :goto_1
    const/16 v2, 0x2000

    .line 57
    .line 58
    if-le v5, v2, :cond_1

    .line 59
    .line 60
    iget v2, p0, Lokio/CipherSink;->X:I

    .line 61
    .line 62
    if-gt v7, v2, :cond_0

    .line 63
    .line 64
    invoke-virtual {p1, p2, p3}, Lokio/Buffer;->readByteArray(J)[B

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-virtual {v4, v0}, Ljavax/crypto/Cipher;->update([B)[B

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    invoke-interface {v1, v0}, Lokio/BufferedSink;->write([B)Lokio/BufferedSink;

    .line 73
    .line 74
    .line 75
    long-to-int v7, p2

    .line 76
    goto :goto_2

    .line 77
    :cond_0
    sub-int/2addr v7, v2

    .line 78
    invoke-virtual {v4, v7}, Ljavax/crypto/Cipher;->getOutputSize(I)I

    .line 79
    .line 80
    .line 81
    move-result v5

    .line 82
    goto :goto_1

    .line 83
    :cond_1
    invoke-virtual {v3, v5}, Lokio/Buffer;->writableSegment$okio(I)Lokio/Segment;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    iget-object v5, v0, Lokio/Segment;->data:[B

    .line 88
    .line 89
    iget v6, v0, Lokio/Segment;->pos:I

    .line 90
    .line 91
    iget-object v8, v2, Lokio/Segment;->data:[B

    .line 92
    .line 93
    iget v9, v2, Lokio/Segment;->limit:I

    .line 94
    .line 95
    invoke-virtual/range {v4 .. v9}, Ljavax/crypto/Cipher;->update([BII[BI)I

    .line 96
    .line 97
    .line 98
    move-result v4

    .line 99
    iget v5, v2, Lokio/Segment;->limit:I

    .line 100
    .line 101
    add-int/2addr v5, v4

    .line 102
    iput v5, v2, Lokio/Segment;->limit:I

    .line 103
    .line 104
    invoke-virtual {v3}, Lokio/Buffer;->size()J

    .line 105
    .line 106
    .line 107
    move-result-wide v5

    .line 108
    int-to-long v8, v4

    .line 109
    add-long/2addr v5, v8

    .line 110
    invoke-virtual {v3, v5, v6}, Lokio/Buffer;->setSize$okio(J)V

    .line 111
    .line 112
    .line 113
    iget v4, v2, Lokio/Segment;->pos:I

    .line 114
    .line 115
    iget v5, v2, Lokio/Segment;->limit:I

    .line 116
    .line 117
    if-ne v4, v5, :cond_2

    .line 118
    .line 119
    invoke-virtual {v2}, Lokio/Segment;->pop()Lokio/Segment;

    .line 120
    .line 121
    .line 122
    move-result-object v4

    .line 123
    iput-object v4, v3, Lokio/Buffer;->head:Lokio/Segment;

    .line 124
    .line 125
    invoke-static {v2}, Lokio/SegmentPool;->recycle(Lokio/Segment;)V

    .line 126
    .line 127
    .line 128
    :cond_2
    invoke-interface {v1}, Lokio/BufferedSink;->emitCompleteSegments()Lokio/BufferedSink;

    .line 129
    .line 130
    .line 131
    invoke-virtual {p1}, Lokio/Buffer;->size()J

    .line 132
    .line 133
    .line 134
    move-result-wide v1

    .line 135
    int-to-long v3, v7

    .line 136
    sub-long/2addr v1, v3

    .line 137
    invoke-virtual {p1, v1, v2}, Lokio/Buffer;->setSize$okio(J)V

    .line 138
    .line 139
    .line 140
    iget v1, v0, Lokio/Segment;->pos:I

    .line 141
    .line 142
    add-int/2addr v1, v7

    .line 143
    iput v1, v0, Lokio/Segment;->pos:I

    .line 144
    .line 145
    iget v2, v0, Lokio/Segment;->limit:I

    .line 146
    .line 147
    if-ne v1, v2, :cond_3

    .line 148
    .line 149
    invoke-virtual {v0}, Lokio/Segment;->pop()Lokio/Segment;

    .line 150
    .line 151
    .line 152
    move-result-object v1

    .line 153
    iput-object v1, p1, Lokio/Buffer;->head:Lokio/Segment;

    .line 154
    .line 155
    invoke-static {v0}, Lokio/SegmentPool;->recycle(Lokio/Segment;)V

    .line 156
    .line 157
    .line 158
    :cond_3
    :goto_2
    int-to-long v0, v7

    .line 159
    sub-long/2addr p2, v0

    .line 160
    goto/16 :goto_0

    .line 161
    .line 162
    :cond_4
    return-void

    .line 163
    :cond_5
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 164
    .line 165
    const-string p2, "closed"

    .line 166
    .line 167
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 168
    .line 169
    .line 170
    throw p1
.end method
