.class final Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$AlphaAnimation;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "AlphaAnimation"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0007\u0008\u0082\u0008\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0010\u0010\u0008\u001a\u00020\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0010\u0010\u000c\u001a\u00020\u0004H\u00c6\u0003\u00a2\u0006\u0004\u0008\n\u0010\u000bJ$\u0010\u000f\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u0004H\u00c6\u0001\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0010\u0010\u0011\u001a\u00020\u0010H\u00d6\u0001\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013H\u00d6\u0001\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\u0008\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003\u00a2\u0006\u0004\u0008\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u001a\u001a\u0004\u0008\u001b\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0005\u0010\u001c\u001a\u0004\u0008\u001d\u0010\u000b\u00a8\u0006\u001e"
    }
    d2 = {
        "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$AlphaAnimation;",
        "",
        "",
        "alpha",
        "LHj/a;",
        "time",
        "<init>",
        "(DJLkotlin/jvm/internal/g;)V",
        "component1",
        "()D",
        "component2-UwyO8pc",
        "()J",
        "component2",
        "copy-HG0u8IE",
        "(DJ)Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$AlphaAnimation;",
        "copy",
        "",
        "toString",
        "()Ljava/lang/String;",
        "",
        "hashCode",
        "()I",
        "other",
        "",
        "equals",
        "(Ljava/lang/Object;)Z",
        "D",
        "getAlpha",
        "J",
        "getTime-UwyO8pc",
        "AMSUIKit_release"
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
.field private final alpha:D

.field private final time:J


# direct methods
.method private constructor <init>(DJ)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-wide p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$AlphaAnimation;->alpha:D

    iput-wide p3, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$AlphaAnimation;->time:J

    return-void
.end method

.method public synthetic constructor <init>(DJLkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$AlphaAnimation;-><init>(DJ)V

    return-void
.end method

.method public static synthetic copy-HG0u8IE$default(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$AlphaAnimation;DJILjava/lang/Object;)Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$AlphaAnimation;
    .locals 0

    .line 1
    and-int/lit8 p6, p5, 0x1

    .line 2
    .line 3
    if-eqz p6, :cond_0

    .line 4
    .line 5
    iget-wide p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$AlphaAnimation;->alpha:D

    .line 6
    .line 7
    :cond_0
    and-int/lit8 p5, p5, 0x2

    .line 8
    .line 9
    if-eqz p5, :cond_1

    .line 10
    .line 11
    iget-wide p3, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$AlphaAnimation;->time:J

    .line 12
    .line 13
    :cond_1
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$AlphaAnimation;->copy-HG0u8IE(DJ)Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$AlphaAnimation;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method


# virtual methods
.method public final component1()D
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$AlphaAnimation;->alpha:D

    .line 2
    .line 3
    return-wide v0
.end method

.method public final component2-UwyO8pc()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$AlphaAnimation;->time:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final copy-HG0u8IE(DJ)Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$AlphaAnimation;
    .locals 6

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$AlphaAnimation;

    .line 2
    .line 3
    const/4 v5, 0x0

    .line 4
    move-wide v1, p1

    .line 5
    move-wide v3, p3

    .line 6
    invoke-direct/range {v0 .. v5}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$AlphaAnimation;-><init>(DJLkotlin/jvm/internal/g;)V

    .line 7
    .line 8
    .line 9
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
    instance-of v1, p1, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$AlphaAnimation;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_1
    check-cast p1, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$AlphaAnimation;

    .line 12
    .line 13
    iget-wide v3, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$AlphaAnimation;->alpha:D

    .line 14
    .line 15
    iget-wide v5, p1, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$AlphaAnimation;->alpha:D

    .line 16
    .line 17
    invoke-static {v3, v4, v5, v6}, Ljava/lang/Double;->compare(DD)I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_2

    .line 22
    .line 23
    :goto_0
    return v2

    .line 24
    :cond_2
    iget-wide v3, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$AlphaAnimation;->time:J

    .line 25
    .line 26
    iget-wide p0, p1, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$AlphaAnimation;->time:J

    .line 27
    .line 28
    sget v1, LHj/a;->d:I

    .line 29
    .line 30
    cmp-long p0, v3, p0

    .line 31
    .line 32
    if-nez p0, :cond_3

    .line 33
    .line 34
    return v0

    .line 35
    :cond_3
    return v2
.end method

.method public final getAlpha()D
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$AlphaAnimation;->alpha:D

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getTime-UwyO8pc()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$AlphaAnimation;->time:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public hashCode()I
    .locals 3

    .line 1
    iget-wide v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$AlphaAnimation;->alpha:D

    .line 2
    .line 3
    invoke-static {v0, v1}, Ljava/lang/Double;->hashCode(D)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    mul-int/lit8 v0, v0, 0x1f

    .line 8
    .line 9
    iget-wide v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$AlphaAnimation;->time:J

    .line 10
    .line 11
    sget p0, LHj/a;->d:I

    .line 12
    .line 13
    invoke-static {v1, v2}, Ljava/lang/Long;->hashCode(J)I

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    add-int/2addr p0, v0

    .line 18
    return p0
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "AlphaAnimation(alpha="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-wide v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$AlphaAnimation;->alpha:D

    .line 9
    .line 10
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, ", time="

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget-wide v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$AlphaAnimation;->time:J

    .line 19
    .line 20
    invoke-static {v1, v2}, LHj/a;->u(J)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    const/16 p0, 0x29

    .line 28
    .line 29
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    return-object p0
.end method
