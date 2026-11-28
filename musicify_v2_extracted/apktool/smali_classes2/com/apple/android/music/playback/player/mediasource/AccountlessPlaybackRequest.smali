.class public final Lcom/apple/android/music/playback/player/mediasource/AccountlessPlaybackRequest;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/player/mediasource/AccountlessPlaybackRequest$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0008\u0002\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0006\u0010\u0008\u001a\u00020\tJ\u0008\u0010\n\u001a\u00020\u000bH\u0002J\u001b\u0010\u000c\u001a\u0004\u0018\u00010\r2\u000c\u0010\u000e\u001a\u0008\u0012\u0004\u0012\u00020\u00100\u000f\u00a2\u0006\u0002\u0010\u0011J\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u000c\u0010\u0014\u001a\u0008\u0012\u0004\u0012\u00020\u00100\u0015H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0017"
    }
    d2 = {
        "Lcom/apple/android/music/playback/player/mediasource/AccountlessPlaybackRequest;",
        "",
        "playbackId",
        "",
        "<init>",
        "(J)V",
        "response",
        "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;",
        "run",
        "",
        "createRequestBody",
        "",
        "assetInfoForFlavor",
        "Lcom/apple/android/music/playback/model/MediaAssetInfo;",
        "preferredFlavors",
        "",
        "",
        "([Ljava/lang/String;)Lcom/apple/android/music/playback/model/MediaAssetInfo;",
        "assetForFlavor",
        "Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset;",
        "desiredFlavorTypes",
        "",
        "Companion",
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
.field private static final ACCOUNTLESS_STREAMING:Ljava/lang/String;

.field private static final ACTION:Ljava/lang/String;

.field public static final Companion:Lcom/apple/android/music/playback/player/mediasource/AccountlessPlaybackRequest$Companion;

.field private static final GUID:Ljava/lang/String;

.field private static final SALABLE_ADAMID:Ljava/lang/String;

.field private static final SB_SYNC:Ljava/lang/String;

.field private static final SUBDOWNLOAD_KEY:Ljava/lang/String;

.field private static final TAG:Ljava/lang/String;


# instance fields
.field private final playbackId:J

.field private response:Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/player/mediasource/AccountlessPlaybackRequest$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/playback/player/mediasource/AccountlessPlaybackRequest$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/playback/player/mediasource/AccountlessPlaybackRequest;->Companion:Lcom/apple/android/music/playback/player/mediasource/AccountlessPlaybackRequest$Companion;

    .line 8
    .line 9
    const-string v0, "AccountlessPlayback"

    .line 10
    .line 11
    sput-object v0, Lcom/apple/android/music/playback/player/mediasource/AccountlessPlaybackRequest;->TAG:Ljava/lang/String;

    .line 12
    .line 13
    const-string v0, "sbsync"

    .line 14
    .line 15
    sput-object v0, Lcom/apple/android/music/playback/player/mediasource/AccountlessPlaybackRequest;->SB_SYNC:Ljava/lang/String;

    .line 16
    .line 17
    const-string v0, "guid"

    .line 18
    .line 19
    sput-object v0, Lcom/apple/android/music/playback/player/mediasource/AccountlessPlaybackRequest;->GUID:Ljava/lang/String;

    .line 20
    .line 21
    const-string v0, "salableAdamId"

    .line 22
    .line 23
    sput-object v0, Lcom/apple/android/music/playback/player/mediasource/AccountlessPlaybackRequest;->SALABLE_ADAMID:Ljava/lang/String;

    .line 24
    .line 25
    const-string v0, "action"

    .line 26
    .line 27
    sput-object v0, Lcom/apple/android/music/playback/player/mediasource/AccountlessPlaybackRequest;->ACTION:Ljava/lang/String;

    .line 28
    .line 29
    const-string v0, "accountless-streaming"

    .line 30
    .line 31
    sput-object v0, Lcom/apple/android/music/playback/player/mediasource/AccountlessPlaybackRequest;->ACCOUNTLESS_STREAMING:Ljava/lang/String;

    .line 32
    .line 33
    const-string v0, "subDownload"

    .line 34
    .line 35
    sput-object v0, Lcom/apple/android/music/playback/player/mediasource/AccountlessPlaybackRequest;->SUBDOWNLOAD_KEY:Ljava/lang/String;

    .line 36
    .line 37
    return-void
.end method

.method public constructor <init>(J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p1, p0, Lcom/apple/android/music/playback/player/mediasource/AccountlessPlaybackRequest;->playbackId:J

    .line 5
    .line 6
    return-void
.end method

.method public static synthetic a(LC9/d;Ljava/lang/Object;)Z
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/playback/player/mediasource/AccountlessPlaybackRequest;->createRequestBody$lambda$2(Loi/l;Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private final assetForFlavor(Ljava/util/List;)Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)",
            "Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/AccountlessPlaybackRequest;->response:Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p0, :cond_3

    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->getPlaybackItemList()Ljava/util/List;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    if-eqz p0, :cond_3

    .line 11
    .line 12
    invoke-static {p0}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    check-cast p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;

    .line 17
    .line 18
    if-nez p0, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    :cond_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_2

    .line 30
    .line 31
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    check-cast v1, Ljava/lang/String;

    .line 36
    .line 37
    invoke-virtual {p0, v1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->assetForFlavor(Ljava/lang/String;)Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    if-eqz v1, :cond_1

    .line 42
    .line 43
    return-object v1

    .line 44
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->getAssets()Ljava/util/List;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    if-eqz p0, :cond_3

    .line 49
    .line 50
    invoke-static {p0}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    check-cast p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset;

    .line 55
    .line 56
    return-object p0

    .line 57
    :cond_3
    :goto_0
    return-object v0
.end method

.method public static synthetic b(Ljava/util/Map$Entry;)Z
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/playback/player/mediasource/AccountlessPlaybackRequest;->createRequestBody$lambda$1(Ljava/util/Map$Entry;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private final createRequestBody()[B
    .locals 16
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/UnsupportedEncodingException;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v1}, Llb/b;->h()Llb/b$b;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    iget-object v1, v1, Llb/b$b;->b:Lcom/apple/android/music/foothill/impl/e;

    .line 15
    .line 16
    sget-object v2, Lcom/apple/android/music/foothill/javanative/ADIInterface;->a:Lcom/apple/android/music/foothill/javanative/ADIInterface$Companion;

    .line 17
    .line 18
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    sget-wide v5, Lcom/apple/android/music/foothill/javanative/ADIInterface;->f:J

    .line 22
    .line 23
    sget-wide v2, Lcom/apple/android/music/foothill/javanative/ADIInterface;->e:J

    .line 24
    .line 25
    long-to-int v7, v2

    .line 26
    invoke-virtual {v1}, Lcom/apple/android/music/foothill/impl/e;->h()I

    .line 27
    .line 28
    .line 29
    move-result v4

    .line 30
    new-instance v14, Lorg/bytedeco/javacpp/BytePointer;

    .line 31
    .line 32
    invoke-direct {v14}, Lorg/bytedeco/javacpp/BytePointer;-><init>()V

    .line 33
    .line 34
    .line 35
    new-instance v15, Lorg/bytedeco/javacpp/IntPointer;

    .line 36
    .line 37
    const/4 v1, 0x1

    .line 38
    filled-new-array {v1}, [I

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-direct {v15, v1}, Lorg/bytedeco/javacpp/IntPointer;-><init>([I)V

    .line 43
    .line 44
    .line 45
    sget-object v3, Lcom/apple/android/music/foothill/javanative/FootHillPublic;->Companion:Lcom/apple/android/music/foothill/javanative/FootHillPublic$Companion;

    .line 46
    .line 47
    const/4 v12, 0x0

    .line 48
    const/4 v13, 0x0

    .line 49
    const/4 v8, 0x0

    .line 50
    const/4 v9, 0x0

    .line 51
    const/4 v10, 0x0

    .line 52
    const/4 v11, 0x0

    .line 53
    invoke-virtual/range {v3 .. v15}, Lcom/apple/android/music/foothill/javanative/FootHillPublic$Companion;->FairPlayGenerateSubscriptionLeaseRequest(IJI[BI[BILorg/bytedeco/javacpp/BytePointer;Lorg/bytedeco/javacpp/IntPointer;Lorg/bytedeco/javacpp/BytePointer;Lorg/bytedeco/javacpp/IntPointer;)I

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    invoke-static {v1}, LH1/a;->n(I)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v15}, Lorg/bytedeco/javacpp/IntPointer;->get()I

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    int-to-long v1, v1

    .line 65
    invoke-static {v14, v1, v2}, LPb/e;->f(Lorg/bytedeco/javacpp/BytePointer;J)[B

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    invoke-virtual {v3, v14}, Lcom/apple/android/music/foothill/javanative/FootHillPublic$Companion;->FairPlayDisposeStorage(Lorg/bytedeco/javacpp/Pointer;)I

    .line 70
    .line 71
    .line 72
    sget-object v2, Lcom/apple/android/music/playback/player/mediasource/AccountlessPlaybackRequest;->GUID:Ljava/lang/String;

    .line 73
    .line 74
    invoke-static {}, Lla/f0;->z()LP8/a;

    .line 75
    .line 76
    .line 77
    move-result-object v3

    .line 78
    invoke-virtual {v3}, LP8/a;->a()Lcom/apple/android/music/foothill/impl/d;

    .line 79
    .line 80
    .line 81
    move-result-object v3

    .line 82
    invoke-virtual {v3}, Lcom/apple/android/music/foothill/impl/d;->a()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v3

    .line 86
    invoke-virtual {v0, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    sget-object v2, Lcom/apple/android/music/playback/player/mediasource/AccountlessPlaybackRequest;->SB_SYNC:Ljava/lang/String;

    .line 90
    .line 91
    const/4 v3, 0x0

    .line 92
    invoke-static {v1, v3}, Landroid/util/Base64;->encode([BI)[B

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    sget-object v1, Lcom/apple/android/music/playback/player/mediasource/AccountlessPlaybackRequest;->SALABLE_ADAMID:Ljava/lang/String;

    .line 100
    .line 101
    move-object/from16 v2, p0

    .line 102
    .line 103
    iget-wide v2, v2, Lcom/apple/android/music/playback/player/mediasource/AccountlessPlaybackRequest;->playbackId:J

    .line 104
    .line 105
    invoke-static {v2, v3}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v2

    .line 109
    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    sget-object v1, Lcom/apple/android/music/playback/player/mediasource/AccountlessPlaybackRequest;->ACTION:Ljava/lang/String;

    .line 113
    .line 114
    sget-object v2, Lcom/apple/android/music/playback/player/mediasource/AccountlessPlaybackRequest;->ACCOUNTLESS_STREAMING:Ljava/lang/String;

    .line 115
    .line 116
    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    invoke-virtual {v0}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    .line 120
    .line 121
    .line 122
    move-result-object v1

    .line 123
    new-instance v2, LC9/d;

    .line 124
    .line 125
    const/4 v3, 0x1

    .line 126
    invoke-direct {v2, v3}, LC9/d;-><init>(I)V

    .line 127
    .line 128
    .line 129
    new-instance v3, Lcom/apple/android/music/playback/player/mediasource/a;

    .line 130
    .line 131
    invoke-direct {v3, v2}, Lcom/apple/android/music/playback/player/mediasource/a;-><init>(LC9/d;)V

    .line 132
    .line 133
    .line 134
    invoke-interface {v1, v3}, Ljava/util/Collection;->removeIf(Ljava/util/function/Predicate;)Z

    .line 135
    .line 136
    .line 137
    new-instance v1, Lcom/apple/android/music/storeapi/bplist/a;

    .line 138
    .line 139
    invoke-direct {v1}, Lcom/apple/android/music/storeapi/bplist/a;-><init>()V

    .line 140
    .line 141
    .line 142
    invoke-virtual {v1, v0}, Lcom/apple/android/music/storeapi/bplist/a;->a(Ljava/lang/Object;)V

    .line 143
    .line 144
    .line 145
    invoke-static {v1}, Lcom/apple/android/music/storeapi/bplist/i;->a(Lcom/apple/android/music/storeapi/bplist/a;)Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object v0

    .line 149
    const-string v1, "serialize(...)"

    .line 150
    .line 151
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    const-string v1, "UTF-8"

    .line 155
    .line 156
    invoke-static {v1}, Ljava/nio/charset/Charset;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    .line 157
    .line 158
    .line 159
    move-result-object v1

    .line 160
    const-string v2, "forName(...)"

    .line 161
    .line 162
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 163
    .line 164
    .line 165
    invoke-virtual {v0, v1}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 166
    .line 167
    .line 168
    move-result-object v0

    .line 169
    const-string v1, "getBytes(...)"

    .line 170
    .line 171
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    return-object v0
.end method

.method private static final createRequestBody$lambda$1(Ljava/util/Map$Entry;)Z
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

.method private static final createRequestBody$lambda$2(Loi/l;Ljava/lang/Object;)Z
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


# virtual methods
.method public final assetInfoForFlavor([Ljava/lang/String;)Lcom/apple/android/music/playback/model/MediaAssetInfo;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const-string v2, "preferredFlavors"

    .line 6
    .line 7
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    array-length v2, v1

    .line 11
    invoke-static {v1, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-static {v1}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-direct {v0, v1}, Lcom/apple/android/music/playback/player/mediasource/AccountlessPlaybackRequest;->assetForFlavor(Ljava/util/List;)Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    if-eqz v1, :cond_8

    .line 24
    .line 25
    invoke-virtual {v1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset;->getSinfs()Ljava/util/List;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    if-eqz v2, :cond_0

    .line 30
    .line 31
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 32
    .line 33
    .line 34
    :cond_0
    invoke-virtual {v1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset;->getFlavor()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-object v3, v2

    .line 38
    check-cast v3, Ljava/util/Collection;

    .line 39
    .line 40
    const-wide/16 v4, 0x0

    .line 41
    .line 42
    const-string v6, ""

    .line 43
    .line 44
    if-eqz v3, :cond_5

    .line 45
    .line 46
    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    if-eqz v3, :cond_1

    .line 51
    .line 52
    goto :goto_2

    .line 53
    :cond_1
    new-instance v7, Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 54
    .line 55
    iget-wide v8, v0, Lcom/apple/android/music/playback/player/mediasource/AccountlessPlaybackRequest;->playbackId:J

    .line 56
    .line 57
    sget-object v0, Lcom/apple/android/music/playback/player/mediasource/PurchaseAssetUtils;->INSTANCE:Lcom/apple/android/music/playback/player/mediasource/PurchaseAssetUtils;

    .line 58
    .line 59
    invoke-virtual {v1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset;->getFlavor()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v3

    .line 63
    if-nez v3, :cond_2

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_2
    move-object v6, v3

    .line 67
    :goto_0
    invoke-virtual {v0, v6}, Lcom/apple/android/music/playback/player/mediasource/PurchaseAssetUtils;->flavor(Ljava/lang/String;)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v12

    .line 71
    const/4 v14, 0x3

    .line 72
    sget-object v15, Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;->PROGRESSIVE_DOWNLOAD:Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;

    .line 73
    .line 74
    const/4 v13, 0x3

    .line 75
    move-wide v10, v8

    .line 76
    invoke-direct/range {v7 .. v15}, Lcom/apple/android/music/playback/model/MediaAssetInfo;-><init>(JJLjava/lang/String;IILcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset;->getURL()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    invoke-virtual {v7, v0}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->setDownloadUrl(Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {v1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset;->getDownloadKey()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    invoke-virtual {v7, v0}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->setDownloadKey(Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {v1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset;->getFileSize()Ljava/lang/Long;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    if-eqz v0, :cond_3

    .line 98
    .line 99
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 100
    .line 101
    .line 102
    move-result-wide v4

    .line 103
    :cond_3
    invoke-virtual {v7, v4, v5}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->setFileSize(J)V

    .line 104
    .line 105
    .line 106
    invoke-static {v2}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    check-cast v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/Sinf;

    .line 111
    .line 112
    invoke-virtual {v0}, Lcom/apple/android/music/playback/player/kotlinlease/lease/Sinf;->getId()Ljava/lang/Integer;

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    if-eqz v1, :cond_4

    .line 117
    .line 118
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 119
    .line 120
    .line 121
    move-result v1

    .line 122
    goto :goto_1

    .line 123
    :cond_4
    const/4 v1, 0x0

    .line 124
    :goto_1
    invoke-virtual {v0}, Lcom/apple/android/music/playback/player/kotlinlease/lease/Sinf;->getSinf()[B

    .line 125
    .line 126
    .line 127
    move-result-object v2

    .line 128
    invoke-virtual {v0}, Lcom/apple/android/music/playback/player/kotlinlease/lease/Sinf;->getSinf2()[B

    .line 129
    .line 130
    .line 131
    move-result-object v0

    .line 132
    invoke-virtual {v7, v1, v2, v0}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->addSinf(I[B[B)V

    .line 133
    .line 134
    .line 135
    return-object v7

    .line 136
    :cond_5
    :goto_2
    new-instance v8, Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 137
    .line 138
    iget-wide v9, v0, Lcom/apple/android/music/playback/player/mediasource/AccountlessPlaybackRequest;->playbackId:J

    .line 139
    .line 140
    sget-object v0, Lcom/apple/android/music/playback/player/mediasource/PurchaseAssetUtils;->INSTANCE:Lcom/apple/android/music/playback/player/mediasource/PurchaseAssetUtils;

    .line 141
    .line 142
    invoke-virtual {v1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset;->getFlavor()Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v2

    .line 146
    if-nez v2, :cond_6

    .line 147
    .line 148
    goto :goto_3

    .line 149
    :cond_6
    move-object v6, v2

    .line 150
    :goto_3
    invoke-virtual {v0, v6}, Lcom/apple/android/music/playback/player/mediasource/PurchaseAssetUtils;->flavor(Ljava/lang/String;)Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v13

    .line 154
    const/4 v15, 0x1

    .line 155
    sget-object v16, Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;->PROGRESSIVE_DOWNLOAD:Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;

    .line 156
    .line 157
    const/4 v14, 0x3

    .line 158
    move-wide v11, v9

    .line 159
    invoke-direct/range {v8 .. v16}, Lcom/apple/android/music/playback/model/MediaAssetInfo;-><init>(JJLjava/lang/String;IILcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;)V

    .line 160
    .line 161
    .line 162
    invoke-virtual {v1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset;->getURL()Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v0

    .line 166
    invoke-virtual {v8, v0}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->setDownloadUrl(Ljava/lang/String;)V

    .line 167
    .line 168
    .line 169
    invoke-virtual {v1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset;->getDownloadKey()Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object v0

    .line 173
    invoke-virtual {v8, v0}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->setDownloadKey(Ljava/lang/String;)V

    .line 174
    .line 175
    .line 176
    invoke-virtual {v1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset;->getFileSize()Ljava/lang/Long;

    .line 177
    .line 178
    .line 179
    move-result-object v0

    .line 180
    if-eqz v0, :cond_7

    .line 181
    .line 182
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 183
    .line 184
    .line 185
    move-result-wide v4

    .line 186
    :cond_7
    invoke-virtual {v8, v4, v5}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->setFileSize(J)V

    .line 187
    .line 188
    .line 189
    return-object v8

    .line 190
    :cond_8
    const/4 v0, 0x0

    .line 191
    return-object v0
.end method

.method public final run()V
    .locals 3

    .line 1
    new-instance v0, Ltb/c$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ltb/c$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->POST:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ltb/c$a;->e(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V

    .line 9
    .line 10
    .line 11
    sget-object v1, Lcom/apple/android/music/playback/player/mediasource/AccountlessPlaybackRequest;->SUBDOWNLOAD_KEY:Ljava/lang/String;

    .line 12
    .line 13
    const-string v2, "keyName"

    .line 14
    .line 15
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    iput-object v1, v0, Ltb/c$a;->a:Ljava/lang/String;

    .line 19
    .line 20
    const-string v1, "Content-Type"

    .line 21
    .line 22
    const-string v2, "application/x-apple-plist"

    .line 23
    .line 24
    invoke-virtual {v0, v1, v2}, Ltb/c$a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/mediasource/AccountlessPlaybackRequest;->createRequestBody()[B

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-virtual {v0, v1}, Ltb/c$a;->b([B)V

    .line 32
    .line 33
    .line 34
    iget-object v1, v0, Ltb/c$a;->j:Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 35
    .line 36
    invoke-virtual {v1}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->streamMode()Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0}, Ltb/c$a;->a()Ltb/b;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    sget-object v1, LNj/Y;->b:LNj/T0;

    .line 44
    .line 45
    invoke-virtual {v0, v1}, Ltb/c;->b(LNj/T0;)Ltb/f;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    invoke-static {v0}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponseExtensionKt;->toLeasePlaybackResponse(Ltb/f;)Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    iput-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/AccountlessPlaybackRequest;->response:Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;

    .line 54
    .line 55
    if-eqz v0, :cond_0

    .line 56
    .line 57
    sget-object p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseAssetRequestUtils;->INSTANCE:Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseAssetRequestUtils;

    .line 58
    .line 59
    invoke-virtual {p0, v0}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseAssetRequestUtils;->importKeyBagIfPresent(Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;)V

    .line 60
    .line 61
    .line 62
    const/4 p0, 0x0

    .line 63
    invoke-static {v0, p0}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseAssetRequestUtils;->importSubKeyBagIfPresent(Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;Z)V

    .line 64
    .line 65
    .line 66
    :cond_0
    return-void
.end method
