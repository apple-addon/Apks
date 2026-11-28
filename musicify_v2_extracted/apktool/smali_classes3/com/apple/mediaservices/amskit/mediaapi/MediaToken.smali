.class public final Lcom/apple/mediaservices/amskit/mediaapi/MediaToken;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\u0008\u0002\n\u0002\u0010\u0006\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0010\u000b\n\u0002\u0008\u000b\n\u0002\u0010\u0008\n\u0002\u0008\u0002\u0008\u0086\u0008\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0008\u0012\u0006\u0010\t\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\n\u0010\u000bB\u0019\u0008\u0016\u0012\u0006\u0010\u000c\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u00a2\u0006\u0004\u0008\n\u0010\u0010J\u000e\u0010\u0019\u001a\u00020\u00082\u0006\u0010\u001a\u001a\u00020\u0005J\u000e\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0005J\u000e\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0005J\t\u0010\u001f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010 \u001a\u00020\u0005H\u00c6\u0003J\t\u0010!\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\"\u001a\u00020\u0008H\u00c6\u0003J\t\u0010#\u001a\u00020\u0005H\u00c6\u0003J;\u0010$\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0002\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00052\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00052\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00082\u0008\u0008\u0002\u0010\t\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010%\u001a\u00020\u001c2\u0008\u0010&\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\'\u001a\u00020(H\u00d6\u0001J\t\u0010)\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0015\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0008\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0016\u0010\u0017R\u0011\u0010\t\u001a\u00020\u0005\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0018\u0010\u0014\u00a8\u0006*"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/mediaapi/MediaToken;",
        "",
        "token",
        "",
        "issueDate",
        "",
        "expiryDate",
        "refreshPercentage",
        "",
        "refreshTime",
        "<init>",
        "(Ljava/lang/String;JJDJ)V",
        "mediaToken",
        "Lcom/apple/mediaservices/amskit/bindings/MediaToken;",
        "properties",
        "Lcom/apple/mediaservices/amskit/bindings/MediaTokenRefreshProperties;",
        "(Lcom/apple/mediaservices/amskit/bindings/MediaToken;Lcom/apple/mediaservices/amskit/bindings/MediaTokenRefreshProperties;)V",
        "getToken",
        "()Ljava/lang/String;",
        "getIssueDate",
        "()J",
        "getExpiryDate",
        "getRefreshPercentage",
        "()D",
        "getRefreshTime",
        "lifetimeRemaining",
        "currentTime",
        "isExpiring",
        "",
        "now",
        "hasExpired",
        "component1",
        "component2",
        "component3",
        "component4",
        "component5",
        "copy",
        "equals",
        "other",
        "hashCode",
        "",
        "toString",
        "AMSKit_fullRelease"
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
.field private final expiryDate:J

.field private final issueDate:J

.field private final refreshPercentage:D

.field private final refreshTime:J

.field private final token:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/MediaToken;Lcom/apple/mediaservices/amskit/bindings/MediaTokenRefreshProperties;)V
    .locals 11

    const-string v0, "mediaToken"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "properties"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/MediaToken;->tokenString()Lorg/bytedeco/javacpp/BytePointer;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Lorg/bytedeco/javacpp/BytePointer;->getString()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_1

    :cond_0
    :goto_0
    move-object v2, v0

    goto :goto_2

    :cond_1
    :goto_1
    const-string v0, ""

    goto :goto_0

    .line 8
    :goto_2
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/MediaToken;->getIssueDate()Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;

    move-result-object v0

    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;->toSeconds()J

    move-result-wide v3

    .line 9
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/MediaToken;->getExpiryDate()Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;

    move-result-object p1

    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;->toSeconds()J

    move-result-wide v5

    .line 10
    invoke-virtual {p2}, Lcom/apple/mediaservices/amskit/bindings/MediaTokenRefreshProperties;->refreshPercentage()D

    move-result-wide v7

    .line 11
    invoke-virtual {p2}, Lcom/apple/mediaservices/amskit/bindings/MediaTokenRefreshProperties;->refreshTime()Lcom/apple/mediaservices/amskit/bindings/Chrono$FloatSec;

    move-result-object p1

    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/Chrono$FloatSec;->toSeconds()J

    move-result-wide v9

    move-object v1, p0

    .line 12
    invoke-direct/range {v1 .. v10}, Lcom/apple/mediaservices/amskit/mediaapi/MediaToken;-><init>(Ljava/lang/String;JJDJ)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;JJDJ)V
    .locals 1

    const-string v0, "token"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/mediaapi/MediaToken;->token:Ljava/lang/String;

    .line 3
    iput-wide p2, p0, Lcom/apple/mediaservices/amskit/mediaapi/MediaToken;->issueDate:J

    .line 4
    iput-wide p4, p0, Lcom/apple/mediaservices/amskit/mediaapi/MediaToken;->expiryDate:J

    .line 5
    iput-wide p6, p0, Lcom/apple/mediaservices/amskit/mediaapi/MediaToken;->refreshPercentage:D

    .line 6
    iput-wide p8, p0, Lcom/apple/mediaservices/amskit/mediaapi/MediaToken;->refreshTime:J

    return-void
