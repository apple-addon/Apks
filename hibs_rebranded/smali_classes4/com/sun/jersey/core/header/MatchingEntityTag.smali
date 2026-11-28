.class public Lcom/sun/jersey/core/header/MatchingEntityTag;
.super Ljavax/ws/rs/core/EntityTag;
.source "SourceFile"


# static fields
.field public static final ANY_MATCH:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lcom/sun/jersey/core/header/MatchingEntityTag;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    invoke-static {}, Ljava/util/Collections;->emptySet()Ljava/util/Set;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sput-object v0, Lcom/sun/jersey/core/header/MatchingEntityTag;->ANY_MATCH:Ljava/util/Set;

    .line 6
    .line 7
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Ljavax/ws/rs/core/EntityTag;-><init>(Ljava/lang/String;Z)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Z)V
    .locals 0

    .line 2
    invoke-direct {p0, p1, p2}, Ljavax/ws/rs/core/EntityTag;-><init>(Ljava/lang/String;Z)V

    return-void
.end method

.method public static valueOf(Lcom/sun/jersey/core/header/reader/HttpHeaderReader;)Lcom/sun/jersey/core/header/MatchingEntityTag;
    .locals 2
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
    new-instance v0, Lcom/sun/jersey/core/header/MatchingEntityTag;

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->getEventValue()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-direct {v0, p0}, Lcom/sun/jersey/core/header/MatchingEntityTag;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    return-object v0

    .line 20
    :cond_0
    sget-object v1, Lcom/sun/jersey/core/header/reader/HttpHeaderReader$Event;->Token:Lcom/sun/jersey/core/header/reader/HttpHeaderReader$Event;

    .line 21
    .line 22
    if-ne v0, v1, :cond_1

    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->getEventValue()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    const-string v1, "W"

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    const/16 v0, 0x2f

    .line 37
    .line 38
    invoke-virtual {p0, v0}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->nextSeparator(C)V

    .line 39
    .line 40
    .line 41
    new-instance v0, Lcom/sun/jersey/core/header/MatchingEntityTag;

    .line 42
    .line 43
    invoke-virtual {p0}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->nextQuotedString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    const/4 v1, 0x1

    .line 48
    invoke-direct {v0, p0, v1}, Lcom/sun/jersey/core/header/MatchingEntityTag;-><init>(Ljava/lang/String;Z)V

    .line 49
    .line 50
    .line 51
    return-object v0

    .line 52
    :cond_1
    new-instance v0, Ljava/text/ParseException;

    .line 53
    .line 54
    const-string v1, "Error parsing entity tag"

    .line 55
    .line 56
    invoke-virtual {p0}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->getIndex()I

    .line 57
    .line 58
    .line 59
    move-result p0

    .line 60
    invoke-direct {v0, v1, p0}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    .line 61
    .line 62
    .line 63
    throw v0
.end method
