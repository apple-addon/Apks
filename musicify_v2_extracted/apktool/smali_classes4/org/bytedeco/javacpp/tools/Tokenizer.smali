.class Lorg/bytedeco/javacpp/tools/Tokenizer;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/io/Closeable;


# instance fields
.field buffer:Ljava/lang/StringBuilder;

.field file:Ljava/io/File;

.field lastChar:I

.field lineNumber:I

.field lineSeparator:Ljava/lang/String;

.field reader:Ljava/io/Reader;

.field text:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/io/File;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    const/4 v0, 0x0

    .line 22
    invoke-direct {p0, p1, v0}, Lorg/bytedeco/javacpp/tools/Tokenizer;-><init>(Ljava/io/File;Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Ljava/io/File;Ljava/lang/String;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 23
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 24
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Tokenizer;->file:Ljava/io/File;

    .line 25
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Tokenizer;->text:Ljava/lang/String;

    .line 26
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Tokenizer;->reader:Ljava/io/Reader;

    .line 27
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Tokenizer;->lineSeparator:Ljava/lang/String;

    const/4 v0, -0x1

    .line 28
    iput v0, p0, Lorg/bytedeco/javacpp/tools/Tokenizer;->lastChar:I

    const/4 v0, 0x1

    iput v0, p0, Lorg/bytedeco/javacpp/tools/Tokenizer;->lineNumber:I

    .line 29
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    iput-object v1, p0, Lorg/bytedeco/javacpp/tools/Tokenizer;->buffer:Ljava/lang/StringBuilder;

    .line 30
    iput-object p1, p0, Lorg/bytedeco/javacpp/tools/Tokenizer;->file:Ljava/io/File;

    .line 31
    new-instance v1, Ljava/io/FileInputStream;

    invoke-direct {v1, p1}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V

    .line 32
    new-instance p1, Ljava/io/BufferedReader;

    new-instance v2, Ljava/io/InputStreamReader;

    if-eqz p2, :cond_0

    invoke-direct {v2, v1, p2}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    invoke-direct {v2, v1}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;)V

    :goto_0
    invoke-direct {p1, v2}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V

    iput-object p1, p0, Lorg/bytedeco/javacpp/tools/Tokenizer;->reader:Ljava/io/Reader;

    .line 33
    invoke-virtual {p1, v0}, Ljava/io/Reader;->mark(I)V

    .line 34
    iget-object p1, p0, Lorg/bytedeco/javacpp/tools/Tokenizer;->reader:Ljava/io/Reader;

    invoke-virtual {p1}, Ljava/io/Reader;->read()I

    move-result p1

    const p2, 0xfeff

    if-eq p1, p2, :cond_1

    .line 35
    iget-object p0, p0, Lorg/bytedeco/javacpp/tools/Tokenizer;->reader:Ljava/io/Reader;

    invoke-virtual {p0}, Ljava/io/Reader;->reset()V

    :cond_1
    return-void
.end method

.method public constructor <init>(Ljava/io/Reader;Ljava/io/File;I)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Tokenizer;->file:Ljava/io/File;

    .line 3
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Tokenizer;->text:Ljava/lang/String;

    .line 4
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Tokenizer;->reader:Ljava/io/Reader;

    .line 5
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Tokenizer;->lineSeparator:Ljava/lang/String;

    const/4 v0, -0x1

    .line 6
    iput v0, p0, Lorg/bytedeco/javacpp/tools/Tokenizer;->lastChar:I

    const/4 v0, 0x1

    iput v0, p0, Lorg/bytedeco/javacpp/tools/Tokenizer;->lineNumber:I

    .line 7
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Tokenizer;->buffer:Ljava/lang/StringBuilder;

    .line 8
    iput-object p1, p0, Lorg/bytedeco/javacpp/tools/Tokenizer;->reader:Ljava/io/Reader;

    .line 9
    iput-object p2, p0, Lorg/bytedeco/javacpp/tools/Tokenizer;->file:Ljava/io/File;

    .line 10
    iput p3, p0, Lorg/bytedeco/javacpp/tools/Tokenizer;->lineNumber:I

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/io/File;I)V
    .locals 1

    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 12
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Tokenizer;->file:Ljava/io/File;

    .line 13
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Tokenizer;->text:Ljava/lang/String;

    .line 14
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Tokenizer;->reader:Ljava/io/Reader;

    .line 15
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Tokenizer;->lineSeparator:Ljava/lang/String;

    const/4 v0, -0x1

    .line 16
    iput v0, p0, Lorg/bytedeco/javacpp/tools/Tokenizer;->lastChar:I

    const/4 v0, 0x1

    iput v0, p0, Lorg/bytedeco/javacpp/tools/Tokenizer;->lineNumber:I

    .line 17
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Tokenizer;->buffer:Ljava/lang/StringBuilder;

    .line 18
    iput-object p1, p0, Lorg/bytedeco/javacpp/tools/Tokenizer;->text:Ljava/lang/String;

    .line 19
    new-instance v0, Ljava/io/StringReader;

    invoke-direct {v0, p1}, Ljava/io/StringReader;-><init>(Ljava/lang/String;)V

    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Tokenizer;->reader:Ljava/io/Reader;

    .line 20
    iput-object p2, p0, Lorg/bytedeco/javacpp/tools/Tokenizer;->file:Ljava/io/File;

    .line 21
    iput p3, p0, Lorg/bytedeco/javacpp/tools/Tokenizer;->lineNumber:I

    return-void
.end method


