.class public final Lcom/apple/android/music/storeapi/modelprivate/Request;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;,
        Lcom/apple/android/music/storeapi/modelprivate/Request$Method;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u0012\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0008\u0005\n\u0002\u0010\u000b\n\u0002\u0008\u000b\n\u0002\u0010\u0008\n\u0002\u0008\u0011\n\u0002\u0010!\n\u0002\u0008\u000b\u0018\u00002\u00020\u0001:\u0002MNB\u0011\u0008\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0006\u0010L\u001a\u00020 R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u0008\u0010\t\"\u0004\u0008\n\u0010\u000bR\u001a\u0010\u000c\u001a\u00020\rX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u000e\u0010\u000f\"\u0004\u0008\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u0014\u0010\u0015\"\u0004\u0008\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u0019X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u001a\u0010\u001b\"\u0004\u0008\u001c\u0010\u001dR&\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020 0\u001fX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008!\u0010\"\"\u0004\u0008#\u0010$R\u001a\u0010%\u001a\u00020&X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\'\u0010(\"\u0004\u0008)\u0010*R\u001a\u0010+\u001a\u00020&X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008,\u0010(\"\u0004\u0008-\u0010*R\u001a\u0010.\u001a\u00020&X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008/\u0010(\"\u0004\u00080\u0010*R\u001a\u00101\u001a\u000202X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u00083\u00104\"\u0004\u00085\u00106R\u001a\u00107\u001a\u000202X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u00088\u00104\"\u0004\u00089\u00106R\u001a\u0010:\u001a\u000202X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008;\u00104\"\u0004\u0008<\u00106R\u001a\u0010=\u001a\u00020&X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008>\u0010(\"\u0004\u0008?\u0010*R&\u0010@\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00010\u001fX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008A\u0010\"\"\u0004\u0008B\u0010$R \u0010C\u001a\u0008\u0012\u0004\u0012\u00020 0DX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008E\u0010F\"\u0004\u0008G\u0010HR\u001a\u0010I\u001a\u00020&X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008J\u0010(\"\u0004\u0008K\u0010*\u00a8\u0006O"
    }
    d2 = {
        "Lcom/apple/android/music/storeapi/modelprivate/Request;",
        "",
        "builder",
        "Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;",
        "<init>",
        "(Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;)V",
        "uri",
        "Landroid/net/Uri;",
        "getUri",
        "()Landroid/net/Uri;",
        "setUri",
        "(Landroid/net/Uri;)V",
        "headers",
        "Lcom/apple/android/music/storeapi/modelprivate/Headers;",
        "getHeaders",
        "()Lcom/apple/android/music/storeapi/modelprivate/Headers;",
        "setHeaders",
        "(Lcom/apple/android/music/storeapi/modelprivate/Headers;)V",
        "body",
        "",
        "getBody",
        "()[B",
        "setBody",
        "([B)V",
        "method",
        "Lcom/apple/android/music/storeapi/modelprivate/Request$Method;",
        "getMethod",
        "()Lcom/apple/android/music/storeapi/modelprivate/Request$Method;",
        "setMethod",
        "(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V",
        "params",
        "",
        "",
        "getParams",
        "()Ljava/util/Map;",
        "setParams",
        "(Ljava/util/Map;)V",
        "streamMode",
        "",
        "getStreamMode",
        "()Z",
        "setStreamMode",
        "(Z)V",
        "shouldCache",
        "getShouldCache",
        "setShouldCache",
        "enforceIdmsOidPinning",
        "getEnforceIdmsOidPinning",
        "setEnforceIdmsOidPinning",
        "readTimeout",
        "",
        "getReadTimeout",
        "()I",
        "setReadTimeout",
        "(I)V",
        "writeTimeout",
        "getWriteTimeout",
        "setWriteTimeout",
        "connectTimeout",
        "getConnectTimeout",
        "setConnectTimeout",
        "followRedirects",
        "getFollowRedirects",
        "setFollowRedirects",
        "tagger",
        "getTagger",
        "setTagger",
        "extraCookies",
        "",
        "getExtraCookies",
        "()Ljava/util/List;",
        "setExtraCookies",
        "(Ljava/util/List;)V",
        "includeDefaultCookies",
        "getIncludeDefaultCookies",
        "setIncludeDefaultCookies",
        "urlWithParams",
        "Method",
        "Builder",
        "StoreApi_musicRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private body:[B

.field private connectTimeout:I

.field private enforceIdmsOidPinning:Z

.field private extraCookies:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private followRedirects:Z

.field private headers:Lcom/apple/android/music/storeapi/modelprivate/Headers;

.field private includeDefaultCookies:Z

.field private method:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

.field private params:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private readTimeout:I

.field private shouldCache:Z

.field private streamMode:Z

.field private tagger:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field private uri:Landroid/net/Uri;

.field private writeTimeout:I


# direct methods
.method public constructor <init>(Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;)V
    .locals 2

    .line 1
    const-string v0, "builder"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    new-instance v0, Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 10
    .line 11
    invoke-direct {v0}, Lcom/apple/android/music/storeapi/modelprivate/Headers;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Lcom/apple/android/music/storeapi/modelprivate/Request;->headers:Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    new-array v0, v0, [B

    .line 18
    .line 19
    iput-object v0, p0, Lcom/apple/android/music/storeapi/modelprivate/Request;->body:[B

    .line 20
    .line 21
    sget-object v0, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->GET:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 22
    .line 23
    iput-object v0, p0, Lcom/apple/android/music/storeapi/modelprivate/Request;->method:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 24
    .line 25
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 26
    .line 27
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object v0, p0, Lcom/apple/android/music/storeapi/modelprivate/Request;->params:Ljava/util/Map;

    .line 31
    .line 32
    const/4 v0, 0x1

    .line 33
    iput-boolean v0, p0, Lcom/apple/android/music/storeapi/modelprivate/Request;->followRedirects:Z

    .line 34
    .line 35
    new-instance v1, Ljava/util/LinkedHashMap;

    .line 36
    .line 37
    invoke-direct {v1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 38
    .line 39
    .line 40
    iput-object v1, p0, Lcom/apple/android/music/storeapi/modelprivate/Request;->tagger:Ljava/util/Map;

    .line 41
    .line 42
    new-instance v1, Ljava/util/ArrayList;

    .line 43
    .line 44
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 45
    .line 46
    .line 47
    iput-object v1, p0, Lcom/apple/android/music/storeapi/modelprivate/Request;->extraCookies:Ljava/util/List;

    .line 48
    .line 49
    iput-boolean v0, p0, Lcom/apple/android/music/storeapi/modelprivate/Request;->includeDefaultCookies:Z

    .line 50
    .line 51
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->getUri()Landroid/net/Uri;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    iput-object v0, p0, Lcom/apple/android/music/storeapi/modelprivate/Request;->uri:Landroid/net/Uri;

    .line 56
    .line 57
    iget-object v0, p0, Lcom/apple/android/music/storeapi/modelprivate/Request;->headers:Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 58
    .line 59
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->getHeaders()Ljava/util/Map;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    invoke-virtual {v0, v1}, Lcom/apple/android/music/storeapi/modelprivate/Headers;->putAllSingle(Ljava/util/Map;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->method()Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    iput-object v0, p0, Lcom/apple/android/music/storeapi/modelprivate/Request;->method:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 71
    .line 72
    iget-object v0, p0, Lcom/apple/android/music/storeapi/modelprivate/Request;->params:Ljava/util/Map;

    .line 73
    .line 74
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->params()Ljava/util/Map;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    invoke-interface {v0, v1}, Ljava/util/Map;->putAll(Ljava/util/Map;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->body()[B

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    iput-object v0, p0, Lcom/apple/android/music/storeapi/modelprivate/Request;->body:[B

    .line 86
    .line 87
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->getStreamMode()Z

    .line 88
    .line 89
    .line 90
    move-result v0

    .line 91
    iput-boolean v0, p0, Lcom/apple/android/music/storeapi/modelprivate/Request;->streamMode:Z

    .line 92
    .line 93
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->getShouldCache()Z

    .line 94
    .line 95
    .line 96
    move-result v0

    .line 97
    iput-boolean v0, p0, Lcom/apple/android/music/storeapi/modelprivate/Request;->shouldCache:Z

    .line 98
    .line 99
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->getEnforceIdmsOidPinning()Z

    .line 100
    .line 101
    .line 102
    move-result v0

    .line 103
    iput-boolean v0, p0, Lcom/apple/android/music/storeapi/modelprivate/Request;->enforceIdmsOidPinning:Z

    .line 104
    .line 105
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->getReadTimeout()I

    .line 106
    .line 107
    .line 108
    move-result v0

    .line 109
    iput v0, p0, Lcom/apple/android/music/storeapi/modelprivate/Request;->readTimeout:I

    .line 110
    .line 111
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->getWriteTimeout()I

    .line 112
    .line 113
    .line 114
    move-result v0

    .line 115
    iput v0, p0, Lcom/apple/android/music/storeapi/modelprivate/Request;->writeTimeout:I

    .line 116
    .line 117
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->getConnectTimeout()I

    .line 118
    .line 119
    .line 120
    move-result v0

    .line 121
    iput v0, p0, Lcom/apple/android/music/storeapi/modelprivate/Request;->connectTimeout:I

    .line 122
    .line 123
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->getFollowRedirects()Z

    .line 124
    .line 125
    .line 126
    move-result v0

    .line 127
    iput-boolean v0, p0, Lcom/apple/android/music/storeapi/modelprivate/Request;->followRedirects:Z

    .line 128
    .line 129
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->getTagger()Ljava/util/Map;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    iput-object v0, p0, Lcom/apple/android/music/storeapi/modelprivate/Request;->tagger:Ljava/util/Map;

    .line 134
    .line 135
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->getExtraCookies()Ljava/util/List;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    iput-object v0, p0, Lcom/apple/android/music/storeapi/modelprivate/Request;->extraCookies:Ljava/util/List;

    .line 140
    .line 141
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->getIncludeDefaultCookies()Z

    .line 142
    .line 143
    .line 144
    move-result p1

    .line 145
    iput-boolean p1, p0, Lcom/apple/android/music/storeapi/modelprivate/Request;->includeDefaultCookies:Z

    .line 146
    .line 147
    return-void
.end method


# virtual methods
.method public final getBody()[B
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/modelprivate/Request;->body:[B

    .line 2
    .line 3
    return-object p0
.end method

.method public final getConnectTimeout()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/storeapi/modelprivate/Request;->connectTimeout:I

    .line 2
    .line 3
    return p0
.end method

.method public final getEnforceIdmsOidPinning()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/modelprivate/Request;->enforceIdmsOidPinning:Z

    .line 2
    .line 3
    return p0
.end method

.method public final getExtraCookies()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/modelprivate/Request;->extraCookies:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getFollowRedirects()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/modelprivate/Request;->followRedirects:Z

    .line 2
    .line 3
    return p0
.end method

.method public final getHeaders()Lcom/apple/android/music/storeapi/modelprivate/Headers;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/modelprivate/Request;->headers:Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getIncludeDefaultCookies()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/modelprivate/Request;->includeDefaultCookies:Z

    .line 2
    .line 3
    return p0
.end method

.method public final getMethod()Lcom/apple/android/music/storeapi/modelprivate/Request$Method;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/modelprivate/Request;->method:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getParams()Ljava/util/Map;
    .locals 0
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
    iget-object p0, p0, Lcom/apple/android/music/storeapi/modelprivate/Request;->params:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getReadTimeout()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/storeapi/modelprivate/Request;->readTimeout:I

    .line 2
    .line 3
    return p0
.end method

.method public final getShouldCache()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/modelprivate/Request;->shouldCache:Z

    .line 2
    .line 3
    return p0
.end method

.method public final getStreamMode()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/modelprivate/Request;->streamMode:Z

    .line 2
    .line 3
    return p0
.end method

.method public final getTagger()Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/modelprivate/Request;->tagger:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getUri()Landroid/net/Uri;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/modelprivate/Request;->uri:Landroid/net/Uri;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getWriteTimeout()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/storeapi/modelprivate/Request;->writeTimeout:I

    .line 2
    .line 3
    return p0
.end method

.method public final setBody([B)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/storeapi/modelprivate/Request;->body:[B

    .line 7
    .line 8
    return-void
.end method

.method public final setConnectTimeout(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/storeapi/modelprivate/Request;->connectTimeout:I

    .line 2
    .line 3
    return-void
.end method

.method public final setEnforceIdmsOidPinning(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/storeapi/modelprivate/Request;->enforceIdmsOidPinning:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setExtraCookies(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/storeapi/modelprivate/Request;->extraCookies:Ljava/util/List;

    .line 7
    .line 8
    return-void
.end method

.method public final setFollowRedirects(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/storeapi/modelprivate/Request;->followRedirects:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setHeaders(Lcom/apple/android/music/storeapi/modelprivate/Headers;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/storeapi/modelprivate/Request;->headers:Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 7
    .line 8
    return-void
.end method

.method public final setIncludeDefaultCookies(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/storeapi/modelprivate/Request;->includeDefaultCookies:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setMethod(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/storeapi/modelprivate/Request;->method:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 7
    .line 8
    return-void
.end method

.method public final setParams(Ljava/util/Map;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/storeapi/modelprivate/Request;->params:Ljava/util/Map;

    .line 7
    .line 8
    return-void
.end method

.method public final setReadTimeout(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/storeapi/modelprivate/Request;->readTimeout:I

    .line 2
    .line 3
    return-void
.end method

.method public final setShouldCache(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/storeapi/modelprivate/Request;->shouldCache:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setStreamMode(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/storeapi/modelprivate/Request;->streamMode:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setTagger(Ljava/util/Map;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/storeapi/modelprivate/Request;->tagger:Ljava/util/Map;

    .line 7
    .line 8
    return-void
.end method

.method public final setUri(Landroid/net/Uri;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/storeapi/modelprivate/Request;->uri:Landroid/net/Uri;

    .line 2
    .line 3
    return-void
.end method

.method public final setWriteTimeout(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/storeapi/modelprivate/Request;->writeTimeout:I

    .line 2
    .line 3
    return-void
.end method

.method public final urlWithParams()Ljava/lang/String;
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/storeapi/modelprivate/Request;->params:Ljava/util/Map;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    move-object v1, v0

    .line 8
    check-cast v1, Ljava/lang/Iterable;

    .line 9
    .line 10
    const/4 v4, 0x0

    .line 11
    const/4 v5, 0x0

    .line 12
    const-string v2, "&"

    .line 13
    .line 14
    const/4 v3, 0x0

    .line 15
    const/16 v6, 0x3e

    .line 16
    .line 17
    invoke-static/range {v1 .. v6}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    iget-object p0, p0, Lcom/apple/android/music/storeapi/modelprivate/Request;->uri:Landroid/net/Uri;

    .line 22
    .line 23
    new-instance v1, Ljava/lang/StringBuilder;

    .line 24
    .line 25
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    const-string p0, "?"

    .line 32
    .line 33
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    return-object p0
.end method
