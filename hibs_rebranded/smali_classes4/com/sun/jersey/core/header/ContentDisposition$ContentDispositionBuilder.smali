.class public Lcom/sun/jersey/core/header/ContentDisposition$ContentDispositionBuilder;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/sun/jersey/core/header/ContentDisposition;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "ContentDispositionBuilder"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Lcom/sun/jersey/core/header/ContentDisposition$ContentDispositionBuilder;",
        "V:",
        "Lcom/sun/jersey/core/header/ContentDisposition;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field protected creationDate:Ljava/util/Date;

.field protected fileName:Ljava/lang/String;

.field protected modificationDate:Ljava/util/Date;

.field protected readDate:Ljava/util/Date;

.field protected size:J

.field protected type:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-wide/16 v0, -0x1

    .line 5
    .line 6
    iput-wide v0, p0, Lcom/sun/jersey/core/header/ContentDisposition$ContentDispositionBuilder;->size:J

    .line 7
    .line 8
    iput-object p1, p0, Lcom/sun/jersey/core/header/ContentDisposition$ContentDispositionBuilder;->type:Ljava/lang/String;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public build()Lcom/sun/jersey/core/header/ContentDisposition;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TV;"
        }
    .end annotation

    .line 1
    new-instance v8, Lcom/sun/jersey/core/header/ContentDisposition;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/sun/jersey/core/header/ContentDisposition$ContentDispositionBuilder;->type:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/sun/jersey/core/header/ContentDisposition$ContentDispositionBuilder;->fileName:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/sun/jersey/core/header/ContentDisposition$ContentDispositionBuilder;->creationDate:Ljava/util/Date;

    .line 8
    .line 9
    iget-object v4, p0, Lcom/sun/jersey/core/header/ContentDisposition$ContentDispositionBuilder;->modificationDate:Ljava/util/Date;

    .line 10
    .line 11
    iget-object v5, p0, Lcom/sun/jersey/core/header/ContentDisposition$ContentDispositionBuilder;->readDate:Ljava/util/Date;

    .line 12
    .line 13
    iget-wide v6, p0, Lcom/sun/jersey/core/header/ContentDisposition$ContentDispositionBuilder;->size:J

    .line 14
    .line 15
    move-object v0, v8

    .line 16
    invoke-direct/range {v0 .. v7}, Lcom/sun/jersey/core/header/ContentDisposition;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;Ljava/util/Date;J)V

    .line 17
    .line 18
    .line 19
    return-object v8
.end method

.method public creationDate(Ljava/util/Date;)Lcom/sun/jersey/core/header/ContentDisposition$ContentDispositionBuilder;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Date;",
            ")TT;"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/sun/jersey/core/header/ContentDisposition$ContentDispositionBuilder;->creationDate:Ljava/util/Date;

    .line 2
    .line 3
    return-object p0
.end method

.method public fileName(Ljava/lang/String;)Lcom/sun/jersey/core/header/ContentDisposition$ContentDispositionBuilder;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")TT;"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/sun/jersey/core/header/ContentDisposition$ContentDispositionBuilder;->fileName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public modificationDate(Ljava/util/Date;)Lcom/sun/jersey/core/header/ContentDisposition$ContentDispositionBuilder;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Date;",
            ")TT;"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/sun/jersey/core/header/ContentDisposition$ContentDispositionBuilder;->modificationDate:Ljava/util/Date;

    .line 2
    .line 3
    return-object p0
.end method

.method public readDate(Ljava/util/Date;)Lcom/sun/jersey/core/header/ContentDisposition$ContentDispositionBuilder;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Date;",
            ")TT;"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/sun/jersey/core/header/ContentDisposition$ContentDispositionBuilder;->readDate:Ljava/util/Date;

    .line 2
    .line 3
    return-object p0
.end method

.method public size(J)Lcom/sun/jersey/core/header/ContentDisposition$ContentDispositionBuilder;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)TT;"
        }
    .end annotation

    .line 1
    iput-wide p1, p0, Lcom/sun/jersey/core/header/ContentDisposition$ContentDispositionBuilder;->size:J

    .line 2
    .line 3
    return-object p0
.end method
