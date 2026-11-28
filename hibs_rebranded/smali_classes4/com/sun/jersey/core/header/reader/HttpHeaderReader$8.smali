.class final Lcom/sun/jersey/core/header/reader/HttpHeaderReader$8;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/sun/jersey/core/header/reader/HttpHeaderReader$ListElementCreator;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/sun/jersey/core/header/reader/HttpHeaderReader;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/sun/jersey/core/header/reader/HttpHeaderReader$ListElementCreator<",
        "Lcom/sun/jersey/core/header/AcceptableLanguageTag;",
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
.method public create(Lcom/sun/jersey/core/header/reader/HttpHeaderReader;)Lcom/sun/jersey/core/header/AcceptableLanguageTag;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/text/ParseException;
        }
    .end annotation

    .line 2
    new-instance v0, Lcom/sun/jersey/core/header/AcceptableLanguageTag;

    invoke-direct {v0, p1}, Lcom/sun/jersey/core/header/AcceptableLanguageTag;-><init>(Lcom/sun/jersey/core/header/reader/HttpHeaderReader;)V

    return-object v0
.end method

.method public bridge synthetic create(Lcom/sun/jersey/core/header/reader/HttpHeaderReader;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/text/ParseException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader$8;->create(Lcom/sun/jersey/core/header/reader/HttpHeaderReader;)Lcom/sun/jersey/core/header/AcceptableLanguageTag;

    move-result-object p1

    return-object p1
.end method
