.class Lcom/hiby/dlna/dlnaserver/service/DMSService$DBObserver;
.super Landroid/database/ContentObserver;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hiby/dlna/dlnaserver/service/DMSService;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "DBObserver"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

.field private type:I


# direct methods
.method public constructor <init>(Lcom/hiby/dlna/dlnaserver/service/DMSService;I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$DBObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 2
    .line 3
    new-instance p1, Landroid/os/Handler;

    .line 4
    .line 5
    invoke-direct {p1}, Landroid/os/Handler;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-direct {p0, p1}, Landroid/database/ContentObserver;-><init>(Landroid/os/Handler;)V

    .line 9
    .line 10
    .line 11
    iput p2, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$DBObserver;->type:I

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public onChange(Z)V
    .locals 3

    .line 1
    iget v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$DBObserver;->type:I

    .line 2
    .line 3
    const-string v1, "DMSService"

    .line 4
    .line 5
    if-eqz v0, :cond_a

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    if-eq v0, v2, :cond_8

    .line 9
    .line 10
    const/4 v2, 0x2

    .line 11
    if-eq v0, v2, :cond_6

    .line 12
    .line 13
    const/4 v2, 0x3

    .line 14
    if-eq v0, v2, :cond_4

    .line 15
    .line 16
    const/4 v2, 0x4

    .line 17
    if-eq v0, v2, :cond_2

    .line 18
    .line 19
    const/4 v2, 0x5

    .line 20
    if-eq v0, v2, :cond_0

    .line 21
    .line 22
    goto/16 :goto_0

    .line 23
    .line 24
    :cond_0
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$DBObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 25
    .line 26
    invoke-static {v0}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$300(Lcom/hiby/dlna/dlnaserver/service/DMSService;)Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-nez v0, :cond_1

    .line 31
    .line 32
    return-void

    .line 33
    :cond_1
    const-string v0, "DB of internal-image notify change"

    .line 34
    .line 35
    invoke-static {v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 36
    .line 37
    .line 38
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$DBObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 39
    .line 40
    new-instance v1, Ljava/lang/StringBuilder;

    .line 41
    .line 42
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 43
    .line 44
    .line 45
    const-string v2, "ii,"

    .line 46
    .line 47
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-static {}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$104()I

    .line 51
    .line 52
    .line 53
    move-result v2

    .line 54
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    invoke-static {v0, v1}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$400(Lcom/hiby/dlna/dlnaserver/service/DMSService;Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    goto/16 :goto_0

    .line 65
    .line 66
    :cond_2
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$DBObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 67
    .line 68
    invoke-static {v0}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$200(Lcom/hiby/dlna/dlnaserver/service/DMSService;)Z

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    if-nez v0, :cond_3

    .line 73
    .line 74
    return-void

    .line 75
    :cond_3
    const-string v0, "DB of internal-audio notify change"

    .line 76
    .line 77
    invoke-static {v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 78
    .line 79
    .line 80
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$DBObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 81
    .line 82
    new-instance v1, Ljava/lang/StringBuilder;

    .line 83
    .line 84
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 85
    .line 86
    .line 87
    const-string v2, "ia,"

    .line 88
    .line 89
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    invoke-static {}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$104()I

    .line 93
    .line 94
    .line 95
    move-result v2

    .line 96
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    invoke-static {v0, v1}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$400(Lcom/hiby/dlna/dlnaserver/service/DMSService;Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    goto/16 :goto_0

    .line 107
    .line 108
    :cond_4
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$DBObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 109
    .line 110
    invoke-static {v0}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$000(Lcom/hiby/dlna/dlnaserver/service/DMSService;)Z

    .line 111
    .line 112
    .line 113
    move-result v0

    .line 114
    if-nez v0, :cond_5

    .line 115
    .line 116
    return-void

    .line 117
    :cond_5
    const-string v0, "DB of internal-video notify change"

    .line 118
    .line 119
    invoke-static {v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 120
    .line 121
    .line 122
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$DBObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 123
    .line 124
    new-instance v1, Ljava/lang/StringBuilder;

    .line 125
    .line 126
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 127
    .line 128
    .line 129
    const-string v2, "iv,"

    .line 130
    .line 131
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 132
    .line 133
    .line 134
    invoke-static {}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$104()I

    .line 135
    .line 136
    .line 137
    move-result v2

    .line 138
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 139
    .line 140
    .line 141
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v1

    .line 145
    invoke-static {v0, v1}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$400(Lcom/hiby/dlna/dlnaserver/service/DMSService;Ljava/lang/String;)V

    .line 146
    .line 147
    .line 148
    goto/16 :goto_0

    .line 149
    .line 150
    :cond_6
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$DBObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 151
    .line 152
    invoke-static {v0}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$300(Lcom/hiby/dlna/dlnaserver/service/DMSService;)Z

    .line 153
    .line 154
    .line 155
    move-result v0

    .line 156
    if-nez v0, :cond_7

    .line 157
    .line 158
    return-void

    .line 159
    :cond_7
    const-string v0, "DB of external-image notify change"

    .line 160
    .line 161
    invoke-static {v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 162
    .line 163
    .line 164
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$DBObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 165
    .line 166
    new-instance v1, Ljava/lang/StringBuilder;

    .line 167
    .line 168
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 169
    .line 170
    .line 171
    const-string v2, "ei,"

    .line 172
    .line 173
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 174
    .line 175
    .line 176
    invoke-static {}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$104()I

    .line 177
    .line 178
    .line 179
    move-result v2

    .line 180
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 181
    .line 182
    .line 183
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object v1

    .line 187
    invoke-static {v0, v1}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$400(Lcom/hiby/dlna/dlnaserver/service/DMSService;Ljava/lang/String;)V

    .line 188
    .line 189
    .line 190
    goto :goto_0

    .line 191
    :cond_8
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$DBObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 192
    .line 193
    invoke-static {v0}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$200(Lcom/hiby/dlna/dlnaserver/service/DMSService;)Z

    .line 194
    .line 195
    .line 196
    move-result v0

    .line 197
    if-nez v0, :cond_9

    .line 198
    .line 199
    return-void

    .line 200
    :cond_9
    const-string v0, "DB of external-audio notify change"

    .line 201
    .line 202
    invoke-static {v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 203
    .line 204
    .line 205
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$DBObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 206
    .line 207
    new-instance v1, Ljava/lang/StringBuilder;

    .line 208
    .line 209
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 210
    .line 211
    .line 212
    const-string v2, "ea,"

    .line 213
    .line 214
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 215
    .line 216
    .line 217
    invoke-static {}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$104()I

    .line 218
    .line 219
    .line 220
    move-result v2

    .line 221
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 222
    .line 223
    .line 224
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 225
    .line 226
    .line 227
    move-result-object v1

    .line 228
    invoke-static {v0, v1}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$400(Lcom/hiby/dlna/dlnaserver/service/DMSService;Ljava/lang/String;)V

    .line 229
    .line 230
    .line 231
    goto :goto_0

    .line 232
    :cond_a
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$DBObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 233
    .line 234
    invoke-static {v0}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$000(Lcom/hiby/dlna/dlnaserver/service/DMSService;)Z

    .line 235
    .line 236
    .line 237
    move-result v0

    .line 238
    if-nez v0, :cond_b

    .line 239
    .line 240
    return-void

    .line 241
    :cond_b
    const-string v0, "DB of external-video notify change"

    .line 242
    .line 243
    invoke-static {v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 244
    .line 245
    .line 246
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$DBObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 247
    .line 248
    new-instance v1, Ljava/lang/StringBuilder;

    .line 249
    .line 250
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 251
    .line 252
    .line 253
    const-string v2, "ev,"

    .line 254
    .line 255
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 256
    .line 257
    .line 258
    invoke-static {}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$104()I

    .line 259
    .line 260
    .line 261
    move-result v2

    .line 262
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 263
    .line 264
    .line 265
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 266
    .line 267
    .line 268
    move-result-object v1

    .line 269
    invoke-static {v0, v1}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$400(Lcom/hiby/dlna/dlnaserver/service/DMSService;Ljava/lang/String;)V

    .line 270
    .line 271
    .line 272
    :goto_0
    invoke-super {p0, p1}, Landroid/database/ContentObserver;->onChange(Z)V

    .line 273
    .line 274
    .line 275
    return-void
.end method
