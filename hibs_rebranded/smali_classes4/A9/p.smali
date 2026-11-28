.class public LA9/p;
.super LA9/b;
.source "SourceFile"


# static fields
.field public static a:LA9/k;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, LA9/b;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static a()LA9/k;
    .locals 1

    .line 1
    sget-object v0, LA9/p;->a:LA9/k;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, LA9/p;

    .line 6
    .line 7
    invoke-direct {v0}, LA9/p;-><init>()V

    .line 8
    .line 9
    .line 10
    sput-object v0, LA9/p;->a:LA9/k;

    .line 11
    .line 12
    :cond_0
    sget-object v0, LA9/p;->a:LA9/k;

    .line 13
    .line 14
    return-object v0
.end method


# virtual methods
.method public H1(Ljava/net/URL;)Ljava/nio/charset/Charset;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/io/BufferedInputStream;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/net/URL;->openStream()Ljava/io/InputStream;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-direct {v0, p1}, Ljava/io/BufferedInputStream;-><init>(Ljava/io/InputStream;)V

    .line 8
    .line 9
    .line 10
    const p1, 0x7fffffff

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, v0, p1}, LA9/p;->x2(Ljava/io/InputStream;I)Ljava/nio/charset/Charset;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {v0}, Ljava/io/BufferedInputStream;->close()V

    .line 18
    .line 19
    .line 20
    return-object p1
.end method

.method public x2(Ljava/io/InputStream;I)Ljava/nio/charset/Charset;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 p2, 0x4

    .line 2
    new-array v0, p2, [B

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    invoke-virtual {p1, v0, v1, p2}, Ljava/io/InputStream;->read([BII)I

    .line 6
    .line 7
    .line 8
    aget-byte p1, v0, v1

    .line 9
    .line 10
    const/4 p2, 0x2

    .line 11
    const/4 v1, -0x1

    .line 12
    const/4 v2, -0x2

    .line 13
    const/4 v3, 0x1

    .line 14
    if-nez p1, :cond_0

    .line 15
    .line 16
    aget-byte v4, v0, v3

    .line 17
    .line 18
    if-nez v4, :cond_0

    .line 19
    .line 20
    aget-byte v4, v0, p2

    .line 21
    .line 22
    if-ne v4, v2, :cond_0

    .line 23
    .line 24
    if-ne v4, v1, :cond_0

    .line 25
    .line 26
    const-string p1, "UTF-32BE"

    .line 27
    .line 28
    invoke-static {p1}, Ljava/nio/charset/Charset;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    return-object p1

    .line 33
    :cond_0
    if-ne p1, v1, :cond_1

    .line 34
    .line 35
    aget-byte v4, v0, v3

    .line 36
    .line 37
    if-ne v4, v2, :cond_1

    .line 38
    .line 39
    aget-byte v4, v0, p2

    .line 40
    .line 41
    if-nez v4, :cond_1

    .line 42
    .line 43
    if-nez v4, :cond_1

    .line 44
    .line 45
    const-string p1, "UTF-32LE"

    .line 46
    .line 47
    invoke-static {p1}, Ljava/nio/charset/Charset;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    return-object p1

    .line 52
    :cond_1
    const/16 v4, -0x11

    .line 53
    .line 54
    if-ne p1, v4, :cond_2

    .line 55
    .line 56
    aget-byte v4, v0, v3

    .line 57
    .line 58
    const/16 v5, -0x45

    .line 59
    .line 60
    if-ne v4, v5, :cond_2

    .line 61
    .line 62
    aget-byte v4, v0, p2

    .line 63
    .line 64
    const/16 v5, -0x41

    .line 65
    .line 66
    if-ne v4, v5, :cond_2

    .line 67
    .line 68
    const-string p1, "UTF-8"

    .line 69
    .line 70
    invoke-static {p1}, Ljava/nio/charset/Charset;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    return-object p1

    .line 75
    :cond_2
    if-ne p1, v1, :cond_3

    .line 76
    .line 77
    aget-byte v4, v0, v3

    .line 78
    .line 79
    if-ne v4, v2, :cond_3

    .line 80
    .line 81
    const-string p1, "UTF-16LE"

    .line 82
    .line 83
    invoke-static {p1}, Ljava/nio/charset/Charset;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    return-object p1

    .line 88
    :cond_3
    if-ne p1, v2, :cond_4

    .line 89
    .line 90
    aget-byte v4, v0, v3

    .line 91
    .line 92
    if-ne v4, v1, :cond_4

    .line 93
    .line 94
    const-string p1, "UTF-16BE"

    .line 95
    .line 96
    invoke-static {p1}, Ljava/nio/charset/Charset;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    return-object p1

    .line 101
    :cond_4
    if-nez p1, :cond_5

    .line 102
    .line 103
    aget-byte p1, v0, v3

    .line 104
    .line 105
    if-nez p1, :cond_5

    .line 106
    .line 107
    aget-byte p1, v0, p2

    .line 108
    .line 109
    if-ne p1, v2, :cond_5

    .line 110
    .line 111
    const/4 p1, 0x3

    .line 112
    aget-byte p1, v0, p1

    .line 113
    .line 114
    if-ne p1, v1, :cond_5

    .line 115
    .line 116
    const-string p1, "UCS-4"

    .line 117
    .line 118
    invoke-static {p1}, Ljava/nio/charset/Charset;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    return-object p1

    .line 123
    :cond_5
    invoke-static {}, LA9/q;->a()Ljava/nio/charset/Charset;

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    return-object p1
.end method
