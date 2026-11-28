.class public Lcom/sun/jersey/core/header/AcceptableLanguageTag;
.super Lcom/sun/jersey/core/header/LanguageTag;
.source "SourceFile"

# interfaces
.implements Lcom/sun/jersey/core/header/QualityFactor;


# instance fields
.field protected quality:I


# direct methods
.method public constructor <init>(Lcom/sun/jersey/core/header/reader/HttpHeaderReader;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/text/ParseException;
        }
    .end annotation

    .line 4
    invoke-direct {p0}, Lcom/sun/jersey/core/header/LanguageTag;-><init>()V

    const/16 v0, 0x3e8

    .line 5
    iput v0, p0, Lcom/sun/jersey/core/header/AcceptableLanguageTag;->quality:I

    .line 6
    invoke-virtual {p1}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->hasNext()Z

    .line 7
    invoke-virtual {p1}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->nextToken()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/sun/jersey/core/header/LanguageTag;->tag:Ljava/lang/String;

    .line 8
    const-string v1, "*"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    .line 9
    iget-object v0, p0, Lcom/sun/jersey/core/header/LanguageTag;->tag:Ljava/lang/String;

    invoke-virtual {p0, v0}, Lcom/sun/jersey/core/header/LanguageTag;->parse(Ljava/lang/String;)V

    goto :goto_0

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/sun/jersey/core/header/LanguageTag;->tag:Ljava/lang/String;

    iput-object v0, p0, Lcom/sun/jersey/core/header/LanguageTag;->primaryTag:Ljava/lang/String;

    .line 11
    :goto_0
    invoke-virtual {p1}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    .line 12
    invoke-static {p1}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->readQualityFactorParameter(Lcom/sun/jersey/core/header/reader/HttpHeaderReader;)I

    move-result p1

    iput p1, p0, Lcom/sun/jersey/core/header/AcceptableLanguageTag;->quality:I

    :cond_1
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/text/ParseException;
        }
    .end annotation

    .line 3
    invoke-static {p1}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->newInstance(Ljava/lang/String;)Lcom/sun/jersey/core/header/reader/HttpHeaderReader;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/sun/jersey/core/header/AcceptableLanguageTag;-><init>(Lcom/sun/jersey/core/header/reader/HttpHeaderReader;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/sun/jersey/core/header/LanguageTag;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    const/16 p1, 0x3e8

    .line 2
    iput p1, p0, Lcom/sun/jersey/core/header/AcceptableLanguageTag;->quality:I

    return-void
.end method


# virtual methods
.method public getQuality()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/sun/jersey/core/header/AcceptableLanguageTag;->quality:I

    .line 2
    .line 3
    return v0
.end method
