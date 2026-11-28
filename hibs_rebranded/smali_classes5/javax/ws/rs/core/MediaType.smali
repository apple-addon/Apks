.class public Ljavax/ws/rs/core/MediaType;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final APPLICATION_ATOM_XML:Ljava/lang/String; = "application/atom+xml"

.field public static final APPLICATION_ATOM_XML_TYPE:Ljavax/ws/rs/core/MediaType;

.field public static final APPLICATION_FORM_URLENCODED:Ljava/lang/String; = "application/x-www-form-urlencoded"

.field public static final APPLICATION_FORM_URLENCODED_TYPE:Ljavax/ws/rs/core/MediaType;

.field public static final APPLICATION_JSON:Ljava/lang/String; = "application/json"

.field public static final APPLICATION_JSON_TYPE:Ljavax/ws/rs/core/MediaType;

.field public static final APPLICATION_OCTET_STREAM:Ljava/lang/String; = "application/octet-stream"

.field public static final APPLICATION_OCTET_STREAM_TYPE:Ljavax/ws/rs/core/MediaType;

.field public static final APPLICATION_SVG_XML:Ljava/lang/String; = "application/svg+xml"

.field public static final APPLICATION_SVG_XML_TYPE:Ljavax/ws/rs/core/MediaType;

.field public static final APPLICATION_XHTML_XML:Ljava/lang/String; = "application/xhtml+xml"

.field public static final APPLICATION_XHTML_XML_TYPE:Ljavax/ws/rs/core/MediaType;

.field public static final APPLICATION_XML:Ljava/lang/String; = "application/xml"

.field public static final APPLICATION_XML_TYPE:Ljavax/ws/rs/core/MediaType;

.field public static final MEDIA_TYPE_WILDCARD:Ljava/lang/String; = "*"

.field public static final MULTIPART_FORM_DATA:Ljava/lang/String; = "multipart/form-data"

.field public static final MULTIPART_FORM_DATA_TYPE:Ljavax/ws/rs/core/MediaType;

.field public static final TEXT_HTML:Ljava/lang/String; = "text/html"

.field public static final TEXT_HTML_TYPE:Ljavax/ws/rs/core/MediaType;

.field public static final TEXT_PLAIN:Ljava/lang/String; = "text/plain"

.field public static final TEXT_PLAIN_TYPE:Ljavax/ws/rs/core/MediaType;

.field public static final TEXT_XML:Ljava/lang/String; = "text/xml"

.field public static final TEXT_XML_TYPE:Ljavax/ws/rs/core/MediaType;

.field public static final WILDCARD:Ljava/lang/String; = "*/*"

.field public static final WILDCARD_TYPE:Ljavax/ws/rs/core/MediaType;

.field private static final delegate:Ljavax/ws/rs/ext/RuntimeDelegate$HeaderDelegate;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljavax/ws/rs/ext/RuntimeDelegate$HeaderDelegate<",
            "Ljavax/ws/rs/core/MediaType;",
            ">;"
        }
    .end annotation
.end field

.field private static final emptyMap:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# instance fields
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

.field private subtype:Ljava/lang/String;

