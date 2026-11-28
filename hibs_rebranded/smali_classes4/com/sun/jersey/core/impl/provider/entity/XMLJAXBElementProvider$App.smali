.class public final Lcom/sun/jersey/core/impl/provider/entity/XMLJAXBElementProvider$App;
.super Lcom/sun/jersey/core/impl/provider/entity/XMLJAXBElementProvider;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/sun/jersey/core/impl/provider/entity/XMLJAXBElementProvider;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "App"
.end annotation

.annotation runtime Ljavax/ws/rs/Consumes;
    value = {
        "application/xml"
    }
.end annotation

.annotation runtime Ljavax/ws/rs/Produces;
    value = {
        "application/xml"
    }
.end annotation


# direct methods
.method public constructor <init>(Lcom/sun/jersey/spi/inject/Injectable;Ljavax/ws/rs/ext/Providers;)V
    .locals 1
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
    sget-object v0, Ljavax/ws/rs/core/MediaType;->APPLICATION_XML_TYPE:Ljavax/ws/rs/core/MediaType;

    .line 2
    .line 3
    invoke-direct {p0, p1, p2, v0}, Lcom/sun/jersey/core/impl/provider/entity/XMLJAXBElementProvider;-><init>(Lcom/sun/jersey/spi/inject/Injectable;Ljavax/ws/rs/ext/Providers;Ljavax/ws/rs/core/MediaType;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
