.class public final Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0007\u0008\u0086\u0008\u0018\u00002\u00020\u0001B\u001b\u0012\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0012\u0010\u0008\u001a\u0004\u0018\u00010\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004H\u00c6\u0003\u00a2\u0006\u0004\u0008\n\u0010\u000bJ(\u0010\u000c\u001a\u00020\u00002\n\u0008\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\u0008\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u00c6\u0001\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eH\u00d6\u0001\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011H\u00d6\u0001\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\u0008\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003\u00a2\u0006\u0004\u0008\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u0018\u001a\u0004\u0008\u0019\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0005\u0010\u001a\u001a\u0004\u0008\u001b\u0010\u000b\u00a8\u0006\u001c"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;",
        "",
        "LKf/b;",
        "accessResult",
        "LKf/g;",
        "ageSignalsResult",
        "<init>",
        "(LKf/b;LKf/g;)V",
        "component1",
        "()LKf/b;",
        "component2",
        "()LKf/g;",
        "copy",
        "(LKf/b;LKf/g;)Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;",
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
        "LKf/b;",
        "getAccessResult",
        "LKf/g;",
        "getAgeSignalsResult",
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
.field private final accessResult:LKf/b;

.field private final ageSignalsResult:LKf/g;


# direct methods
.method public constructor <init>(LKf/b;LKf/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;->accessResult:LKf/b;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;->ageSignalsResult:LKf/g;

    .line 7
    .line 8
    return-void
.end method

.method public static synthetic copy$default(Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;LKf/b;LKf/g;ILjava/lang/Object;)Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;
    .locals 0

    .line 1
    and-int/lit8 p4, p3, 0x1

    .line 2
    .line 3
    if-eqz p4, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;->accessResult:LKf/b;

    .line 6
    .line 7
    :cond_0
    and-int/lit8 p3, p3, 0x2

    .line 8
    .line 9
    if-eqz p3, :cond_1

    .line 10
    .line 11
    iget-object p2, p0, Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;->ageSignalsResult:LKf/g;

    .line 12
    .line 13
    :cond_1
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;->copy(LKf/b;LKf/g;)Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method


# virtual methods
.method public final component1()LKf/b;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;->accessResult:LKf/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component2()LKf/g;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;->ageSignalsResult:LKf/g;

    .line 2
    .line 3
    return-object p0
.end method

.method public final copy(LKf/b;LKf/g;)Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;
    .locals 0

    .line 1
    new-instance p0, Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;

    .line 2
    .line 3
    invoke-direct {p0, p1, p2}, Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;-><init>(LKf/b;LKf/g;)V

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
    instance-of v1, p1, Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;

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
    check-cast p1, Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;

    .line 12
    .line 13
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;->accessResult:LKf/b;

    .line 14
    .line 15
    iget-object v3, p1, Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;->accessResult:LKf/b;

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
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;->ageSignalsResult:LKf/g;

    .line 25
    .line 26
    iget-object p1, p1, Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;->ageSignalsResult:LKf/g;

    .line 27
    .line 28
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result p0

    .line 32
    if-nez p0, :cond_3

    .line 33
    .line 34
    return v2

    .line 35
    :cond_3
    return v0
.end method

.method public final getAccessResult()LKf/b;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;->accessResult:LKf/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getAgeSignalsResult()LKf/g;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;->ageSignalsResult:LKf/g;

    .line 2
    .line 3
    return-object p0
.end method

.method public hashCode()I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;->accessResult:LKf/b;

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
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    :goto_0
    mul-int/lit8 v0, v0, 0x1f

    .line 13
    .line 14
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;->ageSignalsResult:LKf/g;

    .line 15
    .line 16
    if-nez p0, :cond_1

    .line 17
    .line 18
    goto :goto_1

    .line 19
    :cond_1
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    :goto_1
    add-int/2addr v0, v1

    .line 24
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "GoogleAgeSignals(accessResult="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;->accessResult:LKf/b;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, ", ageSignalsResult="

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;->ageSignalsResult:LKf/g;

    .line 19
    .line 20
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const/16 p0, 0x29

    .line 24
    .line 25
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    return-object p0
.end method
