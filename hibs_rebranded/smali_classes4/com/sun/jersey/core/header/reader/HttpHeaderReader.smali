.class public abstract Lcom/sun/jersey/core/header/reader/HttpHeaderReader;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/sun/jersey/core/header/reader/HttpHeaderReader$ListElementCreator;,
        Lcom/sun/jersey/core/header/reader/HttpHeaderReader$Event;
    }
.end annotation


# static fields
.field private static final ACCEPTABLE_MEDIA_TYPE_COMPARATOR:Ljava/util/Comparator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Comparator<",
            "Lcom/sun/jersey/core/header/AcceptableMediaType;",
            ">;"
        }
    .end annotation
.end field

.field private static final ACCEPTABLE_MEDIA_TYPE_CREATOR:Lcom/sun/jersey/core/header/reader/HttpHeaderReader$ListElementCreator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/sun/jersey/core/header/reader/HttpHeaderReader$ListElementCreator<",
            "Lcom/sun/jersey/core/header/AcceptableMediaType;",
            ">;"
        }
    .end annotation
.end field

.field private static final ACCEPTABLE_TOKEN_CREATOR:Lcom/sun/jersey/core/header/reader/HttpHeaderReader$ListElementCreator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/sun/jersey/core/header/reader/HttpHeaderReader$ListElementCreator<",
            "Lcom/sun/jersey/core/header/AcceptableToken;",
            ">;"
        }
    .end annotation
.end field

.field private static final LANGUAGE_CREATOR:Lcom/sun/jersey/core/header/reader/HttpHeaderReader$ListElementCreator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/sun/jersey/core/header/reader/HttpHeaderReader$ListElementCreator<",
            "Lcom/sun/jersey/core/header/AcceptableLanguageTag;",
            ">;"
        }
    .end annotation
.end field

.field private static final MATCHING_ENTITY_TAG_CREATOR:Lcom/sun/jersey/core/header/reader/HttpHeaderReader$ListElementCreator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/sun/jersey/core/header/reader/HttpHeaderReader$ListElementCreator<",
            "Lcom/sun/jersey/core/header/MatchingEntityTag;",
            ">;"
        }
    .end annotation
.end field

.field private static final MEDIA_TYPE_CREATOR:Lcom/sun/jersey/core/header/reader/HttpHeaderReader$ListElementCreator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/sun/jersey/core/header/reader/HttpHeaderReader$ListElementCreator<",
            "Ljavax/ws/rs/core/MediaType;",
            ">;"
        }
    .end annotation
.end field

.field private static final QUALITY_COMPARATOR:Ljava/util/Comparator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Comparator<",
            "Lcom/sun/jersey/core/header/QualityFactor;",
            ">;"
        }
    .end annotation
.end field

