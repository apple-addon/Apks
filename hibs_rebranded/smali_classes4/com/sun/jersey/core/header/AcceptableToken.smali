.class public Lcom/sun/jersey/core/header/AcceptableToken;
.super Lcom/sun/jersey/core/header/Token;
.source "SourceFile"

# interfaces
.implements Lcom/sun/jersey/core/header/QualityFactor;


# instance fields
.field protected quality:I


# direct methods
.method public constructor <init>(Lcom/sun/jersey/core/header/reader/HttpHeaderReader;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/text/ParseException;
        }
    .end annotation

    .line 2
    invoke-direct {p0}, Lcom/sun/jersey/core/header/Token;-><init>()V

    const/16 v0, 0x3e8

    .line 3
    iput v0, p0, Lcom/sun/jersey/core/header/AcceptableToken;->quality:I

    .line 4
    invoke-virtual {p1}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->hasNext()Z

    .line 5
    invoke-virtual {p1}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->nextToken()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/sun/jersey/core/header/Token;->token:Ljava/lang/String;

    .line 6
    invoke-virtual {p1}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 7
    invoke-static {p1}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->readQualityFactorParameter(Lcom/sun/jersey/core/header/reader/HttpHeaderReader;)I

    move-result p1

    iput p1, p0, Lcom/sun/jersey/core/header/AcceptableToken;->quality:I

    :cond_0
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

    invoke-direct {p0, p1}, Lcom/sun/jersey/core/header/AcceptableToken;-><init>(Lcom/sun/jersey/core/header/reader/HttpHeaderReader;)V

    return-void
.end method


# virtual methods
.method public getQuality()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/sun/jersey/core/header/AcceptableToken;->quality:I

    .line 2
    .line 3
    return v0
.end method
