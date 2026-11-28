.class public final Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/google/android/exoplayer2/upstream/ParsingLoadable$Parser;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser$LineIterator;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/google/android/exoplayer2/upstream/ParsingLoadable$Parser<",
        "Lcom/google/android/exoplayer2/source/hls/playlist/HlsPlaylist;",
        ">;"
    }
.end annotation


# static fields
.field private static final ATTR_CLOSED_CAPTIONS_NONE:Ljava/lang/String; = "CLOSED-CAPTIONS=NONE"

.field private static final AUDIO_GROUP_BINAURAL:Ljava/lang/String; = "binaural"

.field private static final AUDIO_GROUP_DOWNMIX:Ljava/lang/String; = "downmix"

.field private static final BOOLEAN_FALSE:Ljava/lang/String; = "NO"

.field private static final BOOLEAN_TRUE:Ljava/lang/String; = "YES"

.field private static final FORMAT_APPLE_KEY_DELIVERY:Ljava/lang/String; = "com.apple.streamingkeydelivery"

.field private static final KEYFORMAT_APPLE_STREAMING_KEY_DELIVERY:Ljava/lang/String; = "com.apple.streamingkeydelivery"

.field private static final KEYFORMAT_IDENTITY:Ljava/lang/String; = "identity"

.field private static final KEYFORMAT_PLAYREADY:Ljava/lang/String; = "com.microsoft.playready"

.field private static final KEYFORMAT_WIDEVINE_PSSH_BINARY:Ljava/lang/String; = "urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed"

.field private static final KEYFORMAT_WIDEVINE_PSSH_JSON:Ljava/lang/String; = "com.widevine"

.field private static final MAX_BITRATE:J = 0x14b0e0L

.field private static final METHOD_AES_128:Ljava/lang/String; = "AES-128"

.field private static final METHOD_NONE:Ljava/lang/String; = "NONE"

.field private static final METHOD_SAMPLE_AES:Ljava/lang/String; = "SAMPLE-AES"

.field private static final METHOD_SAMPLE_AES_CENC:Ljava/lang/String; = "SAMPLE-AES-CENC"

.field private static final METHOD_SAMPLE_AES_CTR:Ljava/lang/String; = "SAMPLE-AES-CTR"

.field private static final PLAYLIST_HEADER:Ljava/lang/String; = "#EXTM3U"

.field private static final REGEX_ATTR_BYTERANGE:Ljava/util/regex/Pattern;

.field private static final REGEX_AUDIO:Ljava/util/regex/Pattern;

.field private static final REGEX_AUTOSELECT:Ljava/util/regex/Pattern;

.field private static final REGEX_AVERAGE_BANDWIDTH:Ljava/util/regex/Pattern;

.field private static final REGEX_BANDWIDTH:Ljava/util/regex/Pattern;

.field private static final REGEX_BIT_DEPTH:Ljava/util/regex/Pattern;

.field private static final REGEX_BYTERANGE:Ljava/util/regex/Pattern;

.field private static final REGEX_CHANNELS:Ljava/util/regex/Pattern;

.field private static final REGEX_CHARACTERISTICS:Ljava/util/regex/Pattern;

.field private static final REGEX_CLOSED_CAPTIONS:Ljava/util/regex/Pattern;

.field private static final REGEX_CODECS:Ljava/util/regex/Pattern;

.field private static final REGEX_DEFAULT:Ljava/util/regex/Pattern;

.field private static final REGEX_FORCED:Ljava/util/regex/Pattern;

.field private static final REGEX_FRAME_RATE:Ljava/util/regex/Pattern;

.field private static final REGEX_GROUP_ID:Ljava/util/regex/Pattern;

.field private static final REGEX_IMPORT:Ljava/util/regex/Pattern;

.field private static final REGEX_INSTREAM_ID:Ljava/util/regex/Pattern;

.field private static final REGEX_IV:Ljava/util/regex/Pattern;

.field private static final REGEX_KEYFORMAT:Ljava/util/regex/Pattern;

.field private static final REGEX_KEYFORMATVERSIONS:Ljava/util/regex/Pattern;

.field private static final REGEX_LANGUAGE:Ljava/util/regex/Pattern;

.field private static final REGEX_MEDIA_DURATION:Ljava/util/regex/Pattern;

.field private static final REGEX_MEDIA_SEQUENCE:Ljava/util/regex/Pattern;

.field private static final REGEX_MEDIA_TITLE:Ljava/util/regex/Pattern;

.field private static final REGEX_METHOD:Ljava/util/regex/Pattern;

.field private static final REGEX_NAME:Ljava/util/regex/Pattern;

.field private static final REGEX_PLAYLIST_TYPE:Ljava/util/regex/Pattern;

.field private static final REGEX_RESOLUTION:Ljava/util/regex/Pattern;

.field private static final REGEX_SAMPLERATE:Ljava/util/regex/Pattern;

.field private static final REGEX_SUBTITLES:Ljava/util/regex/Pattern;

.field private static final REGEX_TARGET_DURATION:Ljava/util/regex/Pattern;

.field private static final REGEX_TIME_OFFSET:Ljava/util/regex/Pattern;

.field private static final REGEX_TYPE:Ljava/util/regex/Pattern;

.field private static final REGEX_URI:Ljava/util/regex/Pattern;

.field private static final REGEX_VALUE:Ljava/util/regex/Pattern;

.field private static final REGEX_VARIABLE_REFERENCE:Ljava/util/regex/Pattern;

.field private static final REGEX_VERSION:Ljava/util/regex/Pattern;

.field private static final REGEX_VIDEO:Ljava/util/regex/Pattern;

.field private static final TAG_BYTERANGE:Ljava/lang/String; = "#EXT-X-BYTERANGE"

.field private static final TAG_DEFINE:Ljava/lang/String; = "#EXT-X-DEFINE"

.field private static final TAG_DISCONTINUITY:Ljava/lang/String; = "#EXT-X-DISCONTINUITY"

.field private static final TAG_DISCONTINUITY_SEQUENCE:Ljava/lang/String; = "#EXT-X-DISCONTINUITY-SEQUENCE"

.field private static final TAG_ENDLIST:Ljava/lang/String; = "#EXT-X-ENDLIST"

.field private static final TAG_GAP:Ljava/lang/String; = "#EXT-X-GAP"

.field private static final TAG_INDEPENDENT_SEGMENTS:Ljava/lang/String; = "#EXT-X-INDEPENDENT-SEGMENTS"

.field private static final TAG_INIT_SEGMENT:Ljava/lang/String; = "#EXT-X-MAP"

.field private static final TAG_KEY:Ljava/lang/String; = "#EXT-X-KEY"

.field private static final TAG_MEDIA:Ljava/lang/String; = "#EXT-X-MEDIA"

.field private static final TAG_MEDIA_DURATION:Ljava/lang/String; = "#EXTINF"

.field private static final TAG_MEDIA_SEQUENCE:Ljava/lang/String; = "#EXT-X-MEDIA-SEQUENCE"

.field private static final TAG_PLAYLIST_TYPE:Ljava/lang/String; = "#EXT-X-PLAYLIST-TYPE"

.field private static final TAG_PREFIX:Ljava/lang/String; = "#EXT"

.field private static final TAG_PROGRAM_DATE_TIME:Ljava/lang/String; = "#EXT-X-PROGRAM-DATE-TIME"

.field private static final TAG_SESSION_KEY:Ljava/lang/String; = "#EXT-X-SESSION-KEY"

.field private static final TAG_START:Ljava/lang/String; = "#EXT-X-START"

.field private static final TAG_STREAM_INF:Ljava/lang/String; = "#EXT-X-STREAM-INF"

.field private static final TAG_TARGET_DURATION:Ljava/lang/String; = "#EXT-X-TARGETDURATION"

.field private static final TAG_VERSION:Ljava/lang/String; = "#EXT-X-VERSION"

.field private static final TYPE_AUDIO:Ljava/lang/String; = "AUDIO"

.field private static final TYPE_CLOSED_CAPTIONS:Ljava/lang/String; = "CLOSED-CAPTIONS"

.field private static final TYPE_SUBTITLES:Ljava/lang/String; = "SUBTITLES"

.field private static final TYPE_VIDEO:Ljava/lang/String; = "VIDEO"


# instance fields
.field private dedicateDownloadedPlaylist:Ljava/lang/String;

.field private final masterPlaylist:Lcom/google/android/exoplayer2/source/hls/playlist/HlsMasterPlaylist;