.field private static final QUALITY_SOURCE_MEDIA_TYPE_CREATOR:Lcom/sun/jersey/core/header/reader/HttpHeaderReader$ListElementCreator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/sun/jersey/core/header/reader/HttpHeaderReader$ListElementCreator<",
            "Lcom/sun/jersey/core/header/QualitySourceMediaType;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/sun/jersey/core/header/reader/HttpHeaderReader$1;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader$1;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->MATCHING_ENTITY_TAG_CREATOR:Lcom/sun/jersey/core/header/reader/HttpHeaderReader$ListElementCreator;

    .line 7
    .line 8
    new-instance v0, Lcom/sun/jersey/core/header/reader/HttpHeaderReader$2;

    .line 9
    .line 10
    invoke-direct {v0}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader$2;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->MEDIA_TYPE_CREATOR:Lcom/sun/jersey/core/header/reader/HttpHeaderReader$ListElementCreator;

    .line 14
    .line 15
    new-instance v0, Lcom/sun/jersey/core/header/reader/HttpHeaderReader$3;

    .line 16
    .line 17
    invoke-direct {v0}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader$3;-><init>()V

    .line 18
    .line 19
    .line 20
    sput-object v0, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->ACCEPTABLE_MEDIA_TYPE_CREATOR:Lcom/sun/jersey/core/header/reader/HttpHeaderReader$ListElementCreator;

    .line 21
    .line 22
    new-instance v0, Lcom/sun/jersey/core/header/reader/HttpHeaderReader$4;

    .line 23
    .line 24
    invoke-direct {v0}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader$4;-><init>()V

    .line 25
    .line 26
    .line 27
    sput-object v0, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->ACCEPTABLE_MEDIA_TYPE_COMPARATOR:Ljava/util/Comparator;

    .line 28
    .line 29
    new-instance v0, Lcom/sun/jersey/core/header/reader/HttpHeaderReader$5;

    .line 30
    .line 31
    invoke-direct {v0}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader$5;-><init>()V

    .line 32
    .line 33
    .line 34
    sput-object v0, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->QUALITY_SOURCE_MEDIA_TYPE_CREATOR:Lcom/sun/jersey/core/header/reader/HttpHeaderReader$ListElementCreator;

    .line 35
    .line 36
    new-instance v0, Lcom/sun/jersey/core/header/reader/HttpHeaderReader$7;

    .line 37
    .line 38
    invoke-direct {v0}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader$7;-><init>()V

    .line 39
    .line 40
    .line 41
    sput-object v0, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->ACCEPTABLE_TOKEN_CREATOR:Lcom/sun/jersey/core/header/reader/HttpHeaderReader$ListElementCreator;

    .line 42
    .line 43
    new-instance v0, Lcom/sun/jersey/core/header/reader/HttpHeaderReader$8;

    .line 44
    .line 45
    invoke-direct {v0}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader$8;-><init>()V

    .line 46
    .line 47
    .line 48
    sput-object v0, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->LANGUAGE_CREATOR:Lcom/sun/jersey/core/header/reader/HttpHeaderReader$ListElementCreator;

    .line 49
    .line 50
    new-instance v0, Lcom/sun/jersey/core/header/reader/HttpHeaderReader$9;

    .line 51
    .line 52
    invoke-direct {v0}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader$9;-><init>()V

    .line 53
    .line 54
    .line 55
    sput-object v0, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->QUALITY_COMPARATOR:Ljava/util/Comparator;

    .line 56
    .line 57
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

.method public static newInstance(Ljava/lang/String;)Lcom/sun/jersey/core/header/reader/HttpHeaderReader;
    .locals 1

    .line 1
    new-instance v0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;

    invoke-direct {v0, p0}, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;-><init>(Ljava/lang/String;)V

    return-object v0
.end method

.method public static newInstance(Ljava/lang/String;Z)Lcom/sun/jersey/core/header/reader/HttpHeaderReader;
    .locals 1

    .line 2
    new-instance v0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;

    invoke-direct {v0, p0, p1}, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;-><init>(Ljava/lang/String;Z)V

    return-object v0
.end method

.method public static readAcceptLanguage(Ljava/lang/String;)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Lcom/sun/jersey/core/header/AcceptableLanguageTag;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/text/ParseException;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->LANGUAGE_CREATOR:Lcom/sun/jersey/core/header/reader/HttpHeaderReader$ListElementCreator;

    .line 2
    .line 3
    invoke-static {v0, p0}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->readAcceptableList(Lcom/sun/jersey/core/header/reader/HttpHeaderReader$ListElementCreator;Ljava/lang/String;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static readAcceptMediaType(Ljava/lang/String;)Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Lcom/sun/jersey/core/header/AcceptableMediaType;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/text/ParseException;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->ACCEPTABLE_MEDIA_TYPE_COMPARATOR:Ljava/util/Comparator;

    sget-object v1, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->ACCEPTABLE_MEDIA_TYPE_CREATOR:Lcom/sun/jersey/core/header/reader/HttpHeaderReader$ListElementCreator;

    invoke-static {v0, v1, p0}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->readAcceptableList(Ljava/util/Comparator;Lcom/sun/jersey/core/header/reader/HttpHeaderReader$ListElementCreator;Ljava/lang/String;)Ljava/util/List;

    move-result-object p0

    return-object p0
.end method

.method public static readAcceptMediaType(Ljava/lang/String;Ljava/util/List;)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/sun/jersey/core/header/QualitySourceMediaType;",
            ">;)",
            "Ljava/util/List<",
            "Lcom/sun/jersey/core/header/AcceptableMediaType;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/text/ParseException;
        }
    .end annotation

    .line 2
    new-instance v0, Lcom/sun/jersey/core/header/reader/HttpHeaderReader$6;

    invoke-direct {v0, p1}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader$6;-><init>(Ljava/util/List;)V

    sget-object p1, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->ACCEPTABLE_MEDIA_TYPE_CREATOR:Lcom/sun/jersey/core/header/reader/HttpHeaderReader$ListElementCreator;

    invoke-static {v0, p1, p0}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->readAcceptableList(Ljava/util/Comparator;Lcom/sun/jersey/core/header/reader/HttpHeaderReader$ListElementCreator;Ljava/lang/String;)Ljava/util/List;

    move-result-object p0

    return-object p0
