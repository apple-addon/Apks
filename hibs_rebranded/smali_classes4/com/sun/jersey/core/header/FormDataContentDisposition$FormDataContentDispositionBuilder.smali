.class public Lcom/sun/jersey/core/header/FormDataContentDisposition$FormDataContentDispositionBuilder;
.super Lcom/sun/jersey/core/header/ContentDisposition$ContentDispositionBuilder;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/sun/jersey/core/header/FormDataContentDisposition;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "FormDataContentDispositionBuilder"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/sun/jersey/core/header/ContentDisposition$ContentDispositionBuilder<",
        "Lcom/sun/jersey/core/header/FormDataContentDisposition$FormDataContentDispositionBuilder;",
        "Lcom/sun/jersey/core/header/FormDataContentDisposition;",
        ">;"
    }
.end annotation


# instance fields
.field private name:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "form-data"

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/sun/jersey/core/header/ContentDisposition$ContentDispositionBuilder;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/sun/jersey/core/header/FormDataContentDisposition$FormDataContentDispositionBuilder;->name:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public bridge synthetic build()Lcom/sun/jersey/core/header/ContentDisposition;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/sun/jersey/core/header/FormDataContentDisposition$FormDataContentDispositionBuilder;->build()Lcom/sun/jersey/core/header/FormDataContentDisposition;

    move-result-object v0

    return-object v0
.end method

.method public build()Lcom/sun/jersey/core/header/FormDataContentDisposition;
    .locals 10

    .line 2
    new-instance v9, Lcom/sun/jersey/core/header/FormDataContentDisposition;

    iget-object v1, p0, Lcom/sun/jersey/core/header/ContentDisposition$ContentDispositionBuilder;->type:Ljava/lang/String;

    iget-object v2, p0, Lcom/sun/jersey/core/header/FormDataContentDisposition$FormDataContentDispositionBuilder;->name:Ljava/lang/String;

    iget-object v3, p0, Lcom/sun/jersey/core/header/ContentDisposition$ContentDispositionBuilder;->fileName:Ljava/lang/String;

    iget-object v4, p0, Lcom/sun/jersey/core/header/ContentDisposition$ContentDispositionBuilder;->creationDate:Ljava/util/Date;

    iget-object v5, p0, Lcom/sun/jersey/core/header/ContentDisposition$ContentDispositionBuilder;->modificationDate:Ljava/util/Date;

    iget-object v6, p0, Lcom/sun/jersey/core/header/ContentDisposition$ContentDispositionBuilder;->readDate:Ljava/util/Date;

    iget-wide v7, p0, Lcom/sun/jersey/core/header/ContentDisposition$ContentDispositionBuilder;->size:J

    move-object v0, v9

    invoke-direct/range {v0 .. v8}, Lcom/sun/jersey/core/header/FormDataContentDisposition;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;Ljava/util/Date;J)V

    return-object v9
.end method
