.class public Lcom/sun/jersey/core/impl/provider/header/NewCookieProvider;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/sun/jersey/spi/HeaderDelegateProvider;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/sun/jersey/spi/HeaderDelegateProvider<",
        "Ljavax/ws/rs/core/NewCookie;",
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
    invoke-virtual {p0, p1}, Lcom/sun/jersey/core/impl/provider/header/NewCookieProvider;->fromString(Ljava/lang/String;)Ljavax/ws/rs/core/NewCookie;

    move-result-object p1

    return-object p1
.end method

.method public fromString(Ljava/lang/String;)Ljavax/ws/rs/core/NewCookie;
    .locals 1

    if-eqz p1, :cond_0

    .line 2
    invoke-static {p1}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->readNewCookie(Ljava/lang/String;)Ljavax/ws/rs/core/NewCookie;

    move-result-object p1

    return-object p1

    .line 3
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "NewCookie is null"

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
    const-class v0, Ljavax/ws/rs/core/NewCookie;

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
    check-cast p1, Ljavax/ws/rs/core/NewCookie;

    invoke-virtual {p0, p1}, Lcom/sun/jersey/core/impl/provider/header/NewCookieProvider;->toString(Ljavax/ws/rs/core/NewCookie;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public toString(Ljavax/ws/rs/core/NewCookie;)Ljava/lang/String;
    .locals 3

    .line 2
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 3
    invoke-virtual {p1}, Ljavax/ws/rs/core/Cookie;->getName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v1, 0x3d

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 4
    invoke-virtual {p1}, Ljavax/ws/rs/core/Cookie;->getValue()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lcom/sun/jersey/core/impl/provider/header/WriterUtil;->appendQuotedIfWhitespace(Ljava/lang/StringBuilder;Ljava/lang/String;)V

    .line 5
    const-string v1, ";"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "Version="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljavax/ws/rs/core/Cookie;->getVersion()I

    move-result v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 6
    invoke-virtual {p1}, Ljavax/ws/rs/core/NewCookie;->getComment()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_0

    .line 7
    const-string v1, ";Comment="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 8
    invoke-virtual {p1}, Ljavax/ws/rs/core/NewCookie;->getComment()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lcom/sun/jersey/core/impl/provider/header/WriterUtil;->appendQuotedIfWhitespace(Ljava/lang/StringBuilder;Ljava/lang/String;)V

    .line 9
    :cond_0
    invoke-virtual {p1}, Ljavax/ws/rs/core/Cookie;->getDomain()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_1

    .line 10
    const-string v1, ";Domain="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    invoke-virtual {p1}, Ljavax/ws/rs/core/Cookie;->getDomain()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lcom/sun/jersey/core/impl/provider/header/WriterUtil;->appendQuotedIfWhitespace(Ljava/lang/StringBuilder;Ljava/lang/String;)V

    .line 12
    :cond_1
    invoke-virtual {p1}, Ljavax/ws/rs/core/Cookie;->getPath()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_2

    .line 13
    const-string v1, ";Path="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    invoke-virtual {p1}, Ljavax/ws/rs/core/Cookie;->getPath()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lcom/sun/jersey/core/impl/provider/header/WriterUtil;->appendQuotedIfWhitespace(Ljava/lang/StringBuilder;Ljava/lang/String;)V

    .line 15
    :cond_2
    invoke-virtual {p1}, Ljavax/ws/rs/core/NewCookie;->getMaxAge()I

    move-result v1

    const/4 v2, -0x1

    if-eq v1, v2, :cond_3

    .line 16
    const-string v1, ";Max-Age="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    invoke-virtual {p1}, Ljavax/ws/rs/core/NewCookie;->getMaxAge()I

    move-result v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 18
    :cond_3
    invoke-virtual {p1}, Ljavax/ws/rs/core/NewCookie;->isSecure()Z

    move-result p1

    if-eqz p1, :cond_4

    .line 19
    const-string p1, ";Secure"

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    :cond_4
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method