.end method

.method public static readAcceptToken(Ljava/lang/String;)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Lcom/sun/jersey/core/header/AcceptableToken;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/text/ParseException;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->ACCEPTABLE_TOKEN_CREATOR:Lcom/sun/jersey/core/header/reader/HttpHeaderReader$ListElementCreator;

    .line 2
    .line 3
    invoke-static {v0, p0}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->readAcceptableList(Lcom/sun/jersey/core/header/reader/HttpHeaderReader$ListElementCreator;Ljava/lang/String;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static readAcceptableList(Lcom/sun/jersey/core/header/reader/HttpHeaderReader$ListElementCreator;Ljava/lang/String;)Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Lcom/sun/jersey/core/header/QualityFactor;",
            ">(",
            "Lcom/sun/jersey/core/header/reader/HttpHeaderReader$ListElementCreator<",
            "TT;>;",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "TT;>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/text/ParseException;
        }
    .end annotation

    .line 1
    invoke-static {p0, p1}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->readList(Lcom/sun/jersey/core/header/reader/HttpHeaderReader$ListElementCreator;Ljava/lang/String;)Ljava/util/List;

    move-result-object p0

    .line 2
    sget-object p1, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->QUALITY_COMPARATOR:Ljava/util/Comparator;

    invoke-static {p0, p1}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    return-object p0
.end method

.method public static readAcceptableList(Ljava/util/Comparator;Lcom/sun/jersey/core/header/reader/HttpHeaderReader$ListElementCreator;Ljava/lang/String;)Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/Comparator<",
            "TT;>;",
            "Lcom/sun/jersey/core/header/reader/HttpHeaderReader$ListElementCreator<",
            "TT;>;",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "TT;>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/text/ParseException;
        }
    .end annotation

    .line 3
    invoke-static {p1, p2}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->readList(Lcom/sun/jersey/core/header/reader/HttpHeaderReader$ListElementCreator;Ljava/lang/String;)Ljava/util/List;

    move-result-object p1

    .line 4
    invoke-static {p1, p0}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    return-object p1
.end method

.method public static readCookie(Ljava/lang/String;)Ljavax/ws/rs/core/Cookie;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/sun/jersey/core/header/reader/CookiesParser;->parseCookie(Ljava/lang/String;)Ljavax/ws/rs/core/Cookie;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static readCookies(Ljava/lang/String;)Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljavax/ws/rs/core/Cookie;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {p0}, Lcom/sun/jersey/core/header/reader/CookiesParser;->parseCookies(Ljava/lang/String;)Ljava/util/Map;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static readDate(Ljava/lang/String;)Ljava/util/Date;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/text/ParseException;
        }
    .end annotation

    .line 1
    invoke-static {p0}, Lcom/sun/jersey/core/header/HttpDateFormat;->readDate(Ljava/lang/String;)Ljava/util/Date;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static readList(Lcom/sun/jersey/core/header/reader/HttpHeaderReader$ListElementCreator;Ljava/lang/String;)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/sun/jersey/core/header/reader/HttpHeaderReader$ListElementCreator<",
            "TT;>;",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "TT;>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/text/ParseException;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-static {v0, p0, p1}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->readList(Ljava/util/List;Lcom/sun/jersey/core/header/reader/HttpHeaderReader$ListElementCreator;Ljava/lang/String;)Ljava/util/List;

    move-result-object p0

    return-object p0
.end method

