.class public final Lcom/apple/android/music/playback/lease/model/PlaybackLeaseMessage;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/lease/model/PlaybackLeaseMessage$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010$\n\u0002\u0008\u000f\n\u0002\u0010\u0008\n\u0002\u0008\t\u0008\u0086\u0008\u0018\u0000 #2\u00020\u0001:\u0001#BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\u0008\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\u0008\u0002\u0010\u0008\u001a\u0004\u0018\u00010\t\u0012\u0014\u0008\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u000b\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u0013\u0010\u0018\u001a\u00020\u00072\u0008\u0010\u0019\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\u0008\u0010\u001a\u001a\u00020\u001bH\u0016J\t\u0010\u001c\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\t\u0010\u001e\u001a\u00020\u0007H\u00c6\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\tH\u00c6\u0003J\u0015\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u000bH\u00c6\u0003JK\u0010!\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0002\u001a\u00020\u00032\n\u0008\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00072\n\u0008\u0002\u0010\u0008\u001a\u0004\u0018\u00010\t2\u0014\u0008\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u000bH\u00c6\u0001J\t\u0010\"\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0012\u0010\u0013R\u0013\u0010\u0008\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0014\u0010\u0015R\u001d\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u000b\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0016\u0010\u0017\u00a8\u0006$"
    }
    d2 = {
        "Lcom/apple/android/music/playback/lease/model/PlaybackLeaseMessage;",
        "",
        "salableAdamId",
        "",
        "assetIdentifier",
        "",
        "interruptsOtherDevices",
        "",
        "fairPlayCertificate",
        "",
        "additionalParameters",
        "",
        "<init>",
        "(JLjava/lang/String;Z[BLjava/util/Map;)V",
        "getSalableAdamId",
        "()J",
        "getAssetIdentifier",
        "()Ljava/lang/String;",
        "getInterruptsOtherDevices",
        "()Z",
        "getFairPlayCertificate",
        "()[B",
        "getAdditionalParameters",
        "()Ljava/util/Map;",
        "equals",
        "other",
        "hashCode",
        "",
        "component1",
        "component2",
        "component3",
        "component4",
        "component5",
        "copy",
        "toString",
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
.field public static final ASSET_IDENTIFIER_KEY:Ljava/lang/String; = "asset-identifier"

.field public static final Companion:Lcom/apple/android/music/playback/lease/model/PlaybackLeaseMessage$Companion;


# instance fields
.field private final additionalParameters:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field private final assetIdentifier:Ljava/lang/String;

.field private final fairPlayCertificate:[B

.field private final interruptsOtherDevices:Z

.field private final salableAdamId:J


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/lease/model/PlaybackLeaseMessage$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/playback/lease/model/PlaybackLeaseMessage$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/playback/lease/model/PlaybackLeaseMessage;->Companion:Lcom/apple/android/music/playback/lease/model/PlaybackLeaseMessage$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(JLjava/lang/String;Z[BLjava/util/Map;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/lang/String;",
            "Z[B",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    const-string v0, "additionalParameters"

    invoke-static {p6, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-wide p1, p0, Lcom/apple/android/music/playback/lease/model/PlaybackLeaseMessage;->salableAdamId:J

    .line 3
    iput-object p3, p0, Lcom/apple/android/music/playback/lease/model/PlaybackLeaseMessage;->assetIdentifier:Ljava/lang/String;

    .line 4
    iput-boolean p4, p0, Lcom/apple/android/music/playback/lease/model/PlaybackLeaseMessage;->interruptsOtherDevices:Z

    .line 5
    iput-object p5, p0, Lcom/apple/android/music/playback/lease/model/PlaybackLeaseMessage;->fairPlayCertificate:[B

    .line 6
    iput-object p6, p0, Lcom/apple/android/music/playback/lease/model/PlaybackLeaseMessage;->additionalParameters:Ljava/util/Map;

    return-void
.end method

.method public synthetic constructor <init>(JLjava/lang/String;Z[BLjava/util/Map;ILkotlin/jvm/internal/g;)V
    .locals 1

    and-int/lit8 p8, p7, 0x2

    const/4 v0, 0x0

    if-eqz p8, :cond_0

    move-object p3, v0

    :cond_0
    and-int/lit8 p8, p7, 0x4

    if-eqz p8, :cond_1

    const/4 p4, 0x0

    :cond_1
    and-int/lit8 p8, p7, 0x8

    if-eqz p8, :cond_2

    move-object p5, v0

    :cond_2
    and-int/lit8 p7, p7, 0x10

    if-eqz p7, :cond_3

    .line 7
    sget-object p6, Lbi/y;->a:Lbi/y;

    .line 8
    :cond_3
    invoke-direct/range {p0 .. p6}, Lcom/apple/android/music/playback/lease/model/PlaybackLeaseMessage;-><init>(JLjava/lang/String;Z[BLjava/util/Map;)V

    return-void
.end method

.method public static synthetic copy$default(Lcom/apple/android/music/playback/lease/model/PlaybackLeaseMessage;JLjava/lang/String;Z[BLjava/util/Map;ILjava/lang/Object;)Lcom/apple/android/music/playback/lease/model/PlaybackLeaseMessage;
    .locals 7

    .line 1
    and-int/lit8 p8, p7, 0x1

    .line 2
    .line 3
    if-eqz p8, :cond_0

    .line 4
    .line 5
    iget-wide p1, p0, Lcom/apple/android/music/playback/lease/model/PlaybackLeaseMessage;->salableAdamId:J

    .line 6
    .line 7
    :cond_0
    move-wide v1, p1

    .line 8
    and-int/lit8 p1, p7, 0x2

    .line 9
    .line 10
    if-eqz p1, :cond_1

    .line 11
    .line 12
    iget-object p3, p0, Lcom/apple/android/music/playback/lease/model/PlaybackLeaseMessage;->assetIdentifier:Ljava/lang/String;

    .line 13
    .line 14
    :cond_1
    move-object v3, p3

    .line 15
    and-int/lit8 p1, p7, 0x4

    .line 16
    .line 17
    if-eqz p1, :cond_2

    .line 18
    .line 19
    iget-boolean p4, p0, Lcom/apple/android/music/playback/lease/model/PlaybackLeaseMessage;->interruptsOtherDevices:Z

    .line 20
    .line 21
    :cond_2
    move v4, p4

    .line 22
    and-int/lit8 p1, p7, 0x8

    .line 23
    .line 24
    if-eqz p1, :cond_3

    .line 25
    .line 26
    iget-object p5, p0, Lcom/apple/android/music/playback/lease/model/PlaybackLeaseMessage;->fairPlayCertificate:[B

    .line 27
    .line 28
    :cond_3
    move-object v5, p5

    .line 29
    and-int/lit8 p1, p7, 0x10

    .line 30
    .line 31
    if-eqz p1, :cond_4

    .line 32
    .line 33
    iget-object p6, p0, Lcom/apple/android/music/playback/lease/model/PlaybackLeaseMessage;->additionalParameters:Ljava/util/Map;

    .line 34
    .line 35
    :cond_4
    move-object v0, p0

    .line 36
    move-object v6, p6

    .line 37
    invoke-virtual/range {v0 .. v6}, Lcom/apple/android/music/playback/lease/model/PlaybackLeaseMessage;->copy(JLjava/lang/String;Z[BLjava/util/Map;)Lcom/apple/android/music/playback/lease/model/PlaybackLeaseMessage;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    return-object p0
.end method


# virtual methods
.method public final component1()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/playback/lease/model/PlaybackLeaseMessage;->salableAdamId:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final component2()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/lease/model/PlaybackLeaseMessage;->assetIdentifier:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component3()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/playback/lease/model/PlaybackLeaseMessage;->interruptsOtherDevices:Z

    .line 2
    .line 3
    return p0
.end method

.method public final component4()[B
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/lease/model/PlaybackLeaseMessage;->fairPlayCertificate:[B

    .line 2
    .line 3
    return-object p0
.end method

.method public final component5()Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/lease/model/PlaybackLeaseMessage;->additionalParameters:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public final copy(JLjava/lang/String;Z[BLjava/util/Map;)Lcom/apple/android/music/playback/lease/model/PlaybackLeaseMessage;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/lang/String;",
            "Z[B",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;)",
            "Lcom/apple/android/music/playback/lease/model/PlaybackLeaseMessage;"
        }
    .end annotation

    .line 1
    const-string p0, "additionalParameters"

    .line 2
    .line 3
    invoke-static {p6, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/apple/android/music/playback/lease/model/PlaybackLeaseMessage;

    .line 7
    .line 8
    move-wide v1, p1

    .line 9
    move-object v3, p3

    .line 10
    move v4, p4

    .line 11
    move-object v5, p5

    .line 12
    move-object v6, p6

    .line 13
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/playback/lease/model/PlaybackLeaseMessage;-><init>(JLjava/lang/String;Z[BLjava/util/Map;)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    if-eqz p1, :cond_1

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    goto :goto_0

    .line 12
    :cond_1
    const/4 v1, 0x0

    .line 13
    :goto_0
    const-class v2, Lcom/apple/android/music/playback/lease/model/PlaybackLeaseMessage;

    .line 14
    .line 15
    invoke-virtual {v2, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    const/4 v2, 0x0

    .line 20
    if-nez v1, :cond_2

    .line 21
    .line 22
    return v2

    .line 23
    :cond_2
    const-string v1, "null cannot be cast to non-null type com.apple.android.music.playback.lease.model.PlaybackLeaseMessage"

    .line 24
    .line 25
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    check-cast p1, Lcom/apple/android/music/playback/lease/model/PlaybackLeaseMessage;

    .line 29
    .line 30
    iget-wide v3, p0, Lcom/apple/android/music/playback/lease/model/PlaybackLeaseMessage;->salableAdamId:J

    .line 31
    .line 32
    iget-wide v5, p1, Lcom/apple/android/music/playback/lease/model/PlaybackLeaseMessage;->salableAdamId:J

    .line 33
    .line 34
    cmp-long v1, v3, v5

    .line 35
    .line 36
    if-eqz v1, :cond_3

    .line 37
    .line 38
    return v2

    .line 39
    :cond_3
    iget-object v1, p0, Lcom/apple/android/music/playback/lease/model/PlaybackLeaseMessage;->assetIdentifier:Ljava/lang/String;

    .line 40
    .line 41
    iget-object v3, p1, Lcom/apple/android/music/playback/lease/model/PlaybackLeaseMessage;->assetIdentifier:Ljava/lang/String;

    .line 42
    .line 43
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    if-nez v1, :cond_4

    .line 48
    .line 49
    return v2

    .line 50
    :cond_4
    iget-boolean v1, p0, Lcom/apple/android/music/playback/lease/model/PlaybackLeaseMessage;->interruptsOtherDevices:Z

    .line 51
    .line 52
    iget-boolean v3, p1, Lcom/apple/android/music/playback/lease/model/PlaybackLeaseMessage;->interruptsOtherDevices:Z

    .line 53
    .line 54
    if-eq v1, v3, :cond_5

    .line 55
    .line 56
    return v2

    .line 57
    :cond_5
    iget-object v1, p0, Lcom/apple/android/music/playback/lease/model/PlaybackLeaseMessage;->fairPlayCertificate:[B

    .line 58
    .line 59
    if-eqz v1, :cond_7

    .line 60
    .line 61
    iget-object v3, p1, Lcom/apple/android/music/playback/lease/model/PlaybackLeaseMessage;->fairPlayCertificate:[B

    .line 62
    .line 63
    if-nez v3, :cond_6

    .line 64
    .line 65
    return v2

    .line 66
    :cond_6
    invoke-static {v1, v3}, Ljava/util/Arrays;->equals([B[B)Z

    .line 67
    .line 68
    .line 69
    move-result v1

    .line 70
    if-nez v1, :cond_8

    .line 71
    .line 72
    return v2

    .line 73
    :cond_7
    iget-object v1, p1, Lcom/apple/android/music/playback/lease/model/PlaybackLeaseMessage;->fairPlayCertificate:[B

    .line 74
    .line 75
    if-eqz v1, :cond_8

    .line 76
    .line 77
    return v2

    .line 78
    :cond_8
    iget-object p0, p0, Lcom/apple/android/music/playback/lease/model/PlaybackLeaseMessage;->additionalParameters:Ljava/util/Map;

    .line 79
    .line 80
    iget-object p1, p1, Lcom/apple/android/music/playback/lease/model/PlaybackLeaseMessage;->additionalParameters:Ljava/util/Map;

    .line 81
    .line 82
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result p0

    .line 86
    if-nez p0, :cond_9

    .line 87
    .line 88
    return v2

    .line 89
    :cond_9
    return v0
.end method

.method public final getAdditionalParameters()Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/lease/model/PlaybackLeaseMessage;->additionalParameters:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getAssetIdentifier()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/lease/model/PlaybackLeaseMessage;->assetIdentifier:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getFairPlayCertificate()[B
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/lease/model/PlaybackLeaseMessage;->fairPlayCertificate:[B

    .line 2
    .line 3
    return-object p0
.end method

.method public final getInterruptsOtherDevices()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/playback/lease/model/PlaybackLeaseMessage;->interruptsOtherDevices:Z

    .line 2
    .line 3
    return p0
.end method

.method public final getSalableAdamId()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/playback/lease/model/PlaybackLeaseMessage;->salableAdamId:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public hashCode()I
    .locals 4

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/playback/lease/model/PlaybackLeaseMessage;->salableAdamId:J

    .line 2
    .line 3
    invoke-static {v0, v1}, Ljava/lang/Long;->hashCode(J)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x1f

    .line 8
    .line 9
    mul-int/2addr v0, v1

    .line 10
    iget-object v2, p0, Lcom/apple/android/music/playback/lease/model/PlaybackLeaseMessage;->assetIdentifier:Ljava/lang/String;

    .line 11
    .line 12
    const/4 v3, 0x0

    .line 13
    if-eqz v2, :cond_0

    .line 14
    .line 15
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move v2, v3

    .line 21
    :goto_0
    add-int/2addr v0, v2

    .line 22
    mul-int/2addr v0, v1

    .line 23
    iget-boolean v2, p0, Lcom/apple/android/music/playback/lease/model/PlaybackLeaseMessage;->interruptsOtherDevices:Z

    .line 24
    .line 25
    invoke-static {v0, v1, v2}, LF9/j;->b(IIZ)I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    iget-object v2, p0, Lcom/apple/android/music/playback/lease/model/PlaybackLeaseMessage;->fairPlayCertificate:[B

    .line 30
    .line 31
    if-eqz v2, :cond_1

    .line 32
    .line 33
    invoke-static {v2}, Ljava/util/Arrays;->hashCode([B)I

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    :cond_1
    add-int/2addr v0, v3

    .line 38
    mul-int/2addr v0, v1

    .line 39
    iget-object p0, p0, Lcom/apple/android/music/playback/lease/model/PlaybackLeaseMessage;->additionalParameters:Ljava/util/Map;

    .line 40
    .line 41
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 42
    .line 43
    .line 44
    move-result p0

    .line 45
    add-int/2addr p0, v0

    .line 46
    return p0
.end method

.method public toString()Ljava/lang/String;
    .locals 7

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/playback/lease/model/PlaybackLeaseMessage;->salableAdamId:J

    .line 2
    .line 3
    iget-object v2, p0, Lcom/apple/android/music/playback/lease/model/PlaybackLeaseMessage;->assetIdentifier:Ljava/lang/String;

    .line 4
    .line 5
    iget-boolean v3, p0, Lcom/apple/android/music/playback/lease/model/PlaybackLeaseMessage;->interruptsOtherDevices:Z

    .line 6
    .line 7
    iget-object v4, p0, Lcom/apple/android/music/playback/lease/model/PlaybackLeaseMessage;->fairPlayCertificate:[B

    .line 8
    .line 9
    invoke-static {v4}, Ljava/util/Arrays;->toString([B)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v4

    .line 13
    iget-object p0, p0, Lcom/apple/android/music/playback/lease/model/PlaybackLeaseMessage;->additionalParameters:Ljava/util/Map;

    .line 14
    .line 15
    new-instance v5, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    const-string v6, "PlaybackLeaseMessage(salableAdamId="

    .line 18
    .line 19
    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v5, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    const-string v0, ", assetIdentifier="

    .line 26
    .line 27
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v0, ", interruptsOtherDevices="

    .line 34
    .line 35
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    const-string v0, ", fairPlayCertificate="

    .line 42
    .line 43
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    const-string v0, ", additionalParameters="

    .line 50
    .line 51
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v5, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    const-string p0, ")"

    .line 58
    .line 59
    invoke-virtual {v5, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    return-object p0
.end method
