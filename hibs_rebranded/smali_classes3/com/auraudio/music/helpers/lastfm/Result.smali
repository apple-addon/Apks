.class public Lcom/auraudio/music/helpers/lastfm/Result;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/helpers/lastfm/Result$Status;
    }
.end annotation


# instance fields
.field protected errorCode:I

.field protected errorMessage:Ljava/lang/String;

.field protected httpErrorCode:I

.field protected resultDocument:Lorg/w3c/dom/Document;

.field protected status:Lcom/auraudio/music/helpers/lastfm/Result$Status;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 1

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 8
    iput-object v0, p0, Lcom/auraudio/music/helpers/lastfm/Result;->errorMessage:Ljava/lang/String;

    const/4 v0, -0x1

    .line 9
    iput v0, p0, Lcom/auraudio/music/helpers/lastfm/Result;->errorCode:I

    .line 10
    iput v0, p0, Lcom/auraudio/music/helpers/lastfm/Result;->httpErrorCode:I

    .line 11
    sget-object v0, Lcom/auraudio/music/helpers/lastfm/Result$Status;->FAILED:Lcom/auraudio/music/helpers/lastfm/Result$Status;

    iput-object v0, p0, Lcom/auraudio/music/helpers/lastfm/Result;->status:Lcom/auraudio/music/helpers/lastfm/Result$Status;

    .line 12
    iput-object p1, p0, Lcom/auraudio/music/helpers/lastfm/Result;->errorMessage:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Lorg/w3c/dom/Document;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/auraudio/music/helpers/lastfm/Result;->errorMessage:Ljava/lang/String;

    const/4 v0, -0x1

    .line 3
    iput v0, p0, Lcom/auraudio/music/helpers/lastfm/Result;->errorCode:I

    .line 4
    iput v0, p0, Lcom/auraudio/music/helpers/lastfm/Result;->httpErrorCode:I

    .line 5
    sget-object v0, Lcom/auraudio/music/helpers/lastfm/Result$Status;->OK:Lcom/auraudio/music/helpers/lastfm/Result$Status;

    iput-object v0, p0, Lcom/auraudio/music/helpers/lastfm/Result;->status:Lcom/auraudio/music/helpers/lastfm/Result$Status;

    .line 6
    iput-object p1, p0, Lcom/auraudio/music/helpers/lastfm/Result;->resultDocument:Lorg/w3c/dom/Document;

    return-void
.end method

.method public static createHttpErrorResult(ILjava/lang/String;)Lcom/auraudio/music/helpers/lastfm/Result;
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/helpers/lastfm/Result;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lcom/auraudio/music/helpers/lastfm/Result;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput p0, v0, Lcom/auraudio/music/helpers/lastfm/Result;->httpErrorCode:I

    .line 7
    .line 8
    return-object v0
.end method

.method public static createOkResult(Lorg/w3c/dom/Document;)Lcom/auraudio/music/helpers/lastfm/Result;
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/helpers/lastfm/Result;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/helpers/lastfm/Result;-><init>(Lorg/w3c/dom/Document;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static createRestErrorResult(ILjava/lang/String;)Lcom/auraudio/music/helpers/lastfm/Result;
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/helpers/lastfm/Result;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lcom/auraudio/music/helpers/lastfm/Result;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput p0, v0, Lcom/auraudio/music/helpers/lastfm/Result;->errorCode:I

    .line 7
    .line 8
    return-object v0
.end method


# virtual methods
.method public getContentElement()Lcom/auraudio/music/helpers/DomElement;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/helpers/lastfm/Result;->isSuccessful()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    return-object v0

    .line 9
    :cond_0
    new-instance v0, Lcom/auraudio/music/helpers/DomElement;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/helpers/lastfm/Result;->resultDocument:Lorg/w3c/dom/Document;

    .line 12
    .line 13
    invoke-interface {v1}, Lorg/w3c/dom/Document;->getDocumentElement()Lorg/w3c/dom/Element;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-direct {v0, v1}, Lcom/auraudio/music/helpers/DomElement;-><init>(Lorg/w3c/dom/Element;)V

    .line 18
    .line 19
    .line 20
    const-string v1, "*"

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Lcom/auraudio/music/helpers/DomElement;->getChild(Ljava/lang/String;)Lcom/auraudio/music/helpers/DomElement;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    return-object v0
.end method

.method public getErrorCode()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/helpers/lastfm/Result;->errorCode:I

    .line 2
    .line 3
    return v0
.end method

.method public getErrorMessage()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/lastfm/Result;->errorMessage:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getHttpErrorCode()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/helpers/lastfm/Result;->httpErrorCode:I

    .line 2
    .line 3
    return v0
.end method

.method public getResultDocument()Lorg/w3c/dom/Document;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/lastfm/Result;->resultDocument:Lorg/w3c/dom/Document;

    .line 2
    .line 3
    return-object v0
.end method

.method public getStatus()Lcom/auraudio/music/helpers/lastfm/Result$Status;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/lastfm/Result;->status:Lcom/auraudio/music/helpers/lastfm/Result$Status;

    .line 2
    .line 3
    return-object v0
.end method

.method public isSuccessful()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/lastfm/Result;->status:Lcom/auraudio/music/helpers/lastfm/Result$Status;

    .line 2
    .line 3
    sget-object v1, Lcom/auraudio/music/helpers/lastfm/Result$Status;->OK:Lcom/auraudio/music/helpers/lastfm/Result$Status;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "Result[isSuccessful="

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/auraudio/music/helpers/lastfm/Result;->isSuccessful()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    const-string v1, ", errorCode="

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    iget v1, p0, Lcom/auraudio/music/helpers/lastfm/Result;->errorCode:I

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    const-string v1, ", httpErrorCode="

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    iget v1, p0, Lcom/auraudio/music/helpers/lastfm/Result;->httpErrorCode:I

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    const-string v1, ", errorMessage="

    .line 39
    .line 40
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    iget-object v1, p0, Lcom/auraudio/music/helpers/lastfm/Result;->errorMessage:Ljava/lang/String;

    .line 44
    .line 45
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    const-string v1, ", status="

    .line 49
    .line 50
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    iget-object v1, p0, Lcom/auraudio/music/helpers/lastfm/Result;->status:Lcom/auraudio/music/helpers/lastfm/Result$Status;

    .line 54
    .line 55
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    const-string v1, "]"

    .line 59
    .line 60
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    return-object v0
.end method