# virtual methods
.method public close()V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lorg/bytedeco/javacpp/tools/Tokenizer;->reader:Ljava/io/Reader;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/io/Reader;->close()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public filterLines([Ljava/lang/String;Z)V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 7
    .line 8
    .line 9
    iget-object v1, p0, Lorg/bytedeco/javacpp/tools/Tokenizer;->reader:Ljava/io/Reader;

    .line 10
    .line 11
    instance-of v2, v1, Ljava/io/BufferedReader;

    .line 12
    .line 13
    if-eqz v2, :cond_1

    .line 14
    .line 15
    check-cast v1, Ljava/io/BufferedReader;

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_1
    new-instance v1, Ljava/io/BufferedReader;

    .line 19
    .line 20
    iget-object v2, p0, Lorg/bytedeco/javacpp/tools/Tokenizer;->reader:Ljava/io/Reader;

    .line 21
    .line 22
    invoke-direct {v1, v2}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V

    .line 23
    .line 24
    .line 25
    :cond_2
    :goto_0
    invoke-virtual {v1}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    if-eqz v2, :cond_7

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    :goto_1
    array-length v4, p1

    .line 33
    if-ge v3, v4, :cond_3

    .line 34
    .line 35
    aget-object v4, p1, v3

    .line 36
    .line 37
    invoke-virtual {v2, v4}, Ljava/lang/String;->matches(Ljava/lang/String;)Z

    .line 38
    .line 39
    .line 40
    move-result v4

    .line 41
    if-nez v4, :cond_3

    .line 42
    .line 43
    add-int/lit8 v3, v3, 0x2

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_3
    array-length v4, p1

    .line 47
    const-string v5, "\n"

    .line 48
    .line 49
    if-ge v3, v4, :cond_6

    .line 50
    .line 51
    if-nez p2, :cond_4

    .line 52
    .line 53
    invoke-virtual {v2, v5}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    :cond_4
    add-int/lit8 v2, v3, 0x1

    .line 61
    .line 62
    array-length v4, p1

    .line 63
    if-ge v2, v4, :cond_2

    .line 64
    .line 65
    invoke-virtual {v1}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v4

    .line 69
    if-eqz v4, :cond_2

    .line 70
    .line 71
    if-nez p2, :cond_5

    .line 72
    .line 73
    invoke-virtual {v4, v5}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v6

    .line 77
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    :cond_5
    aget-object v2, p1, v2

    .line 81
    .line 82
    invoke-virtual {v4, v2}, Ljava/lang/String;->matches(Ljava/lang/String;)Z

    .line 83
    .line 84
    .line 85
    move-result v2

    .line 86
    if-eqz v2, :cond_4

    .line 87
    .line 88
    goto :goto_0

    .line 89
    :cond_6
    if-eqz p2, :cond_2

    .line 90
    .line 91
    invoke-virtual {v2, v5}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v2

    .line 95
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    goto :goto_0

    .line 99
    :cond_7
    iget-object p1, p0, Lorg/bytedeco/javacpp/tools/Tokenizer;->reader:Ljava/io/Reader;

    .line 100
    .line 101
    invoke-virtual {p1}, Ljava/io/Reader;->close()V

    .line 102
    .line 103
    .line 104
    new-instance p1, Ljava/io/StringReader;

    .line 105
    .line 106
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object p2

    .line 110
    invoke-direct {p1, p2}, Ljava/io/StringReader;-><init>(Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    iput-object p1, p0, Lorg/bytedeco/javacpp/tools/Tokenizer;->reader:Ljava/io/Reader;

    .line 114
    .line 115
    return-void
.end method

.method public nextToken()Lorg/bytedeco/javacpp/tools/Token;
    .locals 19
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    new-instance v1, Lorg/bytedeco/javacpp/tools/Token;

    .line 4
    .line 5
    invoke-direct {v1}, Lorg/bytedeco/javacpp/tools/Token;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Tokenizer;->readChar()I

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    iget-object v3, v0, Lorg/bytedeco/javacpp/tools/Tokenizer;->buffer:Ljava/lang/StringBuilder;

    .line 13
    .line 14
    const/4 v4, 0x0

    .line 15
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 16
    .line 17
    .line 18
    invoke-static {v2}, Ljava/lang/Character;->isWhitespace(I)Z

    .line 19
    .line 20
    .line 21
    move-result v3

    .line 22
    const/4 v5, -0x1

    .line 23
    if-eqz v3, :cond_0

    .line 24
    .line 25
    iget-object v3, v0, Lorg/bytedeco/javacpp/tools/Tokenizer;->buffer:Ljava/lang/StringBuilder;

    .line 26
    .line 27
    int-to-char v2, v2

    .line 28
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    :goto_0
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Tokenizer;->readChar()I

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    if-eq v2, v5, :cond_0

    .line 36
    .line 37
    invoke-static {v2}, Ljava/lang/Character;->isWhitespace(I)Z

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    if-eqz v3, :cond_0

    .line 42
    .line 43
    iget-object v3, v0, Lorg/bytedeco/javacpp/tools/Tokenizer;->buffer:Ljava/lang/StringBuilder;

    .line 44
    .line 45
    int-to-char v2, v2

    .line 46
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_0
    iget-object v3, v0, Lorg/bytedeco/javacpp/tools/Tokenizer;->file:Ljava/io/File;

    .line 51
    .line 52
    iput-object v3, v1, Lorg/bytedeco/javacpp/tools/Token;->file:Ljava/io/File;

    .line 53
    .line 54
    iget-object v3, v0, Lorg/bytedeco/javacpp/tools/Tokenizer;->text:Ljava/lang/String;

    .line 55
    .line 56
    iput-object v3, v1, Lorg/bytedeco/javacpp/tools/Token;->text:Ljava/lang/String;

    .line 57
    .line 58
    iget v3, v0, Lorg/bytedeco/javacpp/tools/Tokenizer;->lineNumber:I

    .line 59
    .line 60
    iput v3, v1, Lorg/bytedeco/javacpp/tools/Token;->lineNumber:I

    .line 61
    .line 62
    iget-object v3, v0, Lorg/bytedeco/javacpp/tools/Tokenizer;->buffer:Ljava/lang/StringBuilder;

    .line 63
    .line 64
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    iput-object v3, v1, Lorg/bytedeco/javacpp/tools/Token;->spacing:Ljava/lang/String;

    .line 69
    .line 70
    iget-object v3, v0, Lorg/bytedeco/javacpp/tools/Tokenizer;->buffer:Ljava/lang/StringBuilder;

    .line 71
    .line 72
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 73
    .line 74
    .line 75
    invoke-static {v2}, Ljava/lang/Character;->isLetter(I)Z

    .line 76
    .line 77
    .line 78
    move-result v3

    .line 79
    const/16 v6, 0x5f

    .line 80
    .line 81
    if-nez v3, :cond_3d

    .line 82
    .line 83
    if-ne v2, v6, :cond_1

    .line 84
    .line 85
    goto/16 :goto_11

    .line 86
    .line 87
    :cond_1
    invoke-static {v2}, Ljava/lang/Character;->isDigit(I)Z

    .line 88
    .line 89
    .line 90
    move-result v3

    .line 91
    const/4 v6, 0x3

    .line 92
    const/16 v7, 0x2b

    .line 93
    .line 94
    const/16 v8, 0x78

    .line 95
    .line 96
    const/16 v9, 0x2d

    .line 97
    .line 98
    const/16 v10, 0x2e

    .line 99
    .line 100
    const/4 v11, 0x6

    .line 101
    const/4 v12, 0x1

    .line 102
    if-nez v3, :cond_23

    .line 103
    .line 104
    if-eq v2, v10, :cond_23

    .line 105
    .line 106
    if-eq v2, v9, :cond_23

    .line 107
    .line 108
    if-ne v2, v7, :cond_2

    .line 109
    .line 110
    goto/16 :goto_7

    .line 111
    .line 112
    :cond_2
    const/16 v3, 0x27

    .line 113
    .line 114
    const/16 v7, 0x5c

    .line 115
    .line 116
    if-ne v2, v3, :cond_8

    .line 117
    .line 118
    iput v12, v1, Lorg/bytedeco/javacpp/tools/Token;->type:I

    .line 119
    .line 120
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Tokenizer;->readChar()I

    .line 121
    .line 122
    .line 123
    move-result v2

    .line 124
    if-ne v2, v7, :cond_4

    .line 125
    .line 126
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Tokenizer;->readChar()I

    .line 127
    .line 128
    .line 129
    move-result v2

    .line 130
    if-ne v2, v8, :cond_3

    .line 131
    .line 132
    iget-object v6, v0, Lorg/bytedeco/javacpp/tools/Tokenizer;->buffer:Ljava/lang/StringBuilder;

    .line 133
    .line 134
    const/16 v8, 0x30

    .line 135
    .line 136
    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 137
    .line 138
    .line 139
    goto :goto_2

    .line 140
    :cond_3
    iget-object v4, v0, Lorg/bytedeco/javacpp/tools/Tokenizer;->buffer:Ljava/lang/StringBuilder;

    .line 141
    .line 142
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 143
    .line 144
    .line 145
    iget-object v4, v0, Lorg/bytedeco/javacpp/tools/Tokenizer;->buffer:Ljava/lang/StringBuilder;

    .line 146
    .line 147
    invoke-virtual {v4, v7}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 148
    .line 149
    .line 150
    :goto_1
    move v4, v12

    .line 151
    goto :goto_2

    .line 152
    :cond_4
    iget-object v4, v0, Lorg/bytedeco/javacpp/tools/Tokenizer;->buffer:Ljava/lang/StringBuilder;

    .line 153
    .line 154
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 155
    .line 156
    .line 157
    goto :goto_1

    .line 158
    :goto_2
    iget-object v6, v0, Lorg/bytedeco/javacpp/tools/Tokenizer;->buffer:Ljava/lang/StringBuilder;

    .line 159
    .line 160
    int-to-char v2, v2

    .line 161
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 162
    .line 163
    .line 164
    :cond_5
    :goto_3
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Tokenizer;->readChar()I

    .line 165
    .line 166
    .line 167
    move-result v2

    .line 168
    if-eq v2, v5, :cond_6

    .line 169
    .line 170
    if-eq v2, v3, :cond_6

    .line 171
    .line 172
    iget-object v6, v0, Lorg/bytedeco/javacpp/tools/Tokenizer;->buffer:Ljava/lang/StringBuilder;

    .line 173
    .line 174
    int-to-char v8, v2

    .line 175
    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 176
    .line 177
    .line 178
    if-ne v2, v7, :cond_5

    .line 179
    .line 180
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Tokenizer;->readChar()I

    .line 181
    .line 182
    .line 183
    move-result v2

    .line 184
    iget-object v6, v0, Lorg/bytedeco/javacpp/tools/Tokenizer;->buffer:Ljava/lang/StringBuilder;

    .line 185
    .line 186
    int-to-char v2, v2

    .line 187
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 188
    .line 189
    .line 190
    goto :goto_3

    .line 191
    :cond_6
    if-eqz v4, :cond_7

    .line 192
    .line 193
    iget-object v2, v0, Lorg/bytedeco/javacpp/tools/Tokenizer;->buffer:Ljava/lang/StringBuilder;

    .line 194
    .line 195
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 196
    .line 197
    .line 198
    :cond_7
    iget-object v0, v0, Lorg/bytedeco/javacpp/tools/Tokenizer;->buffer:Ljava/lang/StringBuilder;

    .line 199
    .line 200
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object v0

    .line 204
    iput-object v0, v1, Lorg/bytedeco/javacpp/tools/Token;->value:Ljava/lang/String;

    .line 205
    .line 206
    return-object v1

    .line 207
    :cond_8
    const/16 v3, 0x22

    .line 208
    .line 209
    if-ne v2, v3, :cond_b

    .line 210
    .line 211
    iput v6, v1, Lorg/bytedeco/javacpp/tools/Token;->type:I

    .line 212
    .line 213
    iget-object v2, v0, Lorg/bytedeco/javacpp/tools/Tokenizer;->buffer:Ljava/lang/StringBuilder;

    .line 214
    .line 215
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 216
    .line 217
    .line 218
    :cond_9
    :goto_4
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Tokenizer;->readChar()I

    .line 219
    .line 220
    .line 221
    move-result v2

    .line 222
    if-eq v2, v5, :cond_a

    .line 223
    .line 224
    if-eq v2, v3, :cond_a

    .line 225
    .line 226
    iget-object v4, v0, Lorg/bytedeco/javacpp/tools/Tokenizer;->buffer:Ljava/lang/StringBuilder;

    .line 227
    .line 228
    int-to-char v6, v2

    .line 229
    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 230
    .line 231
    .line 232
    if-ne v2, v7, :cond_9

    .line 233
    .line 234
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Tokenizer;->readChar()I

    .line 235
    .line 236
    .line 237
    move-result v2

    .line 238
    iget-object v4, v0, Lorg/bytedeco/javacpp/tools/Tokenizer;->buffer:Ljava/lang/StringBuilder;

    .line 239
    .line 240
    int-to-char v2, v2

    .line 241
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 242
    .line 243
    .line 244
    goto :goto_4

    .line 245
    :cond_a
    iget-object v2, v0, Lorg/bytedeco/javacpp/tools/Tokenizer;->buffer:Ljava/lang/StringBuilder;

    .line 246
    .line 247
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 248
    .line 249
    .line 250
    iget-object v0, v0, Lorg/bytedeco/javacpp/tools/Tokenizer;->buffer:Ljava/lang/StringBuilder;

    .line 251
    .line 252
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 253
    .line 254
    .line 255
    move-result-object v0

    .line 256
    iput-object v0, v1, Lorg/bytedeco/javacpp/tools/Token;->value:Ljava/lang/String;

    .line 257
    .line 258
    return-object v1

    .line 259
    :cond_b
    const/16 v3, 0xa

    .line 260
    .line 261
    const/4 v6, 0x4

    .line 262
    const/16 v8, 0x2f

    .line 263
    .line 264
    if-ne v2, v8, :cond_12

    .line 265
    .line 266
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Tokenizer;->readChar()I

    .line 267
    .line 268
    .line 269
    move-result v2

    .line 270
    if-ne v2, v8, :cond_e

    .line 271
    .line 272
    iput v6, v1, Lorg/bytedeco/javacpp/tools/Token;->type:I

    .line 273
    .line 274
    iget-object v2, v0, Lorg/bytedeco/javacpp/tools/Tokenizer;->buffer:Ljava/lang/StringBuilder;

    .line 275
    .line 276
    invoke-virtual {v2, v8}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 277
    .line 278
    .line 279
    invoke-virtual {v2, v8}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 280
    .line 281
    .line 282
    :goto_5
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Tokenizer;->readChar()I

    .line 283
    .line 284
    .line 285
    move-result v2

    .line 286
    if-eq v2, v5, :cond_d

    .line 287
    .line 288
    if-eq v4, v7, :cond_c

    .line 289
    .line 290
    if-eq v2, v3, :cond_d

    .line 291
    .line 292
    :cond_c
    iget-object v4, v0, Lorg/bytedeco/javacpp/tools/Tokenizer;->buffer:Ljava/lang/StringBuilder;

    .line 293
    .line 294
    int-to-char v6, v2

    .line 295
    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 296
    .line 297
    .line 298
    move v4, v2

    .line 299
    goto :goto_5

    .line 300
    :cond_d
    iget-object v3, v0, Lorg/bytedeco/javacpp/tools/Tokenizer;->buffer:Ljava/lang/StringBuilder;

    .line 301
    .line 302
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 303
    .line 304
    .line 305
    move-result-object v3

    .line 306
    iput-object v3, v1, Lorg/bytedeco/javacpp/tools/Token;->value:Ljava/lang/String;

    .line 307
    .line 308
    iput v2, v0, Lorg/bytedeco/javacpp/tools/Tokenizer;->lastChar:I

    .line 309
    .line 310
    return-object v1

    .line 311
    :cond_e
    const/16 v3, 0x2a

    .line 312
    .line 313
    if-ne v2, v3, :cond_11

    .line 314
    .line 315
    iput v6, v1, Lorg/bytedeco/javacpp/tools/Token;->type:I

    .line 316
    .line 317
    iget-object v2, v0, Lorg/bytedeco/javacpp/tools/Tokenizer;->buffer:Ljava/lang/StringBuilder;

    .line 318
    .line 319
    invoke-virtual {v2, v8}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 320
    .line 321
    .line 322
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 323
    .line 324
    .line 325
    :goto_6
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Tokenizer;->readChar()I

    .line 326
    .line 327
    .line 328
    move-result v2

    .line 329
    if-eq v2, v5, :cond_10

    .line 330
    .line 331
    if-ne v4, v3, :cond_f

    .line 332
    .line 333
    if-eq v2, v8, :cond_10

    .line 334
    .line 335
    :cond_f
    iget-object v4, v0, Lorg/bytedeco/javacpp/tools/Tokenizer;->buffer:Ljava/lang/StringBuilder;

    .line 336
    .line 337
    int-to-char v6, v2

    .line 338
    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 339
    .line 340
    .line 341
    move v4, v2

    .line 342
    goto :goto_6

    .line 343
    :cond_10
    iget-object v2, v0, Lorg/bytedeco/javacpp/tools/Tokenizer;->buffer:Ljava/lang/StringBuilder;

    .line 344
    .line 345
    invoke-virtual {v2, v8}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 346
    .line 347
    .line 348
    iget-object v0, v0, Lorg/bytedeco/javacpp/tools/Tokenizer;->buffer:Ljava/lang/StringBuilder;

    .line 349
    .line 350
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 351
    .line 352
    .line 353
    move-result-object v0

    .line 354
    iput-object v0, v1, Lorg/bytedeco/javacpp/tools/Token;->value:Ljava/lang/String;

    .line 355
    .line 356
    return-object v1

    .line 357
    :cond_11
    iput v2, v0, Lorg/bytedeco/javacpp/tools/Tokenizer;->lastChar:I

    .line 358
    .line 359
    iput v8, v1, Lorg/bytedeco/javacpp/tools/Token;->type:I

    .line 360
    .line 361
    return-object v1

    .line 362
    :cond_12
    const/16 v4, 0x3a

    .line 363
    .line 364
    if-ne v2, v4, :cond_14

    .line 365
    .line 366
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Tokenizer;->readChar()I

    .line 367
    .line 368
    .line 369
    move-result v3

    .line 370
    const/16 v4, 0x3a

    .line 371
    .line 372
    if-ne v3, v4, :cond_13

    .line 373
    .line 374
    iput v11, v1, Lorg/bytedeco/javacpp/tools/Token;->type:I

    .line 375
    .line 376
    const-string v0, "::"

    .line 377
    .line 378
    iput-object v0, v1, Lorg/bytedeco/javacpp/tools/Token;->value:Ljava/lang/String;

    .line 379
    .line 380
    return-object v1

    .line 381
    :cond_13
    iput v2, v1, Lorg/bytedeco/javacpp/tools/Token;->type:I

    .line 382
    .line 383
    iput v3, v0, Lorg/bytedeco/javacpp/tools/Tokenizer;->lastChar:I

    .line 384
    .line 385
    return-object v1

    .line 386
    :cond_14
    const/16 v4, 0x26

    .line 387
    .line 388
    if-ne v2, v4, :cond_16

    .line 389
    .line 390
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Tokenizer;->readChar()I

    .line 391
    .line 392
    .line 393
    move-result v3

    .line 394
    const/16 v4, 0x26

    .line 395
    .line 396
    if-ne v3, v4, :cond_15

    .line 397
    .line 398
    iput v11, v1, Lorg/bytedeco/javacpp/tools/Token;->type:I

    .line 399
    .line 400
    const-string v0, "&&"

    .line 401
    .line 402
    iput-object v0, v1, Lorg/bytedeco/javacpp/tools/Token;->value:Ljava/lang/String;

    .line 403
    .line 404
    return-object v1

    .line 405
    :cond_15
    iput v2, v1, Lorg/bytedeco/javacpp/tools/Token;->type:I

    .line 406
    .line 407
    iput v3, v0, Lorg/bytedeco/javacpp/tools/Tokenizer;->lastChar:I

    .line 408
    .line 409
    return-object v1

    .line 410
    :cond_16
    const/16 v4, 0x23

    .line 411
    .line 412
    if-ne v2, v4, :cond_18

    .line 413
    .line 414
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Tokenizer;->readChar()I

    .line 415
    .line 416
    .line 417
    move-result v3

    .line 418
    const/16 v4, 0x23

    .line 419
    .line 420
    if-ne v3, v4, :cond_17

    .line 421
    .line 422
    iput v11, v1, Lorg/bytedeco/javacpp/tools/Token;->type:I

    .line 423
    .line 424
    const-string v0, "##"

    .line 425
    .line 426
    iput-object v0, v1, Lorg/bytedeco/javacpp/tools/Token;->value:Ljava/lang/String;

    .line 427
    .line 428
    return-object v1

    .line 429
    :cond_17
    iput v2, v1, Lorg/bytedeco/javacpp/tools/Token;->type:I

    .line 430
    .line 431
    iput v3, v0, Lorg/bytedeco/javacpp/tools/Tokenizer;->lastChar:I

    .line 432
    .line 433
    return-object v1

    .line 434
    :cond_18
    const/16 v4, 0x5b

    .line 435
    .line 436
    if-ne v2, v4, :cond_1a

    .line 437
    .line 438
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Tokenizer;->readChar()I

    .line 439
    .line 440
    .line 441
    move-result v3

    .line 442
    const/16 v4, 0x5b

    .line 443
    .line 444
    if-ne v3, v4, :cond_19

    .line 445
    .line 446
    iput v11, v1, Lorg/bytedeco/javacpp/tools/Token;->type:I

    .line 447
    .line 448
    const-string v0, "[["

    .line 449
    .line 450
    iput-object v0, v1, Lorg/bytedeco/javacpp/tools/Token;->value:Ljava/lang/String;

    .line 451
    .line 452
    return-object v1

    .line 453
    :cond_19
    iput v2, v1, Lorg/bytedeco/javacpp/tools/Token;->type:I

    .line 454
    .line 455
    iput v3, v0, Lorg/bytedeco/javacpp/tools/Tokenizer;->lastChar:I

    .line 456
    .line 457
    return-object v1

    .line 458
    :cond_1a
    const/16 v4, 0x5d

    .line 459
    .line 460
    if-ne v2, v4, :cond_1c

    .line 461
    .line 462
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Tokenizer;->readChar()I

    .line 463
    .line 464
    .line 465
    move-result v3

    .line 466
    const/16 v4, 0x5d

    .line 467
    .line 468
    if-ne v3, v4, :cond_1b

    .line 469
    .line 470
    iput v11, v1, Lorg/bytedeco/javacpp/tools/Token;->type:I

    .line 471
    .line 472
    const-string v0, "]]"

    .line 473
    .line 474
    iput-object v0, v1, Lorg/bytedeco/javacpp/tools/Token;->value:Ljava/lang/String;

    .line 475
    .line 476
    return-object v1

    .line 477
    :cond_1b
    iput v2, v1, Lorg/bytedeco/javacpp/tools/Token;->type:I

    .line 478
    .line 479
    iput v3, v0, Lorg/bytedeco/javacpp/tools/Tokenizer;->lastChar:I

    .line 480
    .line 481
    return-object v1

    .line 482
    :cond_1c
    const/16 v4, 0x3c

    .line 483
    .line 484
    if-ne v2, v4, :cond_1e

    .line 485
    .line 486
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Tokenizer;->readChar()I

    .line 487
    .line 488
    .line 489
    move-result v3

    .line 490
    const/16 v4, 0x3d

    .line 491
    .line 492
    if-ne v3, v4, :cond_1d

    .line 493
    .line 494
    iput v11, v1, Lorg/bytedeco/javacpp/tools/Token;->type:I

    .line 495
    .line 496
    const-string v0, "<="

    .line 497
    .line 498
    iput-object v0, v1, Lorg/bytedeco/javacpp/tools/Token;->value:Ljava/lang/String;

    .line 499
    .line 500
    return-object v1

    .line 501
    :cond_1d
    iput v2, v1, Lorg/bytedeco/javacpp/tools/Token;->type:I

    .line 502
    .line 503
    iput v3, v0, Lorg/bytedeco/javacpp/tools/Tokenizer;->lastChar:I

    .line 504
    .line 505
    return-object v1

    .line 506
    :cond_1e
    const/16 v4, 0x3e

    .line 507
    .line 508
    if-ne v2, v4, :cond_20

    .line 509
    .line 510
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Tokenizer;->readChar()I

    .line 511
    .line 512
    .line 513
    move-result v3

    .line 514
    const/16 v4, 0x3d

    .line 515
    .line 516
    if-ne v3, v4, :cond_1f

    .line 517
    .line 518
    iput v11, v1, Lorg/bytedeco/javacpp/tools/Token;->type:I

    .line 519
    .line 520
    const-string v0, ">="

    .line 521
    .line 522
    iput-object v0, v1, Lorg/bytedeco/javacpp/tools/Token;->value:Ljava/lang/String;

    .line 523
    .line 524
    return-object v1

    .line 525
    :cond_1f
    iput v2, v1, Lorg/bytedeco/javacpp/tools/Token;->type:I

    .line 526
    .line 527
    iput v3, v0, Lorg/bytedeco/javacpp/tools/Tokenizer;->lastChar:I

    .line 528
    .line 529
    return-object v1

    .line 530
    :cond_20
    if-ne v2, v7, :cond_22

    .line 531
    .line 532
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Tokenizer;->readChar()I

    .line 533
    .line 534
    .line 535
    move-result v4

    .line 536
    if-ne v4, v3, :cond_21

    .line 537
    .line 538
    iput v6, v1, Lorg/bytedeco/javacpp/tools/Token;->type:I

    .line 539
    .line 540
    const-string v0, "\n"

    .line 541
    .line 542
    iput-object v0, v1, Lorg/bytedeco/javacpp/tools/Token;->value:Ljava/lang/String;

    .line 543
    .line 544
    return-object v1

    .line 545
    :cond_21
    iput v4, v0, Lorg/bytedeco/javacpp/tools/Tokenizer;->lastChar:I

    .line 546
    .line 547
    :cond_22
    iput v2, v1, Lorg/bytedeco/javacpp/tools/Token;->type:I

    .line 548
    .line 549
    return-object v1

    .line 550
    :cond_23
    :goto_7
    if-ne v2, v10, :cond_26

    .line 551
    .line 552
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Tokenizer;->readChar()I

    .line 553
    .line 554
    .line 555
    move-result v3

    .line 556
    if-ne v3, v10, :cond_25

    .line 557
    .line 558
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Tokenizer;->readChar()I

    .line 559
    .line 560
    .line 561
    move-result v3

    .line 562
    if-ne v3, v10, :cond_24

    .line 563
    .line 564
    iput v11, v1, Lorg/bytedeco/javacpp/tools/Token;->type:I

    .line 565
    .line 566
    const-string v0, "..."

    .line 567
    .line 568
    iput-object v0, v1, Lorg/bytedeco/javacpp/tools/Token;->value:Ljava/lang/String;

    .line 569
    .line 570
    return-object v1

    .line 571
    :cond_24
    iput v3, v0, Lorg/bytedeco/javacpp/tools/Tokenizer;->lastChar:I

    .line 572
    .line 573
    goto :goto_8

    .line 574
    :cond_25
    iput v3, v0, Lorg/bytedeco/javacpp/tools/Tokenizer;->lastChar:I

    .line 575
    .line 576
    goto :goto_8

    .line 577
    :cond_26
    if-ne v2, v9, :cond_28

    .line 578
    .line 579
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Tokenizer;->readChar()I

    .line 580
    .line 581
    .line 582
    move-result v3

    .line 583
    const/16 v13, 0x3e

    .line 584
    .line 585
    if-ne v3, v13, :cond_27

    .line 586
    .line 587
    iput v11, v1, Lorg/bytedeco/javacpp/tools/Token;->type:I

    .line 588
    .line 589
    const-string v0, "->"

    .line 590
    .line 591
    iput-object v0, v1, Lorg/bytedeco/javacpp/tools/Token;->value:Ljava/lang/String;

    .line 592
    .line 593
    return-object v1

    .line 594
    :cond_27
    iput v3, v0, Lorg/bytedeco/javacpp/tools/Tokenizer;->lastChar:I

    .line 595
    .line 596
    :cond_28
    :goto_8
    if-ne v2, v10, :cond_29

    .line 597
    .line 598
    const/4 v11, 0x2

    .line 599
    goto :goto_9

    .line 600
    :cond_29
    move v11, v12

    .line 601
    :goto_9
    iput v11, v1, Lorg/bytedeco/javacpp/tools/Token;->type:I

    .line 602
    .line 603
    iget-object v11, v0, Lorg/bytedeco/javacpp/tools/Tokenizer;->buffer:Ljava/lang/StringBuilder;

    .line 604
    .line 605
    int-to-char v2, v2

    .line 606
    invoke-virtual {v11, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 607
    .line 608
    .line 609
    move v2, v4

    .line 610
    move v11, v2

    .line 611
    move v13, v11

    .line 612
    move v14, v13

    .line 613
    move v15, v14

    .line 614
    :goto_a
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Tokenizer;->readChar()I

    .line 615
    .line 616
    .line 617
    move-result v4

    .line 618
    move/from16 v17, v6

    .line 619
    .line 620
    const/16 v6, 0x4c

    .line 621
    .line 622
    if-eq v4, v5, :cond_33

    .line 623
    .line 624
    invoke-static {v4}, Ljava/lang/Character;->isDigit(I)Z

    .line 625
    .line 626
    .line 627
    move-result v18

    .line 628
    const/16 v5, 0x55

    .line 629
    .line 630
    const/16 v12, 0x75

    .line 631
    .line 632
    const/16 v3, 0x6c

    .line 633
    .line 634
    if-nez v18, :cond_2c

    .line 635
    .line 636
    if-eq v4, v10, :cond_2c

    .line 637
    .line 638
    if-eq v4, v9, :cond_2c

    .line 639
    .line 640
    if-eq v4, v7, :cond_2c

    .line 641
    .line 642
    const/16 v7, 0x61

    .line 643
    .line 644
    if-lt v4, v7, :cond_2a

    .line 645
    .line 646
    const/16 v7, 0x66

    .line 647
    .line 648
    if-le v4, v7, :cond_2c

    .line 649
    .line 650
    :cond_2a
    const/16 v7, 0x69

    .line 651
    .line 652
    if-eq v4, v7, :cond_2c

    .line 653
    .line 654
    if-eq v4, v3, :cond_2c

    .line 655
    .line 656
    if-eq v4, v12, :cond_2c

    .line 657
    .line 658
    if-eq v4, v8, :cond_2c

    .line 659
    .line 660
    const/16 v7, 0x41

    .line 661
    .line 662
    if-lt v4, v7, :cond_2b

    .line 663
    .line 664
    const/16 v7, 0x46

    .line 665
    .line 666
    if-le v4, v7, :cond_2c

    .line 667
    .line 668
    :cond_2b
    const/16 v7, 0x49

    .line 669
    .line 670
    if-eq v4, v7, :cond_2c

    .line 671
    .line 672
    if-eq v4, v6, :cond_2c

    .line 673
    .line 674
    if-eq v4, v5, :cond_2c

    .line 675
    .line 676
    const/16 v7, 0x58

    .line 677
    .line 678
    if-ne v4, v7, :cond_33

    .line 679
    .line 680
    :cond_2c
    if-eq v4, v10, :cond_31

    .line 681
    .line 682
    const/16 v2, 0x45

    .line 683
    .line 684
    if-eq v4, v2, :cond_30

    .line 685
    .line 686
    if-eq v4, v6, :cond_2f

    .line 687
    .line 688
    if-eq v4, v5, :cond_2e

    .line 689
    .line 690
    const/16 v2, 0x58

    .line 691
    .line 692
    if-eq v4, v2, :cond_2d

    .line 693
    .line 694
    const/16 v2, 0x65

    .line 695
    .line 696
    if-eq v4, v2, :cond_30

    .line 697
    .line 698
    if-eq v4, v3, :cond_2f

    .line 699
    .line 700
    if-eq v4, v12, :cond_2e

    .line 701
    .line 702
    if-eq v4, v8, :cond_2d

    .line 703
    .line 704
    goto :goto_b

    .line 705
    :cond_2d
    const/4 v15, 0x1

    .line 706
    goto :goto_b

    .line 707
    :cond_2e
    const/4 v14, 0x1

    .line 708
    goto :goto_b

    .line 709
    :cond_2f
    const/4 v13, 0x1

    .line 710
    goto :goto_b

    .line 711
    :cond_30
    const/4 v11, 0x1

    .line 712
    goto :goto_b

    .line 713
    :cond_31
    const/4 v2, 0x2

    .line 714
    iput v2, v1, Lorg/bytedeco/javacpp/tools/Token;->type:I

    .line 715
    .line 716
    :goto_b
    if-eq v4, v3, :cond_32

    .line 717
    .line 718
    if-eq v4, v6, :cond_32

    .line 719
    .line 720
    if-eq v4, v12, :cond_32

    .line 721
    .line 722
    if-eq v4, v5, :cond_32

    .line 723
    .line 724
    iget-object v2, v0, Lorg/bytedeco/javacpp/tools/Tokenizer;->buffer:Ljava/lang/StringBuilder;

    .line 725
    .line 726
    int-to-char v3, v4

    .line 727
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 728
    .line 729
    .line 730
    :cond_32
    move v2, v4

    .line 731
    move/from16 v6, v17

    .line 732
    .line 733
    const/4 v5, -0x1

    .line 734
    const/16 v7, 0x2b

    .line 735
    .line 736
    const/4 v12, 0x1

    .line 737
    goto :goto_a

    .line 738
    :cond_33
    if-nez v15, :cond_35

    .line 739
    .line 740
    if-nez v11, :cond_34

    .line 741
    .line 742
    const/16 v3, 0x66

    .line 743
    .line 744
    if-eq v2, v3, :cond_34

    .line 745
    .line 746
    const/16 v3, 0x46

    .line 747
    .line 748
    if-ne v2, v3, :cond_35

    .line 749
    .line 750
    :cond_34
    const/4 v2, 0x2

    .line 751
    iput v2, v1, Lorg/bytedeco/javacpp/tools/Token;->type:I

    .line 752
    .line 753
    :cond_35
    iget v2, v1, Lorg/bytedeco/javacpp/tools/Token;->type:I

    .line 754
    .line 755
    const/4 v3, 0x1

    .line 756
    if-ne v2, v3, :cond_39

    .line 757
    .line 758
    if-nez v13, :cond_39

    .line 759
    .line 760
    :try_start_0
    iget-object v2, v0, Lorg/bytedeco/javacpp/tools/Tokenizer;->buffer:Ljava/lang/StringBuilder;

    .line 761
    .line 762
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 763
    .line 764
    .line 765
    move-result-object v2

    .line 766
    invoke-static {v2}, Ljava/lang/Long;->decode(Ljava/lang/String;)Ljava/lang/Long;

    .line 767
    .line 768
    .line 769
    move-result-object v2

    .line 770
    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    .line 771
    .line 772
    .line 773
    move-result-wide v2
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 774
    const/16 v5, 0x10

    .line 775
    .line 776
    shr-long v7, v2, v5

    .line 777
    .line 778
    const-wide/16 v9, 0x0

    .line 779
    .line 780
    cmp-long v5, v7, v9

    .line 781
    .line 782
    if-eqz v5, :cond_37

    .line 783
    .line 784
    const-wide/16 v9, -0x1

    .line 785
    .line 786
    cmp-long v5, v7, v9

    .line 787
    .line 788
    if-nez v5, :cond_36

    .line 789
    .line 790
    goto :goto_c

    .line 791
    :cond_36
    const/4 v5, 0x0

    .line 792
    goto :goto_d

    .line 793
    :cond_37
    :goto_c
    const/4 v5, 0x1

    .line 794
    :goto_d
    const/16 v7, 0x20

    .line 795
    .line 796
    shr-long/2addr v2, v7

    .line 797
    const-wide/16 v7, 0x0

    .line 798
    .line 799
    cmp-long v7, v2, v7

    .line 800
    .line 801
    if-eqz v7, :cond_38

    .line 802
    .line 803
    const-wide/16 v7, -0x1

    .line 804
    .line 805
    cmp-long v2, v2, v7

    .line 806
    .line 807
    if-eqz v2, :cond_38

    .line 808
    .line 809
    const/16 v16, 0x1

    .line 810
    .line 811
    goto :goto_e

    .line 812
    :cond_38
    const/16 v16, 0x0

    .line 813
    .line 814
    :goto_e
    move/from16 v13, v16

    .line 815
    .line 816
    move/from16 v16, v5

    .line 817
    .line 818
    goto :goto_f

    .line 819
    :catch_0
    iget-object v2, v0, Lorg/bytedeco/javacpp/tools/Tokenizer;->buffer:Ljava/lang/StringBuilder;

    .line 820
    .line 821
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->length()I

    .line 822
    .line 823
    .line 824
    move-result v2

    .line 825
    const/16 v3, 0x10

    .line 826
    .line 827
    if-lt v2, v3, :cond_39

    .line 828
    .line 829
    const/4 v13, 0x1

    .line 830
    :cond_39
    const/16 v16, 0x0

    .line 831
    .line 832
    :goto_f
    iget-object v2, v0, Lorg/bytedeco/javacpp/tools/Tokenizer;->buffer:Ljava/lang/StringBuilder;

    .line 833
    .line 834
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 835
    .line 836
    .line 837
    move-result-object v2

    .line 838
    const-string v3, "i64"

    .line 839
    .line 840
    invoke-virtual {v2, v3}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 841
    .line 842
    .line 843
    move-result v2

    .line 844
    if-eqz v2, :cond_3a

    .line 845
    .line 846
    iget-object v2, v0, Lorg/bytedeco/javacpp/tools/Tokenizer;->buffer:Ljava/lang/StringBuilder;

    .line 847
    .line 848
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->length()I

    .line 849
    .line 850
    .line 851
    move-result v3

    .line 852
    add-int/lit8 v3, v3, -0x3

    .line 853
    .line 854
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 855
    .line 856
    .line 857
    const/4 v3, 0x1

    .line 858
    goto :goto_10

    .line 859
    :cond_3a
    move v3, v13

    .line 860
    :goto_10
    iget v2, v1, Lorg/bytedeco/javacpp/tools/Token;->type:I

    .line 861
    .line 862
    const/4 v5, 0x1

    .line 863
    if-ne v2, v5, :cond_3c

    .line 864
    .line 865
    if-nez v3, :cond_3b

    .line 866
    .line 867
    if-eqz v14, :cond_3c

    .line 868
    .line 869
    if-nez v15, :cond_3c

    .line 870
    .line 871
    if-nez v16, :cond_3c

    .line 872
    .line 873
    :cond_3b
    iget-object v2, v0, Lorg/bytedeco/javacpp/tools/Tokenizer;->buffer:Ljava/lang/StringBuilder;

    .line 874
    .line 875
    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 876
    .line 877
    .line 878
    :cond_3c
    iget-object v2, v0, Lorg/bytedeco/javacpp/tools/Tokenizer;->buffer:Ljava/lang/StringBuilder;

    .line 879
    .line 880
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 881
    .line 882
    .line 883
    move-result-object v2

    .line 884
    iput-object v2, v1, Lorg/bytedeco/javacpp/tools/Token;->value:Ljava/lang/String;

    .line 885
    .line 886
    iput v4, v0, Lorg/bytedeco/javacpp/tools/Tokenizer;->lastChar:I

    .line 887
    .line 888
    return-object v1

    .line 889
    :cond_3d
    :goto_11
    const/4 v3, 0x5

    .line 890
    iput v3, v1, Lorg/bytedeco/javacpp/tools/Token;->type:I

    .line 891
    .line 892
    iget-object v3, v0, Lorg/bytedeco/javacpp/tools/Tokenizer;->buffer:Ljava/lang/StringBuilder;

    .line 893
    .line 894
    int-to-char v2, v2

    .line 895
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 896
    .line 897
    .line 898
    :goto_12
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Tokenizer;->readChar()I

    .line 899
    .line 900
    .line 901
    move-result v2

    .line 902
    const/4 v3, -0x1

    .line 903
    if-eq v2, v3, :cond_3f

    .line 904
    .line 905
    invoke-static {v2}, Ljava/lang/Character;->isDigit(I)Z

    .line 906
    .line 907
    .line 908
    move-result v4

    .line 909
    if-nez v4, :cond_3e

    .line 910
    .line 911
    invoke-static {v2}, Ljava/lang/Character;->isLetter(I)Z

    .line 912
    .line 913
    .line 914
    move-result v4

    .line 915
    if-nez v4, :cond_3e

    .line 916
    .line 917
    if-ne v2, v6, :cond_3f

    .line 918
    .line 919
    :cond_3e
    iget-object v4, v0, Lorg/bytedeco/javacpp/tools/Tokenizer;->buffer:Ljava/lang/StringBuilder;

    .line 920
    .line 921
    int-to-char v2, v2

    .line 922
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 923
    .line 924
    .line 925
    goto :goto_12

    .line 926
    :cond_3f
    iget-object v3, v0, Lorg/bytedeco/javacpp/tools/Tokenizer;->buffer:Ljava/lang/StringBuilder;

    .line 927
    .line 928
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 929
    .line 930
    .line 931
    move-result-object v3

    .line 932
    iput-object v3, v1, Lorg/bytedeco/javacpp/tools/Token;->value:Ljava/lang/String;

    .line 933
    .line 934
    iput v2, v0, Lorg/bytedeco/javacpp/tools/Tokenizer;->lastChar:I

    .line 935
    .line 936
    return-object v1
.end method

.method public readChar()I
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget v0, p0, Lorg/bytedeco/javacpp/tools/Tokenizer;->lastChar:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-eq v0, v1, :cond_0

    .line 5
    .line 6
    iput v1, p0, Lorg/bytedeco/javacpp/tools/Tokenizer;->lastChar:I

    .line 7
    .line 8
    return v0

    .line 9
    :cond_0
    iget-object v0, p0, Lorg/bytedeco/javacpp/tools/Tokenizer;->reader:Ljava/io/Reader;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/io/Reader;->read()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const/16 v2, 0xa

    .line 16
    .line 17
    const/16 v3, 0xd

    .line 18
    .line 19
    if-eq v0, v3, :cond_2

    .line 20
    .line 21
    if-ne v0, v2, :cond_1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_1
    return v0

    .line 25
    :cond_2
    :goto_0
    iget-object v4, p0, Lorg/bytedeco/javacpp/tools/Tokenizer;->text:Ljava/lang/String;

    .line 26
    .line 27
    if-nez v4, :cond_3

    .line 28
    .line 29
    iget v4, p0, Lorg/bytedeco/javacpp/tools/Tokenizer;->lineNumber:I

    .line 30
    .line 31
    add-int/lit8 v4, v4, 0x1

    .line 32
    .line 33
    iput v4, p0, Lorg/bytedeco/javacpp/tools/Tokenizer;->lineNumber:I

    .line 34
    .line 35
    :cond_3
    if-ne v0, v3, :cond_4

    .line 36
    .line 37
    iget-object v1, p0, Lorg/bytedeco/javacpp/tools/Tokenizer;->reader:Ljava/io/Reader;

    .line 38
    .line 39
    invoke-virtual {v1}, Ljava/io/Reader;->read()I

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    :cond_4
    iget-object v4, p0, Lorg/bytedeco/javacpp/tools/Tokenizer;->lineSeparator:Ljava/lang/String;

    .line 44
    .line 45
    if-nez v4, :cond_7

    .line 46
    .line 47
    if-ne v0, v3, :cond_5

    .line 48
    .line 49
    if-ne v1, v2, :cond_5

    .line 50
    .line 51
    const-string v0, "\r\n"

    .line 52
    .line 53
    goto :goto_1

    .line 54
    :cond_5
    if-ne v0, v3, :cond_6

    .line 55
    .line 56
    const-string v0, "\r"

    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_6
    const-string v0, "\n"

    .line 60
    .line 61
    :goto_1
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Tokenizer;->lineSeparator:Ljava/lang/String;

    .line 62
    .line 63
    :cond_7
    if-eq v1, v2, :cond_8

    .line 64
    .line 65
    iput v1, p0, Lorg/bytedeco/javacpp/tools/Tokenizer;->lastChar:I

    .line 66
    .line 67
    :cond_8
    return v2
.end method

.method public tokenize()[Lorg/bytedeco/javacpp/tools/Token;
    .locals 3

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    :goto_0
    :try_start_0
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/tools/Tokenizer;->nextToken()Lorg/bytedeco/javacpp/tools/Token;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Token;->isEmpty()Z

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    if-nez v2, :cond_0

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    new-array p0, p0, [Lorg/bytedeco/javacpp/tools/Token;

    .line 25
    .line 26
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    check-cast p0, [Lorg/bytedeco/javacpp/tools/Token;

    .line 31
    .line 32
    return-object p0

    .line 33
    :catch_0
    move-exception p0

    .line 34
    new-instance v0, Ljava/lang/RuntimeException;

    .line 35
    .line 36
    invoke-direct {v0, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 37
    .line 38
    .line 39
    throw v0
.end method
