.class public final Lcom/sun/jersey/core/impl/provider/entity/XMLRootElementProvider$General;
.super Lcom/sun/jersey/core/impl/provider/entity/XMLRootElementProvider;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/sun/jersey/core/impl/provider/entity/XMLRootElementProvider;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "General"
.end annotation

.annotation runtime Ljavax/ws/rs/Consumes;
    value = {
        "*/*"
    }
.end annotation

.annotation runtime Ljavax/ws/rs/Produces;
    value = {
        "*/*"
    }
.end annotation


# direct methods
.method public constructor <init>(Lcom/sun/jersey/spi/inject/Injectable;Ljavax/ws/rs/ext/Providers;)V
    .locals 0
    .param p1    # Lcom/sun/jersey/spi/inject/Injectable;
        .annotation runtime Ljavax/ws/rs/core/Context;
        .end annotation
    .end param
    .param p2    # Ljavax/ws/rs/ext/Providers;
        .annotation runtime Ljavax/ws/rs/core/Context;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/sun/jersey/spi/inject/Injectable<",
            "Ljavax/xml/parsers/SAXParserFactory;",
            ">;",
            "Ljavax/ws/rs/ext/Providers;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/sun/jersey/core/impl/provider/entity/XMLRootElementProvider;-><init>(Lcom/sun/jersey/spi/inject/Injectable;Ljavax/ws/rs/ext/Providers;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public isSupported(Ljavax/ws/rs/core/MediaType;)Z
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljavax/ws/rs/core/MediaType;->getSubtype()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const-string v0, "+xml"

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    return p1
.end method
