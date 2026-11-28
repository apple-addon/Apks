.class final Lcom/sun/jersey/api/client/RequestWriter$RequestEntityWriterImpl;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/sun/jersey/api/client/RequestWriter$RequestEntityWriter;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/sun/jersey/api/client/RequestWriter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "RequestEntityWriterImpl"
.end annotation


# instance fields
.field private final bw:Ljavax/ws/rs/ext/MessageBodyWriter;

.field private final cr:Lcom/sun/jersey/api/client/ClientRequest;

.field private final entity:Ljava/lang/Object;

.field private final entityType:Ljava/lang/reflect/Type;

.field private mediaType:Ljavax/ws/rs/core/MediaType;

.field private final size:J

.field final synthetic this$0:Lcom/sun/jersey/api/client/RequestWriter;


# direct methods
.method public constructor <init>(Lcom/sun/jersey/api/client/RequestWriter;Lcom/sun/jersey/api/client/ClientRequest;)V
    .locals 7

    .line 1
    iput-object p1, p0, Lcom/sun/jersey/api/client/RequestWriter$RequestEntityWriterImpl;->this$0:Lcom/sun/jersey/api/client/RequestWriter;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/sun/jersey/api/client/RequestWriter$RequestEntityWriterImpl;->cr:Lcom/sun/jersey/api/client/ClientRequest;

    .line 7
    .line 8
    invoke-virtual {p2}, Lcom/sun/jersey/api/client/ClientRequest;->getEntity()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-eqz v0, :cond_3

    .line 13
    .line 14
    instance-of v1, v0, Ljavax/ws/rs/core/GenericEntity;

    .line 15
    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    check-cast v0, Ljavax/ws/rs/core/GenericEntity;

    .line 19
    .line 20
    invoke-virtual {v0}, Ljavax/ws/rs/core/GenericEntity;->getEntity()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    iput-object v1, p0, Lcom/sun/jersey/api/client/RequestWriter$RequestEntityWriterImpl;->entity:Ljava/lang/Object;

    .line 25
    .line 26
    invoke-virtual {v0}, Ljavax/ws/rs/core/GenericEntity;->getType()Ljava/lang/reflect/Type;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    iput-object v0, p0, Lcom/sun/jersey/api/client/RequestWriter$RequestEntityWriterImpl;->entityType:Ljava/lang/reflect/Type;

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    iput-object v0, p0, Lcom/sun/jersey/api/client/RequestWriter$RequestEntityWriterImpl;->entity:Ljava/lang/Object;

    .line 34
    .line 35
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    iput-object v0, p0, Lcom/sun/jersey/api/client/RequestWriter$RequestEntityWriterImpl;->entityType:Ljava/lang/reflect/Type;

    .line 40
    .line 41
    :goto_0
    iget-object v0, p0, Lcom/sun/jersey/api/client/RequestWriter$RequestEntityWriterImpl;->entity:Ljava/lang/Object;

    .line 42
    .line 43
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    invoke-virtual {p2}, Lcom/sun/jersey/api/client/ClientRequest;->getHeaders()Ljavax/ws/rs/core/MultivaluedMap;

    .line 48
    .line 49
    .line 50
    move-result-object p2

    .line 51
    iget-object v0, p0, Lcom/sun/jersey/api/client/RequestWriter$RequestEntityWriterImpl;->entityType:Ljava/lang/reflect/Type;

    .line 52
    .line 53
    invoke-static {p1, v3, v0, p2}, Lcom/sun/jersey/api/client/RequestWriter;->access$000(Lcom/sun/jersey/api/client/RequestWriter;Ljava/lang/Class;Ljava/lang/reflect/Type;Ljavax/ws/rs/core/MultivaluedMap;)Ljavax/ws/rs/core/MediaType;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    iput-object v0, p0, Lcom/sun/jersey/api/client/RequestWriter$RequestEntityWriterImpl;->mediaType:Ljavax/ws/rs/core/MediaType;

    .line 58
    .line 59
    invoke-static {p1}, Lcom/sun/jersey/api/client/RequestWriter;->access$100(Lcom/sun/jersey/api/client/RequestWriter;)Lcom/sun/jersey/spi/MessageBodyWorkers;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    iget-object v1, p0, Lcom/sun/jersey/api/client/RequestWriter$RequestEntityWriterImpl;->entityType:Ljava/lang/reflect/Type;

    .line 64
    .line 65
    sget-object v5, Lcom/sun/jersey/api/client/RequestWriter;->EMPTY_ANNOTATIONS:[Ljava/lang/annotation/Annotation;

    .line 66
    .line 67
    iget-object v2, p0, Lcom/sun/jersey/api/client/RequestWriter$RequestEntityWriterImpl;->mediaType:Ljavax/ws/rs/core/MediaType;

    .line 68
    .line 69
    invoke-interface {v0, v3, v1, v5, v2}, Lcom/sun/jersey/spi/MessageBodyWorkers;->getMessageBodyWriter(Ljava/lang/Class;Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Ljavax/ws/rs/core/MediaType;)Ljavax/ws/rs/ext/MessageBodyWriter;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    iput-object v1, p0, Lcom/sun/jersey/api/client/RequestWriter$RequestEntityWriterImpl;->bw:Ljavax/ws/rs/ext/MessageBodyWriter;

    .line 74
    .line 75
    if-eqz v1, :cond_2

    .line 76
    .line 77
    const-string p1, "Content-Encoding"

    .line 78
    .line 79
    invoke-interface {p2, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    move-result p1

    .line 83
    if-eqz p1, :cond_1

    .line 84
    .line 85
    const-wide/16 p1, -0x1

    .line 86
    .line 87
    goto :goto_1

    .line 88
    :cond_1
    iget-object v2, p0, Lcom/sun/jersey/api/client/RequestWriter$RequestEntityWriterImpl;->entity:Ljava/lang/Object;

    .line 89
    .line 90
    iget-object v4, p0, Lcom/sun/jersey/api/client/RequestWriter$RequestEntityWriterImpl;->entityType:Ljava/lang/reflect/Type;

    .line 91
    .line 92
    iget-object v6, p0, Lcom/sun/jersey/api/client/RequestWriter$RequestEntityWriterImpl;->mediaType:Ljavax/ws/rs/core/MediaType;

    .line 93
    .line 94
    invoke-interface/range {v1 .. v6}, Ljavax/ws/rs/ext/MessageBodyWriter;->getSize(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Ljavax/ws/rs/core/MediaType;)J

    .line 95
    .line 96
    .line 97
    move-result-wide p1

    .line 98
    :goto_1
    iput-wide p1, p0, Lcom/sun/jersey/api/client/RequestWriter$RequestEntityWriterImpl;->size:J

    .line 99
    .line 100
    return-void

    .line 101
    :cond_2
    new-instance p2, Ljava/lang/StringBuilder;

    .line 102
    .line 103
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 104
    .line 105
    .line 106
    const-string v0, "A message body writer for Java class "

    .line 107
    .line 108
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    iget-object v0, p0, Lcom/sun/jersey/api/client/RequestWriter$RequestEntityWriterImpl;->entity:Ljava/lang/Object;

    .line 112
    .line 113
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 122
    .line 123
    .line 124
    const-string v0, ", and Java type "

    .line 125
    .line 126
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 127
    .line 128
    .line 129
    iget-object v0, p0, Lcom/sun/jersey/api/client/RequestWriter$RequestEntityWriterImpl;->entityType:Ljava/lang/reflect/Type;

    .line 130
    .line 131
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 132
    .line 133
    .line 134
    const-string v0, ", and MIME media type "

    .line 135
    .line 136
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 137
    .line 138
    .line 139
    iget-object v0, p0, Lcom/sun/jersey/api/client/RequestWriter$RequestEntityWriterImpl;->mediaType:Ljavax/ws/rs/core/MediaType;

    .line 140
    .line 141
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 142
    .line 143
    .line 144
    const-string v0, " was not found"

    .line 145
    .line 146
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 147
    .line 148
    .line 149
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object p2

    .line 153
    invoke-static {}, Lcom/sun/jersey/api/client/RequestWriter;->access$200()Ljava/util/logging/Logger;

    .line 154
    .line 155
    .line 156
    move-result-object v0

    .line 157
    invoke-virtual {v0, p2}, Ljava/util/logging/Logger;->severe(Ljava/lang/String;)V

    .line 158
    .line 159
    .line 160
    invoke-static {p1}, Lcom/sun/jersey/api/client/RequestWriter;->access$100(Lcom/sun/jersey/api/client/RequestWriter;)Lcom/sun/jersey/spi/MessageBodyWorkers;

    .line 161
    .line 162
    .line 163
    move-result-object v0

    .line 164
    iget-object v1, p0, Lcom/sun/jersey/api/client/RequestWriter$RequestEntityWriterImpl;->mediaType:Ljavax/ws/rs/core/MediaType;

    .line 165
    .line 166
    invoke-interface {v0, v1}, Lcom/sun/jersey/spi/MessageBodyWorkers;->getWriters(Ljavax/ws/rs/core/MediaType;)Ljava/util/Map;

    .line 167
    .line 168
    .line 169
    move-result-object v0

    .line 170
    invoke-static {}, Lcom/sun/jersey/api/client/RequestWriter;->access$200()Ljava/util/logging/Logger;

    .line 171
    .line 172
    .line 173
    move-result-object v1

    .line 174
    new-instance v2, Ljava/lang/StringBuilder;

    .line 175
    .line 176
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 177
    .line 178
    .line 179
    const-string v3, "The registered message body writers compatible with the MIME media type are:\n"

    .line 180
    .line 181
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 182
    .line 183
    .line 184
    invoke-static {p1}, Lcom/sun/jersey/api/client/RequestWriter;->access$100(Lcom/sun/jersey/api/client/RequestWriter;)Lcom/sun/jersey/spi/MessageBodyWorkers;

    .line 185
    .line 186
    .line 187
    move-result-object p1

    .line 188
    invoke-interface {p1, v0}, Lcom/sun/jersey/spi/MessageBodyWorkers;->writersToString(Ljava/util/Map;)Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object p1

    .line 192
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 193
    .line 194
    .line 195
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object p1

    .line 199
    invoke-virtual {v1, p1}, Ljava/util/logging/Logger;->severe(Ljava/lang/String;)V

    .line 200
    .line 201
    .line 202
    new-instance p1, Lcom/sun/jersey/api/client/ClientHandlerException;

    .line 203
    .line 204
    invoke-direct {p1, p2}, Lcom/sun/jersey/api/client/ClientHandlerException;-><init>(Ljava/lang/String;)V

    .line 205
    .line 206
    .line 207
    throw p1

    .line 208
    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 209
    .line 210
    const-string p2, "The entity of the client request is null"

    .line 211
    .line 212
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 213
    .line 214
    .line 215
    throw p1
.end method


# virtual methods
.method public getMediaType()Ljavax/ws/rs/core/MediaType;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/api/client/RequestWriter$RequestEntityWriterImpl;->mediaType:Ljavax/ws/rs/core/MediaType;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSize()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/sun/jersey/api/client/RequestWriter$RequestEntityWriterImpl;->size:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public writeRequestEntity(Ljava/io/OutputStream;)V
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/api/client/RequestWriter$RequestEntityWriterImpl;->cr:Lcom/sun/jersey/api/client/ClientRequest;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/sun/jersey/api/client/ClientRequest;->getAdapter()Lcom/sun/jersey/api/client/ClientRequestAdapter;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/sun/jersey/api/client/RequestWriter$RequestEntityWriterImpl;->cr:Lcom/sun/jersey/api/client/ClientRequest;

    .line 8
    .line 9
    invoke-interface {v0, v1, p1}, Lcom/sun/jersey/api/client/ClientRequestAdapter;->adapt(Lcom/sun/jersey/api/client/ClientRequest;Ljava/io/OutputStream;)Ljava/io/OutputStream;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    :try_start_0
    iget-object v2, p0, Lcom/sun/jersey/api/client/RequestWriter$RequestEntityWriterImpl;->bw:Ljavax/ws/rs/ext/MessageBodyWriter;

    .line 14
    .line 15
    iget-object v3, p0, Lcom/sun/jersey/api/client/RequestWriter$RequestEntityWriterImpl;->entity:Ljava/lang/Object;

    .line 16
    .line 17
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    move-result-object v4

    .line 21
    iget-object v5, p0, Lcom/sun/jersey/api/client/RequestWriter$RequestEntityWriterImpl;->entityType:Ljava/lang/reflect/Type;

    .line 22
    .line 23
    sget-object v6, Lcom/sun/jersey/api/client/RequestWriter;->EMPTY_ANNOTATIONS:[Ljava/lang/annotation/Annotation;

    .line 24
    .line 25
    iget-object v7, p0, Lcom/sun/jersey/api/client/RequestWriter$RequestEntityWriterImpl;->mediaType:Ljavax/ws/rs/core/MediaType;

    .line 26
    .line 27
    iget-object v0, p0, Lcom/sun/jersey/api/client/RequestWriter$RequestEntityWriterImpl;->cr:Lcom/sun/jersey/api/client/ClientRequest;

    .line 28
    .line 29
    invoke-virtual {v0}, Lcom/sun/jersey/api/client/ClientRequest;->getMetadata()Ljavax/ws/rs/core/MultivaluedMap;

    .line 30
    .line 31
    .line 32
    move-result-object v8

    .line 33
    move-object v9, p1

    .line 34
    invoke-interface/range {v2 .. v9}, Ljavax/ws/rs/ext/MessageBodyWriter;->writeTo(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Ljavax/ws/rs/core/MediaType;Ljavax/ws/rs/core/MultivaluedMap;Ljava/io/OutputStream;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1}, Ljava/io/OutputStream;->flush()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 38
    .line 39
    .line 40
    invoke-virtual {p1}, Ljava/io/OutputStream;->close()V

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :catchall_0
    move-exception v0

    .line 45
    invoke-virtual {p1}, Ljava/io/OutputStream;->close()V

    .line 46
    .line 47
    .line 48
    throw v0
.end method
