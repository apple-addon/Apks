.class public final Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;
.super Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "RequestAsset"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0013\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u000f\u0008\u0086\u0008\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000c\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u0012\u0012\u0010\u000c\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u000b0\n0\t\u0012\u0008\u0008\u0002\u0010\r\u001a\u00020\u0002\u0012\n\u0008\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u0016\u0010\u0013\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u0004H\u00c6\u0003\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0007H\u00c6\u0003\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u001c\u0010\u0017\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u000b0\n0\tH\u00c6\u0003\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008\u0019\u0010\u0012J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ`\u0010\u001c\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u000e\u0008\u0002\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u00042\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00072\u0014\u0008\u0002\u0010\u000c\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u000b0\n0\t2\u0008\u0008\u0002\u0010\r\u001a\u00020\u00022\n\u0008\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0005H\u00d6\u0001\u00a2\u0006\u0004\u0008\u001e\u0010\u001bJ\u0010\u0010 \u001a\u00020\u001fH\u00d6\u0001\u00a2\u0006\u0004\u0008 \u0010!J\u001a\u0010$\u001a\u00020\u00072\u0008\u0010#\u001a\u0004\u0018\u00010\"H\u00d6\u0003\u00a2\u0006\u0004\u0008$\u0010%R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010&\u001a\u0004\u0008\'\u0010\u0012R\u001d\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0006\u0010(\u001a\u0004\u0008)\u0010\u0014R\u0017\u0010\u0008\u001a\u00020\u00078\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0008\u0010*\u001a\u0004\u0008+\u0010\u0016R#\u0010\u000c\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u000b0\n0\t8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000c\u0010,\u001a\u0004\u0008-\u0010\u0018R\u0017\u0010\r\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\r\u0010&\u001a\u0004\u0008.\u0010\u0012R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00058\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000e\u0010/\u001a\u0004\u00080\u0010\u001b\u00a8\u00061"
    }
    d2 = {
        "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;",
        "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation;",
        "",
        "itemId",
        "",
        "",
        "flavors",
        "",
        "forceLeaseAcquisition",
        "LNj/r;",
        "Lai/q;",
        "Lcom/apple/android/music/playback/model/MediaAssetInfo;",
        "result",
        "sequence",
        "playbackQueryParams",
        "<init>",
        "(JLjava/util/List;ZLNj/r;JLjava/lang/String;)V",
        "component1",
        "()J",
        "component2",
        "()Ljava/util/List;",
        "component3",
        "()Z",
        "component4",
        "()LNj/r;",
        "component5",
        "component6",
        "()Ljava/lang/String;",
        "copy",
        "(JLjava/util/List;ZLNj/r;JLjava/lang/String;)Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;",
        "toString",
        "",
        "hashCode",
        "()I",
        "",
        "other",
        "equals",
        "(Ljava/lang/Object;)Z",
        "J",
        "getItemId",
        "Ljava/util/List;",
        "getFlavors",
        "Z",
        "getForceLeaseAcquisition",
        "LNj/r;",
        "getResult",
        "getSequence",
        "Ljava/lang/String;",
        "getPlaybackQueryParams",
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
.field private final flavors:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final forceLeaseAcquisition:Z

.field private final itemId:J

.field private final playbackQueryParams:Ljava/lang/String;

.field private final result:LNj/r;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LNj/r<",
            "Lai/q<",
            "Lcom/apple/android/music/playback/model/MediaAssetInfo;",
            ">;>;"
        }
    .end annotation
.end field

.field private final sequence:J


# direct methods
.method public constructor <init>(JLjava/util/List;ZLNj/r;JLjava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;Z",
            "LNj/r<",
            "Lai/q<",
            "Lcom/apple/android/music/playback/model/MediaAssetInfo;",
            ">;>;J",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    const-string v0, "flavors"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "result"

    invoke-static {p5, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation;-><init>(Lkotlin/jvm/internal/g;)V

    .line 3
    iput-wide p1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;->itemId:J

    .line 4
    iput-object p3, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;->flavors:Ljava/util/List;

    .line 5
    iput-boolean p4, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;->forceLeaseAcquisition:Z

    .line 6
    iput-object p5, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;->result:LNj/r;

    .line 7
    iput-wide p6, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;->sequence:J

    .line 8
    iput-object p8, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;->playbackQueryParams:Ljava/lang/String;

    return-void
.end method

.method public synthetic constructor <init>(JLjava/util/List;ZLNj/r;JLjava/lang/String;ILkotlin/jvm/internal/g;)V
    .locals 11

    and-int/lit8 v0, p9, 0x10

    if-eqz v0, :cond_0

    const-wide/16 v0, 0x0

    move-wide v8, v0

    goto :goto_0

    :cond_0
    move-wide/from16 v8, p6

    :goto_0
    and-int/lit8 v0, p9, 0x20

    if-eqz v0, :cond_1

    const/4 v0, 0x0

    move-object v10, v0

    :goto_1
    move-object v2, p0

    move-wide v3, p1

    move-object v5, p3

    move v6, p4

    move-object/from16 v7, p5

    goto :goto_2

    :cond_1
    move-object/from16 v10, p8

    goto :goto_1

    .line 1
    :goto_2
    invoke-direct/range {v2 .. v10}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;-><init>(JLjava/util/List;ZLNj/r;JLjava/lang/String;)V

    return-void
.end method

.method public static synthetic copy$default(Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;JLjava/util/List;ZLNj/r;JLjava/lang/String;ILjava/lang/Object;)Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;
    .locals 9

    .line 1
    and-int/lit8 v0, p9, 0x1

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-wide p1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;->itemId:J

    .line 6
    .line 7
    :cond_0
    move-wide v1, p1

    .line 8
    and-int/lit8 p1, p9, 0x2

    .line 9
    .line 10
    if-eqz p1, :cond_1

    .line 11
    .line 12
    iget-object p3, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;->flavors:Ljava/util/List;

    .line 13
    .line 14
    :cond_1
    move-object v3, p3

    .line 15
    and-int/lit8 p1, p9, 0x4

    .line 16
    .line 17
    if-eqz p1, :cond_2

    .line 18
    .line 19
    iget-boolean p4, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;->forceLeaseAcquisition:Z

    .line 20
    .line 21
    :cond_2
    move v4, p4

    .line 22
    and-int/lit8 p1, p9, 0x8

    .line 23
    .line 24
    if-eqz p1, :cond_3

    .line 25
    .line 26
    iget-object p5, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;->result:LNj/r;

    .line 27
    .line 28
    :cond_3
    move-object v5, p5

    .line 29
    and-int/lit8 p1, p9, 0x10

    .line 30
    .line 31
    if-eqz p1, :cond_4

    .line 32
    .line 33
    iget-wide p1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;->sequence:J

    .line 34
    .line 35
    move-wide v6, p1

    .line 36
    goto :goto_0

    .line 37
    :cond_4
    move-wide v6, p6

    .line 38
    :goto_0
    and-int/lit8 p1, p9, 0x20

    .line 39
    .line 40
    if-eqz p1, :cond_5

    .line 41
    .line 42
    iget-object p1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;->playbackQueryParams:Ljava/lang/String;

    .line 43
    .line 44
    move-object v8, p1

    .line 45
    :goto_1
    move-object v0, p0

    .line 46
    goto :goto_2

    .line 47
    :cond_5
    move-object/from16 v8, p8

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :goto_2
    invoke-virtual/range {v0 .. v8}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;->copy(JLjava/util/List;ZLNj/r;JLjava/lang/String;)Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    return-object p0
.end method


# virtual methods
.method public final component1()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;->itemId:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final component2()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;->flavors:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component3()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;->forceLeaseAcquisition:Z

    .line 2
    .line 3
    return p0
.end method

.method public final component4()LNj/r;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LNj/r<",
            "Lai/q<",
            "Lcom/apple/android/music/playback/model/MediaAssetInfo;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;->result:LNj/r;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component5()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;->sequence:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final component6()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;->playbackQueryParams:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final copy(JLjava/util/List;ZLNj/r;JLjava/lang/String;)Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;Z",
            "LNj/r<",
            "Lai/q<",
            "Lcom/apple/android/music/playback/model/MediaAssetInfo;",
            ">;>;J",
            "Ljava/lang/String;",
            ")",
            "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;"
        }
    .end annotation

    .line 1
    const-string p0, "flavors"

    .line 2
    .line 3
    invoke-static {p3, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "result"

    .line 7
    .line 8
    invoke-static {p5, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;

    .line 12
    .line 13
    move-wide v1, p1

    .line 14
    move-object v3, p3

    .line 15
    move v4, p4

    .line 16
    move-object v5, p5

    .line 17
    move-wide v6, p6

    .line 18
    move-object/from16 v8, p8

    .line 19
    .line 20
    invoke-direct/range {v0 .. v8}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;-><init>(JLjava/util/List;ZLNj/r;JLjava/lang/String;)V

    .line 21
    .line 22
    .line 23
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
    instance-of v1, p1, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;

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
    check-cast p1, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;

    .line 12
    .line 13
    iget-wide v3, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;->itemId:J

    .line 14
    .line 15
    iget-wide v5, p1, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;->itemId:J

    .line 16
    .line 17
    cmp-long v1, v3, v5

    .line 18
    .line 19
    if-eqz v1, :cond_2

    .line 20
    .line 21
    return v2

    .line 22
    :cond_2
    iget-object v1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;->flavors:Ljava/util/List;

    .line 23
    .line 24
    iget-object v3, p1, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;->flavors:Ljava/util/List;

    .line 25
    .line 26
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-nez v1, :cond_3

    .line 31
    .line 32
    return v2

    .line 33
    :cond_3
    iget-boolean v1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;->forceLeaseAcquisition:Z

    .line 34
    .line 35
    iget-boolean v3, p1, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;->forceLeaseAcquisition:Z

    .line 36
    .line 37
    if-eq v1, v3, :cond_4

    .line 38
    .line 39
    return v2

    .line 40
    :cond_4
    iget-object v1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;->result:LNj/r;

    .line 41
    .line 42
    iget-object v3, p1, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;->result:LNj/r;

    .line 43
    .line 44
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    if-nez v1, :cond_5

    .line 49
    .line 50
    return v2

    .line 51
    :cond_5
    iget-wide v3, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;->sequence:J

    .line 52
    .line 53
    iget-wide v5, p1, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;->sequence:J

    .line 54
    .line 55
    cmp-long v1, v3, v5

    .line 56
    .line 57
    if-eqz v1, :cond_6

    .line 58
    .line 59
    return v2

    .line 60
    :cond_6
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;->playbackQueryParams:Ljava/lang/String;

    .line 61
    .line 62
    iget-object p1, p1, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;->playbackQueryParams:Ljava/lang/String;

    .line 63
    .line 64
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result p0

    .line 68
    if-nez p0, :cond_7

    .line 69
    .line 70
    return v2

    .line 71
    :cond_7
    return v0
.end method

.method public final getFlavors()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;->flavors:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getForceLeaseAcquisition()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;->forceLeaseAcquisition:Z

    .line 2
    .line 3
    return p0
.end method

.method public final getItemId()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;->itemId:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getPlaybackQueryParams()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;->playbackQueryParams:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getResult()LNj/r;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LNj/r<",
            "Lai/q<",
            "Lcom/apple/android/music/playback/model/MediaAssetInfo;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;->result:LNj/r;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSequence()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;->sequence:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public hashCode()I
    .locals 5

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;->itemId:J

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
    iget-object v2, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;->flavors:Ljava/util/List;

    .line 11
    .line 12
    invoke-static {v0, v1, v2}, LF9/i;->d(IILjava/util/List;)I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    iget-boolean v2, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;->forceLeaseAcquisition:Z

    .line 17
    .line 18
    invoke-static {v0, v1, v2}, LF9/j;->b(IIZ)I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    iget-object v2, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;->result:LNj/r;

    .line 23
    .line 24
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    add-int/2addr v2, v0

    .line 29
    mul-int/2addr v2, v1

    .line 30
    iget-wide v3, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;->sequence:J

    .line 31
    .line 32
    invoke-static {v2, v1, v3, v4}, LF9/h;->b(IIJ)I

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;->playbackQueryParams:Ljava/lang/String;

    .line 37
    .line 38
    if-nez p0, :cond_0

    .line 39
    .line 40
    const/4 p0, 0x0

    .line 41
    goto :goto_0

    .line 42
    :cond_0
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 43
    .line 44
    .line 45
    move-result p0

    .line 46
    :goto_0
    add-int/2addr v0, p0

    .line 47
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 9

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;->itemId:J

    .line 2
    .line 3
    iget-object v2, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;->flavors:Ljava/util/List;

    .line 4
    .line 5
    iget-boolean v3, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;->forceLeaseAcquisition:Z

    .line 6
    .line 7
    iget-object v4, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;->result:LNj/r;

    .line 8
    .line 9
    iget-wide v5, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;->sequence:J

    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;->playbackQueryParams:Ljava/lang/String;

    .line 12
    .line 13
    new-instance v7, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    const-string v8, "RequestAsset(itemId="

    .line 16
    .line 17
    invoke-direct {v7, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v7, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v0, ", flavors="

    .line 24
    .line 25
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v7, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    const-string v0, ", forceLeaseAcquisition="

    .line 32
    .line 33
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    const-string v0, ", result="

    .line 40
    .line 41
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    const-string v0, ", sequence="

    .line 48
    .line 49
    const-string v1, ", playbackQueryParams="

    .line 50
    .line 51
    invoke-static {v7, v0, v5, v6, v1}, LJ3/B;->c(Ljava/lang/StringBuilder;Ljava/lang/String;JLjava/lang/String;)V

    .line 52
    .line 53
    .line 54
    const-string v0, ")"

    .line 55
    .line 56
    invoke-static {v7, p0, v0}, LJ3/B;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    return-object p0
.end method
