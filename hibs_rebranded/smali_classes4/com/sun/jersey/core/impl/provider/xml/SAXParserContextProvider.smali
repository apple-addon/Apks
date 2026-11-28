.class public Lcom/sun/jersey/core/impl/provider/xml/SAXParserContextProvider;
.super Lcom/sun/jersey/core/impl/provider/xml/ThreadLocalSingletonContextProvider;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/sun/jersey/core/impl/provider/xml/ThreadLocalSingletonContextProvider<",
        "Ljavax/xml/parsers/SAXParserFactory;",
        ">;"
    }
.end annotation


# static fields
.field private static final LOGGER:Ljava/util/logging/Logger;


# instance fields
.field private final disableXmlSecurity:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/sun/jersey/core/impl/provider/xml/SAXParserContextProvider;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Ljava/util/logging/Logger;->getLogger(Ljava/lang/String;)Ljava/util/logging/Logger;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sput-object v0, Lcom/sun/jersey/core/impl/provider/xml/SAXParserContextProvider;->LOGGER:Ljava/util/logging/Logger;

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>(Lcom/sun/jersey/core/util/FeaturesAndProperties;)V
    .locals 1
    .param p1    # Lcom/sun/jersey/core/util/FeaturesAndProperties;
        .annotation runtime Ljavax/ws/rs/core/Context;
        .end annotation
    .end param

    .line 1
    const-class v0, Ljavax/xml/parsers/SAXParserFactory;

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/sun/jersey/core/impl/provider/xml/ThreadLocalSingletonContextProvider;-><init>(Ljava/lang/Class;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "com.sun.jersey.config.feature.DisableXmlSecurity"

    .line 7
    .line 8
    invoke-interface {p1, v0}, Lcom/sun/jersey/core/util/FeaturesAndProperties;->getFeature(Ljava/lang/String;)Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    iput-boolean p1, p0, Lcom/sun/jersey/core/impl/provider/xml/SAXParserContextProvider;->disableXmlSecurity:Z

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public bridge synthetic getInstance()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/sun/jersey/core/impl/provider/xml/SAXParserContextProvider;->getInstance()Ljavax/xml/parsers/SAXParserFactory;

    move-result-object v0

    return-object v0
.end method

.method public getInstance()Ljavax/xml/parsers/SAXParserFactory;
    .locals 5

    .line 2
    invoke-static {}, Ljavax/xml/parsers/SAXParserFactory;->newInstance()Ljavax/xml/parsers/SAXParserFactory;

    move-result-object v0

    const/4 v1, 0x1

    .line 3
    invoke-virtual {v0, v1}, Ljavax/xml/parsers/SAXParserFactory;->setNamespaceAware(Z)V

    .line 4
    iget-boolean v2, p0, Lcom/sun/jersey/core/impl/provider/xml/SAXParserContextProvider;->disableXmlSecurity:Z

    if-nez v2, :cond_0

    .line 5
    :try_start_0
    const-string v2, "http://xml.org/sax/features/external-general-entities"

    const/4 v3, 0x0

    invoke-virtual {v0, v2, v3}, Ljavax/xml/parsers/SAXParserFactory;->setFeature(Ljava/lang/String;Z)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    .line 6
    :try_start_1
    const-string v2, "http://javax.xml.XMLConstants/feature/secure-processing"

    invoke-virtual {v0, v2, v1}, Ljavax/xml/parsers/SAXParserFactory;->setFeature(Ljava/lang/String;Z)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_0

    :catch_0
    move-exception v1

    .line 7
    sget-object v2, Lcom/sun/jersey/core/impl/provider/xml/SAXParserContextProvider;->LOGGER:Ljava/util/logging/Logger;

    sget-object v3, Ljava/util/logging/Level;->WARNING:Ljava/util/logging/Level;

    const-string v4, "JAXP feature XMLConstants.FEATURE_SECURE_PROCESSING cannot be set on a SAXParserFactory. External general entity processing is disabled but other potential security related features will not be enabled."

    invoke-virtual {v2, v3, v4, v1}, Ljava/util/logging/Logger;->log(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_0

    :catch_1
    move-exception v0

    .line 8
    new-instance v1, Ljava/lang/RuntimeException;

    const-string v2, "Security features for the SAX parser could not be enabled"

    invoke-direct {v1, v2, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v1

    :cond_0
    :goto_0
    return-object v0
.end method
