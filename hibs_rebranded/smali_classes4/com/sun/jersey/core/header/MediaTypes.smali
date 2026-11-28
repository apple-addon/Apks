.class public Lcom/sun/jersey/core/header/MediaTypes;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final FAST_INFOSET:Ljavax/ws/rs/core/MediaType;

.field public static final GENERAL_ACCEPT_MEDIA_TYPE:Lcom/sun/jersey/core/header/AcceptableMediaType;

.field public static final GENERAL_ACCEPT_MEDIA_TYPE_LIST:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/sun/jersey/core/header/AcceptableMediaType;",
            ">;"
        }
    .end annotation
.end field

.field public static final GENERAL_MEDIA_TYPE:Ljavax/ws/rs/core/MediaType;

.field public static final GENERAL_MEDIA_TYPE_LIST:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljavax/ws/rs/core/MediaType;",
            ">;"
        }
    .end annotation
.end field

.field public static final GENERAL_QUALITY_SOURCE_MEDIA_TYPE_LIST:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljavax/ws/rs/core/MediaType;",
            ">;"
        }
    .end annotation
.end field

.field public static final MEDIA_TYPE_COMPARATOR:Ljava/util/Comparator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Comparator<",
            "Ljavax/ws/rs/core/MediaType;",
            ">;"
        }
    .end annotation
.end field

.field public static final MEDIA_TYPE_LIST_COMPARATOR:Ljava/util/Comparator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Comparator<",
            "Ljava/util/List<",
            "+",
            "Ljavax/ws/rs/core/MediaType;",
            ">;>;"
        }
    .end annotation
.end field

.field public static final QUALITY_SOURCE_MEDIA_TYPE_COMPARATOR:Ljava/util/Comparator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Comparator<",
            "Lcom/sun/jersey/core/header/QualitySourceMediaType;",
            ">;"
        }
    .end annotation
.end field

.field public static final WADL:Ljavax/ws/rs/core/MediaType;

