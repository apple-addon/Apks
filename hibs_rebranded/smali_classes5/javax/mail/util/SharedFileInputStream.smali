.class public Ljavax/mail/util/SharedFileInputStream;
.super Ljava/io/BufferedInputStream;
.source "SourceFile"

# interfaces
.implements Ljavax/mail/internet/SharedInputStream;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ljavax/mail/util/SharedFileInputStream$SharedFile;
    }
.end annotation


# static fields
.field private static defaultBufferSize:I = 0x800


# instance fields
.field protected bufpos:J

.field protected bufsize:I

.field protected datalen:J

.field protected in:Ljava/io/RandomAccessFile;

.field private master:Z

.field private sf:Ljavax/mail/util/SharedFileInputStream$SharedFile;

.field protected start:J


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>(Ljava/io/File;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget v0, Ljavax/mail/util/SharedFileInputStream;->defaultBufferSize:I

    invoke-direct {p0, p1, v0}, Ljavax/mail/util/SharedFileInputStream;-><init>(Ljava/io/File;I)V

    return-void
.end method

.method public constructor <init>(Ljava/io/File;I)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    const/4 v0, 0x0

    .line 3
    invoke-direct {p0, v0}, Ljava/io/BufferedInputStream;-><init>(Ljava/io/InputStream;)V

    const-wide/16 v0, 0x0

    .line 4
    iput-wide v0, p0, Ljavax/mail/util/SharedFileInputStream;->start:J

    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Ljavax/mail/util/SharedFileInputStream;->master:Z

    if-lez p2, :cond_0

    .line 6
    new-instance v0, Ljavax/mail/util/SharedFileInputStream$SharedFile;

    invoke-direct {v0, p1}, Ljavax/mail/util/SharedFileInputStream$SharedFile;-><init>(Ljava/io/File;)V

    invoke-direct {p0, v0, p2}, Ljavax/mail/util/SharedFileInputStream;->init(Ljavax/mail/util/SharedFileInputStream$SharedFile;I)V

    return-void

    .line 7
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Buffer size <= 0"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 2
    sget v0, Ljavax/mail/util/SharedFileInputStream;->defaultBufferSize:I

    invoke-direct {p0, p1, v0}, Ljavax/mail/util/SharedFileInputStream;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;I)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    const/4 v0, 0x0

    .line 8
    invoke-direct {p0, v0}, Ljava/io/BufferedInputStream;-><init>(Ljava/io/InputStream;)V

    const-wide/16 v0, 0x0

    .line 9
    iput-wide v0, p0, Ljavax/mail/util/SharedFileInputStream;->start:J

    const/4 v0, 0x1

    .line 10
    iput-boolean v0, p0, Ljavax/mail/util/SharedFileInputStream;->master:Z

    if-lez p2, :cond_0

    .line 11
    new-instance v0, Ljavax/mail/util/SharedFileInputStream$SharedFile;

    invoke-direct {v0, p1}, Ljavax/mail/util/SharedFileInputStream$SharedFile;-><init>(Ljava/lang/String;)V

    invoke-direct {p0, v0, p2}, Ljavax/mail/util/SharedFileInputStream;->init(Ljavax/mail/util/SharedFileInputStream$SharedFile;I)V

    return-void

    .line 12
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Buffer size <= 0"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method private constructor <init>(Ljavax/mail/util/SharedFileInputStream$SharedFile;JJI)V
    .locals 2

    const/4 v0, 0x0

    .line 13
    invoke-direct {p0, v0}, Ljava/io/BufferedInputStream;-><init>(Ljava/io/InputStream;)V

    const-wide/16 v0, 0x0

    .line 14
    iput-wide v0, p0, Ljavax/mail/util/SharedFileInputStream;->start:J

    const/4 v0, 0x0

    .line 15
    iput-boolean v0, p0, Ljavax/mail/util/SharedFileInputStream;->master:Z

    .line 16
    iput-object p1, p0, Ljavax/mail/util/SharedFileInputStream;->sf:Ljavax/mail/util/SharedFileInputStream$SharedFile;

    .line 17
    invoke-virtual {p1}, Ljavax/mail/util/SharedFileInputStream$SharedFile;->open()Ljava/io/RandomAccessFile;

    move-result-object p1

    iput-object p1, p0, Ljavax/mail/util/SharedFileInputStream;->in:Ljava/io/RandomAccessFile;

    .line 18
    iput-wide p2, p0, Ljavax/mail/util/SharedFileInputStream;->start:J

    .line 19
    iput-wide p2, p0, Ljavax/mail/util/SharedFileInputStream;->bufpos:J

    .line 20
    iput-wide p4, p0, Ljavax/mail/util/SharedFileInputStream;->datalen:J

    .line 21
    iput p6, p0, Ljavax/mail/util/SharedFileInputStream;->bufsize:I

    .line 22
    new-array p1, p6, [B

    iput-object p1, p0, Ljava/io/BufferedInputStream;->buf:[B

    return-void
.end method

.method private ensureOpen()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ljavax/mail/util/SharedFileInputStream;->in:Ljava/io/RandomAccessFile;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance v0, Ljava/io/IOException;

    .line 7
    .line 8
    const-string v1, "Stream closed"

    .line 9
    .line 10
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw v0
.end method

.method private fill()V
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget v0, p0, Ljava/io/BufferedInputStream;->markpos:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-gez v0, :cond_0

    .line 5
    .line 6
    iput v1, p0, Ljava/io/BufferedInputStream;->pos:I

    .line 7
    .line 8
    iget-wide v0, p0, Ljavax/mail/util/SharedFileInputStream;->bufpos:J

    .line 9
    .line 10
    iget v2, p0, Ljava/io/BufferedInputStream;->count:I

    .line 11
    .line 12
    int-to-long v2, v2

    .line 13
    add-long/2addr v0, v2

    .line 14
    iput-wide v0, p0, Ljavax/mail/util/SharedFileInputStream;->bufpos:J

    .line 15
    .line 16
    goto :goto_1

    .line 17
    :cond_0
    iget v0, p0, Ljava/io/BufferedInputStream;->pos:I

    .line 18
    .line 19
    iget-object v2, p0, Ljava/io/BufferedInputStream;->buf:[B

    .line 20
    .line 21
    array-length v2, v2

    .line 22
    if-lt v0, v2, :cond_4

    .line 23
    .line 24
    iget v0, p0, Ljava/io/BufferedInputStream;->markpos:I

    .line 25
    .line 26
    if-lez v0, :cond_1

    .line 27
    .line 28
    iget v2, p0, Ljava/io/BufferedInputStream;->pos:I

    .line 29
    .line 30
    sub-int/2addr v2, v0

    .line 31
    iget-object v0, p0, Ljava/io/BufferedInputStream;->buf:[B

    .line 32
    .line 33
    iget v3, p0, Ljava/io/BufferedInputStream;->markpos:I

    .line 34
    .line 35
    iget-object v4, p0, Ljava/io/BufferedInputStream;->buf:[B

    .line 36
    .line 37
    invoke-static {v0, v3, v4, v1, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 38
    .line 39
    .line 40
    iput v2, p0, Ljava/io/BufferedInputStream;->pos:I

    .line 41
    .line 42
    iget-wide v2, p0, Ljavax/mail/util/SharedFileInputStream;->bufpos:J

    .line 43
    .line 44
    iget v0, p0, Ljava/io/BufferedInputStream;->markpos:I

    .line 45
    .line 46
    int-to-long v4, v0

    .line 47
    add-long/2addr v2, v4

    .line 48
    iput-wide v2, p0, Ljavax/mail/util/SharedFileInputStream;->bufpos:J

    .line 49
    .line 50
    iput v1, p0, Ljava/io/BufferedInputStream;->markpos:I

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_1
    iget-object v0, p0, Ljava/io/BufferedInputStream;->buf:[B

    .line 54
    .line 55
    array-length v0, v0

    .line 56
    iget v2, p0, Ljava/io/BufferedInputStream;->marklimit:I

    .line 57
    .line 58
    if-lt v0, v2, :cond_2

    .line 59
    .line 60
    const/4 v0, -0x1

    .line 61
    iput v0, p0, Ljava/io/BufferedInputStream;->markpos:I

    .line 62
    .line 63
    iput v1, p0, Ljava/io/BufferedInputStream;->pos:I

    .line 64
    .line 65
    iget-wide v0, p0, Ljavax/mail/util/SharedFileInputStream;->bufpos:J

    .line 66
    .line 67
    iget v2, p0, Ljava/io/BufferedInputStream;->count:I

    .line 68
    .line 69
    int-to-long v2, v2

    .line 70
    add-long/2addr v0, v2

    .line 71
    iput-wide v0, p0, Ljavax/mail/util/SharedFileInputStream;->bufpos:J

    .line 72
    .line 73
    goto :goto_1

    .line 74
    :cond_2
    iget v0, p0, Ljava/io/BufferedInputStream;->pos:I

    .line 75
    .line 76
    mul-int/lit8 v0, v0, 0x2

    .line 77
    .line 78
    if-le v0, v2, :cond_3

    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_3
    move v2, v0

    .line 82
    :goto_0
    new-array v0, v2, [B

    .line 83
    .line 84
    iget-object v2, p0, Ljava/io/BufferedInputStream;->buf:[B

    .line 85
    .line 86
    iget v3, p0, Ljava/io/BufferedInputStream;->pos:I

    .line 87
    .line 88
    invoke-static {v2, v1, v0, v1, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 89
    .line 90
    .line 91
    iput-object v0, p0, Ljava/io/BufferedInputStream;->buf:[B

    .line 92
    .line 93
    :cond_4
    :goto_1
    iget v0, p0, Ljava/io/BufferedInputStream;->pos:I

    .line 94
    .line 95
    iput v0, p0, Ljava/io/BufferedInputStream;->count:I

    .line 96
    .line 97
    iget-object v1, p0, Ljavax/mail/util/SharedFileInputStream;->in:Ljava/io/RandomAccessFile;

    .line 98
    .line 99
    iget-wide v2, p0, Ljavax/mail/util/SharedFileInputStream;->bufpos:J

    .line 100
    .line 101
    int-to-long v4, v0

    .line 102
    add-long/2addr v2, v4

    .line 103
    invoke-virtual {v1, v2, v3}, Ljava/io/RandomAccessFile;->seek(J)V

    .line 104
    .line 105
    .line 106
    iget-object v0, p0, Ljava/io/BufferedInputStream;->buf:[B

    .line 107
    .line 108
    array-length v0, v0

    .line 109
    iget v1, p0, Ljava/io/BufferedInputStream;->pos:I

    .line 110
    .line 111
    sub-int/2addr v0, v1

    .line 112
    iget-wide v2, p0, Ljavax/mail/util/SharedFileInputStream;->bufpos:J

    .line 113
    .line 114
    iget-wide v4, p0, Ljavax/mail/util/SharedFileInputStream;->start:J

    .line 115
    .line 116
    sub-long v6, v2, v4

    .line 117
    .line 118
    int-to-long v8, v1

    .line 119
    add-long/2addr v6, v8

    .line 120
    int-to-long v8, v0

    .line 121
    add-long/2addr v6, v8

    .line 122
    iget-wide v8, p0, Ljavax/mail/util/SharedFileInputStream;->datalen:J

    .line 123
    .line 124
    cmp-long v10, v6, v8

    .line 125
    .line 126
    if-lez v10, :cond_5

    .line 127
    .line 128
    sub-long/2addr v2, v4

    .line 129
    int-to-long v0, v1

    .line 130
    add-long/2addr v2, v0

    .line 131
    sub-long/2addr v8, v2

    .line 132
    long-to-int v0, v8

    .line 133
    :cond_5
    iget-object v1, p0, Ljavax/mail/util/SharedFileInputStream;->in:Ljava/io/RandomAccessFile;

    .line 134
    .line 135
    iget-object v2, p0, Ljava/io/BufferedInputStream;->buf:[B

    .line 136
    .line 137
    iget v3, p0, Ljava/io/BufferedInputStream;->pos:I

    .line 138
    .line 139
    invoke-virtual {v1, v2, v3, v0}, Ljava/io/RandomAccessFile;->read([BII)I

    .line 140
    .line 141
    .line 142
    move-result v0

    .line 143
    if-lez v0, :cond_6

    .line 144
    .line 145
    iget v1, p0, Ljava/io/BufferedInputStream;->pos:I

    .line 146
    .line 147
    add-int/2addr v0, v1

    .line 148
    iput v0, p0, Ljava/io/BufferedInputStream;->count:I

    .line 149
    .line 150
    :cond_6
    return-void
.end method

.method private in_available()I
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-wide v0, p0, Ljavax/mail/util/SharedFileInputStream;->start:J

    .line 2
    .line 3
    iget-wide v2, p0, Ljavax/mail/util/SharedFileInputStream;->datalen:J

    .line 4
    .line 5
    add-long/2addr v0, v2

    .line 6
    iget-wide v2, p0, Ljavax/mail/util/SharedFileInputStream;->bufpos:J

    .line 7
    .line 8
    iget v4, p0, Ljava/io/BufferedInputStream;->count:I

    .line 9
    .line 10
    int-to-long v4, v4

    .line 11
    add-long/2addr v2, v4

    .line 12
    sub-long/2addr v0, v2

    .line 13
    long-to-int v1, v0

    .line 14
    return v1
.end method

.method private init(Ljavax/mail/util/SharedFileInputStream$SharedFile;I)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iput-object p1, p0, Ljavax/mail/util/SharedFileInputStream;->sf:Ljavax/mail/util/SharedFileInputStream$SharedFile;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljavax/mail/util/SharedFileInputStream$SharedFile;->open()Ljava/io/RandomAccessFile;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iput-object p1, p0, Ljavax/mail/util/SharedFileInputStream;->in:Ljava/io/RandomAccessFile;

    .line 8
    .line 9
    const-wide/16 v0, 0x0

    .line 10
    .line 11
    iput-wide v0, p0, Ljavax/mail/util/SharedFileInputStream;->start:J

    .line 12
    .line 13
    invoke-virtual {p1}, Ljava/io/RandomAccessFile;->length()J

    .line 14
    .line 15
    .line 16
    move-result-wide v0

    .line 17
    iput-wide v0, p0, Ljavax/mail/util/SharedFileInputStream;->datalen:J

    .line 18
    .line 19
    iput p2, p0, Ljavax/mail/util/SharedFileInputStream;->bufsize:I

    .line 20
    .line 21
    new-array p1, p2, [B

    .line 22
    .line 23
    iput-object p1, p0, Ljava/io/BufferedInputStream;->buf:[B

    .line 24
    .line 25
    return-void
.end method

.method private read1([BII)I
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget v0, p0, Ljava/io/BufferedInputStream;->count:I

    .line 2
    .line 3
    iget v1, p0, Ljava/io/BufferedInputStream;->pos:I

    .line 4
    .line 5
    sub-int/2addr v0, v1

    .line 6
    if-gtz v0, :cond_0

    .line 7
    .line 8
    invoke-direct {p0}, Ljavax/mail/util/SharedFileInputStream;->fill()V

    .line 9
    .line 10
    .line 11
    iget v0, p0, Ljava/io/BufferedInputStream;->count:I

    .line 12
    .line 13
    iget v1, p0, Ljava/io/BufferedInputStream;->pos:I

    .line 14
    .line 15
    sub-int/2addr v0, v1

    .line 16
    if-gtz v0, :cond_0

    .line 17
    .line 18
    const/4 p1, -0x1

    .line 19
    return p1

    .line 20
    :cond_0
    if-ge v0, p3, :cond_1

    .line 21
    .line 22
    move p3, v0

    .line 23
    :cond_1
    iget-object v0, p0, Ljava/io/BufferedInputStream;->buf:[B

    .line 24
    .line 25
    iget v1, p0, Ljava/io/BufferedInputStream;->pos:I

    .line 26
    .line 27
    invoke-static {v0, v1, p1, p2, p3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 28
    .line 29
    .line 30
    iget p1, p0, Ljava/io/BufferedInputStream;->pos:I

    .line 31
    .line 32
    add-int/2addr p1, p3

    .line 33
    iput p1, p0, Ljava/io/BufferedInputStream;->pos:I

    .line 34
    .line 35
    return p3
.end method


# virtual methods
.method public declared-synchronized available()I
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-direct {p0}, Ljavax/mail/util/SharedFileInputStream;->ensureOpen()V

    .line 3
    .line 4
    .line 5
    iget v0, p0, Ljava/io/BufferedInputStream;->count:I

    .line 6
    .line 7
    iget v1, p0, Ljava/io/BufferedInputStream;->pos:I

    .line 8
    .line 9
    sub-int/2addr v0, v1

    .line 10
    invoke-direct {p0}, Ljavax/mail/util/SharedFileInputStream;->in_available()I

    .line 11
    .line 12
    .line 13
    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    add-int/2addr v0, v1

    .line 15
    monitor-exit p0

    .line 16
    return v0

    .line 17
    :catchall_0
    move-exception v0

    .line 18
    monitor-exit p0

    .line 19
    throw v0
.end method

.method public close()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ljavax/mail/util/SharedFileInputStream;->in:Ljava/io/RandomAccessFile;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x0

    .line 7
    :try_start_0
    iget-boolean v1, p0, Ljavax/mail/util/SharedFileInputStream;->master:Z

    .line 8
    .line 9
    if-eqz v1, :cond_1

    .line 10
    .line 11
    iget-object v1, p0, Ljavax/mail/util/SharedFileInputStream;->sf:Ljavax/mail/util/SharedFileInputStream$SharedFile;

    .line 12
    .line 13
    invoke-virtual {v1}, Ljavax/mail/util/SharedFileInputStream$SharedFile;->forceClose()V

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :catchall_0
    move-exception v1

    .line 18
    goto :goto_1

    .line 19
    :cond_1
    iget-object v1, p0, Ljavax/mail/util/SharedFileInputStream;->sf:Ljavax/mail/util/SharedFileInputStream$SharedFile;

    .line 20
    .line 21
    invoke-virtual {v1}, Ljavax/mail/util/SharedFileInputStream$SharedFile;->close()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    .line 23
    .line 24
    :goto_0
    iput-object v0, p0, Ljavax/mail/util/SharedFileInputStream;->sf:Ljavax/mail/util/SharedFileInputStream$SharedFile;

    .line 25
    .line 26
    iput-object v0, p0, Ljavax/mail/util/SharedFileInputStream;->in:Ljava/io/RandomAccessFile;

    .line 27
    .line 28
    iput-object v0, p0, Ljava/io/BufferedInputStream;->buf:[B

    .line 29
    .line 30
    return-void

    .line 31
    :goto_1
    iput-object v0, p0, Ljavax/mail/util/SharedFileInputStream;->sf:Ljavax/mail/util/SharedFileInputStream$SharedFile;

    .line 32
    .line 33
    iput-object v0, p0, Ljavax/mail/util/SharedFileInputStream;->in:Ljava/io/RandomAccessFile;

    .line 34
    .line 35
    iput-object v0, p0, Ljava/io/BufferedInputStream;->buf:[B

    .line 36
    .line 37
    throw v1
.end method

.method public finalize()V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    invoke-super {p0}, Ljava/lang/Object;->finalize()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Ljavax/mail/util/SharedFileInputStream;->close()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public getPosition()J
    .locals 4

    .line 1
    iget-object v0, p0, Ljavax/mail/util/SharedFileInputStream;->in:Ljava/io/RandomAccessFile;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-wide v0, p0, Ljavax/mail/util/SharedFileInputStream;->bufpos:J

    .line 6
    .line 7
    iget v2, p0, Ljava/io/BufferedInputStream;->pos:I

    .line 8
    .line 9
    int-to-long v2, v2

    .line 10
    add-long/2addr v0, v2

    .line 11
    iget-wide v2, p0, Ljavax/mail/util/SharedFileInputStream;->start:J

    .line 12
    .line 13
    sub-long/2addr v0, v2

    .line 14
    return-wide v0

    .line 15
    :cond_0
    new-instance v0, Ljava/lang/RuntimeException;

    .line 16
    .line 17
    const-string v1, "Stream closed"

    .line 18
    .line 19
    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    throw v0
.end method

.method public declared-synchronized mark(I)V
    .locals 0

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iput p1, p0, Ljava/io/BufferedInputStream;->marklimit:I

    .line 3
    .line 4
    iget p1, p0, Ljava/io/BufferedInputStream;->pos:I

    .line 5
    .line 6
    iput p1, p0, Ljava/io/BufferedInputStream;->markpos:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    .line 8
    monitor-exit p0

    .line 9
    return-void

    .line 10
    :catchall_0
    move-exception p1

    .line 11
    monitor-exit p0

    .line 12
    throw p1
.end method

.method public markSupported()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public newStream(JJ)Ljava/io/InputStream;
    .locals 8

    .line 1
    iget-object v0, p0, Ljavax/mail/util/SharedFileInputStream;->in:Ljava/io/RandomAccessFile;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    const-wide/16 v0, 0x0

    .line 6
    .line 7
    cmp-long v2, p1, v0

    .line 8
    .line 9
    if-ltz v2, :cond_1

    .line 10
    .line 11
    const-wide/16 v0, -0x1

    .line 12
    .line 13
    cmp-long v2, p3, v0

    .line 14
    .line 15
    if-nez v2, :cond_0

    .line 16
    .line 17
    iget-wide p3, p0, Ljavax/mail/util/SharedFileInputStream;->datalen:J

    .line 18
    .line 19
    :cond_0
    new-instance v7, Ljavax/mail/util/SharedFileInputStream;

    .line 20
    .line 21
    iget-object v1, p0, Ljavax/mail/util/SharedFileInputStream;->sf:Ljavax/mail/util/SharedFileInputStream$SharedFile;

    .line 22
    .line 23
    iget-wide v2, p0, Ljavax/mail/util/SharedFileInputStream;->start:J

    .line 24
    .line 25
    long-to-int v0, p1

    .line 26
    int-to-long v4, v0

    .line 27
    add-long/2addr v2, v4

    .line 28
    sub-long/2addr p3, p1

    .line 29
    long-to-int p1, p3

    .line 30
    int-to-long v4, p1

    .line 31
    iget v6, p0, Ljavax/mail/util/SharedFileInputStream;->bufsize:I

    .line 32
    .line 33
    move-object v0, v7

    .line 34
    invoke-direct/range {v0 .. v6}, Ljavax/mail/util/SharedFileInputStream;-><init>(Ljavax/mail/util/SharedFileInputStream$SharedFile;JJI)V

    .line 35
    .line 36
    .line 37
    return-object v7

    .line 38
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 39
    .line 40
    const-string p2, "start < 0"

    .line 41
    .line 42
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    throw p1

    .line 46
    :cond_2
    new-instance p1, Ljava/lang/RuntimeException;

    .line 47
    .line 48
    const-string p2, "Stream closed"

    .line 49
    .line 50
    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    throw p1
.end method

.method public declared-synchronized read()I
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    monitor-enter p0

    .line 1
    :try_start_0
    invoke-direct {p0}, Ljavax/mail/util/SharedFileInputStream;->ensureOpen()V

    .line 2
    iget v0, p0, Ljava/io/BufferedInputStream;->pos:I

    iget v1, p0, Ljava/io/BufferedInputStream;->count:I

    if-lt v0, v1, :cond_0

    .line 3
    invoke-direct {p0}, Ljavax/mail/util/SharedFileInputStream;->fill()V

    .line 4
    iget v0, p0, Ljava/io/BufferedInputStream;->pos:I

    iget v1, p0, Ljava/io/BufferedInputStream;->count:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-lt v0, v1, :cond_0

    .line 5
    monitor-exit p0

    const/4 v0, -0x1

    return v0

    :catchall_0
    move-exception v0

    goto :goto_0

    .line 6
    :cond_0
    :try_start_1
    iget-object v0, p0, Ljava/io/BufferedInputStream;->buf:[B

    iget v1, p0, Ljava/io/BufferedInputStream;->pos:I

    add-int/lit8 v2, v1, 0x1

    iput v2, p0, Ljava/io/BufferedInputStream;->pos:I

    aget-byte v0, v0, v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    and-int/lit16 v0, v0, 0xff

    monitor-exit p0

    return v0

    :goto_0
    monitor-exit p0

    throw v0
.end method

.method public declared-synchronized read([BII)I
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    monitor-enter p0

    .line 7
    :try_start_0
    invoke-direct {p0}, Ljavax/mail/util/SharedFileInputStream;->ensureOpen()V

    or-int v0, p2, p3

    add-int v1, p2, p3

    or-int/2addr v0, v1

    .line 8
    array-length v2, p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    sub-int/2addr v2, v1

    or-int/2addr v0, v2

    if-ltz v0, :cond_4

    if-nez p3, :cond_0

    .line 9
    monitor-exit p0

    const/4 p1, 0x0

    return p1

    .line 10
    :cond_0
    :try_start_1
    invoke-direct {p0, p1, p2, p3}, Ljavax/mail/util/SharedFileInputStream;->read1([BII)I

    move-result v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-gtz v0, :cond_1

    .line 11
    monitor-exit p0

    return v0

    :cond_1
    :goto_0
    if-lt v0, p3, :cond_2

    goto :goto_1

    :cond_2
    add-int v1, p2, v0

    sub-int v2, p3, v0

    .line 12
    :try_start_2
    invoke-direct {p0, p1, v1, v2}, Ljavax/mail/util/SharedFileInputStream;->read1([BII)I

    move-result v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    if-gtz v1, :cond_3

    .line 13
    :goto_1
    monitor-exit p0

    return v0

    :cond_3
    add-int/2addr v0, v1

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_2

    .line 14
    :cond_4
    :try_start_3
    new-instance p1, Ljava/lang/IndexOutOfBoundsException;

    invoke-direct {p1}, Ljava/lang/IndexOutOfBoundsException;-><init>()V

    throw p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 15
    :goto_2
    monitor-exit p0

    throw p1
.end method

.method public declared-synchronized reset()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-direct {p0}, Ljavax/mail/util/SharedFileInputStream;->ensureOpen()V

    .line 3
    .line 4
    .line 5
    iget v0, p0, Ljava/io/BufferedInputStream;->markpos:I

    .line 6
    .line 7
    if-ltz v0, :cond_0

    .line 8
    .line 9
    iput v0, p0, Ljava/io/BufferedInputStream;->pos:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    .line 11
    monitor-exit p0

    .line 12
    return-void

    .line 13
    :catchall_0
    move-exception v0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    :try_start_1
    new-instance v0, Ljava/io/IOException;

    .line 16
    .line 17
    const-string v1, "Resetting to invalid mark"

    .line 18
    .line 19
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    throw v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 23
    :goto_0
    monitor-exit p0

    .line 24
    throw v0
.end method

.method public declared-synchronized skip(J)J
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-direct {p0}, Ljavax/mail/util/SharedFileInputStream;->ensureOpen()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    .line 5
    const-wide/16 v0, 0x0

    .line 6
    .line 7
    cmp-long v2, p1, v0

    .line 8
    .line 9
    if-gtz v2, :cond_0

    .line 10
    .line 11
    monitor-exit p0

    .line 12
    return-wide v0

    .line 13
    :cond_0
    :try_start_1
    iget v2, p0, Ljava/io/BufferedInputStream;->count:I

    .line 14
    .line 15
    iget v3, p0, Ljava/io/BufferedInputStream;->pos:I

    .line 16
    .line 17
    sub-int/2addr v2, v3

    .line 18
    int-to-long v2, v2

    .line 19
    cmp-long v4, v2, v0

    .line 20
    .line 21
    if-gtz v4, :cond_1

    .line 22
    .line 23
    invoke-direct {p0}, Ljavax/mail/util/SharedFileInputStream;->fill()V

    .line 24
    .line 25
    .line 26
    iget v2, p0, Ljava/io/BufferedInputStream;->count:I

    .line 27
    .line 28
    iget v3, p0, Ljava/io/BufferedInputStream;->pos:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 29
    .line 30
    sub-int/2addr v2, v3

    .line 31
    int-to-long v2, v2

    .line 32
    cmp-long v4, v2, v0

    .line 33
    .line 34
    if-gtz v4, :cond_1

    .line 35
    .line 36
    monitor-exit p0

    .line 37
    return-wide v0

    .line 38
    :catchall_0
    move-exception p1

    .line 39
    goto :goto_0

    .line 40
    :cond_1
    cmp-long v0, v2, p1

    .line 41
    .line 42
    if-gez v0, :cond_2

    .line 43
    .line 44
    move-wide p1, v2

    .line 45
    :cond_2
    :try_start_2
    iget v0, p0, Ljava/io/BufferedInputStream;->pos:I

    .line 46
    .line 47
    int-to-long v0, v0

    .line 48
    add-long/2addr v0, p1

    .line 49
    long-to-int v1, v0

    .line 50
    iput v1, p0, Ljava/io/BufferedInputStream;->pos:I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 51
    .line 52
    monitor-exit p0

    .line 53
    return-wide p1

    .line 54
    :goto_0
    monitor-exit p0

    .line 55
    throw p1
.end method