.end method

.method public static synthetic copy$default(Lcom/apple/mediaservices/amskit/mediaapi/MediaToken;Ljava/lang/String;JJDJILjava/lang/Object;)Lcom/apple/mediaservices/amskit/mediaapi/MediaToken;
    .locals 0

    .line 1
    and-int/lit8 p11, p10, 0x1

    .line 2
    .line 3
    if-eqz p11, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, Lcom/apple/mediaservices/amskit/mediaapi/MediaToken;->token:Ljava/lang/String;

    .line 6
    .line 7
    :cond_0
    and-int/lit8 p11, p10, 0x2

    .line 8
    .line 9
    if-eqz p11, :cond_1

    .line 10
    .line 11
    iget-wide p2, p0, Lcom/apple/mediaservices/amskit/mediaapi/MediaToken;->issueDate:J

    .line 12
    .line 13
    :cond_1
    and-int/lit8 p11, p10, 0x4

    .line 14
    .line 15
    if-eqz p11, :cond_2

    .line 16
    .line 17
    iget-wide p4, p0, Lcom/apple/mediaservices/amskit/mediaapi/MediaToken;->expiryDate:J

    .line 18
    .line 19
    :cond_2
    and-int/lit8 p11, p10, 0x8

    .line 20
    .line 21
    if-eqz p11, :cond_3

    .line 22
    .line 23
    iget-wide p6, p0, Lcom/apple/mediaservices/amskit/mediaapi/MediaToken;->refreshPercentage:D

    .line 24
    .line 25
    :cond_3
    and-int/lit8 p10, p10, 0x10

    .line 26
    .line 27
    if-eqz p10, :cond_4

    .line 28
    .line 29
    iget-wide p8, p0, Lcom/apple/mediaservices/amskit/mediaapi/MediaToken;->refreshTime:J

    .line 30
    .line 31
    :cond_4
    move-wide p10, p8

    .line 32
    move-wide p8, p6

    .line 33
    move-wide p6, p4

    .line 34
    move-wide p4, p2

    .line 35
    move-object p2, p0

    .line 36
    move-object p3, p1

    .line 37
    invoke-virtual/range {p2 .. p11}, Lcom/apple/mediaservices/amskit/mediaapi/MediaToken;->copy(Ljava/lang/String;JJDJ)Lcom/apple/mediaservices/amskit/mediaapi/MediaToken;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    return-object p0
.end method


# virtual methods
.method public final component1()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/mediaapi/MediaToken;->token:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component2()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/mediaservices/amskit/mediaapi/MediaToken;->issueDate:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final component3()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/mediaservices/amskit/mediaapi/MediaToken;->expiryDate:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final component4()D
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/mediaservices/amskit/mediaapi/MediaToken;->refreshPercentage:D

    .line 2
    .line 3
    return-wide v0
.end method