.field private final persistentEncryptionKey:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "AVERAGE-BANDWIDTH=(\\d+)\\b"

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_AVERAGE_BANDWIDTH:Ljava/util/regex/Pattern;

    .line 8
    .line 9
    const-string v0, "VIDEO=\"(.+?)\""

    .line 10
    .line 11
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_VIDEO:Ljava/util/regex/Pattern;

    .line 16
    .line 17
    const-string v0, "AUDIO=\"(.+?)\""

    .line 18
    .line 19
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    sput-object v0, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_AUDIO:Ljava/util/regex/Pattern;

    .line 24
    .line 25
    const-string v0, "SUBTITLES=\"(.+?)\""

    .line 26
    .line 27
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    sput-object v0, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_SUBTITLES:Ljava/util/regex/Pattern;

    .line 32
    .line 33
    const-string v0, "CLOSED-CAPTIONS=\"(.+?)\""

    .line 34
    .line 35
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    sput-object v0, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_CLOSED_CAPTIONS:Ljava/util/regex/Pattern;

    .line 40
    .line 41
    const-string v0, "[^-]BANDWIDTH=(\\d+)\\b"

    .line 42
    .line 43
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    sput-object v0, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_BANDWIDTH:Ljava/util/regex/Pattern;

    .line 48
    .line 49
    const-string v0, "CHANNELS=\"(.+?)\""

    .line 50
    .line 51
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    sput-object v0, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_CHANNELS:Ljava/util/regex/Pattern;

    .line 56
    .line 57
    const-string v0, "CODECS=\"(.+?)\""

    .line 58
    .line 59
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    sput-object v0, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_CODECS:Ljava/util/regex/Pattern;

    .line 64
    .line 65
    const-string v0, "RESOLUTION=(\\d+x\\d+)"

    .line 66
    .line 67
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    sput-object v0, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_RESOLUTION:Ljava/util/regex/Pattern;

    .line 72
    .line 73
    const-string v0, "FRAME-RATE=([\\d\\.]+)\\b"

    .line 74
    .line 75
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    sput-object v0, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_FRAME_RATE:Ljava/util/regex/Pattern;

    .line 80
    .line 81
    const-string v0, "#EXT-X-TARGETDURATION:(\\d+)\\b"

    .line 82
    .line 83
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    sput-object v0, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_TARGET_DURATION:Ljava/util/regex/Pattern;

    .line 88
    .line 89
    const-string v0, "#EXT-X-VERSION:(\\d+)\\b"

    .line 90
    .line 91
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    sput-object v0, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_VERSION:Ljava/util/regex/Pattern;

    .line 96
    .line 97
    const-string v0, "#EXT-X-PLAYLIST-TYPE:(.+)\\b"

    .line 98
    .line 99
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    sput-object v0, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_PLAYLIST_TYPE:Ljava/util/regex/Pattern;

    .line 104
    .line 105
    const-string v0, "#EXT-X-MEDIA-SEQUENCE:(\\d+)\\b"

    .line 106
    .line 107
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    sput-object v0, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_MEDIA_SEQUENCE:Ljava/util/regex/Pattern;

    .line 112
    .line 113
    const-string v0, "#EXTINF:([\\d\\.]+)\\b"

    .line 114
    .line 115
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    sput-object v0, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_MEDIA_DURATION:Ljava/util/regex/Pattern;

    .line 120
    .line 121
    const-string v0, "#EXTINF:[\\d\\.]+\\b,(.+)"

    .line 122
    .line 123
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    sput-object v0, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_MEDIA_TITLE:Ljava/util/regex/Pattern;

    .line 128
    .line 129
    const-string v0, "TIME-OFFSET=(-?[\\d\\.]+)\\b"

    .line 130
    .line 131
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    sput-object v0, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_TIME_OFFSET:Ljava/util/regex/Pattern;

    .line 136
    .line 137
    const-string v0, "#EXT-X-BYTERANGE:(\\d+(?:@\\d+)?)\\b"

    .line 138
    .line 139
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    sput-object v0, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_BYTERANGE:Ljava/util/regex/Pattern;

    .line 144
    .line 145
    const-string v0, "BYTERANGE=\"(\\d+(?:@\\d+)?)\\b\""

    .line 146
    .line 147
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    sput-object v0, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_ATTR_BYTERANGE:Ljava/util/regex/Pattern;

    .line 152
    .line 153
    const-string v0, "BIT-DEPTH=(\\d+)\\b"

    .line 154
    .line 155
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 156
    .line 157
    .line 158
    move-result-object v0

    .line 159
    sput-object v0, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_BIT_DEPTH:Ljava/util/regex/Pattern;

    .line 160
    .line 161
    const-string v0, "URI=\"(.+?)\""

    .line 162
    .line 163
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 164
    .line 165
    .line 166
    move-result-object v0

    .line 167
    sput-object v0, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_URI:Ljava/util/regex/Pattern;

    .line 168
    .line 169
    const-string v0, "IV=([^,.*]+)"

    .line 170
    .line 171
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 172
    .line 173
    .line 174
    move-result-object v0

    .line 175
    sput-object v0, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_IV:Ljava/util/regex/Pattern;

    .line 176
    .line 177
    const-string v0, "SAMPLE-RATE=(\\d+)\\b"

    .line 178
    .line 179
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 180
    .line 181
    .line 182
    move-result-object v0

    .line 183
    sput-object v0, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_SAMPLERATE:Ljava/util/regex/Pattern;

    .line 184
    .line 185
    const-string v0, "KEYFORMAT=\"(.+?)\""

    .line 186
    .line 187
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 188
    .line 189
    .line 190
    move-result-object v0

    .line 191
    sput-object v0, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_KEYFORMAT:Ljava/util/regex/Pattern;

    .line 192
    .line 193
    const-string v0, "KEYFORMATVERSIONS=\"(.+?)\""

    .line 194
    .line 195
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 196
    .line 197
    .line 198
    move-result-object v0

    .line 199
    sput-object v0, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_KEYFORMATVERSIONS:Ljava/util/regex/Pattern;

    .line 200
    .line 201
    const-string v0, "METHOD=(NONE|AES-128|SAMPLE-AES|SAMPLE-AES-CENC|SAMPLE-AES-CTR)\\s*(?:,|$)"

    .line 202
    .line 203
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 204
    .line 205
    .line 206
    move-result-object v0

    .line 207
    sput-object v0, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_METHOD:Ljava/util/regex/Pattern;

    .line 208
    .line 209
    const-string v0, "TYPE=(AUDIO|VIDEO|SUBTITLES|CLOSED-CAPTIONS)"

    .line 210
    .line 211
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 212
    .line 213
    .line 214
    move-result-object v0

    .line 215
    sput-object v0, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_TYPE:Ljava/util/regex/Pattern;

    .line 216
    .line 217
    const-string v0, "LANGUAGE=\"(.+?)\""

    .line 218
    .line 219
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 220
    .line 221
    .line 222
    move-result-object v0

    .line 223
    sput-object v0, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_LANGUAGE:Ljava/util/regex/Pattern;

    .line 224
    .line 225
    const-string v0, "NAME=\"(.+?)\""

    .line 226
    .line 227
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 228
    .line 229
    .line 230
    move-result-object v0

    .line 231
    sput-object v0, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_NAME:Ljava/util/regex/Pattern;

    .line 232
    .line 233
    const-string v0, "GROUP-ID=\"(.+?)\""

    .line 234
    .line 235
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 236
    .line 237
    .line 238
    move-result-object v0

    .line 239
    sput-object v0, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_GROUP_ID:Ljava/util/regex/Pattern;

    .line 240
    .line 241
    const-string v0, "CHARACTERISTICS=\"(.+?)\""

    .line 242
    .line 243
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 244
    .line 245
    .line 246
    move-result-object v0

    .line 247
    sput-object v0, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_CHARACTERISTICS:Ljava/util/regex/Pattern;

    .line 248
    .line 249
    const-string v0, "INSTREAM-ID=\"((?:CC|SERVICE)\\d+)\""

    .line 250
    .line 251
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 252
    .line 253
    .line 254
    move-result-object v0

    .line 255
    sput-object v0, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_INSTREAM_ID:Ljava/util/regex/Pattern;

    .line 256
    .line 257
    const-string v0, "AUTOSELECT"

    .line 258
    .line 259
    invoke-static {v0}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->compileBooleanAttrPattern(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 260
    .line 261
    .line 262
    move-result-object v0

    .line 263
    sput-object v0, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_AUTOSELECT:Ljava/util/regex/Pattern;

    .line 264
    .line 265
    const-string v0, "DEFAULT"

    .line 266
    .line 267
    invoke-static {v0}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->compileBooleanAttrPattern(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 268
    .line 269
    .line 270
    move-result-object v0

    .line 271
    sput-object v0, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_DEFAULT:Ljava/util/regex/Pattern;

    .line 272
    .line 273
    const-string v0, "FORCED"

    .line 274
    .line 275
    invoke-static {v0}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->compileBooleanAttrPattern(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 276
    .line 277
    .line 278
    move-result-object v0

    .line 279
    sput-object v0, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_FORCED:Ljava/util/regex/Pattern;

    .line 280
    .line 281
    const-string v0, "VALUE=\"(.+?)\""

    .line 282
    .line 283
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 284
    .line 285
    .line 286
    move-result-object v0

    .line 287
    sput-object v0, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_VALUE:Ljava/util/regex/Pattern;

    .line 288
    .line 289
    const-string v0, "IMPORT=\"(.+?)\""

    .line 290
    .line 291
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 292
    .line 293
    .line 294
    move-result-object v0

    .line 295
    sput-object v0, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_IMPORT:Ljava/util/regex/Pattern;

    .line 296
    .line 297
    const-string v0, "\\{\\$([a-zA-Z0-9\\-_]+)\\}"

    .line 298
    .line 299
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 300
    .line 301
    .line 302
    move-result-object v0

    .line 303
    sput-object v0, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_VARIABLE_REFERENCE:Ljava/util/regex/Pattern;

    .line 304
    .line 305
    return-void
.end method

.method public constructor <init>(Lcom/google/android/exoplayer2/source/hls/playlist/HlsMasterPlaylist;Z)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->masterPlaylist:Lcom/google/android/exoplayer2/source/hls/playlist/HlsMasterPlaylist;

    .line 4
    iput-boolean p2, p0, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->persistentEncryptionKey:Z

    return-void
.end method

.method public constructor <init>(Z)V
    .locals 1

    .line 1
    sget-object v0, Lcom/google/android/exoplayer2/source/hls/playlist/HlsMasterPlaylist;->EMPTY:Lcom/google/android/exoplayer2/source/hls/playlist/HlsMasterPlaylist;

    invoke-direct {p0, v0, p1}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;-><init>(Lcom/google/android/exoplayer2/source/hls/playlist/HlsMasterPlaylist;Z)V

    return-void
.end method

.method private static checkPlaylistHeader(Ljava/io/BufferedReader;)Z
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Ljava/io/BufferedReader;->read()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/16 v1, 0xef

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-ne v0, v1, :cond_2

    .line 9
    .line 10
    invoke-virtual {p0}, Ljava/io/BufferedReader;->read()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    const/16 v1, 0xbb

    .line 15
    .line 16
    if-ne v0, v1, :cond_1

    .line 17
    .line 18
    invoke-virtual {p0}, Ljava/io/BufferedReader;->read()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    const/16 v1, 0xbf

    .line 23
    .line 24
    if-eq v0, v1, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-virtual {p0}, Ljava/io/BufferedReader;->read()I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    goto :goto_1

    .line 32
    :cond_1
    :goto_0
    return v2

    .line 33
    :cond_2
    :goto_1
    const/4 v1, 0x1

    .line 34
    invoke-static {p0, v1, v0}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->skipIgnorableWhitespace(Ljava/io/BufferedReader;ZI)I

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    move v1, v2

    .line 39
    :goto_2
    const/4 v3, 0x7

    .line 40
    if-ge v1, v3, :cond_4

    .line 41
    .line 42
    const-string v3, "#EXTM3U"

    .line 43
    .line 44
    invoke-virtual {v3, v1}, Ljava/lang/String;->charAt(I)C

    .line 45
    .line 46
    .line 47
    move-result v3

    .line 48
    if-eq v0, v3, :cond_3

    .line 49
    .line 50
    return v2

    .line 51
    :cond_3
    invoke-virtual {p0}, Ljava/io/BufferedReader;->read()I

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    add-int/lit8 v1, v1, 0x1

    .line 56
    .line 57
    goto :goto_2

    .line 58
    :cond_4
    invoke-static {p0, v2, v0}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->skipIgnorableWhitespace(Ljava/io/BufferedReader;ZI)I

    .line 59
    .line 60
    .line 61
    move-result p0

    .line 62
    invoke-static {p0}, Lcom/google/android/exoplayer2/util/Util;->isLinebreak(I)Z

    .line 63
    .line 64
    .line 65
    move-result p0

    .line 66
    return p0
.end method

.method private static compileBooleanAttrPattern(Ljava/lang/String;)Ljava/util/regex/Pattern;
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 7
    .line 8
    .line 9
    const-string p0, "=(NO|YES)"

    .line 10
    .line 11
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-static {p0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method

.method private static getVariantWithAudioGroup(Ljava/util/ArrayList;Ljava/lang/String;)Lcom/google/android/exoplayer2/source/hls/playlist/HlsMasterPlaylist$Variant;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Lcom/google/android/exoplayer2/source/hls/playlist/HlsMasterPlaylist$Variant;",
            ">;",
            "Ljava/lang/String;",
            ")",
            "Lcom/google/android/exoplayer2/source/hls/playlist/HlsMasterPlaylist$Variant;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    if-ge v0, v1, :cond_1

    .line 7
    .line 8
    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    check-cast v1, Lcom/google/android/exoplayer2/source/hls/playlist/HlsMasterPlaylist$Variant;

    .line 13
    .line 14
    iget-object v2, v1, Lcom/google/android/exoplayer2/source/hls/playlist/HlsMasterPlaylist$Variant;->audioGroupId:Ljava/lang/String;

    .line 15
    .line 16
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-eqz v2, :cond_0

    .line 21
    .line 22
    return-object v1

    .line 23
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    const/4 p0, 0x0

    .line 27
    return-object p0
.end method

.method private static getVariantWithVideoGroup(Ljava/util/ArrayList;Ljava/lang/String;)Lcom/google/android/exoplayer2/source/hls/playlist/HlsMasterPlaylist$Variant;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Lcom/google/android/exoplayer2/source/hls/playlist/HlsMasterPlaylist$Variant;",
            ">;",
            "Ljava/lang/String;",
            ")",
            "Lcom/google/android/exoplayer2/source/hls/playlist/HlsMasterPlaylist$Variant;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    if-ge v0, v1, :cond_1

    .line 7
    .line 8
    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    check-cast v1, Lcom/google/android/exoplayer2/source/hls/playlist/HlsMasterPlaylist$Variant;

    .line 13
    .line 14
    iget-object v2, v1, Lcom/google/android/exoplayer2/source/hls/playlist/HlsMasterPlaylist$Variant;->videoGroupId:Ljava/lang/String;

    .line 15
    .line 16
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-eqz v2, :cond_0

    .line 21
    .line 22
    return-object v1

    .line 23
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    const/4 p0, 0x0

    .line 27
    return-object p0
.end method

.method private static parseDoubleAttr(Ljava/lang/String;Ljava/util/regex/Pattern;)D
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/android/exoplayer2/ParserException;
        }
    .end annotation

    .line 1
    sget-object v0, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    .line 2
    .line 3
    invoke-static {p0, p1, v0}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->parseStringAttr(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-static {p0}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    .line 8
    .line 9
    .line 10
    move-result-wide p0

    .line 11
    return-wide p0
.end method

.method private static parseDrmSchemeData(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)Lcom/google/android/exoplayer2/drm/DrmInitData$SchemeData;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)",
            "Lcom/google/android/exoplayer2/drm/DrmInitData$SchemeData;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/android/exoplayer2/ParserException;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_KEYFORMATVERSIONS:Ljava/util/regex/Pattern;

    .line 2
    .line 3
    const-string v1, "1"

    .line 4
    .line 5
    invoke-static {p0, v0, v1, p2}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->parseOptionalStringAttr(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v2, "urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed"

    .line 10
    .line 11
    invoke-virtual {v2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    const/4 v3, 0x0

    .line 16
    const/16 v4, 0x2c

    .line 17
    .line 18
    const-string v5, "video/mp4"

    .line 19
    .line 20
    if-eqz v2, :cond_0

    .line 21
    .line 22
    sget-object p1, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_URI:Ljava/util/regex/Pattern;

    .line 23
    .line 24
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->parseStringAttr(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    new-instance p1, Lcom/google/android/exoplayer2/drm/DrmInitData$SchemeData;

    .line 29
    .line 30
    sget-object p2, Lcom/google/android/exoplayer2/C;->WIDEVINE_UUID:Ljava/util/UUID;

    .line 31
    .line 32
    invoke-virtual {p0, v4}, Ljava/lang/String;->indexOf(I)I

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    invoke-virtual {p0, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    invoke-static {p0, v3}, Landroid/util/Base64;->decode(Ljava/lang/String;I)[B

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    invoke-direct {p1, p2, v5, p0}, Lcom/google/android/exoplayer2/drm/DrmInitData$SchemeData;-><init>(Ljava/util/UUID;Ljava/lang/String;[B)V

    .line 45
    .line 46
    .line 47
    return-object p1

    .line 48
    :cond_0
    const-string v2, "com.widevine"

    .line 49
    .line 50
    invoke-virtual {v2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v2

    .line 54
    if-eqz v2, :cond_1

    .line 55
    .line 56
    new-instance p1, Lcom/google/android/exoplayer2/drm/DrmInitData$SchemeData;

    .line 57
    .line 58
    sget-object p2, Lcom/google/android/exoplayer2/C;->WIDEVINE_UUID:Ljava/util/UUID;

    .line 59
    .line 60
    const-string v0, "hls"

    .line 61
    .line 62
    invoke-static {p0}, Lcom/google/android/exoplayer2/util/Util;->getUtf8Bytes(Ljava/lang/String;)[B

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    invoke-direct {p1, p2, v0, p0}, Lcom/google/android/exoplayer2/drm/DrmInitData$SchemeData;-><init>(Ljava/util/UUID;Ljava/lang/String;[B)V

    .line 67
    .line 68
    .line 69
    return-object p1

    .line 70
    :cond_1
    const-string v2, "com.microsoft.playready"

    .line 71
    .line 72
    invoke-virtual {v2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result p1

    .line 76
    if-eqz p1, :cond_2

    .line 77
    .line 78
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    move-result p1

    .line 82
    if-eqz p1, :cond_2

    .line 83
    .line 84
    sget-object p1, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_URI:Ljava/util/regex/Pattern;

    .line 85
    .line 86
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->parseStringAttr(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    invoke-virtual {p0, v4}, Ljava/lang/String;->indexOf(I)I

    .line 91
    .line 92
    .line 93
    move-result p1

    .line 94
    invoke-virtual {p0, p1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object p0

    .line 98
    invoke-static {p0, v3}, Landroid/util/Base64;->decode(Ljava/lang/String;I)[B

    .line 99
    .line 100
    .line 101
    move-result-object p0

    .line 102
    sget-object p1, Lcom/google/android/exoplayer2/C;->PLAYREADY_UUID:Ljava/util/UUID;

    .line 103
    .line 104
    invoke-static {p1, p0}, Lcom/google/android/exoplayer2/extractor/mp4/PsshAtomUtil;->buildPsshAtom(Ljava/util/UUID;[B)[B

    .line 105
    .line 106
    .line 107
    move-result-object p0

    .line 108
    new-instance p2, Lcom/google/android/exoplayer2/drm/DrmInitData$SchemeData;

    .line 109
    .line 110
    invoke-direct {p2, p1, v5, p0}, Lcom/google/android/exoplayer2/drm/DrmInitData$SchemeData;-><init>(Ljava/util/UUID;Ljava/lang/String;[B)V

    .line 111
    .line 112
    .line 113
    return-object p2

    .line 114
    :cond_2
    const/4 p0, 0x0

    .line 115
    return-object p0
.end method

.method private static parseEncryptionScheme(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "SAMPLE-AES-CENC"

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    const-string v0, "SAMPLE-AES-CTR"

    .line 10
    .line 11
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const-string p0, "cbcs"

    .line 19
    .line 20
    return-object p0

    .line 21
    :cond_1
    :goto_0
    const-string p0, "cenc"

    .line 22
    .line 23
    return-object p0
.end method

.method private static parseIntAttr(Ljava/lang/String;Ljava/util/regex/Pattern;)I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/android/exoplayer2/ParserException;
        }
    .end annotation

    .line 1
    sget-object v0, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    .line 2
    .line 3
    invoke-static {p0, p1, v0}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->parseStringAttr(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-static {p0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method private static parseLongAttr(Ljava/lang/String;Ljava/util/regex/Pattern;)J
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/android/exoplayer2/ParserException;
        }
    .end annotation

    .line 1
    sget-object v0, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    .line 2
    .line 3
    invoke-static {p0, p1, v0}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->parseStringAttr(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-static {p0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 8
    .line 9
    .line 10
    move-result-wide p0

    .line 11
    return-wide p0
.end method

.method private static parseMasterPlaylist(Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser$LineIterator;Ljava/lang/String;Ljava/lang/String;)Lcom/google/android/exoplayer2/source/hls/playlist/HlsMasterPlaylist;
    .locals 42
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move-object/from16 v1, p1

    .line 2
    .line 3
    move-object/from16 v0, p2

    .line 4
    .line 5
    new-instance v5, Ljava/util/HashMap;

    .line 6
    .line 7
    invoke-direct {v5}, Ljava/util/HashMap;-><init>()V

    .line 8
    .line 9
    .line 10
    new-instance v11, Ljava/util/HashMap;

    .line 11
    .line 12
    invoke-direct {v11}, Ljava/util/HashMap;-><init>()V

    .line 13
    .line 14
    .line 15
    new-instance v6, Ljava/util/ArrayList;

    .line 16
    .line 17
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 18
    .line 19
    .line 20
    new-instance v7, Ljava/util/ArrayList;

    .line 21
    .line 22
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 23
    .line 24
    .line 25
    new-instance v8, Ljava/util/ArrayList;

    .line 26
    .line 27
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 28
    .line 29
    .line 30
    new-instance v9, Ljava/util/ArrayList;

    .line 31
    .line 32
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 33
    .line 34
    .line 35
    new-instance v10, Ljava/util/ArrayList;

    .line 36
    .line 37
    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 38
    .line 39
    .line 40
    new-instance v12, Ljava/util/ArrayList;

    .line 41
    .line 42
    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    .line 43
    .line 44
    .line 45
    new-instance v13, Ljava/util/ArrayList;

    .line 46
    .line 47
    invoke-direct {v13}, Ljava/util/ArrayList;-><init>()V

    .line 48
    .line 49
    .line 50
    new-instance v14, Ljava/util/ArrayList;

    .line 51
    .line 52
    invoke-direct {v14}, Ljava/util/ArrayList;-><init>()V

    .line 53
    .line 54
    .line 55
    new-instance v15, Ljava/util/HashMap;

    .line 56
    .line 57
    invoke-direct {v15}, Ljava/util/HashMap;-><init>()V

    .line 58
    .line 59
    .line 60
    new-instance v2, Ljava/util/HashMap;

    .line 61
    .line 62
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 63
    .line 64
    .line 65
    const/16 v16, 0x1

    .line 66
    .line 67
    new-instance v4, Ljava/util/HashMap;

    .line 68
    .line 69
    invoke-direct {v4}, Ljava/util/HashMap;-><init>()V

    .line 70
    .line 71
    .line 72
    move-object/from16 v18, v10

    .line 73
    .line 74
    const/4 v10, 0x0

    .line 75
    const/16 v17, 0x0

    .line 76
    .line 77
    :goto_0
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser$LineIterator;->hasNext()Z

    .line 78
    .line 79
    .line 80
    move-result v19

    .line 81
    const/high16 v20, -0x40800000    # -1.0f

    .line 82
    .line 83
    const-string v3, "/"

    .line 84
    .line 85
    if-eqz v19, :cond_f

    .line 86
    .line 87
    move/from16 v19, v10

    .line 88
    .line 89
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser$LineIterator;->next()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v10

    .line 93
    move-object/from16 v22, v9

    .line 94
    .line 95
    const-string v9, "#EXT"

    .line 96
    .line 97
    invoke-virtual {v10, v9}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 98
    .line 99
    .line 100
    move-result v9

    .line 101
    if-eqz v9, :cond_0

    .line 102
    .line 103
    invoke-virtual {v14, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    :cond_0
    const-string v9, "#EXT-X-DEFINE"

    .line 107
    .line 108
    invoke-virtual {v10, v9}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 109
    .line 110
    .line 111
    move-result v9

    .line 112
    if-eqz v9, :cond_1

    .line 113
    .line 114
    sget-object v3, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_NAME:Ljava/util/regex/Pattern;

    .line 115
    .line 116
    invoke-static {v10, v3, v11}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->parseStringAttr(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;)Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v3

    .line 120
    sget-object v9, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_VALUE:Ljava/util/regex/Pattern;

    .line 121
    .line 122
    invoke-static {v10, v9, v11}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->parseStringAttr(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;)Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v9

    .line 126
    invoke-virtual {v11, v3, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    move-object v10, v2

    .line 130
    move-object/from16 v24, v8

    .line 131
    .line 132
    move-object/from16 v23, v14

    .line 133
    .line 134
    goto/16 :goto_6

    .line 135
    .line 136
    :cond_1
    const-string v9, "#EXT-X-INDEPENDENT-SEGMENTS"

    .line 137
    .line 138
    invoke-virtual {v10, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 139
    .line 140
    .line 141
    move-result v9

    .line 142
    if-eqz v9, :cond_2

    .line 143
    .line 144
    move/from16 v10, v16

    .line 145
    .line 146
    move-object/from16 v9, v22

    .line 147
    .line 148
    goto :goto_0

    .line 149
    :cond_2
    const-string v9, "#EXT-X-MEDIA"

    .line 150
    .line 151
    invoke-virtual {v10, v9}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 152
    .line 153
    .line 154
    move-result v9

    .line 155
    if-eqz v9, :cond_3

    .line 156
    .line 157
    invoke-virtual {v12, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 158
    .line 159
    .line 160
    sget-object v9, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_GROUP_ID:Ljava/util/regex/Pattern;

    .line 161
    .line 162
    invoke-static {v10, v9, v11}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->parseStringAttr(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;)Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v9

    .line 166
    move-object/from16 v23, v14

    .line 167
    .line 168
    sget-object v14, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_SAMPLERATE:Ljava/util/regex/Pattern;

    .line 169
    .line 170
    move-object/from16 v24, v8

    .line 171
    .line 172
    const/4 v8, -0x1

    .line 173
    invoke-static {v10, v14, v8}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->parseOptionalIntAttr(Ljava/lang/String;Ljava/util/regex/Pattern;I)I

    .line 174
    .line 175
    .line 176
    move-result v14

    .line 177
    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 178
    .line 179
    .line 180
    move-result-object v8

    .line 181
    invoke-virtual {v15, v9, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 182
    .line 183
    .line 184
    sget-object v8, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_BIT_DEPTH:Ljava/util/regex/Pattern;

    .line 185
    .line 186
    const/4 v14, 0x0

    .line 187
    invoke-static {v10, v8, v14}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->parseOptionalIntAttr(Ljava/lang/String;Ljava/util/regex/Pattern;I)I

    .line 188
    .line 189
    .line 190
    move-result v8

    .line 191
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 192
    .line 193
    .line 194
    move-result-object v8

    .line 195
    invoke-virtual {v2, v9, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 196
    .line 197
    .line 198
    sget-object v8, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_CHANNELS:Ljava/util/regex/Pattern;

    .line 199
    .line 200
    invoke-static {v10, v8, v11}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->parseOptionalStringAttr(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;)Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object v8

    .line 204
    if-eqz v8, :cond_a

    .line 205
    .line 206
    :try_start_0
    invoke-static {v8, v3}, Lcom/google/android/exoplayer2/util/Util;->splitAtFirst(Ljava/lang/String;Ljava/lang/String;)[Ljava/lang/String;

    .line 207
    .line 208
    .line 209
    move-result-object v3

    .line 210
    aget-object v3, v3, v14

    .line 211
    .line 212
    invoke-static {v3}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 213
    .line 214
    .line 215
    move-result v3

    .line 216
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 217
    .line 218
    .line 219
    move-result-object v3

    .line 220
    invoke-virtual {v4, v9, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 221
    .line 222
    .line 223
    goto/16 :goto_3

    .line 224
    .line 225
    :cond_3
    move-object/from16 v24, v8

    .line 226
    .line 227
    move-object/from16 v23, v14

    .line 228
    .line 229
    const-string v3, "#EXT-X-SESSION-KEY"

    .line 230
    .line 231
    invoke-virtual {v10, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 232
    .line 233
    .line 234
    move-result v3

    .line 235
    if-eqz v3, :cond_4

    .line 236
    .line 237
    sget-object v3, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_KEYFORMAT:Ljava/util/regex/Pattern;

    .line 238
    .line 239
    const-string v8, "identity"

    .line 240
    .line 241
    invoke-static {v10, v3, v8, v11}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->parseOptionalStringAttr(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String;

    .line 242
    .line 243
    .line 244
    move-result-object v3

    .line 245
    invoke-static {v10, v3, v11}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->parseDrmSchemeData(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)Lcom/google/android/exoplayer2/drm/DrmInitData$SchemeData;

    .line 246
    .line 247
    .line 248
    move-result-object v3

    .line 249
    if-eqz v3, :cond_a

    .line 250
    .line 251
    sget-object v8, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_METHOD:Ljava/util/regex/Pattern;

    .line 252
    .line 253
    invoke-static {v10, v8, v11}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->parseStringAttr(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;)Ljava/lang/String;

    .line 254
    .line 255
    .line 256
    move-result-object v8

    .line 257
    invoke-static {v8}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->parseEncryptionScheme(Ljava/lang/String;)Ljava/lang/String;

    .line 258
    .line 259
    .line 260
    move-result-object v8

    .line 261
    new-instance v9, Lcom/google/android/exoplayer2/drm/DrmInitData;

    .line 262
    .line 263
    filled-new-array {v3}, [Lcom/google/android/exoplayer2/drm/DrmInitData$SchemeData;

    .line 264
    .line 265
    .line 266
    move-result-object v3

    .line 267
    invoke-direct {v9, v8, v3}, Lcom/google/android/exoplayer2/drm/DrmInitData;-><init>(Ljava/lang/String;[Lcom/google/android/exoplayer2/drm/DrmInitData$SchemeData;)V

    .line 268
    .line 269
    .line 270
    invoke-virtual {v13, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 271
    .line 272
    .line 273
    goto/16 :goto_3

    .line 274
    .line 275
    :cond_4
    const-string v3, "#EXT-X-STREAM-INF"

    .line 276
    .line 277
    invoke-virtual {v10, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 278
    .line 279
    .line 280
    move-result v3

    .line 281
    if-eqz v3, :cond_a

    .line 282
    .line 283
    const-string v3, "CLOSED-CAPTIONS=NONE"

    .line 284
    .line 285
    invoke-virtual {v10, v3}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 286
    .line 287
    .line 288
    move-result v3

    .line 289
    or-int v17, v17, v3

    .line 290
    .line 291
    sget-object v3, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_BANDWIDTH:Ljava/util/regex/Pattern;

    .line 292
    .line 293
    invoke-static {v10, v3}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->parseIntAttr(Ljava/lang/String;Ljava/util/regex/Pattern;)I

    .line 294
    .line 295
    .line 296
    move-result v31

    .line 297
    sget-object v3, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_AVERAGE_BANDWIDTH:Ljava/util/regex/Pattern;

    .line 298
    .line 299
    const/4 v8, -0x1

    .line 300
    invoke-static {v10, v3, v8}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->parseOptionalIntAttr(Ljava/lang/String;Ljava/util/regex/Pattern;I)I

    .line 301
    .line 302
    .line 303
    sget-object v3, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_CODECS:Ljava/util/regex/Pattern;

    .line 304
    .line 305
    invoke-static {v10, v3, v11}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->parseOptionalStringAttr(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;)Ljava/lang/String;

    .line 306
    .line 307
    .line 308
    move-result-object v29

    .line 309
    sget-object v3, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_RESOLUTION:Ljava/util/regex/Pattern;

    .line 310
    .line 311
    invoke-static {v10, v3, v11}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->parseOptionalStringAttr(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;)Ljava/lang/String;

    .line 312
    .line 313
    .line 314
    move-result-object v3

    .line 315
    if-eqz v3, :cond_7

    .line 316
    .line 317
    const-string v9, "x"

    .line 318
    .line 319
    invoke-virtual {v3, v9}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 320
    .line 321
    .line 322
    move-result-object v3

    .line 323
    const/16 v21, 0x0

    .line 324
    .line 325
    aget-object v9, v3, v21

    .line 326
    .line 327
    invoke-static {v9}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 328
    .line 329
    .line 330
    move-result v9

    .line 331
    aget-object v3, v3, v16

    .line 332
    .line 333
    invoke-static {v3}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 334
    .line 335
    .line 336
    move-result v3

    .line 337
    if-lez v9, :cond_5

    .line 338
    .line 339
    if-gtz v3, :cond_6

    .line 340
    .line 341
    :cond_5
    move v3, v8

    .line 342
    move v9, v3

    .line 343
    :cond_6
    move/from16 v33, v3

    .line 344
    .line 345
    move/from16 v32, v9

    .line 346
    .line 347
    goto :goto_1

    .line 348
    :cond_7
    move/from16 v32, v8

    .line 349
    .line 350
    move/from16 v33, v32

    .line 351
    .line 352
    :goto_1
    sget-object v3, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_FRAME_RATE:Ljava/util/regex/Pattern;

    .line 353
    .line 354
    invoke-static {v10, v3, v11}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->parseOptionalStringAttr(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;)Ljava/lang/String;

    .line 355
    .line 356
    .line 357
    move-result-object v3

    .line 358
    if-eqz v3, :cond_8

    .line 359
    .line 360
    invoke-static {v3}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 361
    .line 362
    .line 363
    move-result v20

    .line 364
    :cond_8
    move/from16 v34, v20

    .line 365
    .line 366
    sget-object v3, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_VIDEO:Ljava/util/regex/Pattern;

    .line 367
    .line 368
    invoke-static {v10, v3, v11}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->parseOptionalStringAttr(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;)Ljava/lang/String;

    .line 369
    .line 370
    .line 371
    move-result-object v3

    .line 372
    sget-object v9, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_AUDIO:Ljava/util/regex/Pattern;

    .line 373
    .line 374
    invoke-static {v10, v9, v11}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->parseOptionalStringAttr(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;)Ljava/lang/String;

    .line 375
    .line 376
    .line 377
    move-result-object v9

    .line 378
    sget-object v14, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_SUBTITLES:Ljava/util/regex/Pattern;

    .line 379
    .line 380
    invoke-static {v10, v14, v11}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->parseOptionalStringAttr(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;)Ljava/lang/String;

    .line 381
    .line 382
    .line 383
    move-result-object v40

    .line 384
    sget-object v14, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_CLOSED_CAPTIONS:Ljava/util/regex/Pattern;

    .line 385
    .line 386
    invoke-static {v10, v14, v11}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->parseOptionalStringAttr(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;)Ljava/lang/String;

    .line 387
    .line 388
    .line 389
    move-result-object v41

    .line 390
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser$LineIterator;->hasNext()Z

    .line 391
    .line 392
    .line 393
    move-result v10

    .line 394
    if-eqz v10, :cond_e

    .line 395
    .line 396
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser$LineIterator;->next()Ljava/lang/String;

    .line 397
    .line 398
    .line 399
    move-result-object v10

    .line 400
    invoke-static {v10, v11}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->replaceVariableReferences(Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String;

    .line 401
    .line 402
    .line 403
    move-result-object v10

    .line 404
    invoke-static {v1, v10}, Lcom/google/android/exoplayer2/util/UriUtil;->resolveToUri(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri;

    .line 405
    .line 406
    .line 407
    move-result-object v10

    .line 408
    invoke-virtual {v15, v9}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 409
    .line 410
    .line 411
    move-result v14

    .line 412
    if-eqz v14, :cond_9

    .line 413
    .line 414
    invoke-virtual {v15, v9}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 415
    .line 416
    .line 417
    move-result-object v14

    .line 418
    check-cast v14, Ljava/lang/Integer;

    .line 419
    .line 420
    invoke-virtual {v14}, Ljava/lang/Integer;->intValue()I

    .line 421
    .line 422
    .line 423
    move-result v14

    .line 424
    move/from16 v35, v14

    .line 425
    .line 426
    goto :goto_2

    .line 427
    :cond_9
    move/from16 v35, v8

    .line 428
    .line 429
    :goto_2
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 430
    .line 431
    .line 432
    move-result v14

    .line 433
    invoke-static {v14}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 434
    .line 435
    .line 436
    move-result-object v25

    .line 437
    const/16 v37, 0x0

    .line 438
    .line 439
    const/16 v38, 0x0

    .line 440
    .line 441
    const/16 v26, 0x0

    .line 442
    .line 443
    const-string v27, "application/x-mpegURL"

    .line 444
    .line 445
    const/16 v28, 0x0

    .line 446
    .line 447
    const/16 v30, 0x0

    .line 448
    .line 449
    const/16 v36, 0x0

    .line 450
    .line 451
    invoke-static/range {v25 .. v38}, Lcom/google/android/exoplayer2/Format;->createVideoContainerFormat(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/google/android/exoplayer2/metadata/Metadata;IIIFILjava/util/List;II)Lcom/google/android/exoplayer2/Format;

    .line 452
    .line 453
    .line 454
    move-result-object v14

    .line 455
    move/from16 v8, v31

    .line 456
    .line 457
    move-object/from16 v38, v3

    .line 458
    .line 459
    if-eqz v0, :cond_b

    .line 460
    .line 461
    invoke-virtual {v10}, Landroid/net/Uri;->getLastPathSegment()Ljava/lang/String;

    .line 462
    .line 463
    .line 464
    move-result-object v3

    .line 465
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 466
    .line 467
    .line 468
    move-result v3

    .line 469
    if-eqz v3, :cond_a

    .line 470
    .line 471
    goto :goto_4

    .line 472
    :catch_0
    :cond_a
    :goto_3
    move-object v10, v2

    .line 473
    goto :goto_6

    .line 474
    :cond_b
    :goto_4
    invoke-virtual {v2, v9}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 475
    .line 476
    .line 477
    move-result-object v3

    .line 478
    if-nez v3, :cond_c

    .line 479
    .line 480
    const/4 v3, 0x0

    .line 481
    goto :goto_5

    .line 482
    :cond_c
    invoke-virtual {v2, v9}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 483
    .line 484
    .line 485
    move-result-object v3

    .line 486
    check-cast v3, Ljava/lang/Integer;

    .line 487
    .line 488
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 489
    .line 490
    .line 491
    move-result v3

    .line 492
    :goto_5
    iput v3, v14, Lcom/google/android/exoplayer2/Format;->bitDepth:I

    .line 493
    .line 494
    new-instance v35, Lcom/google/android/exoplayer2/source/hls/playlist/HlsMasterPlaylist$Variant;

    .line 495
    .line 496
    move-object/from16 v39, v9

    .line 497
    .line 498
    move-object/from16 v36, v10

    .line 499
    .line 500
    move-object/from16 v37, v14

    .line 501
    .line 502
    invoke-direct/range {v35 .. v41}, Lcom/google/android/exoplayer2/source/hls/playlist/HlsMasterPlaylist$Variant;-><init>(Landroid/net/Uri;Lcom/google/android/exoplayer2/Format;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 503
    .line 504
    .line 505
    move-object/from16 v9, v35

    .line 506
    .line 507
    move-object/from16 v3, v36

    .line 508
    .line 509
    invoke-virtual {v6, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 510
    .line 511
    .line 512
    invoke-virtual {v5, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 513
    .line 514
    .line 515
    move-result-object v9

    .line 516
    check-cast v9, Ljava/util/ArrayList;

    .line 517
    .line 518
    if-nez v9, :cond_d

    .line 519
    .line 520
    new-instance v9, Ljava/util/ArrayList;

    .line 521
    .line 522
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 523
    .line 524
    .line 525
    invoke-virtual {v5, v3, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 526
    .line 527
    .line 528
    :cond_d
    new-instance v35, Lcom/google/android/exoplayer2/source/hls/HlsTrackMetadataEntry$VariantInfo;

    .line 529
    .line 530
    move-object v10, v2

    .line 531
    int-to-long v2, v8

    .line 532
    move-wide/from16 v36, v2

    .line 533
    .line 534
    invoke-direct/range {v35 .. v41}, Lcom/google/android/exoplayer2/source/hls/HlsTrackMetadataEntry$VariantInfo;-><init>(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 535
    .line 536
    .line 537
    move-object/from16 v2, v35

    .line 538
    .line 539
    invoke-virtual {v9, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 540
    .line 541
    .line 542
    :goto_6
    move-object v2, v10

    .line 543
    move/from16 v10, v19

    .line 544
    .line 545
    move-object/from16 v9, v22

    .line 546
    .line 547
    move-object/from16 v14, v23

    .line 548
    .line 549
    move-object/from16 v8, v24

    .line 550
    .line 551
    goto/16 :goto_0

    .line 552
    .line 553
    :cond_e
    new-instance v0, Lcom/google/android/exoplayer2/ParserException;

    .line 554
    .line 555
    const-string v1, "#EXT-X-STREAM-INF tag must be followed by another line"

    .line 556
    .line 557
    invoke-direct {v0, v1}, Lcom/google/android/exoplayer2/ParserException;-><init>(Ljava/lang/String;)V

    .line 558
    .line 559
    .line 560
    throw v0

    .line 561
    :cond_f
    move-object/from16 v24, v8

    .line 562
    .line 563
    move-object/from16 v22, v9

    .line 564
    .line 565
    move/from16 v19, v10

    .line 566
    .line 567
    move-object/from16 v23, v14

    .line 568
    .line 569
    new-instance v0, Ljava/util/ArrayList;

    .line 570
    .line 571
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 572
    .line 573
    .line 574
    new-instance v2, Ljava/util/HashSet;

    .line 575
    .line 576
    invoke-direct {v2}, Ljava/util/HashSet;-><init>()V

    .line 577
    .line 578
    .line 579
    const/4 v4, 0x0

    .line 580
    :goto_7
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 581
    .line 582
    .line 583
    move-result v8

    .line 584
    const/4 v9, 0x0

    .line 585
    if-ge v4, v8, :cond_12

    .line 586
    .line 587
    invoke-virtual {v6, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 588
    .line 589
    .line 590
    move-result-object v8

    .line 591
    check-cast v8, Lcom/google/android/exoplayer2/source/hls/playlist/HlsMasterPlaylist$Variant;

    .line 592
    .line 593
    iget-object v10, v8, Lcom/google/android/exoplayer2/source/hls/playlist/HlsMasterPlaylist$Variant;->url:Landroid/net/Uri;

    .line 594
    .line 595
    invoke-virtual {v2, v10}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 596
    .line 597
    .line 598
    move-result v10

    .line 599
    if-eqz v10, :cond_11

    .line 600
    .line 601
    iget-object v10, v8, Lcom/google/android/exoplayer2/source/hls/playlist/HlsMasterPlaylist$Variant;->format:Lcom/google/android/exoplayer2/Format;

    .line 602
    .line 603
    iget-object v10, v10, Lcom/google/android/exoplayer2/Format;->metadata:Lcom/google/android/exoplayer2/metadata/Metadata;

    .line 604
    .line 605
    if-nez v10, :cond_10

    .line 606
    .line 607
    move/from16 v10, v16

    .line 608
    .line 609
    goto :goto_8

    .line 610
    :cond_10
    const/4 v10, 0x0

    .line 611
    :goto_8
    invoke-static {v10}, Lcom/google/android/exoplayer2/util/Assertions;->checkState(Z)V

    .line 612
    .line 613
    .line 614
    new-instance v10, Lcom/google/android/exoplayer2/source/hls/HlsTrackMetadataEntry;

    .line 615
    .line 616
    iget-object v14, v8, Lcom/google/android/exoplayer2/source/hls/playlist/HlsMasterPlaylist$Variant;->url:Landroid/net/Uri;

    .line 617
    .line 618
    invoke-virtual {v5, v14}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 619
    .line 620
    .line 621
    move-result-object v14

    .line 622
    check-cast v14, Ljava/util/ArrayList;

    .line 623
    .line 624
    invoke-static {v14}, Lcom/google/android/exoplayer2/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 625
    .line 626
    .line 627
    move-result-object v14

    .line 628
    check-cast v14, Ljava/util/List;

    .line 629
    .line 630
    invoke-direct {v10, v9, v9, v14}, Lcom/google/android/exoplayer2/source/hls/HlsTrackMetadataEntry;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V

    .line 631
    .line 632
    .line 633
    iget-object v9, v8, Lcom/google/android/exoplayer2/source/hls/playlist/HlsMasterPlaylist$Variant;->format:Lcom/google/android/exoplayer2/Format;

    .line 634
    .line 635
    new-instance v14, Lcom/google/android/exoplayer2/metadata/Metadata;

    .line 636
    .line 637
    move-object/from16 p0, v2

    .line 638
    .line 639
    move/from16 v15, v16

    .line 640
    .line 641
    new-array v2, v15, [Lcom/google/android/exoplayer2/metadata/Metadata$Entry;

    .line 642
    .line 643
    const/16 v21, 0x0

    .line 644
    .line 645
    aput-object v10, v2, v21

    .line 646
    .line 647
    invoke-direct {v14, v2}, Lcom/google/android/exoplayer2/metadata/Metadata;-><init>([Lcom/google/android/exoplayer2/metadata/Metadata$Entry;)V

    .line 648
    .line 649
    .line 650
    invoke-virtual {v9, v14}, Lcom/google/android/exoplayer2/Format;->copyWithMetadata(Lcom/google/android/exoplayer2/metadata/Metadata;)Lcom/google/android/exoplayer2/Format;

    .line 651
    .line 652
    .line 653
    move-result-object v2

    .line 654
    invoke-virtual {v8, v2}, Lcom/google/android/exoplayer2/source/hls/playlist/HlsMasterPlaylist$Variant;->copyWithFormat(Lcom/google/android/exoplayer2/Format;)Lcom/google/android/exoplayer2/source/hls/playlist/HlsMasterPlaylist$Variant;

    .line 655
    .line 656
    .line 657
    move-result-object v2

    .line 658
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 659
    .line 660
    .line 661
    goto :goto_9

    .line 662
    :cond_11
    move-object/from16 p0, v2

    .line 663
    .line 664
    move/from16 v15, v16

    .line 665
    .line 666
    :goto_9
    add-int/2addr v4, v15

    .line 667
    move-object/from16 v2, p0

    .line 668
    .line 669
    move/from16 v16, v15

    .line 670
    .line 671
    goto :goto_7

    .line 672
    :cond_12
    move-object v2, v9

    .line 673
    move-object v8, v2

    .line 674
    const/4 v14, 0x0

    .line 675
    :goto_a
    invoke-virtual {v12}, Ljava/util/ArrayList;->size()I

    .line 676
    .line 677
    .line 678
    move-result v4

    .line 679
    if-ge v14, v4, :cond_22

    .line 680
    .line 681
    invoke-virtual {v12, v14}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 682
    .line 683
    .line 684
    move-result-object v4

    .line 685
    check-cast v4, Ljava/lang/String;

    .line 686
    .line 687
    sget-object v5, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_GROUP_ID:Ljava/util/regex/Pattern;

    .line 688
    .line 689
    invoke-static {v4, v5, v11}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->parseStringAttr(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;)Ljava/lang/String;

    .line 690
    .line 691
    .line 692
    move-result-object v5

    .line 693
    sget-object v10, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_NAME:Ljava/util/regex/Pattern;

    .line 694
    .line 695
    invoke-static {v4, v10, v11}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->parseStringAttr(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;)Ljava/lang/String;

    .line 696
    .line 697
    .line 698
    move-result-object v10

    .line 699
    sget-object v15, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_URI:Ljava/util/regex/Pattern;

    .line 700
    .line 701
    invoke-static {v4, v15, v11}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->parseOptionalStringAttr(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;)Ljava/lang/String;

    .line 702
    .line 703
    .line 704
    move-result-object v15

    .line 705
    if-nez v15, :cond_13

    .line 706
    .line 707
    move-object v15, v9

    .line 708
    goto :goto_b

    .line 709
    :cond_13
    invoke-static {v1, v15}, Lcom/google/android/exoplayer2/util/UriUtil;->resolveToUri(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri;

    .line 710
    .line 711
    .line 712
    move-result-object v15

    .line 713
    :goto_b
    sget-object v9, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_LANGUAGE:Ljava/util/regex/Pattern;

    .line 714
    .line 715
    invoke-static {v4, v9, v11}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->parseOptionalStringAttr(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;)Ljava/lang/String;

    .line 716
    .line 717
    .line 718
    move-result-object v33

    .line 719
    invoke-static {v4}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->parseSelectionFlags(Ljava/lang/String;)I

    .line 720
    .line 721
    .line 722
    move-result v31

    .line 723
    invoke-static {v4, v11}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->parseRoleFlags(Ljava/lang/String;Ljava/util/Map;)I

    .line 724
    .line 725
    .line 726
    move-result v32

    .line 727
    const-string v9, ":"

    .line 728
    .line 729
    invoke-static {v5, v9, v10}, LJ3/e;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 730
    .line 731
    .line 732
    move-result-object v25

    .line 733
    new-instance v9, Lcom/google/android/exoplayer2/metadata/Metadata;

    .line 734
    .line 735
    new-instance v1, Lcom/google/android/exoplayer2/source/hls/HlsTrackMetadataEntry;

    .line 736
    .line 737
    move-object/from16 p2, v2

    .line 738
    .line 739
    sget-object v2, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 740
    .line 741
    invoke-direct {v1, v5, v10, v2}, Lcom/google/android/exoplayer2/source/hls/HlsTrackMetadataEntry;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V

    .line 742
    .line 743
    .line 744
    move-object/from16 v26, v1

    .line 745
    .line 746
    const/4 v2, 0x1

    .line 747
    new-array v1, v2, [Lcom/google/android/exoplayer2/metadata/Metadata$Entry;

    .line 748
    .line 749
    const/16 v21, 0x0

    .line 750
    .line 751
    aput-object v26, v1, v21

    .line 752
    .line 753
    invoke-direct {v9, v1}, Lcom/google/android/exoplayer2/metadata/Metadata;-><init>([Lcom/google/android/exoplayer2/metadata/Metadata$Entry;)V

    .line 754
    .line 755
    .line 756
    sget-object v1, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_TYPE:Ljava/util/regex/Pattern;

    .line 757
    .line 758
    invoke-static {v4, v1, v11}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->parseStringAttr(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;)Ljava/lang/String;

    .line 759
    .line 760
    .line 761
    move-result-object v1

    .line 762
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 763
    .line 764
    .line 765
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 766
    .line 767
    .line 768
    move-result v2

    .line 769
    sparse-switch v2, :sswitch_data_0

    .line 770
    .line 771
    .line 772
    :goto_c
    const/4 v1, -0x1

    .line 773
    goto :goto_d

    .line 774
    :sswitch_0
    const-string v2, "VIDEO"

    .line 775
    .line 776
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 777
    .line 778
    .line 779
    move-result v1

    .line 780
    if-nez v1, :cond_14

    .line 781
    .line 782
    goto :goto_c

    .line 783
    :cond_14
    const/4 v1, 0x3

    .line 784
    goto :goto_d

    .line 785
    :sswitch_1
    const-string v2, "AUDIO"

    .line 786
    .line 787
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 788
    .line 789
    .line 790
    move-result v1

    .line 791
    if-nez v1, :cond_15

    .line 792
    .line 793
    goto :goto_c

    .line 794
    :cond_15
    const/4 v1, 0x2

    .line 795
    goto :goto_d

    .line 796
    :sswitch_2
    const-string v2, "CLOSED-CAPTIONS"

    .line 797
    .line 798
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 799
    .line 800
    .line 801
    move-result v1

    .line 802
    if-nez v1, :cond_16

    .line 803
    .line 804
    goto :goto_c

    .line 805
    :cond_16
    const/4 v1, 0x1

    .line 806
    goto :goto_d

    .line 807
    :sswitch_3
    const-string v2, "SUBTITLES"

    .line 808
    .line 809
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 810
    .line 811
    .line 812
    move-result v1

    .line 813
    if-nez v1, :cond_17

    .line 814
    .line 815
    goto :goto_c

    .line 816
    :cond_17
    const/4 v1, 0x0

    .line 817
    :goto_d
    packed-switch v1, :pswitch_data_0

    .line 818
    .line 819
    .line 820
    :goto_e
    move-object/from16 v39, v3

    .line 821
    .line 822
    move-object/from16 v38, v6

    .line 823
    .line 824
    move-object/from16 v2, v22

    .line 825
    .line 826
    move-object/from16 v1, v24

    .line 827
    .line 828
    const/4 v4, 0x2

    .line 829
    const/16 v21, 0x0

    .line 830
    .line 831
    goto/16 :goto_1a

    .line 832
    .line 833
    :pswitch_0
    invoke-static {v6, v5}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->getVariantWithVideoGroup(Ljava/util/ArrayList;Ljava/lang/String;)Lcom/google/android/exoplayer2/source/hls/playlist/HlsMasterPlaylist$Variant;

    .line 834
    .line 835
    .line 836
    move-result-object v1

    .line 837
    if-eqz v1, :cond_18

    .line 838
    .line 839
    iget-object v1, v1, Lcom/google/android/exoplayer2/source/hls/playlist/HlsMasterPlaylist$Variant;->format:Lcom/google/android/exoplayer2/Format;

    .line 840
    .line 841
    iget-object v2, v1, Lcom/google/android/exoplayer2/Format;->codecs:Ljava/lang/String;

    .line 842
    .line 843
    const/4 v4, 0x2

    .line 844
    invoke-static {v2, v4}, Lcom/google/android/exoplayer2/util/Util;->getCodecsOfType(Ljava/lang/String;I)Ljava/lang/String;

    .line 845
    .line 846
    .line 847
    move-result-object v2

    .line 848
    iget v4, v1, Lcom/google/android/exoplayer2/Format;->width:I

    .line 849
    .line 850
    move-object/from16 v26, v2

    .line 851
    .line 852
    iget v2, v1, Lcom/google/android/exoplayer2/Format;->height:I

    .line 853
    .line 854
    iget v1, v1, Lcom/google/android/exoplayer2/Format;->frameRate:F

    .line 855
    .line 856
    move/from16 v34, v1

    .line 857
    .line 858
    move/from16 v33, v2

    .line 859
    .line 860
    move-object/from16 v29, v26

    .line 861
    .line 862
    move/from16 v36, v32

    .line 863
    .line 864
    move/from16 v32, v4

    .line 865
    .line 866
    goto :goto_f

    .line 867
    :cond_18
    move/from16 v34, v20

    .line 868
    .line 869
    move/from16 v36, v32

    .line 870
    .line 871
    const/16 v29, 0x0

    .line 872
    .line 873
    const/16 v32, -0x1

    .line 874
    .line 875
    const/16 v33, -0x1

    .line 876
    .line 877
    :goto_f
    if-eqz v29, :cond_19

    .line 878
    .line 879
    invoke-static/range {v29 .. v29}, Lcom/google/android/exoplayer2/util/MimeTypes;->getMediaMimeType(Ljava/lang/String;)Ljava/lang/String;

    .line 880
    .line 881
    .line 882
    move-result-object v1

    .line 883
    move-object/from16 v28, v1

    .line 884
    .line 885
    :goto_10
    move/from16 v35, v31

    .line 886
    .line 887
    goto :goto_11

    .line 888
    :cond_19
    const/16 v28, 0x0

    .line 889
    .line 890
    goto :goto_10

    .line 891
    :goto_11
    const/16 v31, -0x1

    .line 892
    .line 893
    move/from16 v37, v36

    .line 894
    .line 895
    move/from16 v36, v35

    .line 896
    .line 897
    const/16 v35, 0x0

    .line 898
    .line 899
    const-string v27, "application/x-mpegURL"

    .line 900
    .line 901
    const/16 v30, 0x0

    .line 902
    .line 903
    move-object/from16 v26, v10

    .line 904
    .line 905
    invoke-static/range {v25 .. v37}, Lcom/google/android/exoplayer2/Format;->createVideoContainerFormat(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/google/android/exoplayer2/metadata/Metadata;IIIFLjava/util/List;II)Lcom/google/android/exoplayer2/Format;

    .line 906
    .line 907
    .line 908
    move-result-object v1

    .line 909
    move-object/from16 v2, v26

    .line 910
    .line 911
    invoke-virtual {v1, v9}, Lcom/google/android/exoplayer2/Format;->copyWithMetadata(Lcom/google/android/exoplayer2/metadata/Metadata;)Lcom/google/android/exoplayer2/Format;

    .line 912
    .line 913
    .line 914
    move-result-object v1

    .line 915
    if-nez v15, :cond_1a

    .line 916
    .line 917
    goto :goto_e

    .line 918
    :cond_1a
    new-instance v4, Lcom/google/android/exoplayer2/source/hls/playlist/HlsMasterPlaylist$Rendition;

    .line 919
    .line 920
    invoke-direct {v4, v15, v1, v5, v2}, Lcom/google/android/exoplayer2/source/hls/playlist/HlsMasterPlaylist$Rendition;-><init>(Landroid/net/Uri;Lcom/google/android/exoplayer2/Format;Ljava/lang/String;Ljava/lang/String;)V

    .line 921
    .line 922
    .line 923
    invoke-virtual {v7, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 924
    .line 925
    .line 926
    goto :goto_e

    .line 927
    :pswitch_1
    move-object v2, v10

    .line 928
    invoke-static {v6, v5}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->getVariantWithAudioGroup(Ljava/util/ArrayList;Ljava/lang/String;)Lcom/google/android/exoplayer2/source/hls/playlist/HlsMasterPlaylist$Variant;

    .line 929
    .line 930
    .line 931
    move-result-object v1

    .line 932
    if-eqz v1, :cond_1b

    .line 933
    .line 934
    iget-object v10, v1, Lcom/google/android/exoplayer2/source/hls/playlist/HlsMasterPlaylist$Variant;->format:Lcom/google/android/exoplayer2/Format;

    .line 935
    .line 936
    iget-object v10, v10, Lcom/google/android/exoplayer2/Format;->codecs:Ljava/lang/String;

    .line 937
    .line 938
    move-object/from16 v26, v2

    .line 939
    .line 940
    const/4 v2, 0x1

    .line 941
    invoke-static {v10, v2}, Lcom/google/android/exoplayer2/util/Util;->getCodecsOfType(Ljava/lang/String;I)Ljava/lang/String;

    .line 942
    .line 943
    .line 944
    move-result-object v10

    .line 945
    goto :goto_12

    .line 946
    :cond_1b
    move-object/from16 v26, v2

    .line 947
    .line 948
    const/4 v10, 0x0

    .line 949
    :goto_12
    if-eqz v10, :cond_1c

    .line 950
    .line 951
    invoke-static {v10}, Lcom/google/android/exoplayer2/util/MimeTypes;->getMediaMimeType(Ljava/lang/String;)Ljava/lang/String;

    .line 952
    .line 953
    .line 954
    move-result-object v2

    .line 955
    :goto_13
    move-object/from16 v38, v6

    .line 956
    .line 957
    goto :goto_14

    .line 958
    :cond_1c
    const/4 v2, 0x0

    .line 959
    goto :goto_13

    .line 960
    :goto_14
    sget-object v6, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_CHANNELS:Ljava/util/regex/Pattern;

    .line 961
    .line 962
    invoke-static {v4, v6, v11}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->parseOptionalStringAttr(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;)Ljava/lang/String;

    .line 963
    .line 964
    .line 965
    move-result-object v4

    .line 966
    if-eqz v4, :cond_1e

    .line 967
    .line 968
    invoke-static {v4, v3}, Lcom/google/android/exoplayer2/util/Util;->splitAtFirst(Ljava/lang/String;Ljava/lang/String;)[Ljava/lang/String;

    .line 969
    .line 970
    .line 971
    move-result-object v6

    .line 972
    const/16 v21, 0x0

    .line 973
    .line 974
    aget-object v6, v6, v21

    .line 975
    .line 976
    invoke-static {v6}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 977
    .line 978
    .line 979
    move-result v6

    .line 980
    move-object/from16 v39, v3

    .line 981
    .line 982
    const-string v3, "audio/eac3"

    .line 983
    .line 984
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 985
    .line 986
    .line 987
    move-result v3

    .line 988
    if-eqz v3, :cond_1d

    .line 989
    .line 990
    const-string v3, "/JOC"

    .line 991
    .line 992
    invoke-virtual {v4, v3}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 993
    .line 994
    .line 995
    move-result v3

    .line 996
    if-eqz v3, :cond_1d

    .line 997
    .line 998
    invoke-static {v1, v0, v5}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->updateVariantToDolbyAtmosFormat(Lcom/google/android/exoplayer2/source/hls/playlist/HlsMasterPlaylist$Variant;Ljava/util/ArrayList;Ljava/lang/String;)V

    .line 999
    .line 1000
    .line 1001
    const-string v2, "audio/eac3-joc"

    .line 1002
    .line 1003
    const-string v10, "ec+3"

    .line 1004
    .line 1005
    :cond_1d
    move-object/from16 v28, v2

    .line 1006
    .line 1007
    move-object/from16 v29, v10

    .line 1008
    .line 1009
    move/from16 v36, v32

    .line 1010
    .line 1011
    move-object/from16 v37, v33

    .line 1012
    .line 1013
    move/from16 v32, v6

    .line 1014
    .line 1015
    goto :goto_15

    .line 1016
    :cond_1e
    move-object/from16 v39, v3

    .line 1017
    .line 1018
    const/16 v21, 0x0

    .line 1019
    .line 1020
    move-object/from16 v28, v2

    .line 1021
    .line 1022
    move-object/from16 v29, v10

    .line 1023
    .line 1024
    move/from16 v36, v32

    .line 1025
    .line 1026
    move-object/from16 v37, v33

    .line 1027
    .line 1028
    const/16 v32, -0x1

    .line 1029
    .line 1030
    :goto_15
    const/16 v33, -0x1

    .line 1031
    .line 1032
    const/16 v34, 0x0

    .line 1033
    .line 1034
    const-string v27, "application/x-mpegURL"

    .line 1035
    .line 1036
    const/16 v30, 0x0

    .line 1037
    .line 1038
    move/from16 v35, v31

    .line 1039
    .line 1040
    const/16 v31, -0x1

    .line 1041
    .line 1042
    invoke-static/range {v25 .. v37}, Lcom/google/android/exoplayer2/Format;->createAudioContainerFormat(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/google/android/exoplayer2/metadata/Metadata;IIILjava/util/List;IILjava/lang/String;)Lcom/google/android/exoplayer2/Format;

    .line 1043
    .line 1044
    .line 1045
    move-result-object v1

    .line 1046
    move-object/from16 v2, v26

    .line 1047
    .line 1048
    if-nez v15, :cond_1f

    .line 1049
    .line 1050
    move-object/from16 v3, p2

    .line 1051
    .line 1052
    move-object v8, v1

    .line 1053
    move-object/from16 v2, v22

    .line 1054
    .line 1055
    move-object/from16 v1, v24

    .line 1056
    .line 1057
    const/4 v4, 0x2

    .line 1058
    :goto_16
    const/16 v16, 0x1

    .line 1059
    .line 1060
    goto/16 :goto_1b

    .line 1061
    .line 1062
    :cond_1f
    new-instance v3, Lcom/google/android/exoplayer2/source/hls/playlist/HlsMasterPlaylist$Rendition;

    .line 1063
    .line 1064
    invoke-virtual {v1, v9}, Lcom/google/android/exoplayer2/Format;->copyWithMetadata(Lcom/google/android/exoplayer2/metadata/Metadata;)Lcom/google/android/exoplayer2/Format;

    .line 1065
    .line 1066
    .line 1067
    move-result-object v1

    .line 1068
    invoke-direct {v3, v15, v1, v5, v2}, Lcom/google/android/exoplayer2/source/hls/playlist/HlsMasterPlaylist$Rendition;-><init>(Landroid/net/Uri;Lcom/google/android/exoplayer2/Format;Ljava/lang/String;Ljava/lang/String;)V

    .line 1069
    .line 1070
    .line 1071
    move-object/from16 v1, v24

    .line 1072
    .line 1073
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1074
    .line 1075
    .line 1076
    move-object/from16 v2, v22

    .line 1077
    .line 1078
    const/4 v4, 0x2

    .line 1079
    goto/16 :goto_1a

    .line 1080
    .line 1081
    :pswitch_2
    move-object/from16 v39, v3

    .line 1082
    .line 1083
    move-object/from16 v38, v6

    .line 1084
    .line 1085
    move-object v2, v10

    .line 1086
    move-object/from16 v1, v24

    .line 1087
    .line 1088
    const/16 v21, 0x0

    .line 1089
    .line 1090
    sget-object v3, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_INSTREAM_ID:Ljava/util/regex/Pattern;

    .line 1091
    .line 1092
    invoke-static {v4, v3, v11}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->parseStringAttr(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;)Ljava/lang/String;

    .line 1093
    .line 1094
    .line 1095
    move-result-object v3

    .line 1096
    const-string v4, "CC"

    .line 1097
    .line 1098
    invoke-virtual {v3, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 1099
    .line 1100
    .line 1101
    move-result v4

    .line 1102
    if-eqz v4, :cond_20

    .line 1103
    .line 1104
    const/4 v4, 0x2

    .line 1105
    invoke-virtual {v3, v4}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 1106
    .line 1107
    .line 1108
    move-result-object v3

    .line 1109
    invoke-static {v3}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 1110
    .line 1111
    .line 1112
    move-result v3

    .line 1113
    const-string v5, "application/cea-608"

    .line 1114
    .line 1115
    :goto_17
    move/from16 v34, v3

    .line 1116
    .line 1117
    move-object/from16 v28, v5

    .line 1118
    .line 1119
    goto :goto_18

    .line 1120
    :cond_20
    const/4 v4, 0x2

    .line 1121
    const/4 v5, 0x7

    .line 1122
    invoke-virtual {v3, v5}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 1123
    .line 1124
    .line 1125
    move-result-object v3

    .line 1126
    invoke-static {v3}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 1127
    .line 1128
    .line 1129
    move-result v3

    .line 1130
    const-string v5, "application/cea-708"

    .line 1131
    .line 1132
    goto :goto_17

    .line 1133
    :goto_18
    if-nez p2, :cond_21

    .line 1134
    .line 1135
    new-instance v3, Ljava/util/ArrayList;

    .line 1136
    .line 1137
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 1138
    .line 1139
    .line 1140
    goto :goto_19

    .line 1141
    :cond_21
    move-object/from16 v3, p2

    .line 1142
    .line 1143
    :goto_19
    const/16 v29, 0x0

    .line 1144
    .line 1145
    const/16 v30, -0x1

    .line 1146
    .line 1147
    const/16 v27, 0x0

    .line 1148
    .line 1149
    move-object/from16 v26, v2

    .line 1150
    .line 1151
    invoke-static/range {v25 .. v34}, Lcom/google/android/exoplayer2/Format;->createTextContainerFormat(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;I)Lcom/google/android/exoplayer2/Format;

    .line 1152
    .line 1153
    .line 1154
    move-result-object v2

    .line 1155
    invoke-interface {v3, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 1156
    .line 1157
    .line 1158
    move-object/from16 v2, v22

    .line 1159
    .line 1160
    goto :goto_16

    .line 1161
    :pswitch_3
    move-object/from16 v39, v3

    .line 1162
    .line 1163
    move-object/from16 v38, v6

    .line 1164
    .line 1165
    move-object/from16 v26, v10

    .line 1166
    .line 1167
    move-object/from16 v1, v24

    .line 1168
    .line 1169
    const/4 v4, 0x2

    .line 1170
    const/16 v21, 0x0

    .line 1171
    .line 1172
    const/16 v29, 0x0

    .line 1173
    .line 1174
    const/16 v30, -0x1

    .line 1175
    .line 1176
    const-string v27, "application/x-mpegURL"

    .line 1177
    .line 1178
    const-string v28, "text/vtt"

    .line 1179
    .line 1180
    invoke-static/range {v25 .. v33}, Lcom/google/android/exoplayer2/Format;->createTextContainerFormat(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;)Lcom/google/android/exoplayer2/Format;

    .line 1181
    .line 1182
    .line 1183
    move-result-object v2

    .line 1184
    move-object/from16 v3, v26

    .line 1185
    .line 1186
    invoke-virtual {v2, v9}, Lcom/google/android/exoplayer2/Format;->copyWithMetadata(Lcom/google/android/exoplayer2/metadata/Metadata;)Lcom/google/android/exoplayer2/Format;

    .line 1187
    .line 1188
    .line 1189
    move-result-object v2

    .line 1190
    new-instance v6, Lcom/google/android/exoplayer2/source/hls/playlist/HlsMasterPlaylist$Rendition;

    .line 1191
    .line 1192
    invoke-direct {v6, v15, v2, v5, v3}, Lcom/google/android/exoplayer2/source/hls/playlist/HlsMasterPlaylist$Rendition;-><init>(Landroid/net/Uri;Lcom/google/android/exoplayer2/Format;Ljava/lang/String;Ljava/lang/String;)V

    .line 1193
    .line 1194
    .line 1195
    move-object/from16 v2, v22

    .line 1196
    .line 1197
    invoke-virtual {v2, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1198
    .line 1199
    .line 1200
    :goto_1a
    move-object/from16 v3, p2

    .line 1201
    .line 1202
    goto/16 :goto_16

    .line 1203
    .line 1204
    :goto_1b
    add-int/lit8 v14, v14, 0x1

    .line 1205
    .line 1206
    move-object/from16 v24, v1

    .line 1207
    .line 1208
    move-object/from16 v22, v2

    .line 1209
    .line 1210
    move-object v2, v3

    .line 1211
    move-object/from16 v6, v38

    .line 1212
    .line 1213
    move-object/from16 v3, v39

    .line 1214
    .line 1215
    const/4 v9, 0x0

    .line 1216
    move-object/from16 v1, p1

    .line 1217
    .line 1218
    goto/16 :goto_a

    .line 1219
    .line 1220
    :cond_22
    move-object/from16 p2, v2

    .line 1221
    .line 1222
    move-object/from16 v2, v22

    .line 1223
    .line 1224
    move-object/from16 v1, v24

    .line 1225
    .line 1226
    if-eqz v17, :cond_23

    .line 1227
    .line 1228
    sget-object v3, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 1229
    .line 1230
    move-object v9, v3

    .line 1231
    :goto_1c
    move-object v3, v0

    .line 1232
    goto :goto_1d

    .line 1233
    :cond_23
    move-object/from16 v9, p2

    .line 1234
    .line 1235
    goto :goto_1c

    .line 1236
    :goto_1d
    new-instance v0, Lcom/google/android/exoplayer2/source/hls/playlist/HlsMasterPlaylist;

    .line 1237
    .line 1238
    move-object v5, v1

    .line 1239
    move-object v6, v2

    .line 1240
    move-object v4, v7

    .line 1241
    move-object v12, v13

    .line 1242
    move-object/from16 v7, v18

    .line 1243
    .line 1244
    move/from16 v10, v19

    .line 1245
    .line 1246
    move-object/from16 v2, v23

    .line 1247
    .line 1248
    move-object/from16 v1, p1

    .line 1249
    .line 1250
    invoke-direct/range {v0 .. v12}, Lcom/google/android/exoplayer2/source/hls/playlist/HlsMasterPlaylist;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/google/android/exoplayer2/Format;Ljava/util/List;ZLjava/util/Map;Ljava/util/List;)V

    .line 1251
    .line 1252
    .line 1253
    return-object v0

    .line 1254
    nop

    .line 1255
    :sswitch_data_0
    .sparse-switch
        -0x392db8c5 -> :sswitch_3
        -0x13dc6572 -> :sswitch_2
        0x3bba3b6 -> :sswitch_1
        0x4de1c5b -> :sswitch_0
    .end sparse-switch

    .line 1256
    .line 1257
    .line 1258
    .line 1259
    .line 1260
    .line 1261
    .line 1262
    .line 1263
    .line 1264
    .line 1265
    .line 1266
    .line 1267
    .line 1268
    .line 1269
    .line 1270
    .line 1271
    .line 1272
    .line 1273
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private static parseMediaPlaylist(Lcom/google/android/exoplayer2/source/hls/playlist/HlsMasterPlaylist;ZLcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser$LineIterator;Ljava/lang/String;)Lcom/google/android/exoplayer2/source/hls/playlist/HlsMediaPlaylist;
    .locals 61
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-boolean v1, v0, Lcom/google/android/exoplayer2/source/hls/playlist/HlsPlaylist;->hasIndependentSegments:Z

    .line 4
    .line 5
    new-instance v2, Ljava/util/HashMap;

    .line 6
    .line 7
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 8
    .line 9
    .line 10
    new-instance v3, Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 13
    .line 14
    .line 15
    new-instance v6, Ljava/util/ArrayList;

    .line 16
    .line 17
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 18
    .line 19
    .line 20
    new-instance v4, Ljava/util/TreeMap;

    .line 21
    .line 22
    invoke-direct {v4}, Ljava/util/TreeMap;-><init>()V

    .line 23
    .line 24
    .line 25
    const-wide v7, -0x7fffffffffffffffL    # -4.9E-324

    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    const-wide/16 v9, 0x0

    .line 31
    .line 32
    const-string v13, ""

    .line 33
    .line 34
    const-wide/16 v14, -0x1

    .line 35
    .line 36
    move/from16 v18, v1

    .line 37
    .line 38
    move-wide/from16 v16, v7

    .line 39
    .line 40
    move-wide/from16 v19, v9

    .line 41
    .line 42
    move-wide/from16 v23, v19

    .line 43
    .line 44
    move-wide/from16 v28, v23

    .line 45
    .line 46
    move-wide/from16 v44, v28

    .line 47
    .line 48
    move-wide/from16 v49, v44

    .line 49
    .line 50
    move-wide/from16 v51, v49

    .line 51
    .line 52
    move-object/from16 v48, v13

    .line 53
    .line 54
    move-wide/from16 v25, v14

    .line 55
    .line 56
    move-wide/from16 v42, v25

    .line 57
    .line 58
    const/4 v1, 0x0

    .line 59
    const/4 v12, 0x0

    .line 60
    const/4 v14, 0x0

    .line 61
    const/4 v15, 0x1

    .line 62
    const/16 v21, 0x0

    .line 63
    .line 64
    const/16 v22, 0x0

    .line 65
    .line 66
    const/16 v27, 0x0

    .line 67
    .line 68
    const/16 v30, 0x0

    .line 69
    .line 70
    const/16 v35, 0x0

    .line 71
    .line 72
    const/16 v38, 0x0

    .line 73
    .line 74
    const/16 v40, 0x0

    .line 75
    .line 76
    const/16 v41, 0x0

    .line 77
    .line 78
    const/16 v46, 0x0

    .line 79
    .line 80
    const/16 v47, 0x0

    .line 81
    .line 82
    :goto_0
    const/16 v53, 0x0

    .line 83
    .line 84
    :cond_0
    :goto_1
    invoke-virtual/range {p2 .. p2}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser$LineIterator;->hasNext()Z

    .line 85
    .line 86
    .line 87
    move-result v31

    .line 88
    if-eqz v31, :cond_29

    .line 89
    .line 90
    const/16 v54, 0x0

    .line 91
    .line 92
    invoke-virtual/range {p2 .. p2}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser$LineIterator;->next()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v5

    .line 96
    const-string v11, "#EXT"

    .line 97
    .line 98
    invoke-virtual {v5, v11}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 99
    .line 100
    .line 101
    move-result v11

    .line 102
    if-eqz v11, :cond_1

    .line 103
    .line 104
    invoke-virtual {v6, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    :cond_1
    const-string v11, "#EXT-X-PLAYLIST-TYPE"

    .line 108
    .line 109
    invoke-virtual {v5, v11}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 110
    .line 111
    .line 112
    move-result v11

    .line 113
    const/16 v31, 0x2

    .line 114
    .line 115
    if-eqz v11, :cond_3

    .line 116
    .line 117
    sget-object v11, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_PLAYLIST_TYPE:Ljava/util/regex/Pattern;

    .line 118
    .line 119
    invoke-static {v5, v11, v2}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->parseStringAttr(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;)Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v5

    .line 123
    const-string v11, "VOD"

    .line 124
    .line 125
    invoke-virtual {v11, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 126
    .line 127
    .line 128
    move-result v11

    .line 129
    if-eqz v11, :cond_2

    .line 130
    .line 131
    const/4 v1, 0x1

    .line 132
    goto :goto_1

    .line 133
    :cond_2
    const-string v11, "EVENT"

    .line 134
    .line 135
    invoke-virtual {v11, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 136
    .line 137
    .line 138
    move-result v5

    .line 139
    if-eqz v5, :cond_0

    .line 140
    .line 141
    move/from16 v1, v31

    .line 142
    .line 143
    goto :goto_1

    .line 144
    :cond_3
    const-string v11, "#EXT-X-START"

    .line 145
    .line 146
    invoke-virtual {v5, v11}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 147
    .line 148
    .line 149
    move-result v11

    .line 150
    const-wide v32, 0x412e848000000000L    # 1000000.0

    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    if-eqz v11, :cond_4

    .line 156
    .line 157
    sget-object v7, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_TIME_OFFSET:Ljava/util/regex/Pattern;

    .line 158
    .line 159
    invoke-static {v5, v7}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->parseDoubleAttr(Ljava/lang/String;Ljava/util/regex/Pattern;)D

    .line 160
    .line 161
    .line 162
    move-result-wide v7

    .line 163
    mul-double v7, v7, v32

    .line 164
    .line 165
    double-to-long v7, v7

    .line 166
    goto :goto_1

    .line 167
    :cond_4
    const-string v11, "#EXT-X-MAP"

    .line 168
    .line 169
    invoke-virtual {v5, v11}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 170
    .line 171
    .line 172
    move-result v11

    .line 173
    move/from16 v56, v1

    .line 174
    .line 175
    const-string v1, "@"

    .line 176
    .line 177
    if-eqz v11, :cond_6

    .line 178
    .line 179
    sget-object v11, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_URI:Ljava/util/regex/Pattern;

    .line 180
    .line 181
    invoke-static {v5, v11, v2}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->parseStringAttr(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;)Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object v11

    .line 185
    move-object/from16 v57, v6

    .line 186
    .line 187
    sget-object v6, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_ATTR_BYTERANGE:Ljava/util/regex/Pattern;

    .line 188
    .line 189
    invoke-static {v5, v6, v2}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->parseOptionalStringAttr(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;)Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object v5

    .line 193
    if-eqz v5, :cond_5

    .line 194
    .line 195
    invoke-virtual {v5, v1}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object v1

    .line 199
    aget-object v5, v1, v54

    .line 200
    .line 201
    invoke-static {v5}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 202
    .line 203
    .line 204
    move-result-wide v42

    .line 205
    array-length v5, v1

    .line 206
    const/4 v6, 0x1

    .line 207
    if-le v5, v6, :cond_5

    .line 208
    .line 209
    aget-object v1, v1, v6

    .line 210
    .line 211
    invoke-static {v1}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 212
    .line 213
    .line 214
    move-result-wide v28

    .line 215
    :cond_5
    move-wide/from16 v30, v28

    .line 216
    .line 217
    move-wide/from16 v32, v42

    .line 218
    .line 219
    new-instance v28, Lcom/google/android/exoplayer2/source/hls/playlist/HlsMediaPlaylist$Segment;

    .line 220
    .line 221
    const/16 v36, 0x3

    .line 222
    .line 223
    move/from16 v39, p1

    .line 224
    .line 225
    move-object/from16 v29, v11

    .line 226
    .line 227
    move-object/from16 v34, v38

    .line 228
    .line 229
    move-object/from16 v37, v46

    .line 230
    .line 231
    move-object/from16 v38, v47

    .line 232
    .line 233
    invoke-direct/range {v28 .. v39}, Lcom/google/android/exoplayer2/source/hls/playlist/HlsMediaPlaylist$Segment;-><init>(Ljava/lang/String;JJLjava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Z)V

    .line 234
    .line 235
    .line 236
    move-object/from16 v6, v35

    .line 237
    .line 238
    move-object/from16 v38, v34

    .line 239
    .line 240
    move-wide/from16 v42, v25

    .line 241
    .line 242
    move-object/from16 v30, v28

    .line 243
    .line 244
    move/from16 v1, v56

    .line 245
    .line 246
    move-object/from16 v6, v57

    .line 247
    .line 248
    move-wide/from16 v28, v19

    .line 249
    .line 250
    goto/16 :goto_1

    .line 251
    .line 252
    :cond_6
    move-object/from16 v57, v6

    .line 253
    .line 254
    move-object/from16 v6, v35

    .line 255
    .line 256
    const-string v11, "#EXT-X-TARGETDURATION"

    .line 257
    .line 258
    invoke-virtual {v5, v11}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 259
    .line 260
    .line 261
    move-result v11

    .line 262
    if-eqz v11, :cond_7

    .line 263
    .line 264
    sget-object v1, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_TARGET_DURATION:Ljava/util/regex/Pattern;

    .line 265
    .line 266
    invoke-static {v5, v1}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->parseIntAttr(Ljava/lang/String;Ljava/util/regex/Pattern;)I

    .line 267
    .line 268
    .line 269
    move-result v1

    .line 270
    move-object v11, v6

    .line 271
    int-to-long v5, v1

    .line 272
    const-wide/32 v16, 0xf4240

    .line 273
    .line 274
    .line 275
    mul-long v16, v16, v5

    .line 276
    .line 277
    :goto_2
    move-object/from16 v35, v11

    .line 278
    .line 279
    :goto_3
    move/from16 v1, v56

    .line 280
    .line 281
    move-object/from16 v6, v57

    .line 282
    .line 283
    goto/16 :goto_1

    .line 284
    .line 285
    :cond_7
    move-object v11, v6

    .line 286
    const-string v6, "#EXT-X-MEDIA-SEQUENCE"

    .line 287
    .line 288
    invoke-virtual {v5, v6}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 289
    .line 290
    .line 291
    move-result v6

    .line 292
    if-eqz v6, :cond_8

    .line 293
    .line 294
    sget-object v1, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_MEDIA_SEQUENCE:Ljava/util/regex/Pattern;

    .line 295
    .line 296
    invoke-static {v5, v1}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->parseLongAttr(Ljava/lang/String;Ljava/util/regex/Pattern;)J

    .line 297
    .line 298
    .line 299
    move-result-wide v49

    .line 300
    move-object/from16 v35, v11

    .line 301
    .line 302
    move-wide/from16 v23, v49

    .line 303
    .line 304
    goto :goto_3

    .line 305
    :cond_8
    const-string v6, "#EXT-X-VERSION"

    .line 306
    .line 307
    invoke-virtual {v5, v6}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 308
    .line 309
    .line 310
    move-result v6

    .line 311
    if-eqz v6, :cond_9

    .line 312
    .line 313
    sget-object v1, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_VERSION:Ljava/util/regex/Pattern;

    .line 314
    .line 315
    invoke-static {v5, v1}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->parseIntAttr(Ljava/lang/String;Ljava/util/regex/Pattern;)I

    .line 316
    .line 317
    .line 318
    move-result v15

    .line 319
    goto :goto_2

    .line 320
    :cond_9
    const-string v6, "#EXT-X-DEFINE"

    .line 321
    .line 322
    invoke-virtual {v5, v6}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 323
    .line 324
    .line 325
    move-result v6

    .line 326
    if-eqz v6, :cond_c

    .line 327
    .line 328
    sget-object v1, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_IMPORT:Ljava/util/regex/Pattern;

    .line 329
    .line 330
    invoke-static {v5, v1, v2}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->parseOptionalStringAttr(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;)Ljava/lang/String;

    .line 331
    .line 332
    .line 333
    move-result-object v1

    .line 334
    if-eqz v1, :cond_a

    .line 335
    .line 336
    iget-object v5, v0, Lcom/google/android/exoplayer2/source/hls/playlist/HlsMasterPlaylist;->variableDefinitions:Ljava/util/Map;

    .line 337
    .line 338
    invoke-interface {v5, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 339
    .line 340
    .line 341
    move-result-object v5

    .line 342
    check-cast v5, Ljava/lang/String;

    .line 343
    .line 344
    if-eqz v5, :cond_b

    .line 345
    .line 346
    invoke-virtual {v2, v1, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 347
    .line 348
    .line 349
    goto :goto_4

    .line 350
    :cond_a
    sget-object v1, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_NAME:Ljava/util/regex/Pattern;

    .line 351
    .line 352
    invoke-static {v5, v1, v2}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->parseStringAttr(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;)Ljava/lang/String;

    .line 353
    .line 354
    .line 355
    move-result-object v1

    .line 356
    sget-object v6, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_VALUE:Ljava/util/regex/Pattern;

    .line 357
    .line 358
    invoke-static {v5, v6, v2}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->parseStringAttr(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;)Ljava/lang/String;

    .line 359
    .line 360
    .line 361
    move-result-object v5

    .line 362
    invoke-virtual {v2, v1, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 363
    .line 364
    .line 365
    :cond_b
    :goto_4
    move-wide/from16 v58, v7

    .line 366
    .line 367
    move/from16 v34, v40

    .line 368
    .line 369
    move-wide/from16 v35, v44

    .line 370
    .line 371
    move-object/from16 v31, v48

    .line 372
    .line 373
    move-wide/from16 v32, v51

    .line 374
    .line 375
    move/from16 v44, v53

    .line 376
    .line 377
    const/4 v1, 0x0

    .line 378
    const/16 v55, 0x1

    .line 379
    .line 380
    goto/16 :goto_14

    .line 381
    .line 382
    :cond_c
    const-string v6, "#EXTINF"

    .line 383
    .line 384
    invoke-virtual {v5, v6}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 385
    .line 386
    .line 387
    move-result v6

    .line 388
    if-eqz v6, :cond_d

    .line 389
    .line 390
    sget-object v1, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_MEDIA_DURATION:Ljava/util/regex/Pattern;

    .line 391
    .line 392
    invoke-static {v5, v1}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->parseDoubleAttr(Ljava/lang/String;Ljava/util/regex/Pattern;)D

    .line 393
    .line 394
    .line 395
    move-result-wide v34

    .line 396
    mul-double v0, v34, v32

    .line 397
    .line 398
    double-to-long v0, v0

    .line 399
    sget-object v6, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_MEDIA_TITLE:Ljava/util/regex/Pattern;

    .line 400
    .line 401
    invoke-static {v5, v6, v13, v2}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->parseOptionalStringAttr(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String;

    .line 402
    .line 403
    .line 404
    move-result-object v48

    .line 405
    move-wide/from16 v51, v0

    .line 406
    .line 407
    move-object/from16 v35, v11

    .line 408
    .line 409
    move/from16 v1, v56

    .line 410
    .line 411
    move-object/from16 v6, v57

    .line 412
    .line 413
    move-object/from16 v0, p0

    .line 414
    .line 415
    goto/16 :goto_1

    .line 416
    .line 417
    :cond_d
    const-string v0, "#EXT-X-KEY"

    .line 418
    .line 419
    invoke-virtual {v5, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 420
    .line 421
    .line 422
    move-result v0

    .line 423
    if-eqz v0, :cond_14

    .line 424
    .line 425
    sget-object v0, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_METHOD:Ljava/util/regex/Pattern;

    .line 426
    .line 427
    invoke-static {v5, v0, v2}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->parseStringAttr(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;)Ljava/lang/String;

    .line 428
    .line 429
    .line 430
    move-result-object v0

    .line 431
    sget-object v1, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_KEYFORMAT:Ljava/util/regex/Pattern;

    .line 432
    .line 433
    const-string v6, "identity"

    .line 434
    .line 435
    invoke-static {v5, v1, v6, v2}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->parseOptionalStringAttr(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String;

    .line 436
    .line 437
    .line 438
    move-result-object v11

    .line 439
    move-wide/from16 v58, v7

    .line 440
    .line 441
    const-string v7, "NONE"

    .line 442
    .line 443
    invoke-virtual {v7, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 444
    .line 445
    .line 446
    move-result v7

    .line 447
    if-eqz v7, :cond_e

    .line 448
    .line 449
    invoke-virtual {v4}, Ljava/util/TreeMap;->clear()V

    .line 450
    .line 451
    .line 452
    const/16 v35, 0x0

    .line 453
    .line 454
    const/16 v41, 0x0

    .line 455
    .line 456
    goto :goto_7

    .line 457
    :cond_e
    sget-object v7, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_IV:Ljava/util/regex/Pattern;

    .line 458
    .line 459
    invoke-static {v5, v7, v2}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->parseOptionalStringAttr(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;)Ljava/lang/String;

    .line 460
    .line 461
    .line 462
    move-result-object v7

    .line 463
    invoke-virtual {v6, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 464
    .line 465
    .line 466
    move-result v6

    .line 467
    if-nez v6, :cond_12

    .line 468
    .line 469
    const-string v6, "com.apple.streamingkeydelivery"

    .line 470
    .line 471
    invoke-virtual {v6, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 472
    .line 473
    .line 474
    move-result v8

    .line 475
    if-nez v8, :cond_12

    .line 476
    .line 477
    if-nez v11, :cond_f

    .line 478
    .line 479
    goto :goto_6

    .line 480
    :cond_f
    invoke-virtual {v6, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 481
    .line 482
    .line 483
    move-result v1

    .line 484
    if-eqz v1, :cond_11

    .line 485
    .line 486
    if-nez v12, :cond_10

    .line 487
    .line 488
    invoke-static {v0}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->parseEncryptionScheme(Ljava/lang/String;)Ljava/lang/String;

    .line 489
    .line 490
    .line 491
    move-result-object v12

    .line 492
    :cond_10
    invoke-static {v5, v11, v2}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->parseDrmSchemeData(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)Lcom/google/android/exoplayer2/drm/DrmInitData$SchemeData;

    .line 493
    .line 494
    .line 495
    move-result-object v0

    .line 496
    if-eqz v0, :cond_11

    .line 497
    .line 498
    invoke-virtual {v4, v11, v0}, Ljava/util/TreeMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 499
    .line 500
    .line 501
    const/16 v41, 0x0

    .line 502
    .line 503
    :cond_11
    :goto_5
    move-object/from16 v35, v7

    .line 504
    .line 505
    goto :goto_7

    .line 506
    :cond_12
    :goto_6
    const-string v6, "AES-128"

    .line 507
    .line 508
    invoke-virtual {v6, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 509
    .line 510
    .line 511
    move-result v6

    .line 512
    if-eqz v6, :cond_13

    .line 513
    .line 514
    sget-object v0, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_URI:Ljava/util/regex/Pattern;

    .line 515
    .line 516
    invoke-static {v5, v0, v2}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->parseStringAttr(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;)Ljava/lang/String;

    .line 517
    .line 518
    .line 519
    move-result-object v0

    .line 520
    move-object/from16 v38, v0

    .line 521
    .line 522
    goto :goto_5

    .line 523
    :cond_13
    const-string v6, "SAMPLE-AES"

    .line 524
    .line 525
    invoke-virtual {v6, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 526
    .line 527
    .line 528
    move-result v0

    .line 529
    if-eqz v0, :cond_11

    .line 530
    .line 531
    invoke-static {v5, v1, v2}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->parseStringAttr(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;)Ljava/lang/String;

    .line 532
    .line 533
    .line 534
    move-result-object v0

    .line 535
    sget-object v1, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_URI:Ljava/util/regex/Pattern;

    .line 536
    .line 537
    invoke-static {v5, v1, v2}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->parseStringAttr(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;)Ljava/lang/String;

    .line 538
    .line 539
    .line 540
    move-result-object v1

    .line 541
    sget-object v6, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_KEYFORMATVERSIONS:Ljava/util/regex/Pattern;

    .line 542
    .line 543
    invoke-static {v5, v6, v2}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->parseStringAttr(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;)Ljava/lang/String;

    .line 544
    .line 545
    .line 546
    move-result-object v5

    .line 547
    move-object/from16 v46, v0

    .line 548
    .line 549
    move-object/from16 v38, v1

    .line 550
    .line 551
    move-object/from16 v47, v5

    .line 552
    .line 553
    goto :goto_5

    .line 554
    :goto_7
    move-object/from16 v0, p0

    .line 555
    .line 556
    :goto_8
    move/from16 v1, v56

    .line 557
    .line 558
    move-object/from16 v6, v57

    .line 559
    .line 560
    move-wide/from16 v7, v58

    .line 561
    .line 562
    goto/16 :goto_1

    .line 563
    .line 564
    :cond_14
    move-wide/from16 v58, v7

    .line 565
    .line 566
    const-string v0, "#EXT-X-BYTERANGE"

    .line 567
    .line 568
    invoke-virtual {v5, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 569
    .line 570
    .line 571
    move-result v0

    .line 572
    if-eqz v0, :cond_16

    .line 573
    .line 574
    sget-object v0, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_BYTERANGE:Ljava/util/regex/Pattern;

    .line 575
    .line 576
    invoke-static {v5, v0, v2}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->parseStringAttr(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;)Ljava/lang/String;

    .line 577
    .line 578
    .line 579
    move-result-object v0

    .line 580
    invoke-virtual {v0, v1}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 581
    .line 582
    .line 583
    move-result-object v0

    .line 584
    aget-object v1, v0, v54

    .line 585
    .line 586
    invoke-static {v1}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 587
    .line 588
    .line 589
    move-result-wide v42

    .line 590
    array-length v1, v0

    .line 591
    const/4 v6, 0x1

    .line 592
    if-le v1, v6, :cond_15

    .line 593
    .line 594
    aget-object v0, v0, v6

    .line 595
    .line 596
    invoke-static {v0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 597
    .line 598
    .line 599
    move-result-wide v0

    .line 600
    move-wide/from16 v28, v0

    .line 601
    .line 602
    :cond_15
    :goto_9
    move-object/from16 v0, p0

    .line 603
    .line 604
    move-object/from16 v35, v11

    .line 605
    .line 606
    goto :goto_8

    .line 607
    :cond_16
    const/4 v6, 0x1

    .line 608
    const-string v0, "#EXT-X-DISCONTINUITY-SEQUENCE"

    .line 609
    .line 610
    invoke-virtual {v5, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 611
    .line 612
    .line 613
    move-result v0

    .line 614
    const/16 v1, 0x3a

    .line 615
    .line 616
    if-eqz v0, :cond_17

    .line 617
    .line 618
    invoke-virtual {v5, v1}, Ljava/lang/String;->indexOf(I)I

    .line 619
    .line 620
    .line 621
    move-result v0

    .line 622
    add-int/2addr v0, v6

    .line 623
    invoke-virtual {v5, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 624
    .line 625
    .line 626
    move-result-object v0

    .line 627
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 628
    .line 629
    .line 630
    move-result v22

    .line 631
    move-object/from16 v0, p0

    .line 632
    .line 633
    move-object/from16 v35, v11

    .line 634
    .line 635
    move/from16 v1, v56

    .line 636
    .line 637
    move-object/from16 v6, v57

    .line 638
    .line 639
    move-wide/from16 v7, v58

    .line 640
    .line 641
    const/16 v21, 0x1

    .line 642
    .line 643
    goto/16 :goto_1

    .line 644
    .line 645
    :cond_17
    const-string v0, "#EXT-X-DISCONTINUITY"

    .line 646
    .line 647
    invoke-virtual {v5, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 648
    .line 649
    .line 650
    move-result v0

    .line 651
    if-eqz v0, :cond_18

    .line 652
    .line 653
    add-int/lit8 v40, v40, 0x1

    .line 654
    .line 655
    goto :goto_9

    .line 656
    :cond_18
    const-string v0, "#EXT-X-PROGRAM-DATE-TIME"

    .line 657
    .line 658
    invoke-virtual {v5, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 659
    .line 660
    .line 661
    move-result v0

    .line 662
    if-eqz v0, :cond_1b

    .line 663
    .line 664
    cmp-long v0, v9, v19

    .line 665
    .line 666
    if-nez v0, :cond_19

    .line 667
    .line 668
    invoke-virtual {v5, v1}, Ljava/lang/String;->indexOf(I)I

    .line 669
    .line 670
    .line 671
    move-result v0

    .line 672
    const/16 v55, 0x1

    .line 673
    .line 674
    add-int/lit8 v0, v0, 0x1

    .line 675
    .line 676
    invoke-virtual {v5, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 677
    .line 678
    .line 679
    move-result-object v0

    .line 680
    invoke-static {v0}, Lcom/google/android/exoplayer2/util/Util;->parseXsDateTime(Ljava/lang/String;)J

    .line 681
    .line 682
    .line 683
    move-result-wide v0

    .line 684
    invoke-static {v0, v1}, Lcom/google/android/exoplayer2/C;->msToUs(J)J

    .line 685
    .line 686
    .line 687
    move-result-wide v0

    .line 688
    sub-long v9, v0, v44

    .line 689
    .line 690
    goto :goto_9

    .line 691
    :cond_19
    const/16 v55, 0x1

    .line 692
    .line 693
    :cond_1a
    move/from16 v34, v40

    .line 694
    .line 695
    move-wide/from16 v35, v44

    .line 696
    .line 697
    move-object/from16 v31, v48

    .line 698
    .line 699
    move-wide/from16 v32, v51

    .line 700
    .line 701
    move/from16 v44, v53

    .line 702
    .line 703
    const/4 v1, 0x0

    .line 704
    goto/16 :goto_14

    .line 705
    .line 706
    :cond_1b
    const/16 v55, 0x1

    .line 707
    .line 708
    const-string v0, "#EXT-X-GAP"

    .line 709
    .line 710
    invoke-virtual {v5, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 711
    .line 712
    .line 713
    move-result v0

    .line 714
    if-eqz v0, :cond_1c

    .line 715
    .line 716
    move-object/from16 v0, p0

    .line 717
    .line 718
    move-object/from16 v35, v11

    .line 719
    .line 720
    move/from16 v53, v55

    .line 721
    .line 722
    goto/16 :goto_8

    .line 723
    .line 724
    :cond_1c
    const-string v0, "#EXT-X-INDEPENDENT-SEGMENTS"

    .line 725
    .line 726
    invoke-virtual {v5, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 727
    .line 728
    .line 729
    move-result v0

    .line 730
    if-eqz v0, :cond_1d

    .line 731
    .line 732
    move-object/from16 v0, p0

    .line 733
    .line 734
    move-object/from16 v35, v11

    .line 735
    .line 736
    move/from16 v18, v55

    .line 737
    .line 738
    goto/16 :goto_8

    .line 739
    .line 740
    :cond_1d
    const-string v0, "#EXT-X-ENDLIST"

    .line 741
    .line 742
    invoke-virtual {v5, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 743
    .line 744
    .line 745
    move-result v0

    .line 746
    if-eqz v0, :cond_1e

    .line 747
    .line 748
    move-object/from16 v0, p0

    .line 749
    .line 750
    move-object/from16 v35, v11

    .line 751
    .line 752
    move/from16 v14, v55

    .line 753
    .line 754
    goto/16 :goto_8

    .line 755
    .line 756
    :cond_1e
    const-string v0, "#"

    .line 757
    .line 758
    invoke-virtual {v5, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 759
    .line 760
    .line 761
    move-result v0

    .line 762
    if-nez v0, :cond_1a

    .line 763
    .line 764
    if-nez v38, :cond_1f

    .line 765
    .line 766
    const/16 v39, 0x0

    .line 767
    .line 768
    goto :goto_a

    .line 769
    :cond_1f
    if-eqz v11, :cond_20

    .line 770
    .line 771
    move-object/from16 v39, v11

    .line 772
    .line 773
    goto :goto_a

    .line 774
    :cond_20
    invoke-static/range {v49 .. v50}, Ljava/lang/Long;->toHexString(J)Ljava/lang/String;

    .line 775
    .line 776
    .line 777
    move-result-object v35

    .line 778
    move-object/from16 v39, v35

    .line 779
    .line 780
    :goto_a
    const-wide/16 v0, 0x1

    .line 781
    .line 782
    add-long v49, v49, v0

    .line 783
    .line 784
    cmp-long v0, v42, v25

    .line 785
    .line 786
    if-nez v0, :cond_21

    .line 787
    .line 788
    move-wide/from16 v28, v19

    .line 789
    .line 790
    :cond_21
    if-nez v41, :cond_24

    .line 791
    .line 792
    invoke-virtual {v4}, Ljava/util/AbstractMap;->isEmpty()Z

    .line 793
    .line 794
    .line 795
    move-result v1

    .line 796
    if-nez v1, :cond_24

    .line 797
    .line 798
    invoke-virtual {v4}, Ljava/util/TreeMap;->values()Ljava/util/Collection;

    .line 799
    .line 800
    .line 801
    move-result-object v1

    .line 802
    move/from16 v6, v54

    .line 803
    .line 804
    new-array v7, v6, [Lcom/google/android/exoplayer2/drm/DrmInitData$SchemeData;

    .line 805
    .line 806
    invoke-interface {v1, v7}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 807
    .line 808
    .line 809
    move-result-object v1

    .line 810
    check-cast v1, [Lcom/google/android/exoplayer2/drm/DrmInitData$SchemeData;

    .line 811
    .line 812
    new-instance v7, Lcom/google/android/exoplayer2/drm/DrmInitData;

    .line 813
    .line 814
    invoke-direct {v7, v12, v1}, Lcom/google/android/exoplayer2/drm/DrmInitData;-><init>(Ljava/lang/String;[Lcom/google/android/exoplayer2/drm/DrmInitData$SchemeData;)V

    .line 815
    .line 816
    .line 817
    if-nez v27, :cond_23

    .line 818
    .line 819
    array-length v8, v1

    .line 820
    new-array v8, v8, [Lcom/google/android/exoplayer2/drm/DrmInitData$SchemeData;

    .line 821
    .line 822
    move/from16 v60, v0

    .line 823
    .line 824
    :goto_b
    array-length v0, v1

    .line 825
    if-ge v6, v0, :cond_22

    .line 826
    .line 827
    aget-object v0, v1, v6

    .line 828
    .line 829
    move-object/from16 v32, v1

    .line 830
    .line 831
    const/4 v1, 0x0

    .line 832
    invoke-virtual {v0, v1}, Lcom/google/android/exoplayer2/drm/DrmInitData$SchemeData;->copyWithData([B)Lcom/google/android/exoplayer2/drm/DrmInitData$SchemeData;

    .line 833
    .line 834
    .line 835
    move-result-object v0

    .line 836
    aput-object v0, v8, v6

    .line 837
    .line 838
    add-int/lit8 v6, v6, 0x1

    .line 839
    .line 840
    move-object/from16 v1, v32

    .line 841
    .line 842
    goto :goto_b

    .line 843
    :cond_22
    const/4 v1, 0x0

    .line 844
    new-instance v0, Lcom/google/android/exoplayer2/drm/DrmInitData;

    .line 845
    .line 846
    invoke-direct {v0, v12, v8}, Lcom/google/android/exoplayer2/drm/DrmInitData;-><init>(Ljava/lang/String;[Lcom/google/android/exoplayer2/drm/DrmInitData$SchemeData;)V

    .line 847
    .line 848
    .line 849
    move-object/from16 v27, v0

    .line 850
    .line 851
    :goto_c
    move-object/from16 v37, v7

    .line 852
    .line 853
    goto :goto_d

    .line 854
    :cond_23
    move/from16 v60, v0

    .line 855
    .line 856
    const/4 v1, 0x0

    .line 857
    goto :goto_c

    .line 858
    :cond_24
    move/from16 v60, v0

    .line 859
    .line 860
    const/4 v1, 0x0

    .line 861
    move-object/from16 v37, v41

    .line 862
    .line 863
    :goto_d
    if-eqz v46, :cond_27

    .line 864
    .line 865
    const-string v0, ".mp4"

    .line 866
    .line 867
    invoke-virtual {v5, v0}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 868
    .line 869
    .line 870
    move-result v0

    .line 871
    if-nez v0, :cond_26

    .line 872
    .line 873
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 874
    .line 875
    .line 876
    move-result v0

    .line 877
    add-int/lit8 v0, v0, -0x4

    .line 878
    .line 879
    const-string v6, ".m4"

    .line 880
    .line 881
    invoke-virtual {v5, v6, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;I)Z

    .line 882
    .line 883
    .line 884
    move-result v0

    .line 885
    if-eqz v0, :cond_25

    .line 886
    .line 887
    goto :goto_f

    .line 888
    :cond_25
    :goto_e
    move/from16 v34, v40

    .line 889
    .line 890
    move-wide/from16 v40, v28

    .line 891
    .line 892
    goto :goto_10

    .line 893
    :cond_26
    :goto_f
    const/16 v31, 0x3

    .line 894
    .line 895
    goto :goto_e

    .line 896
    :goto_10
    new-instance v28, Lcom/google/android/exoplayer2/source/hls/playlist/HlsMediaPlaylist$Segment;

    .line 897
    .line 898
    invoke-static {v5, v2}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->replaceVariableReferences(Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String;

    .line 899
    .line 900
    .line 901
    move-result-object v29

    .line 902
    move-wide/from16 v35, v44

    .line 903
    .line 904
    move-wide/from16 v32, v51

    .line 905
    .line 906
    move/from16 v44, v53

    .line 907
    .line 908
    move/from16 v45, v31

    .line 909
    .line 910
    move-object/from16 v31, v48

    .line 911
    .line 912
    move/from16 v48, p1

    .line 913
    .line 914
    invoke-direct/range {v28 .. v48}, Lcom/google/android/exoplayer2/source/hls/playlist/HlsMediaPlaylist$Segment;-><init>(Ljava/lang/String;Lcom/google/android/exoplayer2/source/hls/playlist/HlsMediaPlaylist$Segment;Ljava/lang/String;JIJLcom/google/android/exoplayer2/drm/DrmInitData;Ljava/lang/String;Ljava/lang/String;JJZILjava/lang/String;Ljava/lang/String;Z)V

    .line 915
    .line 916
    .line 917
    :goto_11
    move-object/from16 v0, v28

    .line 918
    .line 919
    goto :goto_12

    .line 920
    :cond_27
    move/from16 v34, v40

    .line 921
    .line 922
    move-wide/from16 v35, v44

    .line 923
    .line 924
    move-object/from16 v31, v48

    .line 925
    .line 926
    move-wide/from16 v32, v51

    .line 927
    .line 928
    move/from16 v44, v53

    .line 929
    .line 930
    move-wide/from16 v40, v28

    .line 931
    .line 932
    new-instance v28, Lcom/google/android/exoplayer2/source/hls/playlist/HlsMediaPlaylist$Segment;

    .line 933
    .line 934
    invoke-static {v5, v2}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->replaceVariableReferences(Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String;

    .line 935
    .line 936
    .line 937
    move-result-object v29

    .line 938
    invoke-direct/range {v28 .. v44}, Lcom/google/android/exoplayer2/source/hls/playlist/HlsMediaPlaylist$Segment;-><init>(Ljava/lang/String;Lcom/google/android/exoplayer2/source/hls/playlist/HlsMediaPlaylist$Segment;Ljava/lang/String;JIJLcom/google/android/exoplayer2/drm/DrmInitData;Ljava/lang/String;Ljava/lang/String;JJZ)V

    .line 939
    .line 940
    .line 941
    goto :goto_11

    .line 942
    :goto_12
    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 943
    .line 944
    .line 945
    add-long v44, v35, v32

    .line 946
    .line 947
    if-eqz v60, :cond_28

    .line 948
    .line 949
    add-long v28, v40, v42

    .line 950
    .line 951
    goto :goto_13

    .line 952
    :cond_28
    move-wide/from16 v28, v40

    .line 953
    .line 954
    :goto_13
    move-object/from16 v0, p0

    .line 955
    .line 956
    move-object/from16 v35, v11

    .line 957
    .line 958
    move-object/from16 v48, v13

    .line 959
    .line 960
    move-wide/from16 v51, v19

    .line 961
    .line 962
    move-wide/from16 v42, v25

    .line 963
    .line 964
    move/from16 v40, v34

    .line 965
    .line 966
    move-object/from16 v41, v37

    .line 967
    .line 968
    move/from16 v1, v56

    .line 969
    .line 970
    move-object/from16 v6, v57

    .line 971
    .line 972
    move-wide/from16 v7, v58

    .line 973
    .line 974
    goto/16 :goto_0

    .line 975
    .line 976
    :goto_14
    move-object/from16 v0, p0

    .line 977
    .line 978
    move-object/from16 v48, v31

    .line 979
    .line 980
    move-wide/from16 v51, v32

    .line 981
    .line 982
    move/from16 v40, v34

    .line 983
    .line 984
    move/from16 v53, v44

    .line 985
    .line 986
    move/from16 v1, v56

    .line 987
    .line 988
    move-object/from16 v6, v57

    .line 989
    .line 990
    move-wide/from16 v7, v58

    .line 991
    .line 992
    move-wide/from16 v44, v35

    .line 993
    .line 994
    move-object/from16 v35, v11

    .line 995
    .line 996
    goto/16 :goto_1

    .line 997
    .line 998
    :cond_29
    move/from16 v56, v1

    .line 999
    .line 1000
    move-object/from16 v57, v6

    .line 1001
    .line 1002
    move-wide/from16 v58, v7

    .line 1003
    .line 1004
    const/16 v55, 0x1

    .line 1005
    .line 1006
    new-instance v0, Lcom/google/android/exoplayer2/source/hls/playlist/HlsMediaPlaylist;

    .line 1007
    .line 1008
    cmp-long v1, v9, v19

    .line 1009
    .line 1010
    if-eqz v1, :cond_2a

    .line 1011
    .line 1012
    move/from16 v20, v55

    .line 1013
    .line 1014
    :goto_15
    move-object/from16 v5, p3

    .line 1015
    .line 1016
    move/from16 v19, v14

    .line 1017
    .line 1018
    move/from16 v11, v21

    .line 1019
    .line 1020
    move/from16 v12, v22

    .line 1021
    .line 1022
    move-wide/from16 v13, v23

    .line 1023
    .line 1024
    move-object/from16 v21, v27

    .line 1025
    .line 1026
    move/from16 v4, v56

    .line 1027
    .line 1028
    move-object/from16 v6, v57

    .line 1029
    .line 1030
    move-wide/from16 v7, v58

    .line 1031
    .line 1032
    move-object/from16 v22, v3

    .line 1033
    .line 1034
    move-object v3, v0

    .line 1035
    goto :goto_16

    .line 1036
    :cond_2a
    const/16 v20, 0x0

    .line 1037
    .line 1038
    goto :goto_15

    .line 1039
    :goto_16
    invoke-direct/range {v3 .. v22}, Lcom/google/android/exoplayer2/source/hls/playlist/HlsMediaPlaylist;-><init>(ILjava/lang/String;Ljava/util/List;JJZIJIJZZZLcom/google/android/exoplayer2/drm/DrmInitData;Ljava/util/List;)V

    .line 1040
    .line 1041
    .line 1042
    return-object v3
.end method

.method private static parseOptionalBooleanAttribute(Ljava/lang/String;Ljava/util/regex/Pattern;Z)Z
    .locals 0

    .line 1
    invoke-virtual {p1, p0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Ljava/util/regex/Matcher;->find()Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    invoke-virtual {p0, p1}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    const-string p1, "YES"

    .line 17
    .line 18
    invoke-virtual {p0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    return p0

    .line 23
    :cond_0
    return p2
.end method

.method private static parseOptionalIntAttr(Ljava/lang/String;Ljava/util/regex/Pattern;I)I
    .locals 0

    .line 1
    invoke-virtual {p1, p0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Ljava/util/regex/Matcher;->find()Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    invoke-virtual {p0, p1}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-static {p0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    return p0

    .line 21
    :cond_0
    return p2
.end method

.method private static parseOptionalStringAttr(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/regex/Pattern;",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/lang/String;"
        }
    .end annotation

    .line 2
    invoke-virtual {p1, p0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object p0

    .line 3
    invoke-virtual {p0}, Ljava/util/regex/Matcher;->find()Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    invoke-virtual {p0, p1}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    move-result-object p2

    .line 4
    :cond_0
    invoke-interface {p3}, Ljava/util/Map;->isEmpty()Z

    move-result p0

    if-nez p0, :cond_2

    if-nez p2, :cond_1

    goto :goto_0

    .line 5
    :cond_1
    invoke-static {p2, p3}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->replaceVariableReferences(Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_2
    :goto_0
    return-object p2
.end method

.method private static parseOptionalStringAttr(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;)Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/regex/Pattern;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/lang/String;"
        }
    .end annotation

    const/4 v0, 0x0

    .line 1
    invoke-static {p0, p1, v0, p2}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->parseOptionalStringAttr(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method private static parseRoleFlags(Ljava/lang/String;Ljava/util/Map;)I
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)I"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_CHARACTERISTICS:Ljava/util/regex/Pattern;

    .line 2
    .line 3
    invoke-static {p0, v0, p1}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->parseOptionalStringAttr(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    const/4 v0, 0x0

    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    return v0

    .line 15
    :cond_0
    const-string p1, ","

    .line 16
    .line 17
    invoke-static {p0, p1}, Lcom/google/android/exoplayer2/util/Util;->split(Ljava/lang/String;Ljava/lang/String;)[Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    const-string p1, "public.accessibility.describes-video"

    .line 22
    .line 23
    invoke-static {p0, p1}, Lcom/google/android/exoplayer2/util/Util;->contains([Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-eqz p1, :cond_1

    .line 28
    .line 29
    const/16 v0, 0x200

    .line 30
    .line 31
    :cond_1
    const-string p1, "public.accessibility.transcribes-spoken-dialog"

    .line 32
    .line 33
    invoke-static {p0, p1}, Lcom/google/android/exoplayer2/util/Util;->contains([Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    if-eqz p1, :cond_2

    .line 38
    .line 39
    or-int/lit16 v0, v0, 0x1000

    .line 40
    .line 41
    :cond_2
    const-string p1, "public.accessibility.describes-music-and-sound"

    .line 42
    .line 43
    invoke-static {p0, p1}, Lcom/google/android/exoplayer2/util/Util;->contains([Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    if-eqz p1, :cond_3

    .line 48
    .line 49
    or-int/lit16 v0, v0, 0x400

    .line 50
    .line 51
    :cond_3
    const-string p1, "public.easy-to-read"

    .line 52
    .line 53
    invoke-static {p0, p1}, Lcom/google/android/exoplayer2/util/Util;->contains([Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result p0

    .line 57
    if-eqz p0, :cond_4

    .line 58
    .line 59
    or-int/lit16 p0, v0, 0x2000

    .line 60
    .line 61
    return p0

    .line 62
    :cond_4
    return v0
.end method

.method private static parseSelectionFlags(Ljava/lang/String;)I
    .locals 3

    .line 1
    sget-object v0, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_DEFAULT:Ljava/util/regex/Pattern;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {p0, v0, v1}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->parseOptionalBooleanAttribute(Ljava/lang/String;Ljava/util/regex/Pattern;Z)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    sget-object v2, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_FORCED:Ljava/util/regex/Pattern;

    .line 9
    .line 10
    invoke-static {p0, v2, v1}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->parseOptionalBooleanAttribute(Ljava/lang/String;Ljava/util/regex/Pattern;Z)Z

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    or-int/lit8 v0, v0, 0x2

    .line 17
    .line 18
    :cond_0
    sget-object v2, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_AUTOSELECT:Ljava/util/regex/Pattern;

    .line 19
    .line 20
    invoke-static {p0, v2, v1}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->parseOptionalBooleanAttribute(Ljava/lang/String;Ljava/util/regex/Pattern;Z)Z

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    if-eqz p0, :cond_1

    .line 25
    .line 26
    or-int/lit8 p0, v0, 0x4

    .line 27
    .line 28
    return p0

    .line 29
    :cond_1
    return v0
.end method

.method private static parseStringAttr(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;)Ljava/lang/String;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/regex/Pattern;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/lang/String;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/android/exoplayer2/ParserException;
        }
    .end annotation

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->parseOptionalStringAttr(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    if-eqz p2, :cond_0

    .line 6
    .line 7
    return-object p2

    .line 8
    :cond_0
    new-instance p2, Lcom/google/android/exoplayer2/ParserException;

    .line 9
    .line 10
    new-instance v0, Ljava/lang/StringBuilder;

    .line 11
    .line 12
    const-string v1, "Couldn\'t match "

    .line 13
    .line 14
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1}, Ljava/util/regex/Pattern;->pattern()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    const-string p1, " in "

    .line 25
    .line 26
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    invoke-direct {p2, p0}, Lcom/google/android/exoplayer2/ParserException;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    throw p2
.end method

.method private static replaceVariableReferences(Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/lang/String;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->REGEX_VARIABLE_REFERENCE:Ljava/util/regex/Pattern;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    new-instance v0, Ljava/lang/StringBuffer;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/lang/StringBuffer;-><init>()V

    .line 10
    .line 11
    .line 12
    :cond_0
    :goto_0
    invoke-virtual {p0}, Ljava/util/regex/Matcher;->find()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    const/4 v1, 0x1

    .line 19
    invoke-virtual {p0, v1}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-interface {p1, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-eqz v2, :cond_0

    .line 28
    .line 29
    invoke-interface {p1, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    check-cast v1, Ljava/lang/String;

    .line 34
    .line 35
    invoke-static {v1}, Ljava/util/regex/Matcher;->quoteReplacement(Ljava/lang/String;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-virtual {p0, v0, v1}, Ljava/util/regex/Matcher;->appendReplacement(Ljava/lang/StringBuffer;Ljava/lang/String;)Ljava/util/regex/Matcher;

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_1
    invoke-virtual {p0, v0}, Ljava/util/regex/Matcher;->appendTail(Ljava/lang/StringBuffer;)Ljava/lang/StringBuffer;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    return-object p0
.end method

.method private static skipIgnorableWhitespace(Ljava/io/BufferedReader;ZI)I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    :goto_0
    const/4 v0, -0x1

    .line 2
    if-eq p2, v0, :cond_1

    .line 3
    .line 4
    invoke-static {p2}, Ljava/lang/Character;->isWhitespace(I)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    if-nez p1, :cond_0

    .line 11
    .line 12
    invoke-static {p2}, Lcom/google/android/exoplayer2/util/Util;->isLinebreak(I)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_1

    .line 17
    .line 18
    :cond_0
    invoke-virtual {p0}, Ljava/io/BufferedReader;->read()I

    .line 19
    .line 20
    .line 21
    move-result p2

    .line 22
    goto :goto_0

    .line 23
    :cond_1
    return p2
.end method

.method private static updateVariantToDolbyAtmosFormat(Lcom/google/android/exoplayer2/source/hls/playlist/HlsMasterPlaylist$Variant;Ljava/util/ArrayList;Ljava/lang/String;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/android/exoplayer2/source/hls/playlist/HlsMasterPlaylist$Variant;",
            "Ljava/util/ArrayList<",
            "Lcom/google/android/exoplayer2/source/hls/playlist/HlsMasterPlaylist$Variant;",
            ">;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/google/android/exoplayer2/source/hls/playlist/HlsMasterPlaylist$Variant;->format:Lcom/google/android/exoplayer2/Format;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/google/android/exoplayer2/Format;->codecs:Ljava/lang/String;

    .line 4
    .line 5
    const-string v0, "ec+3"

    .line 6
    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    const-string v1, "ec-3"

    .line 10
    .line 11
    invoke-virtual {p0, v1, v0}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    const/4 p0, 0x0

    .line 16
    :goto_0
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-ge p0, v1, :cond_2

    .line 21
    .line 22
    invoke-virtual {p1, p0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    check-cast v1, Lcom/google/android/exoplayer2/source/hls/playlist/HlsMasterPlaylist$Variant;

    .line 27
    .line 28
    iget-object v2, v1, Lcom/google/android/exoplayer2/source/hls/playlist/HlsMasterPlaylist$Variant;->audioGroupId:Ljava/lang/String;

    .line 29
    .line 30
    if-eqz v2, :cond_1

    .line 31
    .line 32
    invoke-virtual {v2, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    if-eqz v2, :cond_1

    .line 37
    .line 38
    iget-object p2, v1, Lcom/google/android/exoplayer2/source/hls/playlist/HlsMasterPlaylist$Variant;->format:Lcom/google/android/exoplayer2/Format;

    .line 39
    .line 40
    const-string v2, "audio/eac3-joc"

    .line 41
    .line 42
    invoke-virtual {p2, v2, v0}, Lcom/google/android/exoplayer2/Format;->copyWithMimeTypeAndCodec(Ljava/lang/String;Ljava/lang/String;)Lcom/google/android/exoplayer2/Format;

    .line 43
    .line 44
    .line 45
    move-result-object p2

    .line 46
    invoke-virtual {v1, p2}, Lcom/google/android/exoplayer2/source/hls/playlist/HlsMasterPlaylist$Variant;->copyWithFormat(Lcom/google/android/exoplayer2/Format;)Lcom/google/android/exoplayer2/source/hls/playlist/HlsMasterPlaylist$Variant;

    .line 47
    .line 48
    .line 49
    move-result-object p2

    .line 50
    invoke-virtual {p1, p0, p2}, Ljava/util/ArrayList;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    return-void

    .line 54
    :cond_1
    add-int/lit8 p0, p0, 0x1

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_2
    return-void
.end method


# virtual methods
.method public parse(Landroid/net/Uri;Ljava/io/InputStream;)Lcom/google/android/exoplayer2/source/hls/playlist/HlsPlaylist;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 2
    const-string v0, "Input does not start with the #EXTM3U header."

    new-instance v1, Ljava/io/BufferedReader;

    new-instance v2, Ljava/io/InputStreamReader;

    invoke-direct {v2, p2}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;)V

    invoke-direct {v1, v2}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V

    .line 3
    new-instance p2, Ljava/util/ArrayDeque;

    invoke-direct {p2}, Ljava/util/ArrayDeque;-><init>()V

    const/16 v2, 0xc8

    .line 4
    :try_start_0
    invoke-virtual {v1, v2}, Ljava/io/BufferedReader;->mark(I)V

    .line 5
    invoke-static {v1}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->checkPlaylistHeader(Ljava/io/BufferedReader;)Z

    move-result v2

    if-eqz v2, :cond_5

    .line 6
    :goto_0
    invoke-virtual {v1}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_4

    .line 7
    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v0

    .line 8
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_0

    goto :goto_0

    .line 9
    :cond_0
    const-string v2, "#EXT-X-STREAM-INF"

    invoke-virtual {v0, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_1

    .line 10
    invoke-virtual {p2, v0}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    .line 11
    new-instance v0, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser$LineIterator;

    invoke-direct {v0, p2, v1}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser$LineIterator;-><init>(Ljava/util/Queue;Ljava/io/BufferedReader;)V

    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object p1

    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->dedicateDownloadedPlaylist:Ljava/lang/String;

    invoke-static {v0, p1, p0}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->parseMasterPlaylist(Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser$LineIterator;Ljava/lang/String;Ljava/lang/String;)Lcom/google/android/exoplayer2/source/hls/playlist/HlsMasterPlaylist;

    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    invoke-static {v1}, Lcom/google/android/exoplayer2/util/Util;->closeQuietly(Ljava/io/Closeable;)V

    return-object p0

    :catchall_0
    move-exception p0

    goto/16 :goto_2

    .line 13
    :cond_1
    :try_start_1
    const-string v2, "#EXT-X-TARGETDURATION"

    invoke-virtual {v0, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v2

    if-nez v2, :cond_3

    const-string v2, "#EXT-X-MEDIA-SEQUENCE"

    .line 14
    invoke-virtual {v0, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v2

    if-nez v2, :cond_3

    const-string v2, "#EXTINF"

    .line 15
    invoke-virtual {v0, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v2

    if-nez v2, :cond_3

    const-string v2, "#EXT-X-KEY"

    .line 16
    invoke-virtual {v0, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v2

    if-nez v2, :cond_3

    const-string v2, "#EXT-X-BYTERANGE"

    .line 17
    invoke-virtual {v0, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v2

    if-nez v2, :cond_3

    const-string v2, "#EXT-X-DISCONTINUITY"

    .line 18
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_3

    const-string v2, "#EXT-X-DISCONTINUITY-SEQUENCE"

    .line 19
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_3

    const-string v2, "#EXT-X-ENDLIST"

    .line 20
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    goto :goto_1

    .line 21
    :cond_2
    invoke-virtual {p2, v0}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 22
    :cond_3
    :goto_1
    invoke-virtual {p2, v0}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    .line 23
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->masterPlaylist:Lcom/google/android/exoplayer2/source/hls/playlist/HlsMasterPlaylist;

    iget-boolean p0, p0, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->persistentEncryptionKey:Z

    new-instance v2, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser$LineIterator;

    invoke-direct {v2, p2, v1}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser$LineIterator;-><init>(Ljava/util/Queue;Ljava/io/BufferedReader;)V

    .line 24
    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object p1

    .line 25
    invoke-static {v0, p0, v2, p1}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->parseMediaPlaylist(Lcom/google/android/exoplayer2/source/hls/playlist/HlsMasterPlaylist;ZLcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser$LineIterator;Ljava/lang/String;)Lcom/google/android/exoplayer2/source/hls/playlist/HlsMediaPlaylist;

    move-result-object p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 26
    invoke-static {v1}, Lcom/google/android/exoplayer2/util/Util;->closeQuietly(Ljava/io/Closeable;)V

    return-object p0

    :cond_4
    invoke-static {v1}, Lcom/google/android/exoplayer2/util/Util;->closeQuietly(Ljava/io/Closeable;)V

    .line 27
    new-instance p0, Lcom/google/android/exoplayer2/ParserException;

    const-string p1, "Failed to parse the playlist, could not identify any tags."

    invoke-direct {p0, p1}, Lcom/google/android/exoplayer2/ParserException;-><init>(Ljava/lang/String;)V

    throw p0

    .line 28
    :cond_5
    :try_start_2
    invoke-virtual {v1}, Ljava/io/BufferedReader;->reset()V

    const/16 p0, 0x64

    .line 29
    new-array p2, p0, [C

    const/4 v2, 0x0

    .line 30
    invoke-virtual {v1, p2, v2, p0}, Ljava/io/BufferedReader;->read([CII)I

    .line 31
    new-instance p0, Lcom/google/android/exoplayer2/source/UnrecognizedInputFormatException;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 32
    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, " "

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    new-instance v0, Ljava/lang/String;

    invoke-direct {v0, p2}, Ljava/lang/String;-><init>([C)V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p0, p2, p1}, Lcom/google/android/exoplayer2/source/UnrecognizedInputFormatException;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    throw p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 33
    :goto_2
    invoke-static {v1}, Lcom/google/android/exoplayer2/util/Util;->closeQuietly(Ljava/io/Closeable;)V

    .line 34
    throw p0
.end method

.method public bridge synthetic parse(Landroid/net/Uri;Ljava/io/InputStream;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->parse(Landroid/net/Uri;Ljava/io/InputStream;)Lcom/google/android/exoplayer2/source/hls/playlist/HlsPlaylist;

    move-result-object p0

    return-object p0
.end method

.method public setDedicateDownloadedPlaylist(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->dedicateDownloadedPlaylist:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
