.class public Lvd/i;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:Z

.field public b:Ljava/lang/String;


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
    iput-boolean v0, p0, Lvd/i;->a:Z

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-object v0, p0, Lvd/i;->b:Ljava/lang/String;

    .line 9
    .line 10
    return-void
.end method

.method public static synthetic a(Lvd/i;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    iput-object p1, p0, Lvd/i;->b:Ljava/lang/String;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic b(Lvd/i;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lvd/i;->a:Z

    .line 2
    .line 3
    return p1
.end method


# virtual methods
.method public c(Ljava/io/File;IZ)Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/FileNotFoundException;,
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Lorg/mozilla/intl/chardet/nsDetector;

    .line 2
    .line 3
    invoke-direct {v0, p2}, Lorg/mozilla/intl/chardet/nsDetector;-><init>(I)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1, v0, p3}, Lvd/i;->d(Ljava/io/File;Lorg/mozilla/intl/chardet/nsDetector;Z)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public d(Ljava/io/File;Lorg/mozilla/intl/chardet/nsDetector;Z)Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/FileNotFoundException;,
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/io/FileInputStream;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0, p2, p3}, Lvd/i;->f(Ljava/io/InputStream;Lorg/mozilla/intl/chardet/nsDetector;Z)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public e(Ljava/io/File;Z)Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/FileNotFoundException;,
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Lorg/mozilla/intl/chardet/nsDetector;

    .line 2
    .line 3
    invoke-direct {v0}, Lorg/mozilla/intl/chardet/nsDetector;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1, v0, p2}, Lvd/i;->d(Ljava/io/File;Lorg/mozilla/intl/chardet/nsDetector;Z)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public f(Ljava/io/InputStream;Lorg/mozilla/intl/chardet/nsDetector;Z)Ljava/lang/String;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Lvd/i$a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lvd/i$a;-><init>(Lvd/i;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p2, v0}, Lorg/mozilla/intl/chardet/nsDetector;->Init(Lorg/mozilla/intl/chardet/nsICharsetDetectionObserver;)V

    .line 7
    .line 8
    .line 9
    const/16 v0, 0x400

    .line 10
    .line 11
    new-array v1, v0, [B

    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    const/4 v3, 0x0

    .line 15
    :cond_0
    invoke-virtual {p1, v1, v2, v0}, Ljava/io/InputStream;->read([BII)I

    .line 16
    .line 17
    .line 18
    move-result v4

    .line 19
    const/4 v5, -0x1

    .line 20
    if-eq v4, v5, :cond_2

    .line 21
    .line 22
    invoke-virtual {p2, v1, v4}, Lorg/mozilla/intl/chardet/nsDetector;->isAscii([BI)Z

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    if-eqz v3, :cond_1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    invoke-virtual {p2, v1, v4, v2}, Lorg/mozilla/intl/chardet/nsDetector;->DoIt([BIZ)Z

    .line 30
    .line 31
    .line 32
    move-result v4

    .line 33
    if-eqz v4, :cond_0

    .line 34
    .line 35
    :cond_2
    :goto_0
    if-eqz p3, :cond_3

    .line 36
    .line 37
    invoke-virtual {p1}, Ljava/io/InputStream;->close()V

    .line 38
    .line 39
    .line 40
    :cond_3
    invoke-virtual {p2}, Lorg/mozilla/intl/chardet/nsPSMDetector;->DataEnd()V

    .line 41
    .line 42
    .line 43
    if-eqz v3, :cond_4

    .line 44
    .line 45
    const-string p1, "ASCII"

    .line 46
    .line 47
    iput-object p1, p0, Lvd/i;->b:Ljava/lang/String;

    .line 48
    .line 49
    const/4 p1, 0x1

    .line 50
    iput-boolean p1, p0, Lvd/i;->a:Z

    .line 51
    .line 52
    :cond_4
    iget-boolean p1, p0, Lvd/i;->a:Z

    .line 53
    .line 54
    if-nez p1, :cond_8

    .line 55
    .line 56
    invoke-virtual {p2}, Lorg/mozilla/intl/chardet/nsPSMDetector;->getProbableCharsets()[Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    :goto_1
    array-length p2, p1

    .line 61
    if-ge v2, p2, :cond_6

    .line 62
    .line 63
    if-nez v2, :cond_5

    .line 64
    .line 65
    aget-object p2, p1, v2

    .line 66
    .line 67
    iput-object p2, p0, Lvd/i;->b:Ljava/lang/String;

    .line 68
    .line 69
    goto :goto_2

    .line 70
    :cond_5
    new-instance p2, Ljava/lang/StringBuilder;

    .line 71
    .line 72
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 73
    .line 74
    .line 75
    iget-object p3, p0, Lvd/i;->b:Ljava/lang/String;

    .line 76
    .line 77
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    const-string p3, ","

    .line 81
    .line 82
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    aget-object p3, p1, v2

    .line 86
    .line 87
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object p2

    .line 94
    iput-object p2, p0, Lvd/i;->b:Ljava/lang/String;

    .line 95
    .line 96
    :goto_2
    add-int/lit8 v2, v2, 0x1

    .line 97
    .line 98
    goto :goto_1

    .line 99
    :cond_6
    array-length p1, p1

    .line 100
    if-lez p1, :cond_7

    .line 101
    .line 102
    iget-object p1, p0, Lvd/i;->b:Ljava/lang/String;

    .line 103
    .line 104
    return-object p1

    .line 105
    :cond_7
    const/4 p1, 0x0

    .line 106
    return-object p1

    .line 107
    :cond_8
    iget-object p1, p0, Lvd/i;->b:Ljava/lang/String;

    .line 108
    .line 109
    return-object p1
.end method

.method public g(Ljava/io/InputStream;Z)Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Lorg/mozilla/intl/chardet/nsDetector;

    .line 2
    .line 3
    invoke-direct {v0}, Lorg/mozilla/intl/chardet/nsDetector;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1, v0, p2}, Lvd/i;->f(Ljava/io/InputStream;Lorg/mozilla/intl/chardet/nsDetector;Z)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method
