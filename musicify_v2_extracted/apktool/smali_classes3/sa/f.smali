.class public final Lsa/f;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lsa/f$a;
    }
.end annotation


# instance fields
.field public final a:Lsa/l;

.field public final b:Lpa/e$a;

.field public final c:Ljava/lang/String;

.field public d:Lsa/f$a;

.field public final e:Lra/a;

.field public f:Lcom/apple/android/music/remoteclient/generated/SupportedCommandsProtobuf;

.field public g:[Lwc/a;

.field public h:I

.field public final i:Ljava/util/ArrayList;

.field public j:Lpa/a;

.field public k:LNj/J0;

.field public l:Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobuf;


# direct methods
.method public constructor <init>(Lsa/l;Lpa/e$a;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lsa/f;->a:Lsa/l;

    .line 5
    .line 6
    iput-object p2, p0, Lsa/f;->b:Lpa/e$a;

    .line 7
    .line 8
    const-class p2, Lsa/f;

    .line 9
    .line 10
    invoke-virtual {p2}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    iput-object p2, p0, Lsa/f;->c:Ljava/lang/String;

    .line 15
    .line 16
    sget-object p2, Lsa/f$a;->Disconnected:Lsa/f$a;

    .line 17
    .line 18
    iput-object p2, p0, Lsa/f;->d:Lsa/f$a;

    .line 19
    .line 20
    new-instance p2, Lra/a;

    .line 21
    .line 22
    const/4 v0, 0x0

    .line 23
    invoke-direct {p2, v0}, Lra/a;-><init>(I)V

    .line 24
    .line 25
    .line 26
    iput-object p2, p0, Lsa/f;->e:Lra/a;

    .line 27
    .line 28
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/SupportedCommandsProtobuf;->newBuilder()Lcom/apple/android/music/remoteclient/generated/SupportedCommandsProtobuf$Builder;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-virtual {v1}, Lcom/apple/android/music/remoteclient/generated/SupportedCommandsProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/SupportedCommandsProtobuf;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    iput-object v1, p0, Lsa/f;->f:Lcom/apple/android/music/remoteclient/generated/SupportedCommandsProtobuf;

    .line 37
    .line 38
    new-array v0, v0, [Lwc/a;

    .line 39
    .line 40
    iput-object v0, p0, Lsa/f;->g:[Lwc/a;

    .line 41
    .line 42
    const/4 v0, 0x3

    .line 43
    iput v0, p0, Lsa/f;->h:I

    .line 44
    .line 45
    new-instance v0, Ljava/util/ArrayList;

    .line 46
    .line 47
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 48
    .line 49
    .line 50
    iput-object v0, p0, Lsa/f;->i:Ljava/util/ArrayList;

    .line 51
    .line 52
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobuf;->newBuilder()Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobuf$Builder;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobuf;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    iput-object v0, p0, Lsa/f;->l:Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobuf;

    .line 61
    .line 62
    iput-object p0, p1, Lsa/l;->g:Lsa/f;

    .line 63
    .line 64
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;->PlaybackStateProtobuf_Unknown:Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;

    .line 65
    .line 66
    const-string p1, "<set-?>"

    .line 67
    .line 68
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    iput-object p0, p2, Lra/a;->a:Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;

    .line 72
    .line 73
    return-void
.end method

.method public static final a(Lsa/f;Ljava/util/UUID;Ljava/lang/String;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;
    .locals 7

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    instance-of v0, p4, Lsa/g;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    move-object v0, p4

    .line 9
    check-cast v0, Lsa/g;

    .line 10
    .line 11
    iget v1, v0, Lsa/g;->d:I

    .line 12
    .line 13
    const/high16 v2, -0x80000000

    .line 14
    .line 15
    and-int v3, v1, v2

    .line 16
    .line 17
    if-eqz v3, :cond_0

    .line 18
    .line 19
    sub-int/2addr v1, v2

    .line 20
    iput v1, v0, Lsa/g;->d:I

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    new-instance v0, Lsa/g;

    .line 24
    .line 25
    invoke-direct {v0, p0, p4}, Lsa/g;-><init>(Lsa/f;Lgi/c;)V

    .line 26
    .line 27
    .line 28
    :goto_0
    iget-object p4, v0, Lsa/g;->b:Ljava/lang/Object;

    .line 29
    .line 30
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 31
    .line 32
    iget v2, v0, Lsa/g;->d:I

    .line 33
    .line 34
    const/4 v3, 0x1

    .line 35
    const/4 v4, 0x2

    .line 36
    const-string v5, "Handshake failed "

    .line 37
    .line 38
    if-eqz v2, :cond_3

    .line 39
    .line 40
    if-eq v2, v3, :cond_2

    .line 41
    .line 42
    if-ne v2, v4, :cond_1

    .line 43
    .line 44
    iget-object p0, v0, Lsa/g;->a:Lsa/f;

    .line 45
    .line 46
    :try_start_0
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 47
    .line 48
    .line 49
    goto :goto_3

    .line 50
    :catch_0
    move-exception p1

    .line 51
    goto/16 :goto_6

    .line 52
    .line 53
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 54
    .line 55
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 56
    .line 57
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    throw p0

    .line 61
    :cond_2
    iget-object p0, v0, Lsa/g;->a:Lsa/f;

    .line 62
    .line 63
    :try_start_1
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 64
    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_3
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    sget-object p4, Lsa/f$a;->Negotiating:Lsa/f$a;

    .line 71
    .line 72
    iget-object v2, p0, Lsa/f;->d:Lsa/f$a;

    .line 73
    .line 74
    iput-object p4, p0, Lsa/f;->d:Lsa/f$a;

    .line 75
    .line 76
    iget-object v6, p0, Lsa/f;->b:Lpa/e$a;

    .line 77
    .line 78
    invoke-virtual {v6, v2, p4}, Lpa/e$a;->a(Lsa/f$a;Lsa/f$a;)V

    .line 79
    .line 80
    .line 81
    :try_start_2
    invoke-virtual {p1}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    const-string p4, "toString(...)"

    .line 86
    .line 87
    invoke-static {p1, p4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    invoke-static {p1, p2, p3}, Lsa/e;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    iget-object p2, p0, Lsa/f;->a:Lsa/l;

    .line 95
    .line 96
    iput-object p0, v0, Lsa/g;->a:Lsa/f;

    .line 97
    .line 98
    iput v3, v0, Lsa/g;->d:I

    .line 99
    .line 100
    invoke-static {p2, p1, v0}, Lsa/l;->c(Lsa/l;Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;Lgi/c;)Ljava/io/Serializable;

    .line 101
    .line 102
    .line 103
    move-result-object p4

    .line 104
    if-ne p4, v1, :cond_4

    .line 105
    .line 106
    goto :goto_2

    .line 107
    :cond_4
    :goto_1
    check-cast p4, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    .line 108
    .line 109
    invoke-virtual {p4}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasError()Z

    .line 110
    .line 111
    .line 112
    move-result p1

    .line 113
    if-nez p1, :cond_c

    .line 114
    .line 115
    sget-object p1, Lcom/apple/android/music/remoteclient/generated/ConnectionStateProtobuf;->ConnectionStateProtobuf_Connected:Lcom/apple/android/music/remoteclient/generated/ConnectionStateProtobuf;

    .line 116
    .line 117
    invoke-static {p1}, Lsa/e;->c(Lcom/apple/android/music/remoteclient/generated/ConnectionStateProtobuf;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    iget-object p2, p0, Lsa/f;->a:Lsa/l;

    .line 122
    .line 123
    invoke-virtual {p2, p1}, Lsa/l;->a(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;)V

    .line 124
    .line 125
    .line 126
    invoke-static {}, Lsa/e;->b()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    .line 127
    .line 128
    .line 129
    move-result-object p1

    .line 130
    iget-object p2, p0, Lsa/f;->a:Lsa/l;

    .line 131
    .line 132
    iput-object p0, v0, Lsa/g;->a:Lsa/f;

    .line 133
    .line 134
    iput v4, v0, Lsa/g;->d:I

    .line 135
    .line 136
    invoke-static {p2, p1, v0}, Lsa/l;->c(Lsa/l;Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;Lgi/c;)Ljava/io/Serializable;

    .line 137
    .line 138
    .line 139
    move-result-object p4

    .line 140
    if-ne p4, v1, :cond_5

    .line 141
    .line 142
    :goto_2
    return-object v1

    .line 143
    :cond_5
    :goto_3
    check-cast p4, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    .line 144
    .line 145
    invoke-virtual {p4}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasError()Z

    .line 146
    .line 147
    .line 148
    move-result p1

    .line 149
    if-nez p1, :cond_b

    .line 150
    .line 151
    iget-object p1, p0, Lsa/f;->a:Lsa/l;

    .line 152
    .line 153
    iget-object p1, p1, Lsa/l;->d:Lwc/b;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 154
    .line 155
    const/4 p2, 0x0

    .line 156
    const-string p3, "groupActivities"

    .line 157
    .line 158
    if-eqz p1, :cond_a

    .line 159
    .line 160
    :try_start_3
    invoke-interface {p1}, Lwc/b;->state()Lwc/b$b;

    .line 161
    .line 162
    .line 163
    move-result-object p1

    .line 164
    sget-object p4, Lwc/b$b;->CONNECTED:Lwc/b$b;

    .line 165
    .line 166
    const/4 v0, 0x0

    .line 167
    if-ne p1, p4, :cond_6

    .line 168
    .line 169
    move p1, v3

    .line 170
    goto :goto_4

    .line 171
    :cond_6
    move p1, v0

    .line 172
    :goto_4
    if-eqz p1, :cond_9

    .line 173
    .line 174
    sget-object p1, Lsa/f$a;->Connected:Lsa/f$a;

    .line 175
    .line 176
    iget-object v1, p0, Lsa/f;->d:Lsa/f$a;

    .line 177
    .line 178
    iput-object p1, p0, Lsa/f;->d:Lsa/f$a;

    .line 179
    .line 180
    iget-object v2, p0, Lsa/f;->b:Lpa/e$a;

    .line 181
    .line 182
    invoke-virtual {v2, v1, p1}, Lpa/e$a;->a(Lsa/f$a;Lsa/f$a;)V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0

    .line 183
    .line 184
    .line 185
    iget-object p0, p0, Lsa/f;->a:Lsa/l;

    .line 186
    .line 187
    iget-object p0, p0, Lsa/l;->d:Lwc/b;

    .line 188
    .line 189
    if-eqz p0, :cond_8

    .line 190
    .line 191
    invoke-interface {p0}, Lwc/b;->state()Lwc/b$b;

    .line 192
    .line 193
    .line 194
    move-result-object p0

    .line 195
    if-ne p0, p4, :cond_7

    .line 196
    .line 197
    goto :goto_5

    .line 198
    :cond_7
    move v3, v0

    .line 199
    :goto_5
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 200
    .line 201
    .line 202
    move-result-object p0

    .line 203
    return-object p0

    .line 204
    :cond_8
    invoke-static {p3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 205
    .line 206
    .line 207
    throw p2

    .line 208
    :cond_9
    :try_start_4
    new-instance p1, Ljava/lang/RuntimeException;

    .line 209
    .line 210
    const-string p2, "Session ended while establishing the connection"

    .line 211
    .line 212
    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 213
    .line 214
    .line 215
    throw p1

    .line 216
    :cond_a
    invoke-static {p3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 217
    .line 218
    .line 219
    throw p2

    .line 220
    :cond_b
    new-instance p1, Ljava/lang/RuntimeException;

    .line 221
    .line 222
    invoke-virtual {p4}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getError()Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;

    .line 223
    .line 224
    .line 225
    move-result-object p2

    .line 226
    new-instance p3, Ljava/lang/StringBuilder;

    .line 227
    .line 228
    invoke-direct {p3, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 229
    .line 230
    .line 231
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 232
    .line 233
    .line 234
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 235
    .line 236
    .line 237
    move-result-object p2

    .line 238
    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 239
    .line 240
    .line 241
    throw p1

    .line 242
    :cond_c
    new-instance p1, Ljava/lang/RuntimeException;

    .line 243
    .line 244
    invoke-virtual {p4}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getError()Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;

    .line 245
    .line 246
    .line 247
    move-result-object p2

    .line 248
    new-instance p3, Ljava/lang/StringBuilder;

    .line 249
    .line 250
    invoke-direct {p3, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 251
    .line 252
    .line 253
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 254
    .line 255
    .line 256
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 257
    .line 258
    .line 259
    move-result-object p2

    .line 260
    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 261
    .line 262
    .line 263
    throw p1
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 264
    :goto_6
    iget-object p2, p0, Lsa/f;->c:Ljava/lang/String;

    .line 265
    .line 266
    sget-object p2, Lsa/f$a;->Disconnected:Lsa/f$a;

    .line 267
    .line 268
    iget-object p3, p0, Lsa/f;->d:Lsa/f$a;

    .line 269
    .line 270
    iput-object p2, p0, Lsa/f;->d:Lsa/f$a;

    .line 271
    .line 272
    iget-object p0, p0, Lsa/f;->b:Lpa/e$a;

    .line 273
    .line 274
    invoke-virtual {p0, p3, p2}, Lpa/e$a;->a(Lsa/f$a;Lsa/f$a;)V

    .line 275
    .line 276
    .line 277
    throw p1
.end method


# virtual methods
.method public final b(Lpa/a;)V
    .locals 3

    .line 1
    const-string v0, "withJoinParams"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lpa/a;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lsa/f;->k:LNj/J0;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    const-string v1, "Cancel old join process because a new join arrived."

    .line 14
    .line 15
    invoke-static {v0, v1}, LNj/u0;->f(LNj/r0;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    iput-object p1, p0, Lsa/f;->j:Lpa/a;

    .line 19
    .line 20
    iget-object p0, p0, Lsa/f;->a:Lsa/l;

    .line 21
    .line 22
    invoke-virtual {p1}, Lpa/a;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    new-instance v0, LBa/q;

    .line 26
    .line 27
    const/16 v1, 0x9

    .line 28
    .line 29
    invoke-direct {v0, v1}, LBa/q;-><init>(I)V

    .line 30
    .line 31
    .line 32
    new-instance v1, LV/t;

    .line 33
    .line 34
    const/4 v2, 0x4

    .line 35
    invoke-direct {v1, p0, v2, p1}, LV/t;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    iget-object p1, p0, Lsa/l;->i:Ljava/util/ArrayList;

    .line 39
    .line 40
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 41
    .line 42
    .line 43
    iget-object v2, p0, Lsa/l;->h:LNj/O;

    .line 44
    .line 45
    invoke-virtual {v2}, LNj/x0;->z()Z

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    if-eqz v2, :cond_2

    .line 50
    .line 51
    iget-object p0, p0, Lsa/l;->d:Lwc/b;

    .line 52
    .line 53
    if-eqz p0, :cond_1

    .line 54
    .line 55
    invoke-interface {p0}, Lwc/b;->state()Lwc/b$b;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    invoke-virtual {v0, p0}, LBa/q;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    check-cast p0, Ljava/lang/Boolean;

    .line 64
    .line 65
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 66
    .line 67
    .line 68
    move-result p0

    .line 69
    if-eqz p0, :cond_2

    .line 70
    .line 71
    invoke-virtual {v1}, LV/t;->invoke()Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    return-void

    .line 75
    :cond_1
    const-string p0, "groupActivities"

    .line 76
    .line 77
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    const/4 p0, 0x0

    .line 81
    throw p0

    .line 82
    :cond_2
    new-instance p0, Lsa/l$b;

    .line 83
    .line 84
    invoke-direct {p0, v0, v1}, Lsa/l$b;-><init>(LBa/q;LV/t;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {p1, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    return-void
.end method

.method public final c()V
    .locals 3

    .line 1
    sget-object v0, Lsa/f$a;->Disconnected:Lsa/f$a;

    .line 2
    .line 3
    iget-object v1, p0, Lsa/f;->d:Lsa/f$a;

    .line 4
    .line 5
    iput-object v0, p0, Lsa/f;->d:Lsa/f$a;

    .line 6
    .line 7
    iget-object v2, p0, Lsa/f;->b:Lpa/e$a;

    .line 8
    .line 9
    invoke-virtual {v2, v1, v0}, Lpa/e$a;->a(Lsa/f$a;Lsa/f$a;)V

    .line 10
    .line 11
    .line 12
    iget-object p0, p0, Lsa/f;->a:Lsa/l;

    .line 13
    .line 14
    iget-object v0, p0, Lsa/l;->d:Lwc/b;

    .line 15
    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    invoke-interface {v0}, Lwc/b;->c()V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lsa/l;->e:Lsa/d;

    .line 22
    .line 23
    iget-object v0, v0, Lsa/d;->b:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast v0, Ljava/util/ArrayList;

    .line 26
    .line 27
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 28
    .line 29
    .line 30
    iget-object p0, p0, Lsa/l;->i:Ljava/util/ArrayList;

    .line 31
    .line 32
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0}, Ljava/util/ArrayList;->clear()V

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :cond_0
    const-string p0, "groupActivities"

    .line 40
    .line 41
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    const/4 p0, 0x0

    .line 45
    throw p0
.end method

.method public final d(Lgi/c;)Ljava/lang/Object;
    .locals 7

    .line 1
    instance-of v0, p1, Lsa/j;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lsa/j;

    .line 7
    .line 8
    iget v1, v0, Lsa/j;->f:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lsa/j;->f:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lsa/j;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lsa/j;-><init>(Lsa/f;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lsa/j;->d:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lsa/j;->f:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-object p0, v0, Lsa/j;->c:Lkotlin/Pair;

    .line 37
    .line 38
    iget-object v2, v0, Lsa/j;->b:Ljava/util/Iterator;

    .line 39
    .line 40
    iget-object v4, v0, Lsa/j;->a:Lsa/f;

    .line 41
    .line 42
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    goto :goto_2

    .line 46
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 47
    .line 48
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 49
    .line 50
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    throw p0

    .line 54
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    iget-object p1, p0, Lsa/f;->i:Ljava/util/ArrayList;

    .line 58
    .line 59
    const-string v2, "<this>"

    .line 60
    .line 61
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    monitor-enter p1

    .line 65
    :try_start_0
    invoke-static {p1}, Lbi/v;->M0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    invoke-virtual {p1}, Ljava/util/ArrayList;->clear()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 70
    .line 71
    .line 72
    monitor-exit p1

    .line 73
    check-cast v2, Ljava/lang/Iterable;

    .line 74
    .line 75
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    move-object v2, p1

    .line 80
    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 81
    .line 82
    .line 83
    move-result p1

    .line 84
    if-eqz p1, :cond_4

    .line 85
    .line 86
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    check-cast p1, Lkotlin/Pair;

    .line 91
    .line 92
    iget-object v4, p0, Lsa/f;->c:Ljava/lang/String;

    .line 93
    .line 94
    invoke-virtual {p1}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v4

    .line 98
    check-cast v4, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    .line 99
    .line 100
    invoke-virtual {v4}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getType()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageType;

    .line 101
    .line 102
    .line 103
    move-result-object v4

    .line 104
    invoke-virtual {v4}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    iget-object v4, p0, Lsa/f;->a:Lsa/l;

    .line 108
    .line 109
    invoke-virtual {p1}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object v5

    .line 113
    check-cast v5, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    .line 114
    .line 115
    iput-object p0, v0, Lsa/j;->a:Lsa/f;

    .line 116
    .line 117
    iput-object v2, v0, Lsa/j;->b:Ljava/util/Iterator;

    .line 118
    .line 119
    iput-object p1, v0, Lsa/j;->c:Lkotlin/Pair;

    .line 120
    .line 121
    iput v3, v0, Lsa/j;->f:I

    .line 122
    .line 123
    invoke-static {v4, v5, v0}, Lsa/l;->c(Lsa/l;Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;Lgi/c;)Ljava/io/Serializable;

    .line 124
    .line 125
    .line 126
    move-result-object v4

    .line 127
    if-ne v4, v1, :cond_3

    .line 128
    .line 129
    return-object v1

    .line 130
    :cond_3
    move-object v6, v4

    .line 131
    move-object v4, p0

    .line 132
    move-object p0, p1

    .line 133
    move-object p1, v6

    .line 134
    :goto_2
    check-cast p1, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    .line 135
    .line 136
    invoke-virtual {p0}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    move-result-object p0

    .line 140
    check-cast p0, LNj/r;

    .line 141
    .line 142
    invoke-interface {p0, p1}, LNj/r;->u(Ljava/lang/Object;)Z

    .line 143
    .line 144
    .line 145
    move-object p0, v4

    .line 146
    goto :goto_1

    .line 147
    :cond_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 148
    .line 149
    return-object p0

    .line 150
    :catchall_0
    move-exception p0

    .line 151
    monitor-exit p1

    .line 152
    throw p0
.end method

.method public final e(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;Lgi/c;)Ljava/lang/Object;
    .locals 6

    .line 1
    instance-of v0, p2, Lsa/k;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lsa/k;

    .line 7
    .line 8
    iget v1, v0, Lsa/k;->e:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lsa/k;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lsa/k;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lsa/k;-><init>(Lsa/f;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lsa/k;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lsa/k;->e:I

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_3

    .line 34
    .line 35
    if-eq v2, v4, :cond_2

    .line 36
    .line 37
    if-ne v2, v3, :cond_1

    .line 38
    .line 39
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    goto :goto_3

    .line 43
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 44
    .line 45
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 46
    .line 47
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    throw p0

    .line 51
    :cond_2
    iget-object p1, v0, Lsa/k;->b:Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    .line 52
    .line 53
    iget-object p0, v0, Lsa/k;->a:Lsa/f;

    .line 54
    .line 55
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_3
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    iget-object p2, p0, Lsa/f;->d:Lsa/f$a;

    .line 63
    .line 64
    invoke-virtual {p2}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    iget-object p2, p0, Lsa/f;->i:Ljava/util/ArrayList;

    .line 68
    .line 69
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    .line 70
    .line 71
    .line 72
    iget-object v2, p0, Lsa/f;->d:Lsa/f$a;

    .line 73
    .line 74
    sget-object v5, Lsa/f$a;->ReConnecting:Lsa/f$a;

    .line 75
    .line 76
    if-ne v2, v5, :cond_4

    .line 77
    .line 78
    new-instance p0, Lkotlin/Pair;

    .line 79
    .line 80
    new-instance v0, LNj/s;

    .line 81
    .line 82
    invoke-direct {v0}, LNj/s;-><init>()V

    .line 83
    .line 84
    .line 85
    invoke-direct {p0, p1, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {p2, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 89
    .line 90
    .line 91
    invoke-static {p2}, Lbi/v;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    check-cast p0, Lkotlin/Pair;

    .line 96
    .line 97
    invoke-virtual {p0}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object p0

    .line 101
    check-cast p0, LNj/N;

    .line 102
    .line 103
    return-object p0

    .line 104
    :cond_4
    iput-object p0, v0, Lsa/k;->a:Lsa/f;

    .line 105
    .line 106
    iput-object p1, v0, Lsa/k;->b:Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    .line 107
    .line 108
    iput v4, v0, Lsa/k;->e:I

    .line 109
    .line 110
    invoke-virtual {p0, v0}, Lsa/f;->d(Lgi/c;)Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object p2

    .line 114
    if-ne p2, v1, :cond_5

    .line 115
    .line 116
    goto :goto_2

    .line 117
    :cond_5
    :goto_1
    iget-object p0, p0, Lsa/f;->a:Lsa/l;

    .line 118
    .line 119
    const/4 p2, 0x0

    .line 120
    iput-object p2, v0, Lsa/k;->a:Lsa/f;

    .line 121
    .line 122
    iput-object p2, v0, Lsa/k;->b:Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    .line 123
    .line 124
    iput v3, v0, Lsa/k;->e:I

    .line 125
    .line 126
    invoke-static {p0, p1, v0}, Lsa/l;->c(Lsa/l;Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;Lgi/c;)Ljava/io/Serializable;

    .line 127
    .line 128
    .line 129
    move-result-object p2

    .line 130
    if-ne p2, v1, :cond_6

    .line 131
    .line 132
    :goto_2
    return-object v1

    .line 133
    :cond_6
    :goto_3
    check-cast p2, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    .line 134
    .line 135
    new-instance p0, LNj/s;

    .line 136
    .line 137
    invoke-direct {p0}, LNj/s;-><init>()V

    .line 138
    .line 139
    .line 140
    invoke-virtual {p0, p2}, LNj/x0;->m0(Ljava/lang/Object;)Z

    .line 141
    .line 142
    .line 143
    return-object p0
.end method
