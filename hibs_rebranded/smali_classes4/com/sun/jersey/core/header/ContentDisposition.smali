.class public Lcom/sun/jersey/core/header/ContentDisposition;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/sun/jersey/core/header/ContentDisposition$ContentDispositionBuilder;
    }
.end annotation


# instance fields
.field private creationDate:Ljava/util/Date;

.field private fileName:Ljava/lang/String;

.field private modificationDate:Ljava/util/Date;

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

.field private readDate:Ljava/util/Date;

.field private size:J

.field private type:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/sun/jersey/core/header/reader/HttpHeaderReader;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/text/ParseException;
        }
    .end annotation

    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    invoke-virtual {p1}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->hasNext()Z

    .line 11
    invoke-virtual {p1}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->nextToken()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/sun/jersey/core/header/ContentDisposition;->type:Ljava/lang/String;

    .line 12
    invoke-virtual {p1}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 13
    invoke-static {p1}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->readParameters(Lcom/sun/jersey/core/header/reader/HttpHeaderReader;)Ljava/util/Map;

    move-result-object p1

    iput-object p1, p0, Lcom/sun/jersey/core/header/ContentDisposition;->parameters:Ljava/util/Map;

    .line 14
    :cond_0
    iget-object p1, p0, Lcom/sun/jersey/core/header/ContentDisposition;->parameters:Ljava/util/Map;

    if-nez p1, :cond_1

    .line 15
    invoke-static {}, Ljava/util/Collections;->emptyMap()Ljava/util/Map;

    move-result-object p1

    iput-object p1, p0, Lcom/sun/jersey/core/header/ContentDisposition;->parameters:Ljava/util/Map;

    goto :goto_0

    .line 16
    :cond_1
    invoke-static {p1}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    move-result-object p1

    iput-object p1, p0, Lcom/sun/jersey/core/header/ContentDisposition;->parameters:Ljava/util/Map;

    .line 17
    :goto_0
    invoke-direct {p0}, Lcom/sun/jersey/core/header/ContentDisposition;->createParameters()V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/text/ParseException;
        }
    .end annotation

    .line 8
    invoke-static {p1}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->newInstance(Ljava/lang/String;)Lcom/sun/jersey/core/header/reader/HttpHeaderReader;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/sun/jersey/core/header/ContentDisposition;-><init>(Lcom/sun/jersey/core/header/reader/HttpHeaderReader;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;Ljava/util/Date;J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/sun/jersey/core/header/ContentDisposition;->type:Ljava/lang/String;

    .line 3
    iput-object p2, p0, Lcom/sun/jersey/core/header/ContentDisposition;->fileName:Ljava/lang/String;

    .line 4
    iput-object p3, p0, Lcom/sun/jersey/core/header/ContentDisposition;->creationDate:Ljava/util/Date;

    .line 5
    iput-object p4, p0, Lcom/sun/jersey/core/header/ContentDisposition;->modificationDate:Ljava/util/Date;

    .line 6
    iput-object p5, p0, Lcom/sun/jersey/core/header/ContentDisposition;->readDate:Ljava/util/Date;

    .line 7
    iput-wide p6, p0, Lcom/sun/jersey/core/header/ContentDisposition;->size:J

    return-void
.end method

.method private createDate(Ljava/lang/String;)Ljava/util/Date;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/text/ParseException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/header/ContentDisposition;->parameters:Ljava/util/Map;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Ljava/lang/String;

    .line 8
    .line 9
    if-nez p1, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    return-object p1

    .line 13
    :cond_0
    invoke-static {}, Lcom/sun/jersey/core/header/HttpDateFormat;->getPreferedDateFormat()Ljava/text/SimpleDateFormat;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0, p1}, Ljava/text/DateFormat;->parse(Ljava/lang/String;)Ljava/util/Date;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    return-object p1
.end method

