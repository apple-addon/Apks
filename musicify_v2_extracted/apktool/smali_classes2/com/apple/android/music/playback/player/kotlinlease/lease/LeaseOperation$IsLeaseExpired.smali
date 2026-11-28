.class public final Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$IsLeaseExpired;
.super Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "IsLeaseExpired"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0007\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0006\u0008\u0086\u0008\u0018\u00002\u00020\u0001B\u0015\u0012\u000c\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0016\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J \u0010\t\u001a\u00020\u00002\u000e\u0008\u0002\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u0002H\u00c6\u0001\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0010\u0010\u000c\u001a\u00020\u000bH\u00d6\u0001\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eH\u00d6\u0001\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00032\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u00d6\u0003\u00a2\u0006\u0004\u0008\u0013\u0010\u0014R\u001d\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0004\u0010\u0015\u001a\u0004\u0008\u0016\u0010\u0008\u00a8\u0006\u0017"
    }
    d2 = {
        "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$IsLeaseExpired;",
        "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation;",
        "LNj/r;",
        "",
        "result",
        "<init>",
        "(LNj/r;)V",
        "component1",
        "()LNj/r;",
        "copy",
        "(LNj/r;)Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$IsLeaseExpired;",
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
.method public constructor <init>(LNj/r;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LNj/r<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "result"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation;-><init>(Lkotlin/jvm/internal/g;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$IsLeaseExpired;->result:LNj/r;

    .line 11
    .line 12
    return-void
.end method

.method public static synthetic copy$default(Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$IsLeaseExpired;LNj/r;ILjava/lang/Object;)Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$IsLeaseExpired;
    .locals 0

    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$IsLeaseExpired;->result:LNj/r;

    .line 6
    .line 7
    :cond_0
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$IsLeaseExpired;->copy(LNj/r;)Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$IsLeaseExpired;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method


# virtual methods
.method public final component1()LNj/r;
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
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$IsLeaseExpired;->result:LNj/r;

    .line 2
    .line 3
    return-object p0
.end method

.method public final copy(LNj/r;)Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$IsLeaseExpired;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LNj/r<",
            "Ljava/lang/Boolean;",
            ">;)",
            "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$IsLeaseExpired;"
        }
    .end annotation

    .line 1
    const-string p0, "result"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$IsLeaseExpired;

    .line 7
    .line 8
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$IsLeaseExpired;-><init>(LNj/r;)V

    .line 9
    .line 10
    .line 11
    return-object p0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$IsLeaseExpired;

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
    check-cast p1, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$IsLeaseExpired;

    .line 12
    .line 13
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$IsLeaseExpired;->result:LNj/r;

    .line 14
    .line 15
    iget-object p1, p1, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$IsLeaseExpired;->result:LNj/r;

    .line 16
    .line 17
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    if-nez p0, :cond_2

    .line 22
    .line 23
    return v2

    .line 24
    :cond_2
    return v0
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
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$IsLeaseExpired;->result:LNj/r;

    .line 2
    .line 3
    return-object p0
.end method

.method public hashCode()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$IsLeaseExpired;->result:LNj/r;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$IsLeaseExpired;->result:LNj/r;

    .line 2
    .line 3
    new-instance v0, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    const-string v1, "IsLeaseExpired(result="

    .line 6
    .line 7
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string p0, ")"

    .line 14
    .line 15
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method
