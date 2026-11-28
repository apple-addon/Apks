.class public Lcom/auraudio/music/media/api/protocol/core/MainDataReceiver;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/media/api/protocol/core/base/DataReceiver;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/auraudio/music/media/api/protocol/core/base/DataReceiver<",
        "Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvCommand;",
        ">;"
    }
.end annotation


# instance fields
.field private final mByteBuffer:Ljava/nio/ByteBuffer;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/16 v0, 0x1000

    .line 5
    .line 6
    invoke-static {v0}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iput-object v0, p0, Lcom/auraudio/music/media/api/protocol/core/MainDataReceiver;->mByteBuffer:Ljava/nio/ByteBuffer;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->clear()Ljava/nio/Buffer;

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public adaptReceive([B)Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvCommand;
    .locals 5

    const/4 v0, 0x2

    .line 2
    new-array v1, v0, [B

    const/4 v2, 0x3

    const/4 v3, 0x0

    .line 3
    invoke-static {p1, v2, v1, v3, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 4
    invoke-static {v1}, Lcom/hiby/music/smartlink/tools/ByteUtil;->byteToInt([B)I

    move-result v0

    .line 5
    array-length v1, p1

    add-int/lit8 v1, v1, -0xe

    new-array v2, v1, [B

    const/16 v4, 0xb

    .line 6
    invoke-static {p1, v4, v2, v3, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    const/16 v1, 0x1001

    if-eq v0, v1, :cond_11

    const/16 v1, 0x1002

    if-eq v0, v1, :cond_11

    const/16 v1, 0x1003

    if-eq v0, v1, :cond_11

    const/16 v1, 0x1004

    if-eq v0, v1, :cond_11

    const/16 v1, 0x1005

    if-ne v0, v1, :cond_0

    goto/16 :goto_0

    :cond_0
    const/16 v1, 0x4005

    if-ne v0, v1, :cond_1

    .line 7
    :try_start_0
    new-instance v1, Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvFileListReq;

    invoke-direct {v1, p1, v2, v0}, Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvFileListReq;-><init>([B[BI)V

    goto/16 :goto_2

    :catch_0
    move-exception p1

    goto/16 :goto_1

    :cond_1
    const v1, 0xc001

    if-ne v0, v1, :cond_2

    .line 8
    new-instance v1, Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvAck;

    invoke-direct {v1, p1, v2, v0}, Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvAck;-><init>([B[BI)V

    goto/16 :goto_2

    :cond_2
    const/16 v1, 0x2001

    if-ne v0, v1, :cond_3

    .line 9
    new-instance v1, Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvPlayerPlayReq;

    invoke-direct {v1, p1, v2, v0}, Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvPlayerPlayReq;-><init>([B[BI)V

    goto/16 :goto_2

    :cond_3
    const/16 v1, 0x1006

    if-ne v0, v1, :cond_4

    .line 10
    new-instance v1, Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvAlbumDetailReq;

    invoke-direct {v1, p1, v2, v0}, Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvAlbumDetailReq;-><init>([B[BI)V

    goto/16 :goto_2

    :cond_4
    const/16 v1, 0x1007

    if-ne v0, v1, :cond_5

    .line 11
    new-instance v1, Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvArtistDetailReq;

    invoke-direct {v1, p1, v2, v0}, Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvArtistDetailReq;-><init>([B[BI)V

    goto/16 :goto_2

    :cond_5
    const/16 v1, 0x1008

    if-ne v0, v1, :cond_6

    .line 12
    new-instance v1, Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvAlbumArtistDetailReq;

    invoke-direct {v1, p1, v2, v0}, Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvAlbumArtistDetailReq;-><init>([B[BI)V

    goto/16 :goto_2

    :cond_6
    const/16 v1, 0x100a

    if-ne v0, v1, :cond_7

    .line 13
    new-instance v1, Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvSongDetailReq;

    invoke-direct {v1, p1, v2, v0}, Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvSongDetailReq;-><init>([B[BI)V

    goto/16 :goto_2

    :cond_7
    const/16 v1, 0x1009

    if-ne v0, v1, :cond_8

    .line 14
    new-instance v1, Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvGenreDetailReq;

    invoke-direct {v1, p1, v2, v0}, Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvGenreDetailReq;-><init>([B[BI)V

    goto :goto_2

    :cond_8
    const/16 v1, 0x100e

    if-ne v0, v1, :cond_9

    .line 15
    new-instance v1, Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvSongCoverReq;

    invoke-direct {v1, p1, v2, v0}, Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvSongCoverReq;-><init>([B[BI)V

    goto :goto_2

    :cond_9
    const/16 v1, 0x2005

    if-ne v0, v1, :cond_a

    .line 16
    new-instance v1, Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvAddToNextReq;

    invoke-direct {v1, p1, v2, v0}, Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvAddToNextReq;-><init>([B[BI)V

    goto :goto_2

    :cond_a
    const/16 v1, 0x2006

    if-ne v0, v1, :cond_b

    .line 17
    new-instance v1, Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvSeekToReq;

    invoke-direct {v1, p1, v2, v0}, Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvSeekToReq;-><init>([B[BI)V

    goto :goto_2

    :cond_b
    const/16 v1, 0x2007

    if-ne v0, v1, :cond_c

    .line 18
    new-instance v1, Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvTogglePlayModeReq;

    invoke-direct {v1, p1, v2, v0}, Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvTogglePlayModeReq;-><init>([B[BI)V

    goto :goto_2

    :cond_c
    const/16 v1, 0x2009

    if-ne v0, v1, :cond_d

    .line 19
    new-instance v1, Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvAdjustVolumeReq;

    invoke-direct {v1, p1, v2, v0}, Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvAdjustVolumeReq;-><init>([B[BI)V

    goto :goto_2

    :cond_d
    const/16 v1, 0x200a

    if-ne v0, v1, :cond_e

    .line 20
    new-instance v1, Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvQueueReq;

    invoke-direct {v1, p1, v2, v0}, Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvQueueReq;-><init>([B[BI)V

    goto :goto_2

    :cond_e
    const/16 v1, 0x200b

    if-ne v0, v1, :cond_f

    .line 21
    new-instance v1, Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvPlayerCurrentInfoReq;

    invoke-direct {v1, p1, v2, v0}, Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvPlayerCurrentInfoReq;-><init>([B[BI)V

    goto :goto_2

    :cond_f
    const/16 v1, 0x200c

    if-ne v0, v1, :cond_10

    .line 22
    new-instance v1, Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvPlayerCurrentCoverReq;

    invoke-direct {v1, p1, v2, v0}, Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvPlayerCurrentCoverReq;-><init>([B[BI)V

    goto :goto_2

    .line 23
    :cond_10
    new-instance v1, Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvBase;

    invoke-direct {v1, p1, v2, v0}, Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvBase;-><init>([B[BI)V

    goto :goto_2

    .line 24
    :cond_11
    :goto_0
    new-instance v1, Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvListReq;

    invoke-direct {v1, p1, v2, v0}, Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvListReq;-><init>([B[BI)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    .line 25
    :goto_1
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    const/4 v1, 0x0

    :goto_2
    return-object v1
.end method

.method public bridge synthetic adaptReceive([B)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/media/api/protocol/core/MainDataReceiver;->adaptReceive([B)Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvCommand;

    move-result-object p1

    return-object p1
.end method

.method public onReceive(Lcom/auraudio/music/media/api/protocol/core/base/ValidData;[BII)V
    .locals 6

    .line 1
    :try_start_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "MainDataReceiver received="

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-static {p2, p3, p4}, Lcom/hiby/music/smartlink/tools/ByteUtil;->bytes2HexStr([BII)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-static {v0}, Lcom/hiby/music/sdk/util/LogPlus;->e(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    new-array v0, p4, [B

    .line 26
    .line 27
    const/4 v1, 0x0

    .line 28
    invoke-static {p2, v1, v0, p3, p4}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 29
    .line 30
    .line 31
    :try_start_1
    iget-object p3, p0, Lcom/auraudio/music/media/api/protocol/core/MainDataReceiver;->mByteBuffer:Ljava/nio/ByteBuffer;

    .line 32
    .line 33
    invoke-virtual {p3, p2, v1, p4}, Ljava/nio/ByteBuffer;->put([BII)Ljava/nio/ByteBuffer;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :catchall_0
    move-exception p1

    .line 38
    goto/16 :goto_6

    .line 39
    .line 40
    :catch_0
    move-exception p2

    .line 41
    :try_start_2
    invoke-virtual {p2}, Ljava/lang/Throwable;->printStackTrace()V

    .line 42
    .line 43
    .line 44
    iget-object p2, p0, Lcom/auraudio/music/media/api/protocol/core/MainDataReceiver;->mByteBuffer:Ljava/nio/ByteBuffer;

    .line 45
    .line 46
    invoke-virtual {p2}, Ljava/nio/ByteBuffer;->clear()Ljava/nio/Buffer;

    .line 47
    .line 48
    .line 49
    :goto_0
    iget-object p2, p0, Lcom/auraudio/music/media/api/protocol/core/MainDataReceiver;->mByteBuffer:Ljava/nio/ByteBuffer;

    .line 50
    .line 51
    invoke-virtual {p2}, Ljava/nio/ByteBuffer;->flip()Ljava/nio/Buffer;

    .line 52
    .line 53
    .line 54
    :cond_0
    :goto_1
    iget-object p2, p0, Lcom/auraudio/music/media/api/protocol/core/MainDataReceiver;->mByteBuffer:Ljava/nio/ByteBuffer;

    .line 55
    .line 56
    invoke-virtual {p2}, Ljava/nio/Buffer;->remaining()I

    .line 57
    .line 58
    .line 59
    move-result p2

    .line 60
    sget p3, Lcom/auraudio/music/media/api/protocol/core/Protocol;->MIN_PACK_LEN:I

    .line 61
    .line 62
    if-lt p2, p3, :cond_5

    .line 63
    .line 64
    iget-object p3, p0, Lcom/auraudio/music/media/api/protocol/core/MainDataReceiver;->mByteBuffer:Ljava/nio/ByteBuffer;

    .line 65
    .line 66
    invoke-virtual {p3}, Ljava/nio/ByteBuffer;->mark()Ljava/nio/Buffer;

    .line 67
    .line 68
    .line 69
    iget-object p3, p0, Lcom/auraudio/music/media/api/protocol/core/MainDataReceiver;->mByteBuffer:Ljava/nio/ByteBuffer;

    .line 70
    .line 71
    invoke-virtual {p3}, Ljava/nio/Buffer;->position()I

    .line 72
    .line 73
    .line 74
    move-result p3

    .line 75
    sget-object p4, Lcom/auraudio/music/media/api/protocol/core/Protocol;->FRAME_HEAD:[B

    .line 76
    .line 77
    array-length v0, p4

    .line 78
    const/4 v2, 0x0

    .line 79
    :goto_2
    const/4 v3, 0x1

    .line 80
    if-ge v2, v0, :cond_2

    .line 81
    .line 82
    aget-byte v4, p4, v2

    .line 83
    .line 84
    iget-object v5, p0, Lcom/auraudio/music/media/api/protocol/core/MainDataReceiver;->mByteBuffer:Ljava/nio/ByteBuffer;

    .line 85
    .line 86
    invoke-virtual {v5}, Ljava/nio/ByteBuffer;->get()B

    .line 87
    .line 88
    .line 89
    move-result v5

    .line 90
    if-eq v5, v4, :cond_1

    .line 91
    .line 92
    iget-object p2, p0, Lcom/auraudio/music/media/api/protocol/core/MainDataReceiver;->mByteBuffer:Ljava/nio/ByteBuffer;

    .line 93
    .line 94
    add-int/2addr p3, v3

    .line 95
    invoke-virtual {p2, p3}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 96
    .line 97
    .line 98
    goto :goto_1

    .line 99
    :catch_1
    move-exception p1

    .line 100
    goto :goto_4

    .line 101
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 102
    .line 103
    goto :goto_2

    .line 104
    :cond_2
    const/4 p3, 0x2

    .line 105
    new-array p3, p3, [B

    .line 106
    .line 107
    iget-object p4, p0, Lcom/auraudio/music/media/api/protocol/core/MainDataReceiver;->mByteBuffer:Ljava/nio/ByteBuffer;

    .line 108
    .line 109
    const/4 v0, 0x5

    .line 110
    invoke-virtual {p4, v0}, Ljava/nio/ByteBuffer;->get(I)B

    .line 111
    .line 112
    .line 113
    move-result p4

    .line 114
    aput-byte p4, p3, v1

    .line 115
    .line 116
    iget-object p4, p0, Lcom/auraudio/music/media/api/protocol/core/MainDataReceiver;->mByteBuffer:Ljava/nio/ByteBuffer;

    .line 117
    .line 118
    const/4 v0, 0x6

    .line 119
    invoke-virtual {p4, v0}, Ljava/nio/ByteBuffer;->get(I)B

    .line 120
    .line 121
    .line 122
    move-result p4

    .line 123
    aput-byte p4, p3, v3

    .line 124
    .line 125
    invoke-static {p3}, Lcom/hiby/music/smartlink/tools/ByteUtil;->byteToInt([B)I

    .line 126
    .line 127
    .line 128
    move-result p3

    .line 129
    sget p4, Lcom/auraudio/music/media/api/protocol/core/Protocol;->MIN_PACK_LEN:I

    .line 130
    .line 131
    add-int/2addr p4, p3

    .line 132
    if-ge p2, p4, :cond_3

    .line 133
    .line 134
    iget-object p1, p0, Lcom/auraudio/music/media/api/protocol/core/MainDataReceiver;->mByteBuffer:Ljava/nio/ByteBuffer;

    .line 135
    .line 136
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->reset()Ljava/nio/Buffer;

    .line 137
    .line 138
    .line 139
    goto :goto_3

    .line 140
    :cond_3
    iget-object p2, p0, Lcom/auraudio/music/media/api/protocol/core/MainDataReceiver;->mByteBuffer:Ljava/nio/ByteBuffer;

    .line 141
    .line 142
    invoke-virtual {p2}, Ljava/nio/ByteBuffer;->reset()Ljava/nio/Buffer;

    .line 143
    .line 144
    .line 145
    if-nez p3, :cond_4

    .line 146
    .line 147
    const-string p1, "###\u6570\u636e\u5f02\u5e38###"

    .line 148
    .line 149
    invoke-static {p1}, Lcom/hiby/music/sdk/util/LogPlus;->e(Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    iget-object p1, p0, Lcom/auraudio/music/media/api/protocol/core/MainDataReceiver;->mByteBuffer:Ljava/nio/ByteBuffer;

    .line 153
    .line 154
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->clear()Ljava/nio/Buffer;

    .line 155
    .line 156
    .line 157
    goto :goto_3

    .line 158
    :cond_4
    new-array p2, p4, [B

    .line 159
    .line 160
    iget-object p3, p0, Lcom/auraudio/music/media/api/protocol/core/MainDataReceiver;->mByteBuffer:Ljava/nio/ByteBuffer;

    .line 161
    .line 162
    invoke-virtual {p3, p2}, Ljava/nio/ByteBuffer;->get([B)Ljava/nio/ByteBuffer;

    .line 163
    .line 164
    .line 165
    add-int/lit8 p4, p4, -0x3

    .line 166
    .line 167
    aget-byte p3, p2, p4

    .line 168
    .line 169
    invoke-static {p2, v1, p4}, Lcom/hiby/music/smartlink/tools/ByteUtil;->checkSum([BII)B

    .line 170
    .line 171
    .line 172
    move-result p4

    .line 173
    if-ne p4, p3, :cond_0

    .line 174
    .line 175
    new-instance p3, Ljava/lang/StringBuilder;

    .line 176
    .line 177
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 178
    .line 179
    .line 180
    const-string p4, "#####Valid data,allPack:"

    .line 181
    .line 182
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 183
    .line 184
    .line 185
    invoke-static {p2}, Lcom/hiby/music/smartlink/tools/ByteUtil;->bytes2HexStr([B)Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    move-result-object p4

    .line 189
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 190
    .line 191
    .line 192
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object p3

    .line 196
    invoke-static {p3}, Lcom/hiby/music/sdk/util/LogPlus;->d(Ljava/lang/String;)V

    .line 197
    .line 198
    .line 199
    invoke-virtual {p1, p2}, Lcom/auraudio/music/media/api/protocol/core/base/ValidData;->add([B)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 200
    .line 201
    .line 202
    goto/16 :goto_1

    .line 203
    .line 204
    :cond_5
    :goto_3
    iget-object p1, p0, Lcom/auraudio/music/media/api/protocol/core/MainDataReceiver;->mByteBuffer:Ljava/nio/ByteBuffer;

    .line 205
    .line 206
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->compact()Ljava/nio/ByteBuffer;

    .line 207
    .line 208
    .line 209
    goto :goto_5

    .line 210
    :goto_4
    :try_start_3
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 211
    .line 212
    .line 213
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 214
    .line 215
    .line 216
    move-result-object p2

    .line 217
    invoke-static {p2, p1}, Lcom/hiby/music/sdk/util/LogPlus;->e(Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 218
    .line 219
    .line 220
    goto :goto_3

    .line 221
    :goto_5
    return-void

    .line 222
    :goto_6
    iget-object p2, p0, Lcom/auraudio/music/media/api/protocol/core/MainDataReceiver;->mByteBuffer:Ljava/nio/ByteBuffer;

    .line 223
    .line 224
    invoke-virtual {p2}, Ljava/nio/ByteBuffer;->compact()Ljava/nio/ByteBuffer;

    .line 225
    .line 226
    .line 227
    throw p1
.end method

.method public resetCache()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/media/api/protocol/core/MainDataReceiver;->mByteBuffer:Ljava/nio/ByteBuffer;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->clear()Ljava/nio/Buffer;

    .line 4
    .line 5
    .line 6
    return-void
.end method