.method private createLong(Ljava/lang/String;)J
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/text/ParseException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/header/ContentDisposition;->parameters:Ljava/util/Map;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Ljava/lang/String;

    .line 8
    .line 9
    if-nez p1, :cond_0

    .line 10
    .line 11
    const-wide/16 v0, -0x1

    .line 12
    .line 13
    return-wide v0

    .line 14
    :cond_0
    :try_start_0
    invoke-static {p1}, Ljava/lang/Long;->valueOf(Ljava/lang/String;)Ljava/lang/Long;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 19
    .line 20
    .line 21
    move-result-wide v0
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 22
    return-wide v0

    .line 23
    :catch_0
    new-instance v0, Ljava/text/ParseException;

    .line 24
    .line 25
    new-instance v1, Ljava/lang/StringBuilder;

    .line 26
    .line 27
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 28
    .line 29
    .line 30
    const-string v2, "Error parsing size parameter of value, "

    .line 31
    .line 32
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    const/4 v1, 0x0

    .line 43
    invoke-direct {v0, p1, v1}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    .line 44
    .line 45
    .line 46
    throw v0
.end method

.method private createParameters()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/text/ParseException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/header/ContentDisposition;->parameters:Ljava/util/Map;

    .line 2
    .line 3
    const-string v1, "filename"

    .line 4
    .line 5
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Ljava/lang/String;

    .line 10
    .line 11
    iput-object v0, p0, Lcom/sun/jersey/core/header/ContentDisposition;->fileName:Ljava/lang/String;

    .line 12
    .line 13
    const-string v0, "creation-date"

    .line 14
    .line 15
    invoke-direct {p0, v0}, Lcom/sun/jersey/core/header/ContentDisposition;->createDate(Ljava/lang/String;)Ljava/util/Date;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iput-object v0, p0, Lcom/sun/jersey/core/header/ContentDisposition;->creationDate:Ljava/util/Date;

    .line 20
    .line 21
    const-string v0, "modification-date"

    .line 22
    .line 23
    invoke-direct {p0, v0}, Lcom/sun/jersey/core/header/ContentDisposition;->createDate(Ljava/lang/String;)Ljava/util/Date;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iput-object v0, p0, Lcom/sun/jersey/core/header/ContentDisposition;->modificationDate:Ljava/util/Date;

    .line 28
    .line 29
    const-string v0, "read-date"

    .line 30
    .line 31
    invoke-direct {p0, v0}, Lcom/sun/jersey/core/header/ContentDisposition;->createDate(Ljava/lang/String;)Ljava/util/Date;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    iput-object v0, p0, Lcom/sun/jersey/core/header/ContentDisposition;->readDate:Ljava/util/Date;

    .line 36
    .line 37
    const-string v0, "size"

    .line 38
    .line 39
    invoke-direct {p0, v0}, Lcom/sun/jersey/core/header/ContentDisposition;->createLong(Ljava/lang/String;)J

    .line 40
    .line 41
    .line 42
    move-result-wide v0

    .line 43
    iput-wide v0, p0, Lcom/sun/jersey/core/header/ContentDisposition;->size:J

    .line 44
    .line 45
    return-void
.end method

.method public static type(Ljava/lang/String;)Lcom/sun/jersey/core/header/ContentDisposition$ContentDispositionBuilder;
    .locals 1

    .line 1
    new-instance v0, Lcom/sun/jersey/core/header/ContentDisposition$ContentDispositionBuilder;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/sun/jersey/core/header/ContentDisposition$ContentDispositionBuilder;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method


# virtual methods
.method public addDateParameter(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/util/Date;)V
    .locals 1

    .line 1
    if-eqz p3, :cond_0

    .line 2
    .line 3
    const-string v0, "; "

    .line 4
    .line 5
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    const-string p2, "=\""

    .line 12
    .line 13
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-static {}, Lcom/sun/jersey/core/header/HttpDateFormat;->getPreferedDateFormat()Ljava/text/SimpleDateFormat;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    invoke-virtual {p2, p3}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    const-string p2, "\""

    .line 28
    .line 29
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    :cond_0
    return-void
.end method

