.class public final Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestLease;
.super Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "RequestLease"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0008\u0008\u0086\u0008\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000c\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00020\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0010\u0010\u0008\u001a\u00020\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0016\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\u00020\u0004H\u00c6\u0003\u00a2\u0006\u0004\u0008\n\u0010\u000bJ*\u0010\u000c\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u000e\u0008\u0002\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00020\u00020\u0004H\u00c6\u0001\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eH\u00d6\u0001\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011H\u00d6\u0001\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00022\u0008\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u00d6\u0003\u00a2\u0006\u0004\u0008\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u0018\u001a\u0004\u0008\u0019\u0010\tR\u001d\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00020\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0005\u0010\u001a\u001a\u0004\u0008\u001b\u0010\u000b\u00a8\u0006\u001c"
    }
    d2 = {
        "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestLease;",
        "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation;",
        "",
        "forceLeaseAcquisition",
        "LNj/r;",
        "result",
        "<init>",
        "(ZLNj/r;)V",
        "component1",
        "()Z",
        "component2",
        "()LNj/r;",
        "copy",
        "(ZLNj/r;)Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestLease;",
        "",
        "toString",
        "()Ljava/lang/String;",
        "",
        "hashCode",
        "()I",
        "",
        "other",
        "equals",
        "(Ljava/lang/Object;)Z",
        "Z",
        "getForceLeaseAcquisition",
        "LNj/r;",
        "getResult",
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
.field private final forceLeaseAcquisition:Z

.field private final result:LNj/r;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LNj/r<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(ZLNj/r;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "LNj/r<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "result"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation;-><init>(Lkotlin/jvm/internal/g;)V

    .line 8
    .line 9
    .line 10
    iput-boolean p1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestLease;->forceLeaseAcquisition:Z

    .line 11
    .line 12
    iput-object p2, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestLease;->result:LNj/r;

    .line 13
    .line 14
    return-void
.end method

.method public static synthetic copy$default(Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestLease;ZLNj/r;ILjava/lang/Object;)Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestLease;
    .locals 0

    .line 1
    and-int/lit8 p4, p3, 0x1

    .line 2
    .line 3
    if-eqz p4, :cond_0

    .line 4
    .line 5
    iget-boolean p1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestLease;->forceLeaseAcquisition:Z

    .line 6
    .line 7
    :cond_0
    and-int/lit8 p3, p3, 0x2

    .line 8
    .line 9
    if-eqz p3, :cond_1

    .line 10
    .line 11
    iget-object p2, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestLease;->result:LNj/r;

    .line 12
    .line 13
    :cond_1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestLease;->copy(ZLNj/r;)Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestLease;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method


# virtual methods
.method public final component1()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestLease;->forceLeaseAcquisition:Z

    .line 2
    .line 3
    return p0
.end method

.method public final component2()LNj/r;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LNj/r<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestLease;->result:LNj/r;

    .line 2
    .line 3
    return-object p0
.end method

.method public final copy(ZLNj/r;)Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestLease;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "LNj/r<",
            "Ljava/lang/Boolean;",
            ">;)",
            "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestLease;"
        }
    .end annotation

    .line 1
    const-string p0, "result"

    .line 2
    .line 3
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestLease;

    .line 7
    .line 8
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestLease;-><init>(ZLNj/r;)V

    .line 9
    .line 10
    .line 11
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
    instance-of v1, p1, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestLease;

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
    check-cast p1, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestLease;

    .line 12
    .line 13
    iget-boolean v1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestLease;->forceLeaseAcquisition:Z

    .line 14
    .line 15
    iget-boolean v3, p1, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestLease;->forceLeaseAcquisition:Z

    .line 16
    .line 17
    if-eq v1, v3, :cond_2

    .line 18
    .line 19
    return v2

    .line 20
    :cond_2
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestLease;->result:LNj/r;

    .line 21
    .line 22
    iget-object p1, p1, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestLease;->result:LNj/r;

    .line 23
    .line 24
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result p0

    .line 28
    if-nez p0, :cond_3

    .line 29
    .line 30
    return v2

    .line 31
    :cond_3
    return v0
.end method

.method public final getForceLeaseAcquisition()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestLease;->forceLeaseAcquisition:Z

    .line 2
    .line 3
    return p0
.end method

.method public final getResult()LNj/r;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LNj/r<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestLease;->result:LNj/r;

    .line 2
    .line 3
    return-object p0
.end method

.method public hashCode()I
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestLease;->forceLeaseAcquisition:Z

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Boolean;->hashCode(Z)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    mul-int/lit8 v0, v0, 0x1f

    .line 8
    .line 9
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestLease;->result:LNj/r;

    .line 10
    .line 11
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    add-int/2addr p0, v0

    .line 16
    return p0
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestLease;->forceLeaseAcquisition:Z

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestLease;->result:LNj/r;

    .line 4
    .line 5
    new-instance v1, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    const-string v2, "RequestLease(forceLeaseAcquisition="

    .line 8
    .line 9
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    const-string v0, ", result="

    .line 16
    .line 17
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string p0, ")"

    .line 24
    .line 25
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    return-object p0
.end method