.field private static mediaTypeCache:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljavax/ws/rs/core/MediaType;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-string v0, "application/vnd.sun.wadl+xml"

    .line 2
    .line 3
    invoke-static {v0}, Ljavax/ws/rs/core/MediaType;->valueOf(Ljava/lang/String;)Ljavax/ws/rs/core/MediaType;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/sun/jersey/core/header/MediaTypes;->WADL:Ljavax/ws/rs/core/MediaType;

    .line 8
    .line 9
    const-string v0, "application/fastinfoset"

    .line 10
    .line 11
    invoke-static {v0}, Ljavax/ws/rs/core/MediaType;->valueOf(Ljava/lang/String;)Ljavax/ws/rs/core/MediaType;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Lcom/sun/jersey/core/header/MediaTypes;->FAST_INFOSET:Ljavax/ws/rs/core/MediaType;

    .line 16
    .line 17
    new-instance v0, Lcom/sun/jersey/core/header/MediaTypes$1;

    .line 18
    .line 19
    invoke-direct {v0}, Lcom/sun/jersey/core/header/MediaTypes$1;-><init>()V

    .line 20
    .line 21
    .line 22
    sput-object v0, Lcom/sun/jersey/core/header/MediaTypes;->MEDIA_TYPE_COMPARATOR:Ljava/util/Comparator;

    .line 23
    .line 24
    new-instance v0, Lcom/sun/jersey/core/header/MediaTypes$2;

    .line 25
    .line 26
    invoke-direct {v0}, Lcom/sun/jersey/core/header/MediaTypes$2;-><init>()V

    .line 27
    .line 28
    .line 29
    sput-object v0, Lcom/sun/jersey/core/header/MediaTypes;->MEDIA_TYPE_LIST_COMPARATOR:Ljava/util/Comparator;

    .line 30
    .line 31
    new-instance v0, Ljavax/ws/rs/core/MediaType;

    .line 32
    .line 33
    const-string v1, "*"

    .line 34
    .line 35
    invoke-direct {v0, v1, v1}, Ljavax/ws/rs/core/MediaType;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    sput-object v0, Lcom/sun/jersey/core/header/MediaTypes;->GENERAL_MEDIA_TYPE:Ljavax/ws/rs/core/MediaType;

    .line 39
    .line 40
    invoke-static {}, Lcom/sun/jersey/core/header/MediaTypes;->createMediaTypeList()Ljava/util/List;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    sput-object v0, Lcom/sun/jersey/core/header/MediaTypes;->GENERAL_MEDIA_TYPE_LIST:Ljava/util/List;

    .line 45
    .line 46
    new-instance v0, Lcom/sun/jersey/core/header/AcceptableMediaType;

    .line 47
    .line 48
    invoke-direct {v0, v1, v1}, Lcom/sun/jersey/core/header/AcceptableMediaType;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    sput-object v0, Lcom/sun/jersey/core/header/MediaTypes;->GENERAL_ACCEPT_MEDIA_TYPE:Lcom/sun/jersey/core/header/AcceptableMediaType;

    .line 52
    .line 53
    invoke-static {}, Lcom/sun/jersey/core/header/MediaTypes;->createAcceptMediaTypeList()Ljava/util/List;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    sput-object v0, Lcom/sun/jersey/core/header/MediaTypes;->GENERAL_ACCEPT_MEDIA_TYPE_LIST:Ljava/util/List;

    .line 58
    .line 59
    new-instance v0, Lcom/sun/jersey/core/header/MediaTypes$3;

    .line 60
    .line 61
    invoke-direct {v0}, Lcom/sun/jersey/core/header/MediaTypes$3;-><init>()V

    .line 62
    .line 63
    .line 64
    sput-object v0, Lcom/sun/jersey/core/header/MediaTypes;->QUALITY_SOURCE_MEDIA_TYPE_COMPARATOR:Ljava/util/Comparator;

    .line 65
    .line 66
    invoke-static {}, Lcom/sun/jersey/core/header/MediaTypes;->createQualitySourceMediaTypeList()Ljava/util/List;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    sput-object v0, Lcom/sun/jersey/core/header/MediaTypes;->GENERAL_QUALITY_SOURCE_MEDIA_TYPE_LIST:Ljava/util/List;

    .line 71
    .line 72
    new-instance v0, Lcom/sun/jersey/core/header/MediaTypes$4;

    .line 73
    .line 74
    invoke-direct {v0}, Lcom/sun/jersey/core/header/MediaTypes$4;-><init>()V

    .line 75
    .line 76
    .line 77
    sput-object v0, Lcom/sun/jersey/core/header/MediaTypes;->mediaTypeCache:Ljava/util/Map;

    .line 78
    .line 79
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static createAcceptMediaTypeList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/sun/jersey/core/header/AcceptableMediaType;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/sun/jersey/core/header/MediaTypes;->GENERAL_ACCEPT_MEDIA_TYPE:Lcom/sun/jersey/core/header/AcceptableMediaType;

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method private static createMediaTypeList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljavax/ws/rs/core/MediaType;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/sun/jersey/core/header/MediaTypes;->GENERAL_MEDIA_TYPE:Ljavax/ws/rs/core/MediaType;

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public static createMediaTypes(Ljavax/ws/rs/Consumes;)Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljavax/ws/rs/Consumes;",
            ")",
            "Ljava/util/List<",
            "Ljavax/ws/rs/core/MediaType;",
            ">;"
        }
    .end annotation

    if-nez p0, :cond_0

    .line 1
    sget-object p0, Lcom/sun/jersey/core/header/MediaTypes;->GENERAL_MEDIA_TYPE_LIST:Ljava/util/List;

    return-object p0

    .line 2
    :cond_0
    invoke-interface {p0}, Ljavax/ws/rs/Consumes;->value()[Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lcom/sun/jersey/core/header/MediaTypes;->createMediaTypes([Ljava/lang/String;)Ljava/util/List;

    move-result-object p0

    return-object p0
.end method

.method public static createMediaTypes(Ljavax/ws/rs/Produces;)Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljavax/ws/rs/Produces;",
            ")",
            "Ljava/util/List<",
            "Ljavax/ws/rs/core/MediaType;",
            ">;"
        }
    .end annotation

    if-nez p0, :cond_0

    .line 3
    sget-object p0, Lcom/sun/jersey/core/header/MediaTypes;->GENERAL_MEDIA_TYPE_LIST:Ljava/util/List;

    return-object p0

    .line 4
    :cond_0
    invoke-interface {p0}, Ljavax/ws/rs/Produces;->value()[Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lcom/sun/jersey/core/header/MediaTypes;->createMediaTypes([Ljava/lang/String;)Ljava/util/List;

    move-result-object p0

    return-object p0
.end method

.method public static createMediaTypes([Ljava/lang/String;)Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Ljavax/ws/rs/core/MediaType;",
            ">;"
        }
    .end annotation

    .line 5
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 6
    :try_start_0
    array-length v1, p0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_0

    aget-object v3, p0, v2

    .line 7
    invoke-static {v0, v3}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->readMediaTypes(Ljava/util/List;Ljava/lang/String;)Ljava/util/List;

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :catch_0
    move-exception p0

    goto :goto_1

    .line 8
    :cond_0
    sget-object p0, Lcom/sun/jersey/core/header/MediaTypes;->MEDIA_TYPE_COMPARATOR:Ljava/util/Comparator;

    invoke-static {v0, p0}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V
    :try_end_0
    .catch Ljava/text/ParseException; {:try_start_0 .. :try_end_0} :catch_0

    return-object v0

    .line 9
    :goto_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/Throwable;)V

    throw v0
.end method

.method private static createQualitySourceMediaTypeList()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljavax/ws/rs/core/MediaType;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/sun/jersey/core/header/QualitySourceMediaType;

    .line 2
    .line 3
    const-string v1, "*"

    .line 4
    .line 5
    invoke-direct {v0, v1, v1}, Lcom/sun/jersey/core/header/QualitySourceMediaType;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-static {v0}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    return-object v0
.end method

.method public static createQualitySourceMediaTypes(Ljavax/ws/rs/Produces;)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljavax/ws/rs/Produces;",
            ")",
            "Ljava/util/List<",
            "Ljavax/ws/rs/core/MediaType;",
            ">;"
        }
    .end annotation

    if-nez p0, :cond_0

    .line 1
    sget-object p0, Lcom/sun/jersey/core/header/MediaTypes;->GENERAL_QUALITY_SOURCE_MEDIA_TYPE_LIST:Ljava/util/List;

    return-object p0

    .line 2
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    invoke-interface {p0}, Ljavax/ws/rs/Produces;->value()[Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lcom/sun/jersey/core/header/MediaTypes;->createQualitySourceMediaTypes([Ljava/lang/String;)Ljava/util/List;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    return-object v0
.end method

.method public static createQualitySourceMediaTypes([Ljava/lang/String;)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Lcom/sun/jersey/core/header/QualitySourceMediaType;",
            ">;"
        }
    .end annotation

    .line 3
    :try_start_0
    invoke-static {p0}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->readQualitySourceMediaType([Ljava/lang/String;)Ljava/util/List;

    move-result-object p0
    :try_end_0
    .catch Ljava/text/ParseException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p0

    :catch_0
    move-exception p0

    .line 4
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/Throwable;)V

    throw v0
.end method

.method public static getTypeWildCart(Ljavax/ws/rs/core/MediaType;)Ljavax/ws/rs/core/MediaType;
    .locals 2

    .line 1
    sget-object v0, Lcom/sun/jersey/core/header/MediaTypes;->mediaTypeCache:Ljava/util/Map;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljavax/ws/rs/core/MediaType;->getType()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Ljavax/ws/rs/core/MediaType;

    .line 12
    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    new-instance v0, Ljavax/ws/rs/core/MediaType;

    .line 16
    .line 17
    invoke-virtual {p0}, Ljavax/ws/rs/core/MediaType;->getType()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    const-string v1, "*"

    .line 22
    .line 23
    invoke-direct {v0, p0, v1}, Ljavax/ws/rs/core/MediaType;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    :cond_0
    return-object v0
.end method

.method public static final intersects(Ljava/util/List;Ljava/util/List;)Z
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Ljavax/ws/rs/core/MediaType;",
            ">;",
            "Ljava/util/List<",
            "+",
            "Ljavax/ws/rs/core/MediaType;",
            ">;)Z"
        }
    .end annotation

    .line 1
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_2

    .line 10
    .line 11
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Ljavax/ws/rs/core/MediaType;

    .line 16
    .line 17
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    :cond_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    if-eqz v2, :cond_0

    .line 26
    .line 27
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    check-cast v2, Ljavax/ws/rs/core/MediaType;

    .line 32
    .line 33
    invoke-static {v0, v2}, Lcom/sun/jersey/core/header/MediaTypes;->typeEquals(Ljavax/ws/rs/core/MediaType;Ljavax/ws/rs/core/MediaType;)Z

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    if-eqz v2, :cond_1

    .line 38
    .line 39
    const/4 p0, 0x1

    .line 40
    return p0

    .line 41
    :cond_2
    const/4 p0, 0x0

    .line 42
    return p0
.end method

.method public static final mostSpecific(Ljavax/ws/rs/core/MediaType;Ljavax/ws/rs/core/MediaType;)Ljavax/ws/rs/core/MediaType;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ljavax/ws/rs/core/MediaType;->isWildcardSubtype()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Ljavax/ws/rs/core/MediaType;->isWildcardSubtype()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    return-object p1

    .line 14
    :cond_0
    invoke-virtual {p0}, Ljavax/ws/rs/core/MediaType;->isWildcardType()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-virtual {p1}, Ljavax/ws/rs/core/MediaType;->isWildcardType()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-nez v0, :cond_1

    .line 25
    .line 26
    return-object p1

    .line 27
    :cond_1
    return-object p0
.end method

.method public static final typeEquals(Ljavax/ws/rs/core/MediaType;Ljavax/ws/rs/core/MediaType;)Z
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p0, :cond_1

    .line 3
    .line 4
    if-nez p1, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    invoke-virtual {p0}, Ljavax/ws/rs/core/MediaType;->getSubtype()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {p1}, Ljavax/ws/rs/core/MediaType;->getSubtype()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-virtual {v1, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_1

    .line 20
    .line 21
    invoke-virtual {p0}, Ljavax/ws/rs/core/MediaType;->getType()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    invoke-virtual {p1}, Ljavax/ws/rs/core/MediaType;->getType()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {p0, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 30
    .line 31
    .line 32
    move-result p0

    .line 33
    if-eqz p0, :cond_1

    .line 34
    .line 35
    const/4 v0, 0x1

    .line 36
    :cond_1
    :goto_0
    return v0
.end method