.method public final component5()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/mediaservices/amskit/mediaapi/MediaToken;->refreshTime:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final copy(Ljava/lang/String;JJDJ)Lcom/apple/mediaservices/amskit/mediaapi/MediaToken;
    .locals 10

    .line 1
    const-string p0, "token"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/apple/mediaservices/amskit/mediaapi/MediaToken;

    .line 7
    .line 8
    move-object v1, p1

    .line 9
    move-wide v2, p2

    .line 10
    move-wide v4, p4

    .line 11
    move-wide/from16 v6, p6

    .line 12
    .line 13
    move-wide/from16 v8, p8

    .line 14
    .line 15
    invoke-direct/range {v0 .. v9}, Lcom/apple/mediaservices/amskit/mediaapi/MediaToken;-><init>(Ljava/lang/String;JJDJ)V

    .line 16
    .line 17
    .line 18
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
    instance-of v1, p1, Lcom/apple/mediaservices/amskit/mediaapi/MediaToken;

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
    check-cast p1, Lcom/apple/mediaservices/amskit/mediaapi/MediaToken;

    .line 12
    .line 13
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/mediaapi/MediaToken;->token:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v3, p1, Lcom/apple/mediaservices/amskit/mediaapi/MediaToken;->token:Ljava/lang/String;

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
    iget-wide v3, p0, Lcom/apple/mediaservices/amskit/mediaapi/MediaToken;->issueDate:J

    .line 25
    .line 26
    iget-wide v5, p1, Lcom/apple/mediaservices/amskit/mediaapi/MediaToken;->issueDate:J

    .line 27
    .line 28
    cmp-long v1, v3, v5

    .line 29
    .line 30
    if-eqz v1, :cond_3

    .line 31
    .line 32
    return v2

    .line 33
    :cond_3
    iget-wide v3, p0, Lcom/apple/mediaservices/amskit/mediaapi/MediaToken;->expiryDate:J

    .line 34
    .line 35
    iget-wide v5, p1, Lcom/apple/mediaservices/amskit/mediaapi/MediaToken;->expiryDate:J

    .line 36
    .line 37
    cmp-long v1, v3, v5

    .line 38
    .line 39
    if-eqz v1, :cond_4

    .line 40
    .line 41
    return v2

    .line 42
    :cond_4
    iget-wide v3, p0, Lcom/apple/mediaservices/amskit/mediaapi/MediaToken;->refreshPercentage:D

    .line 43
    .line 44
    iget-wide v5, p1, Lcom/apple/mediaservices/amskit/mediaapi/MediaToken;->refreshPercentage:D

    .line 45
    .line 46
    invoke-static {v3, v4, v5, v6}, Ljava/lang/Double;->compare(DD)I

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    if-eqz v1, :cond_5

    .line 51
    .line 52
    return v2

    .line 53
    :cond_5
    iget-wide v3, p0, Lcom/apple/mediaservices/amskit/mediaapi/MediaToken;->refreshTime:J

    .line 54
    .line 55
    iget-wide p0, p1, Lcom/apple/mediaservices/amskit/mediaapi/MediaToken;->refreshTime:J

    .line 56
    .line 57
    cmp-long p0, v3, p0

    .line 58
    .line 59
    if-eqz p0, :cond_6

    .line 60
    .line 61
    return v2

    .line 62
    :cond_6
    return v0
.end method

.method public final getExpiryDate()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/mediaservices/amskit/mediaapi/MediaToken;->expiryDate:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getIssueDate()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/mediaservices/amskit/mediaapi/MediaToken;->issueDate:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getRefreshPercentage()D
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/mediaservices/amskit/mediaapi/MediaToken;->refreshPercentage:D

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getRefreshTime()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/mediaservices/amskit/mediaapi/MediaToken;->refreshTime:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getToken()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/mediaapi/MediaToken;->token:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final hasExpired(J)Z
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/mediaservices/amskit/mediaapi/MediaToken;->expiryDate:J

    .line 2
    .line 3
    cmp-long p0, p1, v0

    .line 4
    .line 5
    if-ltz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hashCode()I
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/mediaapi/MediaToken;->token:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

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
    iget-wide v2, p0, Lcom/apple/mediaservices/amskit/mediaapi/MediaToken;->issueDate:J

    .line 11
    .line 12
    invoke-static {v0, v1, v2, v3}, LF9/h;->b(IIJ)I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    iget-wide v2, p0, Lcom/apple/mediaservices/amskit/mediaapi/MediaToken;->expiryDate:J

    .line 17
    .line 18
    invoke-static {v0, v1, v2, v3}, LF9/h;->b(IIJ)I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    iget-wide v2, p0, Lcom/apple/mediaservices/amskit/mediaapi/MediaToken;->refreshPercentage:D

    .line 23
    .line 24
    invoke-static {v2, v3}, Ljava/lang/Double;->hashCode(D)I

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    add-int/2addr v2, v0

    .line 29
    mul-int/2addr v2, v1

    .line 30
    iget-wide v0, p0, Lcom/apple/mediaservices/amskit/mediaapi/MediaToken;->refreshTime:J

    .line 31
    .line 32
    invoke-static {v0, v1}, Ljava/lang/Long;->hashCode(J)I

    .line 33
    .line 34
    .line 35
    move-result p0

    .line 36
    add-int/2addr p0, v2

    .line 37
    return p0
