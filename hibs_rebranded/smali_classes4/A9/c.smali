.class public LA9/c;
.super LA9/b;
.source "SourceFile"

# interfaces
.implements LA9/k;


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
    invoke-virtual {p0, v0, p1}, LA9/c;->x2(Ljava/io/InputStream;I)Ljava/nio/charset/Charset;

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
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string p2, "UCS-4BE"

    .line 2
    .line 3
    const-string v0, "utf-8"

    .line 4
    .line 5
    const-string v1, "UCS-4LE"

    .line 6
    .line 7
    invoke-static {}, LA9/q;->a()Ljava/nio/charset/Charset;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-virtual {p1}, Ljava/io/InputStream;->read()I

    .line 12
    .line 13
    .line 14
    move-result v3

    .line 15
    const/16 v4, 0xff

    .line 16
    .line 17
    const/16 v5, 0xfe

    .line 18
    .line 19
    const-string v6, "UCS-4"

    .line 20
    .line 21
    if-eqz v3, :cond_b

    .line 22
    .line 23
    const/16 p2, 0xef

    .line 24
    .line 25
    if-eq v3, p2, :cond_8

    .line 26
    .line 27
    if-eq v3, v5, :cond_4

    .line 28
    .line 29
    if-eq v3, v4, :cond_0

    .line 30
    .line 31
    return-object v2

    .line 32
    :cond_0
    invoke-virtual {p1}, Ljava/io/InputStream;->read()I

    .line 33
    .line 34
    .line 35
    move-result p2

    .line 36
    if-eq p2, v5, :cond_1

    .line 37
    .line 38
    return-object v2

    .line 39
    :cond_1
    invoke-virtual {p1}, Ljava/io/InputStream;->read()I

    .line 40
    .line 41
    .line 42
    move-result p2

    .line 43
    const-string v0, "UTF-16LE"

    .line 44
    .line 45
    if-eqz p2, :cond_2

    .line 46
    .line 47
    :try_start_0
    invoke-static {v0}, Ljava/nio/charset/Charset;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    .line 48
    .line 49
    .line 50
    move-result-object p1
    :try_end_0
    .catch Ljava/nio/charset/UnsupportedCharsetException; {:try_start_0 .. :try_end_0} :catch_0

    .line 51
    goto :goto_0

    .line 52
    :catch_0
    invoke-static {v0}, LA9/r;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    :goto_0
    return-object p1

    .line 57
    :cond_2
    invoke-virtual {p1}, Ljava/io/InputStream;->read()I

    .line 58
    .line 59
    .line 60
    move-result p1

    .line 61
    if-eqz p1, :cond_3

    .line 62
    .line 63
    :try_start_1
    invoke-static {v0}, Ljava/nio/charset/Charset;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    .line 64
    .line 65
    .line 66
    move-result-object p1
    :try_end_1
    .catch Ljava/nio/charset/UnsupportedCharsetException; {:try_start_1 .. :try_end_1} :catch_1

    .line 67
    goto :goto_1

    .line 68
    :catch_1
    invoke-static {v0}, LA9/r;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    :goto_1
    return-object p1

    .line 73
    :cond_3
    :try_start_2
    invoke-static {v1}, Ljava/nio/charset/Charset;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    .line 74
    .line 75
    .line 76
    move-result-object p1
    :try_end_2
    .catch Ljava/nio/charset/UnsupportedCharsetException; {:try_start_2 .. :try_end_2} :catch_2

    .line 77
    goto :goto_2

    .line 78
    :catch_2
    invoke-static {v1}, LA9/r;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    :goto_2
    return-object p1

    .line 83
    :cond_4
    invoke-virtual {p1}, Ljava/io/InputStream;->read()I

    .line 84
    .line 85
    .line 86
    move-result p2

    .line 87
    if-eq p2, v4, :cond_5

    .line 88
    .line 89
    return-object v2

    .line 90
    :cond_5
    invoke-virtual {p1}, Ljava/io/InputStream;->read()I

    .line 91
    .line 92
    .line 93
    move-result p2

    .line 94
    const-string v0, "UTF-16BE"

    .line 95
    .line 96
    if-eqz p2, :cond_6

    .line 97
    .line 98
    :try_start_3
    invoke-static {v0}, Ljava/nio/charset/Charset;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    .line 99
    .line 100
    .line 101
    move-result-object p1
    :try_end_3
    .catch Ljava/nio/charset/UnsupportedCharsetException; {:try_start_3 .. :try_end_3} :catch_3

    .line 102
    goto :goto_3

    .line 103
    :catch_3
    invoke-static {v0}, LA9/r;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    :goto_3
    return-object p1

    .line 108
    :cond_6
    invoke-virtual {p1}, Ljava/io/InputStream;->read()I

    .line 109
    .line 110
    .line 111
    move-result p1

    .line 112
    if-eqz p1, :cond_7

    .line 113
    .line 114
    :try_start_4
    invoke-static {v0}, Ljava/nio/charset/Charset;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    .line 115
    .line 116
    .line 117
    move-result-object p1
    :try_end_4
    .catch Ljava/nio/charset/UnsupportedCharsetException; {:try_start_4 .. :try_end_4} :catch_4

    .line 118
    goto :goto_4

    .line 119
    :catch_4
    invoke-static {v0}, LA9/r;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    :goto_4
    return-object p1

    .line 124
    :cond_7
    :try_start_5
    invoke-static {v6}, Ljava/nio/charset/Charset;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    .line 125
    .line 126
    .line 127
    move-result-object p1
    :try_end_5
    .catch Ljava/nio/charset/UnsupportedCharsetException; {:try_start_5 .. :try_end_5} :catch_5

    .line 128
    goto :goto_5

    .line 129
    :catch_5
    invoke-static {v6}, LA9/r;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    .line 130
    .line 131
    .line 132
    move-result-object p1

    .line 133
    :goto_5
    return-object p1

    .line 134
    :cond_8
    invoke-virtual {p1}, Ljava/io/InputStream;->read()I

    .line 135
    .line 136
    .line 137
    move-result p2

    .line 138
    const/16 v1, 0xbb

    .line 139
    .line 140
    if-eq p2, v1, :cond_9

    .line 141
    .line 142
    return-object v2

    .line 143
    :cond_9
    invoke-virtual {p1}, Ljava/io/InputStream;->read()I

    .line 144
    .line 145
    .line 146
    move-result p1

    .line 147
    const/16 p2, 0xbf

    .line 148
    .line 149
    if-eq p1, p2, :cond_a

    .line 150
    .line 151
    return-object v2

    .line 152
    :cond_a
    :try_start_6
    invoke-static {v0}, Ljava/nio/charset/Charset;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    .line 153
    .line 154
    .line 155
    move-result-object p1
    :try_end_6
    .catch Ljava/nio/charset/UnsupportedCharsetException; {:try_start_6 .. :try_end_6} :catch_6

    .line 156
    goto :goto_6

    .line 157
    :catch_6
    invoke-static {v0}, LA9/r;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    .line 158
    .line 159
    .line 160
    move-result-object p1

    .line 161
    :goto_6
    return-object p1

    .line 162
    :cond_b
    invoke-virtual {p1}, Ljava/io/InputStream;->read()I

    .line 163
    .line 164
    .line 165
    move-result v0

    .line 166
    if-eqz v0, :cond_c

    .line 167
    .line 168
    return-object v2

    .line 169
    :cond_c
    invoke-virtual {p1}, Ljava/io/InputStream;->read()I

    .line 170
    .line 171
    .line 172
    move-result p1

    .line 173
    if-eq p1, v5, :cond_e

    .line 174
    .line 175
    if-eq p1, v4, :cond_d

    .line 176
    .line 177
    return-object v2

    .line 178
    :cond_d
    :try_start_7
    invoke-static {v6}, Ljava/nio/charset/Charset;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    .line 179
    .line 180
    .line 181
    move-result-object p1
    :try_end_7
    .catch Ljava/nio/charset/UnsupportedCharsetException; {:try_start_7 .. :try_end_7} :catch_7

    .line 182
    goto :goto_7

    .line 183
    :catch_7
    invoke-static {v6}, LA9/r;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    .line 184
    .line 185
    .line 186
    move-result-object p1

    .line 187
    :goto_7
    return-object p1

    .line 188
    :cond_e
    :try_start_8
    invoke-static {p2}, Ljava/nio/charset/Charset;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    .line 189
    .line 190
    .line 191
    move-result-object p1
    :try_end_8
    .catch Ljava/nio/charset/UnsupportedCharsetException; {:try_start_8 .. :try_end_8} :catch_8

    .line 192
    goto :goto_8

    .line 193
    :catch_8
    invoke-static {p2}, LA9/r;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    .line 194
    .line 195
    .line 196
    move-result-object p1

    .line 197
    :goto_8
    return-object p1
.end method
