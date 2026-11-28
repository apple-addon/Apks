.class public final Lׅ/nb2;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/AutoCloseable;


# instance fields
.field public final A:J

.field public final B:Lcom/maxmpz/audioplayer/jni/Zip;

.field public X:J


# direct methods
.method public constructor <init>(Landroid/os/ParcelFileDescriptor;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/maxmpz/audioplayer/jni/Zip;

    .line 5
    .line 6
    invoke-virtual {p1}, Landroid/os/ParcelFileDescriptor;->getFd()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    const/4 v1, 0x1

    .line 11
    invoke-direct {v0, p1, v1}, Lcom/maxmpz/audioplayer/jni/Zip;-><init>(IZ)V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Lׅ/nb2;->B:Lcom/maxmpz/audioplayer/jni/Zip;

    .line 15
    .line 16
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/jni/Zip;->Х()J

    .line 17
    .line 18
    .line 19
    move-result-wide v0

    .line 20
    iput-wide v0, p0, Lׅ/nb2;->A:J

    .line 21
    .line 22
    const-wide/16 v0, -0x1

    .line 23
    .line 24
    iput-wide v0, p0, Lׅ/nb2;->X:J

    .line 25
    .line 26
    return-void
.end method


# virtual methods
.method public final B()Ljava/lang/String;
    .locals 5

    .line 1
    :goto_0
    iget-wide v0, p0, Lׅ/nb2;->X:J

    .line 2
    .line 3
    iget-wide v2, p0, Lׅ/nb2;->A:J

    .line 4
    .line 5
    cmp-long v4, v0, v2

    .line 6
    .line 7
    if-gez v4, :cond_2

    .line 8
    .line 9
    const-wide/16 v2, 0x1

    .line 10
    .line 11
    add-long/2addr v0, v2

    .line 12
    iput-wide v0, p0, Lׅ/nb2;->X:J

    .line 13
    .line 14
    iget-object v2, p0, Lׅ/nb2;->B:Lcom/maxmpz/audioplayer/jni/Zip;

    .line 15
    .line 16
    invoke-virtual {v2, v0, v1}, Lcom/maxmpz/audioplayer/jni/Zip;->X(J)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    if-eqz v0, :cond_2

    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-nez v1, :cond_0

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_0
    const/16 v1, 0x2f

    .line 30
    .line 31
    invoke-static {v0, v1}, Lkotlin/text/StringsKt;->у(Ljava/lang/String;C)Z

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    if-eqz v1, :cond_1

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    return-object v0

    .line 39
    :cond_2
    :goto_1
    const/4 v0, 0x0

    .line 40
    return-object v0
.end method

.method public final close()V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/nb2;->B:Lcom/maxmpz/audioplayer/jni/Zip;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/jni/Zip;->close()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final А()[B
    .locals 5

    .line 1
    iget-wide v0, p0, Lׅ/nb2;->X:J

    .line 2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    .line 5
    cmp-long v4, v0, v2

    .line 6
    .line 7
    if-ltz v4, :cond_1

    .line 8
    .line 9
    iget-wide v2, p0, Lׅ/nb2;->A:J

    .line 10
    .line 11
    cmp-long v4, v0, v2

    .line 12
    .line 13
    if-gez v4, :cond_1

    .line 14
    .line 15
    iget-object v2, p0, Lׅ/nb2;->B:Lcom/maxmpz/audioplayer/jni/Zip;

    .line 16
    .line 17
    invoke-virtual {v2, v0, v1}, Lcom/maxmpz/audioplayer/jni/Zip;->х(J)[B

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    return-object v0

    .line 24
    :cond_0
    new-instance v0, Ljava/lang/RuntimeException;

    .line 25
    .line 26
    iget-wide v1, p0, Lׅ/nb2;->X:J

    .line 27
    .line 28
    const-string v3, "index="

    .line 29
    .line 30
    invoke-static {v3, v1, v2}, Lׅ/hw1;->К(Ljava/lang/String;J)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    throw v0

    .line 38
    :cond_1
    new-instance v0, Ljava/lang/AssertionError;

    .line 39
    .line 40
    iget-wide v1, p0, Lׅ/nb2;->X:J

    .line 41
    .line 42
    invoke-direct {v0, v1, v2}, Ljava/lang/AssertionError;-><init>(J)V

    .line 43
    .line 44
    .line 45
    throw v0
.end method

.method public final В(Ljava/io/File;)V
    .locals 5

    .line 1
    iget-wide v0, p0, Lׅ/nb2;->X:J

    .line 2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    .line 5
    cmp-long v4, v0, v2

    .line 6
    .line 7
    if-ltz v4, :cond_1

    .line 8
    .line 9
    iget-wide v2, p0, Lׅ/nb2;->A:J

    .line 10
    .line 11
    cmp-long v4, v0, v2

    .line 12
    .line 13
    if-gez v4, :cond_1

    .line 14
    .line 15
    iget-object v2, p0, Lׅ/nb2;->B:Lcom/maxmpz/audioplayer/jni/Zip;

    .line 16
    .line 17
    invoke-virtual {p1}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    invoke-virtual {v2, v3, v0, v1}, Lcom/maxmpz/audioplayer/jni/Zip;->А(Ljava/lang/String;J)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    return-void

    .line 28
    :cond_0
    new-instance v0, Ljava/lang/RuntimeException;

    .line 29
    .line 30
    iget-wide v1, p0, Lׅ/nb2;->X:J

    .line 31
    .line 32
    new-instance v3, Ljava/lang/StringBuilder;

    .line 33
    .line 34
    const-string v4, "index="

    .line 35
    .line 36
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v3, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    const-string v1, " file="

    .line 43
    .line 44
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    invoke-direct {v0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    throw v0

    .line 58
    :cond_1
    new-instance p1, Ljava/lang/AssertionError;

    .line 59
    .line 60
    iget-wide v0, p0, Lׅ/nb2;->X:J

    .line 61
    .line 62
    invoke-direct {p1, v0, v1}, Ljava/lang/AssertionError;-><init>(J)V

    .line 63
    .line 64
    .line 65
    throw p1
.end method
