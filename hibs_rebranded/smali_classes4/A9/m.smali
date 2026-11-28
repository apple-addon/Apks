.class public final LA9/m;
.super LA9/b;
.source "SourceFile"

# interfaces
.implements Lorg/mozilla/intl/chardet/nsICharsetDetectionObserver;


# static fields
.field public static e:LA9/m;

.field public static f:Lorg/mozilla/intl/chardet/nsDetector;


# instance fields
.field public a:[B

.field public b:Ljava/nio/charset/Charset;

.field public c:Z

.field public d:I


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, LA9/b;-><init>()V

    .line 2
    .line 3
    .line 4
    const/16 v0, 0x1000

    .line 5
    .line 6
    new-array v0, v0, [B

    .line 7
    .line 8
    iput-object v0, p0, LA9/m;->a:[B

    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    iput-object v0, p0, LA9/m;->b:Ljava/nio/charset/Charset;

    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    iput-boolean v0, p0, LA9/m;->c:Z

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    iput v0, p0, LA9/m;->d:I

    .line 18
    .line 19
    new-instance v1, Lorg/mozilla/intl/chardet/nsDetector;

    .line 20
    .line 21
    invoke-direct {v1, v0}, Lorg/mozilla/intl/chardet/nsDetector;-><init>(I)V

    .line 22
    .line 23
    .line 24
    sput-object v1, LA9/m;->f:Lorg/mozilla/intl/chardet/nsDetector;

    .line 25
    .line 26
    invoke-virtual {v1, p0}, Lorg/mozilla/intl/chardet/nsDetector;->Init(Lorg/mozilla/intl/chardet/nsICharsetDetectionObserver;)V

    .line 27
    .line 28
    .line 29
    sget-object v0, LA9/m;->f:Lorg/mozilla/intl/chardet/nsDetector;

    .line 30
    .line 31
    invoke-virtual {v0}, Lorg/mozilla/intl/chardet/nsPSMDetector;->getProbableCharsets()[Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    array-length v0, v0

    .line 36
    iput v0, p0, LA9/m;->d:I

    .line 37
    .line 38
    return-void
.end method

.method public static b()LA9/m;
    .locals 1

    .line 1
    sget-object v0, LA9/m;->e:LA9/m;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, LA9/m;

    .line 6
    .line 7
    invoke-direct {v0}, LA9/m;-><init>()V

    .line 8
    .line 9
    .line 10
    sput-object v0, LA9/m;->e:LA9/m;

    .line 11
    .line 12
    :cond_0
    sget-object v0, LA9/m;->e:LA9/m;

    .line 13
    .line 14
    return-object v0
.end method


# virtual methods
.method public Notify(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-static {p1}, Ljava/nio/charset/Charset;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, LA9/m;->b:Ljava/nio/charset/Charset;

    .line 6
    .line 7
    return-void
.end method

.method public a()V
    .locals 1

    .line 1
    sget-object v0, LA9/m;->f:Lorg/mozilla/intl/chardet/nsDetector;

    .line 2
    .line 3
    invoke-virtual {v0}, Lorg/mozilla/intl/chardet/nsPSMDetector;->Reset()V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    iput-object v0, p0, LA9/m;->b:Ljava/nio/charset/Charset;

    .line 8
    .line 9
    return-void
.end method

.method public final c()Ljava/nio/charset/Charset;
    .locals 4

    .line 1
    sget-object v0, LA9/m;->f:Lorg/mozilla/intl/chardet/nsDetector;

    .line 2
    .line 3
    invoke-virtual {v0}, Lorg/mozilla/intl/chardet/nsPSMDetector;->getProbableCharsets()[Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    array-length v1, v0

    .line 8
    iget v2, p0, LA9/m;->d:I

    .line 9
    .line 10
    if-ne v1, v2, :cond_0

    .line 11
    .line 12
    const-string v0, "US-ASCII"

    .line 13
    .line 14
    invoke-static {v0}, Ljava/nio/charset/Charset;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    goto :goto_2

    .line 19
    :cond_0
    const/4 v1, 0x0

    .line 20
    aget-object v2, v0, v1

    .line 21
    .line 22
    const-string v3, "nomatch"

    .line 23
    .line 24
    invoke-virtual {v2, v3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    if-eqz v2, :cond_1

    .line 29
    .line 30
    invoke-static {}, LA9/q;->a()Ljava/nio/charset/Charset;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    goto :goto_2

    .line 35
    :cond_1
    const/4 v2, 0x0

    .line 36
    :goto_0
    if-nez v2, :cond_2

    .line 37
    .line 38
    array-length v3, v0

    .line 39
    if-ge v1, v3, :cond_2

    .line 40
    .line 41
    :try_start_0
    aget-object v2, v0, v1

    .line 42
    .line 43
    invoke-static {v2}, Ljava/nio/charset/Charset;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    .line 44
    .line 45
    .line 46
    move-result-object v2
    :try_end_0
    .catch Ljava/nio/charset/UnsupportedCharsetException; {:try_start_0 .. :try_end_0} :catch_0

    .line 47
    goto :goto_1

    .line 48
    :catch_0
    aget-object v2, v0, v1

    .line 49
    .line 50
    invoke-static {v2}, LA9/r;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_2
    move-object v0, v2

    .line 58
    :goto_2
    return-object v0
.end method

.method public d()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LA9/m;->c:Z

    .line 2
    .line 3
    return v0
.end method

.method public declared-synchronized e(Z)V
    .locals 0

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iput-boolean p1, p0, LA9/m;->c:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    monitor-exit p0

    .line 5
    return-void

    .line 6
    :catchall_0
    move-exception p1

    .line 7
    monitor-exit p0

    .line 8
    throw p1
.end method

.method public declared-synchronized x2(Ljava/io/InputStream;I)Ljava/nio/charset/Charset;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0}, LA9/m;->a()V

    .line 3
    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    const/4 v1, 0x0

    .line 7
    const/4 v2, 0x0

    .line 8
    :cond_0
    iget-object v3, p0, LA9/m;->a:[B

    .line 9
    .line 10
    array-length v4, v3

    .line 11
    sub-int v5, p2, v1

    .line 12
    .line 13
    invoke-static {v4, v5}, Ljava/lang/Math;->min(II)I

    .line 14
    .line 15
    .line 16
    move-result v4

    .line 17
    invoke-virtual {p1, v3, v0, v4}, Ljava/io/InputStream;->read([BII)I

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    if-lez v3, :cond_1

    .line 22
    .line 23
    add-int/2addr v1, v3

    .line 24
    :cond_1
    if-nez v2, :cond_2

    .line 25
    .line 26
    sget-object v2, LA9/m;->f:Lorg/mozilla/intl/chardet/nsDetector;

    .line 27
    .line 28
    iget-object v4, p0, LA9/m;->a:[B

    .line 29
    .line 30
    invoke-virtual {v2, v4, v3, v0}, Lorg/mozilla/intl/chardet/nsDetector;->DoIt([BIZ)Z

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    goto :goto_0

    .line 35
    :catchall_0
    move-exception p1

    .line 36
    goto :goto_2

    .line 37
    :cond_2
    :goto_0
    if-lez v3, :cond_3

    .line 38
    .line 39
    if-eqz v2, :cond_0

    .line 40
    .line 41
    :cond_3
    sget-object p1, LA9/m;->f:Lorg/mozilla/intl/chardet/nsDetector;

    .line 42
    .line 43
    invoke-virtual {p1}, Lorg/mozilla/intl/chardet/nsPSMDetector;->DataEnd()V

    .line 44
    .line 45
    .line 46
    iget-object p1, p0, LA9/m;->b:Ljava/nio/charset/Charset;

    .line 47
    .line 48
    if-nez p1, :cond_5

    .line 49
    .line 50
    iget-boolean p1, p0, LA9/m;->c:Z

    .line 51
    .line 52
    if-eqz p1, :cond_4

    .line 53
    .line 54
    invoke-virtual {p0}, LA9/m;->c()Ljava/nio/charset/Charset;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    goto :goto_1

    .line 59
    :cond_4
    invoke-static {}, LA9/q;->a()Ljava/nio/charset/Charset;

    .line 60
    .line 61
    .line 62
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 63
    :cond_5
    :goto_1
    monitor-exit p0

    .line 64
    return-object p1

    .line 65
    :goto_2
    monitor-exit p0

    .line 66
    throw p1
.end method
