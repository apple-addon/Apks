.class public Lcom/hiby/uatlib/UATlibJNI;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hiby/uatlib/UATlibJNI$LazyHolder;
    }
.end annotation


# static fields
.field private static final TAG:Ljava/lang/String; = "UATlibJNI"

.field public static UATLIB_ERR_CMD:I = -0x6

.field public static UATLIB_ERR_ENCODE_FAIL:I = -0x8

.field public static UATLIB_ERR_MEMORY:I = -0x2

.field public static UATLIB_ERR_NONE:I = 0x0

.field public static UATLIB_ERR_READ:I = -0x9

.field public static UATLIB_ERR_RSP:I = -0x7

.field public static UATLIB_ERR_R_LEN:I = -0x5

.field public static UATLIB_ERR_TIMEOUT:I = -0x1

.field public static UATLIB_ERR_WCMD_LEN:I = -0x3

.field public static UATLIB_ERR_WDATA_LEN:I = -0x4

.field public static UATLIB_ERR_WRITE:I = -0xa


# instance fields
.field mCmdStreamInit:Z

.field mDataStreamInit:Z

.field mInputCmdStream:Ljava/io/InputStream;

.field mInputDataStream:Ljava/io/InputStream;

.field mLowLatency:Z

.field mOutputCmdStream:Ljava/io/OutputStream;

