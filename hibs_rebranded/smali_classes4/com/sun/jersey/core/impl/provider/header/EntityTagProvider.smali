.class public Lcom/sun/jersey/core/impl/provider/header/EntityTagProvider;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/sun/jersey/spi/HeaderDelegateProvider;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/sun/jersey/spi/HeaderDelegateProvider<",
        "Ljavax/ws/rs/core/EntityTag;",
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
.method public bridge synthetic fromString(Ljava/lang/String;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalArgumentException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/sun/jersey/core/impl/provider/header/EntityTagProvider;->fromString(Ljava/lang/String;)Ljavax/ws/rs/core/EntityTag;

    move-result-object p1

    return-object p1
.end method

.method public fromString(Ljava/lang/String;)Ljavax/ws/rs/core/EntityTag;
    .locals 5

    .line 2
    const-string v0, "\'"

    const-string v1, "Error parsing entity tag \'"

    if-eqz p1, :cond_2

    .line 3
    :try_start_0
    invoke-static {p1}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->newInstance(Ljava/lang/String;)Lcom/sun/jersey/core/header/reader/HttpHeaderReader;

    move-result-object v2

    const/4 v3, 0x0

    .line 4
    invoke-virtual {v2, v3}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->next(Z)Lcom/sun/jersey/core/header/reader/HttpHeaderReader$Event;

    move-result-object v3

    .line 5
    sget-object v4, Lcom/sun/jersey/core/header/reader/HttpHeaderReader$Event;->QuotedString:Lcom/sun/jersey/core/header/reader/HttpHeaderReader$Event;

    if-ne v3, v4, :cond_0

    .line 6
    new-instance v3, Ljavax/ws/rs/core/EntityTag;

    invoke-virtual {v2}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->getEventValue()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v3, v2}, Ljavax/ws/rs/core/EntityTag;-><init>(Ljava/lang/String;)V

    return-object v3

    :catch_0
    move-exception v2

    goto :goto_0

    .line 7
    :cond_0
    sget-object v4, Lcom/sun/jersey/core/header/reader/HttpHeaderReader$Event;->Token:Lcom/sun/jersey/core/header/reader/HttpHeaderReader$Event;

    if-ne v3, v4, :cond_1

    .line 8
    invoke-virtual {v2}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->getEventValue()Ljava/lang/String;

    move-result-object v3

    const-string v4, "W"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_1

    const/16 v3, 0x2f

    .line 9
    invoke-virtual {v2, v3}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->nextSeparator(C)V

    .line 10
    new-instance v3, Ljavax/ws/rs/core/EntityTag;

    invoke-virtual {v2}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->nextQuotedString()Ljava/lang/String;

    move-result-object v2

    const/4 v4, 0x1

    invoke-direct {v3, v2, v4}, Ljavax/ws/rs/core/EntityTag;-><init>(Ljava/lang/String;Z)V
    :try_end_0
    .catch Ljava/text/ParseException; {:try_start_0 .. :try_end_0} :catch_0

    return-object v3

    .line 11
    :cond_1
    new-instance v2, Ljava/lang/IllegalArgumentException;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v2

    .line 12
    :goto_0
    new-instance v3, Ljava/lang/IllegalArgumentException;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v3, p1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v3

    .line 13
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "Entity tag is null"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public supports(Ljava/lang/Class;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)Z"
        }
    .end annotation

    .line 1
    const-class v0, Ljavax/ws/rs/core/EntityTag;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 p1, 0x0

    .line 8
    :goto_0
    return p1
.end method

.method public bridge synthetic toString(Ljava/lang/Object;)Ljava/lang/String;
    .locals 0

    .line 1
    check-cast p1, Ljavax/ws/rs/core/EntityTag;

    invoke-virtual {p0, p1}, Lcom/sun/jersey/core/impl/provider/header/EntityTagProvider;->toString(Ljavax/ws/rs/core/EntityTag;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public toString(Ljavax/ws/rs/core/EntityTag;)Ljava/lang/String;
    .locals 2

    .line 2
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 3
    invoke-virtual {p1}, Ljavax/ws/rs/core/EntityTag;->isWeak()Z

    move-result v1

    if-eqz v1, :cond_0

    .line 4
    const-string v1, "W/"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 5
    :cond_0
    invoke-virtual {p1}, Ljavax/ws/rs/core/EntityTag;->getValue()Ljava/lang/String;

    move-result-object p1

    invoke-static {v0, p1}, Lcom/sun/jersey/core/impl/provider/header/WriterUtil;->appendQuoted(Ljava/lang/StringBuilder;Ljava/lang/String;)V

    .line 6
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method
