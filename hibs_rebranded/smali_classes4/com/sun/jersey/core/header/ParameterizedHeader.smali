.class public Lcom/sun/jersey/core/header/ParameterizedHeader;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private parameters:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private value:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/sun/jersey/core/header/reader/HttpHeaderReader;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/text/ParseException;
        }
    .end annotation

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    invoke-virtual {p1}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->hasNext()Z

    .line 4
    const-string v0, ""

    iput-object v0, p0, Lcom/sun/jersey/core/header/ParameterizedHeader;->value:Ljava/lang/String;

    .line 5
    :goto_0
    invoke-virtual {p1}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    const/16 v0, 0x3b

    const/4 v1, 0x0

    invoke-virtual {p1, v0, v1}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->hasNextSeparator(CZ)Z

    move-result v0

    if-nez v0, :cond_0

    .line 6
    invoke-virtual {p1}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->next()Lcom/sun/jersey/core/header/reader/HttpHeaderReader$Event;

    .line 7
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v1, p0, Lcom/sun/jersey/core/header/ParameterizedHeader;->value:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->getEventValue()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/sun/jersey/core/header/ParameterizedHeader;->value:Ljava/lang/String;

    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {p1}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    .line 9
    invoke-static {p1}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->readParameters(Lcom/sun/jersey/core/header/reader/HttpHeaderReader;)Ljava/util/Map;

    move-result-object p1

    iput-object p1, p0, Lcom/sun/jersey/core/header/ParameterizedHeader;->parameters:Ljava/util/Map;

    .line 10
    :cond_1
    iget-object p1, p0, Lcom/sun/jersey/core/header/ParameterizedHeader;->parameters:Ljava/util/Map;

    if-nez p1, :cond_2

    .line 11
    invoke-static {}, Ljava/util/Collections;->emptyMap()Ljava/util/Map;

    move-result-object p1

    iput-object p1, p0, Lcom/sun/jersey/core/header/ParameterizedHeader;->parameters:Ljava/util/Map;

    goto :goto_1

    .line 12
    :cond_2
    invoke-static {p1}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    move-result-object p1

    iput-object p1, p0, Lcom/sun/jersey/core/header/ParameterizedHeader;->parameters:Ljava/util/Map;

    :goto_1
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/text/ParseException;
        }
    .end annotation

    .line 1
    invoke-static {p1}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->newInstance(Ljava/lang/String;)Lcom/sun/jersey/core/header/reader/HttpHeaderReader;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/sun/jersey/core/header/ParameterizedHeader;-><init>(Lcom/sun/jersey/core/header/reader/HttpHeaderReader;)V

    return-void
.end method


# virtual methods
.method public getParameters()Ljava/util/Map;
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
    iget-object v0, p0, Lcom/sun/jersey/core/header/ParameterizedHeader;->parameters:Ljava/util/Map;

    .line 2
    .line 3
    return-object v0
.end method

.method public getValue()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/header/ParameterizedHeader;->value:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
