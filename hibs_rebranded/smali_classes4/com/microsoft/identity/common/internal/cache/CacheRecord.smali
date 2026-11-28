.class public Lcom/microsoft/identity/common/internal/cache/CacheRecord;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/microsoft/identity/common/internal/cache/ICacheRecord;


# instance fields
.field private mAccessToken:Lcom/microsoft/identity/common/internal/dto/AccessTokenRecord;

.field private mAccount:Lcom/microsoft/identity/common/internal/dto/AccountRecord;

.field private mIdToken:Lcom/microsoft/identity/common/internal/dto/IdTokenRecord;

.field private mRefreshToken:Lcom/microsoft/identity/common/internal/dto/RefreshTokenRecord;

.field private mV1IdToken:Lcom/microsoft/identity/common/internal/dto/IdTokenRecord;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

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
    if-eqz p1, :cond_a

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
    goto :goto_4

    .line 19
    :cond_1
    check-cast p1, Lcom/microsoft/identity/common/internal/cache/CacheRecord;

    .line 20
    .line 21
    iget-object v2, p0, Lcom/microsoft/identity/common/internal/cache/CacheRecord;->mAccount:Lcom/microsoft/identity/common/internal/dto/AccountRecord;

    .line 22
    .line 23
    if-eqz v2, :cond_2

    .line 24
    .line 25
    iget-object v3, p1, Lcom/microsoft/identity/common/internal/cache/CacheRecord;->mAccount:Lcom/microsoft/identity/common/internal/dto/AccountRecord;

    .line 26
    .line 27
    invoke-virtual {v2, v3}, Lcom/microsoft/identity/common/internal/dto/AccountRecord;->equals(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    if-nez v2, :cond_3

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_2
    iget-object v2, p1, Lcom/microsoft/identity/common/internal/cache/CacheRecord;->mAccount:Lcom/microsoft/identity/common/internal/dto/AccountRecord;

    .line 35
    .line 36
    if-eqz v2, :cond_3

    .line 37
    .line 38
    :goto_0
    return v1

    .line 39
    :cond_3
    iget-object v2, p0, Lcom/microsoft/identity/common/internal/cache/CacheRecord;->mAccessToken:Lcom/microsoft/identity/common/internal/dto/AccessTokenRecord;

    .line 40
    .line 41
    if-eqz v2, :cond_4

    .line 42
    .line 43
    iget-object v3, p1, Lcom/microsoft/identity/common/internal/cache/CacheRecord;->mAccessToken:Lcom/microsoft/identity/common/internal/dto/AccessTokenRecord;

    .line 44
    .line 45
    invoke-virtual {v2, v3}, Lcom/microsoft/identity/common/internal/dto/Credential;->equals(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    if-nez v2, :cond_5

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_4
    iget-object v2, p1, Lcom/microsoft/identity/common/internal/cache/CacheRecord;->mAccessToken:Lcom/microsoft/identity/common/internal/dto/AccessTokenRecord;

    .line 53
    .line 54
    if-eqz v2, :cond_5

    .line 55
    .line 56
    :goto_1
    return v1

    .line 57
    :cond_5
    iget-object v2, p0, Lcom/microsoft/identity/common/internal/cache/CacheRecord;->mRefreshToken:Lcom/microsoft/identity/common/internal/dto/RefreshTokenRecord;

    .line 58
    .line 59
    if-eqz v2, :cond_6

    .line 60
    .line 61
    iget-object v3, p1, Lcom/microsoft/identity/common/internal/cache/CacheRecord;->mRefreshToken:Lcom/microsoft/identity/common/internal/dto/RefreshTokenRecord;

    .line 62
    .line 63
    invoke-virtual {v2, v3}, Lcom/microsoft/identity/common/internal/dto/RefreshTokenRecord;->equals(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result v2

    .line 67
    if-nez v2, :cond_7

    .line 68
    .line 69
    goto :goto_2

    .line 70
    :cond_6
    iget-object v2, p1, Lcom/microsoft/identity/common/internal/cache/CacheRecord;->mRefreshToken:Lcom/microsoft/identity/common/internal/dto/RefreshTokenRecord;

    .line 71
    .line 72
    if-eqz v2, :cond_7

    .line 73
    .line 74
    :goto_2
    return v1

    .line 75
    :cond_7
    iget-object v2, p0, Lcom/microsoft/identity/common/internal/cache/CacheRecord;->mIdToken:Lcom/microsoft/identity/common/internal/dto/IdTokenRecord;

    .line 76
    .line 77
    iget-object p1, p1, Lcom/microsoft/identity/common/internal/cache/CacheRecord;->mIdToken:Lcom/microsoft/identity/common/internal/dto/IdTokenRecord;

    .line 78
    .line 79
    if-eqz v2, :cond_8

    .line 80
    .line 81
    invoke-virtual {v2, p1}, Lcom/microsoft/identity/common/internal/dto/IdTokenRecord;->equals(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result v0

    .line 85
    goto :goto_3

    .line 86
    :cond_8
    if-nez p1, :cond_9

    .line 87
    .line 88
    goto :goto_3

    .line 89
    :cond_9
    const/4 v0, 0x0

    .line 90
    :goto_3
    return v0

    .line 91
    :cond_a
    :goto_4
    return v1
.end method

.method public getAccessToken()Lcom/microsoft/identity/common/internal/dto/AccessTokenRecord;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/microsoft/identity/common/internal/cache/CacheRecord;->mAccessToken:Lcom/microsoft/identity/common/internal/dto/AccessTokenRecord;

    .line 2
    .line 3
    return-object v0
.end method

.method public getAccount()Lcom/microsoft/identity/common/internal/dto/AccountRecord;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/microsoft/identity/common/internal/cache/CacheRecord;->mAccount:Lcom/microsoft/identity/common/internal/dto/AccountRecord;

    .line 2
    .line 3
    return-object v0
.end method

.method public getIdToken()Lcom/microsoft/identity/common/internal/dto/IdTokenRecord;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/microsoft/identity/common/internal/cache/CacheRecord;->mIdToken:Lcom/microsoft/identity/common/internal/dto/IdTokenRecord;

    .line 2
    .line 3
    return-object v0
.end method

.method public getRefreshToken()Lcom/microsoft/identity/common/internal/dto/RefreshTokenRecord;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/microsoft/identity/common/internal/cache/CacheRecord;->mRefreshToken:Lcom/microsoft/identity/common/internal/dto/RefreshTokenRecord;

    .line 2
    .line 3
    return-object v0
.end method

.method public getV1IdToken()Lcom/microsoft/identity/common/internal/dto/IdTokenRecord;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/microsoft/identity/common/internal/cache/CacheRecord;->mV1IdToken:Lcom/microsoft/identity/common/internal/dto/IdTokenRecord;

    .line 2
    .line 3
    return-object v0
.end method

.method public hashCode()I
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/microsoft/identity/common/internal/cache/CacheRecord;->mAccount:Lcom/microsoft/identity/common/internal/dto/AccountRecord;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/microsoft/identity/common/internal/dto/AccountRecord;->hashCode()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    :goto_0
    mul-int/lit8 v0, v0, 0x1f

    .line 13
    .line 14
    iget-object v2, p0, Lcom/microsoft/identity/common/internal/cache/CacheRecord;->mAccessToken:Lcom/microsoft/identity/common/internal/dto/AccessTokenRecord;

    .line 15
    .line 16
    if-eqz v2, :cond_1

    .line 17
    .line 18
    invoke-virtual {v2}, Lcom/microsoft/identity/common/internal/dto/Credential;->hashCode()I

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    const/4 v2, 0x0

    .line 24
    :goto_1
    add-int/2addr v0, v2

    .line 25
    mul-int/lit8 v0, v0, 0x1f

    .line 26
    .line 27
    iget-object v2, p0, Lcom/microsoft/identity/common/internal/cache/CacheRecord;->mRefreshToken:Lcom/microsoft/identity/common/internal/dto/RefreshTokenRecord;

    .line 28
    .line 29
    if-eqz v2, :cond_2

    .line 30
    .line 31
    invoke-virtual {v2}, Lcom/microsoft/identity/common/internal/dto/RefreshTokenRecord;->hashCode()I

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    goto :goto_2

    .line 36
    :cond_2
    const/4 v2, 0x0

    .line 37
    :goto_2
    add-int/2addr v0, v2

    .line 38
    mul-int/lit8 v0, v0, 0x1f

    .line 39
    .line 40
    iget-object v2, p0, Lcom/microsoft/identity/common/internal/cache/CacheRecord;->mIdToken:Lcom/microsoft/identity/common/internal/dto/IdTokenRecord;

    .line 41
    .line 42
    if-eqz v2, :cond_3

    .line 43
    .line 44
    invoke-virtual {v2}, Lcom/microsoft/identity/common/internal/dto/IdTokenRecord;->hashCode()I

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    :cond_3
    add-int/2addr v0, v1

    .line 49
    return v0
.end method

.method public setAccessToken(Lcom/microsoft/identity/common/internal/dto/AccessTokenRecord;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/microsoft/identity/common/internal/cache/CacheRecord;->mAccessToken:Lcom/microsoft/identity/common/internal/dto/AccessTokenRecord;

    .line 2
    .line 3
    return-void
.end method

.method public setAccount(Lcom/microsoft/identity/common/internal/dto/AccountRecord;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/microsoft/identity/common/internal/cache/CacheRecord;->mAccount:Lcom/microsoft/identity/common/internal/dto/AccountRecord;

    .line 2
    .line 3
    return-void
.end method

.method public setIdToken(Lcom/microsoft/identity/common/internal/dto/IdTokenRecord;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/microsoft/identity/common/internal/cache/CacheRecord;->mIdToken:Lcom/microsoft/identity/common/internal/dto/IdTokenRecord;

    .line 2
    .line 3
    return-void
.end method

.method public setRefreshToken(Lcom/microsoft/identity/common/internal/dto/RefreshTokenRecord;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/microsoft/identity/common/internal/cache/CacheRecord;->mRefreshToken:Lcom/microsoft/identity/common/internal/dto/RefreshTokenRecord;

    .line 2
    .line 3
    return-void
.end method

.method public setV1IdToken(Lcom/microsoft/identity/common/internal/dto/IdTokenRecord;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/microsoft/identity/common/internal/cache/CacheRecord;->mV1IdToken:Lcom/microsoft/identity/common/internal/dto/IdTokenRecord;

    .line 2
    .line 3
    return-void
.end method
