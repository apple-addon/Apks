.class public Lu6/a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lu6/a$c;,
        Lu6/a$b;
    }
.end annotation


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

.method public static a(Ljava/io/File;Lu6/a$b;)V
    .locals 12

    .line 1
    sget-object v0, Lu6/a$c;->a:Lu6/a$c;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    :try_start_0
    new-instance v2, Ljava/io/BufferedReader;

    .line 5
    .line 6
    new-instance v3, Ljava/io/FileReader;

    .line 7
    .line 8
    invoke-direct {v3, p0}, Ljava/io/FileReader;-><init>(Ljava/io/File;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {v2, v3}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v2}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    const/4 v3, 0x0

    .line 19
    const/4 v4, 0x0

    .line 20
    if-eqz p0, :cond_0

    .line 21
    .line 22
    invoke-virtual {p0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 27
    .line 28
    .line 29
    move-result v5

    .line 30
    move v6, v5

    .line 31
    const/4 v7, 0x0

    .line 32
    move-object v5, v3

    .line 33
    goto :goto_0

    .line 34
    :catch_0
    move-exception p0

    .line 35
    goto/16 :goto_6

    .line 36
    .line 37
    :catch_1
    move-exception p0

    .line 38
    goto/16 :goto_7

    .line 39
    .line 40
    :catch_2
    move-exception p0

    .line 41
    goto/16 :goto_8

    .line 42
    .line 43
    :cond_0
    move-object v5, v3

    .line 44
    const/4 v6, 0x0

    .line 45
    const/4 v7, 0x0

    .line 46
    :cond_1
    :goto_0
    if-eqz p0, :cond_c

    .line 47
    .line 48
    const-string v8, "#"

    .line 49
    .line 50
    invoke-virtual {p0, v8}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 51
    .line 52
    .line 53
    move-result v8

    .line 54
    if-nez v8, :cond_b

    .line 55
    .line 56
    const-string v8, ""

    .line 57
    .line 58
    invoke-virtual {p0, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result v8

    .line 62
    if-eqz v8, :cond_2

    .line 63
    .line 64
    goto/16 :goto_4

    .line 65
    .line 66
    :cond_2
    const/4 v8, 0x0

    .line 67
    :goto_1
    if-ge v8, v6, :cond_9

    .line 68
    .line 69
    invoke-virtual {p0, v8}, Ljava/lang/String;->charAt(I)C

    .line 70
    .line 71
    .line 72
    move-result v9

    .line 73
    sget-object v10, Lu6/a$a;->a:[I

    .line 74
    .line 75
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 76
    .line 77
    .line 78
    move-result v11

    .line 79
    aget v10, v10, v11

    .line 80
    .line 81
    if-eq v10, v1, :cond_6

    .line 82
    .line 83
    const/4 v11, 0x2

    .line 84
    if-eq v10, v11, :cond_5

    .line 85
    .line 86
    const/4 v11, 0x3

    .line 87
    if-eq v10, v11, :cond_4

    .line 88
    .line 89
    const/4 v9, 0x4

    .line 90
    if-eq v10, v9, :cond_3

    .line 91
    .line 92
    goto :goto_3

    .line 93
    :cond_3
    add-int/lit8 v9, v6, -0x1

    .line 94
    .line 95
    if-ne v8, v9, :cond_8

    .line 96
    .line 97
    invoke-virtual {p0, v7}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    invoke-interface {p1, v3, v5, v0}, Lu6/a$b;->onSubjectItem(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    sget-object v0, Lu6/a$c;->a:Lu6/a$c;

    .line 105
    .line 106
    :goto_2
    const/4 v7, 0x0

    .line 107
    goto :goto_3

    .line 108
    :cond_4
    const/16 v10, 0x3d

    .line 109
    .line 110
    if-ne v9, v10, :cond_8

    .line 111
    .line 112
    invoke-virtual {p0, v7, v8}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v5

    .line 116
    add-int/lit8 v7, v8, 0x1

    .line 117
    .line 118
    sget-object v0, Lu6/a$c;->d:Lu6/a$c;

    .line 119
    .line 120
    goto :goto_3

    .line 121
    :cond_5
    const/16 v10, 0x5d

    .line 122
    .line 123
    if-ne v9, v10, :cond_8

    .line 124
    .line 125
    add-int/lit8 v7, v7, 0x1

    .line 126
    .line 127
    invoke-virtual {p0, v7, v8}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v3

    .line 131
    invoke-interface {p1, v3}, Lu6/a$b;->onSubject(Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    sget-object v0, Lu6/a$c;->c:Lu6/a$c;

    .line 135
    .line 136
    goto :goto_2

    .line 137
    :cond_6
    const/16 v0, 0x5b

    .line 138
    .line 139
    if-ne v9, v0, :cond_7

    .line 140
    .line 141
    sget-object v0, Lu6/a$c;->b:Lu6/a$c;

    .line 142
    .line 143
    move v7, v8

    .line 144
    goto :goto_3

    .line 145
    :cond_7
    sget-object v0, Lu6/a$c;->c:Lu6/a$c;

    .line 146
    .line 147
    goto :goto_2

    .line 148
    :cond_8
    :goto_3
    add-int/lit8 v8, v8, 0x1

    .line 149
    .line 150
    goto :goto_1

    .line 151
    :cond_9
    invoke-virtual {v2}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object p0

    .line 155
    if-nez p0, :cond_a

    .line 156
    .line 157
    goto :goto_5

    .line 158
    :cond_a
    invoke-virtual {p0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object p0

    .line 162
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 163
    .line 164
    .line 165
    move-result v6

    .line 166
    goto :goto_0

    .line 167
    :cond_b
    :goto_4
    invoke-virtual {v2}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object v8

    .line 171
    if-eqz v8, :cond_1

    .line 172
    .line 173
    invoke-virtual {v2}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object p0

    .line 177
    invoke-virtual {p0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object p0

    .line 181
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 182
    .line 183
    .line 184
    move-result v6
    :try_end_0
    .catch Ljava/io/FileNotFoundException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 185
    goto/16 :goto_0

    .line 186
    .line 187
    :cond_c
    :goto_5
    const/4 v1, 0x0

    .line 188
    goto :goto_9

    .line 189
    :goto_6
    invoke-static {p0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 190
    .line 191
    .line 192
    goto :goto_9

    .line 193
    :goto_7
    invoke-static {p0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 194
    .line 195
    .line 196
    goto :goto_9

    .line 197
    :goto_8
    invoke-static {p0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 198
    .line 199
    .line 200
    :goto_9
    invoke-interface {p1, v1}, Lu6/a$b;->onEnd(Z)V

    .line 201
    .line 202
    .line 203
    return-void
.end method
