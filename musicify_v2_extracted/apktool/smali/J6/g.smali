.class public final synthetic LJ6/g;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p4, p0, LJ6/g;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LJ6/g;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p2, p0, LJ6/g;->c:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p3, p0, LJ6/g;->d:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget v0, p0, LJ6/g;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LJ6/g;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Landroid/net/Network;

    .line 9
    .line 10
    iget-object v1, p0, LJ6/g;->c:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v1, Ljava/lang/String;

    .line 13
    .line 14
    iget-object p0, p0, LJ6/g;->d:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast p0, Lcom/apple/android/music/utils/y;

    .line 17
    .line 18
    const/4 v2, 0x0

    .line 19
    :try_start_0
    new-instance v3, Ljava/net/URL;

    .line 20
    .line 21
    invoke-direct {v3, v1}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, v3}, Landroid/net/Network;->openConnection(Ljava/net/URL;)Ljava/net/URLConnection;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    const-string v1, "null cannot be cast to non-null type java.net.HttpURLConnection"

    .line 29
    .line 30
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    check-cast v0, Ljava/net/HttpURLConnection;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 34
    .line 35
    const/4 v1, 0x1

    .line 36
    :try_start_1
    invoke-virtual {v0, v1}, Ljava/net/URLConnection;->setDoOutput(Z)V

    .line 37
    .line 38
    .line 39
    const/16 v1, 0xfa0

    .line 40
    .line 41
    invoke-virtual {v0, v1}, Ljava/net/URLConnection;->setConnectTimeout(I)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0, v1}, Ljava/net/URLConnection;->setReadTimeout(I)V

    .line 45
    .line 46
    .line 47
    const-string v1, "POST"

    .line 48
    .line 49
    invoke-virtual {v0, v1}, Ljava/net/HttpURLConnection;->setRequestMethod(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    const-string v1, "SOAPAction"

    .line 53
    .line 54
    const-string v3, "ValidateMobile"

    .line 55
    .line 56
    invoke-virtual {v0, v1, v3}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    const-string v1, "Content-Type"

    .line 60
    .line 61
    const-string v3, "text/xml; charset=utf-8"

    .line 62
    .line 63
    invoke-virtual {v0, v1, v3}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    iget-object v1, p0, Lcom/apple/android/music/utils/y;->q:Ljava/lang/String;

    .line 67
    .line 68
    new-instance v1, Ljava/io/BufferedOutputStream;

    .line 69
    .line 70
    invoke-virtual {v0}, Ljava/net/URLConnection;->getOutputStream()Ljava/io/OutputStream;

    .line 71
    .line 72
    .line 73
    move-result-object v3

    .line 74
    invoke-direct {v1, v3}, Ljava/io/BufferedOutputStream;-><init>(Ljava/io/OutputStream;)V

    .line 75
    .line 76
    .line 77
    iget-object v3, p0, Lcom/apple/android/music/utils/y;->q:Ljava/lang/String;

    .line 78
    .line 79
    invoke-static {v3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    sget-object v4, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 83
    .line 84
    invoke-virtual {v3, v4}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 85
    .line 86
    .line 87
    move-result-object v3

    .line 88
    const-string v4, "getBytes(...)"

    .line 89
    .line 90
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {v1, v3}, Ljava/io/OutputStream;->write([B)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {v1}, Ljava/io/OutputStream;->flush()V

    .line 97
    .line 98
    .line 99
    invoke-virtual {v0}, Ljava/net/HttpURLConnection;->getResponseCode()I

    .line 100
    .line 101
    .line 102
    move-result v1

    .line 103
    iput v1, p0, Lcom/apple/android/music/utils/y;->p:I

    .line 104
    .line 105
    const/16 v3, 0xc8

    .line 106
    .line 107
    if-gt v3, v1, :cond_0

    .line 108
    .line 109
    const/16 v3, 0x12b

    .line 110
    .line 111
    if-gt v1, v3, :cond_0

    .line 112
    .line 113
    new-instance v2, Ljava/io/BufferedReader;

    .line 114
    .line 115
    new-instance v1, Ljava/io/InputStreamReader;

    .line 116
    .line 117
    invoke-virtual {v0}, Ljava/net/URLConnection;->getInputStream()Ljava/io/InputStream;

    .line 118
    .line 119
    .line 120
    move-result-object v3

    .line 121
    invoke-direct {v1, v3}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;)V

    .line 122
    .line 123
    .line 124
    invoke-direct {v2, v1}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V

    .line 125
    .line 126
    .line 127
    goto :goto_0

    .line 128
    :catchall_0
    move-exception p0

    .line 129
    move-object v2, v0

    .line 130
    goto :goto_4

    .line 131
    :catch_0
    move-exception v1

    .line 132
    move-object v2, v0

    .line 133
    goto :goto_2

    .line 134
    :cond_0
    invoke-virtual {v0}, Ljava/net/HttpURLConnection;->getErrorStream()Ljava/io/InputStream;

    .line 135
    .line 136
    .line 137
    move-result-object v1

    .line 138
    if-eqz v1, :cond_1

    .line 139
    .line 140
    new-instance v2, Ljava/io/BufferedReader;

    .line 141
    .line 142
    new-instance v1, Ljava/io/InputStreamReader;

    .line 143
    .line 144
    invoke-virtual {v0}, Ljava/net/HttpURLConnection;->getErrorStream()Ljava/io/InputStream;

    .line 145
    .line 146
    .line 147
    move-result-object v3

    .line 148
    invoke-direct {v1, v3}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;)V

    .line 149
    .line 150
    .line 151
    invoke-direct {v2, v1}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V

    .line 152
    .line 153
    .line 154
    :cond_1
    :goto_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 155
    .line 156
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 157
    .line 158
    .line 159
    if-eqz v2, :cond_2

    .line 160
    .line 161
    :goto_1
    invoke-virtual {v2}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object v3

    .line 165
    if-eqz v3, :cond_2

    .line 166
    .line 167
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 168
    .line 169
    .line 170
    goto :goto_1

    .line 171
    :cond_2
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object v1

    .line 175
    iput-object v1, p0, Lcom/apple/android/music/utils/y;->q:Ljava/lang/String;

    .line 176
    .line 177
    iget-object v1, p0, Lcom/apple/android/music/utils/y;->f:Landroid/os/Handler;

    .line 178
    .line 179
    new-instance v2, Lcom/apple/android/music/utils/E;

    .line 180
    .line 181
    invoke-direct {v2, p0}, Lcom/apple/android/music/utils/E;-><init>(Lcom/apple/android/music/utils/y;)V

    .line 182
    .line 183
    .line 184
    const-wide/16 v3, 0x1f4

    .line 185
    .line 186
    invoke-virtual {v1, v2, v3, v4}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 187
    .line 188
    .line 189
    invoke-virtual {v0}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 190
    .line 191
    .line 192
    goto :goto_3

    .line 193
    :catchall_1
    move-exception p0

    .line 194
    goto :goto_4

    .line 195
    :catch_1
    move-exception v1

    .line 196
    :goto_2
    :try_start_2
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 197
    .line 198
    .line 199
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 200
    .line 201
    .line 202
    const/16 v0, 0x384

    .line 203
    .line 204
    iput v0, p0, Lcom/apple/android/music/utils/y;->p:I

    .line 205
    .line 206
    invoke-virtual {p0}, Lcom/apple/android/music/utils/y;->c()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 207
    .line 208
    .line 209
    if-eqz v2, :cond_3

    .line 210
    .line 211
    invoke-virtual {v2}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 212
    .line 213
    .line 214
    :cond_3
    :goto_3
    return-void

    .line 215
    :goto_4
    if-eqz v2, :cond_4

    .line 216
    .line 217
    invoke-virtual {v2}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 218
    .line 219
    .line 220
    :cond_4
    throw p0

    .line 221
    :pswitch_0
    iget-object v0, p0, LJ6/g;->b:Ljava/lang/Object;

    .line 222
    .line 223
    check-cast v0, LJ6/q;

    .line 224
    .line 225
    iget-object v1, p0, LJ6/g;->c:Ljava/lang/Object;

    .line 226
    .line 227
    check-cast v1, Ljava/util/List;

    .line 228
    .line 229
    iget-object p0, p0, LJ6/g;->d:Ljava/lang/Object;

    .line 230
    .line 231
    check-cast p0, Lcom/apple/android/music/model/CollectionItemView;

    .line 232
    .line 233
    invoke-virtual {v0, v1, p0}, LJ6/q;->a(Ljava/util/List;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 234
    .line 235
    .line 236
    return-void

    .line 237
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
