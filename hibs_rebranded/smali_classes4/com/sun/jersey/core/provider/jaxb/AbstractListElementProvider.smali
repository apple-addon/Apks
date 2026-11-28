.class public abstract Lcom/sun/jersey/core/provider/jaxb/AbstractListElementProvider;
.super Lcom/sun/jersey/core/provider/jaxb/AbstractJAXBProvider;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/sun/jersey/core/provider/jaxb/AbstractListElementProvider$JaxbTypeChecker;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/sun/jersey/core/provider/jaxb/AbstractJAXBProvider<",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# static fields
.field private static final DEFAULT_IMPLS:[Ljava/lang/Class;

.field private static final DefaultJaxbTypeCHECKER:Lcom/sun/jersey/core/provider/jaxb/AbstractListElementProvider$JaxbTypeChecker;


# instance fields
.field private final inflector:Lcom/sun/jersey/core/impl/provider/entity/Inflector;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    const/4 v0, 0x5

    .line 2
    new-array v0, v0, [Ljava/lang/Class;

    .line 3
    .line 4
    const-class v1, Ljava/util/ArrayList;

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    aput-object v1, v0, v2

    .line 8
    .line 9
    const-class v1, Ljava/util/LinkedList;

    .line 10
    .line 11
    const/4 v2, 0x1

    .line 12
    aput-object v1, v0, v2

    .line 13
    .line 14
    const-class v1, Ljava/util/HashSet;

    .line 15
    .line 16
    const/4 v2, 0x2

    .line 17
    aput-object v1, v0, v2

    .line 18
    .line 19
    const-class v1, Ljava/util/TreeSet;

    .line 20
    .line 21
    const/4 v2, 0x3

    .line 22
    aput-object v1, v0, v2

    .line 23
    .line 24
    const-class v1, Ljava/util/Stack;

    .line 25
    .line 26
    const/4 v2, 0x4

    .line 27
    aput-object v1, v0, v2

    .line 28
    .line 29
    sput-object v0, Lcom/sun/jersey/core/provider/jaxb/AbstractListElementProvider;->DEFAULT_IMPLS:[Ljava/lang/Class;

    .line 30
    .line 31
    new-instance v0, Lcom/sun/jersey/core/provider/jaxb/AbstractListElementProvider$1;

    .line 32
    .line 33
    invoke-direct {v0}, Lcom/sun/jersey/core/provider/jaxb/AbstractListElementProvider$1;-><init>()V

    .line 34
    .line 35
    .line 36
    sput-object v0, Lcom/sun/jersey/core/provider/jaxb/AbstractListElementProvider;->DefaultJaxbTypeCHECKER:Lcom/sun/jersey/core/provider/jaxb/AbstractListElementProvider$JaxbTypeChecker;

    .line 37
    .line 38
    return-void
.end method

.method public constructor <init>(Ljavax/ws/rs/ext/Providers;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/sun/jersey/core/provider/jaxb/AbstractJAXBProvider;-><init>(Ljavax/ws/rs/ext/Providers;)V

    .line 2
    invoke-static {}, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->getInstance()Lcom/sun/jersey/core/impl/provider/entity/Inflector;

    move-result-object p1

    iput-object p1, p0, Lcom/sun/jersey/core/provider/jaxb/AbstractListElementProvider;->inflector:Lcom/sun/jersey/core/impl/provider/entity/Inflector;

    return-void
.end method

.method public constructor <init>(Ljavax/ws/rs/ext/Providers;Ljavax/ws/rs/core/MediaType;)V
    .locals 0

    .line 3
    invoke-direct {p0, p1, p2}, Lcom/sun/jersey/core/provider/jaxb/AbstractJAXBProvider;-><init>(Ljavax/ws/rs/ext/Providers;Ljavax/ws/rs/core/MediaType;)V

    .line 4
    invoke-static {}, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->getInstance()Lcom/sun/jersey/core/impl/provider/entity/Inflector;

    move-result-object p1

    iput-object p1, p0, Lcom/sun/jersey/core/provider/jaxb/AbstractListElementProvider;->inflector:Lcom/sun/jersey/core/impl/provider/entity/Inflector;

    return-void
.end method

.method private convertToXmlName(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    const-string v0, "$"

    .line 2
    .line 3
    const-string v1, "_"

    .line 4
    .line 5
    invoke-virtual {p1, v0, v1}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method private createArray(Ljava/util/List;Ljava/lang/Class;)Ljava/lang/Object;
    .locals 2

    .line 1
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {p2, v0}, Ljava/lang/reflect/Array;->newInstance(Ljava/lang/Class;I)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    const/4 v0, 0x0

    .line 10
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-ge v0, v1, :cond_0

    .line 15
    .line 16
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-static {p2, v0, v1}, Ljava/lang/reflect/Array;->set(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    add-int/lit8 v0, v0, 0x1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    return-object p2
.end method

.method private static verifyArrayType(Ljava/lang/Class;)Z
    .locals 1

    .line 1
    sget-object v0, Lcom/sun/jersey/core/provider/jaxb/AbstractListElementProvider;->DefaultJaxbTypeCHECKER:Lcom/sun/jersey/core/provider/jaxb/AbstractListElementProvider$JaxbTypeChecker;

    invoke-static {p0, v0}, Lcom/sun/jersey/core/provider/jaxb/AbstractListElementProvider;->verifyArrayType(Ljava/lang/Class;Lcom/sun/jersey/core/provider/jaxb/AbstractListElementProvider$JaxbTypeChecker;)Z

    move-result p0

    return p0
.end method

.method public static verifyArrayType(Ljava/lang/Class;Lcom/sun/jersey/core/provider/jaxb/AbstractListElementProvider$JaxbTypeChecker;)Z
    .locals 0

    .line 2
    invoke-virtual {p0}, Ljava/lang/Class;->getComponentType()Ljava/lang/Class;

    move-result-object p0

    .line 3
    invoke-interface {p1, p0}, Lcom/sun/jersey/core/provider/jaxb/AbstractListElementProvider$JaxbTypeChecker;->isJaxbType(Ljava/lang/Class;)Z

    move-result p1

    if-nez p1, :cond_1

    const-class p1, Ljavax/xml/bind/JAXBElement;

    invoke-virtual {p1, p0}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result p0

    if-eqz p0, :cond_0

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 p0, 0x1

    :goto_1
    return p0
.end method

.method public static verifyCollectionSubclass(Ljava/lang/Class;)Z
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)Z"
        }
    .end annotation

    .line 1
    const-class v0, Lcom/sun/jersey/core/provider/jaxb/AbstractListElementProvider;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x0

    .line 5
    :try_start_0
    const-class v3, Ljava/util/Collection;

    .line 6
    .line 7
    invoke-virtual {v3, p0}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 8
    .line 9
    .line 10
    move-result v3

    .line 11
    if-eqz v3, :cond_3

    .line 12
    .line 13
    sget-object v3, Lcom/sun/jersey/core/provider/jaxb/AbstractListElementProvider;->DEFAULT_IMPLS:[Ljava/lang/Class;

    .line 14
    .line 15
    array-length v4, v3

    .line 16
    const/4 v5, 0x0

    .line 17
    :goto_0
    const/4 v6, 0x1

    .line 18
    if-ge v5, v4, :cond_1

    .line 19
    .line 20
    aget-object v7, v3, v5

    .line 21
    .line 22
    invoke-virtual {p0, v7}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 23
    .line 24
    .line 25
    move-result v7

    .line 26
    if-eqz v7, :cond_0

    .line 27
    .line 28
    return v6

    .line 29
    :cond_0
    add-int/lit8 v5, v5, 0x1

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :catch_0
    move-exception p0

    .line 33
    goto :goto_1

    .line 34
    :catch_1
    move-exception p0

    .line 35
    goto :goto_2

    .line 36
    :cond_1
    invoke-virtual {p0}, Ljava/lang/Class;->getModifiers()I

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    invoke-static {v3}, Ljava/lang/reflect/Modifier;->isAbstract(I)Z

    .line 41
    .line 42
    .line 43
    move-result v3

    .line 44
    if-nez v3, :cond_2

    .line 45
    .line 46
    new-array v3, v2, [Ljava/lang/Class;

    .line 47
    .line 48
    invoke-virtual {p0, v3}, Ljava/lang/Class;->getConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    invoke-virtual {p0}, Ljava/lang/reflect/Constructor;->getModifiers()I

    .line 53
    .line 54
    .line 55
    move-result p0

    .line 56
    invoke-static {p0}, Ljava/lang/reflect/Modifier;->isPublic(I)Z

    .line 57
    .line 58
    .line 59
    move-result p0
    :try_end_0
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_0

    .line 60
    if-eqz p0, :cond_2

    .line 61
    .line 62
    const/4 v2, 0x1

    .line 63
    :cond_2
    return v2

    .line 64
    :goto_1
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-static {v0}, Ljava/util/logging/Logger;->getLogger(Ljava/lang/String;)Ljava/util/logging/Logger;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    sget-object v3, Ljava/util/logging/Level;->SEVERE:Ljava/util/logging/Level;

    .line 73
    .line 74
    invoke-virtual {v0, v3, v1, p0}, Ljava/util/logging/Logger;->log(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 75
    .line 76
    .line 77
    goto :goto_3

    .line 78
    :goto_2
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    invoke-static {v0}, Ljava/util/logging/Logger;->getLogger(Ljava/lang/String;)Ljava/util/logging/Logger;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    sget-object v3, Ljava/util/logging/Level;->SEVERE:Ljava/util/logging/Level;

    .line 87
    .line 88
    invoke-virtual {v0, v3, v1, p0}, Ljava/util/logging/Logger;->log(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 89
    .line 90
    .line 91
    :cond_3
    :goto_3
    return v2
.end method

.method private static verifyGenericType(Ljava/lang/reflect/Type;)Z
    .locals 1

    .line 1
    sget-object v0, Lcom/sun/jersey/core/provider/jaxb/AbstractListElementProvider;->DefaultJaxbTypeCHECKER:Lcom/sun/jersey/core/provider/jaxb/AbstractListElementProvider$JaxbTypeChecker;

    invoke-static {p0, v0}, Lcom/sun/jersey/core/provider/jaxb/AbstractListElementProvider;->verifyGenericType(Ljava/lang/reflect/Type;Lcom/sun/jersey/core/provider/jaxb/AbstractListElementProvider$JaxbTypeChecker;)Z

    move-result p0

    return p0
.end method

.method public static verifyGenericType(Ljava/lang/reflect/Type;Lcom/sun/jersey/core/provider/jaxb/AbstractListElementProvider$JaxbTypeChecker;)Z
    .locals 4

    .line 2
    instance-of v0, p0, Ljava/lang/reflect/ParameterizedType;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return v1

    .line 3
    :cond_0
    check-cast p0, Ljava/lang/reflect/ParameterizedType;

    .line 4
    invoke-interface {p0}, Ljava/lang/reflect/ParameterizedType;->getActualTypeArguments()[Ljava/lang/reflect/Type;

    move-result-object v0

    array-length v0, v0

    const/4 v2, 0x1

    if-le v0, v2, :cond_1

    return v1

    .line 5
    :cond_1
    invoke-interface {p0}, Ljava/lang/reflect/ParameterizedType;->getActualTypeArguments()[Ljava/lang/reflect/Type;

    move-result-object v0

    aget-object v0, v0, v1

    .line 6
    instance-of v3, v0, Ljava/lang/reflect/ParameterizedType;

    if-eqz v3, :cond_3

    .line 7
    check-cast v0, Ljava/lang/reflect/ParameterizedType;

    .line 8
    invoke-interface {v0}, Ljava/lang/reflect/ParameterizedType;->getRawType()Ljava/lang/reflect/Type;

    move-result-object p0

    instance-of p0, p0, Ljava/lang/Class;

    if-eqz p0, :cond_2

    const-class p0, Ljavax/xml/bind/JAXBElement;

    invoke-interface {v0}, Ljava/lang/reflect/ParameterizedType;->getRawType()Ljava/lang/reflect/Type;

    move-result-object p1

    check-cast p1, Ljava/lang/Class;

    invoke-virtual {p0, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result p0

    if-eqz p0, :cond_2

    const/4 v1, 0x1

    :cond_2
    return v1

    .line 9
    :cond_3
    invoke-interface {p0}, Ljava/lang/reflect/ParameterizedType;->getActualTypeArguments()[Ljava/lang/reflect/Type;

    move-result-object v0

    aget-object v0, v0, v1

    instance-of v0, v0, Ljava/lang/Class;

    if-nez v0, :cond_4

    return v1

    .line 10
    :cond_4
    invoke-interface {p0}, Ljava/lang/reflect/ParameterizedType;->getActualTypeArguments()[Ljava/lang/reflect/Type;

    move-result-object p0

    aget-object p0, p0, v1

    check-cast p0, Ljava/lang/Class;

    .line 11
    invoke-interface {p1, p0}, Lcom/sun/jersey/core/provider/jaxb/AbstractListElementProvider$JaxbTypeChecker;->isJaxbType(Ljava/lang/Class;)Z

    move-result p0

    return p0
.end method


# virtual methods
.method public getElementClass(Ljava/lang/Class;Ljava/lang/reflect/Type;)Ljava/lang/Class;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/reflect/Type;",
            ")",
            "Ljava/lang/Class;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Ljava/lang/reflect/ParameterizedType;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    check-cast p2, Ljava/lang/reflect/ParameterizedType;

    .line 7
    .line 8
    invoke-interface {p2}, Ljava/lang/reflect/ParameterizedType;->getActualTypeArguments()[Ljava/lang/reflect/Type;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    aget-object p1, p1, v1

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    instance-of v0, p2, Ljava/lang/reflect/GenericArrayType;

    .line 16
    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    check-cast p2, Ljava/lang/reflect/GenericArrayType;

    .line 20
    .line 21
    invoke-interface {p2}, Ljava/lang/reflect/GenericArrayType;->getGenericComponentType()Ljava/lang/reflect/Type;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    goto :goto_0

    .line 26
    :cond_1
    invoke-virtual {p1}, Ljava/lang/Class;->getComponentType()Ljava/lang/Class;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    :goto_0
    instance-of p2, p1, Ljava/lang/reflect/ParameterizedType;

    .line 31
    .line 32
    if-eqz p2, :cond_2

    .line 33
    .line 34
    check-cast p1, Ljava/lang/reflect/ParameterizedType;

    .line 35
    .line 36
    invoke-interface {p1}, Ljava/lang/reflect/ParameterizedType;->getActualTypeArguments()[Ljava/lang/reflect/Type;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    aget-object p1, p1, v1

    .line 41
    .line 42
    :cond_2
    check-cast p1, Ljava/lang/Class;

    .line 43
    .line 44
    return-object p1
.end method

.method public final getElementName(Ljava/lang/Class;)Ljava/lang/String;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "Ljava/lang/String;"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-class v1, Ljavax/xml/bind/annotation/XmlRootElement;

    .line 6
    .line 7
    invoke-virtual {p1, v1}, Ljava/lang/Class;->getAnnotation(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Ljavax/xml/bind/annotation/XmlRootElement;

    .line 12
    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    invoke-interface {p1}, Ljavax/xml/bind/annotation/XmlRootElement;->name()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    const-string v2, "##default"

    .line 20
    .line 21
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-nez v1, :cond_0

    .line 26
    .line 27
    invoke-interface {p1}, Ljavax/xml/bind/annotation/XmlRootElement;->name()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    :cond_0
    return-object v0
.end method

.method public final getRootElementName(Ljava/lang/Class;)Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "Ljava/lang/String;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/sun/jersey/core/provider/jaxb/AbstractJAXBProvider;->isXmlRootElementProcessing()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/sun/jersey/core/provider/jaxb/AbstractListElementProvider;->inflector:Lcom/sun/jersey/core/impl/provider/entity/Inflector;

    .line 8
    .line 9
    invoke-virtual {p0, p1}, Lcom/sun/jersey/core/provider/jaxb/AbstractListElementProvider;->getElementName(Ljava/lang/Class;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {v0, p1}, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->demodulize(Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {v0, p1}, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->pluralize(Ljava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-direct {p0, p1}, Lcom/sun/jersey/core/provider/jaxb/AbstractListElementProvider;->convertToXmlName(Ljava/lang/String;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    return-object p1

    .line 26
    :cond_0
    iget-object v0, p0, Lcom/sun/jersey/core/provider/jaxb/AbstractListElementProvider;->inflector:Lcom/sun/jersey/core/impl/provider/entity/Inflector;

    .line 27
    .line 28
    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {v0, p1}, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->demodulize(Ljava/lang/String;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-virtual {v0, p1}, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->pluralize(Ljava/lang/String;)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-virtual {v0, p1}, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->decapitalize(Ljava/lang/String;)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-direct {p0, p1}, Lcom/sun/jersey/core/provider/jaxb/AbstractListElementProvider;->convertToXmlName(Ljava/lang/String;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    return-object p1
.end method

.method public abstract getXMLStreamReader(Ljava/lang/Class;Ljavax/ws/rs/core/MediaType;Ljavax/xml/bind/Unmarshaller;Ljava/io/InputStream;)Ljavax/xml/stream/XMLStreamReader;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "Ljavax/ws/rs/core/MediaType;",
            "Ljavax/xml/bind/Unmarshaller;",
            "Ljava/io/InputStream;",
            ")",
            "Ljavax/xml/stream/XMLStreamReader;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/xml/stream/XMLStreamException;
        }
    .end annotation
.end method

.method public isReadable(Ljava/lang/Class;Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Ljavax/ws/rs/core/MediaType;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/reflect/Type;",
            "[",
            "Ljava/lang/annotation/Annotation;",
            "Ljavax/ws/rs/core/MediaType;",
            ")Z"
        }
    .end annotation

    .line 1
    invoke-static {p1}, Lcom/sun/jersey/core/provider/jaxb/AbstractListElementProvider;->verifyCollectionSubclass(Ljava/lang/Class;)Z

    .line 2
    .line 3
    .line 4
    move-result p3

    .line 5
    const/4 v0, 0x1

    .line 6
    const/4 v1, 0x0

    .line 7
    if-eqz p3, :cond_1

    .line 8
    .line 9
    invoke-static {p2}, Lcom/sun/jersey/core/provider/jaxb/AbstractListElementProvider;->verifyGenericType(Ljava/lang/reflect/Type;)Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0, p4}, Lcom/sun/jersey/core/provider/jaxb/AbstractJAXBProvider;->isSupported(Ljavax/ws/rs/core/MediaType;)Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-eqz p1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v0, 0x0

    .line 23
    :goto_0
    return v0

    .line 24
    :cond_1
    invoke-virtual {p1}, Ljava/lang/Class;->isArray()Z

    .line 25
    .line 26
    .line 27
    move-result p2

    .line 28
    if-eqz p2, :cond_3

    .line 29
    .line 30
    invoke-static {p1}, Lcom/sun/jersey/core/provider/jaxb/AbstractListElementProvider;->verifyArrayType(Ljava/lang/Class;)Z

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    if-eqz p1, :cond_2

    .line 35
    .line 36
    invoke-virtual {p0, p4}, Lcom/sun/jersey/core/provider/jaxb/AbstractJAXBProvider;->isSupported(Ljavax/ws/rs/core/MediaType;)Z

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    if-eqz p1, :cond_2

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_2
    const/4 v0, 0x0

    .line 44
    :goto_1
    return v0

    .line 45
    :cond_3
    return v1
.end method

.method public isWriteable(Ljava/lang/Class;Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Ljavax/ws/rs/core/MediaType;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/reflect/Type;",
            "[",
            "Ljava/lang/annotation/Annotation;",
            "Ljavax/ws/rs/core/MediaType;",
            ")Z"
        }
    .end annotation

    .line 1
    const-class p3, Ljava/util/Collection;

    .line 2
    .line 3
    invoke-virtual {p3, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 4
    .line 5
    .line 6
    move-result p3

    .line 7
    const/4 v0, 0x1

    .line 8
    const/4 v1, 0x0

    .line 9
    if-eqz p3, :cond_1

    .line 10
    .line 11
    invoke-static {p2}, Lcom/sun/jersey/core/provider/jaxb/AbstractListElementProvider;->verifyGenericType(Ljava/lang/reflect/Type;)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0, p4}, Lcom/sun/jersey/core/provider/jaxb/AbstractJAXBProvider;->isSupported(Ljavax/ws/rs/core/MediaType;)Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    if-eqz p1, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 v0, 0x0

    .line 25
    :goto_0
    return v0

    .line 26
    :cond_1
    invoke-virtual {p1}, Ljava/lang/Class;->isArray()Z

    .line 27
    .line 28
    .line 29
    move-result p2

    .line 30
    if-eqz p2, :cond_3

    .line 31
    .line 32
    invoke-static {p1}, Lcom/sun/jersey/core/provider/jaxb/AbstractListElementProvider;->verifyArrayType(Ljava/lang/Class;)Z

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    if-eqz p1, :cond_2

    .line 37
    .line 38
    invoke-virtual {p0, p4}, Lcom/sun/jersey/core/provider/jaxb/AbstractJAXBProvider;->isSupported(Ljavax/ws/rs/core/MediaType;)Z

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    if-eqz p1, :cond_2

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_2
    const/4 v0, 0x0

    .line 46
    :goto_1
    return v0

    .line 47
    :cond_3
    return v1
.end method

.method public final readFrom(Ljava/lang/Class;Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Ljavax/ws/rs/core/MediaType;Ljavax/ws/rs/core/MultivaluedMap;Ljava/io/InputStream;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/reflect/Type;",
            "[",
            "Ljava/lang/annotation/Annotation;",
            "Ljavax/ws/rs/core/MediaType;",
            "Ljavax/ws/rs/core/MultivaluedMap<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Ljava/io/InputStream;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-class p3, Lcom/sun/jersey/core/provider/jaxb/AbstractListElementProvider;

    .line 2
    .line 3
    :try_start_0
    invoke-virtual {p0, p1, p2}, Lcom/sun/jersey/core/provider/jaxb/AbstractListElementProvider;->getElementClass(Ljava/lang/Class;Ljava/lang/reflect/Type;)Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    invoke-virtual {p0, p2, p4}, Lcom/sun/jersey/core/provider/jaxb/AbstractJAXBProvider;->getUnmarshaller(Ljava/lang/Class;Ljavax/ws/rs/core/MediaType;)Ljavax/xml/bind/Unmarshaller;

    .line 8
    .line 9
    .line 10
    move-result-object p5

    .line 11
    invoke-virtual {p0, p2, p4, p5, p6}, Lcom/sun/jersey/core/provider/jaxb/AbstractListElementProvider;->getXMLStreamReader(Ljava/lang/Class;Ljavax/ws/rs/core/MediaType;Ljavax/xml/bind/Unmarshaller;Ljava/io/InputStream;)Ljavax/xml/stream/XMLStreamReader;

    .line 12
    .line 13
    .line 14
    move-result-object p4

    .line 15
    invoke-virtual {p1}, Ljava/lang/Class;->isArray()Z

    .line 16
    .line 17
    .line 18
    move-result p6

    .line 19
    const/4 v0, 0x0

    .line 20
    if-eqz p6, :cond_0

    .line 21
    .line 22
    new-instance p3, Ljava/util/ArrayList;

    .line 23
    .line 24
    invoke-direct {p3}, Ljava/util/ArrayList;-><init>()V
    :try_end_0
    .catch Ljavax/xml/bind/UnmarshalException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljavax/xml/stream/XMLStreamException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljavax/xml/bind/JAXBException; {:try_start_0 .. :try_end_0} :catch_0

    .line 25
    .line 26
    .line 27
    goto :goto_4

    .line 28
    :catch_0
    move-exception p1

    .line 29
    goto/16 :goto_9

    .line 30
    .line 31
    :catch_1
    move-exception p1

    .line 32
    goto/16 :goto_a

    .line 33
    .line 34
    :catch_2
    move-exception p1

    .line 35
    goto/16 :goto_b

    .line 36
    .line 37
    :cond_0
    :try_start_1
    invoke-virtual {p1}, Ljava/lang/Class;->newInstance()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object p6

    .line 41
    check-cast p6, Ljava/util/Collection;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_3
    .catch Ljavax/xml/bind/UnmarshalException; {:try_start_1 .. :try_end_1} :catch_2
    .catch Ljavax/xml/stream/XMLStreamException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljavax/xml/bind/JAXBException; {:try_start_1 .. :try_end_1} :catch_0

    .line 42
    .line 43
    move-object p3, p6

    .line 44
    goto :goto_4

    .line 45
    :catch_3
    :try_start_2
    sget-object p6, Lcom/sun/jersey/core/provider/jaxb/AbstractListElementProvider;->DEFAULT_IMPLS:[Ljava/lang/Class;

    .line 46
    .line 47
    array-length v1, p6

    .line 48
    const/4 v2, 0x0

    .line 49
    :goto_0
    const/4 v3, 0x0

    .line 50
    if-ge v2, v1, :cond_2

    .line 51
    .line 52
    aget-object v4, p6, v2

    .line 53
    .line 54
    invoke-virtual {p1, v4}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 55
    .line 56
    .line 57
    move-result v5
    :try_end_2
    .catch Ljavax/xml/bind/UnmarshalException; {:try_start_2 .. :try_end_2} :catch_2
    .catch Ljavax/xml/stream/XMLStreamException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljavax/xml/bind/JAXBException; {:try_start_2 .. :try_end_2} :catch_0

    .line 58
    if-eqz v5, :cond_1

    .line 59
    .line 60
    :try_start_3
    invoke-virtual {v4}, Ljava/lang/Class;->newInstance()Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v4

    .line 64
    check-cast v4, Ljava/util/Collection;
    :try_end_3
    .catch Ljava/lang/InstantiationException; {:try_start_3 .. :try_end_3} :catch_5
    .catch Ljava/lang/IllegalAccessException; {:try_start_3 .. :try_end_3} :catch_4
    .catch Ljavax/xml/bind/UnmarshalException; {:try_start_3 .. :try_end_3} :catch_2
    .catch Ljavax/xml/stream/XMLStreamException; {:try_start_3 .. :try_end_3} :catch_1
    .catch Ljavax/xml/bind/JAXBException; {:try_start_3 .. :try_end_3} :catch_0

    .line 65
    .line 66
    move-object p3, v4

    .line 67
    goto :goto_4

    .line 68
    :catch_4
    move-exception v4

    .line 69
    goto :goto_1

    .line 70
    :catch_5
    move-exception v4

    .line 71
    goto :goto_2

    .line 72
    :goto_1
    :try_start_4
    invoke-virtual {p3}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v5

    .line 76
    invoke-static {v5}, Ljava/util/logging/Logger;->getLogger(Ljava/lang/String;)Ljava/util/logging/Logger;

    .line 77
    .line 78
    .line 79
    move-result-object v5

    .line 80
    sget-object v6, Ljava/util/logging/Level;->SEVERE:Ljava/util/logging/Level;

    .line 81
    .line 82
    invoke-virtual {v5, v6, v3, v4}, Ljava/util/logging/Logger;->log(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 83
    .line 84
    .line 85
    goto :goto_3

    .line 86
    :goto_2
    invoke-virtual {p3}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v5

    .line 90
    invoke-static {v5}, Ljava/util/logging/Logger;->getLogger(Ljava/lang/String;)Ljava/util/logging/Logger;

    .line 91
    .line 92
    .line 93
    move-result-object v5

    .line 94
    sget-object v6, Ljava/util/logging/Level;->SEVERE:Ljava/util/logging/Level;

    .line 95
    .line 96
    invoke-virtual {v5, v6, v3, v4}, Ljava/util/logging/Logger;->log(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 97
    .line 98
    .line 99
    :cond_1
    :goto_3
    add-int/lit8 v2, v2, 0x1

    .line 100
    .line 101
    goto :goto_0

    .line 102
    :cond_2
    move-object p3, v3

    .line 103
    :goto_4
    invoke-interface {p4}, Ljavax/xml/stream/XMLStreamReader;->next()I

    .line 104
    .line 105
    .line 106
    move-result p6

    .line 107
    :goto_5
    const/4 v1, 0x1

    .line 108
    if-eq p6, v1, :cond_3

    .line 109
    .line 110
    invoke-interface {p4}, Ljavax/xml/stream/XMLStreamReader;->next()I

    .line 111
    .line 112
    .line 113
    move-result p6

    .line 114
    goto :goto_5

    .line 115
    :cond_3
    invoke-interface {p4}, Ljavax/xml/stream/XMLStreamReader;->next()I

    .line 116
    .line 117
    .line 118
    move-result p6

    .line 119
    :goto_6
    const/16 v2, 0x8

    .line 120
    .line 121
    if-eq p6, v1, :cond_4

    .line 122
    .line 123
    if-eq p6, v2, :cond_4

    .line 124
    .line 125
    invoke-interface {p4}, Ljavax/xml/stream/XMLStreamReader;->next()I

    .line 126
    .line 127
    .line 128
    move-result p6

    .line 129
    goto :goto_6

    .line 130
    :cond_4
    if-eq p6, v2, :cond_7

    .line 131
    .line 132
    const-class p6, Ljavax/xml/bind/annotation/XmlRootElement;

    .line 133
    .line 134
    invoke-virtual {p2, p6}, Ljava/lang/Class;->isAnnotationPresent(Ljava/lang/Class;)Z

    .line 135
    .line 136
    .line 137
    move-result p6

    .line 138
    if-eqz p6, :cond_5

    .line 139
    .line 140
    invoke-interface {p5, p4}, Ljavax/xml/bind/Unmarshaller;->unmarshal(Ljavax/xml/stream/XMLStreamReader;)Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object p6

    .line 144
    invoke-interface {p3, p6}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 145
    .line 146
    .line 147
    goto :goto_7

    .line 148
    :cond_5
    const-class p6, Ljavax/xml/bind/annotation/XmlType;

    .line 149
    .line 150
    invoke-virtual {p2, p6}, Ljava/lang/Class;->isAnnotationPresent(Ljava/lang/Class;)Z

    .line 151
    .line 152
    .line 153
    move-result p6

    .line 154
    if-eqz p6, :cond_6

    .line 155
    .line 156
    invoke-interface {p5, p4, p2}, Ljavax/xml/bind/Unmarshaller;->unmarshal(Ljavax/xml/stream/XMLStreamReader;Ljava/lang/Class;)Ljavax/xml/bind/JAXBElement;

    .line 157
    .line 158
    .line 159
    move-result-object p6

    .line 160
    invoke-virtual {p6}, Ljavax/xml/bind/JAXBElement;->getValue()Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    move-result-object p6

    .line 164
    invoke-interface {p3, p6}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 165
    .line 166
    .line 167
    goto :goto_7

    .line 168
    :cond_6
    invoke-interface {p5, p4, p2}, Ljavax/xml/bind/Unmarshaller;->unmarshal(Ljavax/xml/stream/XMLStreamReader;Ljava/lang/Class;)Ljavax/xml/bind/JAXBElement;

    .line 169
    .line 170
    .line 171
    move-result-object p6

    .line 172
    invoke-interface {p3, p6}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 173
    .line 174
    .line 175
    const/4 v0, 0x1

    .line 176
    :goto_7
    invoke-interface {p4}, Ljavax/xml/stream/XMLStreamReader;->getEventType()I

    .line 177
    .line 178
    .line 179
    move-result p6

    .line 180
    :goto_8
    if-eq p6, v1, :cond_4

    .line 181
    .line 182
    if-eq p6, v2, :cond_4

    .line 183
    .line 184
    invoke-interface {p4}, Ljavax/xml/stream/XMLStreamReader;->next()I

    .line 185
    .line 186
    .line 187
    move-result p6

    .line 188
    goto :goto_8

    .line 189
    :cond_7
    invoke-virtual {p1}, Ljava/lang/Class;->isArray()Z

    .line 190
    .line 191
    .line 192
    move-result p1

    .line 193
    if-eqz p1, :cond_9

    .line 194
    .line 195
    check-cast p3, Ljava/util/List;

    .line 196
    .line 197
    if-eqz v0, :cond_8

    .line 198
    .line 199
    const-class p2, Ljavax/xml/bind/JAXBElement;

    .line 200
    .line 201
    :cond_8
    invoke-direct {p0, p3, p2}, Lcom/sun/jersey/core/provider/jaxb/AbstractListElementProvider;->createArray(Ljava/util/List;Ljava/lang/Class;)Ljava/lang/Object;

    .line 202
    .line 203
    .line 204
    move-result-object p3
    :try_end_4
    .catch Ljavax/xml/bind/UnmarshalException; {:try_start_4 .. :try_end_4} :catch_2
    .catch Ljavax/xml/stream/XMLStreamException; {:try_start_4 .. :try_end_4} :catch_1
    .catch Ljavax/xml/bind/JAXBException; {:try_start_4 .. :try_end_4} :catch_0

    .line 205
    :cond_9
    return-object p3

    .line 206
    :goto_9
    new-instance p2, Ljavax/ws/rs/WebApplicationException;

    .line 207
    .line 208
    sget-object p3, Ljavax/ws/rs/core/Response$Status;->INTERNAL_SERVER_ERROR:Ljavax/ws/rs/core/Response$Status;

    .line 209
    .line 210
    invoke-direct {p2, p1, p3}, Ljavax/ws/rs/WebApplicationException;-><init>(Ljava/lang/Throwable;Ljavax/ws/rs/core/Response$Status;)V

    .line 211
    .line 212
    .line 213
    throw p2

    .line 214
    :goto_a
    new-instance p2, Ljavax/ws/rs/WebApplicationException;

    .line 215
    .line 216
    sget-object p3, Ljavax/ws/rs/core/Response$Status;->BAD_REQUEST:Ljavax/ws/rs/core/Response$Status;

    .line 217
    .line 218
    invoke-direct {p2, p1, p3}, Ljavax/ws/rs/WebApplicationException;-><init>(Ljava/lang/Throwable;Ljavax/ws/rs/core/Response$Status;)V

    .line 219
    .line 220
    .line 221
    throw p2

    .line 222
    :goto_b
    new-instance p2, Ljavax/ws/rs/WebApplicationException;

    .line 223
    .line 224
    sget-object p3, Ljavax/ws/rs/core/Response$Status;->BAD_REQUEST:Ljavax/ws/rs/core/Response$Status;

    .line 225
    .line 226
    invoke-direct {p2, p1, p3}, Ljavax/ws/rs/WebApplicationException;-><init>(Ljava/lang/Throwable;Ljavax/ws/rs/core/Response$Status;)V

    .line 227
    .line 228
    .line 229
    throw p2
.end method

.method public abstract writeList(Ljava/lang/Class;Ljava/util/Collection;Ljavax/ws/rs/core/MediaType;Ljava/nio/charset/Charset;Ljavax/xml/bind/Marshaller;Ljava/io/OutputStream;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/util/Collection<",
            "*>;",
            "Ljavax/ws/rs/core/MediaType;",
            "Ljava/nio/charset/Charset;",
            "Ljavax/xml/bind/Marshaller;",
            "Ljava/io/OutputStream;",
            ")V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/xml/bind/JAXBException;,
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method public final writeTo(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Ljavax/ws/rs/core/MediaType;Ljavax/ws/rs/core/MultivaluedMap;Ljava/io/OutputStream;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/reflect/Type;",
            "[",
            "Ljava/lang/annotation/Annotation;",
            "Ljavax/ws/rs/core/MediaType;",
            "Ljavax/ws/rs/core/MultivaluedMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/io/OutputStream;",
            ")V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    :try_start_0
    invoke-virtual {p2}, Ljava/lang/Class;->isArray()Z

    .line 2
    .line 3
    .line 4
    move-result p6

    .line 5
    if-eqz p6, :cond_0

    .line 6
    .line 7
    check-cast p1, [Ljava/lang/Object;

    .line 8
    .line 9
    invoke-static {p1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    :goto_0
    move-object v2, p1

    .line 14
    goto :goto_1

    .line 15
    :catch_0
    move-exception p1

    .line 16
    goto :goto_2

    .line 17
    :cond_0
    check-cast p1, Ljava/util/Collection;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :goto_1
    invoke-virtual {p0, p2, p3}, Lcom/sun/jersey/core/provider/jaxb/AbstractListElementProvider;->getElementClass(Ljava/lang/Class;Ljava/lang/reflect/Type;)Ljava/lang/Class;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-static {p5}, Lcom/sun/jersey/core/provider/AbstractMessageReaderWriterProvider;->getCharset(Ljavax/ws/rs/core/MediaType;)Ljava/nio/charset/Charset;

    .line 25
    .line 26
    .line 27
    move-result-object v4

    .line 28
    invoke-virtual {v4}, Ljava/nio/charset/Charset;->name()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {p0, v1, p5}, Lcom/sun/jersey/core/provider/jaxb/AbstractJAXBProvider;->getMarshaller(Ljava/lang/Class;Ljavax/ws/rs/core/MediaType;)Ljavax/xml/bind/Marshaller;

    .line 33
    .line 34
    .line 35
    move-result-object v5

    .line 36
    const-string p2, "jaxb.fragment"

    .line 37
    .line 38
    sget-object p3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 39
    .line 40
    invoke-interface {v5, p2, p3}, Ljavax/xml/bind/Marshaller;->setProperty(Ljava/lang/String;Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    sget-object p2, Lcom/sun/jersey/core/provider/AbstractMessageReaderWriterProvider;->UTF8:Ljava/nio/charset/Charset;

    .line 44
    .line 45
    if-eq v4, p2, :cond_1

    .line 46
    .line 47
    const-string p2, "jaxb.encoding"

    .line 48
    .line 49
    invoke-interface {v5, p2, p1}, Ljavax/xml/bind/Marshaller;->setProperty(Ljava/lang/String;Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    :cond_1
    invoke-virtual {p0, v5, p4}, Lcom/sun/jersey/core/provider/jaxb/AbstractJAXBProvider;->setHeader(Ljavax/xml/bind/Marshaller;[Ljava/lang/annotation/Annotation;)V

    .line 53
    .line 54
    .line 55
    move-object v0, p0

    .line 56
    move-object v3, p5

    .line 57
    move-object v6, p7

    .line 58
    invoke-virtual/range {v0 .. v6}, Lcom/sun/jersey/core/provider/jaxb/AbstractListElementProvider;->writeList(Ljava/lang/Class;Ljava/util/Collection;Ljavax/ws/rs/core/MediaType;Ljava/nio/charset/Charset;Ljavax/xml/bind/Marshaller;Ljava/io/OutputStream;)V
    :try_end_0
    .catch Ljavax/xml/bind/JAXBException; {:try_start_0 .. :try_end_0} :catch_0

    .line 59
    .line 60
    .line 61
    return-void

    .line 62
    :goto_2
    new-instance p2, Ljavax/ws/rs/WebApplicationException;

    .line 63
    .line 64
    sget-object p3, Ljavax/ws/rs/core/Response$Status;->INTERNAL_SERVER_ERROR:Ljavax/ws/rs/core/Response$Status;

    .line 65
    .line 66
    invoke-direct {p2, p1, p3}, Ljavax/ws/rs/WebApplicationException;-><init>(Ljava/lang/Throwable;Ljavax/ws/rs/core/Response$Status;)V

    .line 67
    .line 68
    .line 69
    throw p2
.end method
