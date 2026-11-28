.class public Lcom/sun/jersey/core/header/Token;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field protected token:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Lcom/sun/jersey/core/header/reader/HttpHeaderReader;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/text/ParseException;
        }
    .end annotation

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    invoke-virtual {p1}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->hasNext()Z

    .line 5
    invoke-virtual {p1}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->nextToken()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/sun/jersey/core/header/Token;->token:Ljava/lang/String;

    .line 6
    invoke-virtual {p1}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->hasNext()Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    .line 7
    :cond_0
    new-instance v0, Ljava/text/ParseException;

    const-string v1, "Invalid token"

    invoke-virtual {p1}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->getIndex()I

    move-result p1

    invoke-direct {v0, v1, p1}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    throw v0
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/text/ParseException;
        }
    .end annotation

    .line 2
    invoke-static {p1}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->newInstance(Ljava/lang/String;)Lcom/sun/jersey/core/header/reader/HttpHeaderReader;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/sun/jersey/core/header/Token;-><init>(Lcom/sun/jersey/core/header/reader/HttpHeaderReader;)V

    return-void
.end method


# virtual methods
.method public getToken()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/header/Token;->token:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final isCompatible(Ljava/lang/String;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/header/Token;->token:Ljava/lang/String;

    .line 2
    .line 3
    const-string v1, "*"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    return p1

    .line 13
    :cond_0
    iget-object v0, p0, Lcom/sun/jersey/core/header/Token;->token:Ljava/lang/String;

    .line 14
    .line 15
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    return p1
.end method