.field private type:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    invoke-static {}, Ljava/util/Collections;->emptyMap()Ljava/util/Map;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sput-object v0, Ljavax/ws/rs/core/MediaType;->emptyMap:Ljava/util/Map;

    .line 6
    .line 7
    invoke-static {}, Ljavax/ws/rs/ext/RuntimeDelegate;->getInstance()Ljavax/ws/rs/ext/RuntimeDelegate;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const-class v1, Ljavax/ws/rs/core/MediaType;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljavax/ws/rs/ext/RuntimeDelegate;->createHeaderDelegate(Ljava/lang/Class;)Ljavax/ws/rs/ext/RuntimeDelegate$HeaderDelegate;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sput-object v0, Ljavax/ws/rs/core/MediaType;->delegate:Ljavax/ws/rs/ext/RuntimeDelegate$HeaderDelegate;

    .line 18
    .line 19
    new-instance v0, Ljavax/ws/rs/core/MediaType;

    .line 20
    .line 21
    invoke-direct {v0}, Ljavax/ws/rs/core/MediaType;-><init>()V

    .line 22
    .line 23
    .line 24
    sput-object v0, Ljavax/ws/rs/core/MediaType;->WILDCARD_TYPE:Ljavax/ws/rs/core/MediaType;

    .line 25
    .line 26
    new-instance v0, Ljavax/ws/rs/core/MediaType;

    .line 27
    .line 28
    const-string v1, "application"

    .line 29
    .line 30
    const-string v2, "xml"

    .line 31
    .line 32
    invoke-direct {v0, v1, v2}, Ljavax/ws/rs/core/MediaType;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    sput-object v0, Ljavax/ws/rs/core/MediaType;->APPLICATION_XML_TYPE:Ljavax/ws/rs/core/MediaType;

    .line 36
    .line 37
    new-instance v0, Ljavax/ws/rs/core/MediaType;

    .line 38
    .line 39
    const-string v3, "atom+xml"

    .line 40
    .line 41
    invoke-direct {v0, v1, v3}, Ljavax/ws/rs/core/MediaType;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    sput-object v0, Ljavax/ws/rs/core/MediaType;->APPLICATION_ATOM_XML_TYPE:Ljavax/ws/rs/core/MediaType;

    .line 45
    .line 46
    new-instance v0, Ljavax/ws/rs/core/MediaType;

    .line 47
    .line 48
    const-string v3, "xhtml+xml"

    .line 49
    .line 50
    invoke-direct {v0, v1, v3}, Ljavax/ws/rs/core/MediaType;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    sput-object v0, Ljavax/ws/rs/core/MediaType;->APPLICATION_XHTML_XML_TYPE:Ljavax/ws/rs/core/MediaType;

    .line 54
    .line 55
    new-instance v0, Ljavax/ws/rs/core/MediaType;

    .line 56
    .line 57
    const-string v3, "svg+xml"

    .line 58
    .line 59
    invoke-direct {v0, v1, v3}, Ljavax/ws/rs/core/MediaType;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    sput-object v0, Ljavax/ws/rs/core/MediaType;->APPLICATION_SVG_XML_TYPE:Ljavax/ws/rs/core/MediaType;

    .line 63
    .line 64
    new-instance v0, Ljavax/ws/rs/core/MediaType;

    .line 65
    .line 66
    const-string v3, "json"

    .line 67
    .line 68
    invoke-direct {v0, v1, v3}, Ljavax/ws/rs/core/MediaType;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    sput-object v0, Ljavax/ws/rs/core/MediaType;->APPLICATION_JSON_TYPE:Ljavax/ws/rs/core/MediaType;

    .line 72
    .line 73
    new-instance v0, Ljavax/ws/rs/core/MediaType;

    .line 74
    .line 75
    const-string v3, "x-www-form-urlencoded"

    .line 76
    .line 77
    invoke-direct {v0, v1, v3}, Ljavax/ws/rs/core/MediaType;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    sput-object v0, Ljavax/ws/rs/core/MediaType;->APPLICATION_FORM_URLENCODED_TYPE:Ljavax/ws/rs/core/MediaType;

    .line 81
    .line 82
    new-instance v0, Ljavax/ws/rs/core/MediaType;

    .line 83
    .line 84
    const-string v3, "multipart"

    .line 85
    .line 86
    const-string v4, "form-data"

    .line 87
    .line 88
    invoke-direct {v0, v3, v4}, Ljavax/ws/rs/core/MediaType;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    sput-object v0, Ljavax/ws/rs/core/MediaType;->MULTIPART_FORM_DATA_TYPE:Ljavax/ws/rs/core/MediaType;

    .line 92
    .line 93
    new-instance v0, Ljavax/ws/rs/core/MediaType;

    .line 94
    .line 95
    const-string v3, "octet-stream"

    .line 96
    .line 97
    invoke-direct {v0, v1, v3}, Ljavax/ws/rs/core/MediaType;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    sput-object v0, Ljavax/ws/rs/core/MediaType;->APPLICATION_OCTET_STREAM_TYPE:Ljavax/ws/rs/core/MediaType;

    .line 101
    .line 102
    new-instance v0, Ljavax/ws/rs/core/MediaType;

    .line 103
    .line 104
    const-string v1, "plain"

    .line 105
    .line 106
    const-string v3, "text"

    .line 107
    .line 108
    invoke-direct {v0, v3, v1}, Ljavax/ws/rs/core/MediaType;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    sput-object v0, Ljavax/ws/rs/core/MediaType;->TEXT_PLAIN_TYPE:Ljavax/ws/rs/core/MediaType;

    .line 112
    .line 113
    new-instance v0, Ljavax/ws/rs/core/MediaType;

    .line 114
    .line 115
    invoke-direct {v0, v3, v2}, Ljavax/ws/rs/core/MediaType;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    sput-object v0, Ljavax/ws/rs/core/MediaType;->TEXT_XML_TYPE:Ljavax/ws/rs/core/MediaType;

    .line 119
    .line 120
    new-instance v0, Ljavax/ws/rs/core/MediaType;

    .line 121
    .line 122
    const-string v1, "html"

    .line 123
    .line 124
    invoke-direct {v0, v3, v1}, Ljavax/ws/rs/core/MediaType;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    sput-object v0, Ljavax/ws/rs/core/MediaType;->TEXT_HTML_TYPE:Ljavax/ws/rs/core/MediaType;

    .line 128
    .line 129
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 10
    const-string v0, "*"

    invoke-direct {p0, v0, v0}, Ljavax/ws/rs/core/MediaType;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 9
    sget-object v0, Ljavax/ws/rs/core/MediaType;->emptyMap:Ljava/util/Map;

    invoke-direct {p0, p1, p2, v0}, Ljavax/ws/rs/core/MediaType;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    const-string v0, "*"

    if-nez p1, :cond_0

    move-object p1, v0

    :cond_0
    iput-object p1, p0, Ljavax/ws/rs/core/MediaType;->type:Ljava/lang/String;

    if-nez p2, :cond_1

    move-object p2, v0

    .line 3
    :cond_1
    iput-object p2, p0, Ljavax/ws/rs/core/MediaType;->subtype:Ljava/lang/String;

    if-nez p3, :cond_2

    .line 4
    sget-object p1, Ljavax/ws/rs/core/MediaType;->emptyMap:Ljava/util/Map;

    iput-object p1, p0, Ljavax/ws/rs/core/MediaType;->parameters:Ljava/util/Map;

    goto :goto_1

    .line 5
    :cond_2
    new-instance p1, Ljava/util/TreeMap;

    new-instance p2, Ljavax/ws/rs/core/MediaType$1;

    invoke-direct {p2, p0}, Ljavax/ws/rs/core/MediaType$1;-><init>(Ljavax/ws/rs/core/MediaType;)V

    invoke-direct {p1, p2}, Ljava/util/TreeMap;-><init>(Ljava/util/Comparator;)V

    .line 6
    invoke-interface {p3}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object p2

    invoke-interface {p2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result p3

    if-eqz p3, :cond_3

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Ljava/util/Map$Entry;

    .line 7
    invoke-interface {p3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    move-result-object v0

    invoke-interface {p3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object p3

    invoke-interface {p1, v0, p3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    .line 8
    :cond_3
    invoke-static {p1}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    move-result-object p1

    iput-object p1, p0, Ljavax/ws/rs/core/MediaType;->parameters:Ljava/util/Map;

    :goto_1
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Ljavax/ws/rs/core/MediaType;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalArgumentException;
        }
    .end annotation

    .line 1
    sget-object v0, Ljavax/ws/rs/core/MediaType;->delegate:Ljavax/ws/rs/ext/RuntimeDelegate$HeaderDelegate;

    .line 2
    .line 3
    invoke-interface {v0, p0}, Ljavax/ws/rs/ext/RuntimeDelegate$HeaderDelegate;->fromString(Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljavax/ws/rs/core/MediaType;

    .line 8
    .line 9
    return-object p0
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Ljavax/ws/rs/core/MediaType;

    .line 6
    .line 7
    if-nez v1, :cond_1

    .line 8
    .line 9
    return v0

    .line 10
    :cond_1
    check-cast p1, Ljavax/ws/rs/core/MediaType;

    .line 11
    .line 12
    iget-object v1, p0, Ljavax/ws/rs/core/MediaType;->type:Ljava/lang/String;

    .line 13
    .line 14
    iget-object v2, p1, Ljavax/ws/rs/core/MediaType;->type:Ljava/lang/String;

    .line 15
    .line 16
    invoke-virtual {v1, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_2

    .line 21
    .line 22
    iget-object v1, p0, Ljavax/ws/rs/core/MediaType;->subtype:Ljava/lang/String;

    .line 23
    .line 24
    iget-object v2, p1, Ljavax/ws/rs/core/MediaType;->subtype:Ljava/lang/String;

    .line 25
    .line 26
    invoke-virtual {v1, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-eqz v1, :cond_2

    .line 31
    .line 32
    iget-object v1, p0, Ljavax/ws/rs/core/MediaType;->parameters:Ljava/util/Map;

    .line 33
    .line 34
    iget-object p1, p1, Ljavax/ws/rs/core/MediaType;->parameters:Ljava/util/Map;

    .line 35
    .line 36
    invoke-virtual {v1, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    if-eqz p1, :cond_2

    .line 41
    .line 42
    const/4 v0, 0x1

    .line 43
    :cond_2
    return v0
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
    iget-object v0, p0, Ljavax/ws/rs/core/MediaType;->parameters:Ljava/util/Map;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSubtype()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Ljavax/ws/rs/core/MediaType;->subtype:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getType()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Ljavax/ws/rs/core/MediaType;->type:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public hashCode()I
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Ljavax/ws/rs/core/MediaType;->type:Ljava/lang/String;

    .line 7
    .line 8
    invoke-virtual {v1}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    iget-object v1, p0, Ljavax/ws/rs/core/MediaType;->subtype:Ljava/lang/String;

    .line 16
    .line 17
    invoke-virtual {v1}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    iget-object v1, p0, Ljavax/ws/rs/core/MediaType;->parameters:Ljava/util/Map;

    .line 33
    .line 34
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    add-int/2addr v0, v1

    .line 39
    return v0
.end method

.method public isCompatible(Ljavax/ws/rs/core/MediaType;)Z
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    iget-object v1, p0, Ljavax/ws/rs/core/MediaType;->type:Ljava/lang/String;

    .line 6
    .line 7
    const-string v2, "*"

    .line 8
    .line 9
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    const/4 v3, 0x1

    .line 14
    if-nez v1, :cond_5

    .line 15
    .line 16
    iget-object v1, p1, Ljavax/ws/rs/core/MediaType;->type:Ljava/lang/String;

    .line 17
    .line 18
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_1

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    iget-object v1, p0, Ljavax/ws/rs/core/MediaType;->type:Ljava/lang/String;

    .line 26
    .line 27
    iget-object v4, p1, Ljavax/ws/rs/core/MediaType;->type:Ljava/lang/String;

    .line 28
    .line 29
    invoke-virtual {v1, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-eqz v1, :cond_3

    .line 34
    .line 35
    iget-object v1, p0, Ljavax/ws/rs/core/MediaType;->subtype:Ljava/lang/String;

    .line 36
    .line 37
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    if-nez v1, :cond_2

    .line 42
    .line 43
    iget-object v1, p1, Ljavax/ws/rs/core/MediaType;->subtype:Ljava/lang/String;

    .line 44
    .line 45
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    if-eqz v1, :cond_3

    .line 50
    .line 51
    :cond_2
    return v3

    .line 52
    :cond_3
    iget-object v1, p0, Ljavax/ws/rs/core/MediaType;->type:Ljava/lang/String;

    .line 53
    .line 54
    iget-object v2, p1, Ljavax/ws/rs/core/MediaType;->type:Ljava/lang/String;

    .line 55
    .line 56
    invoke-virtual {v1, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    if-eqz v1, :cond_4

    .line 61
    .line 62
    iget-object v1, p0, Ljavax/ws/rs/core/MediaType;->subtype:Ljava/lang/String;

    .line 63
    .line 64
    iget-object p1, p1, Ljavax/ws/rs/core/MediaType;->subtype:Ljava/lang/String;

    .line 65
    .line 66
    invoke-virtual {v1, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 67
    .line 68
    .line 69
    move-result p1

    .line 70
    if-eqz p1, :cond_4

    .line 71
    .line 72
    const/4 v0, 0x1

    .line 73
    :cond_4
    return v0

    .line 74
    :cond_5
    :goto_0
    return v3
.end method

.method public isWildcardSubtype()Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Ljavax/ws/rs/core/MediaType;->getSubtype()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "*"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public isWildcardType()Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Ljavax/ws/rs/core/MediaType;->getType()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "*"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Ljavax/ws/rs/core/MediaType;->delegate:Ljavax/ws/rs/ext/RuntimeDelegate$HeaderDelegate;

    .line 2
    .line 3
    invoke-interface {v0, p0}, Ljavax/ws/rs/ext/RuntimeDelegate$HeaderDelegate;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
