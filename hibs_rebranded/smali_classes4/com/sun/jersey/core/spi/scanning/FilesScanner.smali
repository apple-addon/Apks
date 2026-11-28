.class public Lcom/sun/jersey/core/spi/scanning/FilesScanner;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/sun/jersey/core/spi/scanning/Scanner;


# instance fields
.field private final files:[Ljava/io/File;


# direct methods
.method public constructor <init>([Ljava/io/File;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/sun/jersey/core/spi/scanning/FilesScanner;->files:[Ljava/io/File;

    .line 5
    .line 6
    return-void
.end method

.method private scan(Ljava/io/File;Lcom/sun/jersey/core/spi/scanning/ScannerListener;)V
    .locals 3

    .line 3
    invoke-virtual {p1}, Ljava/io/File;->isDirectory()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 4
    invoke-direct {p0, p1, p2}, Lcom/sun/jersey/core/spi/scanning/FilesScanner;->scanDir(Ljava/io/File;Lcom/sun/jersey/core/spi/scanning/ScannerListener;)V

    goto :goto_0

    .line 5
    :cond_0
    invoke-virtual {p1}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v0

    const-string v1, ".jar"

    invoke-virtual {v0, v1}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_1

    invoke-virtual {p1}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v0

    const-string v1, ".zip"

    invoke-virtual {v0, v1}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_2

    .line 6
    :cond_1
    :try_start_0
    const-string v0, ""

    invoke-static {p1, v0, p2}, Lcom/sun/jersey/core/spi/scanning/JarFileScanner;->scan(Ljava/io/File;Ljava/lang/String;Lcom/sun/jersey/core/spi/scanning/ScannerListener;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    :cond_2
    :goto_0
    return-void

    :catch_0
    move-exception p2

    .line 7
    new-instance v0, Lcom/sun/jersey/core/spi/scanning/ScannerException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "IO error when scanning jar file "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1, p2}, Lcom/sun/jersey/core/spi/scanning/ScannerException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v0
.end method

.method private scanDir(Ljava/io/File;Lcom/sun/jersey/core/spi/scanning/ScannerListener;)V
    .locals 6

    .line 1
    invoke-virtual {p1}, Ljava/io/File;->listFiles()[Ljava/io/File;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    array-length v0, p1

    .line 6
    const/4 v1, 0x0

    .line 7
    :goto_0
    if-ge v1, v0, :cond_3

    .line 8
    .line 9
    aget-object v2, p1, v1

    .line 10
    .line 11
    invoke-virtual {v2}, Ljava/io/File;->isDirectory()Z

    .line 12
    .line 13
    .line 14
    move-result v3

    .line 15
    if-eqz v3, :cond_0

    .line 16
    .line 17
    invoke-direct {p0, v2, p2}, Lcom/sun/jersey/core/spi/scanning/FilesScanner;->scanDir(Ljava/io/File;Lcom/sun/jersey/core/spi/scanning/ScannerListener;)V

    .line 18
    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_0
    invoke-virtual {v2}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    const-string v4, ".jar"

    .line 26
    .line 27
    invoke-virtual {v3, v4}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 28
    .line 29
    .line 30
    move-result v3

    .line 31
    if-eqz v3, :cond_1

    .line 32
    .line 33
    :try_start_0
    const-string v3, ""

    .line 34
    .line 35
    invoke-static {v2, v3, p2}, Lcom/sun/jersey/core/spi/scanning/JarFileScanner;->scan(Ljava/io/File;Ljava/lang/String;Lcom/sun/jersey/core/spi/scanning/ScannerListener;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 36
    .line 37
    .line 38
    goto :goto_1

    .line 39
    :catch_0
    move-exception p1

    .line 40
    new-instance p2, Lcom/sun/jersey/core/spi/scanning/ScannerException;

    .line 41
    .line 42
    new-instance v0, Ljava/lang/StringBuilder;

    .line 43
    .line 44
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 45
    .line 46
    .line 47
    const-string v1, "IO error when scanning jar file "

    .line 48
    .line 49
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    invoke-direct {p2, v0, p1}, Lcom/sun/jersey/core/spi/scanning/ScannerException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 60
    .line 61
    .line 62
    throw p2

    .line 63
    :cond_1
    invoke-virtual {v2}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v3

    .line 67
    invoke-interface {p2, v3}, Lcom/sun/jersey/core/spi/scanning/ScannerListener;->onAccept(Ljava/lang/String;)Z

    .line 68
    .line 69
    .line 70
    move-result v3

    .line 71
    if-eqz v3, :cond_2

    .line 72
    .line 73
    :try_start_1
    new-instance v3, Lcom/sun/jersey/core/util/Closing;

    .line 74
    .line 75
    new-instance v4, Ljava/io/BufferedInputStream;

    .line 76
    .line 77
    new-instance v5, Ljava/io/FileInputStream;

    .line 78
    .line 79
    invoke-direct {v5, v2}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V

    .line 80
    .line 81
    .line 82
    invoke-direct {v4, v5}, Ljava/io/BufferedInputStream;-><init>(Ljava/io/InputStream;)V

    .line 83
    .line 84
    .line 85
    invoke-direct {v3, v4}, Lcom/sun/jersey/core/util/Closing;-><init>(Ljava/io/InputStream;)V

    .line 86
    .line 87
    .line 88
    new-instance v4, Lcom/sun/jersey/core/spi/scanning/FilesScanner$1;

    .line 89
    .line 90
    invoke-direct {v4, p0, p2, v2}, Lcom/sun/jersey/core/spi/scanning/FilesScanner$1;-><init>(Lcom/sun/jersey/core/spi/scanning/FilesScanner;Lcom/sun/jersey/core/spi/scanning/ScannerListener;Ljava/io/File;)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {v3, v4}, Lcom/sun/jersey/core/util/Closing;->f(Lcom/sun/jersey/core/util/Closing$Closure;)V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1

    .line 94
    .line 95
    .line 96
    goto :goto_1

    .line 97
    :catch_1
    move-exception p1

    .line 98
    new-instance p2, Lcom/sun/jersey/core/spi/scanning/ScannerException;

    .line 99
    .line 100
    new-instance v0, Ljava/lang/StringBuilder;

    .line 101
    .line 102
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 103
    .line 104
    .line 105
    const-string v1, "IO error when scanning file "

    .line 106
    .line 107
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    invoke-direct {p2, v0, p1}, Lcom/sun/jersey/core/spi/scanning/ScannerException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 118
    .line 119
    .line 120
    throw p2

    .line 121
    :cond_2
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 122
    .line 123
    goto :goto_0

    .line 124
    :cond_3
    return-void
.end method


# virtual methods
.method public scan(Lcom/sun/jersey/core/spi/scanning/ScannerListener;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/spi/scanning/FilesScanner;->files:[Ljava/io/File;

    array-length v1, v0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_0

    aget-object v3, v0, v2

    .line 2
    invoke-direct {p0, v3, p1}, Lcom/sun/jersey/core/spi/scanning/FilesScanner;->scan(Ljava/io/File;Lcom/sun/jersey/core/spi/scanning/ScannerListener;)V

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method