.field mOutputDataStream:Ljava/io/OutputStream;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "uatlib"

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/System;->loadLibrary(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/hiby/uatlib/UATlibJNI;->mCmdStreamInit:Z

    .line 6
    .line 7
    iput-boolean v0, p0, Lcom/hiby/uatlib/UATlibJNI;->mDataStreamInit:Z

    .line 8
    .line 9
    iput-boolean v0, p0, Lcom/hiby/uatlib/UATlibJNI;->mLowLatency:Z

    .line 10
    .line 11
    return-void
.end method

.method public static UATlibIOCmdRead([BI)I
    .locals 2

    .line 1
    invoke-static {}, Lcom/hiby/uatlib/UATlibJNI;->getInstance()Lcom/hiby/uatlib/UATlibJNI;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-boolean v0, v0, Lcom/hiby/uatlib/UATlibJNI;->mCmdStreamInit:Z

    .line 6
    .line 7
    invoke-static {}, Lcom/hiby/uatlib/UATlibJNI;->getInstance()Lcom/hiby/uatlib/UATlibJNI;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    iget-object v1, v1, Lcom/hiby/uatlib/UATlibJNI;->mInputCmdStream:Ljava/io/InputStream;

    .line 12
    .line 13
    invoke-static {v0, v1, p0, p1}, Lcom/hiby/uatlib/UATlibJNI;->UATlibIORead(ZLjava/io/InputStream;[BI)I

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    return p0
.end method

.method public static UATlibIOCmdWrite([BI)I
    .locals 3

    .line 1
    invoke-static {}, Lcom/hiby/uatlib/UATlibJNI;->getInstance()Lcom/hiby/uatlib/UATlibJNI;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-boolean v0, v0, Lcom/hiby/uatlib/UATlibJNI;->mCmdStreamInit:Z

    .line 6
    .line 7
    invoke-static {}, Lcom/hiby/uatlib/UATlibJNI;->getInstance()Lcom/hiby/uatlib/UATlibJNI;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    iget-object v1, v1, Lcom/hiby/uatlib/UATlibJNI;->mOutputCmdStream:Ljava/io/OutputStream;

    .line 12
    .line 13
    const/4 v2, 0x1

    .line 14
    invoke-static {v0, v2, v1, p0, p1}, Lcom/hiby/uatlib/UATlibJNI;->UATlibIOWrite(ZZLjava/io/OutputStream;[BI)I

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    return p0
.end method

.method public static UATlibIODataRead(Z[BI)I
    .locals 1

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-static {}, Lcom/hiby/uatlib/UATlibJNI;->getInstance()Lcom/hiby/uatlib/UATlibJNI;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    iget-boolean p0, p0, Lcom/hiby/uatlib/UATlibJNI;->mDataStreamInit:Z

    .line 8
    .line 9
    invoke-static {}, Lcom/hiby/uatlib/UATlibJNI;->getInstance()Lcom/hiby/uatlib/UATlibJNI;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget-object v0, v0, Lcom/hiby/uatlib/UATlibJNI;->mInputDataStream:Ljava/io/InputStream;

    .line 14
    .line 15
    :goto_0
    invoke-static {p0, v0, p1, p2}, Lcom/hiby/uatlib/UATlibJNI;->UATlibIORead(ZLjava/io/InputStream;[BI)I

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    goto :goto_1

    .line 20
    :cond_0
    invoke-static {}, Lcom/hiby/uatlib/UATlibJNI;->getInstance()Lcom/hiby/uatlib/UATlibJNI;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    iget-boolean p0, p0, Lcom/hiby/uatlib/UATlibJNI;->mCmdStreamInit:Z

    .line 25
    .line 26
    invoke-static {}, Lcom/hiby/uatlib/UATlibJNI;->getInstance()Lcom/hiby/uatlib/UATlibJNI;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    iget-object v0, v0, Lcom/hiby/uatlib/UATlibJNI;->mInputCmdStream:Ljava/io/InputStream;

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :goto_1
    return p0
.end method

.method public static UATlibIODataWrite(Z[BI)I
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p0, :cond_0

    .line 3
    .line 4
    invoke-static {}, Lcom/hiby/uatlib/UATlibJNI;->getInstance()Lcom/hiby/uatlib/UATlibJNI;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    iget-boolean p0, p0, Lcom/hiby/uatlib/UATlibJNI;->mDataStreamInit:Z

    .line 9
    .line 10
    invoke-static {}, Lcom/hiby/uatlib/UATlibJNI;->getInstance()Lcom/hiby/uatlib/UATlibJNI;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    iget-object v1, v1, Lcom/hiby/uatlib/UATlibJNI;->mOutputDataStream:Ljava/io/OutputStream;

    .line 15
    .line 16
    :goto_0
    invoke-static {p0, v0, v1, p1, p2}, Lcom/hiby/uatlib/UATlibJNI;->UATlibIOWrite(ZZLjava/io/OutputStream;[BI)I

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    invoke-static {}, Lcom/hiby/uatlib/UATlibJNI;->getInstance()Lcom/hiby/uatlib/UATlibJNI;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    iget-boolean p0, p0, Lcom/hiby/uatlib/UATlibJNI;->mCmdStreamInit:Z

    .line 26
    .line 27
    invoke-static {}, Lcom/hiby/uatlib/UATlibJNI;->getInstance()Lcom/hiby/uatlib/UATlibJNI;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget-object v1, v1, Lcom/hiby/uatlib/UATlibJNI;->mOutputCmdStream:Ljava/io/OutputStream;

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :goto_1
    return p0
.end method

.method public static UATlibIOFlushData(Z)V
    .locals 0

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-static {}, Lcom/hiby/uatlib/UATlibJNI;->getInstance()Lcom/hiby/uatlib/UATlibJNI;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    iget-boolean p0, p0, Lcom/hiby/uatlib/UATlibJNI;->mDataStreamInit:Z

    .line 8
    .line 9
    if-eqz p0, :cond_1

    .line 10
    .line 11
    :try_start_0
    invoke-static {}, Lcom/hiby/uatlib/UATlibJNI;->getInstance()Lcom/hiby/uatlib/UATlibJNI;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    iget-object p0, p0, Lcom/hiby/uatlib/UATlibJNI;->mOutputDataStream:Ljava/io/OutputStream;

    .line 16
    .line 17
    invoke-virtual {p0}, Ljava/io/OutputStream;->flush()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0

    .line 18
    .line 19
    .line 20
    goto :goto_4

    .line 21
    :catch_0
    move-exception p0

    .line 22
    goto :goto_0

    .line 23
    :catch_1
    move-exception p0

    .line 24
    goto :goto_1

    .line 25
    :goto_0
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 26
    .line 27
    .line 28
    goto :goto_4

    .line 29
    :goto_1
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 30
    .line 31
    .line 32
    goto :goto_4

    .line 33
    :cond_0
    invoke-static {}, Lcom/hiby/uatlib/UATlibJNI;->getInstance()Lcom/hiby/uatlib/UATlibJNI;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    iget-boolean p0, p0, Lcom/hiby/uatlib/UATlibJNI;->mCmdStreamInit:Z

    .line 38
    .line 39
    if-eqz p0, :cond_1

    .line 40
    .line 41
    :try_start_1
    invoke-static {}, Lcom/hiby/uatlib/UATlibJNI;->getInstance()Lcom/hiby/uatlib/UATlibJNI;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    iget-object p0, p0, Lcom/hiby/uatlib/UATlibJNI;->mOutputCmdStream:Ljava/io/OutputStream;

    .line 46
    .line 47
    invoke-virtual {p0}, Ljava/io/OutputStream;->flush()V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_3
    .catch Ljava/lang/NullPointerException; {:try_start_1 .. :try_end_1} :catch_2

    .line 48
    .line 49
    .line 50
    goto :goto_4

    .line 51
    :catch_2
    move-exception p0

    .line 52
    goto :goto_2

    .line 53
    :catch_3
    move-exception p0

    .line 54
    goto :goto_3

    .line 55
    :goto_2
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 56
    .line 57
    .line 58
    goto :goto_4

    .line 59
    :goto_3
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 60
    .line 61
    .line 62
    :cond_1
    :goto_4
    return-void
.end method

.method public static UATlibIORead(ZLjava/io/InputStream;[BI)I
    .locals 5

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    sget p0, Lcom/hiby/uatlib/UATlibJNI;->UATLIB_ERR_READ:I

    .line 4
    .line 5
    return p0

    .line 6
    :cond_0
    const/4 p0, 0x0

    .line 7
    const-wide/16 v0, 0x1388

    .line 8
    .line 9
    :cond_1
    :goto_0
    const-wide/16 v2, 0x0

    .line 10
    .line 11
    cmp-long v4, v0, v2

    .line 12
    .line 13
    if-lez v4, :cond_3

    .line 14
    .line 15
    :try_start_0
    invoke-virtual {p1, p2, p0, p3}, Ljava/io/InputStream;->read([BII)I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    const/4 v3, -0x1

    .line 20
    if-eq v2, v3, :cond_2

    .line 21
    .line 22
    sub-int/2addr p3, v2

    .line 23
    add-int/2addr p0, v2

    .line 24
    if-nez p3, :cond_1

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_2
    const-wide/16 v2, 0x64

    .line 28
    .line 29
    invoke-static {v2, v3}, Ljava/lang/Thread;->sleep(J)V

    .line 30
    .line 31
    .line 32
    sub-long/2addr v0, v2

    .line 33
    goto :goto_0

    .line 34
    :catch_0
    move-exception p0

    .line 35
    goto :goto_2

    .line 36
    :catch_1
    move-exception p0

    .line 37
    goto :goto_3

    .line 38
    :catch_2
    move-exception p0

    .line 39
    goto :goto_4

    .line 40
    :cond_3
    :goto_1
    if-gtz v4, :cond_4

    .line 41
    .line 42
    sget-object p0, Lcom/hiby/uatlib/UATlibJNI;->TAG:Ljava/lang/String;

    .line 43
    .line 44
    const-string p1, "uatlib io read() timeout"

    .line 45
    .line 46
    invoke-static {p0, p1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 47
    .line 48
    .line 49
    sget p0, Lcom/hiby/uatlib/UATlibJNI;->UATLIB_ERR_TIMEOUT:I
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 50
    .line 51
    return p0

    .line 52
    :goto_2
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 53
    .line 54
    .line 55
    sget p0, Lcom/hiby/uatlib/UATlibJNI;->UATLIB_ERR_READ:I

    .line 56
    .line 57
    return p0

    .line 58
    :goto_3
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 59
    .line 60
    .line 61
    sget p0, Lcom/hiby/uatlib/UATlibJNI;->UATLIB_ERR_READ:I

    .line 62
    .line 63
    return p0

    .line 64
    :goto_4
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 65
    .line 66
    .line 67
    sget p0, Lcom/hiby/uatlib/UATlibJNI;->UATLIB_ERR_READ:I

    .line 68
    .line 69
    :cond_4
    return p0
.end method

.method public static UATlibIOWrite(ZZLjava/io/OutputStream;[BI)I
    .locals 0

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    sget p0, Lcom/hiby/uatlib/UATlibJNI;->UATLIB_ERR_WRITE:I

    .line 4
    .line 5
    return p0

    .line 6
    :cond_0
    const/4 p0, 0x0

    .line 7
    :try_start_0
    invoke-virtual {p2, p3, p0, p4}, Ljava/io/OutputStream;->write([BII)V

    .line 8
    .line 9
    .line 10
    invoke-static {}, Lcom/hiby/uatlib/UATlibJNI;->getInstance()Lcom/hiby/uatlib/UATlibJNI;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    iget-boolean p0, p0, Lcom/hiby/uatlib/UATlibJNI;->mLowLatency:Z

    .line 15
    .line 16
    if-nez p0, :cond_1

    .line 17
    .line 18
    if-eqz p1, :cond_2

    .line 19
    .line 20
    :cond_1
    invoke-virtual {p2}, Ljava/io/OutputStream;->flush()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0

    .line 21
    .line 22
    .line 23
    :cond_2
    return p4

    .line 24
    :catch_0
    move-exception p0

    .line 25
    goto :goto_0

    .line 26
    :catch_1
    move-exception p0

    .line 27
    goto :goto_1

    .line 28
    :goto_0
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 29
    .line 30
    .line 31
    sget p0, Lcom/hiby/uatlib/UATlibJNI;->UATLIB_ERR_WRITE:I

    .line 32
    .line 33
    return p0

    .line 34
    :goto_1
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 35
    .line 36
    .line 37
    sget p0, Lcom/hiby/uatlib/UATlibJNI;->UATLIB_ERR_WRITE:I

    .line 38
    .line 39
    return p0
.end method

.method public static final getInstance()Lcom/hiby/uatlib/UATlibJNI;
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/uatlib/UATlibJNI$LazyHolder;->access$000()Lcom/hiby/uatlib/UATlibJNI;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method


# virtual methods
.method public done()V
    .locals 4

    .line 1
    const-string v0, "done fail"

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iput-boolean v1, p0, Lcom/hiby/uatlib/UATlibJNI;->mCmdStreamInit:Z

    .line 5
    .line 6
    iput-boolean v1, p0, Lcom/hiby/uatlib/UATlibJNI;->mDataStreamInit:Z

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    :try_start_0
    iget-object v2, p0, Lcom/hiby/uatlib/UATlibJNI;->mInputCmdStream:Ljava/io/InputStream;

    .line 10
    .line 11
    if-eqz v2, :cond_0

    .line 12
    .line 13
    invoke-virtual {v2}, Ljava/io/InputStream;->close()V

    .line 14
    .line 15
    .line 16
    iput-object v1, p0, Lcom/hiby/uatlib/UATlibJNI;->mInputCmdStream:Ljava/io/InputStream;

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :catch_0
    move-exception v2

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    :goto_0
    iget-object v2, p0, Lcom/hiby/uatlib/UATlibJNI;->mOutputCmdStream:Ljava/io/OutputStream;

    .line 22
    .line 23
    if-eqz v2, :cond_1

    .line 24
    .line 25
    invoke-virtual {v2}, Ljava/io/OutputStream;->close()V

    .line 26
    .line 27
    .line 28
    iput-object v1, p0, Lcom/hiby/uatlib/UATlibJNI;->mOutputCmdStream:Ljava/io/OutputStream;
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 29
    .line 30
    goto :goto_2

    .line 31
    :goto_1
    sget-object v3, Lcom/hiby/uatlib/UATlibJNI;->TAG:Ljava/lang/String;

    .line 32
    .line 33
    invoke-static {v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 34
    .line 35
    .line 36
    invoke-virtual {v2}, Ljava/lang/Throwable;->printStackTrace()V

    .line 37
    .line 38
    .line 39
    :cond_1
    :goto_2
    :try_start_1
    iget-object v2, p0, Lcom/hiby/uatlib/UATlibJNI;->mInputDataStream:Ljava/io/InputStream;

    .line 40
    .line 41
    if-eqz v2, :cond_2

    .line 42
    .line 43
    invoke-virtual {v2}, Ljava/io/InputStream;->close()V

    .line 44
    .line 45
    .line 46
    iput-object v1, p0, Lcom/hiby/uatlib/UATlibJNI;->mInputDataStream:Ljava/io/InputStream;

    .line 47
    .line 48
    goto :goto_3

    .line 49
    :catch_1
    move-exception v1

    .line 50
    goto :goto_4

    .line 51
    :cond_2
    :goto_3
    iget-object v2, p0, Lcom/hiby/uatlib/UATlibJNI;->mOutputDataStream:Ljava/io/OutputStream;

    .line 52
    .line 53
    if-eqz v2, :cond_3

    .line 54
    .line 55
    invoke-virtual {v2}, Ljava/io/OutputStream;->close()V

    .line 56
    .line 57
    .line 58
    iput-object v1, p0, Lcom/hiby/uatlib/UATlibJNI;->mOutputDataStream:Ljava/io/OutputStream;
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1

    .line 59
    .line 60
    goto :goto_5

    .line 61
    :goto_4
    sget-object v2, Lcom/hiby/uatlib/UATlibJNI;->TAG:Ljava/lang/String;

    .line 62
    .line 63
    invoke-static {v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 64
    .line 65
    .line 66
    invoke-virtual {v1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 67
    .line 68
    .line 69
    :cond_3
    :goto_5
    return-void
.end method

.method public getDataStreamState()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/hiby/uatlib/UATlibJNI;->mDataStreamInit:Z

    .line 2
    .line 3
    return v0
.end method

.method public init(Landroid/bluetooth/BluetoothSocket;Landroid/bluetooth/BluetoothSocket;)Z
    .locals 1

    .line 1
    :try_start_0
    invoke-virtual {p1}, Landroid/bluetooth/BluetoothSocket;->getInputStream()Ljava/io/InputStream;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iput-object v0, p0, Lcom/hiby/uatlib/UATlibJNI;->mInputCmdStream:Ljava/io/InputStream;

    .line 6
    .line 7
    invoke-virtual {p1}, Landroid/bluetooth/BluetoothSocket;->getOutputStream()Ljava/io/OutputStream;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    iput-object p1, p0, Lcom/hiby/uatlib/UATlibJNI;->mOutputCmdStream:Ljava/io/OutputStream;

    .line 12
    .line 13
    const/4 p1, 0x1

    .line 14
    iput-boolean p1, p0, Lcom/hiby/uatlib/UATlibJNI;->mCmdStreamInit:Z

    .line 15
    .line 16
    if-eqz p2, :cond_0

    .line 17
    .line 18
    iput-boolean p1, p0, Lcom/hiby/uatlib/UATlibJNI;->mDataStreamInit:Z

    .line 19
    .line 20
    invoke-virtual {p2}, Landroid/bluetooth/BluetoothSocket;->getInputStream()Ljava/io/InputStream;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    iput-object v0, p0, Lcom/hiby/uatlib/UATlibJNI;->mInputDataStream:Ljava/io/InputStream;

    .line 25
    .line 26
    invoke-virtual {p2}, Landroid/bluetooth/BluetoothSocket;->getOutputStream()Ljava/io/OutputStream;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    iput-object p2, p0, Lcom/hiby/uatlib/UATlibJNI;->mOutputDataStream:Ljava/io/OutputStream;
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :catch_0
    move-exception p1

    .line 34
    goto :goto_1

    .line 35
    :cond_0
    :goto_0
    return p1

    .line 36
    :goto_1
    sget-object p2, Lcom/hiby/uatlib/UATlibJNI;->TAG:Ljava/lang/String;

    .line 37
    .line 38
    const-string v0, "init fail"

    .line 39
    .line 40
    invoke-static {p2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 41
    .line 42
    .line 43
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 44
    .line 45
    .line 46
    const/4 p1, 0x0

    .line 47
    return p1
.end method

.method public native native_uatlib_close_session(I)I
.end method

.method public native native_uatlib_get_independent_data(I)I
.end method

.method public native native_uatlib_get_max_volume(I)I
.end method

.method public native native_uatlib_get_support_channels(I)I
.end method

.method public native native_uatlib_get_support_sample_bits(I)I
.end method

.method public native native_uatlib_get_support_sample_rate(I)I
.end method

.method public native native_uatlib_get_volume(I)I
.end method

.method public native native_uatlib_open_session(Ljava/lang/String;)I
.end method

.method public native native_uatlib_set_max_kbps(I)I
.end method

.method public native native_uatlib_set_volume(II)I
.end method

.method public native native_uatlib_start_stream(IIII)I
.end method

.method public native native_uatlib_stop_stream(I)I
.end method

.method public native native_uatlib_write_stream(I[BI)I
.end method

.method public setLowLatency(Z)V
    .locals 2

    .line 1
    iput-boolean p1, p0, Lcom/hiby/uatlib/UATlibJNI;->mLowLatency:Z

    .line 2
    .line 3
    sget-object p1, Lcom/hiby/uatlib/UATlibJNI;->TAG:Ljava/lang/String;

    .line 4
    .line 5
    new-instance v0, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    const-string v1, "mLowLatency:"

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    iget-boolean v1, p0, Lcom/hiby/uatlib/UATlibJNI;->mLowLatency:Z

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-static {p1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 25
    .line 26
    .line 27
    return-void
.end method
