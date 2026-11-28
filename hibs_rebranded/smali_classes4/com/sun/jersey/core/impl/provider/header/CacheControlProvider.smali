.class public final Lcom/sun/jersey/core/impl/provider/header/CacheControlProvider;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/sun/jersey/spi/HeaderDelegateProvider;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/sun/jersey/spi/HeaderDelegateProvider<",
        "Ljavax/ws/rs/core/CacheControl;",
        ">;"
    }
.end annotation


# static fields
.field private static final COMMA_SEPARATED_LIST:Ljava/util/regex/Pattern;

.field private static final WHITESPACE:Ljava/util/regex/Pattern;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "\\s"

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/sun/jersey/core/impl/provider/header/CacheControlProvider;->WHITESPACE:Ljava/util/regex/Pattern;

    .line 8
    .line 9
    const-string v0, "[\\s]*,[\\s]*"

    .line 10
    .line 11
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Lcom/sun/jersey/core/impl/provider/header/CacheControlProvider;->COMMA_SEPARATED_LIST:Ljava/util/regex/Pattern;

    .line 16
    .line 17
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private appendQuotedWithSeparator(Ljava/lang/StringBuffer;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/sun/jersey/core/impl/provider/header/CacheControlProvider;->appendWithSeparator(Ljava/lang/StringBuffer;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    if-eqz p3, :cond_0

    .line 5
    .line 6
    invoke-virtual {p3}, Ljava/lang/String;->length()I

    .line 7
    .line 8
    .line 9
    move-result p2

    .line 10
    if-lez p2, :cond_0

    .line 11
    .line 12
    const-string p2, "=\""

    .line 13
    .line 14
    invoke-virtual {p1, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1, p3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 18
    .line 19
    .line 20
    const-string p2, "\""

    .line 21
    .line 22
    invoke-virtual {p1, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void
.end method

.method private appendWithSeparator(Ljava/lang/StringBuffer;Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/StringBuffer;->length()I

    move-result v0

    if-lez v0, :cond_0

    .line 2
    const-string v0, ", "

    invoke-virtual {p1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 3
    :cond_0
    invoke-virtual {p1, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    return-void
.end method

.method private appendWithSeparator(Ljava/lang/StringBuffer;Ljava/lang/String;I)V
    .locals 0

    .line 8
    invoke-direct {p0, p1, p2}, Lcom/sun/jersey/core/impl/provider/header/CacheControlProvider;->appendWithSeparator(Ljava/lang/StringBuffer;Ljava/lang/String;)V

    .line 9
    const-string p2, "="

    invoke-virtual {p1, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 10
    invoke-virtual {p1, p3}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    return-void
.end method

.method private appendWithSeparator(Ljava/lang/StringBuffer;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 4
    invoke-direct {p0, p1, p2}, Lcom/sun/jersey/core/impl/provider/header/CacheControlProvider;->appendWithSeparator(Ljava/lang/StringBuffer;Ljava/lang/String;)V

    if-eqz p3, :cond_0

    .line 5
    invoke-virtual {p3}, Ljava/lang/String;->length()I

    move-result p2

    if-lez p2, :cond_0

    .line 6
    const-string p2, "="

    invoke-virtual {p1, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 7
    invoke-virtual {p1, p3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    :cond_0
    return-void
.end method

.method private buildListValue(Ljava/util/List;)Ljava/lang/String;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/lang/String;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuffer;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuffer;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast v1, Ljava/lang/String;

    .line 21
    .line 22
    invoke-direct {p0, v0, v1}, Lcom/sun/jersey/core/impl/provider/header/CacheControlProvider;->appendWithSeparator(Ljava/lang/StringBuffer;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    return-object p1
.end method

.method private quoteIfWhitespace(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    return-object p1

    .line 5
    :cond_0
    sget-object v0, Lcom/sun/jersey/core/impl/provider/header/CacheControlProvider;->WHITESPACE:Ljava/util/regex/Pattern;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Ljava/util/regex/Matcher;->find()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    new-instance v0, Ljava/lang/StringBuilder;

    .line 18
    .line 19
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 20
    .line 21
    .line 22
    const-string v1, "\""

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    :cond_1
    return-object p1
.end method

.method private readDirective(Ljavax/ws/rs/core/CacheControl;Lcom/sun/jersey/core/header/reader/HttpHeaderReader;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/text/ParseException;
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->nextToken()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "private"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const/4 v2, 0x1

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    invoke-virtual {p1, v2}, Ljavax/ws/rs/core/CacheControl;->setPrivate(Z)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1}, Ljavax/ws/rs/core/CacheControl;->getPrivateFields()Ljava/util/List;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-direct {p0, p1, p2, v0}, Lcom/sun/jersey/core/impl/provider/header/CacheControlProvider;->readFieldNames(Ljava/util/List;Lcom/sun/jersey/core/header/reader/HttpHeaderReader;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    goto/16 :goto_0

    .line 25
    .line 26
    :cond_0
    const-string v1, "public"

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    const/4 v3, 0x0

    .line 33
    if-eqz v1, :cond_1

    .line 34
    .line 35
    invoke-virtual {p1}, Ljavax/ws/rs/core/CacheControl;->getCacheExtension()Ljava/util/Map;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-interface {p1, v0, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    goto/16 :goto_0

    .line 43
    .line 44
    :cond_1
    const-string v1, "no-cache"

    .line 45
    .line 46
    invoke-virtual {v0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    if-eqz v1, :cond_2

    .line 51
    .line 52
    invoke-virtual {p1, v2}, Ljavax/ws/rs/core/CacheControl;->setNoCache(Z)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p1}, Ljavax/ws/rs/core/CacheControl;->getNoCacheFields()Ljava/util/List;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    invoke-direct {p0, p1, p2, v0}, Lcom/sun/jersey/core/impl/provider/header/CacheControlProvider;->readFieldNames(Ljava/util/List;Lcom/sun/jersey/core/header/reader/HttpHeaderReader;Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_2
    const-string v1, "no-store"

    .line 64
    .line 65
    invoke-virtual {v0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 66
    .line 67
    .line 68
    move-result v1

    .line 69
    if-eqz v1, :cond_3

    .line 70
    .line 71
    invoke-virtual {p1, v2}, Ljavax/ws/rs/core/CacheControl;->setNoStore(Z)V

    .line 72
    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_3
    const-string v1, "no-transform"

    .line 76
    .line 77
    invoke-virtual {v0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 78
    .line 79
    .line 80
    move-result v1

    .line 81
    if-eqz v1, :cond_4

    .line 82
    .line 83
    invoke-virtual {p1, v2}, Ljavax/ws/rs/core/CacheControl;->setNoTransform(Z)V

    .line 84
    .line 85
    .line 86
    goto :goto_0

    .line 87
    :cond_4
    const-string v1, "must-revalidate"

    .line 88
    .line 89
    invoke-virtual {v0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 90
    .line 91
    .line 92
    move-result v1

    .line 93
    if-eqz v1, :cond_5

    .line 94
    .line 95
    invoke-virtual {p1, v2}, Ljavax/ws/rs/core/CacheControl;->setMustRevalidate(Z)V

    .line 96
    .line 97
    .line 98
    goto :goto_0

    .line 99
    :cond_5
    const-string v1, "proxy-revalidate"

    .line 100
    .line 101
    invoke-virtual {v0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 102
    .line 103
    .line 104
    move-result v1

    .line 105
    if-eqz v1, :cond_6

    .line 106
    .line 107
    invoke-virtual {p1, v2}, Ljavax/ws/rs/core/CacheControl;->setProxyRevalidate(Z)V

    .line 108
    .line 109
    .line 110
    goto :goto_0

    .line 111
    :cond_6
    const-string v1, "max-age"

    .line 112
    .line 113
    invoke-virtual {v0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 114
    .line 115
    .line 116
    move-result v1

    .line 117
    if-eqz v1, :cond_7

    .line 118
    .line 119
    invoke-direct {p0, p2, v0}, Lcom/sun/jersey/core/impl/provider/header/CacheControlProvider;->readIntValue(Lcom/sun/jersey/core/header/reader/HttpHeaderReader;Ljava/lang/String;)I

    .line 120
    .line 121
    .line 122
    move-result p2

    .line 123
    invoke-virtual {p1, p2}, Ljavax/ws/rs/core/CacheControl;->setMaxAge(I)V

    .line 124
    .line 125
    .line 126
    goto :goto_0

    .line 127
    :cond_7
    const-string v1, "s-maxage"

    .line 128
    .line 129
    invoke-virtual {v0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 130
    .line 131
    .line 132
    move-result v1

    .line 133
    if-eqz v1, :cond_8

    .line 134
    .line 135
    invoke-direct {p0, p2, v0}, Lcom/sun/jersey/core/impl/provider/header/CacheControlProvider;->readIntValue(Lcom/sun/jersey/core/header/reader/HttpHeaderReader;Ljava/lang/String;)I

    .line 136
    .line 137
    .line 138
    move-result p2

    .line 139
    invoke-virtual {p1, p2}, Ljavax/ws/rs/core/CacheControl;->setSMaxAge(I)V

    .line 140
    .line 141
    .line 142
    goto :goto_0

    .line 143
    :cond_8
    const/4 v1, 0x0

    .line 144
    const/16 v2, 0x3d

    .line 145
    .line 146
    invoke-virtual {p2, v2, v1}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->hasNextSeparator(CZ)Z

    .line 147
    .line 148
    .line 149
    move-result v1

    .line 150
    if-eqz v1, :cond_9

    .line 151
    .line 152
    invoke-virtual {p2, v2}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->nextSeparator(C)V

    .line 153
    .line 154
    .line 155
    invoke-virtual {p2}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->nextTokenOrQuotedString()Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object v3

    .line 159
    :cond_9
    invoke-virtual {p1}, Ljavax/ws/rs/core/CacheControl;->getCacheExtension()Ljava/util/Map;

    .line 160
    .line 161
    .line 162
    move-result-object p1

    .line 163
    invoke-interface {p1, v0, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 164
    .line 165
    .line 166
    :goto_0
    return-void
.end method

.method private readFieldNames(Ljava/util/List;Lcom/sun/jersey/core/header/reader/HttpHeaderReader;Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Lcom/sun/jersey/core/header/reader/HttpHeaderReader;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/text/ParseException;
        }
    .end annotation

    .line 1
    const/4 p3, 0x0

    .line 2
    const/16 v0, 0x3d

    .line 3
    .line 4
    invoke-virtual {p2, v0, p3}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->hasNextSeparator(CZ)Z

    .line 5
    .line 6
    .line 7
    move-result p3

    .line 8
    if-nez p3, :cond_0

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    invoke-virtual {p2, v0}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->nextSeparator(C)V

    .line 12
    .line 13
    .line 14
    sget-object p3, Lcom/sun/jersey/core/impl/provider/header/CacheControlProvider;->COMMA_SEPARATED_LIST:Ljava/util/regex/Pattern;

    .line 15
    .line 16
    invoke-virtual {p2}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->nextQuotedString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    invoke-virtual {p3, p2}, Ljava/util/regex/Pattern;->split(Ljava/lang/CharSequence;)[Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    invoke-static {p2}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 25
    .line 26
    .line 27
    move-result-object p2

    .line 28
    invoke-interface {p1, p2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method private readIntValue(Lcom/sun/jersey/core/header/reader/HttpHeaderReader;Ljava/lang/String;)I
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/text/ParseException;
        }
    .end annotation

    .line 1
    const/16 v0, 0x3d

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->nextSeparator(C)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->getIndex()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    :try_start_0
    invoke-virtual {p1}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->nextToken()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-static {p1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 15
    .line 16
    .line 17
    move-result p1
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 18
    return p1

    .line 19
    :catch_0
    move-exception p1

    .line 20
    new-instance v1, Ljava/text/ParseException;

    .line 21
    .line 22
    new-instance v2, Ljava/lang/StringBuilder;

    .line 23
    .line 24
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 25
    .line 26
    .line 27
    const-string v3, "Error parsing integer value for "

    .line 28
    .line 29
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    const-string p2, " directive"

    .line 36
    .line 37
    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p2

    .line 44
    invoke-direct {v1, p2, v0}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v1, p1}, Ljava/lang/Throwable;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 48
    .line 49
    .line 50
    throw v1
.end method


# virtual methods
.method public bridge synthetic fromString(Ljava/lang/String;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalArgumentException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/sun/jersey/core/impl/provider/header/CacheControlProvider;->fromString(Ljava/lang/String;)Ljavax/ws/rs/core/CacheControl;

    move-result-object p1

    return-object p1
.end method

.method public fromString(Ljava/lang/String;)Ljavax/ws/rs/core/CacheControl;
    .locals 4

    if-eqz p1, :cond_2

    .line 2
    :try_start_0
    invoke-static {p1}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->newInstance(Ljava/lang/String;)Lcom/sun/jersey/core/header/reader/HttpHeaderReader;

    move-result-object v0

    .line 3
    new-instance v1, Ljavax/ws/rs/core/CacheControl;

    invoke-direct {v1}, Ljavax/ws/rs/core/CacheControl;-><init>()V

    const/4 v2, 0x0

    .line 4
    invoke-virtual {v1, v2}, Ljavax/ws/rs/core/CacheControl;->setNoTransform(Z)V

    .line 5
    :cond_0
    :goto_0
    invoke-virtual {v0}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    .line 6
    invoke-direct {p0, v1, v0}, Lcom/sun/jersey/core/impl/provider/header/CacheControlProvider;->readDirective(Ljavax/ws/rs/core/CacheControl;Lcom/sun/jersey/core/header/reader/HttpHeaderReader;)V

    const/4 v2, 0x1

    const/16 v3, 0x2c

    .line 7
    invoke-virtual {v0, v3, v2}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->hasNextSeparator(CZ)Z

    move-result v2

    if-eqz v2, :cond_0

    .line 8
    invoke-virtual {v0, v3}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->nextSeparator(C)V
    :try_end_0
    .catch Ljava/text/ParseException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    goto :goto_1

    :cond_1
    return-object v1

    .line 9
    :goto_1
    new-instance v1, Ljava/lang/IllegalArgumentException;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Error parsing cache control \'"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "\'"

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v1, p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v1

    .line 10
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "Cache control is null"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public supports(Ljava/lang/Class;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)Z"
        }
    .end annotation

    .line 1
    const-class v0, Ljavax/ws/rs/core/CacheControl;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 p1, 0x0

    .line 8
    :goto_0
    return p1
.end method

.method public bridge synthetic toString(Ljava/lang/Object;)Ljava/lang/String;
    .locals 0

    .line 1
    check-cast p1, Ljavax/ws/rs/core/CacheControl;

    invoke-virtual {p0, p1}, Lcom/sun/jersey/core/impl/provider/header/CacheControlProvider;->toString(Ljavax/ws/rs/core/CacheControl;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public toString(Ljavax/ws/rs/core/CacheControl;)Ljava/lang/String;
    .locals 4

    .line 2
    new-instance v0, Ljava/lang/StringBuffer;

    invoke-direct {v0}, Ljava/lang/StringBuffer;-><init>()V

    .line 3
    invoke-virtual {p1}, Ljavax/ws/rs/core/CacheControl;->isPrivate()Z

    move-result v1

    if-eqz v1, :cond_0

    .line 4
    invoke-virtual {p1}, Ljavax/ws/rs/core/CacheControl;->getPrivateFields()Ljava/util/List;

    move-result-object v1

    invoke-direct {p0, v1}, Lcom/sun/jersey/core/impl/provider/header/CacheControlProvider;->buildListValue(Ljava/util/List;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "private"

    invoke-direct {p0, v0, v2, v1}, Lcom/sun/jersey/core/impl/provider/header/CacheControlProvider;->appendQuotedWithSeparator(Ljava/lang/StringBuffer;Ljava/lang/String;Ljava/lang/String;)V

    .line 5
    :cond_0
    invoke-virtual {p1}, Ljavax/ws/rs/core/CacheControl;->isNoCache()Z

    move-result v1

    if-eqz v1, :cond_1

    .line 6
    invoke-virtual {p1}, Ljavax/ws/rs/core/CacheControl;->getNoCacheFields()Ljava/util/List;

    move-result-object v1

    invoke-direct {p0, v1}, Lcom/sun/jersey/core/impl/provider/header/CacheControlProvider;->buildListValue(Ljava/util/List;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "no-cache"

    invoke-direct {p0, v0, v2, v1}, Lcom/sun/jersey/core/impl/provider/header/CacheControlProvider;->appendQuotedWithSeparator(Ljava/lang/StringBuffer;Ljava/lang/String;Ljava/lang/String;)V

    .line 7
    :cond_1
    invoke-virtual {p1}, Ljavax/ws/rs/core/CacheControl;->isNoStore()Z

    move-result v1

    if-eqz v1, :cond_2

    .line 8
    const-string v1, "no-store"

    invoke-direct {p0, v0, v1}, Lcom/sun/jersey/core/impl/provider/header/CacheControlProvider;->appendWithSeparator(Ljava/lang/StringBuffer;Ljava/lang/String;)V

    .line 9
    :cond_2
    invoke-virtual {p1}, Ljavax/ws/rs/core/CacheControl;->isNoTransform()Z

    move-result v1

    if-eqz v1, :cond_3

    .line 10
    const-string v1, "no-transform"

    invoke-direct {p0, v0, v1}, Lcom/sun/jersey/core/impl/provider/header/CacheControlProvider;->appendWithSeparator(Ljava/lang/StringBuffer;Ljava/lang/String;)V

    .line 11
    :cond_3
    invoke-virtual {p1}, Ljavax/ws/rs/core/CacheControl;->isMustRevalidate()Z

    move-result v1

    if-eqz v1, :cond_4

    .line 12
    const-string v1, "must-revalidate"

    invoke-direct {p0, v0, v1}, Lcom/sun/jersey/core/impl/provider/header/CacheControlProvider;->appendWithSeparator(Ljava/lang/StringBuffer;Ljava/lang/String;)V

    .line 13
    :cond_4
    invoke-virtual {p1}, Ljavax/ws/rs/core/CacheControl;->isProxyRevalidate()Z

    move-result v1

    if-eqz v1, :cond_5

    .line 14
    const-string v1, "proxy-revalidate"

    invoke-direct {p0, v0, v1}, Lcom/sun/jersey/core/impl/provider/header/CacheControlProvider;->appendWithSeparator(Ljava/lang/StringBuffer;Ljava/lang/String;)V

    .line 15
    :cond_5
    invoke-virtual {p1}, Ljavax/ws/rs/core/CacheControl;->getMaxAge()I

    move-result v1

    const/4 v2, -0x1

    if-eq v1, v2, :cond_6

    .line 16
    const-string v1, "max-age"

    invoke-virtual {p1}, Ljavax/ws/rs/core/CacheControl;->getMaxAge()I

    move-result v3

    invoke-direct {p0, v0, v1, v3}, Lcom/sun/jersey/core/impl/provider/header/CacheControlProvider;->appendWithSeparator(Ljava/lang/StringBuffer;Ljava/lang/String;I)V

    .line 17
    :cond_6
    invoke-virtual {p1}, Ljavax/ws/rs/core/CacheControl;->getSMaxAge()I

    move-result v1

    if-eq v1, v2, :cond_7

    .line 18
    const-string v1, "s-maxage"

    invoke-virtual {p1}, Ljavax/ws/rs/core/CacheControl;->getSMaxAge()I

    move-result v2

    invoke-direct {p0, v0, v1, v2}, Lcom/sun/jersey/core/impl/provider/header/CacheControlProvider;->appendWithSeparator(Ljava/lang/StringBuffer;Ljava/lang/String;I)V

    .line 19
    :cond_7
    invoke-virtual {p1}, Ljavax/ws/rs/core/CacheControl;->getCacheExtension()Ljava/util/Map;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_8

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map$Entry;

    .line 20
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-direct {p0, v1}, Lcom/sun/jersey/core/impl/provider/header/CacheControlProvider;->quoteIfWhitespace(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {p0, v0, v2, v1}, Lcom/sun/jersey/core/impl/provider/header/CacheControlProvider;->appendWithSeparator(Ljava/lang/StringBuffer;Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    .line 21
    :cond_8
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method
