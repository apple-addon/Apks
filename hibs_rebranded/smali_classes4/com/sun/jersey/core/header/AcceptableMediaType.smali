.class public Lcom/sun/jersey/core/header/AcceptableMediaType;
.super Ljavax/ws/rs/core/MediaType;
.source "SourceFile"

# interfaces
.implements Lcom/sun/jersey/core/header/QualityFactor;


# instance fields
.field private final q:I


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Ljavax/ws/rs/core/MediaType;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    const/16 p1, 0x3e8

    .line 2
    iput p1, p0, Lcom/sun/jersey/core/header/AcceptableMediaType;->q:I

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
    iput p3, p0, Lcom/sun/jersey/core/header/AcceptableMediaType;->q:I

    return-void
.end method

.method public static valueOf(Lcom/sun/jersey/core/header/reader/HttpHeaderReader;)Lcom/sun/jersey/core/header/AcceptableMediaType;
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
    const/4 v2, 0x0

    .line 11
    invoke-virtual {p0, v1, v2}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->hasNextSeparator(CZ)Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0, v2}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->next(Z)Lcom/sun/jersey/core/header/reader/HttpHeaderReader$Event;

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->nextToken()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const-string v1, "*"

    .line 26
    .line 27
    :goto_0
    invoke-virtual {p0}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->hasNext()Z

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    const/16 v3, 0x3e8

    .line 32
    .line 33
    if-eqz v2, :cond_1

    .line 34
    .line 35
    invoke-static {p0}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->readParameters(Lcom/sun/jersey/core/header/reader/HttpHeaderReader;)Ljava/util/Map;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    if-eqz p0, :cond_2

    .line 40
    .line 41
    const-string v2, "q"

    .line 42
    .line 43
    invoke-interface {p0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    check-cast v2, Ljava/lang/String;

    .line 48
    .line 49
    if-eqz v2, :cond_2

    .line 50
    .line 51
    invoke-static {v2}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->readQualityFactor(Ljava/lang/String;)I

    .line 52
    .line 53
    .line 54
    move-result v3

    .line 55
    goto :goto_1

    .line 56
    :cond_1
    const/4 p0, 0x0

    .line 57
    :cond_2
    :goto_1
    new-instance v2, Lcom/sun/jersey/core/header/AcceptableMediaType;

    .line 58
    .line 59
    invoke-direct {v2, v0, v1, v3, p0}, Lcom/sun/jersey/core/header/AcceptableMediaType;-><init>(Ljava/lang/String;Ljava/lang/String;ILjava/util/Map;)V

    .line 60
    .line 61
    .line 62
    return-object v2
.end method


# virtual methods
.method public getQuality()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/sun/jersey/core/header/AcceptableMediaType;->q:I

    .line 2
    .line 3
    return v0
.end method
