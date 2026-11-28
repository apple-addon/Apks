.class public final Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$DrmRequestParameters;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "DrmRequestParameters"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u0012\n\u0002\u0008\u0012\n\u0002\u0010\u0008\n\u0002\u0008\u0002\u0008\u0086\u0008\u0018\u00002\u00020\u0001B\'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\t\u0010\nJ\u000e\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0008J\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0008H\u00c6\u0003J1\u0010\u0017\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0002\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00052\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0008H\u00c6\u0001J\u0013\u0010\u0018\u001a\u00020\u00052\u0008\u0010\u0019\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001a\u001a\u00020\u001bH\u00d6\u0001J\t\u0010\u001c\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000b\u0010\u000cR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0004\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000e\u0010\u000cR\u0011\u0010\u0007\u001a\u00020\u0008\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000f\u0010\u0010\u00a8\u0006\u001d"
    }
    d2 = {
        "Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$DrmRequestParameters;",
        "",
        "protocol",
        "",
        "isOfflineKey",
        "",
        "spc",
        "requestBody",
        "",
        "<init>",
        "(Ljava/lang/String;ZLjava/lang/String;[B)V",
        "getProtocol",
        "()Ljava/lang/String;",
        "()Z",
        "getSpc",
        "getRequestBody",
        "()[B",
        "copyWithRequestBody",
        "newRequestBody",
        "component1",
        "component2",
        "component3",
        "component4",
        "copy",
        "equals",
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
.field private final isOfflineKey:Z

.field private final protocol:Ljava/lang/String;

.field private final requestBody:[B

.field private final spc:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;ZLjava/lang/String;[B)V
    .locals 1

    .line 1
    const-string v0, "protocol"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "spc"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "requestBody"

    .line 12
    .line 13
    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$DrmRequestParameters;->protocol:Ljava/lang/String;

    .line 20
    .line 21
    iput-boolean p2, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$DrmRequestParameters;->isOfflineKey:Z

    .line 22
    .line 23
    iput-object p3, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$DrmRequestParameters;->spc:Ljava/lang/String;

    .line 24
    .line 25
    iput-object p4, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$DrmRequestParameters;->requestBody:[B

    .line 26
    .line 27
    return-void
.end method

.method public static synthetic copy$default(Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$DrmRequestParameters;Ljava/lang/String;ZLjava/lang/String;[BILjava/lang/Object;)Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$DrmRequestParameters;
    .locals 0

    .line 1
    and-int/lit8 p6, p5, 0x1

    .line 2
    .line 3
    if-eqz p6, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$DrmRequestParameters;->protocol:Ljava/lang/String;

    .line 6
    .line 7
    :cond_0
    and-int/lit8 p6, p5, 0x2

    .line 8
    .line 9
    if-eqz p6, :cond_1

    .line 10
    .line 11
    iget-boolean p2, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$DrmRequestParameters;->isOfflineKey:Z

    .line 12
    .line 13
    :cond_1
    and-int/lit8 p6, p5, 0x4

    .line 14
    .line 15
    if-eqz p6, :cond_2

    .line 16
    .line 17
    iget-object p3, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$DrmRequestParameters;->spc:Ljava/lang/String;

    .line 18
    .line 19
    :cond_2
    and-int/lit8 p5, p5, 0x8

    .line 20
    .line 21
    if-eqz p5, :cond_3

    .line 22
    .line 23
    iget-object p4, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$DrmRequestParameters;->requestBody:[B

    .line 24
    .line 25
    :cond_3
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$DrmRequestParameters;->copy(Ljava/lang/String;ZLjava/lang/String;[B)Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$DrmRequestParameters;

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
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$DrmRequestParameters;->protocol:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component2()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$DrmRequestParameters;->isOfflineKey:Z

    .line 2
    .line 3
    return p0
.end method

.method public final component3()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$DrmRequestParameters;->spc:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component4()[B
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$DrmRequestParameters;->requestBody:[B

    .line 2
    .line 3
    return-object p0
.end method

.method public final copy(Ljava/lang/String;ZLjava/lang/String;[B)Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$DrmRequestParameters;
    .locals 0

    .line 1
    const-string p0, "protocol"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "spc"

    .line 7
    .line 8
    invoke-static {p3, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p0, "requestBody"

    .line 12
    .line 13
    invoke-static {p4, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    new-instance p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$DrmRequestParameters;

    .line 17
    .line 18
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$DrmRequestParameters;-><init>(Ljava/lang/String;ZLjava/lang/String;[B)V

    .line 19
    .line 20
    .line 21
    return-object p0
.end method

.method public final copyWithRequestBody([B)Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$DrmRequestParameters;
    .locals 3

    .line 1
    const-string v0, "newRequestBody"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$DrmRequestParameters;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$DrmRequestParameters;->protocol:Ljava/lang/String;

    .line 9
    .line 10
    iget-boolean v2, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$DrmRequestParameters;->isOfflineKey:Z

    .line 11
    .line 12
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$DrmRequestParameters;->spc:Ljava/lang/String;

    .line 13
    .line 14
    invoke-direct {v0, v1, v2, p0, p1}, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$DrmRequestParameters;-><init>(Ljava/lang/String;ZLjava/lang/String;[B)V

    .line 15
    .line 16
    .line 17
    return-object v0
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
    instance-of v1, p1, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$DrmRequestParameters;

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
    check-cast p1, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$DrmRequestParameters;

    .line 12
    .line 13
    iget-object v1, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$DrmRequestParameters;->protocol:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v3, p1, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$DrmRequestParameters;->protocol:Ljava/lang/String;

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
    iget-boolean v1, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$DrmRequestParameters;->isOfflineKey:Z

    .line 25
    .line 26
    iget-boolean v3, p1, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$DrmRequestParameters;->isOfflineKey:Z

    .line 27
    .line 28
    if-eq v1, v3, :cond_3

    .line 29
    .line 30
    return v2

    .line 31
    :cond_3
    iget-object v1, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$DrmRequestParameters;->spc:Ljava/lang/String;

    .line 32
    .line 33
    iget-object v3, p1, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$DrmRequestParameters;->spc:Ljava/lang/String;

    .line 34
    .line 35
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    if-nez v1, :cond_4

    .line 40
    .line 41
    return v2

    .line 42
    :cond_4
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$DrmRequestParameters;->requestBody:[B

    .line 43
    .line 44
    iget-object p1, p1, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$DrmRequestParameters;->requestBody:[B

    .line 45
    .line 46
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result p0

    .line 50
    if-nez p0, :cond_5

    .line 51
    .line 52
    return v2

    .line 53
    :cond_5
    return v0
.end method

.method public final getProtocol()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$DrmRequestParameters;->protocol:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getRequestBody()[B
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$DrmRequestParameters;->requestBody:[B

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSpc()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$DrmRequestParameters;->spc:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public hashCode()I
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$DrmRequestParameters;->protocol:Ljava/lang/String;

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
    iget-boolean v2, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$DrmRequestParameters;->isOfflineKey:Z

    .line 11
    .line 12
    invoke-static {v0, v1, v2}, LF9/j;->b(IIZ)I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    iget-object v2, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$DrmRequestParameters;->spc:Ljava/lang/String;

    .line 17
    .line 18
    invoke-static {v0, v1, v2}, LJ3/C;->a(IILjava/lang/String;)I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$DrmRequestParameters;->requestBody:[B

    .line 23
    .line 24
    invoke-static {p0}, Ljava/util/Arrays;->hashCode([B)I

    .line 25
    .line 26
    .line 27
    move-result p0

    .line 28
    add-int/2addr p0, v0

    .line 29
    return p0
.end method

.method public final isOfflineKey()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$DrmRequestParameters;->isOfflineKey:Z

    .line 2
    .line 3
    return p0
.end method

.method public toString()Ljava/lang/String;
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$DrmRequestParameters;->protocol:Ljava/lang/String;

    .line 2
    .line 3
    iget-boolean v1, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$DrmRequestParameters;->isOfflineKey:Z

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$DrmRequestParameters;->spc:Ljava/lang/String;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$DrmRequestParameters;->requestBody:[B

    .line 8
    .line 9
    invoke-static {p0}, Ljava/util/Arrays;->toString([B)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    new-instance v3, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    const-string v4, "DrmRequestParameters(protocol="

    .line 16
    .line 17
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v0, ", isOfflineKey="

    .line 24
    .line 25
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    const-string v0, ", spc="

    .line 32
    .line 33
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    const-string v0, ", requestBody="

    .line 37
    .line 38
    const-string v1, ")"

    .line 39
    .line 40
    invoke-static {v3, v2, v0, p0, v1}, LI3/d;->e(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    return-object p0
.end method
