.class public final Lcom/apple/android/music/playback/player/mediasource/PurchaseAssetUtils;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0002\u0008\u0002\n\u0002\u0010\u0012\n\u0002\u0008\u0003\n\u0002\u0010$\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0011\u0008\u00c6\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u001f\u0010\u0008\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u001d\u0010\r\u001a\u0008\u0012\u0004\u0012\u00020\u000c0\u000b2\u0006\u0010\n\u001a\u00020\u0007H\u0002\u00a2\u0006\u0004\u0008\r\u0010\u000eJ)\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u000f2\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J%\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00162\u0008\u0010\u0015\u001a\u0004\u0018\u00010\u0004H\u0002\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J7\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u001a2\u000c\u0010\u001d\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002\u00a2\u0006\u0004\u0008!\u0010\"J\u001d\u0010#\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004\u00a2\u0006\u0004\u0008#\u0010$J=\u0010%\u001a\u0004\u0018\u00010 2\u0006\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u000c\u0010\u001d\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u001c2\u0006\u0010\u001f\u001a\u00020\u001e\u00a2\u0006\u0004\u0008%\u0010&J\u0015\u0010(\u001a\u00020\u00042\u0006\u0010\'\u001a\u00020\u0004\u00a2\u0006\u0004\u0008(\u0010)R\u0014\u0010*\u001a\u00020\u00048\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008*\u0010+R\u0014\u0010,\u001a\u00020\u00048\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008,\u0010+R\u0014\u0010-\u001a\u00020\u00048\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008-\u0010+R\u0014\u0010.\u001a\u00020\u00048\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008.\u0010+R\u0014\u0010/\u001a\u00020\u00048\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008/\u0010+R\u0014\u00100\u001a\u00020\u00048\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u00080\u0010+\u00a8\u00061"
    }
    d2 = {
        "Lcom/apple/android/music/playback/player/mediasource/PurchaseAssetUtils;",
        "",
        "<init>",
        "()V",
        "",
        "bagKey",
        "requestParameters",
        "Ltb/c;",
        "createRequestOperation",
        "(Ljava/lang/String;Ljava/lang/String;)Ltb/c;",
        "operation",
        "Ltb/f;",
        "Lcom/apple/android/music/storeapi/modelprivate/Response;",
        "run",
        "(Ltb/c;)Ltb/f;",
        "",
        "accountId",
        "params",
        "",
        "createRequestBody",
        "(JLjava/lang/String;Ljava/lang/String;)[B",
        "queryString",
        "",
        "parseQueryParams",
        "(Ljava/lang/String;)Ljava/util/Map;",
        "playbackId",
        "Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;",
        "purchaseResponse",
        "",
        "preferredFlavors",
        "",
        "endpointType",
        "Lcom/apple/android/music/playback/model/MediaAssetInfo;",
        "assetInfoForFlavor",
        "(JLcom/apple/android/music/playback/player/mediasource/PurchaseResponse;[Ljava/lang/String;I)Lcom/apple/android/music/playback/model/MediaAssetInfo;",
        "requestDownloadableAsset",
        "(Ljava/lang/String;Ljava/lang/String;)Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;",
        "requestPlaybackAsset",
        "(JLjava/lang/String;Ljava/lang/String;[Ljava/lang/String;I)Lcom/apple/android/music/playback/model/MediaAssetInfo;",
        "assetFlavor",
        "flavor",
        "(Ljava/lang/String;)Ljava/lang/String;",
        "TAG",
        "Ljava/lang/String;",
        "GUID",
        "KB_SYNC",
        "SB_SYNC",
        "SUBDOWNLOAD_KEY",
        "PLAYBACK_PARAMS",
        "SV_MediaPlayback_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field private static final GUID:Ljava/lang/String; = "guid"

.field public static final INSTANCE:Lcom/apple/android/music/playback/player/mediasource/PurchaseAssetUtils;

.field private static final KB_SYNC:Ljava/lang/String; = "kbsync"

.field private static final PLAYBACK_PARAMS:Ljava/lang/String; = "lightweight=1&playback=1"

.field private static final SB_SYNC:Ljava/lang/String; = "sbsync"

.field private static final SUBDOWNLOAD_KEY:Ljava/lang/String; = "subDownload"

.field private static final TAG:Ljava/lang/String; = "PurchaseAssetUtils"


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/player/mediasource/PurchaseAssetUtils;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/playback/player/mediasource/PurchaseAssetUtils;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/playback/player/mediasource/PurchaseAssetUtils;->INSTANCE:Lcom/apple/android/music/playback/player/mediasource/PurchaseAssetUtils;

    .line 7
    .line 8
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

.method public static synthetic a(Ljava/util/Map$Entry;)Z
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/playback/player/mediasource/PurchaseAssetUtils;->createRequestBody$lambda$0(Ljava/util/Map$Entry;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private final assetInfoForFlavor(JLcom/apple/android/music/playback/player/mediasource/PurchaseResponse;[Ljava/lang/String;I)Lcom/apple/android/music/playback/model/MediaAssetInfo;
    .locals 14

    .line 1
    move-object/from16 v0, p4

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    invoke-static {v0, v1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-static {v0}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    move-object/from16 v1, p3

    .line 13
    .line 14
    invoke-virtual {v1, v0}, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;->assetForFlavor(Ljava/util/List;)Lcom/apple/android/music/playback/player/mediasource/PurchaseAsset;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    if-eqz v0, :cond_6

    .line 19
    .line 20
    invoke-virtual {v0}, Lcom/apple/android/music/playback/player/mediasource/PurchaseAsset;->flavor()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0}, Lcom/apple/android/music/playback/player/mediasource/PurchaseAsset;->flavor()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    const-string v2, "HLS"

    .line 28
    .line 29
    const/4 v3, 0x1

    .line 30
    invoke-static {v1, v2, v3}, LGj/w;->y(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-eqz v1, :cond_0

    .line 35
    .line 36
    new-instance v4, Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 37
    .line 38
    invoke-virtual {v0}, Lcom/apple/android/music/playback/player/mediasource/PurchaseAsset;->itemId()J

    .line 39
    .line 40
    .line 41
    move-result-wide v7

    .line 42
    invoke-virtual {v0}, Lcom/apple/android/music/playback/player/mediasource/PurchaseAsset;->flavor()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v9

    .line 46
    const/4 v11, 0x7

    .line 47
    sget-object v12, Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;->HLS_SUBPLAYBACK_DISPATCH:Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;

    .line 48
    .line 49
    move-wide v5, p1

    .line 50
    move/from16 v10, p5

    .line 51
    .line 52
    invoke-direct/range {v4 .. v12}, Lcom/apple/android/music/playback/model/MediaAssetInfo;-><init>(JJLjava/lang/String;IILcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0}, Lcom/apple/android/music/playback/player/mediasource/PurchaseAsset;->hlsKeyCertUrl()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    invoke-virtual {v4, p0}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->setKeyCertUrl(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0}, Lcom/apple/android/music/playback/player/mediasource/PurchaseAsset;->hlsKeyServerUrl()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    invoke-virtual {v4, p0}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->setKeyServerUrl(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v0}, Lcom/apple/android/music/playback/player/mediasource/PurchaseAsset;->url()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    invoke-virtual {v4, p0}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->setDownloadUrl(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v0}, Lcom/apple/android/music/playback/player/mediasource/PurchaseAsset;->hlsKeyServerProtocolType()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    invoke-virtual {v4, p0}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->setKeyServerProtocolType(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    return-object v4

    .line 84
    :cond_0
    invoke-virtual {v0}, Lcom/apple/android/music/playback/player/mediasource/PurchaseAsset;->sinfIdentifiers()[Ljava/lang/Long;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    array-length v2, v1

    .line 89
    const/4 v4, 0x0

    .line 90
    if-nez v2, :cond_1

    .line 91
    .line 92
    goto :goto_0

    .line 93
    :cond_1
    move v3, v4

    .line 94
    :goto_0
    if-nez v3, :cond_5

    .line 95
    .line 96
    new-instance v5, Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 97
    .line 98
    invoke-virtual {v0}, Lcom/apple/android/music/playback/player/mediasource/PurchaseAsset;->flavor()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v2

    .line 102
    invoke-virtual {p0, v2}, Lcom/apple/android/music/playback/player/mediasource/PurchaseAssetUtils;->flavor(Ljava/lang/String;)Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v10

    .line 106
    const/4 v12, 0x1

    .line 107
    sget-object v13, Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;->PROGRESSIVE_DOWNLOAD:Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;

    .line 108
    .line 109
    move-wide v8, p1

    .line 110
    move-wide v6, p1

    .line 111
    move/from16 v11, p5

    .line 112
    .line 113
    invoke-direct/range {v5 .. v13}, Lcom/apple/android/music/playback/model/MediaAssetInfo;-><init>(JJLjava/lang/String;IILcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {v0}, Lcom/apple/android/music/playback/player/mediasource/PurchaseAsset;->url()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object p0

    .line 120
    invoke-virtual {v5, p0}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->setDownloadUrl(Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    invoke-virtual {v0}, Lcom/apple/android/music/playback/player/mediasource/PurchaseAsset;->downloadKey()Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object p0

    .line 127
    invoke-virtual {v5, p0}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->setDownloadKey(Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {v0}, Lcom/apple/android/music/playback/player/mediasource/PurchaseAsset;->fileSize()J

    .line 131
    .line 132
    .line 133
    move-result-wide v2

    .line 134
    invoke-virtual {v5, v2, v3}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->setFileSize(J)V

    .line 135
    .line 136
    .line 137
    array-length p0, v1

    .line 138
    move v2, v4

    .line 139
    :goto_1
    if-ge v2, p0, :cond_4

    .line 140
    .line 141
    aget-object v3, v1, v2

    .line 142
    .line 143
    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    .line 144
    .line 145
    .line 146
    move-result-wide v6

    .line 147
    invoke-virtual {v0, v6, v7}, Lcom/apple/android/music/playback/player/mediasource/PurchaseAsset;->dpInfoById(J)[B

    .line 148
    .line 149
    .line 150
    move-result-object v3

    .line 151
    invoke-virtual {v0, v6, v7}, Lcom/apple/android/music/playback/player/mediasource/PurchaseAsset;->sinfById(J)[B

    .line 152
    .line 153
    .line 154
    move-result-object v8

    .line 155
    if-eqz v3, :cond_2

    .line 156
    .line 157
    array-length v9, v3

    .line 158
    if-lez v9, :cond_2

    .line 159
    .line 160
    long-to-int v6, v6

    .line 161
    invoke-virtual {v5, v6, v3}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->addDpInfo(I[B)V

    .line 162
    .line 163
    .line 164
    const/4 v3, 0x2

    .line 165
    invoke-virtual {v5, v3}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->setProtectionType(I)V

    .line 166
    .line 167
    .line 168
    goto :goto_2

    .line 169
    :cond_2
    if-eqz v8, :cond_3

    .line 170
    .line 171
    array-length v3, v8

    .line 172
    if-lez v3, :cond_3

    .line 173
    .line 174
    long-to-int v3, v6

    .line 175
    new-array v6, v4, [B

    .line 176
    .line 177
    invoke-virtual {v5, v3, v8, v6}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->addSinf(I[B[B)V

    .line 178
    .line 179
    .line 180
    const/4 v3, 0x6

    .line 181
    invoke-virtual {v5, v3}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->setProtectionType(I)V

    .line 182
    .line 183
    .line 184
    :cond_3
    :goto_2
    add-int/lit8 v2, v2, 0x1

    .line 185
    .line 186
    goto :goto_1

    .line 187
    :cond_4
    return-object v5

    .line 188
    :cond_5
    new-instance v5, Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 189
    .line 190
    invoke-virtual {v0}, Lcom/apple/android/music/playback/player/mediasource/PurchaseAsset;->flavor()Ljava/lang/String;

    .line 191
    .line 192
    .line 193
    move-result-object v1

    .line 194
    invoke-virtual {p0, v1}, Lcom/apple/android/music/playback/player/mediasource/PurchaseAssetUtils;->flavor(Ljava/lang/String;)Ljava/lang/String;

    .line 195
    .line 196
    .line 197
    move-result-object v10

    .line 198
    const/4 v12, 0x1

    .line 199
    sget-object v13, Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;->PROGRESSIVE_DOWNLOAD:Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;

    .line 200
    .line 201
    move-wide v8, p1

    .line 202
    move-wide v6, p1

    .line 203
    move/from16 v11, p5

    .line 204
    .line 205
    invoke-direct/range {v5 .. v13}, Lcom/apple/android/music/playback/model/MediaAssetInfo;-><init>(JJLjava/lang/String;IILcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;)V

    .line 206
    .line 207
    .line 208
    invoke-virtual {v0}, Lcom/apple/android/music/playback/player/mediasource/PurchaseAsset;->url()Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object p0

    .line 212
    invoke-virtual {v5, p0}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->setDownloadUrl(Ljava/lang/String;)V

    .line 213
    .line 214
    .line 215
    invoke-virtual {v0}, Lcom/apple/android/music/playback/player/mediasource/PurchaseAsset;->downloadKey()Ljava/lang/String;

    .line 216
    .line 217
    .line 218
    move-result-object p0

    .line 219
    invoke-virtual {v5, p0}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->setDownloadKey(Ljava/lang/String;)V

    .line 220
    .line 221
    .line 222
    invoke-virtual {v0}, Lcom/apple/android/music/playback/player/mediasource/PurchaseAsset;->fileSize()J

    .line 223
    .line 224
    .line 225
    move-result-wide v0

    .line 226
    invoke-virtual {v5, v0, v1}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->setFileSize(J)V

    .line 227
    .line 228
    .line 229
    return-object v5

    .line 230
    :cond_6
    const/4 p0, 0x0

    .line 231
    return-object p0
.end method

.method public static synthetic b(LCc/a;Ljava/lang/Object;)Z
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/playback/player/mediasource/PurchaseAssetUtils;->createRequestBody$lambda$1(Loi/l;Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private final createRequestBody(JLjava/lang/String;Ljava/lang/String;)[B
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/UnsupportedEncodingException;
        }
    .end annotation

    .line 1
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Llb/b;->h()Llb/b$b;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v0, v0, Llb/b$b;->b:Lcom/apple/android/music/foothill/impl/e;

    .line 10
    .line 11
    sget-object v1, Lcom/apple/android/music/foothill/javanative/ADIInterface;->a:Lcom/apple/android/music/foothill/javanative/ADIInterface$Companion;

    .line 12
    .line 13
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    sget-wide v1, Lcom/apple/android/music/foothill/javanative/ADIInterface;->i:J

    .line 17
    .line 18
    long-to-int v1, v1

    .line 19
    invoke-virtual {v0, v1, p1, p2}, Lcom/apple/android/music/foothill/impl/e;->g(IJ)[B

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    new-instance v1, Ljava/util/HashMap;

    .line 24
    .line 25
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 26
    .line 27
    .line 28
    const-string v2, "subDownload"

    .line 29
    .line 30
    invoke-static {p4, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result p4

    .line 34
    if-eqz p4, :cond_0

    .line 35
    .line 36
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 37
    .line 38
    .line 39
    move-result-object p4

    .line 40
    invoke-virtual {p4}, Llb/b;->h()Llb/b$b;

    .line 41
    .line 42
    .line 43
    move-result-object p4

    .line 44
    iget-object p4, p4, Llb/b$b;->c:Lcom/apple/android/music/foothill/impl/a;

    .line 45
    .line 46
    sget-wide v2, Lcom/apple/android/music/foothill/javanative/ADIInterface;->f:J

    .line 47
    .line 48
    invoke-virtual {p4, v2, v3}, Lcom/apple/android/music/foothill/impl/a;->a(J)LS8/a;

    .line 49
    .line 50
    .line 51
    move-result-object p4

    .line 52
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    invoke-virtual {v2}, Llb/b;->h()Llb/b$b;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    iget-object v2, v2, Llb/b$b;->b:Lcom/apple/android/music/foothill/impl/e;

    .line 61
    .line 62
    sget-wide v3, Lcom/apple/android/music/foothill/javanative/ADIInterface;->b:J

    .line 63
    .line 64
    long-to-int v3, v3

    .line 65
    iget-object p4, p4, LS8/a;->a:[B

    .line 66
    .line 67
    invoke-virtual {v2, p1, p2, p4, v3}, Lcom/apple/android/music/foothill/impl/e;->j(J[BI)[B

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    const/4 p2, 0x2

    .line 72
    invoke-static {p1, p2}, Landroid/util/Base64;->encodeToString([BI)Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    const-string p2, "sbsync"

    .line 77
    .line 78
    invoke-virtual {v1, p2, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    :cond_0
    invoke-static {}, Lla/f0;->z()LP8/a;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    invoke-virtual {p1}, LP8/a;->a()Lcom/apple/android/music/foothill/impl/d;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    invoke-virtual {p1}, Lcom/apple/android/music/foothill/impl/d;->a()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    const-string p2, "guid"

    .line 94
    .line 95
    invoke-virtual {v1, p2, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    const/4 p1, 0x0

    .line 99
    invoke-static {v0, p1}, Landroid/util/Base64;->encode([BI)[B

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    const-string p2, "kbsync"

    .line 104
    .line 105
    invoke-virtual {v1, p2, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    invoke-virtual {v1}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    new-instance p2, LCc/a;

    .line 113
    .line 114
    const/16 p4, 0x8

    .line 115
    .line 116
    invoke-direct {p2, p4}, LCc/a;-><init>(I)V

    .line 117
    .line 118
    .line 119
    new-instance p4, Lcom/apple/android/music/playback/player/mediasource/e;

    .line 120
    .line 121
    invoke-direct {p4, p2}, Lcom/apple/android/music/playback/player/mediasource/e;-><init>(LCc/a;)V

    .line 122
    .line 123
    .line 124
    invoke-interface {p1, p4}, Ljava/util/Collection;->removeIf(Ljava/util/function/Predicate;)Z

    .line 125
    .line 126
    .line 127
    if-eqz p3, :cond_1

    .line 128
    .line 129
    invoke-direct {p0, p3}, Lcom/apple/android/music/playback/player/mediasource/PurchaseAssetUtils;->parseQueryParams(Ljava/lang/String;)Ljava/util/Map;

    .line 130
    .line 131
    .line 132
    move-result-object p0

    .line 133
    invoke-virtual {v1, p0}, Ljava/util/HashMap;->putAll(Ljava/util/Map;)V

    .line 134
    .line 135
    .line 136
    :cond_1
    new-instance p0, Lcom/apple/android/music/storeapi/bplist/a;

    .line 137
    .line 138
    invoke-direct {p0}, Lcom/apple/android/music/storeapi/bplist/a;-><init>()V

    .line 139
    .line 140
    .line 141
    invoke-virtual {p0, v1}, Lcom/apple/android/music/storeapi/bplist/a;->a(Ljava/lang/Object;)V

    .line 142
    .line 143
    .line 144
    invoke-static {p0}, Lcom/apple/android/music/storeapi/bplist/i;->a(Lcom/apple/android/music/storeapi/bplist/a;)Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object p0

    .line 148
    const-string p1, "serialize(...)"

    .line 149
    .line 150
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 151
    .line 152
    .line 153
    const-string p1, "UTF-8"

    .line 154
    .line 155
    invoke-static {p1}, Ljava/nio/charset/Charset;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    .line 156
    .line 157
    .line 158
    move-result-object p1

    .line 159
    const-string p2, "forName(...)"

    .line 160
    .line 161
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 162
    .line 163
    .line 164
    invoke-virtual {p0, p1}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 165
    .line 166
    .line 167
    move-result-object p0

    .line 168
    const-string p1, "getBytes(...)"

    .line 169
    .line 170
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 171
    .line 172
    .line 173
    return-object p0
.end method

.method private static final createRequestBody$lambda$0(Ljava/util/Map$Entry;)Z
    .locals 1

    .line 1
    const-string v0, "entry"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    instance-of v0, p0, Ljava/lang/String;

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    check-cast p0, Ljava/lang/CharSequence;

    .line 15
    .line 16
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    if-nez p0, :cond_0

    .line 21
    .line 22
    const/4 p0, 0x1

    .line 23
    return p0

    .line 24
    :cond_0
    const/4 p0, 0x0

    .line 25
    return p0
.end method

.method private static final createRequestBody$lambda$1(Loi/l;Ljava/lang/Object;)Z
    .locals 0

    .line 1
    invoke-interface {p0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method private final createRequestOperation(Ljava/lang/String;Ljava/lang/String;)Ltb/c;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->activeAccount()Lcom/apple/android/music/storeapi/model/Account;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/Account;->getDsid()J

    .line 16
    .line 17
    .line 18
    move-result-wide v0

    .line 19
    new-instance v2, Ltb/c$a;

    .line 20
    .line 21
    invoke-direct {v2}, Ltb/c$a;-><init>()V

    .line 22
    .line 23
    .line 24
    sget-object v3, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->POST:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 25
    .line 26
    invoke-virtual {v2, v3}, Ltb/c$a;->e(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V

    .line 27
    .line 28
    .line 29
    const-string v3, "keyName"

    .line 30
    .line 31
    invoke-static {p1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    iput-object p1, v2, Ltb/c$a;->a:Ljava/lang/String;

    .line 35
    .line 36
    const-string v3, "Content-Type"

    .line 37
    .line 38
    const-string v4, "application/x-apple-plist"

    .line 39
    .line 40
    invoke-virtual {v2, v3, v4}, Ltb/c$a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    invoke-direct {p0, v0, v1, p2, p1}, Lcom/apple/android/music/playback/player/mediasource/PurchaseAssetUtils;->createRequestBody(JLjava/lang/String;Ljava/lang/String;)[B

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    invoke-virtual {v2, p0}, Ltb/c$a;->b([B)V

    .line 48
    .line 49
    .line 50
    iget-object p0, v2, Ltb/c$a;->j:Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 51
    .line 52
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->streamMode()Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v2}, Ltb/c$a;->a()Ltb/b;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    return-object p0

    .line 60
    :cond_0
    new-instance p0, Ljava/io/IOException;

    .line 61
    .line 62
    const-string p1, "Cannot retrieve active account"

    .line 63
    .line 64
    invoke-direct {p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    throw p0
.end method

.method private final parseQueryParams(Ljava/lang/String;)Ljava/util/Map;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    const-string p0, "UTF-8"

    .line 2
    .line 3
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 4
    .line 5
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 6
    .line 7
    .line 8
    if-eqz p1, :cond_5

    .line 9
    .line 10
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-nez v1, :cond_0

    .line 15
    .line 16
    goto/16 :goto_4

    .line 17
    .line 18
    :cond_0
    const-string v1, "?"

    .line 19
    .line 20
    const/4 v2, 0x0

    .line 21
    invoke-static {p1, v1, v2}, LGj/w;->E(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    const/4 v3, 0x1

    .line 26
    if-eqz v1, :cond_1

    .line 27
    .line 28
    invoke-virtual {p1, v3}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    const-string v1, "substring(...)"

    .line 33
    .line 34
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    :cond_1
    new-instance v1, LGj/n;

    .line 38
    .line 39
    const-string v4, "&"

    .line 40
    .line 41
    invoke-direct {v1, v4}, LGj/n;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v1, v2, p1}, LGj/n;->h(ILjava/lang/CharSequence;)Ljava/util/List;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 49
    .line 50
    .line 51
    move-result v1

    .line 52
    if-nez v1, :cond_3

    .line 53
    .line 54
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    invoke-interface {p1, v1}, Ljava/util/List;->listIterator(I)Ljava/util/ListIterator;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    :goto_0
    invoke-interface {v1}, Ljava/util/ListIterator;->hasPrevious()Z

    .line 63
    .line 64
    .line 65
    move-result v4

    .line 66
    if-eqz v4, :cond_3

    .line 67
    .line 68
    invoke-interface {v1}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v4

    .line 72
    check-cast v4, Ljava/lang/String;

    .line 73
    .line 74
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 75
    .line 76
    .line 77
    move-result v4

    .line 78
    if-nez v4, :cond_2

    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_2
    check-cast p1, Ljava/lang/Iterable;

    .line 82
    .line 83
    invoke-interface {v1}, Ljava/util/ListIterator;->nextIndex()I

    .line 84
    .line 85
    .line 86
    move-result v1

    .line 87
    add-int/2addr v1, v3

    .line 88
    invoke-static {p1, v1}, Lbi/v;->G0(Ljava/lang/Iterable;I)Ljava/util/List;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    goto :goto_1

    .line 93
    :cond_3
    sget-object p1, Lbi/x;->a:Lbi/x;

    .line 94
    .line 95
    :goto_1
    check-cast p1, Ljava/util/Collection;

    .line 96
    .line 97
    new-array v1, v2, [Ljava/lang/String;

    .line 98
    .line 99
    invoke-interface {p1, v1}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    check-cast p1, [Ljava/lang/String;

    .line 104
    .line 105
    array-length v1, p1

    .line 106
    move v4, v2

    .line 107
    :goto_2
    if-ge v4, v1, :cond_5

    .line 108
    .line 109
    aget-object v5, p1, v4

    .line 110
    .line 111
    new-instance v6, LGj/n;

    .line 112
    .line 113
    const-string v7, "="

    .line 114
    .line 115
    invoke-direct {v6, v7}, LGj/n;-><init>(Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    const/4 v7, 0x2

    .line 119
    invoke-virtual {v6, v7, v5}, LGj/n;->h(ILjava/lang/CharSequence;)Ljava/util/List;

    .line 120
    .line 121
    .line 122
    move-result-object v5

    .line 123
    check-cast v5, Ljava/util/Collection;

    .line 124
    .line 125
    new-array v6, v2, [Ljava/lang/String;

    .line 126
    .line 127
    invoke-interface {v5, v6}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    move-result-object v5

    .line 131
    check-cast v5, [Ljava/lang/String;

    .line 132
    .line 133
    array-length v6, v5

    .line 134
    if-ne v6, v7, :cond_4

    .line 135
    .line 136
    :try_start_0
    aget-object v6, v5, v2

    .line 137
    .line 138
    invoke-static {v6, p0}, Ljava/net/URLDecoder;->decode(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v6

    .line 142
    aget-object v5, v5, v3

    .line 143
    .line 144
    invoke-static {v5, p0}, Ljava/net/URLDecoder;->decode(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v5

    .line 148
    invoke-interface {v0, v6, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_0 .. :try_end_0} :catch_0

    .line 149
    .line 150
    .line 151
    goto :goto_3

    .line 152
    :catch_0
    move-exception v5

    .line 153
    invoke-virtual {v5}, Ljava/lang/Throwable;->printStackTrace()V

    .line 154
    .line 155
    .line 156
    :cond_4
    :goto_3
    add-int/lit8 v4, v4, 0x1

    .line 157
    .line 158
    goto :goto_2

    .line 159
    :cond_5
    :goto_4
    return-object v0
.end method

.method private final run(Ltb/c;)Ltb/f;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ltb/c;",
            ")",
            "Ltb/f<",
            "Lcom/apple/android/music/storeapi/modelprivate/Response;",
            ">;"
        }
    .end annotation

    .line 1
    :try_start_0
    sget-object p0, LNj/Y;->b:LNj/T0;

    .line 2
    .line 3
    new-instance v0, Lcom/apple/android/music/playback/player/mediasource/PurchaseAssetUtils$run$1;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-direct {v0, p1, v1}, Lcom/apple/android/music/playback/player/mediasource/PurchaseAssetUtils$run$1;-><init>(Ltb/c;Lkotlin/coroutines/Continuation;)V

    .line 7
    .line 8
    .line 9
    invoke-static {p0, v0}, LNj/g;->d(Lei/e;Loi/p;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    check-cast p0, Ltb/f;

    .line 14
    .line 15
    invoke-static {p0}, LH1/n;->i(Ltb/f;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ltb/g; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 16
    .line 17
    .line 18
    return-object p0

    .line 19
    :catch_0
    move-exception p0

    .line 20
    goto :goto_0

    .line 21
    :catch_1
    move-exception p0

    .line 22
    goto :goto_1

    .line 23
    :catch_2
    move-exception p0

    .line 24
    goto :goto_2

    .line 25
    :goto_0
    new-instance p1, Ljava/lang/RuntimeException;

    .line 26
    .line 27
    const-string v0, "Failed to execute purchase request"

    .line 28
    .line 29
    invoke-direct {p1, v0, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 30
    .line 31
    .line 32
    throw p1

    .line 33
    :goto_1
    throw p0

    .line 34
    :goto_2
    throw p0
.end method


# virtual methods
.method public final flavor(Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "assetFlavor"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lcom/apple/android/music/playback/util/PlaybackUtil;->isValidAssetFlavor(Ljava/lang/String;)Z

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    if-eqz p0, :cond_0

    .line 11
    .line 12
    return-object p1

    .line 13
    :cond_0
    const-string p0, "HQ"

    .line 14
    .line 15
    return-object p0
.end method

.method public final requestDownloadableAsset(Ljava/lang/String;Ljava/lang/String;)Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;
    .locals 4

    .line 1
    const-string v0, "bagKey"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "requestParameters"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-wide/16 v0, 0x0

    .line 12
    .line 13
    :try_start_0
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/playback/player/mediasource/PurchaseAssetUtils;->createRequestOperation(Ljava/lang/String;Ljava/lang/String;)Ltb/c;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/player/mediasource/PurchaseAssetUtils;->run(Ltb/c;)Ltb/f;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    iget-object p0, p0, Ltb/f;->b:Lcom/apple/android/music/storeapi/modelprivate/Response;

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/modelprivate/Response;->bodyAsMap()Ljava/util/Map;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    const/4 p1, 0x0

    .line 28
    if-eqz p0, :cond_0

    .line 29
    .line 30
    const-string p2, "subKeyBag"

    .line 31
    .line 32
    invoke-interface {p0, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    goto :goto_0

    .line 37
    :catch_0
    move-exception p0

    .line 38
    goto :goto_2

    .line 39
    :catch_1
    move-exception p0

    .line 40
    goto :goto_3

    .line 41
    :cond_0
    move-object p2, p1

    .line 42
    :goto_0
    instance-of v2, p2, [B

    .line 43
    .line 44
    if-eqz v2, :cond_1

    .line 45
    .line 46
    move-object p1, p2

    .line 47
    check-cast p1, [B

    .line 48
    .line 49
    :cond_1
    if-nez p1, :cond_2

    .line 50
    .line 51
    const/4 p1, 0x0

    .line 52
    new-array p1, p1, [B

    .line 53
    .line 54
    :cond_2
    array-length p2, p1

    .line 55
    if-nez p2, :cond_3

    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_3
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 59
    .line 60
    .line 61
    move-result-object p2

    .line 62
    invoke-virtual {p2}, Llb/b;->h()Llb/b$b;

    .line 63
    .line 64
    .line 65
    move-result-object p2

    .line 66
    iget-object p2, p2, Llb/b$b;->b:Lcom/apple/android/music/foothill/impl/e;

    .line 67
    .line 68
    invoke-virtual {p2, p1}, Lcom/apple/android/music/foothill/impl/e;->e([B)Ljava/util/List;

    .line 69
    .line 70
    .line 71
    :goto_1
    sget-object p1, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;->Companion:Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$Companion;

    .line 72
    .line 73
    invoke-virtual {p1, p0}, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$Companion;->fromProtocolDictionary(Ljava/util/Map;)Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;

    .line 74
    .line 75
    .line 76
    move-result-object p0
    :try_end_0
    .catch Ltb/g; {:try_start_0 .. :try_end_0} :catch_2
    .catch Lrb/a; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 77
    return-object p0

    .line 78
    :goto_2
    sget-object p1, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;->Companion:Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$Companion;

    .line 79
    .line 80
    new-instance p2, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;

    .line 81
    .line 82
    sget-object v2, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$ErrorCode;->PLATFORM:Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$ErrorCode;

    .line 83
    .line 84
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object p0

    .line 88
    if-nez p0, :cond_4

    .line 89
    .line 90
    const-string p0, "I/O error"

    .line 91
    .line 92
    :cond_4
    invoke-direct {p2, v2, p0, v0, v1}, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;-><init>(Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$ErrorCode;Ljava/lang/String;J)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {p1, p2}, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$Companion;->fromError(Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;)Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;

    .line 96
    .line 97
    .line 98
    move-result-object p0

    .line 99
    return-object p0

    .line 100
    :goto_3
    sget-object p1, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;->Companion:Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$Companion;

    .line 101
    .line 102
    new-instance p2, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;

    .line 103
    .line 104
    sget-object v2, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$ErrorCode;->PLATFORM:Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$ErrorCode;

    .line 105
    .line 106
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object p0

    .line 110
    if-nez p0, :cond_5

    .line 111
    .line 112
    const-string p0, "Network unavailable"

    .line 113
    .line 114
    :cond_5
    invoke-direct {p2, v2, p0, v0, v1}, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;-><init>(Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$ErrorCode;Ljava/lang/String;J)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {p1, p2}, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$Companion;->fromError(Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;)Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;

    .line 118
    .line 119
    .line 120
    move-result-object p0

    .line 121
    return-object p0

    .line 122
    :catch_2
    move-exception p0

    .line 123
    sget-object p1, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;->Companion:Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$Companion;

    .line 124
    .line 125
    new-instance p2, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;

    .line 126
    .line 127
    sget-object v0, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$ErrorCode;->PLATFORM:Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$ErrorCode;

    .line 128
    .line 129
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v1

    .line 133
    iget p0, p0, Ltb/g;->a:I

    .line 134
    .line 135
    int-to-long v2, p0

    .line 136
    invoke-direct {p2, v0, v1, v2, v3}, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;-><init>(Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$ErrorCode;Ljava/lang/String;J)V

    .line 137
    .line 138
    .line 139
    invoke-virtual {p1, p2}, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$Companion;->fromError(Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;)Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;

    .line 140
    .line 141
    .line 142
    move-result-object p0

    .line 143
    return-object p0
.end method

.method public final requestPlaybackAsset(JLjava/lang/String;Ljava/lang/String;[Ljava/lang/String;I)Lcom/apple/android/music/playback/model/MediaAssetInfo;
    .locals 6

    .line 1
    const-string v0, "bagKey"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "requestParameters"

    .line 7
    .line 8
    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "preferredFlavors"

    .line 12
    .line 13
    invoke-static {p5, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-interface {p4}, Ljava/lang/CharSequence;->length()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-lez v0, :cond_0

    .line 21
    .line 22
    const-string v0, "&lightweight=1&playback=1"

    .line 23
    .line 24
    invoke-virtual {p4, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p4

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const-string p4, "lightweight=1&playback=1"

    .line 30
    .line 31
    :goto_0
    invoke-direct {p0, p3, p4}, Lcom/apple/android/music/playback/player/mediasource/PurchaseAssetUtils;->createRequestOperation(Ljava/lang/String;Ljava/lang/String;)Ltb/c;

    .line 32
    .line 33
    .line 34
    move-result-object p3

    .line 35
    invoke-direct {p0, p3}, Lcom/apple/android/music/playback/player/mediasource/PurchaseAssetUtils;->run(Ltb/c;)Ltb/f;

    .line 36
    .line 37
    .line 38
    move-result-object p3

    .line 39
    sget-object p4, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;->Companion:Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$Companion;

    .line 40
    .line 41
    iget-object p3, p3, Ltb/f;->b:Lcom/apple/android/music/storeapi/modelprivate/Response;

    .line 42
    .line 43
    invoke-virtual {p3}, Lcom/apple/android/music/storeapi/modelprivate/Response;->bodyAsMap()Ljava/util/Map;

    .line 44
    .line 45
    .line 46
    move-result-object p3

    .line 47
    invoke-virtual {p4, p3}, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$Companion;->fromProtocolDictionary(Ljava/util/Map;)Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    move-object v0, p0

    .line 52
    move-wide v1, p1

    .line 53
    move-object v4, p5

    .line 54
    move v5, p6

    .line 55
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/playback/player/mediasource/PurchaseAssetUtils;->assetInfoForFlavor(JLcom/apple/android/music/playback/player/mediasource/PurchaseResponse;[Ljava/lang/String;I)Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    return-object p0
.end method
