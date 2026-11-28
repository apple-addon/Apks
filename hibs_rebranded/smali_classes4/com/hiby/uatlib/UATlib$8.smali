.class Lcom/hiby/uatlib/UATlib$8;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hiby/uatlib/UATlib;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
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


# virtual methods
.method public run()V
    .locals 7

    .line 1
    invoke-static {}, Lcom/hiby/uatlib/UATlib;->access$800()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_6

    .line 6
    .line 7
    const/16 v0, 0x1000

    .line 8
    .line 9
    new-array v1, v0, [B

    .line 10
    .line 11
    :goto_0
    invoke-static {}, Lcom/hiby/uatlib/UATlib;->access$800()Z

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-eqz v2, :cond_1

    .line 16
    .line 17
    invoke-static {}, Lcom/hiby/uatlib/UATlib;->access$1100()Lcom/hiby/uatlib/CircularByteBuffer;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-virtual {v2}, Lcom/hiby/uatlib/CircularByteBuffer;->available()I

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    if-ge v2, v0, :cond_1

    .line 26
    .line 27
    new-instance v2, Landroid/os/Bundle;

    .line 28
    .line 29
    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    .line 30
    .line 31
    .line 32
    sget-object v3, Lcom/hiby/uatlib/UATlib$Keys;->DataSize:Lcom/hiby/uatlib/UATlib$Keys;

    .line 33
    .line 34
    iget-object v3, v3, Lcom/hiby/uatlib/UATlib$Keys;->name:Ljava/lang/String;

    .line 35
    .line 36
    invoke-virtual {v2, v3, v0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 37
    .line 38
    .line 39
    invoke-static {}, Lcom/hiby/uatlib/UATlib;->access$1100()Lcom/hiby/uatlib/CircularByteBuffer;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    invoke-virtual {v3}, Lcom/hiby/uatlib/CircularByteBuffer;->available()I

    .line 44
    .line 45
    .line 46
    move-result v3

    .line 47
    invoke-static {}, Lcom/hiby/uatlib/UATlib;->access$1200()Lcom/hiby/uatlib/UATlib;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    sget-object v5, Lcom/hiby/uatlib/UATlib$Events;->RequestData:Lcom/hiby/uatlib/UATlib$Events;

    .line 52
    .line 53
    const/4 v6, 0x1

    .line 54
    invoke-static {v4, v5, v2, v6}, Lcom/hiby/uatlib/UATlib;->access$600(Lcom/hiby/uatlib/UATlib;Lcom/hiby/uatlib/UATlib$Events;Landroid/os/Bundle;Z)V

    .line 55
    .line 56
    .line 57
    invoke-static {}, Lcom/hiby/uatlib/UATlib;->access$1100()Lcom/hiby/uatlib/CircularByteBuffer;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    invoke-virtual {v2}, Lcom/hiby/uatlib/CircularByteBuffer;->available()I

    .line 62
    .line 63
    .line 64
    move-result v2

    .line 65
    sub-int/2addr v2, v3

    .line 66
    if-gtz v2, :cond_0

    .line 67
    .line 68
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 69
    .line 70
    .line 71
    move-result-wide v2

    .line 72
    invoke-static {}, Lcom/hiby/uatlib/UATlib;->access$1300()J

    .line 73
    .line 74
    .line 75
    move-result-wide v4

    .line 76
    sub-long/2addr v2, v4

    .line 77
    const-wide/16 v4, 0x1388

    .line 78
    .line 79
    cmp-long v0, v2, v4

    .line 80
    .line 81
    if-ltz v0, :cond_1

    .line 82
    .line 83
    new-instance v0, Landroid/os/Handler;

    .line 84
    .line 85
    invoke-static {}, Lcom/hiby/uatlib/UATlib;->access$900()Landroid/content/Context;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    invoke-virtual {v2}, Landroid/content/Context;->getMainLooper()Landroid/os/Looper;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    invoke-direct {v0, v2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 94
    .line 95
    .line 96
    new-instance v2, Lcom/hiby/uatlib/UATlib$8$1;

    .line 97
    .line 98
    invoke-direct {v2, p0}, Lcom/hiby/uatlib/UATlib$8$1;-><init>(Lcom/hiby/uatlib/UATlib$8;)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {v0, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 102
    .line 103
    .line 104
    goto :goto_1

    .line 105
    :cond_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 106
    .line 107
    .line 108
    move-result-wide v2

    .line 109
    invoke-static {v2, v3}, Lcom/hiby/uatlib/UATlib;->access$1302(J)J

    .line 110
    .line 111
    .line 112
    goto :goto_0

    .line 113
    :cond_1
    :goto_1
    invoke-static {}, Lcom/hiby/uatlib/UATlib;->access$1100()Lcom/hiby/uatlib/CircularByteBuffer;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    invoke-virtual {v0, v1}, Lcom/hiby/uatlib/CircularByteBuffer;->get([B)I

    .line 118
    .line 119
    .line 120
    move-result v0

    .line 121
    const-wide/16 v2, 0x0

    .line 122
    .line 123
    if-lez v0, :cond_5

    .line 124
    .line 125
    invoke-static {}, Lcom/hiby/uatlib/UATlibJNI;->getInstance()Lcom/hiby/uatlib/UATlibJNI;

    .line 126
    .line 127
    .line 128
    move-result-object v4

    .line 129
    invoke-static {}, Lcom/hiby/uatlib/UATlib;->access$400()I

    .line 130
    .line 131
    .line 132
    move-result v5

    .line 133
    invoke-virtual {v4, v5, v1, v0}, Lcom/hiby/uatlib/UATlibJNI;->native_uatlib_write_stream(I[BI)I

    .line 134
    .line 135
    .line 136
    move-result v0

    .line 137
    sget v1, Lcom/hiby/uatlib/UATlibJNI;->UATLIB_ERR_ENCODE_FAIL:I

    .line 138
    .line 139
    const/4 v4, 0x0

    .line 140
    if-ne v0, v1, :cond_2

    .line 141
    .line 142
    invoke-static {}, Lcom/hiby/uatlib/UATlib;->access$200()Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v0

    .line 146
    const-string v1, "encode param error"

    .line 147
    .line 148
    invoke-static {v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 149
    .line 150
    .line 151
    invoke-static {v2, v3}, Lcom/hiby/uatlib/UATlib;->access$702(J)J

    .line 152
    .line 153
    .line 154
    invoke-static {v4}, Lcom/hiby/uatlib/UATlib;->access$802(Z)Z

    .line 155
    .line 156
    .line 157
    goto :goto_2

    .line 158
    :cond_2
    sget v1, Lcom/hiby/uatlib/UATlibJNI;->UATLIB_ERR_MEMORY:I

    .line 159
    .line 160
    if-ne v0, v1, :cond_3

    .line 161
    .line 162
    invoke-static {}, Lcom/hiby/uatlib/UATlib;->access$200()Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v0

    .line 166
    const-string v1, "ualib jni memory error"

    .line 167
    .line 168
    invoke-static {v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 169
    .line 170
    .line 171
    invoke-static {v2, v3}, Lcom/hiby/uatlib/UATlib;->access$702(J)J

    .line 172
    .line 173
    .line 174
    invoke-static {v4}, Lcom/hiby/uatlib/UATlib;->access$802(Z)Z

    .line 175
    .line 176
    .line 177
    goto :goto_2

    .line 178
    :cond_3
    sget v1, Lcom/hiby/uatlib/UATlibJNI;->UATLIB_ERR_WRITE:I

    .line 179
    .line 180
    if-ne v0, v1, :cond_4

    .line 181
    .line 182
    invoke-static {}, Lcom/hiby/uatlib/UATlib;->access$200()Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object v0

    .line 186
    const-string v1, "ualib jni write error"

    .line 187
    .line 188
    invoke-static {v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 189
    .line 190
    .line 191
    invoke-static {v2, v3}, Lcom/hiby/uatlib/UATlib;->access$702(J)J

    .line 192
    .line 193
    .line 194
    invoke-static {v4}, Lcom/hiby/uatlib/UATlib;->access$802(Z)Z

    .line 195
    .line 196
    .line 197
    goto :goto_2

    .line 198
    :cond_4
    if-gez v0, :cond_5

    .line 199
    .line 200
    invoke-static {}, Lcom/hiby/uatlib/UATlib;->access$200()Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object v0

    .line 204
    const-string v1, "ualib jni status error"

    .line 205
    .line 206
    invoke-static {v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 207
    .line 208
    .line 209
    invoke-static {v2, v3}, Lcom/hiby/uatlib/UATlib;->access$702(J)J

    .line 210
    .line 211
    .line 212
    invoke-static {v4}, Lcom/hiby/uatlib/UATlib;->access$802(Z)Z

    .line 213
    .line 214
    .line 215
    :cond_5
    :goto_2
    invoke-static {}, Lcom/hiby/uatlib/UATlib;->access$700()J

    .line 216
    .line 217
    .line 218
    move-result-wide v0

    .line 219
    cmp-long v4, v0, v2

    .line 220
    .line 221
    if-lez v4, :cond_6

    .line 222
    .line 223
    invoke-static {}, Lcom/hiby/uatlib/UATlib;->access$1500()Landroid/os/Handler;

    .line 224
    .line 225
    .line 226
    move-result-object v0

    .line 227
    invoke-static {}, Lcom/hiby/uatlib/UATlib;->access$1400()Ljava/lang/Runnable;

    .line 228
    .line 229
    .line 230
    move-result-object v1

    .line 231
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 232
    .line 233
    .line 234
    :cond_6
    return-void
.end method
