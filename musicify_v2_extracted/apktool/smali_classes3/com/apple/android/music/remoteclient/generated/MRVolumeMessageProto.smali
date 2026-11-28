.class public final Lcom/apple/android/music/remoteclient/generated/MRVolumeMessageProto;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field private static descriptor:Lcom/google/protobuf/q$h;

.field static final internal_static_AdjustVolumeMessageProtobuf_descriptor:Lcom/google/protobuf/q$b;

.field static final internal_static_AdjustVolumeMessageProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

.field static final internal_static_GetVolumeControlCapabilitiesMessageProtobuf_descriptor:Lcom/google/protobuf/q$b;

.field static final internal_static_GetVolumeControlCapabilitiesMessageProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

.field static final internal_static_GetVolumeControlCapabilitiesResultMessageProtobuf_descriptor:Lcom/google/protobuf/q$b;

.field static final internal_static_GetVolumeControlCapabilitiesResultMessageProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

.field static final internal_static_GetVolumeMessageProtobuf_descriptor:Lcom/google/protobuf/q$b;

.field static final internal_static_GetVolumeMessageProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

.field static final internal_static_GetVolumeMutedMessageProtobuf_descriptor:Lcom/google/protobuf/q$b;

.field static final internal_static_GetVolumeMutedMessageProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

.field static final internal_static_GetVolumeMutedResultMessageProtobuf_descriptor:Lcom/google/protobuf/q$b;

.field static final internal_static_GetVolumeMutedResultMessageProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

.field static final internal_static_GetVolumeResultMessageProtobuf_descriptor:Lcom/google/protobuf/q$b;

.field static final internal_static_GetVolumeResultMessageProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

.field static final internal_static_SetVolumeMessageProtobuf_descriptor:Lcom/google/protobuf/q$b;

.field static final internal_static_SetVolumeMessageProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

.field static final internal_static_SetVolumeMutedMessageProtobuf_descriptor:Lcom/google/protobuf/q$b;

.field static final internal_static_SetVolumeMutedMessageProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

.field static final internal_static_VolumeControlAvailabilityProtobuf_descriptor:Lcom/google/protobuf/q$b;

.field static final internal_static_VolumeControlAvailabilityProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

.field static final internal_static_VolumeControlCapabilitiesDidChangeMessageProtobuf_descriptor:Lcom/google/protobuf/q$b;

.field static final internal_static_VolumeControlCapabilitiesDidChangeMessageProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

.field static final internal_static_VolumeDidChangeMessageProtobuf_descriptor:Lcom/google/protobuf/q$b;

.field static final internal_static_VolumeDidChangeMessageProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

.field static final internal_static_VolumeMutedDidChangeMessageProtobuf_descriptor:Lcom/google/protobuf/q$b;

