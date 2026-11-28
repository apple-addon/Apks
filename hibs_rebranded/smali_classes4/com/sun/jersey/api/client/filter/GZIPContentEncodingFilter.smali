.class public Lcom/sun/jersey/api/client/filter/GZIPContentEncodingFilter;
.super Lcom/sun/jersey/api/client/filter/ClientFilter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/sun/jersey/api/client/filter/GZIPContentEncodingFilter$Adapter;
    }
.end annotation


# instance fields
.field private final compressRequestEntity:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x1

    .line 1
    invoke-direct {p0, v0}, Lcom/sun/jersey/api/client/filter/GZIPContentEncodingFilter;-><init>(Z)V

    return-void
.end method

.method public constructor <init>(Z)V
    .locals 0

    .line 2
    invoke-direct {p0}, Lcom/sun/jersey/api/client/filter/ClientFilter;-><init>()V

    .line 3
    iput-boolean p1, p0, Lcom/sun/jersey/api/client/filter/GZIPContentEncodingFilter;->compressRequestEntity:Z

    return-void
.end method


# virtual methods
.method public handle(Lcom/sun/jersey/api/client/ClientRequest;)Lcom/sun/jersey/api/client/ClientResponse;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/sun/jersey/api/client/ClientHandlerException;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/sun/jersey/api/client/ClientRequest;->getHeaders()Ljavax/ws/rs/core/MultivaluedMap;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "Accept-Encoding"

    .line 6
    .line 7
    invoke-interface {v0, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const-string v2, "gzip"

    .line 12
    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {p1}, Lcom/sun/jersey/api/client/ClientRequest;->getHeaders()Ljavax/ws/rs/core/MultivaluedMap;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-interface {v0, v1, v2}, Ljavax/ws/rs/core/MultivaluedMap;->add(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    invoke-virtual {p1}, Lcom/sun/jersey/api/client/ClientRequest;->getEntity()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    const-string v1, "Content-Encoding"

    .line 27
    .line 28
    if-eqz v0, :cond_2

    .line 29
    .line 30
    invoke-virtual {p1}, Lcom/sun/jersey/api/client/ClientRequest;->getHeaders()Ljavax/ws/rs/core/MultivaluedMap;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-interface {v0, v1}, Ljavax/ws/rs/core/MultivaluedMap;->getFirst(Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    if-eqz v0, :cond_1

    .line 39
    .line 40
    invoke-virtual {v0, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-eqz v0, :cond_1

    .line 45
    .line 46
    new-instance v0, Lcom/sun/jersey/api/client/filter/GZIPContentEncodingFilter$Adapter;

    .line 47
    .line 48
    invoke-virtual {p1}, Lcom/sun/jersey/api/client/ClientRequest;->getAdapter()Lcom/sun/jersey/api/client/ClientRequestAdapter;

    .line 49
    .line 50
    .line 51
    move-result-object v3

    .line 52
    invoke-direct {v0, v3}, Lcom/sun/jersey/api/client/filter/GZIPContentEncodingFilter$Adapter;-><init>(Lcom/sun/jersey/api/client/ClientRequestAdapter;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p1, v0}, Lcom/sun/jersey/api/client/ClientRequest;->setAdapter(Lcom/sun/jersey/api/client/ClientRequestAdapter;)V

    .line 56
    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_1
    iget-boolean v0, p0, Lcom/sun/jersey/api/client/filter/GZIPContentEncodingFilter;->compressRequestEntity:Z

    .line 60
    .line 61
    if-eqz v0, :cond_2

    .line 62
    .line 63
    invoke-virtual {p1}, Lcom/sun/jersey/api/client/ClientRequest;->getHeaders()Ljavax/ws/rs/core/MultivaluedMap;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    invoke-interface {v0, v1, v2}, Ljavax/ws/rs/core/MultivaluedMap;->add(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    new-instance v0, Lcom/sun/jersey/api/client/filter/GZIPContentEncodingFilter$Adapter;

    .line 71
    .line 72
    invoke-virtual {p1}, Lcom/sun/jersey/api/client/ClientRequest;->getAdapter()Lcom/sun/jersey/api/client/ClientRequestAdapter;

    .line 73
    .line 74
    .line 75
    move-result-object v3

    .line 76
    invoke-direct {v0, v3}, Lcom/sun/jersey/api/client/filter/GZIPContentEncodingFilter$Adapter;-><init>(Lcom/sun/jersey/api/client/ClientRequestAdapter;)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {p1, v0}, Lcom/sun/jersey/api/client/ClientRequest;->setAdapter(Lcom/sun/jersey/api/client/ClientRequestAdapter;)V

    .line 80
    .line 81
    .line 82
    :cond_2
    :goto_0
    invoke-virtual {p0}, Lcom/sun/jersey/api/client/filter/ClientFilter;->getNext()Lcom/sun/jersey/api/client/ClientHandler;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    invoke-interface {v0, p1}, Lcom/sun/jersey/api/client/ClientHandler;->handle(Lcom/sun/jersey/api/client/ClientRequest;)Lcom/sun/jersey/api/client/ClientResponse;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    invoke-virtual {p1}, Lcom/sun/jersey/api/client/ClientResponse;->hasEntity()Z

    .line 91
    .line 92
    .line 93
    move-result v0

    .line 94
    if-eqz v0, :cond_3

    .line 95
    .line 96
    invoke-virtual {p1}, Lcom/sun/jersey/api/client/ClientResponse;->getHeaders()Ljavax/ws/rs/core/MultivaluedMap;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    invoke-interface {v0, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    move-result v0

    .line 104
    if-eqz v0, :cond_3

    .line 105
    .line 106
    invoke-virtual {p1}, Lcom/sun/jersey/api/client/ClientResponse;->getHeaders()Ljavax/ws/rs/core/MultivaluedMap;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    invoke-interface {v0, v1}, Ljavax/ws/rs/core/MultivaluedMap;->getFirst(Ljava/lang/Object;)Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    check-cast v0, Ljava/lang/String;

    .line 115
    .line 116
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    move-result v0

    .line 120
    if-eqz v0, :cond_3

    .line 121
    .line 122
    invoke-virtual {p1}, Lcom/sun/jersey/api/client/ClientResponse;->getHeaders()Ljavax/ws/rs/core/MultivaluedMap;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    invoke-interface {v0, v1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    :try_start_0
    new-instance v0, Ljava/util/zip/GZIPInputStream;

    .line 130
    .line 131
    invoke-virtual {p1}, Lcom/sun/jersey/api/client/ClientResponse;->getEntityInputStream()Ljava/io/InputStream;

    .line 132
    .line 133
    .line 134
    move-result-object v1

    .line 135
    invoke-direct {v0, v1}, Ljava/util/zip/GZIPInputStream;-><init>(Ljava/io/InputStream;)V

    .line 136
    .line 137
    .line 138
    invoke-virtual {p1, v0}, Lcom/sun/jersey/api/client/ClientResponse;->setEntityInputStream(Ljava/io/InputStream;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 139
    .line 140
    .line 141
    goto :goto_1

    .line 142
    :catch_0
    move-exception p1

    .line 143
    new-instance v0, Lcom/sun/jersey/api/client/ClientHandlerException;

    .line 144
    .line 145
    invoke-direct {v0, p1}, Lcom/sun/jersey/api/client/ClientHandlerException;-><init>(Ljava/lang/Throwable;)V

    .line 146
    .line 147
    .line 148
    throw v0

    .line 149
    :cond_3
    :goto_1
    return-object p1
.end method
