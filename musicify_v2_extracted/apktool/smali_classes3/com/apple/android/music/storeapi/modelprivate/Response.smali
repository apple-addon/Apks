.class public Lcom/apple/android/music/storeapi/modelprivate/Response;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/storeapi/modelprivate/Response$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0005\n\u0002\u0010\u000e\n\u0002\u0008\u0005\n\u0002\u0010\u0012\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u0008\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0010$\n\u0002\u0008\u0004\u0008\u0016\u0018\u0000 12\u00020\u0001:\u00011B\t\u0008\u0016\u00a2\u0006\u0004\u0008\u0002\u0010\u0003B\u0011\u0008\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0000\u00a2\u0006\u0004\u0008\u0002\u0010\u0005J\u0008\u0010*\u001a\u0004\u0018\u00010\u0007J\u0006\u0010+\u001a\u00020\u0007J\u0006\u0010,\u001a\u00020\u0013J\u0014\u0010-\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0001\u0018\u00010.J\u0006\u0010/\u001a\u00020\u001fJ\u0008\u00100\u001a\u00020\u0007H\u0016R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u0008\u0010\t\"\u0004\u0008\n\u0010\u000bR\u001a\u0010\u000c\u001a\u00020\rX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u000e\u0010\u000f\"\u0004\u0008\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u0014\u0010\u0015\"\u0004\u0008\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u0019X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u001a\u0010\u001b\"\u0004\u0008\u001c\u0010\u001dR\u001a\u0010\u001e\u001a\u00020\u001fX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008 \u0010!\"\u0004\u0008\"\u0010#R\u001c\u0010$\u001a\u0004\u0018\u00010%X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008&\u0010\'\"\u0004\u0008(\u0010)\u00a8\u00062"
    }
    d2 = {
        "Lcom/apple/android/music/storeapi/modelprivate/Response;",
        "",
        "<init>",
        "()V",
        "response",
        "(Lcom/apple/android/music/storeapi/modelprivate/Response;)V",
        "requestUrl",
        "",
        "getRequestUrl",
        "()Ljava/lang/String;",
        "setRequestUrl",
        "(Ljava/lang/String;)V",
        "body",
        "",
        "getBody",
        "()[B",
        "setBody",
        "([B)V",
        "bodyStream",
        "Ljava/io/InputStream;",
        "getBodyStream",
        "()Ljava/io/InputStream;",
        "setBodyStream",
        "(Ljava/io/InputStream;)V",
        "statusCode",
        "",
        "getStatusCode",
        "()I",
        "setStatusCode",
        "(I)V",
        "headers",
        "Lcom/apple/android/music/storeapi/modelprivate/Headers;",
        "getHeaders",
        "()Lcom/apple/android/music/storeapi/modelprivate/Headers;",
        "setHeaders",
        "(Lcom/apple/android/music/storeapi/modelprivate/Headers;)V",
        "error",
        "Lcom/apple/android/music/storeapi/modelprivate/Error;",
        "getError",
        "()Lcom/apple/android/music/storeapi/modelprivate/Error;",
        "setError",
        "(Lcom/apple/android/music/storeapi/modelprivate/Error;)V",
        "contentType",
        "bodyAsString",
        "bodyAsInputStream",
        "bodyAsMap",
        "",
        "headersIncludingBodyEmbedded",
        "toString",
        "Companion",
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


# static fields
.field public static final Companion:Lcom/apple/android/music/storeapi/modelprivate/Response$Companion;

.field private static final EmptyStream:Ljava/io/ByteArrayInputStream;

.field private static final FAILURE_TYPE:Ljava/lang/String; = "failureType"

.field private static final TAG:Ljava/lang/String;


# instance fields
.field private body:[B

.field private bodyStream:Ljava/io/InputStream;

.field private error:Lcom/apple/android/music/storeapi/modelprivate/Error;

.field private headers:Lcom/apple/android/music/storeapi/modelprivate/Headers;

.field private requestUrl:Ljava/lang/String;

.field private statusCode:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/storeapi/modelprivate/Response$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/storeapi/modelprivate/Response$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/storeapi/modelprivate/Response;->Companion:Lcom/apple/android/music/storeapi/modelprivate/Response$Companion;

    .line 8
    .line 9
    const-string v0, "Response"

    .line 10
    .line 11
    sput-object v0, Lcom/apple/android/music/storeapi/modelprivate/Response;->TAG:Ljava/lang/String;

    .line 12
    .line 13
    new-instance v0, Ljava/io/ByteArrayInputStream;

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    new-array v1, v1, [B

    .line 17
    .line 18
    invoke-direct {v0, v1}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    .line 19
    .line 20
    .line 21
    sput-object v0, Lcom/apple/android/music/storeapi/modelprivate/Response;->EmptyStream:Ljava/io/ByteArrayInputStream;

    .line 22
    .line 23
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [B

    iput-object v0, p0, Lcom/apple/android/music/storeapi/modelprivate/Response;->body:[B

    .line 3
    sget-object v0, Lcom/apple/android/music/storeapi/modelprivate/Response;->EmptyStream:Ljava/io/ByteArrayInputStream;

    iput-object v0, p0, Lcom/apple/android/music/storeapi/modelprivate/Response;->bodyStream:Ljava/io/InputStream;

    .line 4
    new-instance v0, Lcom/apple/android/music/storeapi/modelprivate/Headers;

    invoke-direct {v0}, Lcom/apple/android/music/storeapi/modelprivate/Headers;-><init>()V

    iput-object v0, p0, Lcom/apple/android/music/storeapi/modelprivate/Response;->headers:Lcom/apple/android/music/storeapi/modelprivate/Headers;

    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/storeapi/modelprivate/Response;)V
    .locals 3

    const-string v0, "response"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 6
    new-array v0, v0, [B

    iput-object v0, p0, Lcom/apple/android/music/storeapi/modelprivate/Response;->body:[B

    .line 7
    sget-object v0, Lcom/apple/android/music/storeapi/modelprivate/Response;->EmptyStream:Ljava/io/ByteArrayInputStream;

    iput-object v0, p0, Lcom/apple/android/music/storeapi/modelprivate/Response;->bodyStream:Ljava/io/InputStream;

    .line 8
    new-instance v0, Lcom/apple/android/music/storeapi/modelprivate/Headers;

    invoke-direct {v0}, Lcom/apple/android/music/storeapi/modelprivate/Headers;-><init>()V

    iput-object v0, p0, Lcom/apple/android/music/storeapi/modelprivate/Response;->headers:Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 9
    iget-object v0, p1, Lcom/apple/android/music/storeapi/modelprivate/Response;->body:[B

    iput-object v0, p0, Lcom/apple/android/music/storeapi/modelprivate/Response;->body:[B

    .line 10
    iget v0, p1, Lcom/apple/android/music/storeapi/modelprivate/Response;->statusCode:I

    iput v0, p0, Lcom/apple/android/music/storeapi/modelprivate/Response;->statusCode:I

    .line 11
    iget-object v0, p1, Lcom/apple/android/music/storeapi/modelprivate/Response;->headers:Lcom/apple/android/music/storeapi/modelprivate/Headers;

    iput-object v0, p0, Lcom/apple/android/music/storeapi/modelprivate/Response;->headers:Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 12
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/modelprivate/Response;->contentType()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_1

    const-string v1, "text/xml"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x1

    if-ne v0, v1, :cond_1

    new-instance v0, Ljava/io/ByteArrayInputStream;

    .line 13
    iget-object p1, p1, Lcom/apple/android/music/storeapi/modelprivate/Response;->body:[B

    invoke-direct {v0, p1}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    invoke-static {v0}, LPb/e;->e(Ljava/io/InputStream;)Ljava/util/Map;

    move-result-object p1

    .line 14
    invoke-interface {p1}, Ljava/util/Map;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_1

    .line 15
    const-string v0, "failureType"

    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    instance-of v0, p1, Ljava/lang/String;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    check-cast p1, Ljava/lang/String;

    goto :goto_0

    :cond_0
    move-object p1, v1

    :goto_0
    if-eqz p1, :cond_1

    .line 16
    new-instance v0, Lcom/apple/android/music/storeapi/modelprivate/Error;

    const/4 v2, 0x2

    invoke-direct {v0, p1, v1, v2, v1}, Lcom/apple/android/music/storeapi/modelprivate/Error;-><init>(Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/g;)V

    iput-object v0, p0, Lcom/apple/android/music/storeapi/modelprivate/Response;->error:Lcom/apple/android/music/storeapi/modelprivate/Error;

    :cond_1
    return-void
.end method

.method public static final synthetic access$getEmptyStream$cp()Ljava/io/ByteArrayInputStream;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/storeapi/modelprivate/Response;->EmptyStream:Ljava/io/ByteArrayInputStream;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public final bodyAsInputStream()Ljava/io/InputStream;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/storeapi/modelprivate/Response;->bodyStream:Ljava/io/InputStream;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/android/music/storeapi/modelprivate/Response;->EmptyStream:Ljava/io/ByteArrayInputStream;

    .line 4
    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    new-instance v0, Ljava/io/ByteArrayInputStream;

    .line 12
    .line 13
    iget-object p0, p0, Lcom/apple/android/music/storeapi/modelprivate/Response;->body:[B

    .line 14
    .line 15
    invoke-direct {v0, p0}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    .line 16
    .line 17
    .line 18
    return-object v0

    .line 19
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/storeapi/modelprivate/Response;->bodyStream:Ljava/io/InputStream;

    .line 20
    .line 21
    return-object p0
.end method

.method public final bodyAsMap()Ljava/util/Map;
    .locals 5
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
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/modelprivate/Response;->contentType()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "text/xml"

    .line 6
    .line 7
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/modelprivate/Response;->bodyAsInputStream()Ljava/io/InputStream;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-static {p0}, LPb/e;->e(Ljava/io/InputStream;)Ljava/util/Map;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0

    .line 22
    :cond_0
    const-string v1, "application/json"

    .line 23
    .line 24
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_5

    .line 29
    .line 30
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/modelprivate/Response;->bodyAsInputStream()Ljava/io/InputStream;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    sget-object v0, Lbi/y;->a:Lbi/y;

    .line 35
    .line 36
    const-string v1, "responseBody"

    .line 37
    .line 38
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    :try_start_0
    new-instance v1, Lcom/google/gson/Gson;

    .line 42
    .line 43
    invoke-direct {v1}, Lcom/google/gson/Gson;-><init>()V

    .line 44
    .line 45
    .line 46
    new-instance v2, Lcom/apple/android/music/storeapi/utils/ExtensionsKt$jsonMapFromResponse$type$1;

    .line 47
    .line 48
    invoke-direct {v2}, Lcom/apple/android/music/storeapi/utils/ExtensionsKt$jsonMapFromResponse$type$1;-><init>()V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v2}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    sget-object v3, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 56
    .line 57
    new-instance v4, Ljava/io/InputStreamReader;

    .line 58
    .line 59
    invoke-direct {v4, p0, v3}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;Ljava/nio/charset/Charset;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v1, v4, v2}, Lcom/google/gson/Gson;->fromJson(Ljava/io/Reader;Ljava/lang/reflect/Type;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    check-cast p0, Ljava/util/Map;

    .line 67
    .line 68
    if-eqz p0, :cond_4

    .line 69
    .line 70
    new-instance v1, Ljava/util/LinkedHashMap;

    .line 71
    .line 72
    invoke-direct {v1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 73
    .line 74
    .line 75
    invoke-interface {p0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    :cond_1
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 84
    .line 85
    .line 86
    move-result v2

    .line 87
    if-eqz v2, :cond_2

    .line 88
    .line 89
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    check-cast v2, Ljava/util/Map$Entry;

    .line 94
    .line 95
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v3

    .line 99
    if-eqz v3, :cond_1

    .line 100
    .line 101
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object v3

    .line 105
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v2

    .line 109
    invoke-virtual {v1, v3, v2}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    goto :goto_0

    .line 113
    :cond_2
    new-instance p0, Ljava/util/LinkedHashMap;

    .line 114
    .line 115
    invoke-interface {v1}, Ljava/util/Map;->size()I

    .line 116
    .line 117
    .line 118
    move-result v2

    .line 119
    invoke-static {v2}, Lbi/G;->n(I)I

    .line 120
    .line 121
    .line 122
    move-result v2

    .line 123
    invoke-direct {p0, v2}, Ljava/util/LinkedHashMap;-><init>(I)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {v1}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    .line 127
    .line 128
    .line 129
    move-result-object v1

    .line 130
    check-cast v1, Ljava/lang/Iterable;

    .line 131
    .line 132
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 133
    .line 134
    .line 135
    move-result-object v1

    .line 136
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 137
    .line 138
    .line 139
    move-result v2

    .line 140
    if-eqz v2, :cond_3

    .line 141
    .line 142
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    move-result-object v2

    .line 146
    move-object v3, v2

    .line 147
    check-cast v3, Ljava/util/Map$Entry;

    .line 148
    .line 149
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 150
    .line 151
    .line 152
    move-result-object v3

    .line 153
    check-cast v2, Ljava/util/Map$Entry;

    .line 154
    .line 155
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    move-result-object v2

    .line 159
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 160
    .line 161
    .line 162
    invoke-interface {p0, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 163
    .line 164
    .line 165
    goto :goto_1

    .line 166
    :cond_3
    move-object v0, p0

    .line 167
    :catch_0
    :cond_4
    return-object v0

    .line 168
    :cond_5
    const/4 p0, 0x0

    .line 169
    return-object p0
.end method

.method public final bodyAsString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/String;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/storeapi/modelprivate/Response;->body:[B

    .line 4
    .line 5
    sget-object v1, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 6
    .line 7
    invoke-direct {v0, p0, v1}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public final contentType()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/modelprivate/Response;->headers:Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 2
    .line 3
    const-string v0, "content-type"

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Lcom/apple/android/music/storeapi/modelprivate/Headers;->get(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public final getBody()[B
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/modelprivate/Response;->body:[B

    .line 2
    .line 3
    return-object p0
.end method

.method public final getBodyStream()Ljava/io/InputStream;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/modelprivate/Response;->bodyStream:Ljava/io/InputStream;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getError()Lcom/apple/android/music/storeapi/modelprivate/Error;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/modelprivate/Response;->error:Lcom/apple/android/music/storeapi/modelprivate/Error;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getHeaders()Lcom/apple/android/music/storeapi/modelprivate/Headers;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/modelprivate/Response;->headers:Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getRequestUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/modelprivate/Response;->requestUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getStatusCode()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/storeapi/modelprivate/Response;->statusCode:I

    .line 2
    .line 3
    return p0
.end method

.method public final headersIncludingBodyEmbedded()Lcom/apple/android/music/storeapi/modelprivate/Headers;
    .locals 4

    .line 1
    new-instance v0, Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/storeapi/modelprivate/Headers;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/apple/android/music/storeapi/modelprivate/Response;->headers:Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 7
    .line 8
    const-string v2, "content-type"

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Lcom/apple/android/music/storeapi/modelprivate/Headers;->get(Ljava/lang/String;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    sget-object v2, Lcom/apple/android/music/storeapi/modelprivate/Response;->Companion:Lcom/apple/android/music/storeapi/modelprivate/Response$Companion;

    .line 15
    .line 16
    invoke-static {v2, v1}, Lcom/apple/android/music/storeapi/modelprivate/Response$Companion;->access$isParseable(Lcom/apple/android/music/storeapi/modelprivate/Response$Companion;Ljava/lang/String;)Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_2

    .line 21
    .line 22
    :try_start_0
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/modelprivate/Response;->bodyAsMap()Ljava/util/Map;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    const/4 v2, 0x0

    .line 27
    if-eqz v1, :cond_0

    .line 28
    .line 29
    const-string v3, "headers"

    .line 30
    .line 31
    invoke-interface {v1, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    goto :goto_0

    .line 36
    :catch_0
    move-exception v1

    .line 37
    goto :goto_1

    .line 38
    :cond_0
    move-object v1, v2

    .line 39
    :goto_0
    instance-of v3, v1, Ljava/util/Map;

    .line 40
    .line 41
    if-eqz v3, :cond_1

    .line 42
    .line 43
    move-object v2, v1

    .line 44
    check-cast v2, Ljava/util/Map;

    .line 45
    .line 46
    :cond_1
    if-eqz v2, :cond_2

    .line 47
    .line 48
    invoke-virtual {v0, v2}, Lcom/apple/android/music/storeapi/modelprivate/Headers;->putAllSingle(Ljava/util/Map;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 49
    .line 50
    .line 51
    goto :goto_2

    .line 52
    :goto_1
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    :cond_2
    :goto_2
    iget-object p0, p0, Lcom/apple/android/music/storeapi/modelprivate/Response;->headers:Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 56
    .line 57
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    :cond_3
    :goto_3
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    if-eqz v1, :cond_4

    .line 66
    .line 67
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    check-cast v1, Lkotlin/Pair;

    .line 72
    .line 73
    invoke-virtual {v1}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    check-cast v2, Ljava/lang/String;

    .line 78
    .line 79
    invoke-virtual {v1}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    instance-of v3, v1, Ljava/lang/String;

    .line 84
    .line 85
    if-eqz v3, :cond_3

    .line 86
    .line 87
    invoke-virtual {v0, v2, v1}, Lcom/apple/android/music/storeapi/modelprivate/Headers;->set(Ljava/lang/String;Ljava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    goto :goto_3

    .line 91
    :cond_4
    return-object v0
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
    iput-object p1, p0, Lcom/apple/android/music/storeapi/modelprivate/Response;->body:[B

    .line 7
    .line 8
    return-void
.end method

.method public final setBodyStream(Ljava/io/InputStream;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/storeapi/modelprivate/Response;->bodyStream:Ljava/io/InputStream;

    .line 7
    .line 8
    return-void
.end method

.method public final setError(Lcom/apple/android/music/storeapi/modelprivate/Error;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/storeapi/modelprivate/Response;->error:Lcom/apple/android/music/storeapi/modelprivate/Error;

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
    iput-object p1, p0, Lcom/apple/android/music/storeapi/modelprivate/Response;->headers:Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 7
    .line 8
    return-void
.end method

.method public final setRequestUrl(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/storeapi/modelprivate/Response;->requestUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setStatusCode(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/storeapi/modelprivate/Response;->statusCode:I

    .line 2
    .line 3
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .line 1
    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, Lcom/apple/android/music/storeapi/modelprivate/Response;->statusCode:I

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/modelprivate/Response;->bodyAsString()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    const/16 v2, 0x64

    .line 12
    .line 13
    invoke-static {v2, p0}, LGj/B;->q0(ILjava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    new-instance v2, Ljava/lang/StringBuilder;

    .line 18
    .line 19
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    const-string v0, " StatusCode = "

    .line 26
    .line 27
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v0, " body = \""

    .line 34
    .line 35
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    const-string p0, "\""

    .line 42
    .line 43
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    return-object p0
.end method