.method public static readList(Ljava/util/List;Lcom/sun/jersey/core/header/reader/HttpHeaderReader$ListElementCreator;Ljava/lang/String;)Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/List<",
            "TT;>;",
            "Lcom/sun/jersey/core/header/reader/HttpHeaderReader$ListElementCreator<",
            "TT;>;",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "TT;>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/text/ParseException;
        }
    .end annotation

    .line 2
    new-instance v0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;

    invoke-direct {v0, p2}, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;-><init>(Ljava/lang/String;)V

    .line 3
    new-instance p2, Lcom/sun/jersey/core/header/reader/HttpHeaderListAdapter;

    invoke-direct {p2, v0}, Lcom/sun/jersey/core/header/reader/HttpHeaderListAdapter;-><init>(Lcom/sun/jersey/core/header/reader/HttpHeaderReader;)V

    .line 4
    :cond_0
    :goto_0
    invoke-virtual {v0}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    .line 5
    invoke-interface {p1, p2}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader$ListElementCreator;->create(Lcom/sun/jersey/core/header/reader/HttpHeaderReader;)Ljava/lang/Object;

    move-result-object v1

    invoke-interface {p0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 6
    invoke-virtual {p2}, Lcom/sun/jersey/core/header/reader/HttpHeaderListAdapter;->reset()V

    .line 7
    invoke-virtual {v0}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    .line 8
    invoke-virtual {v0}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->next()Lcom/sun/jersey/core/header/reader/HttpHeaderReader$Event;

    goto :goto_0

    :cond_1
    return-object p0
.end method

.method public static readMatchingEntityTag(Ljava/lang/String;)Ljava/util/Set;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/Set<",
            "Lcom/sun/jersey/core/header/MatchingEntityTag;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/text/ParseException;
        }
    .end annotation

    .line 1
    const-string v0, "*"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    sget-object p0, Lcom/sun/jersey/core/header/MatchingEntityTag;->ANY_MATCH:Ljava/util/Set;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    new-instance v0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;

    .line 13
    .line 14
    invoke-direct {v0, p0}, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    new-instance p0, Ljava/util/HashSet;

    .line 18
    .line 19
    const/4 v1, 0x1

    .line 20
    invoke-direct {p0, v1}, Ljava/util/HashSet;-><init>(I)V

    .line 21
    .line 22
    .line 23
    new-instance v1, Lcom/sun/jersey/core/header/reader/HttpHeaderListAdapter;

    .line 24
    .line 25
    invoke-direct {v1, v0}, Lcom/sun/jersey/core/header/reader/HttpHeaderListAdapter;-><init>(Lcom/sun/jersey/core/header/reader/HttpHeaderReader;)V

    .line 26
    .line 27
    .line 28
    :cond_1
    :goto_0
    invoke-virtual {v0}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->hasNext()Z

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    sget-object v2, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->MATCHING_ENTITY_TAG_CREATOR:Lcom/sun/jersey/core/header/reader/HttpHeaderReader$ListElementCreator;

    .line 35
    .line 36
    invoke-interface {v2, v1}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader$ListElementCreator;->create(Lcom/sun/jersey/core/header/reader/HttpHeaderReader;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    invoke-interface {p0, v2}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    invoke-virtual {v1}, Lcom/sun/jersey/core/header/reader/HttpHeaderListAdapter;->reset()V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->hasNext()Z

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    if-eqz v2, :cond_1

    .line 51
    .line 52
    invoke-virtual {v0}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->next()Lcom/sun/jersey/core/header/reader/HttpHeaderReader$Event;

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_2
    return-object p0
.end method

.method public static readMediaTypes(Ljava/util/List;Ljava/lang/String;)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljavax/ws/rs/core/MediaType;",
            ">;",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Ljavax/ws/rs/core/MediaType;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/text/ParseException;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->MEDIA_TYPE_CREATOR:Lcom/sun/jersey/core/header/reader/HttpHeaderReader$ListElementCreator;

    .line 2
    .line 3
    invoke-static {p0, v0, p1}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->readList(Ljava/util/List;Lcom/sun/jersey/core/header/reader/HttpHeaderReader$ListElementCreator;Ljava/lang/String;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static readNewCookie(Ljava/lang/String;)Ljavax/ws/rs/core/NewCookie;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/sun/jersey/core/header/reader/CookiesParser;->parseNewCookie(Ljava/lang/String;)Ljavax/ws/rs/core/NewCookie;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static readParameters(Lcom/sun/jersey/core/header/reader/HttpHeaderReader;)Ljava/util/Map;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/sun/jersey/core/header/reader/HttpHeaderReader;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/text/ParseException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    invoke-virtual {p0}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->hasNext()Z

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    if-eqz v1, :cond_3

    .line 7
    .line 8
    const/16 v1, 0x3b

    .line 9
    .line 10
    invoke-virtual {p0, v1}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->nextSeparator(C)V

    .line 11
    .line 12
    .line 13
    :goto_1
    const/4 v2, 0x1

    .line 14
    invoke-virtual {p0, v1, v2}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->hasNextSeparator(CZ)Z

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    if-eqz v2, :cond_0

    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->next()Lcom/sun/jersey/core/header/reader/HttpHeaderReader$Event;

    .line 21
    .line 22
    .line 23
    goto :goto_1

    .line 24
    :cond_0
    invoke-virtual {p0}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->hasNext()Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-nez v1, :cond_1

    .line 29
    .line 30
    goto :goto_2

    .line 31
    :cond_1
    invoke-virtual {p0}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->nextToken()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    const/16 v2, 0x3d

    .line 36
    .line 37
    invoke-virtual {p0, v2}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->nextSeparator(C)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->nextTokenOrQuotedString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    if-nez v0, :cond_2

    .line 45
    .line 46
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 47
    .line 48
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 49
    .line 50
    .line 51
    :cond_2
    invoke-virtual {v1}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_3
    :goto_2
    return-object v0
.end method

.method public static readQualityFactor(Ljava/lang/String;)I
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/text/ParseException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p0, :cond_c

    .line 3
    .line 4
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-eqz v1, :cond_c

    .line 9
    .line 10
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    const/4 v2, 0x5

    .line 15
    if-gt v1, v2, :cond_b

    .line 16
    .line 17
    invoke-virtual {p0, v0}, Ljava/lang/String;->charAt(I)C

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    const/16 v3, 0x2e

    .line 22
    .line 23
    const/16 v4, 0x31

    .line 24
    .line 25
    const/4 v5, 0x1

    .line 26
    const/16 v6, 0x3e8

    .line 27
    .line 28
    const-string v7, "\'"

    .line 29
    .line 30
    const/16 v8, 0x30

    .line 31
    .line 32
    if-eq v2, v8, :cond_3

    .line 33
    .line 34
    if-ne v2, v4, :cond_0

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    if-ne v2, v3, :cond_2

    .line 38
    .line 39
    if-eq v5, v1, :cond_1

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    new-instance p0, Ljava/text/ParseException;

    .line 43
    .line 44
    const-string v0, "Error parsing Quality value: a decimal numeral is expected after the decimal point"

    .line 45
    .line 46
    invoke-direct {p0, v0, v5}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    .line 47
    .line 48
    .line 49
    throw p0

    .line 50
    :cond_2
    new-instance p0, Ljava/text/ParseException;

    .line 51
    .line 52
    new-instance v0, Ljava/lang/StringBuilder;

    .line 53
    .line 54
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 55
    .line 56
    .line 57
    const-string v1, "Error parsing Quality value: a decimal numeral \'0\' or \'1\' is expected rather than \'"

    .line 58
    .line 59
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    invoke-direct {p0, v0, v5}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    .line 73
    .line 74
    .line 75
    throw p0

    .line 76
    :cond_3
    :goto_0
    if-ne v5, v1, :cond_4

    .line 77
    .line 78
    sub-int/2addr v2, v8

    .line 79
    mul-int/lit16 v2, v2, 0x3e8

    .line 80
    .line 81
    return v2

    .line 82
    :cond_4
    invoke-virtual {p0, v5}, Ljava/lang/String;->charAt(I)C

    .line 83
    .line 84
    .line 85
    move-result v5

    .line 86
    const/4 v9, 0x2

    .line 87
    if-ne v5, v3, :cond_a

    .line 88
    .line 89
    if-ne v9, v1, :cond_5

    .line 90
    .line 91
    sub-int/2addr v5, v8

    .line 92
    mul-int/lit16 v5, v5, 0x3e8

    .line 93
    .line 94
    return v5

    .line 95
    :cond_5
    const/4 v5, 0x2

    .line 96
    :goto_1
    const/16 v3, 0x64

    .line 97
    .line 98
    :goto_2
    if-ge v5, v1, :cond_7

    .line 99
    .line 100
    add-int/lit8 v9, v5, 0x1

    .line 101
    .line 102
    invoke-virtual {p0, v5}, Ljava/lang/String;->charAt(I)C

    .line 103
    .line 104
    .line 105
    move-result v5

    .line 106
    if-lt v5, v8, :cond_6

    .line 107
    .line 108
    const/16 v10, 0x39

    .line 109
    .line 110
    if-gt v5, v10, :cond_6

    .line 111
    .line 112
    add-int/lit8 v5, v5, -0x30

    .line 113
    .line 114
    mul-int v5, v5, v3

    .line 115
    .line 116
    add-int/2addr v0, v5

    .line 117
    div-int/lit8 v3, v3, 0xa

    .line 118
    .line 119
    move v5, v9

    .line 120
    goto :goto_2

    .line 121
    :cond_6
    new-instance p0, Ljava/text/ParseException;

    .line 122
    .line 123
    new-instance v0, Ljava/lang/StringBuilder;

    .line 124
    .line 125
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 126
    .line 127
    .line 128
    const-string v1, "Error parsing Quality value: a decimal numeral is expected rather than \'"

    .line 129
    .line 130
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 131
    .line 132
    .line 133
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 134
    .line 135
    .line 136
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 137
    .line 138
    .line 139
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    invoke-direct {p0, v0, v9}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    .line 144
    .line 145
    .line 146
    throw p0

    .line 147
    :cond_7
    if-ne v2, v4, :cond_9

    .line 148
    .line 149
    if-gtz v0, :cond_8

    .line 150
    .line 151
    return v6

    .line 152
    :cond_8
    new-instance v0, Ljava/text/ParseException;

    .line 153
    .line 154
    new-instance v1, Ljava/lang/StringBuilder;

    .line 155
    .line 156
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 157
    .line 158
    .line 159
    const-string v2, "The Quality value, "

    .line 160
    .line 161
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 162
    .line 163
    .line 164
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 165
    .line 166
    .line 167
    const-string p0, ", is greater than 1"

    .line 168
    .line 169
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 170
    .line 171
    .line 172
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object p0

    .line 176
    invoke-direct {v0, p0, v5}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    .line 177
    .line 178
    .line 179
    throw v0

    .line 180
    :cond_9
    return v0

    .line 181
    :cond_a
    new-instance p0, Ljava/text/ParseException;

    .line 182
    .line 183
    new-instance v0, Ljava/lang/StringBuilder;

    .line 184
    .line 185
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 186
    .line 187
    .line 188
    const-string v1, "Error parsing Quality value: a decimal place is expected rather than \'"

    .line 189
    .line 190
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 191
    .line 192
    .line 193
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 194
    .line 195
    .line 196
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 197
    .line 198
    .line 199
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object v0

    .line 203
    invoke-direct {p0, v0, v9}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    .line 204
    .line 205
    .line 206
    throw p0

    .line 207
    :cond_b
    new-instance p0, Ljava/text/ParseException;

    .line 208
    .line 209
    const-string v1, "Quality value is greater than the maximum length, 5"

    .line 210
    .line 211
    invoke-direct {p0, v1, v0}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    .line 212
    .line 213
    .line 214
    throw p0

    .line 215
    :cond_c
    new-instance p0, Ljava/text/ParseException;

    .line 216
    .line 217
    const-string v1, "Quality value cannot be null or an empty String"

    .line 218
    .line 219
    invoke-direct {p0, v1, v0}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    .line 220
    .line 221
    .line 222
    throw p0
.end method

.method public static readQualityFactorParameter(Lcom/sun/jersey/core/header/reader/HttpHeaderReader;)I
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/text/ParseException;
        }
    .end annotation

    .line 1
    const/4 v0, -0x1

    .line 2
    const/4 v1, -0x1

    .line 3
    :cond_0
    :goto_0
    invoke-virtual {p0}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->hasNext()Z

    .line 4
    .line 5
    .line 6
    move-result v2

    .line 7
    const/16 v3, 0x3e8

    .line 8
    .line 9
    if-eqz v2, :cond_2

    .line 10
    .line 11
    const/16 v2, 0x3b

    .line 12
    .line 13
    invoke-virtual {p0, v2}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->nextSeparator(C)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-nez v2, :cond_1

    .line 21
    .line 22
    return v3

    .line 23
    :cond_1
    invoke-virtual {p0}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->nextToken()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    const/16 v3, 0x3d

    .line 28
    .line 29
    invoke-virtual {p0, v3}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->nextSeparator(C)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->nextTokenOrQuotedString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    if-ne v1, v0, :cond_0

    .line 37
    .line 38
    const-string v4, "q"

    .line 39
    .line 40
    invoke-virtual {v2, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    if-eqz v2, :cond_0

    .line 45
    .line 46
    invoke-static {v3}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->readQualityFactor(Ljava/lang/String;)I

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    goto :goto_0

    .line 51
    :cond_2
    if-ne v1, v0, :cond_3

    .line 52
    .line 53
    const/16 v1, 0x3e8

    .line 54
    .line 55
    :cond_3
    return v1
.end method

.method public static readQualitySourceMediaType(Ljava/lang/String;)Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Lcom/sun/jersey/core/header/QualitySourceMediaType;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/text/ParseException;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/sun/jersey/core/header/MediaTypes;->QUALITY_SOURCE_MEDIA_TYPE_COMPARATOR:Ljava/util/Comparator;

    sget-object v1, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->QUALITY_SOURCE_MEDIA_TYPE_CREATOR:Lcom/sun/jersey/core/header/reader/HttpHeaderReader$ListElementCreator;

    invoke-static {v0, v1, p0}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->readAcceptableList(Ljava/util/Comparator;Lcom/sun/jersey/core/header/reader/HttpHeaderReader$ListElementCreator;Ljava/lang/String;)Ljava/util/List;

    move-result-object p0

    return-object p0
.end method

.method public static readQualitySourceMediaType([Ljava/lang/String;)Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Lcom/sun/jersey/core/header/QualitySourceMediaType;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/text/ParseException;
        }
    .end annotation

    .line 2
    array-length v0, p0

    const/4 v1, 0x2

    const/4 v2, 0x0

    if-ge v0, v1, :cond_0

    .line 3
    aget-object p0, p0, v2

    invoke-static {p0}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->readQualitySourceMediaType(Ljava/lang/String;)Ljava/util/List;

    move-result-object p0

    return-object p0

    .line 4
    :cond_0
    new-instance v0, Ljava/lang/StringBuffer;

    invoke-direct {v0}, Ljava/lang/StringBuffer;-><init>()V

    .line 5
    array-length v1, p0

    :goto_0
    if-ge v2, v1, :cond_2

    aget-object v3, p0, v2

    .line 6
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->length()I

    move-result v4

    if-lez v4, :cond_1

    .line 7
    const-string v4, ","

    invoke-virtual {v0, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 8
    :cond_1
    invoke-virtual {v0, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    .line 9
    :cond_2
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->readQualitySourceMediaType(Ljava/lang/String;)Ljava/util/List;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public abstract getEvent()Lcom/sun/jersey/core/header/reader/HttpHeaderReader$Event;
.end method

.method public abstract getEventValue()Ljava/lang/String;
.end method

.method public abstract getIndex()I
.end method

.method public abstract getRemainder()Ljava/lang/String;
.end method

.method public abstract hasNext()Z
.end method

.method public abstract hasNextSeparator(CZ)Z
.end method

.method public abstract next()Lcom/sun/jersey/core/header/reader/HttpHeaderReader$Event;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/text/ParseException;
        }
    .end annotation
.end method

.method public abstract next(Z)Lcom/sun/jersey/core/header/reader/HttpHeaderReader$Event;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/text/ParseException;
        }
    .end annotation
.end method

.method public nextQuotedString()Ljava/lang/String;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/text/ParseException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->next(Z)Lcom/sun/jersey/core/header/reader/HttpHeaderReader$Event;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    sget-object v1, Lcom/sun/jersey/core/header/reader/HttpHeaderReader$Event;->QuotedString:Lcom/sun/jersey/core/header/reader/HttpHeaderReader$Event;

    .line 7
    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->getEventValue()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    return-object v0

    .line 15
    :cond_0
    new-instance v0, Ljava/text/ParseException;

    .line 16
    .line 17
    const-string v1, "Next event is not a Quoted String"

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->getIndex()I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    invoke-direct {v0, v1, v2}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    .line 24
    .line 25
    .line 26
    throw v0
.end method

.method public abstract nextSeparatedString(CC)Ljava/lang/String;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/text/ParseException;
        }
    .end annotation
.end method

.method public nextSeparator()C
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/text/ParseException;
        }
    .end annotation

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, v0}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->next(Z)Lcom/sun/jersey/core/header/reader/HttpHeaderReader$Event;

    move-result-object v1

    .line 2
    sget-object v2, Lcom/sun/jersey/core/header/reader/HttpHeaderReader$Event;->Separator:Lcom/sun/jersey/core/header/reader/HttpHeaderReader$Event;

    if-ne v1, v2, :cond_0

    .line 3
    invoke-virtual {p0}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->getEventValue()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, v0}, Ljava/lang/String;->charAt(I)C

    move-result v0

    return v0

    .line 4
    :cond_0
    new-instance v0, Ljava/text/ParseException;

    const-string v1, "Next event is not a Separator"

    invoke-virtual {p0}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->getIndex()I

    move-result v2

    invoke-direct {v0, v1, v2}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    throw v0