.field static final internal_static_VolumeMutedDidChangeMessageProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .line 1
    const-string v0, "\n\u0015MRVolumeMessage.proto\u001a\u0016MRRequestDetails.proto\"F\n+GetVolumeControlCapabilitiesMessageProtobuf\u0012\u0017\n\u000foutputDeviceUID\u0018\u0001 \u0001(\t\"m\n1GetVolumeControlCapabilitiesResultMessageProtobuf\u00128\n\u000ccapabilities\u0018\u0001 \u0001(\u000b2\".VolumeControlAvailabilityProtobuf\"\u009b\u0001\n1VolumeControlCapabilitiesDidChangeMessageProtobuf\u00128\n\u000ccapabilities\u0018\u0001 \u0001(\u000b2\".VolumeControlAvailabilityProtobuf\u0012\u0013\n\u000bendpointUID\u0018\u0003 \u0001(\t\u0012\u0017\n\u000foutputDeviceUID\u0018\u0004 \u0001(\t\"_\n!VolumeControlAvailabilityProtobuf\u0012\u001e\n\u0016volumeControlAvailable\u0018\u0001 \u0001(\u0008\u0012\u001a\n\u0012volumeCapabilities\u0018\u0002 \u0001(\u0005\"3\n\u0018GetVolumeMessageProtobuf\u0012\u0017\n\u000foutputDeviceUID\u0018\u0001 \u0001(\t\"0\n\u001eGetVolumeResultMessageProtobuf\u0012\u000e\n\u0006volume\u0018\u0001 \u0001(\u0002\"m\n\u0018SetVolumeMessageProtobuf\u0012\u000e\n\u0006volume\u0018\u0001 \u0001(\u0002\u0012\u0017\n\u000foutputDeviceUID\u0018\u0002 \u0001(\t\u0012(\n\u0007details\u0018\u0003 \u0001(\u000b2\u0017.RequestDetailsProtobuf\"^\n\u001eVolumeDidChangeMessageProtobuf\u0012\u000e\n\u0006volume\u0018\u0001 \u0001(\u0002\u0012\u0013\n\u000bendpointUID\u0018\u0002 \u0001(\t\u0012\u0017\n\u000foutputDeviceUID\u0018\u0003 \u0001(\t\"\u0098\u0003\n\u001bAdjustVolumeMessageProtobuf\u0012A\n\nadjustment\u0018\u0001 \u0001(\u000e2-.AdjustVolumeMessageProtobuf.VolumeAdjustment\u0012\u0017\n\u000foutputDeviceUID\u0018\u0002 \u0001(\t\u0012(\n\u0007details\u0018\u0003 \u0001(\u000b2\u0017.RequestDetailsProtobuf\"\u00f2\u0001\n\u0010VolumeAdjustment\u0012#\n\u001fVolumeAdjustment_IncrementSmall\u0010\u0001\u0012$\n VolumeAdjustment_IncrementMedium\u0010\u0002\u0012#\n\u001fVolumeAdjustment_IncrementLarge\u0010\u0003\u0012#\n\u001fVolumeAdjustment_DecrementSmall\u0010\u0004\u0012$\n VolumeAdjustment_DecrementMedium\u0010\u0005\u0012#\n\u001fVolumeAdjustment_DecrementLarge\u0010\u0006\"8\n\u001dGetVolumeMutedMessageProtobuf\u0012\u0017\n\u000foutputDeviceUID\u0018\u0001 \u0001(\t\"6\n#GetVolumeMutedResultMessageProtobuf\u0012\u000f\n\u0007isMuted\u0018\u0001 \u0001(\u0008\"s\n\u001dSetVolumeMutedMessageProtobuf\u0012\u000f\n\u0007isMuted\u0018\u0001 \u0001(\u0008\u0012\u0017\n\u000foutputDeviceUID\u0018\u0002 \u0001(\t\u0012(\n\u0007details\u0018\u0003 \u0001(\u000b2\u0017.RequestDetailsProtobuf\"O\n#VolumeMutedDidChangeMessageProtobuf\u0012\u000f\n\u0007isMuted\u0018\u0001 \u0001(\u0008\u0012\u0017\n\u000foutputDeviceUID\u0018\u0002 \u0001(\tBH\n.com.apple.android.music.remoteclient.generatedB\u0014MRVolumeMessageProtoP\u0001"

    .line 2
    .line 3
    filled-new-array {v0}, [Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRRequestDetailsProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    filled-new-array {v1}, [Lcom/google/protobuf/q$h;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-static {v0, v1}, Lcom/google/protobuf/q$h;->s([Ljava/lang/String;[Lcom/google/protobuf/q$h;)Lcom/google/protobuf/q$h;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/MRVolumeMessageProto;->descriptor:Lcom/google/protobuf/q$h;

    .line 20
    .line 21
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRVolumeMessageProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0}, Lcom/google/protobuf/q$h;->q()Ljava/util/List;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    const/4 v1, 0x0

    .line 30
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    check-cast v0, Lcom/google/protobuf/q$b;

    .line 35
    .line 36
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/MRVolumeMessageProto;->internal_static_GetVolumeControlCapabilitiesMessageProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 37
    .line 38
    new-instance v1, Lcom/google/protobuf/I$f;

    .line 39
    .line 40
    const-string v2, "OutputDeviceUID"

    .line 41
    .line 42
    filled-new-array {v2}, [Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    invoke-direct {v1, v0, v3}, Lcom/google/protobuf/I$f;-><init>(Lcom/google/protobuf/q$b;[Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    sput-object v1, Lcom/apple/android/music/remoteclient/generated/MRVolumeMessageProto;->internal_static_GetVolumeControlCapabilitiesMessageProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 50
    .line 51
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRVolumeMessageProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-virtual {v0}, Lcom/google/protobuf/q$h;->q()Ljava/util/List;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    const/4 v1, 0x1

    .line 60
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    check-cast v0, Lcom/google/protobuf/q$b;

    .line 65
    .line 66
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/MRVolumeMessageProto;->internal_static_GetVolumeControlCapabilitiesResultMessageProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 67
    .line 68
    new-instance v1, Lcom/google/protobuf/I$f;

    .line 69
    .line 70
    const-string v3, "Capabilities"

    .line 71
    .line 72
    filled-new-array {v3}, [Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v4

    .line 76
    invoke-direct {v1, v0, v4}, Lcom/google/protobuf/I$f;-><init>(Lcom/google/protobuf/q$b;[Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    sput-object v1, Lcom/apple/android/music/remoteclient/generated/MRVolumeMessageProto;->internal_static_GetVolumeControlCapabilitiesResultMessageProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 80
    .line 81
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRVolumeMessageProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    invoke-virtual {v0}, Lcom/google/protobuf/q$h;->q()Ljava/util/List;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    const/4 v1, 0x2

    .line 90
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    check-cast v0, Lcom/google/protobuf/q$b;

    .line 95
    .line 96
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/MRVolumeMessageProto;->internal_static_VolumeControlCapabilitiesDidChangeMessageProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 97
    .line 98
    new-instance v1, Lcom/google/protobuf/I$f;

    .line 99
    .line 100
    const-string v4, "EndpointUID"

    .line 101
    .line 102
    filled-new-array {v3, v4, v2}, [Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v3

    .line 106
    invoke-direct {v1, v0, v3}, Lcom/google/protobuf/I$f;-><init>(Lcom/google/protobuf/q$b;[Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    sput-object v1, Lcom/apple/android/music/remoteclient/generated/MRVolumeMessageProto;->internal_static_VolumeControlCapabilitiesDidChangeMessageProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 110
    .line 111
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRVolumeMessageProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    invoke-virtual {v0}, Lcom/google/protobuf/q$h;->q()Ljava/util/List;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    const/4 v1, 0x3

    .line 120
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    check-cast v0, Lcom/google/protobuf/q$b;

    .line 125
    .line 126
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/MRVolumeMessageProto;->internal_static_VolumeControlAvailabilityProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 127
    .line 128
    new-instance v1, Lcom/google/protobuf/I$f;

    .line 129
    .line 130
    const-string v3, "VolumeControlAvailable"

    .line 131
    .line 132
    const-string v5, "VolumeCapabilities"

    .line 133
    .line 134
    filled-new-array {v3, v5}, [Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v3

    .line 138
    invoke-direct {v1, v0, v3}, Lcom/google/protobuf/I$f;-><init>(Lcom/google/protobuf/q$b;[Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    sput-object v1, Lcom/apple/android/music/remoteclient/generated/MRVolumeMessageProto;->internal_static_VolumeControlAvailabilityProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 142
    .line 143
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRVolumeMessageProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 144
    .line 145
    .line 146
    move-result-object v0

    .line 147
    invoke-virtual {v0}, Lcom/google/protobuf/q$h;->q()Ljava/util/List;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    const/4 v1, 0x4

    .line 152
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    move-result-object v0

    .line 156
    check-cast v0, Lcom/google/protobuf/q$b;

    .line 157
    .line 158
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/MRVolumeMessageProto;->internal_static_GetVolumeMessageProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 159
    .line 160
    new-instance v1, Lcom/google/protobuf/I$f;

    .line 161
    .line 162
    filled-new-array {v2}, [Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v3

    .line 166
    invoke-direct {v1, v0, v3}, Lcom/google/protobuf/I$f;-><init>(Lcom/google/protobuf/q$b;[Ljava/lang/String;)V

    .line 167
    .line 168
    .line 169
    sput-object v1, Lcom/apple/android/music/remoteclient/generated/MRVolumeMessageProto;->internal_static_GetVolumeMessageProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 170
    .line 171
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRVolumeMessageProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 172
    .line 173
    .line 174
    move-result-object v0

    .line 175
    invoke-virtual {v0}, Lcom/google/protobuf/q$h;->q()Ljava/util/List;

    .line 176
    .line 177
    .line 178
    move-result-object v0

    .line 179
    const/4 v1, 0x5

    .line 180
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    move-result-object v0

    .line 184
    check-cast v0, Lcom/google/protobuf/q$b;

    .line 185
    .line 186
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/MRVolumeMessageProto;->internal_static_GetVolumeResultMessageProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 187
    .line 188
    new-instance v1, Lcom/google/protobuf/I$f;

    .line 189
    .line 190
    const-string v3, "Volume"

    .line 191
    .line 192
    filled-new-array {v3}, [Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object v5

    .line 196
    invoke-direct {v1, v0, v5}, Lcom/google/protobuf/I$f;-><init>(Lcom/google/protobuf/q$b;[Ljava/lang/String;)V

    .line 197
    .line 198
    .line 199
    sput-object v1, Lcom/apple/android/music/remoteclient/generated/MRVolumeMessageProto;->internal_static_GetVolumeResultMessageProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 200
    .line 201
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRVolumeMessageProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 202
    .line 203
    .line 204
    move-result-object v0

    .line 205
    invoke-virtual {v0}, Lcom/google/protobuf/q$h;->q()Ljava/util/List;

    .line 206
    .line 207
    .line 208
    move-result-object v0

    .line 209
    const/4 v1, 0x6

    .line 210
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 211
    .line 212
    .line 213
    move-result-object v0

    .line 214
    check-cast v0, Lcom/google/protobuf/q$b;

    .line 215
    .line 216
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/MRVolumeMessageProto;->internal_static_SetVolumeMessageProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 217
    .line 218
    new-instance v1, Lcom/google/protobuf/I$f;

    .line 219
    .line 220
    const-string v5, "Details"

    .line 221
    .line 222
    filled-new-array {v3, v2, v5}, [Ljava/lang/String;

    .line 223
    .line 224
    .line 225
    move-result-object v6

    .line 226
    invoke-direct {v1, v0, v6}, Lcom/google/protobuf/I$f;-><init>(Lcom/google/protobuf/q$b;[Ljava/lang/String;)V

    .line 227
    .line 228
    .line 229
    sput-object v1, Lcom/apple/android/music/remoteclient/generated/MRVolumeMessageProto;->internal_static_SetVolumeMessageProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 230
    .line 231
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRVolumeMessageProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 232
    .line 233
    .line 234
    move-result-object v0

    .line 235
    invoke-virtual {v0}, Lcom/google/protobuf/q$h;->q()Ljava/util/List;

    .line 236
    .line 237
    .line 238
    move-result-object v0

    .line 239
    const/4 v1, 0x7

    .line 240
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 241
    .line 242
    .line 243
    move-result-object v0

    .line 244
    check-cast v0, Lcom/google/protobuf/q$b;

    .line 245
    .line 246
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/MRVolumeMessageProto;->internal_static_VolumeDidChangeMessageProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 247
    .line 248
    new-instance v1, Lcom/google/protobuf/I$f;

    .line 249
    .line 250
    filled-new-array {v3, v4, v2}, [Ljava/lang/String;

    .line 251
    .line 252
    .line 253
    move-result-object v3

    .line 254
    invoke-direct {v1, v0, v3}, Lcom/google/protobuf/I$f;-><init>(Lcom/google/protobuf/q$b;[Ljava/lang/String;)V

    .line 255
    .line 256
    .line 257
    sput-object v1, Lcom/apple/android/music/remoteclient/generated/MRVolumeMessageProto;->internal_static_VolumeDidChangeMessageProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 258
    .line 259
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRVolumeMessageProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 260
    .line 261
    .line 262
    move-result-object v0

    .line 263
    invoke-virtual {v0}, Lcom/google/protobuf/q$h;->q()Ljava/util/List;

    .line 264
    .line 265
    .line 266
    move-result-object v0

    .line 267
    const/16 v1, 0x8

    .line 268
    .line 269
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 270
    .line 271
    .line 272
    move-result-object v0

    .line 273
    check-cast v0, Lcom/google/protobuf/q$b;

    .line 274
    .line 275
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/MRVolumeMessageProto;->internal_static_AdjustVolumeMessageProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 276
    .line 277
    new-instance v1, Lcom/google/protobuf/I$f;

    .line 278
    .line 279
    const-string v3, "Adjustment"

    .line 280
    .line 281
    filled-new-array {v3, v2, v5}, [Ljava/lang/String;

    .line 282
    .line 283
    .line 284
    move-result-object v3

    .line 285
    invoke-direct {v1, v0, v3}, Lcom/google/protobuf/I$f;-><init>(Lcom/google/protobuf/q$b;[Ljava/lang/String;)V

    .line 286
    .line 287
    .line 288
    sput-object v1, Lcom/apple/android/music/remoteclient/generated/MRVolumeMessageProto;->internal_static_AdjustVolumeMessageProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 289
    .line 290
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRVolumeMessageProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 291
    .line 292
    .line 293
    move-result-object v0

    .line 294
    invoke-virtual {v0}, Lcom/google/protobuf/q$h;->q()Ljava/util/List;

    .line 295
    .line 296
    .line 297
    move-result-object v0

    .line 298
    const/16 v1, 0x9

    .line 299
    .line 300
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 301
    .line 302
    .line 303
    move-result-object v0

    .line 304
    check-cast v0, Lcom/google/protobuf/q$b;

    .line 305
    .line 306
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/MRVolumeMessageProto;->internal_static_GetVolumeMutedMessageProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 307
    .line 308
    new-instance v1, Lcom/google/protobuf/I$f;

    .line 309
    .line 310
    filled-new-array {v2}, [Ljava/lang/String;

    .line 311
    .line 312
    .line 313
    move-result-object v3

    .line 314
    invoke-direct {v1, v0, v3}, Lcom/google/protobuf/I$f;-><init>(Lcom/google/protobuf/q$b;[Ljava/lang/String;)V

    .line 315
    .line 316
    .line 317
    sput-object v1, Lcom/apple/android/music/remoteclient/generated/MRVolumeMessageProto;->internal_static_GetVolumeMutedMessageProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 318
    .line 319
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRVolumeMessageProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 320
    .line 321
    .line 322
    move-result-object v0

    .line 323
    invoke-virtual {v0}, Lcom/google/protobuf/q$h;->q()Ljava/util/List;

    .line 324
    .line 325
    .line 326
    move-result-object v0

    .line 327
    const/16 v1, 0xa

    .line 328
    .line 329
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 330
    .line 331
    .line 332
    move-result-object v0

    .line 333
    check-cast v0, Lcom/google/protobuf/q$b;

    .line 334
    .line 335
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/MRVolumeMessageProto;->internal_static_GetVolumeMutedResultMessageProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 336
    .line 337
    new-instance v1, Lcom/google/protobuf/I$f;

    .line 338
    .line 339
    const-string v3, "IsMuted"

    .line 340
    .line 341
    filled-new-array {v3}, [Ljava/lang/String;

    .line 342
    .line 343
    .line 344
    move-result-object v4

    .line 345
    invoke-direct {v1, v0, v4}, Lcom/google/protobuf/I$f;-><init>(Lcom/google/protobuf/q$b;[Ljava/lang/String;)V

    .line 346
    .line 347
    .line 348
    sput-object v1, Lcom/apple/android/music/remoteclient/generated/MRVolumeMessageProto;->internal_static_GetVolumeMutedResultMessageProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 349
    .line 350
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRVolumeMessageProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 351
    .line 352
    .line 353
    move-result-object v0

    .line 354
    invoke-virtual {v0}, Lcom/google/protobuf/q$h;->q()Ljava/util/List;

    .line 355
    .line 356
    .line 357
    move-result-object v0

    .line 358
    const/16 v1, 0xb

    .line 359
    .line 360
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 361
    .line 362
    .line 363
    move-result-object v0

    .line 364
    check-cast v0, Lcom/google/protobuf/q$b;

    .line 365
    .line 366
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/MRVolumeMessageProto;->internal_static_SetVolumeMutedMessageProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 367
    .line 368
    new-instance v1, Lcom/google/protobuf/I$f;

    .line 369
    .line 370
    filled-new-array {v3, v2, v5}, [Ljava/lang/String;

    .line 371
    .line 372
    .line 373
    move-result-object v4

    .line 374
    invoke-direct {v1, v0, v4}, Lcom/google/protobuf/I$f;-><init>(Lcom/google/protobuf/q$b;[Ljava/lang/String;)V

    .line 375
    .line 376
    .line 377
    sput-object v1, Lcom/apple/android/music/remoteclient/generated/MRVolumeMessageProto;->internal_static_SetVolumeMutedMessageProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 378
    .line 379
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRVolumeMessageProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 380
    .line 381
    .line 382
    move-result-object v0

    .line 383
    invoke-virtual {v0}, Lcom/google/protobuf/q$h;->q()Ljava/util/List;

    .line 384
    .line 385
    .line 386
    move-result-object v0

    .line 387
    const/16 v1, 0xc

    .line 388
    .line 389
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 390
    .line 391
    .line 392
    move-result-object v0

    .line 393
    check-cast v0, Lcom/google/protobuf/q$b;

    .line 394
    .line 395
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/MRVolumeMessageProto;->internal_static_VolumeMutedDidChangeMessageProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 396
    .line 397
    new-instance v1, Lcom/google/protobuf/I$f;

    .line 398
    .line 399
    filled-new-array {v3, v2}, [Ljava/lang/String;

    .line 400
    .line 401
    .line 402
    move-result-object v2

    .line 403
    invoke-direct {v1, v0, v2}, Lcom/google/protobuf/I$f;-><init>(Lcom/google/protobuf/q$b;[Ljava/lang/String;)V

    .line 404
    .line 405
    .line 406
    sput-object v1, Lcom/apple/android/music/remoteclient/generated/MRVolumeMessageProto;->internal_static_VolumeMutedDidChangeMessageProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 407
    .line 408
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRRequestDetailsProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 409
    .line 410
    .line 411
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static getDescriptor()Lcom/google/protobuf/q$h;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/MRVolumeMessageProto;->descriptor:Lcom/google/protobuf/q$h;

    .line 2
    .line 3
    return-object v0
.end method

.method public static registerAllExtensions(Lcom/google/protobuf/v;)V
    .locals 0

    .line 2
    invoke-static {p0}, Lcom/apple/android/music/remoteclient/generated/MRVolumeMessageProto;->registerAllExtensions(Lcom/google/protobuf/x;)V

    return-void
.end method

.method public static registerAllExtensions(Lcom/google/protobuf/x;)V
    .locals 0

    .line 1
    return-void
.end method