.end method

.method public final isExpiring(J)Z
    .locals 6

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/mediaapi/MediaToken;->lifetimeRemaining(J)D

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    iget-wide v2, p0, Lcom/apple/mediaservices/amskit/mediaapi/MediaToken;->refreshPercentage:D

    .line 6
    .line 7
    cmpg-double v0, v0, v2

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    if-gtz v0, :cond_0

    .line 11
    .line 12
    return v1

    .line 13
    :cond_0
    iget-wide v2, p0, Lcom/apple/mediaservices/amskit/mediaapi/MediaToken;->expiryDate:J

    .line 14
    .line 15
    iget-wide v4, p0, Lcom/apple/mediaservices/amskit/mediaapi/MediaToken;->refreshTime:J

    .line 16
    .line 17
    sub-long/2addr v2, v4

    .line 18
    cmp-long p0, v2, p1

    .line 19
    .line 20
    if-gtz p0, :cond_1

    .line 21
    .line 22
    return v1

    .line 23
    :cond_1
    const/4 p0, 0x0

    .line 24
    return p0
.end method

.method public final lifetimeRemaining(J)D
    .locals 4

    .line 1
    iget-wide v0, p0, Lcom/apple/mediaservices/amskit/mediaapi/MediaToken;->issueDate:J

    .line 2
    .line 3
    iget-wide v2, p0, Lcom/apple/mediaservices/amskit/mediaapi/MediaToken;->expiryDate:J

    .line 4
    .line 5
    cmp-long p0, v0, v2

    .line 6
    .line 7
    if-ltz p0, :cond_0

    .line 8
    .line 9
    const-wide/16 p0, 0x0

    .line 10
    .line 11
    return-wide p0

    .line 12
    :cond_0
    sub-long/2addr v2, v0

    .line 13
    long-to-double v2, v2

    .line 14
    sub-long/2addr p1, v0

    .line 15
    long-to-double p0, p1

    .line 16
    div-double/2addr p0, v2

    .line 17
    const-wide/high16 v0, 0x3ff0000000000000L    # 1.0

    .line 18
    .line 19
    sub-double/2addr v0, p0

    .line 20
    return-wide v0
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "MediaToken(token="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/mediaapi/MediaToken;->token:Ljava/lang/String;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, ", issueDate="

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget-wide v1, p0, Lcom/apple/mediaservices/amskit/mediaapi/MediaToken;->issueDate:J

    .line 19
    .line 20
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v1, ", expiryDate="

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    iget-wide v1, p0, Lcom/apple/mediaservices/amskit/mediaapi/MediaToken;->expiryDate:J

    .line 29
    .line 30
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v1, ", refreshPercentage="

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    iget-wide v1, p0, Lcom/apple/mediaservices/amskit/mediaapi/MediaToken;->refreshPercentage:D

    .line 39
    .line 40
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string v1, ", refreshTime="

    .line 44
    .line 45
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    iget-wide v1, p0, Lcom/apple/mediaservices/amskit/mediaapi/MediaToken;->refreshTime:J

    .line 49
    .line 50
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    const/16 p0, 0x29

    .line 54
    .line 55
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    return-object p0
.end method
