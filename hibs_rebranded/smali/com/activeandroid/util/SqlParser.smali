.class public Lcom/activeandroid/util/SqlParser;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final STATE_COMMENT:I = 0x2

.field public static final STATE_COMMENT_BLOCK:I = 0x3

.field public static final STATE_NONE:I = 0x0

.field public static final STATE_STRING:I = 0x1


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static isNewLine(C)Z
    .locals 1

    const/16 v0, 0xd

    if-eq p0, v0, :cond_1

    const/16 v0, 0xa

    if-ne p0, v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 p0, 0x1

    :goto_1
    return p0
.end method

.method private static isWhitespace(C)Z
    .locals 1

    const/16 v0, 0xd

    if-eq p0, v0, :cond_1

    const/16 v0, 0xa

    if-eq p0, v0, :cond_1

    const/16 v0, 0x9

    if-eq p0, v0, :cond_1

    const/16 v0, 0x20

    if-ne p0, v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 p0, 0x1

    :goto_1
    return p0
.end method

.method public static parse(Ljava/io/InputStream;)Ljava/util/List;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/io/InputStream;",
            ")",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/io/BufferedInputStream;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Ljava/io/BufferedInputStream;-><init>(Ljava/io/InputStream;)V

    .line 4
    .line 5
    .line 6
    new-instance p0, Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 9
    .line 10
    .line 11
    new-instance v1, Ljava/lang/StringBuffer;

    .line 12
    .line 13
    invoke-direct {v1}, Ljava/lang/StringBuffer;-><init>()V

    .line 14
    .line 15
    .line 16
    :try_start_0
    new-instance v2, Lcom/activeandroid/util/Tokenizer;

    .line 17
    .line 18
    invoke-direct {v2, v0}, Lcom/activeandroid/util/Tokenizer;-><init>(Ljava/io/InputStream;)V

    .line 19
    .line 20
    .line 21
    const/4 v3, 0x0

    .line 22
    :goto_0
    const/4 v4, 0x0

    .line 23
    :cond_0
    :goto_1
    invoke-virtual {v2}, Lcom/activeandroid/util/Tokenizer;->hasNext()Z

    .line 24
    .line 25
    .line 26
    move-result v5

    .line 27
    if-eqz v5, :cond_a

    .line 28
    .line 29
    invoke-virtual {v2}, Lcom/activeandroid/util/Tokenizer;->next()I

    .line 30
    .line 31
    .line 32
    move-result v5

    .line 33
    int-to-char v5, v5

    .line 34
    const/4 v6, 0x3

    .line 35
    if-ne v4, v6, :cond_1

    .line 36
    .line 37
    const-string v5, "*/"

    .line 38
    .line 39
    invoke-virtual {v2, v5}, Lcom/activeandroid/util/Tokenizer;->skip(Ljava/lang/String;)Z

    .line 40
    .line 41
    .line 42
    move-result v5

    .line 43
    if-eqz v5, :cond_0

    .line 44
    .line 45
    :goto_2
    goto :goto_0

    .line 46
    :catchall_0
    move-exception p0

    .line 47
    goto/16 :goto_4

    .line 48
    .line 49
    :cond_1
    const/4 v7, 0x2

    .line 50
    if-ne v4, v7, :cond_2

    .line 51
    .line 52
    invoke-static {v5}, Lcom/activeandroid/util/SqlParser;->isNewLine(C)Z

    .line 53
    .line 54
    .line 55
    move-result v5

    .line 56
    if-eqz v5, :cond_0

    .line 57
    .line 58
    goto :goto_2

    .line 59
    :cond_2
    if-nez v4, :cond_3

    .line 60
    .line 61
    const-string v8, "/*"

    .line 62
    .line 63
    invoke-virtual {v2, v8}, Lcom/activeandroid/util/Tokenizer;->skip(Ljava/lang/String;)Z

    .line 64
    .line 65
    .line 66
    move-result v8

    .line 67
    if-eqz v8, :cond_3

    .line 68
    .line 69
    const/4 v4, 0x3

    .line 70
    goto :goto_1

    .line 71
    :cond_3
    if-nez v4, :cond_4

    .line 72
    .line 73
    const-string v6, "--"

    .line 74
    .line 75
    invoke-virtual {v2, v6}, Lcom/activeandroid/util/Tokenizer;->skip(Ljava/lang/String;)Z

    .line 76
    .line 77
    .line 78
    move-result v6

    .line 79
    if-eqz v6, :cond_4

    .line 80
    .line 81
    const/4 v4, 0x2

    .line 82
    goto :goto_1

    .line 83
    :cond_4
    if-nez v4, :cond_5

    .line 84
    .line 85
    const/16 v6, 0x3b

    .line 86
    .line 87
    if-ne v5, v6, :cond_5

    .line 88
    .line 89
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v5

    .line 93
    invoke-virtual {v5}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v5

    .line 97
    invoke-interface {p0, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 98
    .line 99
    .line 100
    invoke-virtual {v1, v3}, Ljava/lang/StringBuffer;->setLength(I)V

    .line 101
    .line 102
    .line 103
    goto :goto_1

    .line 104
    :cond_5
    const/16 v6, 0x27

    .line 105
    .line 106
    const/4 v7, 0x1

    .line 107
    if-nez v4, :cond_6

    .line 108
    .line 109
    if-ne v5, v6, :cond_6

    .line 110
    .line 111
    const/4 v4, 0x1

    .line 112
    goto :goto_3

    .line 113
    :cond_6
    if-ne v4, v7, :cond_7

    .line 114
    .line 115
    if-ne v5, v6, :cond_7

    .line 116
    .line 117
    const/4 v4, 0x0

    .line 118
    :cond_7
    :goto_3
    if-eqz v4, :cond_8

    .line 119
    .line 120
    if-ne v4, v7, :cond_0

    .line 121
    .line 122
    :cond_8
    if-nez v4, :cond_9

    .line 123
    .line 124
    invoke-static {v5}, Lcom/activeandroid/util/SqlParser;->isWhitespace(C)Z

    .line 125
    .line 126
    .line 127
    move-result v6

    .line 128
    if-eqz v6, :cond_9

    .line 129
    .line 130
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->length()I

    .line 131
    .line 132
    .line 133
    move-result v5

    .line 134
    if-lez v5, :cond_0

    .line 135
    .line 136
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->length()I

    .line 137
    .line 138
    .line 139
    move-result v5

    .line 140
    sub-int/2addr v5, v7

    .line 141
    invoke-virtual {v1, v5}, Ljava/lang/StringBuffer;->charAt(I)C

    .line 142
    .line 143
    .line 144
    move-result v5

    .line 145
    const/16 v6, 0x20

    .line 146
    .line 147
    if-eq v5, v6, :cond_0

    .line 148
    .line 149
    invoke-virtual {v1, v6}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 150
    .line 151
    .line 152
    goto/16 :goto_1

    .line 153
    .line 154
    :cond_9
    invoke-virtual {v1, v5}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 155
    .line 156
    .line 157
    goto/16 :goto_1

    .line 158
    .line 159
    :cond_a
    invoke-static {v0}, Lcom/activeandroid/util/IOUtils;->closeQuietly(Ljava/io/Closeable;)V

    .line 160
    .line 161
    .line 162
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->length()I

    .line 163
    .line 164
    .line 165
    move-result v0

    .line 166
    if-lez v0, :cond_b

    .line 167
    .line 168
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object v0

    .line 172
    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object v0

    .line 176
    invoke-interface {p0, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 177
    .line 178
    .line 179
    :cond_b
    return-object p0

    .line 180
    :goto_4
    invoke-static {v0}, Lcom/activeandroid/util/IOUtils;->closeQuietly(Ljava/io/Closeable;)V

    .line 181
    .line 182
    .line 183
    throw p0
.end method
