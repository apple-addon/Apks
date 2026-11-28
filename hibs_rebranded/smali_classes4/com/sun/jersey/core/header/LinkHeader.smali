.class public Lcom/sun/jersey/core/header/LinkHeader;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/sun/jersey/core/header/LinkHeader$LinkHeaderBuilder;
    }
.end annotation


# instance fields
.field private parameters:Ljavax/ws/rs/core/MultivaluedMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljavax/ws/rs/core/MultivaluedMap<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private rels:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private type:Ljavax/ws/rs/core/MediaType;

.field private uri:Ljava/net/URI;


# direct methods
.method public constructor <init>(Lcom/sun/jersey/core/header/LinkHeader$LinkHeaderBuilder;)V
    .locals 2

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    iget-object v0, p1, Lcom/sun/jersey/core/header/LinkHeader$LinkHeaderBuilder;->uri:Ljava/net/URI;

    iput-object v0, p0, Lcom/sun/jersey/core/header/LinkHeader;->uri:Ljava/net/URI;

    .line 8
    iget-object v0, p1, Lcom/sun/jersey/core/header/LinkHeader$LinkHeaderBuilder;->rels:Ljava/util/Set;

    if-eqz v0, :cond_1

    .line 9
    invoke-interface {v0}, Ljava/util/Set;->size()I

    move-result v0

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    .line 10
    iget-object v0, p1, Lcom/sun/jersey/core/header/LinkHeader$LinkHeaderBuilder;->rels:Ljava/util/Set;

    iput-object v0, p0, Lcom/sun/jersey/core/header/LinkHeader;->rels:Ljava/util/Set;

    goto :goto_0

    .line 11
    :cond_0
    new-instance v0, Ljava/util/HashSet;

    iget-object v1, p1, Lcom/sun/jersey/core/header/LinkHeader$LinkHeaderBuilder;->rels:Ljava/util/Set;

    invoke-direct {v0, v1}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    invoke-static {v0}, Ljava/util/Collections;->unmodifiableSet(Ljava/util/Set;)Ljava/util/Set;

    move-result-object v0

    iput-object v0, p0, Lcom/sun/jersey/core/header/LinkHeader;->rels:Ljava/util/Set;

    .line 12
    :cond_1
    :goto_0
    iget-object v0, p1, Lcom/sun/jersey/core/header/LinkHeader$LinkHeaderBuilder;->type:Ljavax/ws/rs/core/MediaType;

    iput-object v0, p0, Lcom/sun/jersey/core/header/LinkHeader;->type:Ljavax/ws/rs/core/MediaType;

    .line 13
    iget-object v0, p1, Lcom/sun/jersey/core/header/LinkHeader$LinkHeaderBuilder;->parameters:Ljavax/ws/rs/core/MultivaluedMap;

    if-eqz v0, :cond_2

    .line 14
    new-instance v0, Lcom/sun/jersey/core/util/MultivaluedMapImpl;

    iget-object p1, p1, Lcom/sun/jersey/core/header/LinkHeader$LinkHeaderBuilder;->parameters:Ljavax/ws/rs/core/MultivaluedMap;

    invoke-direct {v0, p1}, Lcom/sun/jersey/core/util/MultivaluedMapImpl;-><init>(Ljavax/ws/rs/core/MultivaluedMap;)V

    iput-object v0, p0, Lcom/sun/jersey/core/header/LinkHeader;->parameters:Ljavax/ws/rs/core/MultivaluedMap;

    :cond_2
    return-void
.end method

