.class public Lcom/auraudio/music/smartplayer/utils/IniConfigurationScriptPraser;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/utils/IniConfigurationScriptPraser$ParseState;,
        Lcom/auraudio/music/smartplayer/utils/IniConfigurationScriptPraser$CallBack;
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

.method public static prase(Ljava/io/File;Lcom/auraudio/music/smartplayer/utils/IniConfigurationScriptPraser$CallBack;)V
    .locals 12

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/utils/IniConfigurationScriptPraser$ParseState;->WHITE_SPACE:Lcom/auraudio/music/smartplayer/utils/IniConfigurationScriptPraser$ParseState;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    :try_start_0
    new-instance v3, Ljava/io/BufferedReader;

    .line 6
    .line 7
    new-instance v4, Ljava/io/FileReader;

    .line 8
    .line 9
    invoke-direct {v4, p0}, Ljava/io/FileReader;-><init>(Ljava/io/File;)V

    .line 10
    .line 11
    .line 12
    invoke-direct {v3, v4}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V
    :try_end_0
    .catch Ljava/io/FileNotFoundException; {:try_start_0 .. :try_end_0} :catch_7
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_5
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_4
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 13
    .line 14
    .line 15
    :try_start_1
    invoke-virtual {v3}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p0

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
    move-object v5, v2

    .line 33
    goto :goto_0

    .line 34
    :catchall_0
    move-exception p0

    .line 35
    move-object v2, v3

    .line 36
    goto/16 :goto_b

    .line 37
    .line 38
    :catch_0
    move-exception p0

    .line 39
    move-object v2, v3

    .line 40
    goto/16 :goto_7

    .line 41
    .line 42
    :catch_1
    move-exception p0

    .line 43
    move-object v2, v3

    .line 44
    goto/16 :goto_8

    .line 45
    .line 46
    :catch_2
    move-object v2, v3

    .line 47
    goto/16 :goto_9

    .line 48
    .line 49
    :cond_0
    move-object v5, v2

    .line 50
    const/4 v6, 0x0

    .line 51
    const/4 v7, 0x0

    .line 52
    :goto_0
    if-eqz p0, :cond_b

    .line 53
    .line 54
    const-string v8, "#"

    .line 55
    .line 56
    invoke-virtual {p0, v8}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 57
    .line 58
    .line 59
    move-result v8

    .line 60
    if-nez v8, :cond_a

    .line 61
    .line 62
    const-string v8, ""

    .line 63
    .line 64
    invoke-virtual {p0, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result v8

    .line 68
    if-eqz v8, :cond_1

    .line 69
    .line 70
    goto/16 :goto_4

    .line 71
    .line 72
    :cond_1
    const/4 v8, 0x0

    .line 73
    :goto_1
    if-ge v8, v6, :cond_8

    .line 74
    .line 75
    invoke-virtual {p0, v8}, Ljava/lang/String;->charAt(I)C

    .line 76
    .line 77
    .line 78
    move-result v9

    .line 79
    sget-object v10, Lcom/auraudio/music/smartplayer/utils/IniConfigurationScriptPraser$1;->$SwitchMap$com$hiby$music$smartplayer$utils$IniConfigurationScriptPraser$ParseState:[I

    .line 80
    .line 81
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 82
    .line 83
    .line 84
    move-result v11

    .line 85
    aget v10, v10, v11

    .line 86
    .line 87
    if-eq v10, v1, :cond_5

    .line 88
    .line 89
    const/4 v11, 0x2

    .line 90
    if-eq v10, v11, :cond_4

    .line 91
    .line 92
    const/4 v11, 0x3

    .line 93
    if-eq v10, v11, :cond_3

    .line 94
    .line 95
    const/4 v9, 0x4

    .line 96
    if-eq v10, v9, :cond_2

    .line 97
    .line 98
    goto :goto_3

    .line 99
    :cond_2
    add-int/lit8 v9, v6, -0x1

    .line 100
    .line 101
    if-ne v8, v9, :cond_7

    .line 102
    .line 103
    invoke-virtual {p0, v7}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    invoke-interface {p1, v2, v5, v0}, Lcom/auraudio/music/smartplayer/utils/IniConfigurationScriptPraser$CallBack;->onSubjectItem(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    sget-object v0, Lcom/auraudio/music/smartplayer/utils/IniConfigurationScriptPraser$ParseState;->WHITE_SPACE:Lcom/auraudio/music/smartplayer/utils/IniConfigurationScriptPraser$ParseState;

    .line 111
    .line 112
    :goto_2
    const/4 v7, 0x0

    .line 113
    goto :goto_3

    .line 114
    :cond_3
    const/16 v10, 0x3d

    .line 115
    .line 116
    if-ne v9, v10, :cond_7

    .line 117
    .line 118
    invoke-virtual {p0, v7, v8}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v5

    .line 122
    add-int/lit8 v7, v8, 0x1

    .line 123
    .line 124
    sget-object v0, Lcom/auraudio/music/smartplayer/utils/IniConfigurationScriptPraser$ParseState;->SUBJECT_ITEM_VALUE:Lcom/auraudio/music/smartplayer/utils/IniConfigurationScriptPraser$ParseState;

    .line 125
    .line 126
    goto :goto_3

    .line 127
    :cond_4
    const/16 v10, 0x5d

    .line 128
    .line 129
    if-ne v9, v10, :cond_7

    .line 130
    .line 131
    add-int/lit8 v7, v7, 0x1

    .line 132
    .line 133
    invoke-virtual {p0, v7, v8}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v2

    .line 137
    invoke-interface {p1, v2}, Lcom/auraudio/music/smartplayer/utils/IniConfigurationScriptPraser$CallBack;->onSubject(Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    sget-object v0, Lcom/auraudio/music/smartplayer/utils/IniConfigurationScriptPraser$ParseState;->SUBJECT_ITEM_NAME:Lcom/auraudio/music/smartplayer/utils/IniConfigurationScriptPraser$ParseState;

    .line 141
    .line 142
    goto :goto_2

    .line 143
    :cond_5
    const/16 v0, 0x5b

    .line 144
    .line 145
    if-ne v9, v0, :cond_6

    .line 146
    .line 147
    sget-object v0, Lcom/auraudio/music/smartplayer/utils/IniConfigurationScriptPraser$ParseState;->SUBJECT:Lcom/auraudio/music/smartplayer/utils/IniConfigurationScriptPraser$ParseState;

    .line 148
    .line 149
    move v7, v8

    .line 150
    goto :goto_3

    .line 151
    :cond_6
    sget-object v0, Lcom/auraudio/music/smartplayer/utils/IniConfigurationScriptPraser$ParseState;->SUBJECT_ITEM_NAME:Lcom/auraudio/music/smartplayer/utils/IniConfigurationScriptPraser$ParseState;

    .line 152
    .line 153
    goto :goto_2

    .line 154
    :cond_7
    :goto_3
    add-int/lit8 v8, v8, 0x1

    .line 155
    .line 156
    goto :goto_1

    .line 157
    :cond_8
    invoke-virtual {v3}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object p0

    .line 161
    if-nez p0, :cond_9

    .line 162
    .line 163
    goto :goto_5

    .line 164
    :cond_9
    invoke-virtual {p0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object p0

    .line 168
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 169
    .line 170
    .line 171
    move-result v6

    .line 172
    goto :goto_0

    .line 173
    :cond_a
    :goto_4
    invoke-virtual {v3}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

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
    :try_end_1
    .catch Ljava/io/FileNotFoundException; {:try_start_1 .. :try_end_1} :catch_2
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 185
    goto/16 :goto_0

    .line 186
    .line 187
    :cond_b
    :goto_5
    :try_start_2
    invoke-virtual {v3}, Ljava/io/BufferedReader;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_3

    .line 188
    .line 189
    .line 190
    goto :goto_6

    .line 191
    :catch_3
    move-exception p0

    .line 192
    invoke-static {p0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 193
    .line 194
    .line 195
    :goto_6
    const/4 v1, 0x0

    .line 196
    goto :goto_a

    .line 197
    :catchall_1
    move-exception p0

    .line 198
    goto :goto_b

    .line 199
    :catch_4
    move-exception p0

    .line 200
    goto :goto_7

    .line 201
    :catch_5
    move-exception p0

    .line 202
    goto :goto_8

    .line 203
    :goto_7
    :try_start_3
    invoke-static {p0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 204
    .line 205
    .line 206
    if-eqz v2, :cond_c

    .line 207
    .line 208
    :try_start_4
    invoke-virtual {v2}, Ljava/io/BufferedReader;->close()V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_6

    .line 209
    .line 210
    .line 211
    goto :goto_a

    .line 212
    :catch_6
    move-exception p0

    .line 213
    invoke-static {p0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 214
    .line 215
    .line 216
    goto :goto_a

    .line 217
    :goto_8
    :try_start_5
    invoke-static {p0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 218
    .line 219
    .line 220
    if-eqz v2, :cond_c

    .line 221
    .line 222
    :try_start_6
    invoke-virtual {v2}, Ljava/io/BufferedReader;->close()V
    :try_end_6
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_6

    .line 223
    .line 224
    .line 225
    goto :goto_a

    .line 226
    :catch_7
    :goto_9
    :try_start_7
    const-string p0, "IniConfigurationScript"

    .line 227
    .line 228
    const-string v0, "hiby_test_evn file not found !"

    .line 229
    .line 230
    invoke-static {p0, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    .line 231
    .line 232
    .line 233
    if-eqz v2, :cond_c

    .line 234
    .line 235
    :try_start_8
    invoke-virtual {v2}, Ljava/io/BufferedReader;->close()V
    :try_end_8
    .catch Ljava/io/IOException; {:try_start_8 .. :try_end_8} :catch_6

    .line 236
    .line 237
    .line 238
    :cond_c
    :goto_a
    invoke-interface {p1, v1}, Lcom/auraudio/music/smartplayer/utils/IniConfigurationScriptPraser$CallBack;->onEnd(Z)V

    .line 239
    .line 240
    .line 241
    return-void

    .line 242
    :goto_b
    if-eqz v2, :cond_d

    .line 243
    .line 244
    :try_start_9
    invoke-virtual {v2}, Ljava/io/BufferedReader;->close()V
    :try_end_9
    .catch Ljava/io/IOException; {:try_start_9 .. :try_end_9} :catch_8

    .line 245
    .line 246
    .line 247
    goto :goto_c

    .line 248
    :catch_8
    move-exception p1

    .line 249
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 250
    .line 251
    .line 252
    :cond_d
    :goto_c
    throw p0
.end method
