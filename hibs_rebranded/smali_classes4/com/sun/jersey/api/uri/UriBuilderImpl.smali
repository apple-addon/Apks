.class public Lcom/sun/jersey/api/uri/UriBuilderImpl;
.super Ljavax/ws/rs/core/UriBuilder;
.source "SourceFile"


# instance fields
.field private authority:Ljava/lang/String;

.field private fragment:Ljava/lang/String;

.field private host:Ljava/lang/String;

.field private matrixParams:Ljavax/ws/rs/core/MultivaluedMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljavax/ws/rs/core/MultivaluedMap<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final path:Ljava/lang/StringBuilder;

.field private port:I

.field private final query:Ljava/lang/StringBuilder;

.field private queryParams:Ljavax/ws/rs/core/MultivaluedMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljavax/ws/rs/core/MultivaluedMap<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private scheme:Ljava/lang/String;

.field private ssp:Ljava/lang/String;

.field private userInfo:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljavax/ws/rs/core/UriBuilder;-><init>()V

    const/4 v0, -0x1

    .line 2
    iput v0, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->port:I

    .line 3
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iput-object v0, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->path:Ljava/lang/StringBuilder;

    .line 4
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iput-object v0, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->query:Ljava/lang/StringBuilder;

    return-void
.end method

.method private constructor <init>(Lcom/sun/jersey/api/uri/UriBuilderImpl;)V
    .locals 2

    .line 5
    invoke-direct {p0}, Ljavax/ws/rs/core/UriBuilder;-><init>()V

    const/4 v0, -0x1

    .line 6
    iput v0, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->port:I

    .line 7
    iget-object v0, p1, Lcom/sun/jersey/api/uri/UriBuilderImpl;->scheme:Ljava/lang/String;

    iput-object v0, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->scheme:Ljava/lang/String;

    .line 8
    iget-object v0, p1, Lcom/sun/jersey/api/uri/UriBuilderImpl;->ssp:Ljava/lang/String;

    iput-object v0, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->ssp:Ljava/lang/String;

    .line 9
    iget-object v0, p1, Lcom/sun/jersey/api/uri/UriBuilderImpl;->userInfo:Ljava/lang/String;

    iput-object v0, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->userInfo:Ljava/lang/String;

    .line 10
    iget-object v0, p1, Lcom/sun/jersey/api/uri/UriBuilderImpl;->host:Ljava/lang/String;

    iput-object v0, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->host:Ljava/lang/String;

    .line 11
    iget v0, p1, Lcom/sun/jersey/api/uri/UriBuilderImpl;->port:I

    iput v0, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->port:I

    .line 12
    new-instance v0, Ljava/lang/StringBuilder;

    iget-object v1, p1, Lcom/sun/jersey/api/uri/UriBuilderImpl;->path:Ljava/lang/StringBuilder;

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/CharSequence;)V

    iput-object v0, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->path:Ljava/lang/StringBuilder;

    .line 13
    new-instance v0, Ljava/lang/StringBuilder;

    iget-object v1, p1, Lcom/sun/jersey/api/uri/UriBuilderImpl;->query:Ljava/lang/StringBuilder;

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/CharSequence;)V

    iput-object v0, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->query:Ljava/lang/StringBuilder;

    .line 14
    iget-object p1, p1, Lcom/sun/jersey/api/uri/UriBuilderImpl;->fragment:Ljava/lang/String;

    iput-object p1, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->fragment:Ljava/lang/String;

    return-void
.end method

.method private varargs _build(Z[Ljava/lang/Object;)Ljava/net/URI;
    .locals 11

    .line 1
    if-eqz p2, :cond_3

    .line 2
    .line 3
    array-length v0, p2

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    goto :goto_2

    .line 7
    :cond_0
    iget-object v0, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->ssp:Ljava/lang/String;

    .line 8
    .line 9
    if-nez v0, :cond_2

    .line 10
    .line 11
    invoke-direct {p0}, Lcom/sun/jersey/api/uri/UriBuilderImpl;->encodeMatrix()V

    .line 12
    .line 13
    .line 14
    invoke-direct {p0}, Lcom/sun/jersey/api/uri/UriBuilderImpl;->encodeQuery()V

    .line 15
    .line 16
    .line 17
    iget-object v1, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->scheme:Ljava/lang/String;

    .line 18
    .line 19
    iget-object v2, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->authority:Ljava/lang/String;

    .line 20
    .line 21
    iget-object v3, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->userInfo:Ljava/lang/String;

    .line 22
    .line 23
    iget-object v4, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->host:Ljava/lang/String;

    .line 24
    .line 25
    iget v0, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->port:I

    .line 26
    .line 27
    const/4 v5, -0x1

    .line 28
    if-eq v0, v5, :cond_1

    .line 29
    .line 30
    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    :goto_0
    move-object v5, v0

    .line 35
    goto :goto_1

    .line 36
    :cond_1
    const/4 v0, 0x0

    .line 37
    goto :goto_0

    .line 38
    :goto_1
    iget-object v0, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->path:Ljava/lang/StringBuilder;

    .line 39
    .line 40
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v6

    .line 44
    iget-object v0, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->query:Ljava/lang/StringBuilder;

    .line 45
    .line 46
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v7

    .line 50
    iget-object v8, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->fragment:Ljava/lang/String;

    .line 51
    .line 52
    move-object v9, p2

    .line 53
    move v10, p1

    .line 54
    invoke-static/range {v1 .. v10}, Lcom/sun/jersey/api/uri/UriTemplate;->createURI(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;Z)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    invoke-direct {p0, p1}, Lcom/sun/jersey/api/uri/UriBuilderImpl;->createURI(Ljava/lang/String;)Ljava/net/URI;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    return-object p1

    .line 63
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 64
    .line 65
    const-string p2, "Schema specific part is opaque"

    .line 66
    .line 67
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    throw p1

    .line 71
    :cond_3
    :goto_2
    invoke-direct {p0}, Lcom/sun/jersey/api/uri/UriBuilderImpl;->create()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    invoke-direct {p0, p1}, Lcom/sun/jersey/api/uri/UriBuilderImpl;->createURI(Ljava/lang/String;)Ljava/net/URI;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    return-object p1
.end method

.method private _buildFromMap(ZLjava/util/Map;)Ljava/net/URI;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;)",
            "Ljava/net/URI;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->ssp:Ljava/lang/String;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/sun/jersey/api/uri/UriBuilderImpl;->encodeMatrix()V

    .line 6
    .line 7
    .line 8
    invoke-direct {p0}, Lcom/sun/jersey/api/uri/UriBuilderImpl;->encodeQuery()V

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->scheme:Ljava/lang/String;

    .line 12
    .line 13
    iget-object v2, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->authority:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v3, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->userInfo:Ljava/lang/String;

    .line 16
    .line 17
    iget-object v4, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->host:Ljava/lang/String;

    .line 18
    .line 19
    iget v0, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->port:I

    .line 20
    .line 21
    const/4 v5, -0x1

    .line 22
    if-eq v0, v5, :cond_0

    .line 23
    .line 24
    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    :goto_0
    move-object v5, v0

    .line 29
    goto :goto_1

    .line 30
    :cond_0
    const/4 v0, 0x0

    .line 31
    goto :goto_0

    .line 32
    :goto_1
    iget-object v0, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->path:Ljava/lang/StringBuilder;

    .line 33
    .line 34
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v6

    .line 38
    iget-object v0, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->query:Ljava/lang/StringBuilder;

    .line 39
    .line 40
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v7

    .line 44
    iget-object v8, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->fragment:Ljava/lang/String;

    .line 45
    .line 46
    move-object v9, p2

    .line 47
    move v10, p1

    .line 48
    invoke-static/range {v1 .. v10}, Lcom/sun/jersey/api/uri/UriTemplate;->createURI(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Z)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    invoke-direct {p0, p1}, Lcom/sun/jersey/api/uri/UriBuilderImpl;->createURI(Ljava/lang/String;)Ljava/net/URI;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    return-object p1

    .line 57
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 58
    .line 59
    const-string p2, "Schema specific part is opaque"

    .line 60
    .line 61
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    throw p1
.end method

