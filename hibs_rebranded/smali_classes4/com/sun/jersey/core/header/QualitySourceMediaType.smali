.class public Lcom/sun/jersey/core/header/QualitySourceMediaType;
.super Ljavax/ws/rs/core/MediaType;
.source "SourceFile"


# static fields
.field public static final DEFAULT_QUALITY_SOURCE_FACTOR:I = 0x3e8

.field public static final QUALITY_SOURCE_FACTOR:Ljava/lang/String; = "qs"


# instance fields
.field private final qs:I


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Ljavax/ws/rs/core/MediaType;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    const/16 p1, 0x3e8

    .line 2
    iput p1, p0, Lcom/sun/jersey/core/header/QualitySourceMediaType;->qs:I

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;ILjava/util/Map;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 3
    invoke-direct {p0, p1, p2, p4}, Ljavax/ws/rs/core/MediaType;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V

    .line 4
    iput p3, p0, Lcom/sun/jersey/core/header/QualitySourceMediaType;->qs:I

    return-void
.end method

.method public constructor <init>(Ljavax/ws/rs/core/MediaType;)V
    .locals 3

    .line 5
    invoke-virtual {p1}, Ljavax/ws/rs/core/MediaType;->getType()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1}, Ljavax/ws/rs/core/MediaType;->getSubtype()Ljava/lang/String;

    move-result-object v1

    invoke-static {p1}, Lcom/sun/jersey/core/header/QualitySourceMediaType;->getQs(Ljavax/ws/rs/core/MediaType;)I

    move-result v2

    invoke-virtual {p1}, Ljavax/ws/rs/core/MediaType;->getParameters()Ljava/util/Map;

    move-result-object p1

    invoke-direct {p0, v0, v1, v2, p1}, Lcom/sun/jersey/core/header/QualitySourceMediaType;-><init>(Ljava/lang/String;Ljava/lang/String;ILjava/util/Map;)V

    return-void
.end method

.method private static getQs(Ljava/lang/String;)I
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/text/ParseException;
        }
    .end annotation

    .line 3
    const-string v0, "The quality source (qs) value, "

    if-nez p0, :cond_0

    const/16 p0, 0x3e8

    return p0

    :cond_0
    const/4 v1, 0x0

    .line 4
    :try_start_0
    invoke-static {p0}, Ljava/lang/Float;->valueOf(Ljava/lang/String;)Ljava/lang/Float;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    move-result v2

    float-to-double v2, v2

    const-wide v4, 0x408f400000000000L    # 1000.0

    mul-double v2, v2, v4

    double-to-int v2, v2

    if-ltz v2, :cond_1

    return v2

    .line 5
    :cond_1
    new-instance v2, Ljava/text/ParseException;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v4, ", must be non-negative number"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-direct {v2, v3, v1}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    throw v2
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    move-exception v2

    .line 6
    new-instance v3, Ljava/text/ParseException;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p0, ", is not a valid value"

    invoke-virtual {v4, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v3, p0, v1}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    .line 7
    invoke-virtual {v3, v2}, Ljava/lang/Throwable;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 8
    throw v3
.end method

.method private static getQs(Ljavax/ws/rs/core/MediaType;)I
    .locals 1

    .line 1
    :try_start_0
    invoke-virtual {p0}, Ljavax/ws/rs/core/MediaType;->getParameters()Ljava/util/Map;

    move-result-object p0

    const-string v0, "qs"

    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/String;

    invoke-static {p0}, Lcom/sun/jersey/core/header/QualitySourceMediaType;->getQs(Ljava/lang/String;)I

    move-result p0
    :try_end_0
    .catch Ljava/text/ParseException; {:try_start_0 .. :try_end_0} :catch_0

    return p0

    :catch_0
    move-exception p0

    .line 2
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/Throwable;)V

    throw v0
.end method

.method public static getQualitySource(Ljavax/ws/rs/core/MediaType;)I
    .locals 1

    .line 2
    instance-of v0, p0, Lcom/sun/jersey/core/header/QualitySourceMediaType;

    if-eqz v0, :cond_0

    .line 3
    check-cast p0, Lcom/sun/jersey/core/header/QualitySourceMediaType;

    .line 4
    invoke-virtual {p0}, Lcom/sun/jersey/core/header/QualitySourceMediaType;->getQualitySource()I

    move-result p0

    return p0

    .line 5
    :cond_0
    invoke-static {p0}, Lcom/sun/jersey/core/header/QualitySourceMediaType;->getQs(Ljavax/ws/rs/core/MediaType;)I

    move-result p0

    return p0
.end method

.method public static valueOf(Lcom/sun/jersey/core/header/reader/HttpHeaderReader;)Lcom/sun/jersey/core/header/QualitySourceMediaType;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/text/ParseException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->hasNext()Z

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->nextToken()Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    const/16 v1, 0x2f

    .line 9
    .line 10
    invoke-virtual {p0, v1}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->nextSeparator(C)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->nextToken()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {p0}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->hasNext()Z

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    const/16 v3, 0x3e8

    .line 22
    .line 23
    if-eqz v2, :cond_0

    .line 24
    .line 25
    invoke-static {p0}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->readParameters(Lcom/sun/jersey/core/header/reader/HttpHeaderReader;)Ljava/util/Map;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    if-eqz p0, :cond_1

    .line 30
    .line 31
    const-string v2, "qs"

    .line 32
    .line 33
    invoke-interface {p0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    check-cast v2, Ljava/lang/String;

    .line 38
    .line 39
    invoke-static {v2}, Lcom/sun/jersey/core/header/QualitySourceMediaType;->getQs(Ljava/lang/String;)I

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    goto :goto_0

    .line 44
    :cond_0
    const/4 p0, 0x0

    .line 45
    :cond_1
    :goto_0
    new-instance v2, Lcom/sun/jersey/core/header/QualitySourceMediaType;

    .line 46
    .line 47
    invoke-direct {v2, v0, v1, v3, p0}, Lcom/sun/jersey/core/header/QualitySourceMediaType;-><init>(Ljava/lang/String;Ljava/lang/String;ILjava/util/Map;)V

    .line 48
    .line 49
    .line 50
    return-object v2
.end method


# virtual methods
.method public getQualitySource()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/sun/jersey/core/header/QualitySourceMediaType;->qs:I

    return v0
.end method
