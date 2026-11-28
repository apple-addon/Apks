.class public final Lcom/apple/android/music/storeapi/modelprivate/FpdiConfig;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0014\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\u0008\u0086\u0008\u0018\u00002\u00020\u0001B9\u0012\u0008\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000c\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u0007\u0012\u000e\u0010\u0008\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\u000fJ\u0014\u0010\u0019\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u0007H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0012J\u0016\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0015JH\u0010\u001b\u001a\u00020\u00002\n\u0008\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\u0008\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u000e\u0008\u0002\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u00072\u0010\u0008\u0002\u0010\u0008\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007H\u00c6\u0001\u00a2\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u001e2\u0008\u0010\u001f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010 \u001a\u00020!H\u00d6\u0001J\t\u0010\"\u001a\u00020\u0003H\u00d6\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000c\u0010\rR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004\u00a2\u0006\n\n\u0002\u0010\u0010\u001a\u0004\u0008\u000e\u0010\u000fR\u0019\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u0007\u00a2\u0006\n\n\u0002\u0010\u0013\u001a\u0004\u0008\u0011\u0010\u0012R \u0010\u0008\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00078\u0006X\u0087\u0004\u00a2\u0006\n\n\u0002\u0010\u0016\u001a\u0004\u0008\u0014\u0010\u0015\u00a8\u0006#"
    }
    d2 = {
        "Lcom/apple/android/music/storeapi/modelprivate/FpdiConfig;",
        "",
        "hashAlgo",
        "",
        "sessionDuration",
        "",
        "order",
        "",
        "signedActions",
        "Lcom/apple/android/music/storeapi/modelprivate/SignedAction;",
        "<init>",
        "(Ljava/lang/String;Ljava/lang/Long;[Ljava/lang/String;[Lcom/apple/android/music/storeapi/modelprivate/SignedAction;)V",
        "getHashAlgo",
        "()Ljava/lang/String;",
        "getSessionDuration",
        "()Ljava/lang/Long;",
        "Ljava/lang/Long;",
        "getOrder",
        "()[Ljava/lang/String;",
        "[Ljava/lang/String;",
        "getSignedActions",
        "()[Lcom/apple/android/music/storeapi/modelprivate/SignedAction;",
        "[Lcom/apple/android/music/storeapi/modelprivate/SignedAction;",
        "component1",
        "component2",
        "component3",
        "component4",
        "copy",
        "(Ljava/lang/String;Ljava/lang/Long;[Ljava/lang/String;[Lcom/apple/android/music/storeapi/modelprivate/SignedAction;)Lcom/apple/android/music/storeapi/modelprivate/FpdiConfig;",
        "equals",
        "",
        "other",
        "hashCode",
        "",
        "toString",
        "StoreApi_musicRelease"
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
.field private final hashAlgo:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "hash-algo"
    .end annotation
.end field

.field private final order:[Ljava/lang/String;

.field private final sessionDuration:Ljava/lang/Long;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "session-duration"
    .end annotation
.end field

.field private final signedActions:[Lcom/apple/android/music/storeapi/modelprivate/SignedAction;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "signed-actions"
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/Long;[Ljava/lang/String;[Lcom/apple/android/music/storeapi/modelprivate/SignedAction;)V
    .locals 1

    .line 1
    const-string v0, "order"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/apple/android/music/storeapi/modelprivate/FpdiConfig;->hashAlgo:Ljava/lang/String;

    .line 10
    .line 11
    iput-object p2, p0, Lcom/apple/android/music/storeapi/modelprivate/FpdiConfig;->sessionDuration:Ljava/lang/Long;

    .line 12
    .line 13
    iput-object p3, p0, Lcom/apple/android/music/storeapi/modelprivate/FpdiConfig;->order:[Ljava/lang/String;

    .line 14
    .line 15
    iput-object p4, p0, Lcom/apple/android/music/storeapi/modelprivate/FpdiConfig;->signedActions:[Lcom/apple/android/music/storeapi/modelprivate/SignedAction;

    .line 16
    .line 17
    return-void
.end method

.method public static synthetic copy$default(Lcom/apple/android/music/storeapi/modelprivate/FpdiConfig;Ljava/lang/String;Ljava/lang/Long;[Ljava/lang/String;[Lcom/apple/android/music/storeapi/modelprivate/SignedAction;ILjava/lang/Object;)Lcom/apple/android/music/storeapi/modelprivate/FpdiConfig;
    .locals 0

    .line 1
    and-int/lit8 p6, p5, 0x1

    .line 2
    .line 3
    if-eqz p6, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, Lcom/apple/android/music/storeapi/modelprivate/FpdiConfig;->hashAlgo:Ljava/lang/String;

    .line 6
    .line 7
    :cond_0
    and-int/lit8 p6, p5, 0x2

    .line 8
    .line 9
    if-eqz p6, :cond_1

    .line 10
    .line 11
    iget-object p2, p0, Lcom/apple/android/music/storeapi/modelprivate/FpdiConfig;->sessionDuration:Ljava/lang/Long;

    .line 12
    .line 13
    :cond_1
    and-int/lit8 p6, p5, 0x4

    .line 14
    .line 15
    if-eqz p6, :cond_2

    .line 16
    .line 17
    iget-object p3, p0, Lcom/apple/android/music/storeapi/modelprivate/FpdiConfig;->order:[Ljava/lang/String;

    .line 18
    .line 19
    :cond_2
    and-int/lit8 p5, p5, 0x8

    .line 20
    .line 21
    if-eqz p5, :cond_3

    .line 22
    .line 23
    iget-object p4, p0, Lcom/apple/android/music/storeapi/modelprivate/FpdiConfig;->signedActions:[Lcom/apple/android/music/storeapi/modelprivate/SignedAction;

    .line 24
    .line 25
    :cond_3
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/apple/android/music/storeapi/modelprivate/FpdiConfig;->copy(Ljava/lang/String;Ljava/lang/Long;[Ljava/lang/String;[Lcom/apple/android/music/storeapi/modelprivate/SignedAction;)Lcom/apple/android/music/storeapi/modelprivate/FpdiConfig;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    return-object p0
.end method


# virtual methods
.method public final component1()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/modelprivate/FpdiConfig;->hashAlgo:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component2()Ljava/lang/Long;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/modelprivate/FpdiConfig;->sessionDuration:Ljava/lang/Long;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component3()[Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/modelprivate/FpdiConfig;->order:[Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component4()[Lcom/apple/android/music/storeapi/modelprivate/SignedAction;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/modelprivate/FpdiConfig;->signedActions:[Lcom/apple/android/music/storeapi/modelprivate/SignedAction;

    .line 2
    .line 3
    return-object p0
.end method

.method public final copy(Ljava/lang/String;Ljava/lang/Long;[Ljava/lang/String;[Lcom/apple/android/music/storeapi/modelprivate/SignedAction;)Lcom/apple/android/music/storeapi/modelprivate/FpdiConfig;
    .locals 0

    .line 1
    const-string p0, "order"

    .line 2
    .line 3
    invoke-static {p3, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p0, Lcom/apple/android/music/storeapi/modelprivate/FpdiConfig;

    .line 7
    .line 8
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/apple/android/music/storeapi/modelprivate/FpdiConfig;-><init>(Ljava/lang/String;Ljava/lang/Long;[Ljava/lang/String;[Lcom/apple/android/music/storeapi/modelprivate/SignedAction;)V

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
    instance-of v1, p1, Lcom/apple/android/music/storeapi/modelprivate/FpdiConfig;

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
    check-cast p1, Lcom/apple/android/music/storeapi/modelprivate/FpdiConfig;

    .line 12
    .line 13
    iget-object v1, p0, Lcom/apple/android/music/storeapi/modelprivate/FpdiConfig;->hashAlgo:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v3, p1, Lcom/apple/android/music/storeapi/modelprivate/FpdiConfig;->hashAlgo:Ljava/lang/String;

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
    iget-object v1, p0, Lcom/apple/android/music/storeapi/modelprivate/FpdiConfig;->sessionDuration:Ljava/lang/Long;

    .line 25
    .line 26
    iget-object v3, p1, Lcom/apple/android/music/storeapi/modelprivate/FpdiConfig;->sessionDuration:Ljava/lang/Long;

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
    iget-object v1, p0, Lcom/apple/android/music/storeapi/modelprivate/FpdiConfig;->order:[Ljava/lang/String;

    .line 36
    .line 37
    iget-object v3, p1, Lcom/apple/android/music/storeapi/modelprivate/FpdiConfig;->order:[Ljava/lang/String;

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
    iget-object p0, p0, Lcom/apple/android/music/storeapi/modelprivate/FpdiConfig;->signedActions:[Lcom/apple/android/music/storeapi/modelprivate/SignedAction;

    .line 47
    .line 48
    iget-object p1, p1, Lcom/apple/android/music/storeapi/modelprivate/FpdiConfig;->signedActions:[Lcom/apple/android/music/storeapi/modelprivate/SignedAction;

    .line 49
    .line 50
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result p0

    .line 54
    if-nez p0, :cond_5

    .line 55
    .line 56
    return v2

    .line 57
    :cond_5
    return v0
.end method

.method public final getHashAlgo()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/modelprivate/FpdiConfig;->hashAlgo:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getOrder()[Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/modelprivate/FpdiConfig;->order:[Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSessionDuration()Ljava/lang/Long;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/modelprivate/FpdiConfig;->sessionDuration:Ljava/lang/Long;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSignedActions()[Lcom/apple/android/music/storeapi/modelprivate/SignedAction;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/modelprivate/FpdiConfig;->signedActions:[Lcom/apple/android/music/storeapi/modelprivate/SignedAction;

    .line 2
    .line 3
    return-object p0
.end method

.method public hashCode()I
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/storeapi/modelprivate/FpdiConfig;->hashAlgo:Ljava/lang/String;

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
    mul-int/lit8 v0, v0, 0x1f

    .line 13
    .line 14
    iget-object v2, p0, Lcom/apple/android/music/storeapi/modelprivate/FpdiConfig;->sessionDuration:Ljava/lang/Long;

    .line 15
    .line 16
    if-nez v2, :cond_1

    .line 17
    .line 18
    move v2, v1

    .line 19
    goto :goto_1

    .line 20
    :cond_1
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    :goto_1
    add-int/2addr v0, v2

    .line 25
    mul-int/lit8 v0, v0, 0x1f

    .line 26
    .line 27
    iget-object v2, p0, Lcom/apple/android/music/storeapi/modelprivate/FpdiConfig;->order:[Ljava/lang/String;

    .line 28
    .line 29
    invoke-static {v2}, Ljava/util/Arrays;->hashCode([Ljava/lang/Object;)I

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    add-int/2addr v0, v2

    .line 34
    mul-int/lit8 v0, v0, 0x1f

    .line 35
    .line 36
    iget-object p0, p0, Lcom/apple/android/music/storeapi/modelprivate/FpdiConfig;->signedActions:[Lcom/apple/android/music/storeapi/modelprivate/SignedAction;

    .line 37
    .line 38
    if-nez p0, :cond_2

    .line 39
    .line 40
    goto :goto_2

    .line 41
    :cond_2
    invoke-static {p0}, Ljava/util/Arrays;->hashCode([Ljava/lang/Object;)I

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    :goto_2
    add-int/2addr v0, v1

    .line 46
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/storeapi/modelprivate/FpdiConfig;->hashAlgo:Ljava/lang/String;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/storeapi/modelprivate/FpdiConfig;->sessionDuration:Ljava/lang/Long;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/storeapi/modelprivate/FpdiConfig;->order:[Ljava/lang/String;

    .line 6
    .line 7
    invoke-static {v2}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    iget-object p0, p0, Lcom/apple/android/music/storeapi/modelprivate/FpdiConfig;->signedActions:[Lcom/apple/android/music/storeapi/modelprivate/SignedAction;

    .line 12
    .line 13
    invoke-static {p0}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    new-instance v3, Ljava/lang/StringBuilder;

    .line 18
    .line 19
    const-string v4, "FpdiConfig(hashAlgo="

    .line 20
    .line 21
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    const-string v0, ", sessionDuration="

    .line 28
    .line 29
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    const-string v0, ", order="

    .line 36
    .line 37
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    const-string v0, ", signedActions="

    .line 41
    .line 42
    const-string v1, ")"

    .line 43
    .line 44
    invoke-static {v3, v2, v0, p0, v1}, LI3/d;->e(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    return-object p0
.end method
