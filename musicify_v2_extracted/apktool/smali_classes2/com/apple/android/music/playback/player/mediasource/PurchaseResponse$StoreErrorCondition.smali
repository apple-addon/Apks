.class public final Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "StoreErrorCondition"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\u0008\r\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\u0008\u0086\u0008\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0007H\u00c6\u0003J)\u0010\u0013\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0002\u001a\u00020\u00032\n\u0008\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u0007H\u00c6\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\u0008\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0017\u001a\u00020\u0018H\u00d6\u0001J\t\u0010\u0019\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000c\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000e\u0010\u000f\u00a8\u0006\u001a"
    }
    d2 = {
        "Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;",
        "",
        "code",
        "Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$ErrorCode;",
        "description",
        "",
        "extErrorCode",
        "",
        "<init>",
        "(Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$ErrorCode;Ljava/lang/String;J)V",
        "getCode",
        "()Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$ErrorCode;",
        "getDescription",
        "()Ljava/lang/String;",
        "getExtErrorCode",
        "()J",
        "component1",
        "component2",
        "component3",
        "copy",
        "equals",
        "",
        "other",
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
.field private final code:Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$ErrorCode;

.field private final description:Ljava/lang/String;

.field private final extErrorCode:J


# direct methods
.method public constructor <init>(Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$ErrorCode;Ljava/lang/String;J)V
    .locals 1

    .line 1
    const-string v0, "code"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;->code:Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$ErrorCode;

    .line 10
    .line 11
    iput-object p2, p0, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;->description:Ljava/lang/String;

    .line 12
    .line 13
    iput-wide p3, p0, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;->extErrorCode:J

    .line 14
    .line 15
    return-void
.end method

.method public static synthetic copy$default(Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$ErrorCode;Ljava/lang/String;JILjava/lang/Object;)Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;
    .locals 0

    .line 1
    and-int/lit8 p6, p5, 0x1

    .line 2
    .line 3
    if-eqz p6, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;->code:Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$ErrorCode;

    .line 6
    .line 7
    :cond_0
    and-int/lit8 p6, p5, 0x2

    .line 8
    .line 9
    if-eqz p6, :cond_1

    .line 10
    .line 11
    iget-object p2, p0, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;->description:Ljava/lang/String;

    .line 12
    .line 13
    :cond_1
    and-int/lit8 p5, p5, 0x4

    .line 14
    .line 15
    if-eqz p5, :cond_2

    .line 16
    .line 17
    iget-wide p3, p0, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;->extErrorCode:J

    .line 18
    .line 19
    :cond_2
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;->copy(Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$ErrorCode;Ljava/lang/String;J)Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0
.end method


# virtual methods
.method public final component1()Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$ErrorCode;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;->code:Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$ErrorCode;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component2()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;->description:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component3()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;->extErrorCode:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final copy(Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$ErrorCode;Ljava/lang/String;J)Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;
    .locals 0

    .line 1
    const-string p0, "code"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p0, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;

    .line 7
    .line 8
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;-><init>(Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$ErrorCode;Ljava/lang/String;J)V

    .line 9
    .line 10
    .line 11
    return-object p0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 5

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;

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
    check-cast p1, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;

    .line 12
    .line 13
    iget-object v1, p0, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;->code:Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$ErrorCode;

    .line 14
    .line 15
    iget-object v3, p1, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;->code:Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$ErrorCode;

    .line 16
    .line 17
    if-eq v1, v3, :cond_2

    .line 18
    .line 19
    return v2

    .line 20
    :cond_2
    iget-object v1, p0, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;->description:Ljava/lang/String;

    .line 21
    .line 22
    iget-object v3, p1, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;->description:Ljava/lang/String;

    .line 23
    .line 24
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-nez v1, :cond_3

    .line 29
    .line 30
    return v2

    .line 31
    :cond_3
    iget-wide v3, p0, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;->extErrorCode:J

    .line 32
    .line 33
    iget-wide p0, p1, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;->extErrorCode:J

    .line 34
    .line 35
    cmp-long p0, v3, p0

    .line 36
    .line 37
    if-eqz p0, :cond_4

    .line 38
    .line 39
    return v2

    .line 40
    :cond_4
    return v0
.end method

.method public final getCode()Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$ErrorCode;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;->code:Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$ErrorCode;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getDescription()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;->description:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getExtErrorCode()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;->extErrorCode:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public hashCode()I
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;->code:Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$ErrorCode;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    mul-int/lit8 v0, v0, 0x1f

    .line 8
    .line 9
    iget-object v1, p0, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;->description:Ljava/lang/String;

    .line 10
    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    :goto_0
    add-int/2addr v0, v1

    .line 20
    mul-int/lit8 v0, v0, 0x1f

    .line 21
    .line 22
    iget-wide v1, p0, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;->extErrorCode:J

    .line 23
    .line 24
    invoke-static {v1, v2}, Ljava/lang/Long;->hashCode(J)I

    .line 25
    .line 26
    .line 27
    move-result p0

    .line 28
    add-int/2addr p0, v0

    .line 29
    return p0
.end method

.method public toString()Ljava/lang/String;
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;->code:Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$ErrorCode;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;->description:Ljava/lang/String;

    .line 4
    .line 5
    iget-wide v2, p0, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;->extErrorCode:J

    .line 6
    .line 7
    new-instance p0, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    const-string v4, "StoreErrorCondition(code="

    .line 10
    .line 11
    invoke-direct {p0, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    const-string v0, ", description="

    .line 18
    .line 19
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    const-string v0, ", extErrorCode="

    .line 26
    .line 27
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string v0, ")"

    .line 31
    .line 32
    invoke-static {v2, v3, v0, p0}, LF9/k;->b(JLjava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    return-object p0
.end method