.end method

.method public nextSeparator(C)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/text/ParseException;
        }
    .end annotation

    const/4 v0, 0x0

    .line 5
    invoke-virtual {p0, v0}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->next(Z)Lcom/sun/jersey/core/header/reader/HttpHeaderReader$Event;

    move-result-object v1

    .line 6
    sget-object v2, Lcom/sun/jersey/core/header/reader/HttpHeaderReader$Event;->Separator:Lcom/sun/jersey/core/header/reader/HttpHeaderReader$Event;

    if-ne v1, v2, :cond_1

    .line 7
    invoke-virtual {p0}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->getEventValue()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, v0}, Ljava/lang/String;->charAt(I)C

    move-result v1

    if-ne p1, v1, :cond_0

    return-void

    .line 8
    :cond_0
    new-instance v1, Ljava/text/ParseException;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Expected separator \'"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    const-string p1, "\' instead of \'"

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->getEventValue()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p1, v0}, Ljava/lang/String;->charAt(I)C

    move-result p1

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    const-string p1, "\'"

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->getIndex()I

    move-result v0

    invoke-direct {v1, p1, v0}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    throw v1

    .line 9
    :cond_1
    new-instance p1, Ljava/text/ParseException;

    const-string v0, "Next event is not a Separator"

    invoke-virtual {p0}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->getIndex()I

    move-result v1

    invoke-direct {p1, v0, v1}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    throw p1
