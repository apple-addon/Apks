.class public Lcom/microsoft/identity/common/internal/cache/registry/BrokerApplicationRegistryData;
.super Lcom/microsoft/identity/common/internal/cache/AbstractApplicationMetadata;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/microsoft/identity/common/internal/cache/registry/BrokerApplicationRegistryData$SerializedNames;
    }
.end annotation


# instance fields
.field private mWpjAccountAccessAllowed:Z
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "wpj_account_access_allowed"
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/microsoft/identity/common/internal/cache/AbstractApplicationMetadata;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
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
    const/4 v1, 0x0

    .line 6
    if-eqz p1, :cond_4

    .line 7
    .line 8
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    if-eq v2, v3, :cond_1

    .line 17
    .line 18
    goto :goto_1

    .line 19
    :cond_1
    invoke-super {p0, p1}, Lcom/microsoft/identity/common/internal/cache/AbstractApplicationMetadata;->equals(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    if-nez v2, :cond_2

    .line 24
    .line 25
    return v1

    .line 26
    :cond_2
    check-cast p1, Lcom/microsoft/identity/common/internal/cache/registry/BrokerApplicationRegistryData;

    .line 27
    .line 28
    iget-boolean v2, p0, Lcom/microsoft/identity/common/internal/cache/registry/BrokerApplicationRegistryData;->mWpjAccountAccessAllowed:Z

    .line 29
    .line 30
    iget-boolean p1, p1, Lcom/microsoft/identity/common/internal/cache/registry/BrokerApplicationRegistryData;->mWpjAccountAccessAllowed:Z

    .line 31
    .line 32
    if-ne v2, p1, :cond_3

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_3
    const/4 v0, 0x0

    .line 36
    :goto_0
    return v0

    .line 37
    :cond_4
    :goto_1
    return v1
.end method

.method public hashCode()I
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/microsoft/identity/common/internal/cache/AbstractApplicationMetadata;->hashCode()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    mul-int/lit8 v0, v0, 0x1f

    .line 6
    .line 7
    iget-boolean v1, p0, Lcom/microsoft/identity/common/internal/cache/registry/BrokerApplicationRegistryData;->mWpjAccountAccessAllowed:Z

    .line 8
    .line 9
    add-int/2addr v0, v1

    .line 10
    return v0
.end method

.method public isWpjAccountAccessAllowed()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/microsoft/identity/common/internal/cache/registry/BrokerApplicationRegistryData;->mWpjAccountAccessAllowed:Z

    .line 2
    .line 3
    return v0
.end method

.method public setWpjAccountAccessAllowed(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/microsoft/identity/common/internal/cache/registry/BrokerApplicationRegistryData;->mWpjAccountAccessAllowed:Z

    .line 2
    .line 3
    return-void
.end method
