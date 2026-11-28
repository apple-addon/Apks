.class public Lcom/sun/jersey/core/header/FormDataContentDisposition;
.super Lcom/sun/jersey/core/header/ContentDisposition;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/sun/jersey/core/header/FormDataContentDisposition$FormDataContentDispositionBuilder;
    }
.end annotation


# instance fields
.field private name:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/sun/jersey/core/header/reader/HttpHeaderReader;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/text/ParseException;
        }
    .end annotation

    .line 7
    invoke-direct {p0, p1}, Lcom/sun/jersey/core/header/ContentDisposition;-><init>(Lcom/sun/jersey/core/header/reader/HttpHeaderReader;)V

    .line 8
    invoke-virtual {p0}, Lcom/sun/jersey/core/header/ContentDisposition;->getType()Ljava/lang/String;

    move-result-object p1

    const-string v0, "form-data"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_1

    .line 9
    invoke-virtual {p0}, Lcom/sun/jersey/core/header/ContentDisposition;->getParameters()Ljava/util/Map;

    move-result-object p1

    const-string v0, "name"

    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    iput-object p1, p0, Lcom/sun/jersey/core/header/FormDataContentDisposition;->name:Ljava/lang/String;

    if-eqz p1, :cond_0

    return-void

    .line 10
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "The name parameter is not present"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 11
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "The content dispostion type is not equal to form-data"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/text/ParseException;
        }
    .end annotation

    .line 6
    invoke-static {p1}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->newInstance(Ljava/lang/String;)Lcom/sun/jersey/core/header/reader/HttpHeaderReader;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/sun/jersey/core/header/FormDataContentDisposition;-><init>(Lcom/sun/jersey/core/header/reader/HttpHeaderReader;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;Ljava/util/Date;J)V
    .locals 9

    move-object v0, p2

    move-object v1, p0

    move-object v2, p1

    move-object v3, p3

    move-object v4, p4

    move-object v5, p5

    move-object v6, p6

    move-wide/from16 v7, p7

    .line 1
    invoke-direct/range {v1 .. v8}, Lcom/sun/jersey/core/header/ContentDisposition;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;Ljava/util/Date;J)V

    .line 2
    iput-object v0, v1, Lcom/sun/jersey/core/header/FormDataContentDisposition;->name:Ljava/lang/String;

    .line 3
    invoke-virtual {p0}, Lcom/sun/jersey/core/header/ContentDisposition;->getType()Ljava/lang/String;

    move-result-object v2

    const-string v3, "form-data"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_1

    if-eqz v0, :cond_0

    return-void

    .line 4
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v2, "The name parameter is not present"

    invoke-direct {v0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 5
    :cond_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v2, "The content dispostion type is not equal to form-data"

    invoke-direct {v0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static name(Ljava/lang/String;)Lcom/sun/jersey/core/header/FormDataContentDisposition$FormDataContentDispositionBuilder;
    .locals 1

    .line 1
    new-instance v0, Lcom/sun/jersey/core/header/FormDataContentDisposition$FormDataContentDispositionBuilder;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/sun/jersey/core/header/FormDataContentDisposition$FormDataContentDispositionBuilder;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method


# virtual methods
.method public getName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/header/FormDataContentDisposition;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public toStringBuffer()Ljava/lang/StringBuilder;
    .locals 3

    .line 1
    invoke-super {p0}, Lcom/sun/jersey/core/header/ContentDisposition;->toStringBuffer()Ljava/lang/StringBuilder;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "name"

    .line 6
    .line 7
    iget-object v2, p0, Lcom/sun/jersey/core/header/FormDataContentDisposition;->name:Ljava/lang/String;

    .line 8
    .line 9
    invoke-virtual {p0, v0, v1, v2}, Lcom/sun/jersey/core/header/ContentDisposition;->addStringParameter(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method
