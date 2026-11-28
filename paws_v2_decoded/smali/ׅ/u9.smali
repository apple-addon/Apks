.class public final synthetic Lׅ/u9;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:Landroid/content/Context;

.field public final synthetic B:Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;

.field public final synthetic X:J

.field public final synthetic x:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;Landroid/content/Context;JLjava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/u9;->B:Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/u9;->A:Landroid/content/Context;

    .line 7
    .line 8
    iput-wide p3, p0, Lׅ/u9;->X:J

    .line 9
    .line 10
    iput-object p5, p0, Lׅ/u9;->x:Ljava/lang/String;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 16

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget-object v2, v1, Lׅ/u9;->B:Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;

    .line 4
    .line 5
    iget-object v0, v1, Lׅ/u9;->A:Landroid/content/Context;

    .line 6
    .line 7
    iget-wide v3, v1, Lׅ/u9;->X:J

    .line 8
    .line 9
    iget-object v5, v1, Lׅ/u9;->x:Ljava/lang/String;

    .line 10
    .line 11
    sget-object v6, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->N:[Ljava/lang/String;

    .line 12
    .line 13
    const-string v6, "runAnalysis path="

    .line 14
    .line 15
    const-wide/16 v7, 0x0

    .line 16
    .line 17
    const-string v9, ""

    .line 18
    .line 19
    const-string v10, "AudioAnalysisLayout"

    .line 20
    .line 21
    const/4 v11, -0x2

    .line 22
    const/4 v12, 0x0

    .line 23
    const/4 v13, 0x0

    .line 24
    cmp-long v14, v3, v7

    .line 25
    .line 26
    if-lez v14, :cond_2

    .line 27
    .line 28
    :try_start_0
    const-string v7, "__RestProvider"

    .line 29
    .line 30
    invoke-virtual {v0, v7}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v7

    .line 34
    instance-of v8, v7, Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 35
    .line 36
    if-eqz v8, :cond_0

    .line 37
    .line 38
    check-cast v7, Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :catchall_0
    move-exception v0

    .line 42
    move-object v8, v12

    .line 43
    move-object v14, v8

    .line 44
    goto/16 :goto_7

    .line 45
    .line 46
    :cond_0
    move-object v7, v12

    .line 47
    :goto_0
    if-eqz v7, :cond_1

    .line 48
    .line 49
    invoke-static {v7, v3, v4}, Lׅ/tt0;->d(Lcom/maxmpz/audioplayer/rest/RestProvider;J)Lׅ/m22;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    goto :goto_1

    .line 54
    :cond_1
    move-object v3, v12

    .line 55
    :goto_1
    if-eqz v3, :cond_2

    .line 56
    .line 57
    iget-boolean v4, v3, Lׅ/m22;->f:Z

    .line 58
    .line 59
    if-eqz v4, :cond_2

    .line 60
    .line 61
    iget-object v4, v3, Lׅ/m22;->у:Ljava/lang/String;

    .line 62
    .line 63
    iget v7, v3, Lׅ/m22;->g:I

    .line 64
    .line 65
    invoke-virtual {v3}, Lׅ/m22;->Н()I

    .line 66
    .line 67
    .line 68
    move-result v3

    .line 69
    goto :goto_2

    .line 70
    :cond_2
    move-object v4, v5

    .line 71
    const/4 v3, 0x0

    .line 72
    const/4 v7, 0x0

    .line 73
    :goto_2
    iget-boolean v8, v2, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->I:Z

    .line 74
    .line 75
    if-nez v8, :cond_3

    .line 76
    .line 77
    new-instance v8, Lׅ/gk1;

    .line 78
    .line 79
    invoke-direct {v8}, Lׅ/gk1;-><init>()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 80
    .line 81
    .line 82
    :try_start_1
    const-string v14, "r"

    .line 83
    .line 84
    iget-object v15, v2, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->L:Landroid/os/CancellationSignal;

    .line 85
    .line 86
    invoke-virtual {v8, v0, v4, v14, v15}, Lׅ/gk1;->р(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Landroid/os/CancellationSignal;)Landroid/os/ParcelFileDescriptor;

    .line 87
    .line 88
    .line 89
    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 90
    :try_start_2
    invoke-static {v8, v12}, Lkotlin/text/CharsKt;->closeFinally(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 91
    .line 92
    .line 93
    move-object v8, v0

    .line 94
    goto :goto_3

    .line 95
    :catchall_1
    move-exception v0

    .line 96
    move-object v3, v0

    .line 97
    :try_start_3
    throw v3
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 98
    :catchall_2
    move-exception v0

    .line 99
    :try_start_4
    invoke-static {v8, v3}, Lkotlin/text/CharsKt;->closeFinally(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 100
    .line 101
    .line 102
    throw v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 103
    :cond_3
    move-object v8, v12

    .line 104
    :goto_3
    :try_start_5
    iget-boolean v0, v2, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->I:Z

    .line 105
    .line 106
    if-nez v0, :cond_5

    .line 107
    .line 108
    new-instance v14, Lcom/maxmpz/audioplayer/decoder/AudioAnalysis;

    .line 109
    .line 110
    invoke-direct {v14, v2}, Lcom/maxmpz/audioplayer/decoder/AudioAnalysis;-><init>(Lׅ/s9;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_4

    .line 111
    .line 112
    .line 113
    :try_start_6
    iput-object v14, v2, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->J:Lcom/maxmpz/audioplayer/decoder/AudioAnalysis;

    .line 114
    .line 115
    iget-boolean v0, v2, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->I:Z

    .line 116
    .line 117
    if-nez v0, :cond_6

    .line 118
    .line 119
    if-eqz v8, :cond_4

    .line 120
    .line 121
    invoke-virtual {v8}, Landroid/os/ParcelFileDescriptor;->getFd()I

    .line 122
    .line 123
    .line 124
    move-result v0

    .line 125
    goto :goto_4

    .line 126
    :catchall_3
    move-exception v0

    .line 127
    goto :goto_7

    .line 128
    :cond_4
    const/4 v0, -0x1

    .line 129
    :goto_4
    invoke-virtual {v14, v4, v0, v7, v3}, Lcom/maxmpz/audioplayer/decoder/AudioAnalysis;->В(Ljava/lang/String;III)I

    .line 130
    .line 131
    .line 132
    move-result v11
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 133
    goto :goto_5

    .line 134
    :catchall_4
    move-exception v0

    .line 135
    move-object v14, v12

    .line 136
    goto :goto_7

    .line 137
    :cond_5
    move-object v14, v12

    .line 138
    :cond_6
    :goto_5
    iput-object v12, v2, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->J:Lcom/maxmpz/audioplayer/decoder/AudioAnalysis;

    .line 139
    .line 140
    if-eqz v14, :cond_7

    .line 141
    .line 142
    invoke-virtual {v14}, Lcom/maxmpz/audioplayer/decoder/AudioAnalysis;->А()V

    .line 143
    .line 144
    .line 145
    :cond_7
    if-eqz v8, :cond_9

    .line 146
    .line 147
    :goto_6
    :try_start_7
    invoke-virtual {v8}, Landroid/os/ParcelFileDescriptor;->close()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_5

    .line 148
    .line 149
    .line 150
    goto :goto_8

    .line 151
    :catchall_5
    move-exception v0

    .line 152
    invoke-static {v10, v9, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 153
    .line 154
    .line 155
    goto :goto_8

    .line 156
    :goto_7
    :try_start_8
    new-instance v3, Ljava/lang/StringBuilder;

    .line 157
    .line 158
    invoke-direct {v3, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 159
    .line 160
    .line 161
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 162
    .line 163
    .line 164
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object v3

    .line 168
    invoke-static {v10, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_6

    .line 169
    .line 170
    .line 171
    iput-object v12, v2, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->J:Lcom/maxmpz/audioplayer/decoder/AudioAnalysis;

    .line 172
    .line 173
    if-eqz v14, :cond_8

    .line 174
    .line 175
    invoke-virtual {v14}, Lcom/maxmpz/audioplayer/decoder/AudioAnalysis;->А()V

    .line 176
    .line 177
    .line 178
    :cond_8
    if-eqz v8, :cond_9

    .line 179
    .line 180
    goto :goto_6

    .line 181
    :cond_9
    :goto_8
    new-instance v0, Lׅ/v9;

    .line 182
    .line 183
    invoke-direct {v0, v11, v13, v2, v14}, Lׅ/v9;-><init>(IILjava/lang/Object;Ljava/lang/Object;)V

    .line 184
    .line 185
    .line 186
    invoke-virtual {v2, v0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 187
    .line 188
    .line 189
    return-void

    .line 190
    :catchall_6
    move-exception v0

    .line 191
    move-object v3, v0

    .line 192
    iput-object v12, v2, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->J:Lcom/maxmpz/audioplayer/decoder/AudioAnalysis;

    .line 193
    .line 194
    if-eqz v14, :cond_a

    .line 195
    .line 196
    invoke-virtual {v14}, Lcom/maxmpz/audioplayer/decoder/AudioAnalysis;->А()V

    .line 197
    .line 198
    .line 199
    :cond_a
    if-eqz v8, :cond_b

    .line 200
    .line 201
    :try_start_9
    invoke-virtual {v8}, Landroid/os/ParcelFileDescriptor;->close()V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_7

    .line 202
    .line 203
    .line 204
    goto :goto_9

    .line 205
    :catchall_7
    move-exception v0

    .line 206
    invoke-static {v10, v9, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 207
    .line 208
    .line 209
    :cond_b
    :goto_9
    throw v3
.end method
