.class public final Lru/rustore/sdk/install/identifier/internal/domain/RemoteInstallIdentifier;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final B:Lru/rustore/sdk/install/identifier/internal/domain/VersionCode;

.field public final А:J

.field public final В:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lru/rustore/sdk/install/identifier/internal/domain/VersionCode;J)V
    .locals 1

    .line 1
    const-string v0, "installationId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "versionCode"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lru/rustore/sdk/install/identifier/internal/domain/RemoteInstallIdentifier;->В:Ljava/lang/String;

    .line 15
    .line 16
    iput-object p2, p0, Lru/rustore/sdk/install/identifier/internal/domain/RemoteInstallIdentifier;->B:Lru/rustore/sdk/install/identifier/internal/domain/VersionCode;

    .line 17
    .line 18
    iput-wide p3, p0, Lru/rustore/sdk/install/identifier/internal/domain/RemoteInstallIdentifier;->А:J

    .line 19
    .line 20
    return-void
.end method

.method public static synthetic copy$default(Lru/rustore/sdk/install/identifier/internal/domain/RemoteInstallIdentifier;Ljava/lang/String;Lru/rustore/sdk/install/identifier/internal/domain/VersionCode;JILjava/lang/Object;)Lru/rustore/sdk/install/identifier/internal/domain/RemoteInstallIdentifier;
    .locals 0

    .line 1
    and-int/lit8 p6, p5, 0x1

    .line 2
    .line 3
    if-eqz p6, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, Lru/rustore/sdk/install/identifier/internal/domain/RemoteInstallIdentifier;->В:Ljava/lang/String;

    .line 6
    .line 7
    :cond_0
    and-int/lit8 p6, p5, 0x2

    .line 8
    .line 9
    if-eqz p6, :cond_1

    .line 10
    .line 11
    iget-object p2, p0, Lru/rustore/sdk/install/identifier/internal/domain/RemoteInstallIdentifier;->B:Lru/rustore/sdk/install/identifier/internal/domain/VersionCode;

    .line 12
    .line 13
    :cond_1
    and-int/lit8 p5, p5, 0x4

    .line 14
    .line 15
    if-eqz p5, :cond_2

    .line 16
    .line 17
    iget-wide p3, p0, Lru/rustore/sdk/install/identifier/internal/domain/RemoteInstallIdentifier;->А:J

    .line 18
    .line 19
    :cond_2
    invoke-virtual {p0, p1, p2, p3, p4}, Lru/rustore/sdk/install/identifier/internal/domain/RemoteInstallIdentifier;->copy(Ljava/lang/String;Lru/rustore/sdk/install/identifier/internal/domain/VersionCode;J)Lru/rustore/sdk/install/identifier/internal/domain/RemoteInstallIdentifier;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0
.end method


# virtual methods
.method public final component1()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/install/identifier/internal/domain/RemoteInstallIdentifier;->В:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final component2()Lru/rustore/sdk/install/identifier/internal/domain/VersionCode;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/install/identifier/internal/domain/RemoteInstallIdentifier;->B:Lru/rustore/sdk/install/identifier/internal/domain/VersionCode;

    .line 2
    .line 3
    return-object v0
.end method