.method public constructor <init>(Lcom/sun/jersey/core/header/reader/HttpHeaderReader;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/text/ParseException;,
            Ljava/lang/IllegalArgumentException;
        }
    .end annotation

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/16 v0, 0x3c

    const/16 v1, 0x3e

    .line 3
    invoke-virtual {p1, v0, v1}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->nextSeparatedString(CC)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/net/URI;->create(Ljava/lang/String;)Ljava/net/URI;

    move-result-object v0

    iput-object v0, p0, Lcom/sun/jersey/core/header/LinkHeader;->uri:Ljava/net/URI;

    .line 4
    invoke-virtual {p1}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 5
    invoke-direct {p0, p1}, Lcom/sun/jersey/core/header/LinkHeader;->parseParameters(Lcom/sun/jersey/core/header/reader/HttpHeaderReader;)V

    :cond_0
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/text/ParseException;,
            Ljava/lang/IllegalArgumentException;
        }
    .end annotation

    .line 1
    invoke-static {p1}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->newInstance(Ljava/lang/String;)Lcom/sun/jersey/core/header/reader/HttpHeaderReader;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/sun/jersey/core/header/LinkHeader;-><init>(Lcom/sun/jersey/core/header/reader/HttpHeaderReader;)V

    return-void
.end method

.method private add(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/sun/jersey/core/header/LinkHeader;->checkNull()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/sun/jersey/core/header/LinkHeader;->parameters:Ljavax/ws/rs/core/MultivaluedMap;

    .line 5
    .line 6
    invoke-interface {v0, p1, p2}, Ljavax/ws/rs/core/MultivaluedMap;->add(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private checkNull()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/header/LinkHeader;->parameters:Ljavax/ws/rs/core/MultivaluedMap;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/sun/jersey/core/util/MultivaluedMapImpl;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/sun/jersey/core/util/MultivaluedMapImpl;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/sun/jersey/core/header/LinkHeader;->parameters:Ljavax/ws/rs/core/MultivaluedMap;

    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method private containsKey(Ljava/lang/String;)Z
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/sun/jersey/core/header/LinkHeader;->checkNull()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/sun/jersey/core/header/LinkHeader;->parameters:Ljavax/ws/rs/core/MultivaluedMap;

    .line 5
    .line 6
    invoke-interface {v0, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    return p1
.end method

.method private parseParameters(Lcom/sun/jersey/core/header/reader/HttpHeaderReader;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/text/ParseException;
        }
    .end annotation

    .line 1
    :cond_0
    :goto_0
    invoke-virtual {p1}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->hasNext()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_a

    .line 6
    .line 7
    const/16 v0, 0x3b

    .line 8
    .line 9
    invoke-virtual {p1, v0}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->nextSeparator(C)V

    .line 10
    .line 11
    .line 12
    :goto_1
    const/4 v1, 0x1

    .line 13
    invoke-virtual {p1, v0, v1}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->hasNextSeparator(CZ)Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_1

    .line 18
    .line 19
    invoke-virtual {p1}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->next()Lcom/sun/jersey/core/header/reader/HttpHeaderReader$Event;

    .line 20
    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_1
    invoke-virtual {p1}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->hasNext()Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-nez v0, :cond_2

    .line 28
    .line 29
    goto/16 :goto_2

    .line 30
    .line 31
    :cond_2
    invoke-virtual {p1}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->nextToken()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {v0}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    const/16 v1, 0x3d

    .line 40
    .line 41
    invoke-virtual {p1, v1}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->nextSeparator(C)V

    .line 42
    .line 43
    .line 44
    const-string v1, "rel"

    .line 45
    .line 46
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    if-eqz v1, :cond_4

    .line 51
    .line 52
    invoke-virtual {p1}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->nextTokenOrQuotedString()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-virtual {p1}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->getEvent()Lcom/sun/jersey/core/header/reader/HttpHeaderReader$Event;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    sget-object v2, Lcom/sun/jersey/core/header/reader/HttpHeaderReader$Event;->Token:Lcom/sun/jersey/core/header/reader/HttpHeaderReader$Event;

    .line 61
    .line 62
    if-ne v1, v2, :cond_3

    .line 63
    .line 64
    invoke-static {v0}, Ljava/util/Collections;->singleton(Ljava/lang/Object;)Ljava/util/Set;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    iput-object v0, p0, Lcom/sun/jersey/core/header/LinkHeader;->rels:Ljava/util/Set;

    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_3
    const-string v1, " "

    .line 72
    .line 73
    invoke-virtual {v0, v1}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    new-instance v1, Ljava/util/HashSet;

    .line 78
    .line 79
    invoke-static {v0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    invoke-direct {v1, v0}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    .line 84
    .line 85
    .line 86
    invoke-static {v1}, Ljava/util/Collections;->unmodifiableSet(Ljava/util/Set;)Ljava/util/Set;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    iput-object v0, p0, Lcom/sun/jersey/core/header/LinkHeader;->rels:Ljava/util/Set;

    .line 91
    .line 92
    goto :goto_0

    .line 93
    :cond_4
    const-string v1, "hreflang"

    .line 94
    .line 95
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    move-result v1

    .line 99
    if-eqz v1, :cond_5

    .line 100
    .line 101
    invoke-virtual {p1}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->nextTokenOrQuotedString()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    invoke-direct {p0, v0, v1}, Lcom/sun/jersey/core/header/LinkHeader;->add(Ljava/lang/String;Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    goto :goto_0

    .line 109
    :cond_5
    const-string v1, "media"

    .line 110
    .line 111
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 112
    .line 113
    .line 114
    move-result v2

    .line 115
    if-eqz v2, :cond_6

    .line 116
    .line 117
    invoke-direct {p0, v1}, Lcom/sun/jersey/core/header/LinkHeader;->containsKey(Ljava/lang/String;)Z

    .line 118
    .line 119
    .line 120
    move-result v1

    .line 121
    if-nez v1, :cond_0

    .line 122
    .line 123
    invoke-virtual {p1}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->nextTokenOrQuotedString()Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v1

    .line 127
    invoke-direct {p0, v0, v1}, Lcom/sun/jersey/core/header/LinkHeader;->add(Ljava/lang/String;Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    goto/16 :goto_0

    .line 131
    .line 132
    :cond_6
    const-string v1, "title"

    .line 133
    .line 134
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 135
    .line 136
    .line 137
    move-result v2

    .line 138
    if-eqz v2, :cond_7

    .line 139
    .line 140
    invoke-direct {p0, v1}, Lcom/sun/jersey/core/header/LinkHeader;->containsKey(Ljava/lang/String;)Z

    .line 141
    .line 142
    .line 143
    move-result v1

    .line 144
    if-nez v1, :cond_0

    .line 145
    .line 146
    invoke-virtual {p1}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->nextQuotedString()Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v1

    .line 150
    invoke-direct {p0, v0, v1}, Lcom/sun/jersey/core/header/LinkHeader;->add(Ljava/lang/String;Ljava/lang/String;)V

    .line 151
    .line 152
    .line 153
    goto/16 :goto_0

    .line 154
    .line 155
    :cond_7
    const-string v1, "title*"

    .line 156
    .line 157
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 158
    .line 159
    .line 160
    move-result v1

    .line 161
    if-eqz v1, :cond_8

    .line 162
    .line 163
    invoke-virtual {p1}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->nextQuotedString()Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v1

    .line 167
    invoke-direct {p0, v0, v1}, Lcom/sun/jersey/core/header/LinkHeader;->add(Ljava/lang/String;Ljava/lang/String;)V

    .line 168
    .line 169
    .line 170
    goto/16 :goto_0

    .line 171
    .line 172
    :cond_8
    const-string v1, "type"

    .line 173
    .line 174
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 175
    .line 176
    .line 177
    move-result v1

    .line 178
    if-eqz v1, :cond_9

    .line 179
    .line 180
    invoke-virtual {p1}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->nextToken()Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    move-result-object v0

    .line 184
    const/16 v1, 0x2f

    .line 185
    .line 186
    invoke-virtual {p1, v1}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->nextSeparator(C)V

    .line 187
    .line 188
    .line 189
    invoke-virtual {p1}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->nextToken()Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object v1

    .line 193
    new-instance v2, Ljavax/ws/rs/core/MediaType;

    .line 194
    .line 195
    invoke-direct {v2, v0, v1}, Ljavax/ws/rs/core/MediaType;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 196
    .line 197
    .line 198
    iput-object v2, p0, Lcom/sun/jersey/core/header/LinkHeader;->type:Ljavax/ws/rs/core/MediaType;

    .line 199
    .line 200
    goto/16 :goto_0

    .line 201
    .line 202
    :cond_9
    invoke-virtual {p1}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->nextTokenOrQuotedString()Ljava/lang/String;

    .line 203
    .line 204
    .line 205
    move-result-object v1

    .line 206
    invoke-direct {p0, v0, v1}, Lcom/sun/jersey/core/header/LinkHeader;->add(Ljava/lang/String;Ljava/lang/String;)V

    .line 207
    .line 208
    .line 209
    goto/16 :goto_0

    .line 210
    .line 211
    :cond_a
    :goto_2
    return-void
.end method

.method public static uri(Ljava/net/URI;)Lcom/sun/jersey/core/header/LinkHeader$LinkHeaderBuilder;
    .locals 1

    .line 1
    new-instance v0, Lcom/sun/jersey/core/header/LinkHeader$LinkHeaderBuilder;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/sun/jersey/core/header/LinkHeader$LinkHeaderBuilder;-><init>(Ljava/net/URI;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/sun/jersey/core/header/LinkHeader;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalArgumentException;
        }
    .end annotation

    .line 1
    :try_start_0
    new-instance v0, Lcom/sun/jersey/core/header/LinkHeader;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->newInstance(Ljava/lang/String;)Lcom/sun/jersey/core/header/reader/HttpHeaderReader;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-direct {v0, p0}, Lcom/sun/jersey/core/header/LinkHeader;-><init>(Lcom/sun/jersey/core/header/reader/HttpHeaderReader;)V
    :try_end_0
    .catch Ljava/text/ParseException; {:try_start_0 .. :try_end_0} :catch_0

    .line 8
    .line 9
    .line 10
    return-object v0

    .line 11
    :catch_0
    move-exception p0

    .line 12
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 13
    .line 14
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/Throwable;)V

    .line 15
    .line 16
    .line 17
    throw v0
.end method


# virtual methods
.method public getOp()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/header/LinkHeader;->parameters:Ljavax/ws/rs/core/MultivaluedMap;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const-string v1, "op"

    .line 6
    .line 7
    invoke-interface {v0, v1}, Ljavax/ws/rs/core/MultivaluedMap;->getFirst(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Ljava/lang/String;

    .line 12
    .line 13
    return-object v0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    return-object v0
.end method

.method public getParams()Ljavax/ws/rs/core/MultivaluedMap;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljavax/ws/rs/core/MultivaluedMap<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/sun/jersey/core/header/LinkHeader;->checkNull()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/sun/jersey/core/header/LinkHeader;->parameters:Ljavax/ws/rs/core/MultivaluedMap;

    .line 5
    .line 6
    return-object v0
.end method

.method public getRel()Ljava/util/Set;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/header/LinkHeader;->rels:Ljava/util/Set;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Ljava/util/Collections;->emptySet()Ljava/util/Set;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/sun/jersey/core/header/LinkHeader;->rels:Ljava/util/Set;

    .line 10
    .line 11
    :cond_0
    iget-object v0, p0, Lcom/sun/jersey/core/header/LinkHeader;->rels:Ljava/util/Set;

    .line 12
    .line 13
    return-object v0
.end method

.method public getType()Ljavax/ws/rs/core/MediaType;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/header/LinkHeader;->type:Ljavax/ws/rs/core/MediaType;

    .line 2
    .line 3
    return-object v0
.end method

.method public getUri()Ljava/net/URI;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/header/LinkHeader;->uri:Ljava/net/URI;

    .line 2
    .line 3
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 9

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const/16 v1, 0x3c

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lcom/sun/jersey/core/header/LinkHeader;->uri:Ljava/net/URI;

    .line 12
    .line 13
    invoke-virtual {v1}, Ljava/net/URI;->toASCIIString()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    const/16 v1, 0x3e

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    iget-object v1, p0, Lcom/sun/jersey/core/header/LinkHeader;->rels:Ljava/util/Set;

    .line 26
    .line 27
    const/4 v2, 0x0

    .line 28
    const/16 v3, 0x3b

    .line 29
    .line 30
    if-eqz v1, :cond_3

    .line 31
    .line 32
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    const-string v1, "rel="

    .line 36
    .line 37
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    iget-object v1, p0, Lcom/sun/jersey/core/header/LinkHeader;->rels:Ljava/util/Set;

    .line 41
    .line 42
    invoke-interface {v1}, Ljava/util/Set;->size()I

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    const/4 v4, 0x1

    .line 47
    if-ne v1, v4, :cond_0

    .line 48
    .line 49
    iget-object v1, p0, Lcom/sun/jersey/core/header/LinkHeader;->rels:Ljava/util/Set;

    .line 50
    .line 51
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    check-cast v1, Ljava/lang/String;

    .line 60
    .line 61
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_0
    const/16 v1, 0x22

    .line 66
    .line 67
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    iget-object v5, p0, Lcom/sun/jersey/core/header/LinkHeader;->rels:Ljava/util/Set;

    .line 71
    .line 72
    invoke-interface {v5}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 73
    .line 74
    .line 75
    move-result-object v5

    .line 76
    :goto_0
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 77
    .line 78
    .line 79
    move-result v6

    .line 80
    if-eqz v6, :cond_2

    .line 81
    .line 82
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v6

    .line 86
    check-cast v6, Ljava/lang/String;

    .line 87
    .line 88
    if-nez v4, :cond_1

    .line 89
    .line 90
    const/16 v4, 0x20

    .line 91
    .line 92
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    :cond_1
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    const/4 v4, 0x0

    .line 99
    goto :goto_0

    .line 100
    :cond_2
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    :cond_3
    :goto_1
    iget-object v1, p0, Lcom/sun/jersey/core/header/LinkHeader;->type:Ljavax/ws/rs/core/MediaType;

    .line 104
    .line 105
    if-eqz v1, :cond_4

    .line 106
    .line 107
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    const-string v1, "type="

    .line 111
    .line 112
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 113
    .line 114
    .line 115
    iget-object v1, p0, Lcom/sun/jersey/core/header/LinkHeader;->type:Ljavax/ws/rs/core/MediaType;

    .line 116
    .line 117
    invoke-virtual {v1}, Ljavax/ws/rs/core/MediaType;->getType()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v1

    .line 121
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 122
    .line 123
    .line 124
    const/16 v1, 0x2f

    .line 125
    .line 126
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 127
    .line 128
    .line 129
    iget-object v1, p0, Lcom/sun/jersey/core/header/LinkHeader;->type:Ljavax/ws/rs/core/MediaType;

    .line 130
    .line 131
    invoke-virtual {v1}, Ljavax/ws/rs/core/MediaType;->getSubtype()Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v1

    .line 135
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 136
    .line 137
    .line 138
    :cond_4
    iget-object v1, p0, Lcom/sun/jersey/core/header/LinkHeader;->parameters:Ljavax/ws/rs/core/MultivaluedMap;

    .line 139
    .line 140
    if-eqz v1, :cond_9

    .line 141
    .line 142
    invoke-interface {v1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 143
    .line 144
    .line 145
    move-result-object v1

    .line 146
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 147
    .line 148
    .line 149
    move-result-object v1

    .line 150
    :cond_5
    :goto_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 151
    .line 152
    .line 153
    move-result v3

    .line 154
    if-eqz v3, :cond_9

    .line 155
    .line 156
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 157
    .line 158
    .line 159
    move-result-object v3

    .line 160
    check-cast v3, Ljava/util/Map$Entry;

    .line 161
    .line 162
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    move-result-object v4

    .line 166
    check-cast v4, Ljava/lang/String;

    .line 167
    .line 168
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    move-result-object v5

    .line 172
    check-cast v5, Ljava/util/List;

    .line 173
    .line 174
    const-string v6, "anchor"

    .line 175
    .line 176
    invoke-virtual {v4, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 177
    .line 178
    .line 179
    move-result v6

    .line 180
    const-string v7, "="

    .line 181
    .line 182
    const-string v8, ";"

    .line 183
    .line 184
    if-nez v6, :cond_8

    .line 185
    .line 186
    const-string v6, "title"

    .line 187
    .line 188
    invoke-virtual {v4, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 189
    .line 190
    .line 191
    move-result v6

    .line 192
    if-eqz v6, :cond_6

    .line 193
    .line 194
    goto :goto_5

    .line 195
    :cond_6
    const-string v5, "hreflang"

    .line 196
    .line 197
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 198
    .line 199
    .line 200
    move-result v4

    .line 201
    if-eqz v4, :cond_7

    .line 202
    .line 203
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 204
    .line 205
    .line 206
    move-result-object v4

    .line 207
    check-cast v4, Ljava/util/List;

    .line 208
    .line 209
    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 210
    .line 211
    .line 212
    move-result-object v4

    .line 213
    :goto_3
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 214
    .line 215
    .line 216
    move-result v5

    .line 217
    if-eqz v5, :cond_5

    .line 218
    .line 219
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 220
    .line 221
    .line 222
    move-result-object v5

    .line 223
    check-cast v5, Ljava/lang/String;

    .line 224
    .line 225
    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 226
    .line 227
    .line 228
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 229
    .line 230
    .line 231
    move-result-object v6

    .line 232
    check-cast v6, Ljava/lang/String;

    .line 233
    .line 234
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 235
    .line 236
    .line 237
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 238
    .line 239
    .line 240
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 241
    .line 242
    .line 243
    goto :goto_3

    .line 244
    :cond_7
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 245
    .line 246
    .line 247
    move-result-object v4

    .line 248
    check-cast v4, Ljava/util/List;

    .line 249
    .line 250
    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 251
    .line 252
    .line 253
    move-result-object v4

    .line 254
    :goto_4
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 255
    .line 256
    .line 257
    move-result v5

    .line 258
    if-eqz v5, :cond_5

    .line 259
    .line 260
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 261
    .line 262
    .line 263
    move-result-object v5

    .line 264
    check-cast v5, Ljava/lang/String;

    .line 265
    .line 266
    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 267
    .line 268
    .line 269
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 270
    .line 271
    .line 272
    move-result-object v6

    .line 273
    check-cast v6, Ljava/lang/String;

    .line 274
    .line 275
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 276
    .line 277
    .line 278
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 279
    .line 280
    .line 281
    invoke-static {v0, v5}, Lcom/sun/jersey/core/impl/provider/header/WriterUtil;->appendQuoted(Ljava/lang/StringBuilder;Ljava/lang/String;)V

    .line 282
    .line 283
    .line 284
    goto :goto_4

    .line 285
    :cond_8
    :goto_5
    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 286
    .line 287
    .line 288
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 289
    .line 290
    .line 291
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 292
    .line 293
    .line 294
    invoke-interface {v5, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 295
    .line 296
    .line 297
    move-result-object v3

    .line 298
    check-cast v3, Ljava/lang/String;

    .line 299
    .line 300
    invoke-static {v0, v3}, Lcom/sun/jersey/core/impl/provider/header/WriterUtil;->appendQuoted(Ljava/lang/StringBuilder;Ljava/lang/String;)V

    .line 301
    .line 302
    .line 303
    goto/16 :goto_2

    .line 304
    .line 305
    :cond_9
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 306
    .line 307
    .line 308
    move-result-object v0

    .line 309
    return-object v0
.end method
