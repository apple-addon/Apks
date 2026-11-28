.class public Lantlr/PreservingFileWriter;
.super Ljava/io/FileWriter;
.source "SourceFile"


# instance fields
.field protected target_file:Ljava/io/File;

.field protected tmp_file:Ljava/io/File;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuffer;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const-string v1, ".antlr.tmp"

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-direct {p0, v0}, Ljava/io/FileWriter;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    new-instance v0, Ljava/io/File;

    .line 23
    .line 24
    invoke-direct {v0, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    iput-object v0, p0, Lantlr/PreservingFileWriter;->target_file:Ljava/io/File;

    .line 28
    .line 29
    invoke-virtual {v0}, Ljava/io/File;->getParent()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    if-eqz v0, :cond_2

    .line 34
    .line 35
    new-instance v2, Ljava/io/File;

    .line 36
    .line 37
    invoke-direct {v2, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v2}, Ljava/io/File;->exists()Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    const-string v3, "destination directory of \'"

    .line 45
    .line 46
    if-eqz v0, :cond_1

    .line 47
    .line 48
    invoke-virtual {v2}, Ljava/io/File;->canWrite()Z

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    if-eqz v0, :cond_0

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_0
    new-instance v0, Ljava/io/IOException;

    .line 56
    .line 57
    new-instance v1, Ljava/lang/StringBuffer;

    .line 58
    .line 59
    invoke-direct {v1, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 63
    .line 64
    .line 65
    const-string p1, "\' isn\'t writeable"

    .line 66
    .line 67
    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 68
    .line 69
    .line 70
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    invoke-direct {v0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    throw v0

    .line 78
    :cond_1
    new-instance v0, Ljava/io/IOException;

    .line 79
    .line 80
    new-instance v1, Ljava/lang/StringBuffer;

    .line 81
    .line 82
    invoke-direct {v1, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 86
    .line 87
    .line 88
    const-string p1, "\' doesn\'t exist"

    .line 89
    .line 90
    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 91
    .line 92
    .line 93
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    invoke-direct {v0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    throw v0

    .line 101
    :cond_2
    :goto_0
    iget-object v0, p0, Lantlr/PreservingFileWriter;->target_file:Ljava/io/File;

    .line 102
    .line 103
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 104
    .line 105
    .line 106
    move-result v0

    .line 107
    if-eqz v0, :cond_4

    .line 108
    .line 109
    iget-object v0, p0, Lantlr/PreservingFileWriter;->target_file:Ljava/io/File;

    .line 110
    .line 111
    invoke-virtual {v0}, Ljava/io/File;->canWrite()Z

    .line 112
    .line 113
    .line 114
    move-result v0

    .line 115
    if-eqz v0, :cond_3

    .line 116
    .line 117
    goto :goto_1

    .line 118
    :cond_3
    new-instance v0, Ljava/io/IOException;

    .line 119
    .line 120
    new-instance v1, Ljava/lang/StringBuffer;

    .line 121
    .line 122
    const-string v2, "cannot write to \'"

    .line 123
    .line 124
    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 128
    .line 129
    .line 130
    const-string p1, "\'"

    .line 131
    .line 132
    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 133
    .line 134
    .line 135
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object p1

    .line 139
    invoke-direct {v0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    throw v0

    .line 143
    :cond_4
    :goto_1
    new-instance v0, Ljava/io/File;

    .line 144
    .line 145
    new-instance v2, Ljava/lang/StringBuffer;

    .line 146
    .line 147
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object p1

    .line 151
    invoke-direct {v2, p1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    invoke-virtual {v2, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 155
    .line 156
    .line 157
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object p1

    .line 161
    invoke-direct {v0, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 162
    .line 163
    .line 164
    iput-object v0, p0, Lantlr/PreservingFileWriter;->tmp_file:Ljava/io/File;

    .line 165
    .line 166
    return-void
.end method


# virtual methods
.method public close()V
    .locals 13
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    invoke-super {p0}, Ljava/io/FileWriter;->close()V

    .line 3
    .line 4
    .line 5
    const/16 v1, 0x400

    .line 6
    .line 7
    new-array v2, v1, [C

    .line 8
    .line 9
    iget-object v3, p0, Lantlr/PreservingFileWriter;->target_file:Ljava/io/File;

    .line 10
    .line 11
    invoke-virtual {v3}, Ljava/io/File;->length()J

    .line 12
    .line 13
    .line 14
    move-result-wide v3

    .line 15
    iget-object v5, p0, Lantlr/PreservingFileWriter;->tmp_file:Ljava/io/File;

    .line 16
    .line 17
    invoke-virtual {v5}, Ljava/io/File;->length()J

    .line 18
    .line 19
    .line 20
    move-result-wide v5

    .line 21
    const/4 v7, -0x1

    .line 22
    const/4 v8, 0x0

    .line 23
    cmp-long v9, v3, v5

    .line 24
    .line 25
    if-nez v9, :cond_6

    .line 26
    .line 27
    new-array v3, v1, [C

    .line 28
    .line 29
    new-instance v4, Ljava/io/BufferedReader;

    .line 30
    .line 31
    new-instance v5, Ljava/io/FileReader;

    .line 32
    .line 33
    iget-object v6, p0, Lantlr/PreservingFileWriter;->tmp_file:Ljava/io/File;

    .line 34
    .line 35
    invoke-direct {v5, v6}, Ljava/io/FileReader;-><init>(Ljava/io/File;)V

    .line 36
    .line 37
    .line 38
    invoke-direct {v4, v5}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 39
    .line 40
    .line 41
    :try_start_1
    new-instance v5, Ljava/io/BufferedReader;

    .line 42
    .line 43
    new-instance v6, Ljava/io/FileReader;

    .line 44
    .line 45
    iget-object v9, p0, Lantlr/PreservingFileWriter;->target_file:Ljava/io/File;

    .line 46
    .line 47
    invoke-direct {v6, v9}, Ljava/io/FileReader;-><init>(Ljava/io/File;)V

    .line 48
    .line 49
    .line 50
    invoke-direct {v5, v6}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V

    .line 51
    .line 52
    .line 53
    const/4 v6, 0x1

    .line 54
    :goto_0
    if-nez v6, :cond_0

    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_0
    invoke-virtual {v4, v2, v8, v1}, Ljava/io/Reader;->read([CII)I

    .line 58
    .line 59
    .line 60
    move-result v9

    .line 61
    invoke-virtual {v5, v3, v8, v1}, Ljava/io/Reader;->read([CII)I

    .line 62
    .line 63
    .line 64
    move-result v10

    .line 65
    if-eq v9, v10, :cond_1

    .line 66
    .line 67
    const/4 v6, 0x0

    .line 68
    goto :goto_1

    .line 69
    :cond_1
    if-ne v9, v7, :cond_3

    .line 70
    .line 71
    :goto_1
    invoke-virtual {v4}, Ljava/io/Reader;->close()V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v5}, Ljava/io/Reader;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 75
    .line 76
    .line 77
    if-eqz v6, :cond_6

    .line 78
    .line 79
    iget-object v1, p0, Lantlr/PreservingFileWriter;->tmp_file:Ljava/io/File;

    .line 80
    .line 81
    if-eqz v1, :cond_2

    .line 82
    .line 83
    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    .line 84
    .line 85
    .line 86
    move-result v1

    .line 87
    if-eqz v1, :cond_2

    .line 88
    .line 89
    iget-object v1, p0, Lantlr/PreservingFileWriter;->tmp_file:Ljava/io/File;

    .line 90
    .line 91
    invoke-virtual {v1}, Ljava/io/File;->delete()Z

    .line 92
    .line 93
    .line 94
    iput-object v0, p0, Lantlr/PreservingFileWriter;->tmp_file:Ljava/io/File;

    .line 95
    .line 96
    :cond_2
    return-void

    .line 97
    :catchall_0
    move-exception v1

    .line 98
    move-object v3, v0

    .line 99
    goto :goto_5

    .line 100
    :cond_3
    const/4 v10, 0x0

    .line 101
    :goto_2
    if-lt v10, v9, :cond_4

    .line 102
    .line 103
    goto :goto_0

    .line 104
    :cond_4
    :try_start_2
    aget-char v11, v2, v10

    .line 105
    .line 106
    aget-char v12, v3, v10
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 107
    .line 108
    if-eq v11, v12, :cond_5

    .line 109
    .line 110
    const/4 v6, 0x0

    .line 111
    goto :goto_0

    .line 112
    :cond_5
    add-int/lit8 v10, v10, 0x1

    .line 113
    .line 114
    goto :goto_2

    .line 115
    :catchall_1
    move-exception v1

    .line 116
    move-object v3, v0

    .line 117
    move-object v4, v3

    .line 118
    goto :goto_5

    .line 119
    :cond_6
    :try_start_3
    new-instance v4, Ljava/io/BufferedReader;

    .line 120
    .line 121
    new-instance v3, Ljava/io/FileReader;

    .line 122
    .line 123
    iget-object v5, p0, Lantlr/PreservingFileWriter;->tmp_file:Ljava/io/File;

    .line 124
    .line 125
    invoke-direct {v3, v5}, Ljava/io/FileReader;-><init>(Ljava/io/File;)V

    .line 126
    .line 127
    .line 128
    invoke-direct {v4, v3}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 129
    .line 130
    .line 131
    :try_start_4
    new-instance v3, Ljava/io/BufferedWriter;

    .line 132
    .line 133
    new-instance v5, Ljava/io/FileWriter;

    .line 134
    .line 135
    iget-object v6, p0, Lantlr/PreservingFileWriter;->target_file:Ljava/io/File;

    .line 136
    .line 137
    invoke-direct {v5, v6}, Ljava/io/FileWriter;-><init>(Ljava/io/File;)V

    .line 138
    .line 139
    .line 140
    invoke-direct {v3, v5}, Ljava/io/BufferedWriter;-><init>(Ljava/io/Writer;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 141
    .line 142
    .line 143
    :goto_3
    :try_start_5
    invoke-virtual {v4, v2, v8, v1}, Ljava/io/Reader;->read([CII)I

    .line 144
    .line 145
    .line 146
    move-result v5
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 147
    if-ne v5, v7, :cond_8

    .line 148
    .line 149
    :try_start_6
    invoke-virtual {v4}, Ljava/io/Reader;->close()V
    :try_end_6
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_0

    .line 150
    .line 151
    .line 152
    :catch_0
    :try_start_7
    invoke-virtual {v3}, Ljava/io/Writer;->close()V
    :try_end_7
    .catch Ljava/io/IOException; {:try_start_7 .. :try_end_7} :catch_1

    .line 153
    .line 154
    .line 155
    goto :goto_4

    .line 156
    :catch_1
    nop

    .line 157
    :goto_4
    iget-object v1, p0, Lantlr/PreservingFileWriter;->tmp_file:Ljava/io/File;

    .line 158
    .line 159
    if-eqz v1, :cond_7

    .line 160
    .line 161
    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    .line 162
    .line 163
    .line 164
    move-result v1

    .line 165
    if-eqz v1, :cond_7

    .line 166
    .line 167
    iget-object v1, p0, Lantlr/PreservingFileWriter;->tmp_file:Ljava/io/File;

    .line 168
    .line 169
    invoke-virtual {v1}, Ljava/io/File;->delete()Z

    .line 170
    .line 171
    .line 172
    iput-object v0, p0, Lantlr/PreservingFileWriter;->tmp_file:Ljava/io/File;

    .line 173
    .line 174
    :cond_7
    return-void

    .line 175
    :cond_8
    :try_start_8
    invoke-virtual {v3, v2, v8, v5}, Ljava/io/Writer;->write([CII)V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    .line 176
    .line 177
    .line 178
    goto :goto_3

    .line 179
    :catchall_2
    move-exception v1

    .line 180
    :goto_5
    if-eqz v4, :cond_9

    .line 181
    .line 182
    :try_start_9
    invoke-virtual {v4}, Ljava/io/Reader;->close()V
    :try_end_9
    .catch Ljava/io/IOException; {:try_start_9 .. :try_end_9} :catch_2

    .line 183
    .line 184
    .line 185
    goto :goto_6

    .line 186
    :catch_2
    nop

    .line 187
    :cond_9
    :goto_6
    if-eqz v3, :cond_a

    .line 188
    .line 189
    :try_start_a
    invoke-virtual {v3}, Ljava/io/Writer;->close()V
    :try_end_a
    .catch Ljava/io/IOException; {:try_start_a .. :try_end_a} :catch_3

    .line 190
    .line 191
    .line 192
    goto :goto_7

    .line 193
    :catch_3
    nop

    .line 194
    :cond_a
    :goto_7
    iget-object v2, p0, Lantlr/PreservingFileWriter;->tmp_file:Ljava/io/File;

    .line 195
    .line 196
    if-eqz v2, :cond_b

    .line 197
    .line 198
    invoke-virtual {v2}, Ljava/io/File;->exists()Z

    .line 199
    .line 200
    .line 201
    move-result v2

    .line 202
    if-eqz v2, :cond_b

    .line 203
    .line 204
    iget-object v2, p0, Lantlr/PreservingFileWriter;->tmp_file:Ljava/io/File;

    .line 205
    .line 206
    invoke-virtual {v2}, Ljava/io/File;->delete()Z

    .line 207
    .line 208
    .line 209
    iput-object v0, p0, Lantlr/PreservingFileWriter;->tmp_file:Ljava/io/File;

    .line 210
    .line 211
    :cond_b
    throw v1
.end method