.method public final component3()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lru/rustore/sdk/install/identifier/internal/domain/RemoteInstallIdentifier;->А:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final copy(Ljava/lang/String;Lru/rustore/sdk/install/identifier/internal/domain/VersionCode;J)Lru/rustore/sdk/install/identifier/internal/domain/RemoteInstallIdentifier;
    .locals 1

    .line 1
    const-string v0, "installationId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "versionCode"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Lru/rustore/sdk/install/identifier/internal/domain/RemoteInstallIdentifier;

    .line 12
    .line 13
    invoke-direct {v0, p1, p2, p3, p4}, Lru/rustore/sdk/install/identifier/internal/domain/RemoteInstallIdentifier;-><init>(Ljava/lang/String;Lru/rustore/sdk/install/identifier/internal/domain/VersionCode;J)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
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
    instance-of v1, p1, Lru/rustore/sdk/install/identifier/internal/domain/RemoteInstallIdentifier;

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
    check-cast p1, Lru/rustore/sdk/install/identifier/internal/domain/RemoteInstallIdentifier;

    .line 12
    .line 13
    iget-object v1, p0, Lru/rustore/sdk/install/identifier/internal/domain/RemoteInstallIdentifier;->В:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v3, p1, Lru/rustore/sdk/install/identifier/internal/domain/RemoteInstallIdentifier;->В:Ljava/lang/String;

    .line 16
    .line 17
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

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
    iget-object v1, p0, Lru/rustore/sdk/install/identifier/internal/domain/RemoteInstallIdentifier;->B:Lru/rustore/sdk/install/identifier/internal/domain/VersionCode;

    .line 25
    .line 26
    iget-object v3, p1, Lru/rustore/sdk/install/identifier/internal/domain/RemoteInstallIdentifier;->B:Lru/rustore/sdk/install/identifier/internal/domain/VersionCode;

    .line 27
    .line 28
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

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
    iget-wide v3, p0, Lru/rustore/sdk/install/identifier/internal/domain/RemoteInstallIdentifier;->А:J

    .line 36
    .line 37
    iget-wide v5, p1, Lru/rustore/sdk/install/identifier/internal/domain/RemoteInstallIdentifier;->А:J

    .line 38
    .line 39
    cmp-long p1, v3, v5

    .line 40
    .line 41
    if-eqz p1, :cond_4

    .line 42
    .line 43
    return v2

    .line 44
    :cond_4
    return v0
.end method

.method public final getInstallationDate()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lru/rustore/sdk/install/identifier/internal/domain/RemoteInstallIdentifier;->А:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getInstallationId()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/install/identifier/internal/domain/RemoteInstallIdentifier;->В:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getVersionCode()Lru/rustore/sdk/install/identifier/internal/domain/VersionCode;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/install/identifier/internal/domain/RemoteInstallIdentifier;->B:Lru/rustore/sdk/install/identifier/internal/domain/VersionCode;

    .line 2
    .line 3
    return-object v0
.end method

.method public final hashCode()I
    .locals 6

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/install/identifier/internal/domain/RemoteInstallIdentifier;->В:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    mul-int/lit8 v0, v0, 0x1f

    .line 8
    .line 9
    iget-object v1, p0, Lru/rustore/sdk/install/identifier/internal/domain/RemoteInstallIdentifier;->B:Lru/rustore/sdk/install/identifier/internal/domain/VersionCode;

    .line 10
    .line 11
    invoke-virtual {v1}, Lru/rustore/sdk/install/identifier/internal/domain/VersionCode;->hashCode()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    add-int/2addr v1, v0

    .line 16
    mul-int/lit8 v1, v1, 0x1f

    .line 17
    .line 18
    const/16 v0, 0x20

    .line 19
    .line 20
    iget-wide v2, p0, Lru/rustore/sdk/install/identifier/internal/domain/RemoteInstallIdentifier;->А:J

    .line 21
    .line 22
    ushr-long v4, v2, v0

    .line 23
    .line 24
    xor-long/2addr v2, v4

    .line 25
    long-to-int v0, v2

    .line 26
    add-int/2addr v0, v1

    .line 27
    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "RemoteInstallIdentifier(installationId="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lru/rustore/sdk/install/identifier/internal/domain/RemoteInstallIdentifier;->В:Ljava/lang/String;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, ", versionCode="

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Lru/rustore/sdk/install/identifier/internal/domain/RemoteInstallIdentifier;->B:Lru/rustore/sdk/install/identifier/internal/domain/VersionCode;

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v1, ", installationDate="

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    iget-wide v1, p0, Lru/rustore/sdk/install/identifier/internal/domain/RemoteInstallIdentifier;->А:J

    .line 29
    .line 30
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const/16 v1, 0x29

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    return-object v0
.end method
