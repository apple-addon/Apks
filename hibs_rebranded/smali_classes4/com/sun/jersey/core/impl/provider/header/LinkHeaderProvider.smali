.class public Lcom/sun/jersey/core/impl/provider/header/LinkHeaderProvider;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/sun/jersey/spi/HeaderDelegateProvider;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/sun/jersey/spi/HeaderDelegateProvider<",
        "Lcom/sun/jersey/core/header/LinkHeader;",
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
.method public fromString(Ljava/lang/String;)Lcom/sun/jersey/core/header/LinkHeader;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalArgumentException;
        }
    .end annotation

    .line 2
    invoke-static {p1}, Lcom/sun/jersey/core/header/LinkHeader;->valueOf(Ljava/lang/String;)Lcom/sun/jersey/core/header/LinkHeader;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic fromString(Ljava/lang/String;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalArgumentException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/sun/jersey/core/impl/provider/header/LinkHeaderProvider;->fromString(Ljava/lang/String;)Lcom/sun/jersey/core/header/LinkHeader;

    move-result-object p1

    return-object p1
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
    const-class v0, Lcom/sun/jersey/core/header/LinkHeader;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public toString(Lcom/sun/jersey/core/header/LinkHeader;)Ljava/lang/String;
    .locals 0

    .line 2
    invoke-virtual {p1}, Lcom/sun/jersey/core/header/LinkHeader;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic toString(Ljava/lang/Object;)Ljava/lang/String;
    .locals 0

    .line 1
    check-cast p1, Lcom/sun/jersey/core/header/LinkHeader;

    invoke-virtual {p0, p1}, Lcom/sun/jersey/core/impl/provider/header/LinkHeaderProvider;->toString(Lcom/sun/jersey/core/header/LinkHeader;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method