.end method

.method public nextToken()Ljava/lang/String;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/text/ParseException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->next(Z)Lcom/sun/jersey/core/header/reader/HttpHeaderReader$Event;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    sget-object v1, Lcom/sun/jersey/core/header/reader/HttpHeaderReader$Event;->Token:Lcom/sun/jersey/core/header/reader/HttpHeaderReader$Event;

    .line 7
    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->getEventValue()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    return-object v0

    .line 15
    :cond_0
    new-instance v0, Ljava/text/ParseException;

    .line 16
    .line 17
    const-string v1, "Next event is not a Token"

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->getIndex()I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    invoke-direct {v0, v1, v2}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    .line 24
    .line 25
    .line 26
    throw v0
.end method

.method public nextTokenOrQuotedString()Ljava/lang/String;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/text/ParseException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->next(Z)Lcom/sun/jersey/core/header/reader/HttpHeaderReader$Event;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    sget-object v1, Lcom/sun/jersey/core/header/reader/HttpHeaderReader$Event;->Token:Lcom/sun/jersey/core/header/reader/HttpHeaderReader$Event;

    .line 7
    .line 8
    if-eq v0, v1, :cond_1

    .line 9
    .line 10
    sget-object v1, Lcom/sun/jersey/core/header/reader/HttpHeaderReader$Event;->QuotedString:Lcom/sun/jersey/core/header/reader/HttpHeaderReader$Event;

    .line 11
    .line 12
    if-ne v0, v1, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    new-instance v0, Ljava/text/ParseException;

    .line 16
    .line 17
    new-instance v1, Ljava/lang/StringBuilder;

    .line 18
    .line 19
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 20
    .line 21
    .line 22
    const-string v2, "Next event is not a Token or a Quoted String, "

    .line 23
    .line 24
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->getEventValue()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {p0}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->getIndex()I

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    invoke-direct {v0, v1, v2}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    .line 43
    .line 44
    .line 45
    throw v0

    .line 46
    :cond_1
    :goto_0
    invoke-virtual {p0}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->getEventValue()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    return-object v0
.end method