.method public addLongParameter(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/Long;)V
    .locals 5

    .line 1
    invoke-virtual {p3}, Ljava/lang/Long;->longValue()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    const-wide/16 v2, -0x1

    .line 6
    .line 7
    cmp-long v4, v0, v2

    .line 8
    .line 9
    if-eqz v4, :cond_0

    .line 10
    .line 11
    const-string v0, "; "

    .line 12
    .line 13
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    const/16 p2, 0x3d

    .line 20
    .line 21
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {p3}, Ljava/lang/Long;->longValue()J

    .line 25
    .line 26
    .line 27
    move-result-wide p2

    .line 28
    invoke-static {p2, p3}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p2

    .line 32
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    :cond_0
    return-void
.end method

.method public addStringParameter(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 1
    if-eqz p3, :cond_0

    .line 2
    .line 3
    const-string v0, "; "

    .line 4
    .line 5
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    const-string p2, "=\""

    .line 12
    .line 13
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    const-string p2, "\""

    .line 20
    .line 21
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method

.method public getCreationDate()Ljava/util/Date;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/header/ContentDisposition;->creationDate:Ljava/util/Date;

    .line 2
    .line 3
    return-object v0
.end method

.method public getFileName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/header/ContentDisposition;->fileName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getModificationDate()Ljava/util/Date;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/header/ContentDisposition;->modificationDate:Ljava/util/Date;

    .line 2
    .line 3
    return-object v0
.end method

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
    iget-object v0, p0, Lcom/sun/jersey/core/header/ContentDisposition;->parameters:Ljava/util/Map;

    .line 2
    .line 3
    return-object v0
.end method

.method public getReadDate()Ljava/util/Date;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/header/ContentDisposition;->readDate:Ljava/util/Date;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSize()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/sun/jersey/core/header/ContentDisposition;->size:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getType()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/header/ContentDisposition;->type:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/sun/jersey/core/header/ContentDisposition;->toStringBuffer()Ljava/lang/StringBuilder;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public toStringBuffer()Ljava/lang/StringBuilder;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/sun/jersey/core/header/ContentDisposition;->type:Ljava/lang/String;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    const-string v1, "filename"

    .line 12
    .line 13
    iget-object v2, p0, Lcom/sun/jersey/core/header/ContentDisposition;->fileName:Ljava/lang/String;

    .line 14
    .line 15
    invoke-virtual {p0, v0, v1, v2}, Lcom/sun/jersey/core/header/ContentDisposition;->addStringParameter(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    const-string v1, "creation-date"

    .line 19
    .line 20
    iget-object v2, p0, Lcom/sun/jersey/core/header/ContentDisposition;->creationDate:Ljava/util/Date;

    .line 21
    .line 22
    invoke-virtual {p0, v0, v1, v2}, Lcom/sun/jersey/core/header/ContentDisposition;->addDateParameter(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/util/Date;)V

    .line 23
    .line 24
    .line 25
    const-string v1, "modification-date"

    .line 26
    .line 27
    iget-object v2, p0, Lcom/sun/jersey/core/header/ContentDisposition;->modificationDate:Ljava/util/Date;

    .line 28
    .line 29
    invoke-virtual {p0, v0, v1, v2}, Lcom/sun/jersey/core/header/ContentDisposition;->addDateParameter(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/util/Date;)V

    .line 30
    .line 31
    .line 32
    const-string v1, "read-date"

    .line 33
    .line 34
    iget-object v2, p0, Lcom/sun/jersey/core/header/ContentDisposition;->readDate:Ljava/util/Date;

    .line 35
    .line 36
    invoke-virtual {p0, v0, v1, v2}, Lcom/sun/jersey/core/header/ContentDisposition;->addDateParameter(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/util/Date;)V

    .line 37
    .line 38
    .line 39
    iget-wide v1, p0, Lcom/sun/jersey/core/header/ContentDisposition;->size:J

    .line 40
    .line 41
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    const-string v2, "size"

    .line 46
    .line 47
    invoke-virtual {p0, v0, v2, v1}, Lcom/sun/jersey/core/header/ContentDisposition;->addLongParameter(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/Long;)V

    .line 48
    .line 49
    .line 50
    return-object v0
.end method
