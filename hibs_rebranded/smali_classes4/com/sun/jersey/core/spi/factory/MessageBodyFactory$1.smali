.class final Lcom/sun/jersey/core/spi/factory/MessageBodyFactory$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/sun/jersey/core/util/KeyComparator;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/sun/jersey/core/util/KeyComparator<",
        "Ljavax/ws/rs/core/MediaType;",
        ">;"
    }
.end annotation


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
.method public bridge synthetic compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, Ljavax/ws/rs/core/MediaType;

    check-cast p2, Ljavax/ws/rs/core/MediaType;

    invoke-virtual {p0, p1, p2}, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory$1;->compare(Ljavax/ws/rs/core/MediaType;Ljavax/ws/rs/core/MediaType;)I

    move-result p1

    return p1
.end method

.method public compare(Ljavax/ws/rs/core/MediaType;Ljavax/ws/rs/core/MediaType;)I
    .locals 0

    .line 2
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string p2, "Not supported yet."

    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public bridge synthetic equals(Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 0

    .line 1
    check-cast p1, Ljavax/ws/rs/core/MediaType;

    check-cast p2, Ljavax/ws/rs/core/MediaType;

    invoke-virtual {p0, p1, p2}, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory$1;->equals(Ljavax/ws/rs/core/MediaType;Ljavax/ws/rs/core/MediaType;)Z

    move-result p1

    return p1
.end method

.method public equals(Ljavax/ws/rs/core/MediaType;Ljavax/ws/rs/core/MediaType;)Z
    .locals 2

    .line 2
    invoke-virtual {p1}, Ljavax/ws/rs/core/MediaType;->getType()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p2}, Ljavax/ws/rs/core/MediaType;->getType()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p1}, Ljavax/ws/rs/core/MediaType;->getSubtype()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2}, Ljavax/ws/rs/core/MediaType;->getSubtype()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method public bridge synthetic hash(Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, Ljavax/ws/rs/core/MediaType;

    invoke-virtual {p0, p1}, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory$1;->hash(Ljavax/ws/rs/core/MediaType;)I

    move-result p1

    return p1
.end method

.method public hash(Ljavax/ws/rs/core/MediaType;)I
    .locals 1

    .line 2
    invoke-virtual {p1}, Ljavax/ws/rs/core/MediaType;->getType()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v0

    invoke-virtual {p1}, Ljavax/ws/rs/core/MediaType;->getSubtype()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    move-result p1

    add-int/2addr v0, p1

    return v0
.end method
