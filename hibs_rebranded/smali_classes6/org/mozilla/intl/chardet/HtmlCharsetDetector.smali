.class public Lorg/mozilla/intl/chardet/HtmlCharsetDetector;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static found:Z = false


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static main([Ljava/lang/String;)V
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    array-length v0, p0

    .line 2
    const/4 v1, 0x2

    .line 3
    const/4 v2, 0x1

    .line 4
    if-eq v0, v2, :cond_0

    .line 5
    .line 6
    array-length v0, p0

    .line 7
    if-eq v0, v1, :cond_0

    .line 8
    .line 9
    sget-object p0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 10
    .line 11
    const-string v0, "Usage: HtmlCharsetDetector <url> [<languageHint>]"

    .line 12
    .line 13
    invoke-virtual {p0, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, ""

    .line 17
    .line 18
    invoke-virtual {p0, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "Where <url> is http://..."

    .line 22
    .line 23
    invoke-virtual {p0, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string v0, "For optional <languageHint>. Use following..."

    .line 27
    .line 28
    invoke-virtual {p0, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    const-string v0, "\t\t1 => Japanese"

    .line 32
    .line 33
    invoke-virtual {p0, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    const-string v0, "\t\t2 => Chinese"

    .line 37
    .line 38
    invoke-virtual {p0, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    const-string v0, "\t\t3 => Simplified Chinese"

    .line 42
    .line 43
    invoke-virtual {p0, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    const-string v0, "\t\t4 => Traditional Chinese"

    .line 47
    .line 48
    invoke-virtual {p0, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    const-string v0, "\t\t5 => Korean"

    .line 52
    .line 53
    invoke-virtual {p0, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    const-string v0, "\t\t6 => Dont know (default)"

    .line 57
    .line 58
    invoke-virtual {p0, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    return-void

    .line 62
    :cond_0
    array-length v0, p0

    .line 63
    const/4 v3, 0x0

    .line 64
    if-ne v0, v1, :cond_1

    .line 65
    .line 66
    aget-object v0, p0, v2

    .line 67
    .line 68
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    goto :goto_0

    .line 73
    :cond_1
    const/4 v0, 0x0

    .line 74
    :goto_0
    new-instance v1, Lorg/mozilla/intl/chardet/nsDetector;

    .line 75
    .line 76
    invoke-direct {v1, v0}, Lorg/mozilla/intl/chardet/nsDetector;-><init>(I)V

    .line 77
    .line 78
    .line 79
    new-instance v0, Lorg/mozilla/intl/chardet/HtmlCharsetDetector$1;

    .line 80
    .line 81
    invoke-direct {v0}, Lorg/mozilla/intl/chardet/HtmlCharsetDetector$1;-><init>()V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v1, v0}, Lorg/mozilla/intl/chardet/nsDetector;->Init(Lorg/mozilla/intl/chardet/nsICharsetDetectionObserver;)V

    .line 85
    .line 86
    .line 87
    new-instance v0, Ljava/net/URL;

    .line 88
    .line 89
    aget-object p0, p0, v3

    .line 90
    .line 91
    invoke-direct {v0, p0}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    new-instance p0, Ljava/io/BufferedInputStream;

    .line 95
    .line 96
    invoke-virtual {v0}, Ljava/net/URL;->openStream()Ljava/io/InputStream;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    invoke-direct {p0, v0}, Ljava/io/BufferedInputStream;-><init>(Ljava/io/InputStream;)V

    .line 101
    .line 102
    .line 103
    const/16 v0, 0x400

    .line 104
    .line 105
    new-array v4, v0, [B

    .line 106
    .line 107
    const/4 v5, 0x1

    .line 108
    const/4 v6, 0x0

    .line 109
    :cond_2
    :goto_1
    invoke-virtual {p0, v4, v3, v0}, Ljava/io/BufferedInputStream;->read([BII)I

    .line 110
    .line 111
    .line 112
    move-result v7

    .line 113
    const/4 v8, -0x1

    .line 114
    if-eq v7, v8, :cond_4

    .line 115
    .line 116
    if-eqz v5, :cond_3

    .line 117
    .line 118
    invoke-virtual {v1, v4, v7}, Lorg/mozilla/intl/chardet/nsDetector;->isAscii([BI)Z

    .line 119
    .line 120
    .line 121
    move-result v5

    .line 122
    :cond_3
    if-nez v5, :cond_2

    .line 123
    .line 124
    if-nez v6, :cond_2

    .line 125
    .line 126
    invoke-virtual {v1, v4, v7, v3}, Lorg/mozilla/intl/chardet/nsDetector;->DoIt([BIZ)Z

    .line 127
    .line 128
    .line 129
    move-result v6

    .line 130
    goto :goto_1

    .line 131
    :cond_4
    invoke-virtual {v1}, Lorg/mozilla/intl/chardet/nsPSMDetector;->DataEnd()V

    .line 132
    .line 133
    .line 134
    if-eqz v5, :cond_5

    .line 135
    .line 136
    sget-object p0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 137
    .line 138
    const-string v0, "CHARSET = ASCII"

    .line 139
    .line 140
    invoke-virtual {p0, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    sput-boolean v2, Lorg/mozilla/intl/chardet/HtmlCharsetDetector;->found:Z

    .line 144
    .line 145
    :cond_5
    sget-boolean p0, Lorg/mozilla/intl/chardet/HtmlCharsetDetector;->found:Z

    .line 146
    .line 147
    if-nez p0, :cond_6

    .line 148
    .line 149
    invoke-virtual {v1}, Lorg/mozilla/intl/chardet/nsPSMDetector;->getProbableCharsets()[Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object p0

    .line 153
    :goto_2
    array-length v0, p0

    .line 154
    if-ge v3, v0, :cond_6

    .line 155
    .line 156
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 157
    .line 158
    new-instance v1, Ljava/lang/StringBuilder;

    .line 159
    .line 160
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 161
    .line 162
    .line 163
    const-string v2, "Probable Charset = "

    .line 164
    .line 165
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 166
    .line 167
    .line 168
    aget-object v2, p0, v3

    .line 169
    .line 170
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 171
    .line 172
    .line 173
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object v1

    .line 177
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 178
    .line 179
    .line 180
    add-int/lit8 v3, v3, 0x1

    .line 181
    .line 182
    goto :goto_2

    .line 183
    :cond_6
    return-void
.end method