.method private appendPath(Ljava/lang/String;)V
    .locals 1

    const/4 v0, 0x0

    .line 3
    invoke-direct {p0, p1, v0}, Lcom/sun/jersey/api/uri/UriBuilderImpl;->appendPath(Ljava/lang/String;Z)V

    return-void
.end method

.method private appendPath(Ljava/lang/String;Z)V
    .locals 4

    if-eqz p1, :cond_6

    .line 4
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v0

    if-nez v0, :cond_0

    return-void

    .line 5
    :cond_0
    invoke-direct {p0}, Lcom/sun/jersey/api/uri/UriBuilderImpl;->encodeMatrix()V

    if-eqz p2, :cond_1

    .line 6
    sget-object p2, Lcom/sun/jersey/api/uri/UriComponent$Type;->PATH_SEGMENT:Lcom/sun/jersey/api/uri/UriComponent$Type;

    goto :goto_0

    :cond_1
    sget-object p2, Lcom/sun/jersey/api/uri/UriComponent$Type;->PATH:Lcom/sun/jersey/api/uri/UriComponent$Type;

    :goto_0
    invoke-direct {p0, p1, p2}, Lcom/sun/jersey/api/uri/UriBuilderImpl;->encode(Ljava/lang/String;Lcom/sun/jersey/api/uri/UriComponent$Type;)Ljava/lang/String;

    move-result-object p1

    .line 7
    iget-object p2, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->path:Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->length()I

    move-result p2

    const/4 v0, 0x0

    const/16 v1, 0x2f

    const/4 v2, 0x1

    if-lez p2, :cond_2

    iget-object p2, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->path:Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->length()I

    move-result v3

    sub-int/2addr v3, v2

    invoke-virtual {p2, v3}, Ljava/lang/StringBuilder;->charAt(I)C

    move-result p2

    if-ne p2, v1, :cond_2

    const/4 p2, 0x1

    goto :goto_1

    :cond_2
    const/4 p2, 0x0

    .line 8
    :goto_1
    invoke-virtual {p1, v0}, Ljava/lang/String;->charAt(I)C

    move-result v3

    if-ne v3, v1, :cond_3

    const/4 v0, 0x1

    .line 9
    :cond_3
    iget-object v3, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->path:Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->length()I

    move-result v3

    if-lez v3, :cond_4

    if-nez p2, :cond_4

    if-nez v0, :cond_4

    .line 10
    iget-object p2, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->path:Ljava/lang/StringBuilder;

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    goto :goto_2

    :cond_4
    if-eqz p2, :cond_5

    if-eqz v0, :cond_5

    .line 11
    invoke-virtual {p1, v2}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object p1

    .line 12
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p2

    if-nez p2, :cond_5

    return-void

    .line 13
    :cond_5
    :goto_2
    iget-object p2, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->path:Ljava/lang/StringBuilder;

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    return-void

    .line 14
    :cond_6
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Path segment is null"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method private appendPath(Ljavax/ws/rs/Path;)V
    .locals 1

    if-eqz p1, :cond_0

    .line 1
    invoke-interface {p1}, Ljavax/ws/rs/Path;->value()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/sun/jersey/api/uri/UriBuilderImpl;->appendPath(Ljava/lang/String;)V

    return-void

    .line 2
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "Path is null"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method private checkSsp()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->ssp:Ljava/lang/String;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 7
    .line 8
    const-string v1, "Schema specific part is opaque"

    .line 9
    .line 10
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw v0
.end method

.method private create()Ljava/lang/String;
    .locals 5

    .line 1
    invoke-direct {p0}, Lcom/sun/jersey/api/uri/UriBuilderImpl;->encodeMatrix()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/sun/jersey/api/uri/UriBuilderImpl;->encodeQuery()V

    .line 5
    .line 6
    .line 7
    new-instance v0, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    iget-object v1, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->scheme:Ljava/lang/String;

    .line 13
    .line 14
    const/16 v2, 0x3a

    .line 15
    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    :cond_0
    iget-object v1, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->ssp:Ljava/lang/String;

    .line 25
    .line 26
    if-eqz v1, :cond_1

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    goto/16 :goto_2

    .line 32
    .line 33
    :cond_1
    iget-object v1, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->userInfo:Ljava/lang/String;

    .line 34
    .line 35
    const-string v3, "//"

    .line 36
    .line 37
    const/4 v4, -0x1

    .line 38
    if-nez v1, :cond_3

    .line 39
    .line 40
    iget-object v1, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->host:Ljava/lang/String;

    .line 41
    .line 42
    if-nez v1, :cond_3

    .line 43
    .line 44
    iget v1, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->port:I

    .line 45
    .line 46
    if-eq v1, v4, :cond_2

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_2
    iget-object v1, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->authority:Ljava/lang/String;

    .line 50
    .line 51
    if-eqz v1, :cond_6

    .line 52
    .line 53
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    iget-object v1, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->authority:Ljava/lang/String;

    .line 57
    .line 58
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_3
    :goto_0
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    iget-object v1, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->userInfo:Ljava/lang/String;

    .line 66
    .line 67
    if-eqz v1, :cond_4

    .line 68
    .line 69
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 70
    .line 71
    .line 72
    move-result v1

    .line 73
    if-lez v1, :cond_4

    .line 74
    .line 75
    iget-object v1, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->userInfo:Ljava/lang/String;

    .line 76
    .line 77
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    const/16 v1, 0x40

    .line 81
    .line 82
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    :cond_4
    iget-object v1, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->host:Ljava/lang/String;

    .line 86
    .line 87
    if-eqz v1, :cond_5

    .line 88
    .line 89
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    :cond_5
    iget v1, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->port:I

    .line 93
    .line 94
    if-eq v1, v4, :cond_6

    .line 95
    .line 96
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    iget v1, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->port:I

    .line 100
    .line 101
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    :cond_6
    :goto_1
    iget-object v1, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->path:Ljava/lang/StringBuilder;

    .line 105
    .line 106
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->length()I

    .line 107
    .line 108
    .line 109
    move-result v1

    .line 110
    if-lez v1, :cond_8

    .line 111
    .line 112
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->length()I

    .line 113
    .line 114
    .line 115
    move-result v1

    .line 116
    if-lez v1, :cond_7

    .line 117
    .line 118
    iget-object v1, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->path:Ljava/lang/StringBuilder;

    .line 119
    .line 120
    const/4 v2, 0x0

    .line 121
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->charAt(I)C

    .line 122
    .line 123
    .line 124
    move-result v1

    .line 125
    const/16 v2, 0x2f

    .line 126
    .line 127
    if-eq v1, v2, :cond_7

    .line 128
    .line 129
    const-string v1, "/"

    .line 130
    .line 131
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 132
    .line 133
    .line 134
    :cond_7
    iget-object v1, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->path:Ljava/lang/StringBuilder;

    .line 135
    .line 136
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/StringBuilder;

    .line 137
    .line 138
    .line 139
    :cond_8
    iget-object v1, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->query:Ljava/lang/StringBuilder;

    .line 140
    .line 141
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->length()I

    .line 142
    .line 143
    .line 144
    move-result v1

    .line 145
    if-lez v1, :cond_9

    .line 146
    .line 147
    const/16 v1, 0x3f

    .line 148
    .line 149
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 150
    .line 151
    .line 152
    iget-object v1, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->query:Ljava/lang/StringBuilder;

    .line 153
    .line 154
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/StringBuilder;

    .line 155
    .line 156
    .line 157
    :cond_9
    :goto_2
    iget-object v1, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->fragment:Ljava/lang/String;

    .line 158
    .line 159
    if-eqz v1, :cond_a

    .line 160
    .line 161
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 162
    .line 163
    .line 164
    move-result v1

    .line 165
    if-lez v1, :cond_a

    .line 166
    .line 167
    const/16 v1, 0x23

    .line 168
    .line 169
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 170
    .line 171
    .line 172
    iget-object v1, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->fragment:Ljava/lang/String;

    .line 173
    .line 174
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 175
    .line 176
    .line 177
    :cond_a
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object v0

    .line 181
    invoke-static {v0}, Lcom/sun/jersey/api/uri/UriComponent;->encodeTemplateNames(Ljava/lang/String;)Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object v0

    .line 185
    return-object v0
