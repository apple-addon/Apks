.class public final Lcom/apple/android/music/playback/model/PlayerRadioStation;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/io/Serializable;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0005\n\u0002\u0010\u000b\n\u0002\u0008\u001c\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0002\u0008\u0086\u0008\u0018\u00002\u00020\u0001Bc\u0012\u0008\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0008\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\u000c\u001a\u00020\t\u0012\u0008\u0010\r\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010\u001e\u001a\u00020\tH\u00c6\u0003J\t\u0010\u001f\u001a\u00020\tH\u00c6\u0003J\t\u0010 \u001a\u00020\tH\u00c6\u0003J\t\u0010!\u001a\u00020\tH\u00c6\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003Jy\u0010#\u001a\u00020\u00002\n\u0008\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\u0008\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\u0008\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\u0008\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\u0008\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0008\u0008\u0002\u0010\u0008\u001a\u00020\t2\u0008\u0008\u0002\u0010\n\u001a\u00020\t2\u0008\u0008\u0002\u0010\u000b\u001a\u00020\t2\u0008\u0008\u0002\u0010\u000c\u001a\u00020\t2\n\u0008\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010$\u001a\u00020\t2\u0008\u0010%\u001a\u0004\u0018\u00010&H\u00d6\u0003J\t\u0010\'\u001a\u00020(H\u00d6\u0001J\t\u0010)\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0012\u0010\u0011R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0013\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0014\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0015\u0010\u0011R\u0011\u0010\u0008\u001a\u00020\t\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0008\u0010\u0016R\u0011\u0010\n\u001a\u00020\t\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\n\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\t\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0017\u0010\u0016R\u0011\u0010\u000c\u001a\u00020\t\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000c\u0010\u0016R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0018\u0010\u0011\u00a8\u0006*"
    }
    d2 = {
        "Lcom/apple/android/music/playback/model/PlayerRadioStation;",
        "Ljava/io/Serializable;",
        "id",
        "",
        "title",
        "url",
        "imageUrl",
        "stationProviderName",
        "isExplicit",
        "",
        "isMediaKindVideo",
        "hasWidevineEncryption",
        "isLiveRadio",
        "streamingRadioSubType",
        "<init>",
        "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZZLjava/lang/String;)V",
        "getId",
        "()Ljava/lang/String;",
        "getTitle",
        "getUrl",
        "getImageUrl",
        "getStationProviderName",
        "()Z",
        "getHasWidevineEncryption",
        "getStreamingRadioSubType",
        "component1",
        "component2",
        "component3",
        "component4",
        "component5",
        "component6",
        "component7",
        "component8",
        "component9",
        "component10",
        "copy",
        "equals",
        "other",
        "",
        "hashCode",
        "",
        "toString",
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


# instance fields
.field private final hasWidevineEncryption:Z

.field private final id:Ljava/lang/String;

.field private final imageUrl:Ljava/lang/String;

.field private final isExplicit:Z

.field private final isLiveRadio:Z

.field private final isMediaKindVideo:Z

.field private final stationProviderName:Ljava/lang/String;

.field private final streamingRadioSubType:Ljava/lang/String;

.field private final title:Ljava/lang/String;

.field private final url:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZZLjava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/playback/model/PlayerRadioStation;->id:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/playback/model/PlayerRadioStation;->title:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/playback/model/PlayerRadioStation;->url:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/playback/model/PlayerRadioStation;->imageUrl:Ljava/lang/String;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/playback/model/PlayerRadioStation;->stationProviderName:Ljava/lang/String;

    .line 13
    .line 14
    iput-boolean p6, p0, Lcom/apple/android/music/playback/model/PlayerRadioStation;->isExplicit:Z

    .line 15
    .line 16
    iput-boolean p7, p0, Lcom/apple/android/music/playback/model/PlayerRadioStation;->isMediaKindVideo:Z

    .line 17
    .line 18
    iput-boolean p8, p0, Lcom/apple/android/music/playback/model/PlayerRadioStation;->hasWidevineEncryption:Z

    .line 19
    .line 20
    iput-boolean p9, p0, Lcom/apple/android/music/playback/model/PlayerRadioStation;->isLiveRadio:Z

    .line 21
    .line 22
    iput-object p10, p0, Lcom/apple/android/music/playback/model/PlayerRadioStation;->streamingRadioSubType:Ljava/lang/String;

    .line 23
    .line 24
    return-void
.end method

.method public static synthetic copy$default(Lcom/apple/android/music/playback/model/PlayerRadioStation;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZZLjava/lang/String;ILjava/lang/Object;)Lcom/apple/android/music/playback/model/PlayerRadioStation;
    .locals 0

    .line 1
    and-int/lit8 p12, p11, 0x1

    .line 2
    .line 3
    if-eqz p12, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, Lcom/apple/android/music/playback/model/PlayerRadioStation;->id:Ljava/lang/String;

    .line 6
    .line 7
    :cond_0
    and-int/lit8 p12, p11, 0x2

    .line 8
    .line 9
    if-eqz p12, :cond_1

    .line 10
    .line 11
    iget-object p2, p0, Lcom/apple/android/music/playback/model/PlayerRadioStation;->title:Ljava/lang/String;

    .line 12
    .line 13
    :cond_1
    and-int/lit8 p12, p11, 0x4

    .line 14
    .line 15
    if-eqz p12, :cond_2

    .line 16
    .line 17
    iget-object p3, p0, Lcom/apple/android/music/playback/model/PlayerRadioStation;->url:Ljava/lang/String;

    .line 18
    .line 19
    :cond_2
    and-int/lit8 p12, p11, 0x8

    .line 20
    .line 21
    if-eqz p12, :cond_3

    .line 22
    .line 23
    iget-object p4, p0, Lcom/apple/android/music/playback/model/PlayerRadioStation;->imageUrl:Ljava/lang/String;

    .line 24
    .line 25
    :cond_3
    and-int/lit8 p12, p11, 0x10

    .line 26
    .line 27
    if-eqz p12, :cond_4

    .line 28
    .line 29
    iget-object p5, p0, Lcom/apple/android/music/playback/model/PlayerRadioStation;->stationProviderName:Ljava/lang/String;

    .line 30
    .line 31
    :cond_4
    and-int/lit8 p12, p11, 0x20

    .line 32
    .line 33
    if-eqz p12, :cond_5

    .line 34
    .line 35
    iget-boolean p6, p0, Lcom/apple/android/music/playback/model/PlayerRadioStation;->isExplicit:Z

    .line 36
    .line 37
    :cond_5
    and-int/lit8 p12, p11, 0x40

    .line 38
    .line 39
    if-eqz p12, :cond_6

    .line 40
    .line 41
    iget-boolean p7, p0, Lcom/apple/android/music/playback/model/PlayerRadioStation;->isMediaKindVideo:Z

    .line 42
    .line 43
    :cond_6
    and-int/lit16 p12, p11, 0x80

    .line 44
    .line 45
    if-eqz p12, :cond_7

    .line 46
    .line 47
    iget-boolean p8, p0, Lcom/apple/android/music/playback/model/PlayerRadioStation;->hasWidevineEncryption:Z

    .line 48
    .line 49
    :cond_7
    and-int/lit16 p12, p11, 0x100

    .line 50
    .line 51
    if-eqz p12, :cond_8

    .line 52
    .line 53
    iget-boolean p9, p0, Lcom/apple/android/music/playback/model/PlayerRadioStation;->isLiveRadio:Z

    .line 54
    .line 55
    :cond_8
    and-int/lit16 p11, p11, 0x200

    .line 56
    .line 57
    if-eqz p11, :cond_9

    .line 58
    .line 59
    iget-object p10, p0, Lcom/apple/android/music/playback/model/PlayerRadioStation;->streamingRadioSubType:Ljava/lang/String;

    .line 60
    .line 61
    :cond_9
    move p11, p9

    .line 62
    move-object p12, p10

    .line 63
    move p9, p7

    .line 64
    move p10, p8

    .line 65
    move-object p7, p5

    .line 66
    move p8, p6

    .line 67
    move-object p5, p3

    .line 68
    move-object p6, p4

    .line 69
    move-object p3, p1

    .line 70
    move-object p4, p2

    .line 71
    move-object p2, p0

    .line 72
    invoke-virtual/range {p2 .. p12}, Lcom/apple/android/music/playback/model/PlayerRadioStation;->copy(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZZLjava/lang/String;)Lcom/apple/android/music/playback/model/PlayerRadioStation;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    return-object p0
.end method


# virtual methods
.method public final component1()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/PlayerRadioStation;->id:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component10()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/PlayerRadioStation;->streamingRadioSubType:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component2()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/PlayerRadioStation;->title:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component3()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/PlayerRadioStation;->url:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component4()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/PlayerRadioStation;->imageUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component5()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/PlayerRadioStation;->stationProviderName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component6()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/playback/model/PlayerRadioStation;->isExplicit:Z

    .line 2
    .line 3
    return p0
.end method

.method public final component7()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/playback/model/PlayerRadioStation;->isMediaKindVideo:Z

    .line 2
    .line 3
    return p0
.end method

.method public final component8()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/playback/model/PlayerRadioStation;->hasWidevineEncryption:Z

    .line 2
    .line 3
    return p0
.end method

.method public final component9()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/playback/model/PlayerRadioStation;->isLiveRadio:Z

    .line 2
    .line 3
    return p0
.end method

.method public final copy(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZZLjava/lang/String;)Lcom/apple/android/music/playback/model/PlayerRadioStation;
    .locals 0

    .line 1
    new-instance p0, Lcom/apple/android/music/playback/model/PlayerRadioStation;

    .line 2
    .line 3
    invoke-direct/range {p0 .. p10}, Lcom/apple/android/music/playback/model/PlayerRadioStation;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZZLjava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lcom/apple/android/music/playback/model/PlayerRadioStation;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Lcom/apple/android/music/playback/model/PlayerRadioStation;

    .line 12
    .line 13
    iget-object v1, p0, Lcom/apple/android/music/playback/model/PlayerRadioStation;->id:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v3, p1, Lcom/apple/android/music/playback/model/PlayerRadioStation;->id:Ljava/lang/String;

    .line 16
    .line 17
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_2

    .line 22
    .line 23
    return v2

    .line 24
    :cond_2
    iget-object v1, p0, Lcom/apple/android/music/playback/model/PlayerRadioStation;->title:Ljava/lang/String;

    .line 25
    .line 26
    iget-object v3, p1, Lcom/apple/android/music/playback/model/PlayerRadioStation;->title:Ljava/lang/String;

    .line 27
    .line 28
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-nez v1, :cond_3

    .line 33
    .line 34
    return v2

    .line 35
    :cond_3
    iget-object v1, p0, Lcom/apple/android/music/playback/model/PlayerRadioStation;->url:Ljava/lang/String;

    .line 36
    .line 37
    iget-object v3, p1, Lcom/apple/android/music/playback/model/PlayerRadioStation;->url:Ljava/lang/String;

    .line 38
    .line 39
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-nez v1, :cond_4

    .line 44
    .line 45
    return v2

    .line 46
    :cond_4
    iget-object v1, p0, Lcom/apple/android/music/playback/model/PlayerRadioStation;->imageUrl:Ljava/lang/String;

    .line 47
    .line 48
    iget-object v3, p1, Lcom/apple/android/music/playback/model/PlayerRadioStation;->imageUrl:Ljava/lang/String;

    .line 49
    .line 50
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    if-nez v1, :cond_5

    .line 55
    .line 56
    return v2

    .line 57
    :cond_5
    iget-object v1, p0, Lcom/apple/android/music/playback/model/PlayerRadioStation;->stationProviderName:Ljava/lang/String;

    .line 58
    .line 59
    iget-object v3, p1, Lcom/apple/android/music/playback/model/PlayerRadioStation;->stationProviderName:Ljava/lang/String;

    .line 60
    .line 61
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    if-nez v1, :cond_6

    .line 66
    .line 67
    return v2

    .line 68
    :cond_6
    iget-boolean v1, p0, Lcom/apple/android/music/playback/model/PlayerRadioStation;->isExplicit:Z

    .line 69
    .line 70
    iget-boolean v3, p1, Lcom/apple/android/music/playback/model/PlayerRadioStation;->isExplicit:Z

    .line 71
    .line 72
    if-eq v1, v3, :cond_7

    .line 73
    .line 74
    return v2

    .line 75
    :cond_7
    iget-boolean v1, p0, Lcom/apple/android/music/playback/model/PlayerRadioStation;->isMediaKindVideo:Z

    .line 76
    .line 77
    iget-boolean v3, p1, Lcom/apple/android/music/playback/model/PlayerRadioStation;->isMediaKindVideo:Z

    .line 78
    .line 79
    if-eq v1, v3, :cond_8

    .line 80
    .line 81
    return v2

    .line 82
    :cond_8
    iget-boolean v1, p0, Lcom/apple/android/music/playback/model/PlayerRadioStation;->hasWidevineEncryption:Z

    .line 83
    .line 84
    iget-boolean v3, p1, Lcom/apple/android/music/playback/model/PlayerRadioStation;->hasWidevineEncryption:Z

    .line 85
    .line 86
    if-eq v1, v3, :cond_9

    .line 87
    .line 88
    return v2

    .line 89
    :cond_9
    iget-boolean v1, p0, Lcom/apple/android/music/playback/model/PlayerRadioStation;->isLiveRadio:Z

    .line 90
    .line 91
    iget-boolean v3, p1, Lcom/apple/android/music/playback/model/PlayerRadioStation;->isLiveRadio:Z

    .line 92
    .line 93
    if-eq v1, v3, :cond_a

    .line 94
    .line 95
    return v2

    .line 96
    :cond_a
    iget-object p0, p0, Lcom/apple/android/music/playback/model/PlayerRadioStation;->streamingRadioSubType:Ljava/lang/String;

    .line 97
    .line 98
    iget-object p1, p1, Lcom/apple/android/music/playback/model/PlayerRadioStation;->streamingRadioSubType:Ljava/lang/String;

    .line 99
    .line 100
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    move-result p0

    .line 104
    if-nez p0, :cond_b

    .line 105
    .line 106
    return v2

    .line 107
    :cond_b
    return v0
.end method

.method public final getHasWidevineEncryption()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/playback/model/PlayerRadioStation;->hasWidevineEncryption:Z

    .line 2
    .line 3
    return p0
.end method

.method public final getId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/PlayerRadioStation;->id:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getImageUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/PlayerRadioStation;->imageUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getStationProviderName()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/PlayerRadioStation;->stationProviderName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getStreamingRadioSubType()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/PlayerRadioStation;->streamingRadioSubType:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/PlayerRadioStation;->title:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/PlayerRadioStation;->url:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public hashCode()I
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/model/PlayerRadioStation;->id:Ljava/lang/String;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    move v0, v1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    :goto_0
    const/16 v2, 0x1f

    .line 13
    .line 14
    mul-int/2addr v0, v2

    .line 15
    iget-object v3, p0, Lcom/apple/android/music/playback/model/PlayerRadioStation;->title:Ljava/lang/String;

    .line 16
    .line 17
    if-nez v3, :cond_1

    .line 18
    .line 19
    move v3, v1

    .line 20
    goto :goto_1

    .line 21
    :cond_1
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    :goto_1
    add-int/2addr v0, v3

    .line 26
    mul-int/2addr v0, v2

    .line 27
    iget-object v3, p0, Lcom/apple/android/music/playback/model/PlayerRadioStation;->url:Ljava/lang/String;

    .line 28
    .line 29
    if-nez v3, :cond_2

    .line 30
    .line 31
    move v3, v1

    .line 32
    goto :goto_2

    .line 33
    :cond_2
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    :goto_2
    add-int/2addr v0, v3

    .line 38
    mul-int/2addr v0, v2

    .line 39
    iget-object v3, p0, Lcom/apple/android/music/playback/model/PlayerRadioStation;->imageUrl:Ljava/lang/String;

    .line 40
    .line 41
    if-nez v3, :cond_3

    .line 42
    .line 43
    move v3, v1

    .line 44
    goto :goto_3

    .line 45
    :cond_3
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    .line 46
    .line 47
    .line 48
    move-result v3

    .line 49
    :goto_3
    add-int/2addr v0, v3

    .line 50
    mul-int/2addr v0, v2

    .line 51
    iget-object v3, p0, Lcom/apple/android/music/playback/model/PlayerRadioStation;->stationProviderName:Ljava/lang/String;

    .line 52
    .line 53
    if-nez v3, :cond_4

    .line 54
    .line 55
    move v3, v1

    .line 56
    goto :goto_4

    .line 57
    :cond_4
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    .line 58
    .line 59
    .line 60
    move-result v3

    .line 61
    :goto_4
    add-int/2addr v0, v3

    .line 62
    mul-int/2addr v0, v2

    .line 63
    iget-boolean v3, p0, Lcom/apple/android/music/playback/model/PlayerRadioStation;->isExplicit:Z

    .line 64
    .line 65
    invoke-static {v0, v2, v3}, LF9/j;->b(IIZ)I

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    iget-boolean v3, p0, Lcom/apple/android/music/playback/model/PlayerRadioStation;->isMediaKindVideo:Z

    .line 70
    .line 71
    invoke-static {v0, v2, v3}, LF9/j;->b(IIZ)I

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    iget-boolean v3, p0, Lcom/apple/android/music/playback/model/PlayerRadioStation;->hasWidevineEncryption:Z

    .line 76
    .line 77
    invoke-static {v0, v2, v3}, LF9/j;->b(IIZ)I

    .line 78
    .line 79
    .line 80
    move-result v0

    .line 81
    iget-boolean v3, p0, Lcom/apple/android/music/playback/model/PlayerRadioStation;->isLiveRadio:Z

    .line 82
    .line 83
    invoke-static {v0, v2, v3}, LF9/j;->b(IIZ)I

    .line 84
    .line 85
    .line 86
    move-result v0

    .line 87
    iget-object p0, p0, Lcom/apple/android/music/playback/model/PlayerRadioStation;->streamingRadioSubType:Ljava/lang/String;

    .line 88
    .line 89
    if-nez p0, :cond_5

    .line 90
    .line 91
    goto :goto_5

    .line 92
    :cond_5
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 93
    .line 94
    .line 95
    move-result v1

    .line 96
    :goto_5
    add-int/2addr v0, v1

    .line 97
    return v0
.end method

.method public final isExplicit()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/playback/model/PlayerRadioStation;->isExplicit:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isLiveRadio()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/playback/model/PlayerRadioStation;->isLiveRadio:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isMediaKindVideo()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/playback/model/PlayerRadioStation;->isMediaKindVideo:Z

    .line 2
    .line 3
    return p0
.end method

.method public toString()Ljava/lang/String;
    .locals 12

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/model/PlayerRadioStation;->id:Ljava/lang/String;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/playback/model/PlayerRadioStation;->title:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/playback/model/PlayerRadioStation;->url:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/apple/android/music/playback/model/PlayerRadioStation;->imageUrl:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v4, p0, Lcom/apple/android/music/playback/model/PlayerRadioStation;->stationProviderName:Ljava/lang/String;

    .line 10
    .line 11
    iget-boolean v5, p0, Lcom/apple/android/music/playback/model/PlayerRadioStation;->isExplicit:Z

    .line 12
    .line 13
    iget-boolean v6, p0, Lcom/apple/android/music/playback/model/PlayerRadioStation;->isMediaKindVideo:Z

    .line 14
    .line 15
    iget-boolean v7, p0, Lcom/apple/android/music/playback/model/PlayerRadioStation;->hasWidevineEncryption:Z

    .line 16
    .line 17
    iget-boolean v8, p0, Lcom/apple/android/music/playback/model/PlayerRadioStation;->isLiveRadio:Z

    .line 18
    .line 19
    iget-object p0, p0, Lcom/apple/android/music/playback/model/PlayerRadioStation;->streamingRadioSubType:Ljava/lang/String;

    .line 20
    .line 21
    const-string v9, "PlayerRadioStation(id="

    .line 22
    .line 23
    const-string v10, ", title="

    .line 24
    .line 25
    const-string v11, ", url="

    .line 26
    .line 27
    invoke-static {v9, v0, v10, v1, v11}, LA6/m;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    const-string v1, ", imageUrl="

    .line 32
    .line 33
    const-string v9, ", stationProviderName="

    .line 34
    .line 35
    invoke-static {v0, v2, v1, v3, v9}, LG4/A;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    const-string v1, ", isExplicit="

    .line 42
    .line 43
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    const-string v1, ", isMediaKindVideo="

    .line 50
    .line 51
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    const-string v1, ", hasWidevineEncryption="

    .line 58
    .line 59
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    const-string v1, ", isLiveRadio="

    .line 66
    .line 67
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    const-string v1, ", streamingRadioSubType="

    .line 74
    .line 75
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    const-string p0, ")"

    .line 82
    .line 83
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    return-object p0
.end method
