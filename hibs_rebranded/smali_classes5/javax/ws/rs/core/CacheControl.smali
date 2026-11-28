.class public Ljavax/ws/rs/core/CacheControl;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final delegate:Ljavax/ws/rs/ext/RuntimeDelegate$HeaderDelegate;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljavax/ws/rs/ext/RuntimeDelegate$HeaderDelegate<",
            "Ljavax/ws/rs/core/CacheControl;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private _private:Z

.field private cacheExtension:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private maxAge:I

.field private mustRevalidate:Z

.field private noCache:Z

.field private noCacheFields:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private noStore:Z

.field private noTransform:Z

.field private privateFields:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private proxyRevalidate:Z

.field private sMaxAge:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    invoke-static {}, Ljavax/ws/rs/ext/RuntimeDelegate;->getInstance()Ljavax/ws/rs/ext/RuntimeDelegate;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-class v1, Ljavax/ws/rs/core/CacheControl;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Ljavax/ws/rs/ext/RuntimeDelegate;->createHeaderDelegate(Ljava/lang/Class;)Ljavax/ws/rs/ext/RuntimeDelegate$HeaderDelegate;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sput-object v0, Ljavax/ws/rs/core/CacheControl;->delegate:Ljavax/ws/rs/ext/RuntimeDelegate$HeaderDelegate;

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, -0x1

    .line 5
    iput v0, p0, Ljavax/ws/rs/core/CacheControl;->maxAge:I

    .line 6
    .line 7
    iput v0, p0, Ljavax/ws/rs/core/CacheControl;->sMaxAge:I

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-boolean v0, p0, Ljavax/ws/rs/core/CacheControl;->_private:Z

    .line 11
    .line 12
    iput-boolean v0, p0, Ljavax/ws/rs/core/CacheControl;->noCache:Z

    .line 13
    .line 14
    iput-boolean v0, p0, Ljavax/ws/rs/core/CacheControl;->noStore:Z

    .line 15
    .line 16
    const/4 v1, 0x1

    .line 17
    iput-boolean v1, p0, Ljavax/ws/rs/core/CacheControl;->noTransform:Z

    .line 18
    .line 19
    iput-boolean v0, p0, Ljavax/ws/rs/core/CacheControl;->mustRevalidate:Z

    .line 20
    .line 21
    iput-boolean v0, p0, Ljavax/ws/rs/core/CacheControl;->proxyRevalidate:Z

    .line 22
    .line 23
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Ljavax/ws/rs/core/CacheControl;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalArgumentException;
        }
    .end annotation

    .line 1
    sget-object v0, Ljavax/ws/rs/core/CacheControl;->delegate:Ljavax/ws/rs/ext/RuntimeDelegate$HeaderDelegate;

    .line 2
    .line 3
    invoke-interface {v0, p0}, Ljavax/ws/rs/ext/RuntimeDelegate$HeaderDelegate;->fromString(Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljavax/ws/rs/core/CacheControl;

    .line 8
    .line 9
    return-object p0
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    if-eq v1, v2, :cond_1

    .line 14
    .line 15
    return v0

    .line 16
    :cond_1
    check-cast p1, Ljavax/ws/rs/core/CacheControl;

    .line 17
    .line 18
    iget-boolean v1, p0, Ljavax/ws/rs/core/CacheControl;->_private:Z

    .line 19
    .line 20
    iget-boolean v2, p1, Ljavax/ws/rs/core/CacheControl;->_private:Z

    .line 21
    .line 22
    if-eq v1, v2, :cond_2

    .line 23
    .line 24
    return v0

    .line 25
    :cond_2
    iget-object v1, p0, Ljavax/ws/rs/core/CacheControl;->privateFields:Ljava/util/List;

    .line 26
    .line 27
    iget-object v2, p1, Ljavax/ws/rs/core/CacheControl;->privateFields:Ljava/util/List;

    .line 28
    .line 29
    if-eq v1, v2, :cond_4

    .line 30
    .line 31
    if-eqz v1, :cond_3

    .line 32
    .line 33
    invoke-virtual {v1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    if-nez v1, :cond_4

    .line 38
    .line 39
    :cond_3
    return v0

    .line 40
    :cond_4
    iget-boolean v1, p0, Ljavax/ws/rs/core/CacheControl;->noCache:Z

    .line 41
    .line 42
    iget-boolean v2, p1, Ljavax/ws/rs/core/CacheControl;->noCache:Z

    .line 43
    .line 44
    if-eq v1, v2, :cond_5

    .line 45
    .line 46
    return v0

    .line 47
    :cond_5
    iget-object v1, p0, Ljavax/ws/rs/core/CacheControl;->noCacheFields:Ljava/util/List;

    .line 48
    .line 49
    iget-object v2, p1, Ljavax/ws/rs/core/CacheControl;->noCacheFields:Ljava/util/List;

    .line 50
    .line 51
    if-eq v1, v2, :cond_7

    .line 52
    .line 53
    if-eqz v1, :cond_6

    .line 54
    .line 55
    invoke-virtual {v1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v1

    .line 59
    if-nez v1, :cond_7

    .line 60
    .line 61
    :cond_6
    return v0

    .line 62
    :cond_7
    iget-boolean v1, p0, Ljavax/ws/rs/core/CacheControl;->noStore:Z

    .line 63
    .line 64
    iget-boolean v2, p1, Ljavax/ws/rs/core/CacheControl;->noStore:Z

    .line 65
    .line 66
    if-eq v1, v2, :cond_8

    .line 67
    .line 68
    return v0

    .line 69
    :cond_8
    iget-boolean v1, p0, Ljavax/ws/rs/core/CacheControl;->noTransform:Z

    .line 70
    .line 71
    iget-boolean v2, p1, Ljavax/ws/rs/core/CacheControl;->noTransform:Z

    .line 72
    .line 73
    if-eq v1, v2, :cond_9

    .line 74
    .line 75
    return v0

    .line 76
    :cond_9
    iget-boolean v1, p0, Ljavax/ws/rs/core/CacheControl;->mustRevalidate:Z

    .line 77
    .line 78
    iget-boolean v2, p1, Ljavax/ws/rs/core/CacheControl;->mustRevalidate:Z

    .line 79
    .line 80
    if-eq v1, v2, :cond_a

    .line 81
    .line 82
    return v0

    .line 83
    :cond_a
    iget-boolean v1, p0, Ljavax/ws/rs/core/CacheControl;->proxyRevalidate:Z

    .line 84
    .line 85
    iget-boolean v2, p1, Ljavax/ws/rs/core/CacheControl;->proxyRevalidate:Z

    .line 86
    .line 87
    if-eq v1, v2, :cond_b

    .line 88
    .line 89
    return v0

    .line 90
    :cond_b
    iget v1, p0, Ljavax/ws/rs/core/CacheControl;->maxAge:I

    .line 91
    .line 92
    iget v2, p1, Ljavax/ws/rs/core/CacheControl;->maxAge:I

    .line 93
    .line 94
    if-eq v1, v2, :cond_c

    .line 95
    .line 96
    return v0

    .line 97
    :cond_c
    iget v1, p0, Ljavax/ws/rs/core/CacheControl;->sMaxAge:I

    .line 98
    .line 99
    iget v2, p1, Ljavax/ws/rs/core/CacheControl;->sMaxAge:I

    .line 100
    .line 101
    if-eq v1, v2, :cond_d

    .line 102
    .line 103
    return v0

    .line 104
    :cond_d
    iget-object v1, p0, Ljavax/ws/rs/core/CacheControl;->cacheExtension:Ljava/util/Map;

    .line 105
    .line 106
    iget-object p1, p1, Ljavax/ws/rs/core/CacheControl;->cacheExtension:Ljava/util/Map;

    .line 107
    .line 108
    if-eq v1, p1, :cond_f

    .line 109
    .line 110
    if-eqz v1, :cond_e

    .line 111
    .line 112
    invoke-virtual {v1, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 113
    .line 114
    .line 115
    move-result p1

    .line 116
    if-nez p1, :cond_f

    .line 117
    .line 118
    :cond_e
    return v0

    .line 119
    :cond_f
    const/4 p1, 0x1

    .line 120
    return p1
.end method

.method public getCacheExtension()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ljavax/ws/rs/core/CacheControl;->cacheExtension:Ljava/util/Map;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/util/HashMap;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Ljavax/ws/rs/core/CacheControl;->cacheExtension:Ljava/util/Map;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Ljavax/ws/rs/core/CacheControl;->cacheExtension:Ljava/util/Map;

    .line 13
    .line 14
    return-object v0
.end method

.method public getMaxAge()I
    .locals 1

    .line 1
    iget v0, p0, Ljavax/ws/rs/core/CacheControl;->maxAge:I

    .line 2
    .line 3
    return v0
.end method

.method public getNoCacheFields()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ljavax/ws/rs/core/CacheControl;->noCacheFields:Ljava/util/List;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Ljavax/ws/rs/core/CacheControl;->noCacheFields:Ljava/util/List;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Ljavax/ws/rs/core/CacheControl;->noCacheFields:Ljava/util/List;

    .line 13
    .line 14
    return-object v0
.end method

.method public getPrivateFields()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ljavax/ws/rs/core/CacheControl;->privateFields:Ljava/util/List;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Ljavax/ws/rs/core/CacheControl;->privateFields:Ljava/util/List;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Ljavax/ws/rs/core/CacheControl;->privateFields:Ljava/util/List;

    .line 13
    .line 14
    return-object v0
.end method

.method public getSMaxAge()I
    .locals 1

    .line 1
    iget v0, p0, Ljavax/ws/rs/core/CacheControl;->sMaxAge:I

    .line 2
    .line 3
    return v0
.end method

.method public hashCode()I
    .locals 3

    .line 1
    iget-boolean v0, p0, Ljavax/ws/rs/core/CacheControl;->_private:Z

    .line 2
    .line 3
    const/16 v1, 0x11f

    .line 4
    .line 5
    add-int/2addr v1, v0

    .line 6
    mul-int/lit8 v1, v1, 0x29

    .line 7
    .line 8
    iget-object v0, p0, Ljavax/ws/rs/core/CacheControl;->privateFields:Ljava/util/List;

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v0, 0x0

    .line 19
    :goto_0
    add-int/2addr v1, v0

    .line 20
    mul-int/lit8 v1, v1, 0x29

    .line 21
    .line 22
    iget-boolean v0, p0, Ljavax/ws/rs/core/CacheControl;->noCache:Z

    .line 23
    .line 24
    add-int/2addr v1, v0

    .line 25
    mul-int/lit8 v1, v1, 0x29

    .line 26
    .line 27
    iget-object v0, p0, Ljavax/ws/rs/core/CacheControl;->noCacheFields:Ljava/util/List;

    .line 28
    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    goto :goto_1

    .line 36
    :cond_1
    const/4 v0, 0x0

    .line 37
    :goto_1
    add-int/2addr v1, v0

    .line 38
    mul-int/lit8 v1, v1, 0x29

    .line 39
    .line 40
    iget-boolean v0, p0, Ljavax/ws/rs/core/CacheControl;->noStore:Z

    .line 41
    .line 42
    add-int/2addr v1, v0

    .line 43
    mul-int/lit8 v1, v1, 0x29

    .line 44
    .line 45
    iget-boolean v0, p0, Ljavax/ws/rs/core/CacheControl;->noTransform:Z

    .line 46
    .line 47
    add-int/2addr v1, v0

    .line 48
    mul-int/lit8 v1, v1, 0x29

    .line 49
    .line 50
    iget-boolean v0, p0, Ljavax/ws/rs/core/CacheControl;->mustRevalidate:Z

    .line 51
    .line 52
    add-int/2addr v1, v0

    .line 53
    mul-int/lit8 v1, v1, 0x29

    .line 54
    .line 55
    iget-boolean v0, p0, Ljavax/ws/rs/core/CacheControl;->proxyRevalidate:Z

    .line 56
    .line 57
    add-int/2addr v1, v0

    .line 58
    mul-int/lit8 v1, v1, 0x29

    .line 59
    .line 60
    iget v0, p0, Ljavax/ws/rs/core/CacheControl;->maxAge:I

    .line 61
    .line 62
    add-int/2addr v1, v0

    .line 63
    mul-int/lit8 v1, v1, 0x29

    .line 64
    .line 65
    iget v0, p0, Ljavax/ws/rs/core/CacheControl;->sMaxAge:I

    .line 66
    .line 67
    add-int/2addr v1, v0

    .line 68
    mul-int/lit8 v1, v1, 0x29

    .line 69
    .line 70
    iget-object v0, p0, Ljavax/ws/rs/core/CacheControl;->cacheExtension:Ljava/util/Map;

    .line 71
    .line 72
    if-eqz v0, :cond_2

    .line 73
    .line 74
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 75
    .line 76
    .line 77
    move-result v2

    .line 78
    :cond_2
    add-int/2addr v1, v2

    .line 79
    return v1
.end method

.method public isMustRevalidate()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Ljavax/ws/rs/core/CacheControl;->mustRevalidate:Z

    .line 2
    .line 3
    return v0
.end method

.method public isNoCache()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Ljavax/ws/rs/core/CacheControl;->noCache:Z

    .line 2
    .line 3
    return v0
.end method

.method public isNoStore()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Ljavax/ws/rs/core/CacheControl;->noStore:Z

    .line 2
    .line 3
    return v0
.end method

.method public isNoTransform()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Ljavax/ws/rs/core/CacheControl;->noTransform:Z

    .line 2
    .line 3
    return v0
.end method

.method public isPrivate()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Ljavax/ws/rs/core/CacheControl;->_private:Z

    .line 2
    .line 3
    return v0
.end method

.method public isProxyRevalidate()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Ljavax/ws/rs/core/CacheControl;->proxyRevalidate:Z

    .line 2
    .line 3
    return v0
.end method

.method public setMaxAge(I)V
    .locals 0

    .line 1
    iput p1, p0, Ljavax/ws/rs/core/CacheControl;->maxAge:I

    .line 2
    .line 3
    return-void
.end method

.method public setMustRevalidate(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Ljavax/ws/rs/core/CacheControl;->mustRevalidate:Z

    .line 2
    .line 3
    return-void
.end method

.method public setNoCache(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Ljavax/ws/rs/core/CacheControl;->noCache:Z

    .line 2
    .line 3
    return-void
.end method

.method public setNoStore(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Ljavax/ws/rs/core/CacheControl;->noStore:Z

    .line 2
    .line 3
    return-void
.end method

.method public setNoTransform(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Ljavax/ws/rs/core/CacheControl;->noTransform:Z

    .line 2
    .line 3
    return-void
.end method

.method public setPrivate(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Ljavax/ws/rs/core/CacheControl;->_private:Z

    .line 2
    .line 3
    return-void
.end method

.method public setProxyRevalidate(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Ljavax/ws/rs/core/CacheControl;->proxyRevalidate:Z

    .line 2
    .line 3
    return-void
.end method

.method public setSMaxAge(I)V
    .locals 0

    .line 1
    iput p1, p0, Ljavax/ws/rs/core/CacheControl;->sMaxAge:I

    .line 2
    .line 3
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Ljavax/ws/rs/core/CacheControl;->delegate:Ljavax/ws/rs/ext/RuntimeDelegate$HeaderDelegate;

    .line 2
    .line 3
    invoke-interface {v0, p0}, Ljavax/ws/rs/ext/RuntimeDelegate$HeaderDelegate;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
