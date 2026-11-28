.class public Lcom/microsoft/identity/common/adal/internal/cache/CacheKey;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/io/Serializable;


# static fields
.field static final FRT_ENTRY_PREFIX:Ljava/lang/String; = "foci-"

.field private static final serialVersionUID:J = 0x6ff732b18b2d2b84L


# instance fields
.field private mAuthority:Ljava/lang/String;

.field private mClientId:Ljava/lang/String;

.field private mFamilyClientId:Ljava/lang/String;

.field private mIsMultipleResourceRefreshToken:Z

.field private mResource:Ljava/lang/String;

.field private mUserId:Ljava/lang/String;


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

.method public static createCacheKey(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    .line 1
    if-eqz p0, :cond_8

    .line 2
    .line 3
    if-nez p2, :cond_1

    .line 4
    .line 5
    if-eqz p5, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 9
    .line 10
    const-string p1, "both clientId and familyClientId are null"

    .line 11
    .line 12
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw p0

    .line 16
    :cond_1
    :goto_0
    new-instance v0, Lcom/microsoft/identity/common/adal/internal/cache/CacheKey;

    .line 17
    .line 18
    invoke-direct {v0}, Lcom/microsoft/identity/common/adal/internal/cache/CacheKey;-><init>()V

    .line 19
    .line 20
    .line 21
    if-nez p3, :cond_3

    .line 22
    .line 23
    if-eqz p1, :cond_2

    .line 24
    .line 25
    iput-object p1, v0, Lcom/microsoft/identity/common/adal/internal/cache/CacheKey;->mResource:Ljava/lang/String;

    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 29
    .line 30
    const-string p1, "resource"

    .line 31
    .line 32
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    throw p0

    .line 36
    :cond_3
    :goto_1
    sget-object p1, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 37
    .line 38
    invoke-virtual {p0, p1}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    iput-object p0, v0, Lcom/microsoft/identity/common/adal/internal/cache/CacheKey;->mAuthority:Ljava/lang/String;

    .line 43
    .line 44
    const-string v1, "/"

    .line 45
    .line 46
    invoke-virtual {p0, v1}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 47
    .line 48
    .line 49
    move-result p0

    .line 50
    if-eqz p0, :cond_4

    .line 51
    .line 52
    iget-object p0, v0, Lcom/microsoft/identity/common/adal/internal/cache/CacheKey;->mAuthority:Ljava/lang/String;

    .line 53
    .line 54
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    add-int/lit8 v1, v1, -0x1

    .line 59
    .line 60
    const/4 v2, 0x0

    .line 61
    invoke-virtual {p0, v2, v1}, Ljava/lang/String;->subSequence(II)Ljava/lang/CharSequence;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    check-cast p0, Ljava/lang/String;

    .line 66
    .line 67
    iput-object p0, v0, Lcom/microsoft/identity/common/adal/internal/cache/CacheKey;->mAuthority:Ljava/lang/String;

    .line 68
    .line 69
    :cond_4
    if-eqz p2, :cond_5

    .line 70
    .line 71
    invoke-virtual {p2, p1}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    iput-object p0, v0, Lcom/microsoft/identity/common/adal/internal/cache/CacheKey;->mClientId:Ljava/lang/String;

    .line 76
    .line 77
    :cond_5
    if-eqz p5, :cond_6

    .line 78
    .line 79
    new-instance p0, Ljava/lang/StringBuilder;

    .line 80
    .line 81
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 82
    .line 83
    .line 84
    const-string p2, "foci-"

    .line 85
    .line 86
    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    invoke-virtual {p0, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    invoke-virtual {p0, p1}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object p0

    .line 100
    iput-object p0, v0, Lcom/microsoft/identity/common/adal/internal/cache/CacheKey;->mFamilyClientId:Ljava/lang/String;

    .line 101
    .line 102
    :cond_6
    iput-boolean p3, v0, Lcom/microsoft/identity/common/adal/internal/cache/CacheKey;->mIsMultipleResourceRefreshToken:Z

    .line 103
    .line 104
    invoke-static {p4}, Lcom/microsoft/identity/common/adal/internal/util/StringExtensions;->isNullOrBlank(Ljava/lang/String;)Z

    .line 105
    .line 106
    .line 107
    move-result p0

    .line 108
    if-nez p0, :cond_7

    .line 109
    .line 110
    invoke-virtual {p4, p1}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object p0

    .line 114
    iput-object p0, v0, Lcom/microsoft/identity/common/adal/internal/cache/CacheKey;->mUserId:Ljava/lang/String;

    .line 115
    .line 116
    :cond_7
    invoke-virtual {v0}, Lcom/microsoft/identity/common/adal/internal/cache/CacheKey;->toString()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object p0

    .line 120
    return-object p0

    .line 121
    :cond_8
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 122
    .line 123
    const-string p1, "authority"

    .line 124
    .line 125
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    throw p0
.end method

.method public static createCacheKeyForFRT(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 6

    .line 1
    const/4 v2, 0x0

    .line 2
    const/4 v3, 0x1

    .line 3
    const/4 v1, 0x0

    .line 4
    move-object v0, p0

    .line 5
    move-object v4, p2

    .line 6
    move-object v5, p1

    .line 7
    invoke-static/range {v0 .. v5}, Lcom/microsoft/identity/common/adal/internal/cache/CacheKey;->createCacheKey(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static createCacheKeyForMRRT(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 6

    .line 1
    const/4 v3, 0x1

    .line 2
    const/4 v5, 0x0

    .line 3
    const/4 v1, 0x0

    .line 4
    move-object v0, p0

    .line 5
    move-object v2, p1

    .line 6
    move-object v4, p2

    .line 7
    invoke-static/range {v0 .. v5}, Lcom/microsoft/identity/common/adal/internal/cache/CacheKey;->createCacheKey(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static createCacheKeyForRTEntry(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 6

    .line 1
    const/4 v3, 0x0

    .line 2
    const/4 v5, 0x0

    .line 3
    move-object v0, p0

    .line 4
    move-object v1, p1

    .line 5
    move-object v2, p2

    .line 6
    move-object v4, p3

    .line 7
    invoke-static/range {v0 .. v5}, Lcom/microsoft/identity/common/adal/internal/cache/CacheKey;->createCacheKey(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method


# virtual methods
.method public getAuthority()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/microsoft/identity/common/adal/internal/cache/CacheKey;->mAuthority:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getClientId()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/microsoft/identity/common/adal/internal/cache/CacheKey;->mClientId:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getIsMultipleResourceRefreshToken()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/microsoft/identity/common/adal/internal/cache/CacheKey;->mIsMultipleResourceRefreshToken:Z

    .line 2
    .line 3
    return v0
.end method

.method public getResource()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/microsoft/identity/common/adal/internal/cache/CacheKey;->mResource:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getUserId()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/microsoft/identity/common/adal/internal/cache/CacheKey;->mUserId:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 11

    .line 1
    iget-object v0, p0, Lcom/microsoft/identity/common/adal/internal/cache/CacheKey;->mFamilyClientId:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/microsoft/identity/common/adal/internal/util/StringExtensions;->isNullOrBlank(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x4

    .line 8
    const-string v2, "n"

    .line 9
    .line 10
    const-string v3, "y"

    .line 11
    .line 12
    const/4 v4, 0x3

    .line 13
    const/4 v5, 0x2

    .line 14
    const/4 v6, 0x1

    .line 15
    const/4 v7, 0x0

    .line 16
    const/4 v8, 0x5

    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    sget-object v0, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 20
    .line 21
    new-array v8, v8, [Ljava/lang/Object;

    .line 22
    .line 23
    iget-object v9, p0, Lcom/microsoft/identity/common/adal/internal/cache/CacheKey;->mAuthority:Ljava/lang/String;

    .line 24
    .line 25
    aput-object v9, v8, v7

    .line 26
    .line 27
    iget-object v7, p0, Lcom/microsoft/identity/common/adal/internal/cache/CacheKey;->mResource:Ljava/lang/String;

    .line 28
    .line 29
    aput-object v7, v8, v6

    .line 30
    .line 31
    iget-object v6, p0, Lcom/microsoft/identity/common/adal/internal/cache/CacheKey;->mClientId:Ljava/lang/String;

    .line 32
    .line 33
    aput-object v6, v8, v5

    .line 34
    .line 35
    iget-boolean v5, p0, Lcom/microsoft/identity/common/adal/internal/cache/CacheKey;->mIsMultipleResourceRefreshToken:Z

    .line 36
    .line 37
    if-eqz v5, :cond_0

    .line 38
    .line 39
    move-object v2, v3

    .line 40
    :cond_0
    aput-object v2, v8, v4

    .line 41
    .line 42
    iget-object v2, p0, Lcom/microsoft/identity/common/adal/internal/cache/CacheKey;->mUserId:Ljava/lang/String;

    .line 43
    .line 44
    aput-object v2, v8, v1

    .line 45
    .line 46
    const-string v1, "%s$%s$%s$%s$%s"

    .line 47
    .line 48
    invoke-static {v0, v1, v8}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    return-object v0

    .line 53
    :cond_1
    sget-object v0, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 54
    .line 55
    const/4 v9, 0x6

    .line 56
    new-array v9, v9, [Ljava/lang/Object;

    .line 57
    .line 58
    iget-object v10, p0, Lcom/microsoft/identity/common/adal/internal/cache/CacheKey;->mAuthority:Ljava/lang/String;

    .line 59
    .line 60
    aput-object v10, v9, v7

    .line 61
    .line 62
    iget-object v7, p0, Lcom/microsoft/identity/common/adal/internal/cache/CacheKey;->mResource:Ljava/lang/String;

    .line 63
    .line 64
    aput-object v7, v9, v6

    .line 65
    .line 66
    iget-object v6, p0, Lcom/microsoft/identity/common/adal/internal/cache/CacheKey;->mClientId:Ljava/lang/String;

    .line 67
    .line 68
    aput-object v6, v9, v5

    .line 69
    .line 70
    iget-boolean v5, p0, Lcom/microsoft/identity/common/adal/internal/cache/CacheKey;->mIsMultipleResourceRefreshToken:Z

    .line 71
    .line 72
    if-eqz v5, :cond_2

    .line 73
    .line 74
    move-object v2, v3

    .line 75
    :cond_2
    aput-object v2, v9, v4

    .line 76
    .line 77
    iget-object v2, p0, Lcom/microsoft/identity/common/adal/internal/cache/CacheKey;->mUserId:Ljava/lang/String;

    .line 78
    .line 79
    aput-object v2, v9, v1

    .line 80
    .line 81
    iget-object v1, p0, Lcom/microsoft/identity/common/adal/internal/cache/CacheKey;->mFamilyClientId:Ljava/lang/String;

    .line 82
    .line 83
    aput-object v1, v9, v8

    .line 84
    .line 85
    const-string v1, "%s$%s$%s$%s$%s$%s"

    .line 86
    .line 87
    invoke-static {v0, v1, v9}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    return-object v0
.end method