.end method

.method private createURI(Ljava/lang/String;)Ljava/net/URI;
    .locals 1

    .line 1
    :try_start_0
    new-instance v0, Ljava/net/URI;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Ljava/net/URI;-><init>(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/net/URISyntaxException; {:try_start_0 .. :try_end_0} :catch_0

    .line 4
    .line 5
    .line 6
    return-object v0

    .line 7
    :catch_0
    move-exception p1

    .line 8
    new-instance v0, Ljavax/ws/rs/core/UriBuilderException;

    .line 9
    .line 10
    invoke-direct {v0, p1}, Ljavax/ws/rs/core/UriBuilderException;-><init>(Ljava/lang/Throwable;)V

    .line 11
    .line 12
    .line 13
    throw v0
.end method

.method private encode(Ljava/lang/String;Lcom/sun/jersey/api/uri/UriComponent$Type;)Ljava/lang/String;
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {p1, p2, v0}, Lcom/sun/jersey/api/uri/UriComponent;->contextualEncode(Ljava/lang/String;Lcom/sun/jersey/api/uri/UriComponent$Type;Z)Ljava/lang/String;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method private encodeMatrix()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->matrixParams:Ljavax/ws/rs/core/MultivaluedMap;

    .line 2
    .line 3
    if-eqz v0, :cond_4

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    goto :goto_1

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->matrixParams:Ljavax/ws/rs/core/MultivaluedMap;

    .line 13
    .line 14
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-eqz v1, :cond_3

    .line 27
    .line 28
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    check-cast v1, Ljava/util/Map$Entry;

    .line 33
    .line 34
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    check-cast v2, Ljava/lang/String;

    .line 39
    .line 40
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    check-cast v1, Ljava/util/List;

    .line 45
    .line 46
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    :cond_2
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 51
    .line 52
    .line 53
    move-result v3

    .line 54
    if-eqz v3, :cond_1

    .line 55
    .line 56
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v3

    .line 60
    check-cast v3, Ljava/lang/String;

    .line 61
    .line 62
    iget-object v4, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->path:Ljava/lang/StringBuilder;

    .line 63
    .line 64
    const/16 v5, 0x3b

    .line 65
    .line 66
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 73
    .line 74
    .line 75
    move-result v4

    .line 76
    if-lez v4, :cond_2

    .line 77
    .line 78
    iget-object v4, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->path:Ljava/lang/StringBuilder;

    .line 79
    .line 80
    const/16 v5, 0x3d

    .line 81
    .line 82
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    goto :goto_0

    .line 89
    :cond_3
    const/4 v0, 0x0

    .line 90
    iput-object v0, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->matrixParams:Ljavax/ws/rs/core/MultivaluedMap;

    .line 91
    .line 92
    :cond_4
    :goto_1
    return-void
.end method

.method private encodeQuery()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->queryParams:Ljavax/ws/rs/core/MultivaluedMap;

    .line 2
    .line 3
    if-eqz v0, :cond_5

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    goto :goto_1

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->queryParams:Ljavax/ws/rs/core/MultivaluedMap;

    .line 13
    .line 14
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-eqz v1, :cond_4

    .line 27
    .line 28
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    check-cast v1, Ljava/util/Map$Entry;

    .line 33
    .line 34
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    check-cast v2, Ljava/lang/String;

    .line 39
    .line 40
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    check-cast v1, Ljava/util/List;

    .line 45
    .line 46
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    :cond_2
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 51
    .line 52
    .line 53
    move-result v3

    .line 54
    if-eqz v3, :cond_1

    .line 55
    .line 56
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v3

    .line 60
    check-cast v3, Ljava/lang/String;

    .line 61
    .line 62
    iget-object v4, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->query:Ljava/lang/StringBuilder;

    .line 63
    .line 64
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->length()I

    .line 65
    .line 66
    .line 67
    move-result v4

    .line 68
    if-lez v4, :cond_3

    .line 69
    .line 70
    iget-object v4, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->query:Ljava/lang/StringBuilder;

    .line 71
    .line 72
    const/16 v5, 0x26

    .line 73
    .line 74
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    :cond_3
    iget-object v4, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->query:Ljava/lang/StringBuilder;

    .line 78
    .line 79
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 83
    .line 84
    .line 85
    move-result v4

    .line 86
    if-lez v4, :cond_2

    .line 87
    .line 88
    iget-object v4, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->query:Ljava/lang/StringBuilder;

    .line 89
    .line 90
    const/16 v5, 0x3d

    .line 91
    .line 92
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    goto :goto_0

    .line 99
    :cond_4
    const/4 v0, 0x0

    .line 100
    iput-object v0, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->queryParams:Ljavax/ws/rs/core/MultivaluedMap;

    .line 101
    .line 102
    :cond_5
    :goto_1
    return-void
.end method

.method private getPath(Ljava/lang/reflect/AnnotatedElement;)Ljavax/ws/rs/Path;
    .locals 3

    .line 1
    const-class v0, Ljavax/ws/rs/Path;

    .line 2
    .line 3
    invoke-interface {p1, v0}, Ljava/lang/reflect/AnnotatedElement;->getAnnotation(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljavax/ws/rs/Path;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    return-object v0

    .line 12
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 13
    .line 14
    new-instance v1, Ljava/lang/StringBuilder;

    .line 15
    .line 16
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 17
    .line 18
    .line 19
    const-string v2, "The annotated element, "

    .line 20
    .line 21
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    const-string p1, " is not annotated with @Path"

    .line 28
    .line 29
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    throw v0
.end method

.method private replaceNull(Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    const-string p1, ""

    .line 5
    .line 6
    :goto_0
    return-object p1
.end method


# virtual methods
.method public varargs build([Ljava/lang/Object;)Ljava/net/URI;
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, v0, p1}, Lcom/sun/jersey/api/uri/UriBuilderImpl;->_build(Z[Ljava/lang/Object;)Ljava/net/URI;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public varargs buildFromEncoded([Ljava/lang/Object;)Ljava/net/URI;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0, p1}, Lcom/sun/jersey/api/uri/UriBuilderImpl;->_build(Z[Ljava/lang/Object;)Ljava/net/URI;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public buildFromEncodedMap(Ljava/util/Map;)Ljava/net/URI;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;)",
            "Ljava/net/URI;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalArgumentException;,
            Ljavax/ws/rs/core/UriBuilderException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0, p1}, Lcom/sun/jersey/api/uri/UriBuilderImpl;->_buildFromMap(ZLjava/util/Map;)Ljava/net/URI;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public buildFromMap(Ljava/util/Map;)Ljava/net/URI;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;)",
            "Ljava/net/URI;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, v0, p1}, Lcom/sun/jersey/api/uri/UriBuilderImpl;->_buildFromMap(ZLjava/util/Map;)Ljava/net/URI;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public bridge synthetic clone()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/CloneNotSupportedException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/sun/jersey/api/uri/UriBuilderImpl;->clone()Ljavax/ws/rs/core/UriBuilder;

    move-result-object v0

    return-object v0
.end method

.method public clone()Ljavax/ws/rs/core/UriBuilder;
    .locals 1

    .line 2
    new-instance v0, Lcom/sun/jersey/api/uri/UriBuilderImpl;

    invoke-direct {v0, p0}, Lcom/sun/jersey/api/uri/UriBuilderImpl;-><init>(Lcom/sun/jersey/api/uri/UriBuilderImpl;)V

    return-object v0
.end method

.method public fragment(Ljava/lang/String;)Ljavax/ws/rs/core/UriBuilder;
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    sget-object v0, Lcom/sun/jersey/api/uri/UriComponent$Type;->FRAGMENT:Lcom/sun/jersey/api/uri/UriComponent$Type;

    .line 4
    .line 5
    invoke-direct {p0, p1, v0}, Lcom/sun/jersey/api/uri/UriBuilderImpl;->encode(Ljava/lang/String;Lcom/sun/jersey/api/uri/UriComponent$Type;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    :goto_0
    iput-object p1, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->fragment:Ljava/lang/String;

    .line 12
    .line 13
    return-object p0
.end method

.method public host(Ljava/lang/String;)Ljavax/ws/rs/core/UriBuilder;
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/sun/jersey/api/uri/UriBuilderImpl;->checkSsp()V

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_1

    .line 5
    .line 6
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    sget-object v0, Lcom/sun/jersey/api/uri/UriComponent$Type;->HOST:Lcom/sun/jersey/api/uri/UriComponent$Type;

    .line 13
    .line 14
    invoke-direct {p0, p1, v0}, Lcom/sun/jersey/api/uri/UriBuilderImpl;->encode(Ljava/lang/String;Lcom/sun/jersey/api/uri/UriComponent$Type;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    iput-object p1, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->host:Ljava/lang/String;

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 22
    .line 23
    const-string v0, "Invalid host name"

    .line 24
    .line 25
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    throw p1

    .line 29
    :cond_1
    const/4 p1, 0x0

    .line 30
    iput-object p1, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->host:Ljava/lang/String;

    .line 31
    .line 32
    :goto_0
    return-object p0
.end method

.method public varargs matrixParam(Ljava/lang/String;[Ljava/lang/Object;)Ljavax/ws/rs/core/UriBuilder;
    .locals 6

    .line 1
    invoke-direct {p0}, Lcom/sun/jersey/api/uri/UriBuilderImpl;->checkSsp()V

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_7

    .line 5
    .line 6
    if-eqz p2, :cond_6

    .line 7
    .line 8
    array-length v0, p2

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    sget-object v0, Lcom/sun/jersey/api/uri/UriComponent$Type;->MATRIX_PARAM:Lcom/sun/jersey/api/uri/UriComponent$Type;

    .line 13
    .line 14
    invoke-direct {p0, p1, v0}, Lcom/sun/jersey/api/uri/UriBuilderImpl;->encode(Ljava/lang/String;Lcom/sun/jersey/api/uri/UriComponent$Type;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    iget-object v0, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->matrixParams:Ljavax/ws/rs/core/MultivaluedMap;

    .line 19
    .line 20
    const-string v1, "One or more of matrix value parameters are null"

    .line 21
    .line 22
    const/4 v2, 0x0

    .line 23
    if-nez v0, :cond_3

    .line 24
    .line 25
    array-length v0, p2

    .line 26
    :goto_0
    if-ge v2, v0, :cond_5

    .line 27
    .line 28
    aget-object v3, p2, v2

    .line 29
    .line 30
    iget-object v4, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->path:Ljava/lang/StringBuilder;

    .line 31
    .line 32
    const/16 v5, 0x3b

    .line 33
    .line 34
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    if-eqz v3, :cond_2

    .line 41
    .line 42
    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 47
    .line 48
    .line 49
    move-result v4

    .line 50
    if-lez v4, :cond_1

    .line 51
    .line 52
    iget-object v4, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->path:Ljava/lang/StringBuilder;

    .line 53
    .line 54
    const/16 v5, 0x3d

    .line 55
    .line 56
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    sget-object v5, Lcom/sun/jersey/api/uri/UriComponent$Type;->MATRIX_PARAM:Lcom/sun/jersey/api/uri/UriComponent$Type;

    .line 60
    .line 61
    invoke-direct {p0, v3, v5}, Lcom/sun/jersey/api/uri/UriBuilderImpl;->encode(Ljava/lang/String;Lcom/sun/jersey/api/uri/UriComponent$Type;)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 72
    .line 73
    invoke-direct {p1, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    throw p1

    .line 77
    :cond_3
    array-length v0, p2

    .line 78
    :goto_1
    if-ge v2, v0, :cond_5

    .line 79
    .line 80
    aget-object v3, p2, v2

    .line 81
    .line 82
    if-eqz v3, :cond_4

    .line 83
    .line 84
    iget-object v4, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->matrixParams:Ljavax/ws/rs/core/MultivaluedMap;

    .line 85
    .line 86
    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v3

    .line 90
    sget-object v5, Lcom/sun/jersey/api/uri/UriComponent$Type;->MATRIX_PARAM:Lcom/sun/jersey/api/uri/UriComponent$Type;

    .line 91
    .line 92
    invoke-direct {p0, v3, v5}, Lcom/sun/jersey/api/uri/UriBuilderImpl;->encode(Ljava/lang/String;Lcom/sun/jersey/api/uri/UriComponent$Type;)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v3

    .line 96
    invoke-interface {v4, p1, v3}, Ljavax/ws/rs/core/MultivaluedMap;->add(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    add-int/lit8 v2, v2, 0x1

    .line 100
    .line 101
    goto :goto_1

    .line 102
    :cond_4
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 103
    .line 104
    invoke-direct {p1, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    throw p1

    .line 108
    :cond_5
    return-object p0

    .line 109
    :cond_6
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 110
    .line 111
    const-string p2, "Value parameter is null"

    .line 112
    .line 113
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    throw p1

    .line 117
    :cond_7
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 118
    .line 119
    const-string p2, "Name parameter is null"

    .line 120
    .line 121
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    throw p1
.end method

.method public path(Ljava/lang/Class;)Ljavax/ws/rs/core/UriBuilder;
    .locals 3

    .line 3
    invoke-direct {p0}, Lcom/sun/jersey/api/uri/UriBuilderImpl;->checkSsp()V

    if-eqz p1, :cond_1

    .line 4
    const-class v0, Ljavax/ws/rs/Path;

    invoke-virtual {p1, v0}, Ljava/lang/Class;->getAnnotation(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    move-result-object v0

    check-cast v0, Ljavax/ws/rs/Path;

    if-eqz v0, :cond_0

    .line 5
    invoke-direct {p0, v0}, Lcom/sun/jersey/api/uri/UriBuilderImpl;->appendPath(Ljavax/ws/rs/Path;)V

    return-object p0

    .line 6
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "The class, "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, " is not annotated with @Path"

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 7
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "Resource parameter is null"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public path(Ljava/lang/Class;Ljava/lang/String;)Ljavax/ws/rs/core/UriBuilder;
    .locals 6

    .line 8
    invoke-direct {p0}, Lcom/sun/jersey/api/uri/UriBuilderImpl;->checkSsp()V

    if-eqz p1, :cond_5

    if-eqz p2, :cond_4

    .line 9
    invoke-virtual {p1}, Ljava/lang/Class;->getMethods()[Ljava/lang/reflect/Method;

    move-result-object v0

    .line 10
    array-length v1, v0

    const/4 v2, 0x0

    const/4 v3, 0x0

    :goto_0
    if-ge v3, v1, :cond_2

    aget-object v4, v0, v3

    .line 11
    invoke-virtual {v4}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {p2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1

    if-nez v2, :cond_0

    move-object v2, v4

    goto :goto_1

    .line 12
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-direct {p1}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw p1

    :cond_1
    :goto_1
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_2
    if-eqz v2, :cond_3

    .line 13
    invoke-direct {p0, v2}, Lcom/sun/jersey/api/uri/UriBuilderImpl;->getPath(Ljava/lang/reflect/AnnotatedElement;)Ljavax/ws/rs/Path;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/sun/jersey/api/uri/UriBuilderImpl;->appendPath(Ljavax/ws/rs/Path;)V

    return-object p0

    .line 14
    :cond_3
    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "The method named, "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, ", is not specified by "

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 15
    :cond_4
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "MethodName parameter is null"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 16
    :cond_5
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Resource parameter is null"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public path(Ljava/lang/String;)Ljavax/ws/rs/core/UriBuilder;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/sun/jersey/api/uri/UriBuilderImpl;->checkSsp()V

    .line 2
    invoke-direct {p0, p1}, Lcom/sun/jersey/api/uri/UriBuilderImpl;->appendPath(Ljava/lang/String;)V

    return-object p0
.end method

.method public path(Ljava/lang/reflect/Method;)Ljavax/ws/rs/core/UriBuilder;
    .locals 1

    .line 17
    invoke-direct {p0}, Lcom/sun/jersey/api/uri/UriBuilderImpl;->checkSsp()V

    if-eqz p1, :cond_0

    .line 18
    invoke-direct {p0, p1}, Lcom/sun/jersey/api/uri/UriBuilderImpl;->getPath(Ljava/lang/reflect/AnnotatedElement;)Ljavax/ws/rs/Path;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/sun/jersey/api/uri/UriBuilderImpl;->appendPath(Ljavax/ws/rs/Path;)V

    return-object p0

    .line 19
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "Method is null"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public port(I)Ljavax/ws/rs/core/UriBuilder;
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/sun/jersey/api/uri/UriBuilderImpl;->checkSsp()V

    .line 2
    .line 3
    .line 4
    const/4 v0, -0x1

    .line 5
    if-lt p1, v0, :cond_0

    .line 6
    .line 7
    iput p1, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->port:I

    .line 8
    .line 9
    return-object p0

    .line 10
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 11
    .line 12
    const-string v0, "Invalid port value"

    .line 13
    .line 14
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    throw p1
.end method

.method public varargs queryParam(Ljava/lang/String;[Ljava/lang/Object;)Ljavax/ws/rs/core/UriBuilder;
    .locals 6

    .line 1
    invoke-direct {p0}, Lcom/sun/jersey/api/uri/UriBuilderImpl;->checkSsp()V

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_8

    .line 5
    .line 6
    if-eqz p2, :cond_7

    .line 7
    .line 8
    array-length v0, p2

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    sget-object v0, Lcom/sun/jersey/api/uri/UriComponent$Type;->QUERY_PARAM:Lcom/sun/jersey/api/uri/UriComponent$Type;

    .line 13
    .line 14
    invoke-direct {p0, p1, v0}, Lcom/sun/jersey/api/uri/UriBuilderImpl;->encode(Ljava/lang/String;Lcom/sun/jersey/api/uri/UriComponent$Type;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    iget-object v0, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->queryParams:Ljavax/ws/rs/core/MultivaluedMap;

    .line 19
    .line 20
    const-string v1, "One or more of query value parameters are null"

    .line 21
    .line 22
    const/4 v2, 0x0

    .line 23
    if-nez v0, :cond_4

    .line 24
    .line 25
    array-length v0, p2

    .line 26
    :goto_0
    if-ge v2, v0, :cond_6

    .line 27
    .line 28
    aget-object v3, p2, v2

    .line 29
    .line 30
    iget-object v4, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->query:Ljava/lang/StringBuilder;

    .line 31
    .line 32
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->length()I

    .line 33
    .line 34
    .line 35
    move-result v4

    .line 36
    if-lez v4, :cond_1

    .line 37
    .line 38
    iget-object v4, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->query:Ljava/lang/StringBuilder;

    .line 39
    .line 40
    const/16 v5, 0x26

    .line 41
    .line 42
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    :cond_1
    iget-object v4, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->query:Ljava/lang/StringBuilder;

    .line 46
    .line 47
    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    if-eqz v3, :cond_3

    .line 51
    .line 52
    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 57
    .line 58
    .line 59
    move-result v4

    .line 60
    if-lez v4, :cond_2

    .line 61
    .line 62
    iget-object v4, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->query:Ljava/lang/StringBuilder;

    .line 63
    .line 64
    const/16 v5, 0x3d

    .line 65
    .line 66
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    sget-object v5, Lcom/sun/jersey/api/uri/UriComponent$Type;->QUERY_PARAM:Lcom/sun/jersey/api/uri/UriComponent$Type;

    .line 70
    .line 71
    invoke-direct {p0, v3, v5}, Lcom/sun/jersey/api/uri/UriBuilderImpl;->encode(Ljava/lang/String;Lcom/sun/jersey/api/uri/UriComponent$Type;)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v3

    .line 75
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    :cond_2
    add-int/lit8 v2, v2, 0x1

    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 82
    .line 83
    invoke-direct {p1, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    throw p1

    .line 87
    :cond_4
    array-length v0, p2

    .line 88
    :goto_1
    if-ge v2, v0, :cond_6

    .line 89
    .line 90
    aget-object v3, p2, v2

    .line 91
    .line 92
    if-eqz v3, :cond_5

    .line 93
    .line 94
    iget-object v4, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->queryParams:Ljavax/ws/rs/core/MultivaluedMap;

    .line 95
    .line 96
    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v3

    .line 100
    sget-object v5, Lcom/sun/jersey/api/uri/UriComponent$Type;->QUERY_PARAM:Lcom/sun/jersey/api/uri/UriComponent$Type;

    .line 101
    .line 102
    invoke-direct {p0, v3, v5}, Lcom/sun/jersey/api/uri/UriBuilderImpl;->encode(Ljava/lang/String;Lcom/sun/jersey/api/uri/UriComponent$Type;)Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v3

    .line 106
    invoke-interface {v4, p1, v3}, Ljavax/ws/rs/core/MultivaluedMap;->add(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 107
    .line 108
    .line 109
    add-int/lit8 v2, v2, 0x1

    .line 110
    .line 111
    goto :goto_1

    .line 112
    :cond_5
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 113
    .line 114
    invoke-direct {p1, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    throw p1

    .line 118
    :cond_6
    return-object p0

    .line 119
    :cond_7
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 120
    .line 121
    const-string p2, "Value parameter is null"

    .line 122
    .line 123
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    throw p1

    .line 127
    :cond_8
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 128
    .line 129
    const-string p2, "Name parameter is null"

    .line 130
    .line 131
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    throw p1
.end method

.method public replaceMatrix(Ljava/lang/String;)Ljavax/ws/rs/core/UriBuilder;
    .locals 4

    .line 1
    invoke-direct {p0}, Lcom/sun/jersey/api/uri/UriBuilderImpl;->checkSsp()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->path:Ljava/lang/StringBuilder;

    .line 5
    .line 6
    const-string v1, "/"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->lastIndexOf(Ljava/lang/String;)I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const/4 v1, -0x1

    .line 13
    if-eq v0, v1, :cond_0

    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    :cond_0
    iget-object v2, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->path:Ljava/lang/StringBuilder;

    .line 17
    .line 18
    const-string v3, ";"

    .line 19
    .line 20
    invoke-virtual {v2, v3, v0}, Ljava/lang/StringBuilder;->indexOf(Ljava/lang/String;I)I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eq v0, v1, :cond_1

    .line 25
    .line 26
    iget-object v1, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->path:Ljava/lang/StringBuilder;

    .line 27
    .line 28
    add-int/lit8 v0, v0, 0x1

    .line 29
    .line 30
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    iget-object v0, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->path:Ljava/lang/StringBuilder;

    .line 35
    .line 36
    const/16 v1, 0x3b

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    :goto_0
    if-eqz p1, :cond_2

    .line 42
    .line 43
    iget-object v0, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->path:Ljava/lang/StringBuilder;

    .line 44
    .line 45
    sget-object v1, Lcom/sun/jersey/api/uri/UriComponent$Type;->PATH:Lcom/sun/jersey/api/uri/UriComponent$Type;

    .line 46
    .line 47
    invoke-direct {p0, p1, v1}, Lcom/sun/jersey/api/uri/UriBuilderImpl;->encode(Ljava/lang/String;Lcom/sun/jersey/api/uri/UriComponent$Type;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    :cond_2
    return-object p0
.end method

.method public varargs replaceMatrixParam(Ljava/lang/String;[Ljava/lang/Object;)Ljavax/ws/rs/core/UriBuilder;
    .locals 5

    .line 1
    invoke-direct {p0}, Lcom/sun/jersey/api/uri/UriBuilderImpl;->checkSsp()V

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_5

    .line 5
    .line 6
    iget-object v0, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->matrixParams:Ljavax/ws/rs/core/MultivaluedMap;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    if-nez v0, :cond_2

    .line 10
    .line 11
    iget-object v0, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->path:Ljava/lang/StringBuilder;

    .line 12
    .line 13
    const-string v2, "/"

    .line 14
    .line 15
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->lastIndexOf(Ljava/lang/String;)I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    const/4 v2, -0x1

    .line 20
    if-eq v0, v2, :cond_0

    .line 21
    .line 22
    const/4 v0, 0x0

    .line 23
    :cond_0
    if-eq v0, v2, :cond_1

    .line 24
    .line 25
    iget-object v3, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->path:Ljava/lang/StringBuilder;

    .line 26
    .line 27
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->substring(I)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    const-string v3, ""

    .line 33
    .line 34
    :goto_0
    invoke-static {v3, v1}, Lcom/sun/jersey/api/uri/UriComponent;->decodeMatrix(Ljava/lang/String;Z)Ljavax/ws/rs/core/MultivaluedMap;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    iput-object v3, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->matrixParams:Ljavax/ws/rs/core/MultivaluedMap;

    .line 39
    .line 40
    iget-object v3, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->path:Ljava/lang/StringBuilder;

    .line 41
    .line 42
    const-string v4, ";"

    .line 43
    .line 44
    invoke-virtual {v3, v4, v0}, Ljava/lang/StringBuilder;->indexOf(Ljava/lang/String;I)I

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    if-eq v0, v2, :cond_2

    .line 49
    .line 50
    iget-object v2, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->path:Ljava/lang/StringBuilder;

    .line 51
    .line 52
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 53
    .line 54
    .line 55
    :cond_2
    sget-object v0, Lcom/sun/jersey/api/uri/UriComponent$Type;->MATRIX_PARAM:Lcom/sun/jersey/api/uri/UriComponent$Type;

    .line 56
    .line 57
    invoke-direct {p0, p1, v0}, Lcom/sun/jersey/api/uri/UriBuilderImpl;->encode(Ljava/lang/String;Lcom/sun/jersey/api/uri/UriComponent$Type;)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    iget-object v0, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->matrixParams:Ljavax/ws/rs/core/MultivaluedMap;

    .line 62
    .line 63
    invoke-interface {v0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    if-eqz p2, :cond_4

    .line 67
    .line 68
    array-length v0, p2

    .line 69
    :goto_1
    if-ge v1, v0, :cond_4

    .line 70
    .line 71
    aget-object v2, p2, v1

    .line 72
    .line 73
    if-eqz v2, :cond_3

    .line 74
    .line 75
    iget-object v3, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->matrixParams:Ljavax/ws/rs/core/MultivaluedMap;

    .line 76
    .line 77
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    sget-object v4, Lcom/sun/jersey/api/uri/UriComponent$Type;->MATRIX_PARAM:Lcom/sun/jersey/api/uri/UriComponent$Type;

    .line 82
    .line 83
    invoke-direct {p0, v2, v4}, Lcom/sun/jersey/api/uri/UriBuilderImpl;->encode(Ljava/lang/String;Lcom/sun/jersey/api/uri/UriComponent$Type;)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    invoke-interface {v3, p1, v2}, Ljavax/ws/rs/core/MultivaluedMap;->add(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    add-int/lit8 v1, v1, 0x1

    .line 91
    .line 92
    goto :goto_1

    .line 93
    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 94
    .line 95
    const-string p2, "One or more of matrix value parameters are null"

    .line 96
    .line 97
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    throw p1

    .line 101
    :cond_4
    return-object p0

    .line 102
    :cond_5
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 103
    .line 104
    const-string p2, "Name parameter is null"

    .line 105
    .line 106
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    throw p1
.end method

.method public replacePath(Ljava/lang/String;)Ljavax/ws/rs/core/UriBuilder;
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/sun/jersey/api/uri/UriBuilderImpl;->checkSsp()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->path:Ljava/lang/StringBuilder;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 8
    .line 9
    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    invoke-direct {p0, p1}, Lcom/sun/jersey/api/uri/UriBuilderImpl;->appendPath(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-object p0
.end method

.method public replaceQuery(Ljava/lang/String;)Ljavax/ws/rs/core/UriBuilder;
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/sun/jersey/api/uri/UriBuilderImpl;->checkSsp()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->query:Ljava/lang/StringBuilder;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 8
    .line 9
    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->query:Ljava/lang/StringBuilder;

    .line 13
    .line 14
    sget-object v1, Lcom/sun/jersey/api/uri/UriComponent$Type;->QUERY:Lcom/sun/jersey/api/uri/UriComponent$Type;

    .line 15
    .line 16
    invoke-direct {p0, p1, v1}, Lcom/sun/jersey/api/uri/UriBuilderImpl;->encode(Ljava/lang/String;Lcom/sun/jersey/api/uri/UriComponent$Type;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    :cond_0
    return-object p0
.end method

.method public varargs replaceQueryParam(Ljava/lang/String;[Ljava/lang/Object;)Ljavax/ws/rs/core/UriBuilder;
    .locals 5

    .line 1
    invoke-direct {p0}, Lcom/sun/jersey/api/uri/UriBuilderImpl;->checkSsp()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->queryParams:Ljavax/ws/rs/core/MultivaluedMap;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->query:Ljava/lang/StringBuilder;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-static {v0, v1}, Lcom/sun/jersey/api/uri/UriComponent;->decodeQuery(Ljava/lang/String;Z)Ljavax/ws/rs/core/MultivaluedMap;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iput-object v0, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->queryParams:Ljavax/ws/rs/core/MultivaluedMap;

    .line 20
    .line 21
    iget-object v0, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->query:Ljava/lang/StringBuilder;

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 24
    .line 25
    .line 26
    :cond_0
    sget-object v0, Lcom/sun/jersey/api/uri/UriComponent$Type;->QUERY_PARAM:Lcom/sun/jersey/api/uri/UriComponent$Type;

    .line 27
    .line 28
    invoke-direct {p0, p1, v0}, Lcom/sun/jersey/api/uri/UriBuilderImpl;->encode(Ljava/lang/String;Lcom/sun/jersey/api/uri/UriComponent$Type;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    iget-object v0, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->queryParams:Ljavax/ws/rs/core/MultivaluedMap;

    .line 33
    .line 34
    invoke-interface {v0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    if-nez p2, :cond_1

    .line 38
    .line 39
    return-object p0

    .line 40
    :cond_1
    array-length v0, p2

    .line 41
    :goto_0
    if-ge v1, v0, :cond_3

    .line 42
    .line 43
    aget-object v2, p2, v1

    .line 44
    .line 45
    if-eqz v2, :cond_2

    .line 46
    .line 47
    iget-object v3, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->queryParams:Ljavax/ws/rs/core/MultivaluedMap;

    .line 48
    .line 49
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    sget-object v4, Lcom/sun/jersey/api/uri/UriComponent$Type;->QUERY_PARAM:Lcom/sun/jersey/api/uri/UriComponent$Type;

    .line 54
    .line 55
    invoke-direct {p0, v2, v4}, Lcom/sun/jersey/api/uri/UriBuilderImpl;->encode(Ljava/lang/String;Lcom/sun/jersey/api/uri/UriComponent$Type;)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    invoke-interface {v3, p1, v2}, Ljavax/ws/rs/core/MultivaluedMap;->add(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    add-int/lit8 v1, v1, 0x1

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 66
    .line 67
    const-string p2, "One or more of query value parameters are null"

    .line 68
    .line 69
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    throw p1

    .line 73
    :cond_3
    return-object p0
.end method

.method public scheme(Ljava/lang/String;)Ljavax/ws/rs/core/UriBuilder;
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iput-object p1, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->scheme:Ljava/lang/String;

    .line 4
    .line 5
    sget-object v0, Lcom/sun/jersey/api/uri/UriComponent$Type;->SCHEME:Lcom/sun/jersey/api/uri/UriComponent$Type;

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-static {p1, v0, v1}, Lcom/sun/jersey/api/uri/UriComponent;->validate(Ljava/lang/String;Lcom/sun/jersey/api/uri/UriComponent$Type;Z)V

    .line 9
    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p1, 0x0

    .line 13
    iput-object p1, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->scheme:Ljava/lang/String;

    .line 14
    .line 15
    :goto_0
    return-object p0
.end method

.method public schemeSpecificPart(Ljava/lang/String;)Ljavax/ws/rs/core/UriBuilder;
    .locals 3

    .line 1
    if-eqz p1, :cond_5

    .line 2
    .line 3
    new-instance v0, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->scheme:Ljava/lang/String;

    .line 9
    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    const/16 v1, 0x3a

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    :cond_0
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    iget-object p1, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->fragment:Ljava/lang/String;

    .line 24
    .line 25
    if-eqz p1, :cond_1

    .line 26
    .line 27
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    if-lez p1, :cond_1

    .line 32
    .line 33
    const/16 p1, 0x23

    .line 34
    .line 35
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    iget-object p1, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->fragment:Ljava/lang/String;

    .line 39
    .line 40
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    :cond_1
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-direct {p0, p1}, Lcom/sun/jersey/api/uri/UriBuilderImpl;->createURI(Ljava/lang/String;)Ljava/net/URI;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-virtual {p1}, Ljava/net/URI;->getRawSchemeSpecificPart()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    if-eqz v0, :cond_2

    .line 56
    .line 57
    invoke-virtual {p1}, Ljava/net/URI;->getRawPath()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    if-nez v0, :cond_2

    .line 62
    .line 63
    invoke-virtual {p1}, Ljava/net/URI;->getRawSchemeSpecificPart()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    iput-object p1, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->ssp:Ljava/lang/String;

    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_2
    const/4 v0, 0x0

    .line 71
    iput-object v0, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->ssp:Ljava/lang/String;

    .line 72
    .line 73
    invoke-virtual {p1}, Ljava/net/URI;->getRawAuthority()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    if-eqz v1, :cond_4

    .line 78
    .line 79
    invoke-virtual {p1}, Ljava/net/URI;->getRawUserInfo()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    if-nez v1, :cond_3

    .line 84
    .line 85
    invoke-virtual {p1}, Ljava/net/URI;->getHost()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    if-nez v1, :cond_3

    .line 90
    .line 91
    invoke-virtual {p1}, Ljava/net/URI;->getPort()I

    .line 92
    .line 93
    .line 94
    move-result v1

    .line 95
    const/4 v2, -0x1

    .line 96
    if-ne v1, v2, :cond_3

    .line 97
    .line 98
    invoke-virtual {p1}, Ljava/net/URI;->getRawAuthority()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v1

    .line 102
    iput-object v1, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->authority:Ljava/lang/String;

    .line 103
    .line 104
    iput-object v0, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->userInfo:Ljava/lang/String;

    .line 105
    .line 106
    iput-object v0, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->host:Ljava/lang/String;

    .line 107
    .line 108
    iput v2, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->port:I

    .line 109
    .line 110
    goto :goto_0

    .line 111
    :cond_3
    iput-object v0, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->authority:Ljava/lang/String;

    .line 112
    .line 113
    invoke-virtual {p1}, Ljava/net/URI;->getRawUserInfo()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    iput-object v0, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->userInfo:Ljava/lang/String;

    .line 118
    .line 119
    invoke-virtual {p1}, Ljava/net/URI;->getHost()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    iput-object v0, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->host:Ljava/lang/String;

    .line 124
    .line 125
    invoke-virtual {p1}, Ljava/net/URI;->getPort()I

    .line 126
    .line 127
    .line 128
    move-result v0

    .line 129
    iput v0, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->port:I

    .line 130
    .line 131
    :cond_4
    :goto_0
    iget-object v0, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->path:Ljava/lang/StringBuilder;

    .line 132
    .line 133
    const/4 v1, 0x0

    .line 134
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 135
    .line 136
    .line 137
    iget-object v0, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->path:Ljava/lang/StringBuilder;

    .line 138
    .line 139
    invoke-virtual {p1}, Ljava/net/URI;->getRawPath()Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v2

    .line 143
    invoke-direct {p0, v2}, Lcom/sun/jersey/api/uri/UriBuilderImpl;->replaceNull(Ljava/lang/String;)Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object v2

    .line 147
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 148
    .line 149
    .line 150
    iget-object v0, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->query:Ljava/lang/StringBuilder;

    .line 151
    .line 152
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 153
    .line 154
    .line 155
    iget-object v0, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->query:Ljava/lang/StringBuilder;

    .line 156
    .line 157
    invoke-virtual {p1}, Ljava/net/URI;->getRawQuery()Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object p1

    .line 161
    invoke-direct {p0, p1}, Lcom/sun/jersey/api/uri/UriBuilderImpl;->replaceNull(Ljava/lang/String;)Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object p1

    .line 165
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 166
    .line 167
    .line 168
    :goto_1
    return-object p0

    .line 169
    :cond_5
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 170
    .line 171
    const-string v0, "Scheme specific part parameter is null"

    .line 172
    .line 173
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 174
    .line 175
    .line 176
    throw p1
.end method

.method public varargs segment([Ljava/lang/String;)Ljavax/ws/rs/core/UriBuilder;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalArgumentException;
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/sun/jersey/api/uri/UriBuilderImpl;->checkSsp()V

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_1

    .line 5
    .line 6
    array-length v0, p1

    .line 7
    const/4 v1, 0x0

    .line 8
    :goto_0
    if-ge v1, v0, :cond_0

    .line 9
    .line 10
    aget-object v2, p1, v1

    .line 11
    .line 12
    const/4 v3, 0x1

    .line 13
    invoke-direct {p0, v2, v3}, Lcom/sun/jersey/api/uri/UriBuilderImpl;->appendPath(Ljava/lang/String;Z)V

    .line 14
    .line 15
    .line 16
    add-int/lit8 v1, v1, 0x1

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    return-object p0

    .line 20
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 21
    .line 22
    const-string v0, "Segments parameter is null"

    .line 23
    .line 24
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    throw p1
.end method

.method public uri(Ljava/net/URI;)Ljavax/ws/rs/core/UriBuilder;
    .locals 3

    .line 1
    if-eqz p1, :cond_a

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/net/URI;->getRawFragment()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/net/URI;->getRawFragment()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->fragment:Ljava/lang/String;

    .line 14
    .line 15
    :cond_0
    invoke-virtual {p1}, Ljava/net/URI;->isOpaque()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    invoke-virtual {p1}, Ljava/net/URI;->getScheme()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    iput-object v0, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->scheme:Ljava/lang/String;

    .line 26
    .line 27
    invoke-virtual {p1}, Ljava/net/URI;->getRawSchemeSpecificPart()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    iput-object p1, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->ssp:Ljava/lang/String;

    .line 32
    .line 33
    return-object p0

    .line 34
    :cond_1
    invoke-virtual {p1}, Ljava/net/URI;->getScheme()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    if-nez v0, :cond_2

    .line 39
    .line 40
    iget-object v0, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->ssp:Ljava/lang/String;

    .line 41
    .line 42
    if-eqz v0, :cond_3

    .line 43
    .line 44
    invoke-virtual {p1}, Ljava/net/URI;->getRawSchemeSpecificPart()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    if-eqz v0, :cond_3

    .line 49
    .line 50
    invoke-virtual {p1}, Ljava/net/URI;->getRawSchemeSpecificPart()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    iput-object p1, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->ssp:Ljava/lang/String;

    .line 55
    .line 56
    return-object p0

    .line 57
    :cond_2
    invoke-virtual {p1}, Ljava/net/URI;->getScheme()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    iput-object v0, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->scheme:Ljava/lang/String;

    .line 62
    .line 63
    :cond_3
    const/4 v0, 0x0

    .line 64
    iput-object v0, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->ssp:Ljava/lang/String;

    .line 65
    .line 66
    invoke-virtual {p1}, Ljava/net/URI;->getRawAuthority()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    if-eqz v1, :cond_7

    .line 71
    .line 72
    invoke-virtual {p1}, Ljava/net/URI;->getRawUserInfo()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    const/4 v2, -0x1

    .line 77
    if-nez v1, :cond_4

    .line 78
    .line 79
    invoke-virtual {p1}, Ljava/net/URI;->getHost()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    if-nez v1, :cond_4

    .line 84
    .line 85
    invoke-virtual {p1}, Ljava/net/URI;->getPort()I

    .line 86
    .line 87
    .line 88
    move-result v1

    .line 89
    if-ne v1, v2, :cond_4

    .line 90
    .line 91
    invoke-virtual {p1}, Ljava/net/URI;->getRawAuthority()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    iput-object v1, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->authority:Ljava/lang/String;

    .line 96
    .line 97
    iput-object v0, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->userInfo:Ljava/lang/String;

    .line 98
    .line 99
    iput-object v0, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->host:Ljava/lang/String;

    .line 100
    .line 101
    iput v2, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->port:I

    .line 102
    .line 103
    goto :goto_0

    .line 104
    :cond_4
    iput-object v0, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->authority:Ljava/lang/String;

    .line 105
    .line 106
    invoke-virtual {p1}, Ljava/net/URI;->getRawUserInfo()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    if-eqz v0, :cond_5

    .line 111
    .line 112
    invoke-virtual {p1}, Ljava/net/URI;->getRawUserInfo()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    iput-object v0, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->userInfo:Ljava/lang/String;

    .line 117
    .line 118
    :cond_5
    invoke-virtual {p1}, Ljava/net/URI;->getHost()Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    if-eqz v0, :cond_6

    .line 123
    .line 124
    invoke-virtual {p1}, Ljava/net/URI;->getHost()Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    iput-object v0, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->host:Ljava/lang/String;

    .line 129
    .line 130
    :cond_6
    invoke-virtual {p1}, Ljava/net/URI;->getPort()I

    .line 131
    .line 132
    .line 133
    move-result v0

    .line 134
    if-eq v0, v2, :cond_7

    .line 135
    .line 136
    invoke-virtual {p1}, Ljava/net/URI;->getPort()I

    .line 137
    .line 138
    .line 139
    move-result v0

    .line 140
    iput v0, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->port:I

    .line 141
    .line 142
    :cond_7
    :goto_0
    invoke-virtual {p1}, Ljava/net/URI;->getRawPath()Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v0

    .line 146
    const/4 v1, 0x0

    .line 147
    if-eqz v0, :cond_8

    .line 148
    .line 149
    invoke-virtual {p1}, Ljava/net/URI;->getRawPath()Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object v0

    .line 153
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 154
    .line 155
    .line 156
    move-result v0

    .line 157
    if-lez v0, :cond_8

    .line 158
    .line 159
    iget-object v0, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->path:Ljava/lang/StringBuilder;

    .line 160
    .line 161
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 162
    .line 163
    .line 164
    iget-object v0, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->path:Ljava/lang/StringBuilder;

    .line 165
    .line 166
    invoke-virtual {p1}, Ljava/net/URI;->getRawPath()Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object v2

    .line 170
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 171
    .line 172
    .line 173
    :cond_8
    invoke-virtual {p1}, Ljava/net/URI;->getRawQuery()Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object v0

    .line 177
    if-eqz v0, :cond_9

    .line 178
    .line 179
    invoke-virtual {p1}, Ljava/net/URI;->getRawQuery()Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object v0

    .line 183
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 184
    .line 185
    .line 186
    move-result v0

    .line 187
    if-lez v0, :cond_9

    .line 188
    .line 189
    iget-object v0, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->query:Ljava/lang/StringBuilder;

    .line 190
    .line 191
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 192
    .line 193
    .line 194
    iget-object v0, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->query:Ljava/lang/StringBuilder;

    .line 195
    .line 196
    invoke-virtual {p1}, Ljava/net/URI;->getRawQuery()Ljava/lang/String;

    .line 197
    .line 198
    .line 199
    move-result-object p1

    .line 200
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 201
    .line 202
    .line 203
    :cond_9
    return-object p0

    .line 204
    :cond_a
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 205
    .line 206
    const-string v0, "URI parameter is null"

    .line 207
    .line 208
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 209
    .line 210
    .line 211
    throw p1
.end method

.method public userInfo(Ljava/lang/String;)Ljavax/ws/rs/core/UriBuilder;
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/sun/jersey/api/uri/UriBuilderImpl;->checkSsp()V

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    sget-object v0, Lcom/sun/jersey/api/uri/UriComponent$Type;->USER_INFO:Lcom/sun/jersey/api/uri/UriComponent$Type;

    .line 7
    .line 8
    invoke-direct {p0, p1, v0}, Lcom/sun/jersey/api/uri/UriBuilderImpl;->encode(Ljava/lang/String;Lcom/sun/jersey/api/uri/UriComponent$Type;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 p1, 0x0

    .line 14
    :goto_0
    iput-object p1, p0, Lcom/sun/jersey/api/uri/UriBuilderImpl;->userInfo:Ljava/lang/String;

    .line 15
    .line 16
    return-object p0
.end method
